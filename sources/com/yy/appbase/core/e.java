package com.yy.appbase.core;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class e extends b {
    public static final int AFTER_STARTUP_ONE_SECOND = 0;
    private boolean hasHandleAfterStartupOneSecond;

    static {
        AFTER_STARTUP_ONE_SECOND = c.generateEventID();
    }

    public e() {
    }

    public void afterStartupOneSecond() {
    }

    @Override // com.yy.appbase.core.b, com.yy.appbase.core.c
    public void handleTimeEvent(int r2) {
        if (AFTER_STARTUP_ONE_SECOND == r2) goto L5;
        super.handleTimeEvent(r2);
        return;
    L5:
        if (this.hasHandleAfterStartupOneSecond == true) goto L9;
        this.hasHandleAfterStartupOneSecond = true;
        afterStartupOneSecond();
        return;
    }

    @Override // com.hgrouter.lifecycle.h
    public void onAppStartupDelay1s() {
        super.onAppStartupDelay1s();
        afterStartupOneSecond();
    }
}
