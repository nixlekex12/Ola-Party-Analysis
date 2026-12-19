package com.applovin.impl;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class oq {
    private List a;
    private List b;
    private int c;
    private Uri d;
    private final Set e;
    private hq f;
    private final Map g;

    private oq(fq r2) {
        this.a = Collections.emptyList();
        this.b = Collections.emptyList();
        this.e = new HashSet();
        this.g = new HashMap();
        this.b = r2.f();
    }

    private static /* synthetic */ int a(pq r2, pq r3) {
        return Long.compare(r2.a(), r3.a());
    }

    private static int a(String r8, com.applovin.impl.sdk.k r9) {
        List<String> r1 = CollectionUtils.explode(r8, ":");     // Catch: Throwable -> L8
        if (r1.size() != 3) goto L11;
        return (int) ((TimeUnit.HOURS.toSeconds(StringUtils.parseInt(r1.get(0))) + TimeUnit.MINUTES.toSeconds(StringUtils.parseInt(r1.get(1)))) + ((long) StringUtils.parseInt(r1.get(2))));
    L11:
        return 0;
    L8:
        r9.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L11;
        r9.L().b("VastVideoCreative", "Unable to parse duration from \"" + r8 + "\"");
        goto L11
    }

    public static oq a(fs r4, oq r5, fq r6, com.applovin.impl.sdk.k r7) {
        if (r4 == null) goto L61;
        if (r6 == null) goto L59;
        if (r7 == null) goto L57;
        if (r5 != null) goto L9;
        r5 = new oq(r6);     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L54;
        r7.L().a("VastVideoCreative", "Error occurred while initializing", th);
    L54:
        r7.B().a("VastVideoCreative", th);
        return null;
    L9:
        if (r5.c != 0) goto L15;
        fs r0 = r4.c("Duration");     // Catch: Throwable -> L50
        if (r0 == null) goto L15;
        int r1 = a(r0.d(), r7);     // Catch: Throwable -> L50
        if (r1 <= 0) goto L15;
        r5.c = r1;     // Catch: Throwable -> L50
    L15:
        fs r2 = r4.c("MediaFiles");     // Catch: Throwable -> L50
        if (r2 == null) goto L25;
        List r3 = a(r2, r7);     // Catch: Throwable -> L50
        if (r3 == null) goto L25;
        if (r3.size() <= 0) goto L25;
        List r8 = r5.a;     // Catch: Throwable -> L50
        if (r8 == null) goto L24;
        r3.addAll(r8);     // Catch: Throwable -> L50
    L24:
        r5.a = r3;     // Catch: Throwable -> L50
    L25:
        fs r9 = r4.c("VideoClicks");     // Catch: Throwable -> L50
        if (r9 != null) goto L28;
    L35:
        fs r10 = r4.c("Icons");     // Catch: Throwable -> L50
        if (r10 == null) goto L48;
        fs r11 = r10.c("Icon");     // Catch: Throwable -> L50
        hq r12 = hq.a(r11, r7);     // Catch: Throwable -> L50
        if (r12 == null) goto L48;
        fs r13 = r11.c("IconClicks");     // Catch: Throwable -> L50
        if (r13 == null) goto L44;
        List r14 = r13.a("IconClickTracking");     // Catch: Throwable -> L50
        if (r14 == null) goto L44;
        nq.a(r14, r12.a, r6, r7);     // Catch: Throwable -> L50
    L44:
        List r15 = r11.a("IconViewTracking");     // Catch: Throwable -> L50
        if (r15 == null) goto L47;
        nq.a(r15, r12.b, r6, r7);     // Catch: Throwable -> L50
    L47:
        r5.f = r12;     // Catch: Throwable -> L50
    L48:
        nq.a(r4, r5.g, r6, r7);     // Catch: Throwable -> L50
        return r5;
    L28:
        if (r5.d != null) goto L34;
        fs r16 = r9.c("ClickThrough");     // Catch: Throwable -> L50
        if (r16 == null) goto L34;
        String r17 = r16.d();     // Catch: Throwable -> L50
        if (StringUtils.isValidString(r17) == false) goto L34;
        r5.d = Uri.parse(r17);     // Catch: Throwable -> L50
    L34:
        nq.a(r9.a("ClickTracking"), r5.e, r6, r7);     // Catch: Throwable -> L50
        goto L35
    L57:
        throw new IllegalArgumentException("No sdk specified.");
    L59:
        throw new IllegalArgumentException("No context specified.");
    L61:
        throw new IllegalArgumentException("No node specified.");
    }

    private static List a(fs r9, com.applovin.impl.sdk.k r10) {
        List r11 = r9.a("MediaFile");
        ArrayList r1 = new ArrayList(r11.size());
        List<String> r2 = CollectionUtils.explode((String) r10.a(oj.S4));
        List<String> r3 = CollectionUtils.explode((String) r10.a(oj.R4));
        Iterator r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L28;
        pq r4 = pq.a((fs) r12.next(), r10);
        if (r4 == null) goto L4;
        String r5 = r4.b();     // Catch: Throwable -> L24
        if (StringUtils.isValidString(r5) == false) goto L14;
        if (r2.contains(r5) == true) goto L14;
    L12:
        r1.add(r4);     // Catch: Throwable -> L24
    L14:
        if (((Boolean) r10.a(oj.T4)).booleanValue() == false) goto L20;
        String r6 = MimeTypeMap.getFileExtensionFromUrl(r4.d().toString());     // Catch: Throwable -> L24
        if (StringUtils.isValidString(r6) == false) goto L20;
        if (r3.contains(r6) == false) goto L12;
    L20:
        r10.L();     // Catch: Throwable -> L24
        if (com.applovin.impl.sdk.t.a() == false) goto L4;
        r10.L().k("VastVideoCreative", "Video file not supported: " + r4);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        r10.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L4;
        r10.L().a("VastVideoCreative", "Failed to validate video file: " + r4, th);
        goto L4
    L28:
        return r1;
    }

    public static /* synthetic */ int b(pq r0, pq r1) {
        return a(r0, r1);
    }

    public pq a(long r9) {
        List r0 = this.a;
        pq r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() == 0) goto L48;
        List r2 = new ArrayList(3);
        Iterator r3 = this.b.iterator();
    L9:
        if (r3.hasNext() == false) goto L21;
        String r4 = (String) r3.next();
        Iterator r5 = this.a.iterator();
    L12:
        if (r5.hasNext() == false) goto L19;
        pq r6 = (pq) r5.next();
        String r7 = r6.b();
        if (StringUtils.isValidString(r7) == false) goto L12;
        if (r4.equalsIgnoreCase(r7) == false) goto L12;
        r2.add(r6);
        goto L12
    L19:
        if (r2.isEmpty() == true) goto L9;
    L21:
        if (r2.isEmpty() == false) goto L24;
        r2 = this.a;
    L24:
        Collections.sort(r2, new a20());
        Iterator r8 = r2.iterator();
    L26:
        if (r8.hasNext() == false) goto L31;
        pq r10 = (pq) r8.next();
        if (r10.a() > r9) goto L31;
        r1 = r10;
    L31:
        if (r1 == null) goto L34;
        return r1;
    L34:
        return (pq) r2.get(0);
    L48:
        return null;
    }

    public Set a() {
        return this.e;
    }

    public Uri b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public Map d() {
        return this.g;
    }

    public hq e() {
        return this.f;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof oq) == true) goto L8;
        return false;
    L8:
        oq r6 = (oq) r5;
        if (this.c == r6.c) goto L11;
        return false;
    L11:
        List r1 = this.a;
        if (r1 == null) goto L17;
        if (r1.equals(r6.a) == false) goto L18;
    L19:
        Uri r2 = this.d;
        if (r2 == null) goto L25;
        if (r2.equals(r6.d) == false) goto L26;
    L27:
        Set r3 = this.e;
        if (r3 == null) goto L33;
        if (r3.equals(r6.e) == false) goto L34;
    L35:
        Map r4 = this.g;
        Map r7 = r6.g;
        if (r4 != null) goto L42;
        if (r7 == null) goto L43;
        return false;
    L43:
        return true;
    L42:
        return r4.equals(r7);
    L34:
        return false;
    L33:
        if (r6.e == null) goto L35;
    L26:
        return false;
    L25:
        if (r6.d == null) goto L27;
    L18:
        return false;
    L17:
        if (r6.a == null) goto L19;
        goto L18
    }

    public List f() {
        return this.a;
    }

    public int hashCode() {
        List r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = ((r2 * 31) + this.c) * 31;
        Uri r4 = this.d;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        Set r7 = this.e;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        Map r10 = this.g;
        if (r10 == null) goto L18;
        r1 = r10.hashCode();
    L18:
        return r9 + r1;
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "VastVideoCreative{videoFiles=" + this.a + ", durationSeconds=" + this.c + ", destinationUri=" + this.d + ", clickTrackers=" + this.e + ", eventTrackers=" + this.g + ", industryIcon=" + this.f + '}';
    }
}
