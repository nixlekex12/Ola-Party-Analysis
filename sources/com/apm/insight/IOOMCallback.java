package com.apm.insight;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface IOOMCallback {
    void onCrash(@NonNull CrashType r1, @Nullable Throwable r2, @Nullable Thread r3, long r4);
}
