package com.yy.appbase.core;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class d extends e {
    public static final int AFTER_STARTUP = 0;
    private boolean hasHandleAfterStartup;

    static {
        AFTER_STARTUP = c.generateEventID();
    }

    public d() {
    }

    public void afterStartup() {
    }

    @Override // com.yy.appbase.core.e, com.yy.appbase.core.b, com.yy.appbase.core.c
    public void handleTimeEvent(int r2) {
        if (AFTER_STARTUP == r2) goto L5;
        super.handleTimeEvent(r2);
        return;
    L5:
        if (this.hasHandleAfterStartup == true) goto L9;
        this.hasHandleAfterStartup = true;
        afterStartup();
        return;
    }

    @Override // com.hgrouter.lifecycle.h
    public void onAppStartup() {
        super.onAppStartup();
        afterStartup();
    }
}
