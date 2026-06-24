package com.ruhaansharma.bfhl.service;

import com.ruhaansharma.bfhl.config.BfhlProperties;
import com.ruhaansharma.bfhl.dto.BfhlRequest;
import com.ruhaansharma.bfhl.dto.BfhlResponse;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BfhlServiceImpl implements BfhlService {

    private final BfhlProperties properties;

    public BfhlServiceImpl(BfhlProperties properties) {
        this.properties = properties;
    }

    @Override
    public BfhlResponse process(BfhlRequest request) {
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        StringBuilder alphabeticalCharacters = new StringBuilder();
        BigInteger sum = BigInteger.ZERO;

        for (String item : request.data()) {
            String value = item == null ? "" : item;

            if (isInteger(value)) {
                BigInteger number = new BigInteger(value);
                sum = sum.add(number);
                if (number.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(value);
                } else {
                    oddNumbers.add(value);
                }
            } else if (isAlphabetOnly(value)) {
                alphabets.add(value.toUpperCase());
                alphabeticalCharacters.append(value);
            } else {
                specialCharacters.add(value);
            }
        }

        return new BfhlResponse(
                true,
                properties.userId(),
                properties.email(),
                properties.rollNumber(),
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                sum.toString(),
                alternatingCapsReverse(alphabeticalCharacters.toString())
        );
    }

    private boolean isInteger(String value) {
        return value.matches("-?\\d+");
    }

    private boolean isAlphabetOnly(String value) {
        return value.matches("[A-Za-z]+");
    }

    private String alternatingCapsReverse(String input) {
        StringBuilder result = new StringBuilder();
        String reversed = new StringBuilder(input).reverse().toString();

        for (int index = 0; index < reversed.length(); index++) {
            char character = reversed.charAt(index);
            result.append(index % 2 == 0
                    ? Character.toUpperCase(character)
                    : Character.toLowerCase(character));
        }

        return result.toString();
    }
}
