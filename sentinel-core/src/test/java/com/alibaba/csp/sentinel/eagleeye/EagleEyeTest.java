package com.alibaba.csp.sentinel.eagleeye;

import java.util.concurrent.TimeUnit;

public class EagleEyeTest {

    public static void main(String[] args) throws InterruptedException {

        StatLoggerBuilder statLoggerBuilder = EagleEye.statLoggerBuilder("lwq-eagle-test");
        statLoggerBuilder.intervalSeconds(3);
        StatLogger statLogger = statLoggerBuilder.buildSingleton();

        statLogger.stat("key1", "key2").count(12);

        System.out.println("done");

        TimeUnit.SECONDS.sleep(30);

    }

}
