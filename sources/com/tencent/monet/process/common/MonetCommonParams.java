package com.tencent.monet.process.common;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class MonetCommonParams {
    private static Context mApplicationContext;

    static {
    }

    public MonetCommonParams() {
    }

    @Nullable
    public static Context getApplicationContext() {
        return mApplicationContext;
    }

    public static void saveApplicationContext(@NonNull Context r0) {
        mApplicationContext = r0.getApplicationContext();
    }
}
