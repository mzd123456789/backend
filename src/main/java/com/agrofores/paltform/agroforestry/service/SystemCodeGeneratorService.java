package com.agrofores.paltform.agroforestry.service;

import com.agrofores.paltform.agroforestry.model.entity.SystemCodeSequence;
import com.agrofores.paltform.agroforestry.repository.SystemCodeSequenceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SystemCodeGeneratorService {

    private final SystemCodeSequenceRepository repository;

    @Transactional
    public String generate(String countryCode) {

        countryCode = countryCode.toUpperCase();

        String finalCountryCode = countryCode;
        SystemCodeSequence seq = repository
                .findByCountryCode(countryCode)
                .orElseGet(() -> {
                    SystemCodeSequence s = new SystemCodeSequence();
                    s.setCountryCode(finalCountryCode);
                    s.setNextNumber(1L);
                    return s;
                });

        long number = seq.getNextNumber();

        seq.setNextNumber(number + 1);
        repository.save(seq);

        return format(countryCode, number);
    }

    private String format(String countryCode, long number) {
        return String.format(
                "AFS-%s%02d",
                countryCode,
                number
        );
    }
}
