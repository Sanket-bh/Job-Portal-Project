package com.project.jobPortal.util;

import java.util.Arrays;
import java.util.List;

public class KeywordUtil {
    private static final List<String> SPAM_KEYWORDS = Arrays.asList(
            "free money",
            "work from home and earn",
            "click here",
            "urgent hiring",
            "no skills required",
            "pay registration fee",
            "guaranteed job"
    );

    public static boolean containsSpamKeyword(String text) {
        if (text == null) return false;

        String lower = text.toLowerCase();
        for (String keyword : SPAM_KEYWORDS) {
            if (lower.contains(keyword)) {
                return true;
            }
        }
        return false;
    }
}


