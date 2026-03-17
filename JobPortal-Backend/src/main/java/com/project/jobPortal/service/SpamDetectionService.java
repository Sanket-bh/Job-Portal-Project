package com.project.jobPortal.service;

import com.project.jobPortal.enums.SpamStatus;
import com.project.jobPortal.util.KeywordUtil;
import org.springframework.stereotype.Service;

@Service
public class SpamDetectionService {

    public SpamStatus analyzeJobPost(String title, String description) {
        boolean titleSpam = KeywordUtil.containsSpamKeyword(title);
        boolean descSpam = KeywordUtil.containsSpamKeyword(description);

        if (titleSpam && descSpam) {
            return SpamStatus.SPAM;
        }

        if (titleSpam || descSpam) {
            return SpamStatus.SUSPECT;
        }

        return SpamStatus.CLEAN;
    }
}



