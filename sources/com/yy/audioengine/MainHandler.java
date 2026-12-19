package com.yy.audioengine;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
public class MainHandler extends Handler {
    private static volatile MainHandler instance;

    private MainHandler() {
        super(Looper.getMainLooper());
    }

    public static MainHandler getInstance() {
        if (instance != null) goto L15;
        monitor-enter(MainHandler.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new MainHandler();     // Catch: Throwable -> L11
    L9:
        monitor-exit(MainHandler.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }
}
