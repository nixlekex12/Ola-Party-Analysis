package com.yy.appbase.core;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class b extends c {
    public static final int AFTER_STARTUP_FIVE_SECOND = 0;
    public static final int AFTER_STARTUP_TEN_SECOND = 0;
    public static final int AFTER_STARTUP_THREE_SECOND = 0;
    private boolean hasHandleAfterStartupFiveSecond;
    private boolean hasHandleAfterStartupTenSecond;
    private boolean hasHandleAfterStartupThreeSecond;

    static {
        AFTER_STARTUP_THREE_SECOND = c.generateEventID();
        AFTER_STARTUP_FIVE_SECOND = c.generateEventID();
        AFTER_STARTUP_TEN_SECOND = c.generateEventID();
    }

    public b() {
    }

    public void afterStartupFiveSecond() {
    }

    public void afterStartupTenSecond() {
    }

    public void afterStartupThreeSecond() {
    }

    @Override // com.yy.appbase.core.c
    public void handleTimeEvent(int r3) {
        if (AFTER_STARTUP_THREE_SECOND != r3) goto L8;
        if (this.hasHandleAfterStartupThreeSecond == true) goto L19;
        this.hasHandleAfterStartupThreeSecond = true;
        afterStartupThreeSecond();
        return;
    L19:
        return;
    L8:
        if (AFTER_STARTUP_FIVE_SECOND != r3) goto L13;
        if (this.hasHandleAfterStartupFiveSecond == true) goto L21;
        this.hasHandleAfterStartupFiveSecond = true;
        afterStartupFiveSecond();
        return;
    L21:
        return;
    L13:
        if (AFTER_STARTUP_TEN_SECOND == r3) goto L15;
        super.handleTimeEvent(r3);
        return;
    L15:
        if (this.hasHandleAfterStartupTenSecond == true) goto L23;
        this.hasHandleAfterStartupTenSecond = true;
        afterStartupTenSecond();
        return;
    }

    @Override // com.hgrouter.lifecycle.h
    public void onAppStartupDelay10s() {
        super.onAppStartupDelay10s();
        afterStartupTenSecond();
    }

    @Override // com.hgrouter.lifecycle.h
    public void onAppStartupDelay3s() {
        super.onAppStartupDelay3s();
        afterStartupThreeSecond();
    }

    @Override // com.hgrouter.lifecycle.h
    public void onAppStartupDelay5s() {
        super.onAppStartupDelay5s();
        afterStartupFiveSecond();
    }
}
