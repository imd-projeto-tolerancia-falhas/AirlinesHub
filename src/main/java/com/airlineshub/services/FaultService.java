package com.airlineshub.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

@Service
public class FaultService {

    private static final Logger log = LoggerFactory.getLogger(FaultService.class);

    @Value("${fail.mode.flight:true}")
    private boolean failFlight;

    @Value("${fail.mode.sell:true}")
    private boolean failSell;

    @Value("${omission.probability:0.2}")
    private volatile double omissionProbability;

    public void maybeOmission(){
        if (!failFlight){
            return;
        }
        if (ThreadLocalRandom.current().nextDouble() < omissionProbability){
            log.error("OMISSAO");
            while (true) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {}
            }
        }
    }

    @Value("${time.probability:0.1}")
    private volatile double timeProbability;

    @Value("${time.delay.millis:5000}")
    private volatile long timeDelayMillis;

    @Value("${time.duration.millis:10000}")
    private volatile long timeDurationMillis;


    private volatile long timeFailureUntil = 0L;

    public void maybeTime(){
        if (!failSell){
            return;
        }
        long now = System.currentTimeMillis();

        if (now < timeFailureUntil) {
            long remainingMillis = timeFailureUntil - now;
            double remainingSeconds = remainingMillis / 1000.0;
            log.warn("Atraso ativo, faltam {}s ate acabar",remainingSeconds);
            sleep(timeDelayMillis);
            return;
        }

        double rand = ThreadLocalRandom.current().nextDouble();
        if (rand < timeProbability) {
            timeFailureUntil = now + timeDurationMillis;
            log.warn("FALHA DE TEMPO ATIVADA");
            sleep(timeDelayMillis);
        }
    }
    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}

