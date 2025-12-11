package com.sachin.journalApp.scheduler;


import com.sachin.journalApp.Entity.JournalEntry;
import com.sachin.journalApp.Entity.User;
import com.sachin.journalApp.cache.AppCache;
import com.sachin.journalApp.enums.Sentiment;
import com.sachin.journalApp.repository.UserRepository;
import com.sachin.journalApp.repository.UserRepositoryImpl;
import com.sachin.journalApp.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UserScheduler {
    @Autowired
    private EmailService emailService;
    @Autowired
    private UserRepositoryImpl userRepository;
    @Autowired
    private AppCache appCache;

    @Scheduled(cron = "0 0 9 * * SUN")

    public void fetchUsersAndSendMail(){
        List<User>users= userRepository.getUserForSA();
        for(User user:users){
            List<JournalEntry> journalEntries = user.getJournalEntries();
            List<Sentiment> sentiments = journalEntries.stream().filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS))).map(x -> x.getSentiment()).collect(Collectors.toList());
            Map<Sentiment, Integer> sentimentCounts = new HashMap<>();
        }
    }

    @Scheduled(cron = "0 0/10 * ? * *")
    public void clearAppCache() {
        appCache.init();
    }
}
