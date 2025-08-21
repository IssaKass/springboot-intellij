package org.example;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Author: abdallah-issakass
 */
@Service
public class LongestString {
    public String find(String[] strings) {
        return Arrays.stream(strings)
                .max(Comparator.comparingInt(String::length))
                .orElse(null);
    }
}
