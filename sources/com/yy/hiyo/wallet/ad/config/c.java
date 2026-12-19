package com.yy.hiyo.wallet.ad.config;

import com.yy.base.env.l;
import com.yy.socialplatformbase.data.AdPlatform;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    static e a(int r1, int r2) {
        return e.q().w(r1).r(b(r2)).v(0).x(0).t();
    }

    private static List<f> b(int r1) {
        if (r1 != AdvertiseType.motivation.getValue()) goto L7;
        return f();
    L7:
        if (r1 != AdvertiseType.smallBanner.getValue()) goto L11;
        return e();
    L11:
        if (r1 == AdvertiseType.AppOpen.getValue()) goto L13;
        return null;
    L13:
        return d();
    }

    private static f c(String r1, AdvertiseType r2, AdPlatform r3) {
        f r0 = new f();
        r0.f(r1);
        r0.g(r2);
        r0.h(r3);
        return r0;
    }

    private static List<f> d() {
        if (l.F() == true) goto L6;
        return null;
    L6:
        ArrayList r0 = new ArrayList();
        r0.add(c("ca-app-pub-3940256099942544/3419835294", AdvertiseType.AppOpen, AdPlatform.google));
        return r0;
    }

    private static List<f> e() {
        ArrayList r0 = new ArrayList();
        AdvertiseType r1 = AdvertiseType.smallBanner;
        r0.add(c("ca-app-pub-9161924326164168/6829207129", r1, AdPlatform.google));
        r0.add(c("268956427276777_270637120442041", r1, AdPlatform.facebook));
        return r0;
    }

    private static List<f> f() {
        ArrayList r0 = new ArrayList();
        AdvertiseType r1 = AdvertiseType.motivation;
        r0.add(c("268956427276777_285657855606634", r1, AdPlatform.facebook));
        if (com.yy.base.g.f == true) goto L5;
    L7:
        AdPlatform r2 = AdPlatform.google;
        String r3 = "ca-app-pub-9161924326164168/8653721770";
    L8:
        r0.add(c(r3, r1, r2));
        r0.add(c("test_rewarded", r1, AdPlatform.unity));
        return r0;
    L5:
        if (com.yy.base.utils.g.e() == false) goto L7;
        r2 = AdPlatform.google;
        r3 = "ca-app-pub-3940256099942544/5224354917";
        goto L8
    }
}
