package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final enum UiExecutor extends Enum<UiExecutor> implements Executor {
    private static final /* synthetic */ UiExecutor[] $VALUES = null;

    @SuppressLint({"ThreadPoolCreation"})
    private static final Handler HANDLER = null;
    public static final UiExecutor INSTANCE = null;

    static {
        UiExecutor r0 = new UiExecutor("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new UiExecutor[]{r0};
        HANDLER = new Handler(Looper.getMainLooper());
    }

    private UiExecutor(String r1, int r2) {
        super(r1, r2);
    }

    public static UiExecutor valueOf(String r1) {
        return (UiExecutor) Enum.valueOf(UiExecutor.class, r1);
    }

    public static UiExecutor[] values() {
        return (UiExecutor[]) $VALUES.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) {
        HANDLER.post(r2);
    }
}
