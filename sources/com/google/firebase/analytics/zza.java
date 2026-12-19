package com.google.firebase.analytics;

import com.yy.base.taskexecutor.threadpool.d;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zza extends ThreadPoolExecutor {
    zza(FirebaseAnalytics r9, int r10, int r11, long r12, TimeUnit r14, BlockingQueue r15) {
        super(0, 1, 30, r14, r15, d.c("\u200bcom.google.firebase.analytics.zza"));
    }
}
