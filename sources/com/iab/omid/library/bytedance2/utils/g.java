package com.iab.omid.library.bytedance2.utils;

import android.text.TextUtils;
import com.iab.omid.library.bytedance2.Omid;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    public static void a() {
        if (Omid.isActive() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public static void a(Owner r2, CreativeType r3, ImpressionType r4) {
        if (r2 == Owner.NONE) goto L20;
        if (r3 != CreativeType.DEFINED_BY_JAVASCRIPT) goto L12;
        if (r2 != Owner.NATIVE) goto L12;
        throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
    L12:
        if (r4 == ImpressionType.DEFINED_BY_JAVASCRIPT) goto L14;
        return;
    L14:
        if (r2 == Owner.NATIVE) goto L17;
        return;
    L17:
        throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
    L20:
        throw new IllegalArgumentException("Impression owner is none");
    }

    public static void a(com.iab.omid.library.bytedance2.adsession.a r0) {
        d(r0);
        b(r0);
    }

    public static void a(Object r0, String r1) {
        if (r0 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r1);
    }

    public static void a(String r0, int r1, String r2) {
        if (r0.length() > r1) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(r2);
    }

    public static void a(String r0, String r1) {
        if (TextUtils.isEmpty(r0) == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(r1);
    }

    public static void b(com.iab.omid.library.bytedance2.adsession.a r1) {
        if (r1.g() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("AdSession is finished");
    }

    public static void c(com.iab.omid.library.bytedance2.adsession.a r1) {
        if (r1.j() == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("AdSession is started");
    }

    private static void d(com.iab.omid.library.bytedance2.adsession.a r1) {
        if (r1.j() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("AdSession is not started");
    }

    public static void e(com.iab.omid.library.bytedance2.adsession.a r1) {
        if (r1.h() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Impression event is not expected from the Native AdSession");
    }

    public static void f(com.iab.omid.library.bytedance2.adsession.a r1) {
        if (r1.i() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
    }

    public static void g(com.iab.omid.library.bytedance2.adsession.a r1) {
        if (r1.getAdSessionStatePublisher().c() != null) goto L6;
        return;
    L6:
        throw new IllegalStateException("AdEvents already exists for AdSession");
    }

    public static void h(com.iab.omid.library.bytedance2.adsession.a r1) {
        if (r1.getAdSessionStatePublisher().d() != null) goto L6;
        return;
    L6:
        throw new IllegalStateException("MediaEvents already exists for AdSession");
    }
}
