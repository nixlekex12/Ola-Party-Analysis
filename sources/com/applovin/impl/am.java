package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class am extends xl implements ue.a {
    protected final com.applovin.impl.sdk.ad.b h;
    protected final s2 i;
    private AppLovinAdLoadListener j;
    private final com.applovin.impl.sdk.p k;
    private final Collection l;
    private boolean m;
    protected ExecutorService n;
    protected ExecutorService o;
    protected List p;
    protected String q;

    class a implements e1.a {
        final /* synthetic */ am a;

        a(am r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r5) {
            this.a.h.b(r5);
            com.applovin.impl.sdk.t r0 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            am r1 = this.a;
            r1.c.a(r1.b, "Ad updated with muteImageUri = " + r5);
            return;
        }
    }

    class b implements e1.a {
        final /* synthetic */ am a;

        b(am r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r5) {
            this.a.h.c(r5);
            com.applovin.impl.sdk.t r0 = this.a.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            am r1 = this.a;
            r1.c.a(r1.b, "Ad updated with unmuteImageUri = " + r5);
            return;
        }
    }

    class c implements e1.a {
        final /* synthetic */ e1.a a;
        final /* synthetic */ am b;

        c(am r1, e1.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r6) {
            if (r6 == null) goto L7;
            com.applovin.impl.sdk.t r0 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            am r1 = this.b;
            r1.c.a(r1.b, "Finish caching video for ad #" + this.b.h.getAdIdNumber() + ". Updating ad with cachedVideoURL = " + r6);
        L6:
            this.a.a(r6);
            return;
        L7:
            com.applovin.impl.sdk.t r7 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L10;
            am r8 = this.b;
            r8.c.b(r8.b, "Failed to cache video");
        L10:
            this.b.a(-202);
        }
    }

    class d implements d1.c {
        final /* synthetic */ e a;
        final /* synthetic */ am b;

        d(am r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.d1.c
        public void a(String r1, boolean r2) {
            if (r2 == false) goto L4;
            this.b.a(-203);
            return;
        L4:
            e r3 = this.a;
            if (r3 == null) goto L9;
            r3.a(r1);
            return;
        }
    }

    public interface e {
        void a(String r1);
    }

    am(String r1, com.applovin.impl.sdk.ad.b r2, com.applovin.impl.sdk.k r3, AppLovinAdLoadListener r4) {
        super(r1, r3);
        if (r2 == null) goto L13;
        this.h = r2;
        this.j = r4;
        this.k = r3.D();
        this.l = h();
        this.i = new s2();
        if (((Boolean) r3.a(oj.c1)).booleanValue() == true) goto L7;
        return;
    L7:
        if (StringUtils.isValidString(r2.H()) == false) goto L9;
        String r5 = r2.H();
    L10:
        this.q = r5;
        this.n = r3.l0().a("com.applovin.sdk.caching." + this.q, ((Integer) r3.a(oj.d1)).intValue());
        this.o = r3.l0().a("com.applovin.sdk.caching.html." + this.q, ((Integer) r3.a(oj.e1)).intValue());
        return;
    L9:
        r5 = UUID.randomUUID().toString();
        goto L10
    L13:
        throw new IllegalArgumentException("No ad specified.");
    }

    private Uri a(String r6, String r7) {
        File r0 = this.k.a(zp.a(Uri.parse(r7), this.h.getCachePrefix(), this.a), com.applovin.impl.sdk.k.k());
        if (r0 != null) goto L6;
        return null;
    L6:
        if (this.k.a(r0) == false) goto L11;
        this.i.a(r0.length());
        StringBuilder r8 = new StringBuilder();
    L8:
        r8.append("file://");
        r8.append(r0.getAbsolutePath());
        return Uri.parse(r8.toString());
    L11:
        if (this.k.a(r0, r6 + r7, Arrays.asList(new String[]{r6}), this.i) == false) goto L13;
        r8 = new StringBuilder();
        goto L8
    L13:
        return null;
    }

    private String a(String r1, boolean r2, List r3, boolean r4) {
        if (r2 == false) goto L5;
        return b(r1, r3, r4);
    L5:
        return d(r1, r3, r4);
    }

    public static /* synthetic */ void e(am r0) {
        r0.i();
    }

    private Collection h() {
        HashSet r0 = new HashSet();
        char[] r1 = ((String) this.a.a(oj.X0)).toCharArray();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.add(Character.valueOf(r1[r3]));
        r3 = r3 + 1;
        goto L3
    L5:
        r0.add('\"');
        return r0;
    }

    private /* synthetic */ void i() {
        AppLovinAdLoadListener r0 = this.j;
        if (r0 == null) goto L6;
        r0.adReceived(this.h);
        this.j = null;
        return;
    }

    protected Uri a(Uri r5, String r6) {
        if (r5 == null) goto L5;
        String r7 = r5.toString();
        if (TextUtils.isEmpty(r7) == false) goto L15;
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.a(this.b, "Failed to cache " + r6 + " image");
    L13:
        return null;
    L15:
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.a(this.b, "Caching " + r6 + " image...");
    L18:
        return b(r7);
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "No " + r6 + " image to cache");
    L7:
        return null;
    }

    Uri a(String r10, List r11, boolean r12) {
        String r13 = this.k.a(a(), r10, this.h.getCachePrefix(), r11, r12, this.i);     // Catch: Throwable -> L24
        if (StringUtils.isValidString(r13) == false) goto L20;
        File r14 = this.k.a(r13, a());     // Catch: Throwable -> L24
        if (r14 == null) goto L16;
        Uri r15 = Uri.fromFile(r14);     // Catch: Throwable -> L24
        if (r15 == null) goto L11;
        return r15;
    L11:
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.b(this.b, "Unable to extract Uri from image file");     // Catch: Throwable -> L24
    L13:
        HashMap<String, String> r16 = CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r13);     // Catch: Throwable -> L24
        com.applovin.impl.sdk.o r17 = this.a.B();     // Catch: Throwable -> L24
        com.applovin.impl.sdk.o.b r2 = com.applovin.impl.sdk.o.b.d;     // Catch: Throwable -> L24
        String r3 = "extractUriFromImageFile";
    L14:
        r17.a(r2, r3, r16);     // Catch: Throwable -> L24
        return null;
    L16:
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.b(this.b, "Unable to retrieve File from cached image filename = " + r13);     // Catch: Throwable -> L24
    L18:
        r16 = CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r13);     // Catch: Throwable -> L24
        r17 = this.a.B();     // Catch: Throwable -> L24
        r2 = com.applovin.impl.sdk.o.b.d;     // Catch: Throwable -> L24
        r3 = "retrieveImageFile";
        goto L14
    L20:
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.c.b(this.b, "Failed to cache image: " + r10);     // Catch: Throwable -> L24
    L22:
        this.a.B().a(com.applovin.impl.sdk.o.b.d, "cacheImageResource", CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r10));     // Catch: Throwable -> L24
        return null;
    L24:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L28;
        this.c.a(this.b, "Failed to cache image at url = " + r10, th);
    L28:
        this.a.B().a(this.b, "cacheImageResource", th, CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r10));
        return null;
    }

    protected d1 a(String r10, List r11, e r12) {
        return new d1(r10, this.h, r11, this.i, this.o, this.a, new d(this, r12));
    }

    protected e1 a(String r8, e1.a r9) {
        return new e1(r8, this.h, this.i, this.a, r9);
    }

    protected e1 a(String r12, List r13, boolean r14, e1.a r15) {
        if (TextUtils.isEmpty(r12) == false) goto L10;
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.c.a(this.b, "No video to cache, skipping...");
        return null;
    L14:
        return null;
    L10:
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        this.c.a(this.b, "Caching video " + r12 + "...");
    L13:
        return new e1(r12, this.h, r13, r14, this.i, this.a, new c(this, r15));
    }

    String a(String r2, String r3, boolean r4, List r5, boolean r6) {
        if (StringUtils.isValidString(r3) == false) goto L13;
        String r7 = a(r3, r4, r5, r6);
        if (StringUtils.isValidString(r7) == false) goto L8;
        return r7;
    L8:
        if (TextUtils.isEmpty(r2) == false) goto L13;
        a(-203);
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.b(this.b, "Could not retrieve HTML from: " + r3 + " and HTML source is invalid.");
    L12:
        this.a.B().a(com.applovin.impl.sdk.o.b.d, "retrieveHtmlString", CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r3));
    L13:
        return r2;
    }

    String a(String r13, List r14, com.applovin.impl.sdk.ad.b r15) {
        if (TextUtils.isEmpty(r13) == false) goto L6;
        return r13;
    L6:
        if (((Boolean) this.a.a(oj.Y0)).booleanValue() == false) goto L8;
        StringBuilder r0 = new StringBuilder(r13);
        boolean r1 = r15.shouldCancelHtmlCachingIfShown();
        boolean r2 = r15.I0();
        List r3 = r15.W();
        Iterator r16 = r14.iterator();
    L13:
        if (r16.hasNext() == false) goto L66;
        String r4 = (String) r16.next();
        int r5 = 0;
        int r6 = 0;
    L16:
        if (r5 >= r0.length()) goto L13;
        if (l() == true) goto L19;
        r5 = r0.indexOf(r4, r6);
        if (r5 == (-1)) goto L13;
        int r7 = r0.length();
        int r8 = r5;
    L25:
        if (this.l.contains(Character.valueOf(r0.charAt(r8))) == true) goto L28;
        if (r8 >= r7) goto L28;
        r8 = r8 + 1;
    L28:
        if (r8 <= r5) goto L62;
        if (r8 == r7) goto L62;
        String r9 = r0.substring(r4.length() + r5, r8);
        if (StringUtils.isValidString(r9) == false) goto L57;
        if (r1 == true) goto L34;
    L40:
        if (r2 == true) goto L42;
    L46:
        Uri r10 = a(r4, r9);
        if (r10 == null) goto L49;
        r0.replace(r5, r8, r10.toString());
        r15.a(r10);
        this.i.b();
    L60:
        r6 = r8;
        goto L16
    L49:
        String r11 = r4 + r9;
        if (r3.contains(r11) == false) goto L52;
        a(-203);
        this.m = true;
    L52:
        this.i.a();
        if (com.applovin.impl.sdk.t.a() == false) goto L55;
        this.c.b(this.b, "Failed to cache HTML Resource: " + r11);
    L55:
        this.a.B().a(com.applovin.impl.sdk.o.b.d, "cacheHtmlResource", CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r11));
        goto L60
    L42:
        if (r15.P().equals(r4 + r9) == false) goto L46;
        if (com.applovin.impl.sdk.t.a() == false) goto L60;
        com.applovin.impl.sdk.t r12 = this.c;
        String r17 = this.b;
        StringBuilder r18 = new StringBuilder();
        r18.append("Postponing caching for \"");
        r18.append(r9);
        r9 = "\" video resource";
    L59:
        r18.append(r9);
        r12.a(r17, r18.toString());
        goto L60
    L34:
        if (r15.hasShown() == false) goto L40;
        if (com.applovin.impl.sdk.t.a() == false) goto L38;
        this.c.a(this.b, "Cancelling HTML caching due to ad being shown already");
    L38:
        this.i.c();
        return r13;
    L57:
        if (com.applovin.impl.sdk.t.a() == false) goto L60;
        r12 = this.c;
        r17 = this.b;
        r18 = new StringBuilder();
        r18.append("Skip caching of non-resource ");
    L62:
        if (com.applovin.impl.sdk.t.a() == false) goto L64;
        this.c.b(this.b, "Unable to cache resource; ad HTML is invalid.");
    L64:
        return r13;
    L19:
        return r13;
    L66:
        return r0.toString();
    L8:
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.c.a(this.b, "Resource caching is disabled, skipping cache...");
    L10:
        return r13;
    }

    protected List a(List r3) {
        this.p = r3;
        return this.a.l0().a(r3, this.n);
    }

    void a(int r5) {
        if (this.j != null) goto L5;
    L8:
        g();
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Calling back ad load failed with error code: " + r5);
    L7:
        this.j.failedToReceiveAd(r5);
        this.j = null;
        goto L8
    }

    @Override // com.applovin.impl.ue.a
    public void a(be r3) {
        if (r3.Q().equalsIgnoreCase(this.h.H()) == true) goto L5;
    L8:
        this.a.U().b(this);
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.b(this.b, "Updating flag for timeout...");
    L7:
        g();
        goto L8
    }

    void a(com.applovin.impl.sdk.ad.b r7) {
        String r0 = a(r7.g0(), r7.h0(), r7.N0(), r7.X(), r7.X0());
        if (r7.M0() == true) goto L5;
        return;
    L5:
        if (StringUtils.isValidString(r0) == false) goto L9;
        String r1 = a(r0, r7.X(), r7);
        r7.a(r1);
        this.c.f(this.b, "Ad updated with video button HTML assets cached = " + r1);
        return;
    }

    protected Uri b(String r3) {
        return a(r3, this.h.X(), true);
    }

    protected e1 b(String r3, e1.a r4) {
        return a(r3, this.h.X(), true, r4);
    }

    String b(String r8, List r9, boolean r10) {
        if (StringUtils.isValidString(r8) == false) goto L56;
        Uri r0 = Uri.parse(r8);
        if (r0 != null) goto L59;
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.a(this.b, "Nothing to cache, skipping...");
    L9:
        return null;
    L59:
        File r1 = this.k.a(zp.a(r0, this.h.getCachePrefix(), this.a), a());     // Catch: Throwable -> L52
        if (this.k.a(r1) == true) goto L51;
        if (((Boolean) this.a.a(oj.M)).booleanValue() == true) goto L64;
        InputStream r11 = this.k.a(r8, r9, r10, this.i);     // Catch: Throwable -> L46
        if (r11 == null) goto L40;
        this.k.a(r11, r1);     // Catch: Throwable -> L44
    L43:
        zp.a(r11, this.a);     // Catch: Throwable -> L52
        goto L51
    L40:
        if (com.applovin.impl.sdk.t.a() == false) goto L42;
        this.c.b(this.b, "Failed to load resource: " + r8);     // Catch: Throwable -> L44
    L42:
        this.a.B().a(com.applovin.impl.sdk.o.b.d, "cacheStringResource", CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r8));     // Catch: Throwable -> L44
    L44:
        th = th;
    L48:
        zp.a(r11, this.a);     // Catch: Throwable -> L52
        throw th;     // Catch: Throwable -> L52
    L46:
        th = th;
        r11 = null;
        goto L48
    L64:
        InputStream r12 = this.k.a(r8, r9, r10, this.i);     // Catch: Throwable -> L33
        if (r12 == null) goto L20;
        this.k.a(r12, r1);     // Catch: Throwable -> L26
    L23:
        if (r12 == null) goto L51;
        r12.close();     // Catch: Throwable -> L33
        goto L51
    L20:
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.c.b(this.b, "Failed to load resource: " + r8);     // Catch: Throwable -> L26
    L22:
        this.a.B().a(com.applovin.impl.sdk.o.b.d, "cacheStringResource", CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r8));     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        if (r12 != null) goto L62;
    L32:
        throw th;     // Catch: Throwable -> L33
    L62:
        r12.close();     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        this.c.a(this.b, th);     // Catch: Throwable -> L52
        this.a.B().a(this.b, "cacheStringResource", th);     // Catch: Throwable -> L52
    L51:
        return this.k.e(r1);
    L52:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L56;
        this.c.a(this.b, "Resource at " + r8 + " failed to load.", th);
    L56:
        return null;
    }

    Uri c(String r3) {
        return c(r3, this.h.X(), true);
    }

    Uri c(String r11, List r12, boolean r13) {
        if (StringUtils.isValidString(r11) == true) goto L5;
        return null;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Caching video " + r11 + "...");
    L7:
        String r14 = this.k.a(a(), r11, this.h.getCachePrefix(), r12, r13, this.i);
        if (StringUtils.isValidString(r14) == false) goto L27;
        File r15 = this.k.a(r14, a());
        if (r15 == null) goto L22;
        Uri r16 = Uri.fromFile(r15);
        if (r16 == null) goto L18;
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.c.a(this.b, "Finish caching video for ad #" + this.h.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + r14);
    L16:
        return r16;
    L18:
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        this.c.b(this.b, "Unable to create URI from cached video file = " + r15);
    L20:
        HashMap<String, String> r17 = CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r14);
        com.applovin.impl.sdk.o r18 = this.a.B();
        com.applovin.impl.sdk.o.b r19 = com.applovin.impl.sdk.o.b.d;
        String r0 = "extractUriFromVideoFile";
    L25:
        r18.a(r19, r0, r17);
        return null;
    L22:
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        this.c.b(this.b, "Unable to retrieve File from cached video filename = " + r14);
    L24:
        r17 = CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r14);
        r18 = this.a.B();
        r19 = com.applovin.impl.sdk.o.b.d;
        r0 = "retrieveVideoFile";
        goto L25
    L27:
        if (com.applovin.impl.sdk.t.a() == false) goto L29;
        this.c.b(this.b, "Failed to cache video: " + r11);
    L29:
        this.a.B().a(com.applovin.impl.sdk.o.b.d, "cacheVideo", CollectionUtils.hashMap(RemoteMessageConst.Notification.URL, r11));
        a(-202);
        return null;
    }

    protected String d(String r6, List r7, boolean r8) {
        if (((Boolean) this.a.a(oj.M)).booleanValue() == true) goto L46;
        InputStream r9 = this.k.a(r6, r7, r8, this.i);
        if (r9 != null) goto L42;
        return null;
    L42:
        String r10 = this.k.a(r9);     // Catch: Throwable -> L30
        zp.a(r9, this.a);
        return r10;
    L30:
        th = move-exception;
    L37:
        th = move-exception;
        zp.a(r9, this.a);
        throw th;
    L32:
        if (com.applovin.impl.sdk.t.a() == false) goto L34;
        this.c.a(this.b, "Unknown failure to read input stream.", th);     // Catch: Throwable -> L37
    L34:
        this.a.B().a(this.b, "readInputStreamAsString", th);     // Catch: Throwable -> L37
        zp.a(r9, this.a);
        return null;
    L46:
        InputStream r11 = this.k.a(r6, r7, r8, this.i);     // Catch: Throwable -> L18
        if (r11 != null) goto L47;
        if (r11 == null) goto L8;
        r11.close();     // Catch: Throwable -> L18
    L8:
        return null;
    L47:
        String r12 = this.k.a(r11);     // Catch: Throwable -> L12
        r11.close();     // Catch: Throwable -> L18
        return r12;
    L12:
        th = move-exception;
        r11.close();     // Catch: Throwable -> L15
    L17:
        throw th;     // Catch: Throwable -> L18
    L15:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.c.a(this.b, "Unknown failure to read input stream.", th);
    L22:
        this.c.a(this.b, th);
        this.a.B().a(this.b, "readInputStreamAsString", th);
        return null;
    }

    protected List e() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Caching mute images...");
    L5:
        ArrayList r0 = new ArrayList();
        if (this.h.L() == null) goto L9;
        r0.add(a(this.h.L().toString(), new a(this)));
    L9:
        if (this.h.e0() == null) goto L11;
        r0.add(a(this.h.e0().toString(), new b(this)));
    L11:
        return r0;
    }

    void f() {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "Rendered new ad:" + this.h);
    L5:
        AppLovinSdkUtils.runOnUiThread(new kt(this));
    }

    protected void g() {
        this.m = true;
        List r1 = this.p;
        if (r1 != null) goto L5;
    L10:
        ExecutorService r0 = this.n;
        if (r0 == null) goto L13;
        r0.shutdown();
        this.n = null;
    L13:
        ExecutorService r2 = this.o;
        if (r2 == null) goto L18;
        r2.shutdown();
        this.o = null;
        return;
    L18:
        return;
    L5:
        if (r1.isEmpty() == true) goto L10;
        Iterator r3 = this.p.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        ((c1) r3.next()).a(true);
        goto L8
    }

    void j() {
        if (x3.f() == false) goto L6;
        return;
    L6:
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.b, "Caching mute images...");
    L8:
        Uri r0 = a(this.h.L(), "mute");
        if (r0 == null) goto L11;
        this.h.b(r0);
    L11:
        Uri r1 = a(this.h.e0(), "unmute");
        if (r1 == null) goto L15;
        this.h.c(r1);
    L15:
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        this.c.a(this.b, "Ad updated with muteImageFilename = " + this.h.L() + ", unmuteImageFilename = " + this.h.e0());
        return;
    }

    protected void k() {
        this.a.U().b(this);
        ExecutorService r0 = this.n;
        if (r0 == null) goto L5;
        r0.shutdown();
        this.n = null;
    L5:
        ExecutorService r1 = this.o;
        if (r1 == null) goto L9;
        r1.shutdown();
        this.o = null;
        return;
    }

    protected boolean l() {
        return this.m;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.h.a1() == true) goto L5;
        return;
    L5:
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.c.a(this.b, "Subscribing to timeout events...");
    L7:
        this.a.U().a(this);
    }
}
