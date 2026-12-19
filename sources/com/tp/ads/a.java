package com.tp.ads;

import com.tp.adx.sdk.bean.InnerAdMediaInfo;

/* JADX INFO: loaded from: classes4.dex */
public interface a {

    /* JADX INFO: renamed from: com.tp.ads.a$a, reason: collision with other inner class name */
    public interface InterfaceC0633a {
    }

    void addCallback(InterfaceC0633a r1);

    void loadAd(InnerAdMediaInfo r1, Object r2);

    void pauseAd(InnerAdMediaInfo r1);

    void playAd(InnerAdMediaInfo r1);

    void release();

    void stopAd(InnerAdMediaInfo r1);
}
