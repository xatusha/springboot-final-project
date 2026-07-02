package com.student.libraryapp.scheduler;

import com.student.libraryapp.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

// Week 12 - Messaging & Async
// I picked option B (scheduled task) instead of @Async.
// This just prints how many books are in the library every minute,
// kind of like a little background job.
@Component
public class LibraryStatsScheduler {

    private static final Logger logger = LoggerFactory.getLogger(LibraryStatsScheduler.class);

    private final BookRepository bookRepository;

    public LibraryStatsScheduler(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // runs every 60 seconds after the app starts
    @Scheduled(fixedRate = 60000)
    public void logBookCount() {
        long total = bookRepository.count();
        logger.info("[Scheduled Task] The library currently has {} book(s).", total);
    }
}
