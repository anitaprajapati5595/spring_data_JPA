/**
 * 
 */
package com.czt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.czt.entity.Book;

/**
 * 
 */
public interface BookRepository extends JpaRepository<Book, Long> {
	// Crete / Update // delete / List operation
	
	// Cutome // JPQL
}

