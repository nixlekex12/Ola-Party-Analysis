package com.yy.base.keyevent;

import android.os.SystemClock;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes5.dex */
public class OwnKeyEvent extends KeyEvent {
    public OwnKeyEvent(int r1, int r2) {
        super(r1, r2);
    }

    public OwnKeyEvent(int r10, int r11, boolean r12) {
        long r1 = SystemClock.uptimeMillis();
        long r3 = SystemClock.uptimeMillis();
        if (r12 == false) goto L5;
        int r8 = 65;
    L6:
        super(r1, r3, r10, r11, 1, r8);
        return;
    L5:
        r8 = 0;
        goto L6
    }

    public OwnKeyEvent(long r1, long r3, int r5, int r6, int r7) {
        super(r1, r3, r5, r6, r7);
    }

    public OwnKeyEvent(long r1, long r3, int r5, int r6, int r7, int r8) {
        super(r1, r3, r5, r6, r7, r8);
    }

    public OwnKeyEvent(long r1, long r3, int r5, int r6, int r7, int r8, int r9, int r10) {
        super(r1, r3, r5, r6, r7, r8, r9, r10);
    }

    public OwnKeyEvent(long r1, long r3, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        super(r1, r3, r5, r6, r7, r8, r9, r10, r11);
    }

    public OwnKeyEvent(long r1, long r3, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12) {
        super(r1, r3, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public OwnKeyEvent(long r1, String r3, int r4, int r5) {
        super(r1, r3, r4, r5);
    }

    public OwnKeyEvent(KeyEvent r1) {
        super(r1);
    }
}
