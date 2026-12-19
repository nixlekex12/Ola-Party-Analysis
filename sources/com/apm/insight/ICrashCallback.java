package com.apm.insight;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface ICrashCallback {
    void onCrash(@NonNull CrashType r1, @Nullable String r2, @Nullable Thread r3);
}
