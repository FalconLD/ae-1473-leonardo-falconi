package com.pucetec.ae1473exam1.services

import com.pucetec.ae1473exam1.dto.BookRequest
import com.pucetec.ae1473exam1.dto.BookResponse
import com.pucetec.ae1473exam1.entities.Book
import com.pucetec.ae1473exam1.repositories.BookRepository
import org.springframework.stereotype.Service
import kotlin.math.round

@Service
class BookService(
    private val repository: BookRepository
) {

    fun create(request: BookRequest): BookResponse {
        val normalizedTitle = capitalizeWords(request.title.trim())
        val normalizedAuthor = capitalizeWords(request.author.trim())

        val book = Book(
            title = normalizedTitle,
            author = normalizedAuthor,
            priceUsd = request.priceUsd
        )

        val savedBook = repository.save(book)
        return toResponse(savedBook)
    }

    fun findAll(): List<BookResponse> {
        return repository.findAll()
            .map { toResponse(it) }
            .sortedBy { it.title }
    }

    private fun toResponse(book: Book): BookResponse {
        return BookResponse(
            id = book.id!!,
            title = book.title,
            author = book.author,
            slug = book.title.lowercase().replace(" ", "-"),
            priceUsd = book.priceUsd,
            finalPrice = round(book.priceUsd * 1.12 * 100) / 100
        )
    }

    private fun capitalizeWords(text: String): String {
        return text.split(" ")
            .joinToString(" ") { word ->
                word.replaceFirstChar { it.uppercase() }
            }
    }
}
