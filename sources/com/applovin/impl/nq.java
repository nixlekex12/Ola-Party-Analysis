package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.huawei.hms.framework.common.ExceptionCode;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class nq {
    private static final DateFormat a = null;
    private static final Random b = null;

    static {
        a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        b = new Random(System.currentTimeMillis());
    }

    public static Uri a(String r5, long r6, Uri r8, gq r9, com.applovin.impl.sdk.k r10) {
        if (URLUtil.isValidUrl(r5) == true) goto L21;
        r10.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        r10.L().b("VastUtils", "Unable to replace macros in invalid URL string.");
    L20:
        return null;
    L21:
        String r11 = Integer.toString(r9.b());     // Catch: Throwable -> L11
        String r12 = r5.replace("[ERRORCODE]", r11).replace("[REASON]", r11);     // Catch: Throwable -> L11
        if (r6 < 0) goto L7;
        r12 = r12.replace("[CONTENTPLAYHEAD]", a(r6));     // Catch: Throwable -> L11
    L7:
        if (r8 == null) goto L9;
        r12 = r12.replace("[ASSETURI]", r8.toString());     // Catch: Throwable -> L11
    L9:
        return Uri.parse(r12.replace("[CACHEBUSTING]", a()).replace("[TIMESTAMP]", b()));
    L11:
        th = move-exception;
        r10.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        r10.L().a("VastUtils", "Unable to replace macros in URL string " + r5, th);
    L15:
        r10.B().a("VastUtils", th);
        return null;
    }

    private static String a() {
        return Integer.toString(b.nextInt(89999999) + ExceptionCode.CRASH_EXCEPTION);
    }

    private static String a(long r9) {
        if (r9 <= 0) goto L6;
        TimeUnit r0 = TimeUnit.SECONDS;
        long r1 = r0.toHours(r9);
        long r3 = r0.toMinutes(r9);
        TimeUnit r2 = TimeUnit.MINUTES;
        long r4 = r3 % r2.toSeconds(1);
        long r10 = r9 % r2.toSeconds(1);
        return String.format(Locale.US, "%02d:%02d:%02d.000", new Object[]{Long.valueOf(r1), Long.valueOf(r4), Long.valueOf(r10)});
    L6:
        return "00:00:00.000";
    }

    public static String a(fq r1) {
        if (r1 == null) goto L12;
        List r0 = r1.a();
        int r2 = r1.a().size();
        if (r2 <= 0) goto L9;
        fs r3 = ((fs) r0.get(r2 - 1)).b("VASTAdTagURI");
        if (r3 != null) goto L8;
        return null;
    L8:
        return r3.d();
    L9:
        return null;
    L12:
        throw new IllegalArgumentException("Unable to get resolution uri string for fetching the next wrapper or inline response in the chain");
    }

    public static String a(fs r0, String r1, String r2) {
        fs r3 = r0.c(r1);
        if (r3 == null) goto L7;
        String r4 = r3.d();
        if (StringUtils.isValidString(r4) == false) goto L7;
        return r4;
    L7:
        return r2;
    }

    private static Set a(fq r5, com.applovin.impl.sdk.k r6) {
        if (r5 == null) goto L19;
        List r0 = r5.a();
        Set r1 = new HashSet(r0.size());
        Iterator r2 = r0.iterator();
    L5:
        if (r2.hasNext() == false) goto L15;
        fs r3 = (fs) r2.next();
        fs r4 = r3.b("Wrapper");
        if (r4 != null) goto L11;
        r4 = r3.b("InLine");
    L11:
        if (r4 == null) goto L13;
        List r7 = r4.a("Error");
    L14:
        r1 = a(r1, r7, r5, r6);
        goto L5
    L13:
        r7 = r3.a("Error");
        goto L14
    L15:
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        r6.L().a("VastUtils", "Retrieved " + r1.size() + " top level error trackers: " + r1);
    L18:
        return r1;
    L19:
        return null;
    }

    private static Set a(Set r1, List r2, fq r3, com.applovin.impl.sdk.k r4) {
        if (r2 == null) goto L9;
        Iterator r5 = r2.iterator();
    L5:
        if (r5.hasNext() == false) goto L9;
        lq r0 = lq.a((fs) r5.next(), r3, r4);
        if (r0 == null) goto L5;
        r1.add(r0);
    L9:
        return r1;
    }

    public static void a(fq r0, AppLovinAdLoadListener r1, gq r2, int r3, com.applovin.impl.sdk.k r4) {
        if (r4 == null) goto L8;
        if (r1 == null) goto L5;
        r1.failedToReceiveAd(r3);
    L5:
        a(a(r0, r4), r2, r4);
        return;
    L8:
        throw new IllegalArgumentException("Unable to handle failure. No sdk specified.");
    }

    public static void a(fs r5, Map r6, fq r7, com.applovin.impl.sdk.k r8) {
        if (r8 == null) goto L34;
        if (r5 != null) goto L9;
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L48;
        r8.L().b("VastUtils", "Unable to render event trackers; null node provided");
        return;
    L48:
        return;
    L9:
        if (r6 != null) goto L14;
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L49;
        r8.L().b("VastUtils", "Unable to render event trackers; null event trackers provided");
        return;
    L49:
        return;
    L14:
        fs r9 = r5.c("TrackingEvents");
        if (r9 == null) goto L32;
        List r10 = r9.a("Tracking");
        if (r10 == null) goto L50;
        Iterator r11 = r10.iterator();
    L20:
        if (r11.hasNext() == false) goto L51;
        fs r1 = (fs) r11.next();
        String r2 = (String) r1.a().get("event");
        if (StringUtils.isValidString(r2) == true) goto L23;
        r8.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        r8.L().b("VastUtils", "Could not find event for tracking node = " + r1);
        goto L20
    L23:
        lq r3 = lq.a(r1, r7, r8);
        if (r3 == null) goto L20;
        Set r4 = (Set) r6.get(r2);
        if (r4 != null) goto L27;
        HashSet r12 = new HashSet();
        r12.add(r3);
        r6.put(r2, r12);
        goto L20
    L27:
        r4.add(r3);
        goto L20
    L51:
        return;
    L50:
        return;
    L32:
        return;
    L34:
        throw new IllegalArgumentException("Unable to render event trackers. No sdk specified.");
    }

    public static void a(List r1, Set r2, fq r3, com.applovin.impl.sdk.k r4) {
        if (r4 == null) goto L22;
        if (r1 != null) goto L9;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L28;
        r4.L().b("VastUtils", "Unable to render trackers; null nodes provided");
        return;
    L28:
        return;
    L9:
        if (r2 != null) goto L14;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L29;
        r4.L().b("VastUtils", "Unable to render trackers; null trackers provided");
        return;
    L29:
        return;
    L14:
        Iterator r5 = r1.iterator();
    L16:
        if (r5.hasNext() == false) goto L20;
        lq r0 = lq.a((fs) r5.next(), r3, r4);
        if (r0 == null) goto L16;
        r2.add(r0);
        goto L16
    L20:
        return;
    L22:
        throw new IllegalArgumentException("Unable to render trackers. No sdk specified.");
    }

    public static void a(Set r7, long r8, Uri r10, gq r11, com.applovin.impl.sdk.k r12) {
        if (r12 == null) goto L14;
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isEmpty() == true) goto L20;
        Iterator r9 = r7.iterator();
    L8:
        if (r9.hasNext() == false) goto L21;
        Uri r0 = a(((lq) r9.next()).b(), r8, r10, r11, r12);
        if (r0 == null) goto L8;
        r12.Z().a(com.applovin.impl.sdk.network.d.b().d(r0.toString()).a(false).a(), false);
        goto L8
    L21:
        return;
    L20:
        return;
    L14:
        throw new IllegalArgumentException("Unable to fire trackers. No sdk specified.");
    }

    public static void a(Set r6, gq r7, com.applovin.impl.sdk.k r8) {
        a(r6, -1, null, r7, r8);
    }

    public static void a(Set r6, com.applovin.impl.sdk.k r7) {
        a(r6, -1, null, gq.b, r7);
    }

    public static boolean a(bq r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        eq r3 = r2.e1();
        if (r3 == null) goto L15;
        jq r4 = r3.d();
        if (r4 != null) goto L10;
        return false;
    L10:
        if (r4.b() == null) goto L12;
    L13:
        return true;
    L12:
        if (StringUtils.isValidString(r4.a()) == true) goto L13;
        return false;
    L15:
        return false;
    }

    public static boolean a(fs r1) {
        if (r1 == null) goto L9;
        if (r1.b("InLine") == null) goto L6;
        return true;
    L6:
        return false;
    L9:
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains an inline response");
    }

    private static String b() {
        DateFormat r0 = a;
        r0.setTimeZone(TimeZone.getDefault());
        return r0.format(new Date());
    }

    public static boolean b(bq r1) {
        if (r1 != null) goto L5;
        return false;
    L5:
        oq r2 = r1.o1();
        if (r2 == null) goto L13;
        List r3 = r2.f();
        if (r3 != null) goto L10;
        return false;
    L10:
        if (r3.isEmpty() == true) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    }

    public static boolean b(fs r1) {
        if (r1 == null) goto L9;
        if (r1.b("Wrapper") == null) goto L6;
        return true;
    L6:
        return false;
    L9:
        throw new IllegalArgumentException("Unable to check if a given XmlNode contains a wrapper response");
    }

    public static gq c(bq r2) {
        if (b(r2) == false) goto L5;
    L8:
        return null;
    L5:
        if (a(r2) == true) goto L8;
        return gq.h;
    }
}
