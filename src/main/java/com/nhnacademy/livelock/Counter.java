/*
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 * + Copyright 2024. NHN Academy Corp. All rights reserved.
 * + * While every precaution has been taken in the preparation of this resource,  assumes no
 * + responsibility for errors or omissions, or for damages resulting from the use of the information
 * + contained herein
 * + No part of this resource may be reproduced, stored in a retrieval system, or transmitted, in any
 * + form or by any means, electronic, mechanical, photocopying, recording, or otherwise, without the
 * + prior written permission.
 * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
 */

package com.nhnacademy.livelock;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@Slf4j
public class Counter {
    private final Lock lock = new ReentrantLock();
    private int count = 0;

    public void increment() {
        while (true) {
            // tryLock() >> 지정된 대기 시간 내에 락이 사용가능하고 현재 스레드가 인터럽트 되지 않은 경우 락을 획득합니다. 락을 사용할 수 있으면 이 메서드는 즉시 true를 반환하고 락을 사용할 수 없다면 현재 스레드는 다른 스레드가 현재 스레드를 인터럽트하고 락 획득 인터럽트가 지원되는 경우엔 트루를 반환함...?
            if (lock.tryLock()) {
                try {
                    count++;
                    log.debug("{} count++ : {}", Thread.currentThread().getName(), count );
                    break;
                } finally {
                    lock.unlock();
                }
            } else {
                log.debug("{} lock 획득 시도...", Thread.currentThread().getName());
            }
        }
    }

    public int getCount() {
        return count;
    }
}