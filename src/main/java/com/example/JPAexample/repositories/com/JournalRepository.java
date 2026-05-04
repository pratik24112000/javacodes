package com.example.JPAexample.repositories.com;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.JPAexample.Entry.com.JournalEntry;

public interface JournalRepository extends JpaRepository<JournalEntry, Long>{

}
