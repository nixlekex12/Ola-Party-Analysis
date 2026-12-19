package com.google.android.play.core.splitcompat;

import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
final class zzc implements ThreadFactory {
    zzc() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r5) {
        return new f(r5, "SplitCompatBackgroundThread", "\u200bcom.google.android.play.core.splitcompat.zzc", "com.google.android.play.core.splitcompat.zzc#newThread");
    }
}
