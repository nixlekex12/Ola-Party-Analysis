package com.zing.zalo.zalosdk.core.exception;

/* JADX INFO: loaded from: classes10.dex */
public class InitializedException extends RuntimeException {
    public InitializedException() {
        super("Missing call ZingAnalyticsManager.getInstance().init(application, appID) in Application ");
    }

    public InitializedException(String r1) {
        super(r1);
    }
}
