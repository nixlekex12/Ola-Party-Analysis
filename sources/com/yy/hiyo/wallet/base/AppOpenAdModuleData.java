package com.yy.hiyo.wallet.base;

/* JADX INFO: loaded from: classes9.dex */
public final class AppOpenAdModuleData extends com.yy.base.event.kvo.e {
    private boolean isColdStart;
    private boolean isWaitToShow;

    public AppOpenAdModuleData() {
        this.isColdStart = true;
    }

    public final boolean isColdStart() {
        return this.isColdStart;
    }

    public final boolean isWaitToShow() {
        return this.isWaitToShow;
    }

    public final void setColdStart(boolean r1) {
        this.isColdStart = r1;
    }

    public final void setWaitToShow(boolean r1) {
        this.isWaitToShow = r1;
    }
}
