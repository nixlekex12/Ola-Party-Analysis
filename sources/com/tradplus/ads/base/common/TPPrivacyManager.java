package com.tradplus.ads.base.common;

import android.content.Context;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.network.TPRequestManager;

/* JADX INFO: loaded from: classes4.dex */
public class TPPrivacyManager {
    private static TPPrivacyManager instance;

    public interface OnPrivacyRegionListener {
        void onFailed();

        void onSuccess(boolean r1, boolean r2, boolean r3);
    }

    public TPPrivacyManager() {
    }

    public static TPPrivacyManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TPPrivacyManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TPPrivacyManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPPrivacyManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public void checkCurrentArea(Context r3, final OnPrivacyRegionListener r4) {
        GlobalTradPlus.getInstance().refreshContext(r3);
        TPRequestManager.getInstance().requestPrivacy(r3, new AnonymousClass1(this, r4));
    }
}
