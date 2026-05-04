package com.example.JPAexample.controller.com;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.JPAexample.Entry.com.JournalEntry;
import com.example.JPAexample.repositories.com.JournalRepository;

@RestController
@RequestMapping("/entry")
public class Journalcontroller {
	  @Autowired
	    private JournalRepository repo;
	  
	  @PostMapping
	  public JournalEntry save(@RequestBody JournalEntry entry)
	  {
		  return repo.save(entry);
	  }
	  
	  @GetMapping
	  public List<JournalEntry> getAll()
	  {
		  return repo.findAll();
	  }
}
