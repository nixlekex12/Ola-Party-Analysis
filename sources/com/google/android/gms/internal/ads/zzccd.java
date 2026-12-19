package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
final class zzccd extends ScheduledThreadPoolExecutor {
    zzccd(int r1, ThreadFactory r2) {
        super(3, r2);
    }
}
