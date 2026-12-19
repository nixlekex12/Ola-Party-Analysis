package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class bq extends com.applovin.impl.sdk.ad.b {
    private final String l;
    private final String m;
    private final kq n;
    private final long o;
    private final oq p;
    private final eq q;
    private final String r;
    private final dq s;
    private final og t;
    private final Set u;
    private final Set v;

    static /* synthetic */ class a {
    }

    public static class b {
        private JSONObject a;
        private JSONObject b;
        private com.applovin.impl.sdk.k c;
        private long d;
        private String e;
        private String f;
        private kq g;
        private oq h;
        private eq i;
        private dq j;
        private Set k;
        private Set l;

        public b() {
        }

        static /* synthetic */ JSONObject a(b r0) {
            return r0.a;
        }

        static /* synthetic */ JSONObject b(b r0) {
            return r0.b;
        }

        static /* synthetic */ Set c(b r0) {
            return r0.l;
        }

        static /* synthetic */ long d(b r2) {
            return r2.d;
        }

        static /* synthetic */ com.applovin.impl.sdk.k e(b r0) {
            return r0.c;
        }

        static /* synthetic */ String f(b r0) {
            return r0.e;
        }

        static /* synthetic */ kq g(b r0) {
            return r0.g;
        }

        static /* synthetic */ String h(b r0) {
            return r0.f;
        }

        static /* synthetic */ oq i(b r0) {
            return r0.h;
        }

        static /* synthetic */ eq j(b r0) {
            return r0.i;
        }

        static /* synthetic */ dq k(b r0) {
            return r0.j;
        }

        static /* synthetic */ Set l(b r0) {
            return r0.k;
        }

        public b a(long r1) {
            this.d = r1;
            return this;
        }

        public b a(dq r1) {
            this.j = r1;
            return this;
        }

        public b a(eq r1) {
            this.i = r1;
            return this;
        }

        public b a(kq r1) {
            this.g = r1;
            return this;
        }

        public b a(oq r1) {
            this.h = r1;
            return this;
        }

        public b a(com.applovin.impl.sdk.k r2) {
            if (r2 == null) goto L6;
            this.c = r2;
            return this;
        L6:
            throw new IllegalArgumentException("No sdk specified.");
        }

        public b a(String r1) {
            this.f = r1;
            return this;
        }

        public b a(Set r1) {
            this.l = r1;
            return this;
        }

        public b a(JSONObject r2) {
            if (r2 == null) goto L6;
            this.a = r2;
            return this;
        L6:
            throw new IllegalArgumentException("No ad object specified.");
        }

        public bq a() {
            return new bq(this, null);
        }

        public b b(String r1) {
            this.e = r1;
            return this;
        }

        public b b(Set r1) {
            this.k = r1;
            return this;
        }

        public b b(JSONObject r2) {
            if (r2 == null) goto L6;
            this.b = r2;
            return this;
        L6:
            throw new IllegalArgumentException("No full ad response specified.");
        }
    }

    public static final enum c extends Enum {
        public static final c a = null;
        public static final c b = null;
        private static final /* synthetic */ c[] c = null;

        static {
            a = new c("COMPANION_AD", 0);
            b = new c("VIDEO", 1);
            c = a();
        }

        private c(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b};
        }

        public static c valueOf(String r1) {
            return (c) Enum.valueOf(c.class, r1);
        }

        public static c[] values() {
            return (c[]) c.clone();
        }
    }

    public static final enum d extends Enum {
        public static final d a = null;
        public static final d b = null;
        public static final d c = null;
        public static final d d = null;
        public static final d f = null;
        public static final d g = null;
        public static final d h = null;
        public static final d i = null;
        private static final /* synthetic */ d[] j = null;

        static {
            a = new d("IMPRESSION", 0);
            b = new d("VIDEO_CLICK", 1);
            c = new d("COMPANION_CLICK", 2);
            d = new d("VIDEO", 3);
            f = new d("COMPANION", 4);
            g = new d("INDUSTRY_ICON_IMPRESSION", 5);
            h = new d("INDUSTRY_ICON_CLICK", 6);
            i = new d("ERROR", 7);
            j = a();
        }

        private d(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ d[] a() {
            return new d[]{a, b, c, d, f, g, h, i};
        }

        public static d valueOf(String r1) {
            return (d) Enum.valueOf(d.class, r1);
        }

        public static d[] values() {
            return (d[]) j.clone();
        }
    }

    private bq(b r4) {
        super(b.a(r4), b.b(r4), b.e(r4));
        this.l = b.f(r4);
        this.n = b.g(r4);
        this.m = b.h(r4);
        this.p = b.i(r4);
        this.q = b.j(r4);
        this.s = b.k(r4);
        this.u = b.l(r4);
        this.v = b.c(r4);
        this.t = new og(this);
        Uri r0 = s0();
        if (r0 == null) goto L5;
        String r1 = r0.toString();
    L6:
        this.r = r1;
        this.o = b.d(r4);
        return;
    L5:
        r1 = "";
        goto L6
    }

    /* synthetic */ bq(b r1, a r2) {
        this(r1);
    }

    private Set a(c r6, String[] r7) {
        if (r7 == null) goto L28;
        if (r7.length <= 0) goto L28;
        Map r0 = null;
        if (r6 != c.b) goto L11;
        oq r1 = this.p;
        if (r1 == null) goto L11;
        r0 = r1.d();
    L15:
        HashSet r8 = new HashSet();
        if (r0 == null) goto L26;
        if (r0.isEmpty() == true) goto L26;
        int r2 = r7.length;
        int r3 = 0;
    L20:
        if (r3 >= r2) goto L26;
        String r4 = r7[r3];
        if (r0.containsKey(r4) == false) goto L24;
        r8.addAll((Collection) r0.get(r4));
    L24:
        r3 = r3 + 1;
    L26:
        return Collections.unmodifiableSet(r8);
    L11:
        if (r6 != c.a) goto L15;
        eq r9 = this.q;
        if (r9 == null) goto L15;
        r0 = r9.c();
    L28:
        return Collections.emptySet();
    }

    public static /* synthetic */ List d1(bq r0, ql r1) {
        return r0.w(r1);
    }

    private Set f1() {
        eq r0 = this.q;
        if (r0 == null) goto L7;
        return r0.a();
    L7:
        return Collections.emptySet();
    }

    private String j1() {
        String r0 = getStringFromAdObject("vimp_url", null);
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.replace("{CLCODE}", getClCode());
    }

    private Set n1() {
        oq r0 = this.p;
        if (r0 == null) goto L7;
        return r0.a();
    L7:
        return Collections.emptySet();
    }

    private /* synthetic */ List w(ql r10) {
        return zp.a(r10.a("vimp_urls", new JSONObject()), getClCode(), null, j1(), Q(), Q0(), this.sdk);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public List F() {
        ql r0 = this.synchronizedAdObject;
        if (r0 != null) goto L5;
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        List r2 = zp.a(getJsonObjectFromAdObject("vimp_urls", new JSONObject()), getClCode(), null, j1(), Q(), Q0(), this.sdk);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return (List) r0.a(new pv(this));
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean F0() {
        if (getBooleanFromAdObject("video_clickable", Boolean.FALSE) == true) goto L5;
    L7:
        return false;
    L5:
        if (j() == null) goto L7;
        return true;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public boolean G0() {
        return getBooleanFromAdObject("vast_is_streaming", Boolean.FALSE);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public void J0() {
    }

    @Override // com.applovin.impl.sdk.ad.b
    public String P() {
        return this.r;
    }

    public Set a(d r3, String r4) {
        return a(r3, new String[]{r4});
    }

    public Set a(d r6, String[] r7) {
        this.sdk.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L6;
        this.sdk.L().a("VastAd", "Retrieving trackers of type '" + r6 + "' and events '" + Arrays.toString(r7) + "'...");
    L6:
        if (r6 != d.a) goto L10;
        return this.u;
    L10:
        if (r6 != d.b) goto L14;
        return n1();
    L14:
        if (r6 != d.c) goto L18;
        return f1();
    L18:
        if (r6 != d.d) goto L22;
        return a(c.b, r7);
    L22:
        if (r6 != d.f) goto L26;
        return a(c.a, r7);
    L26:
        if (r6 != d.h) goto L30;
        return k1().a();
    L30:
        if (r6 != d.g) goto L34;
        return k1().e();
    L34:
        if (r6 == d.i) goto L36;
        this.sdk.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L41;
        this.sdk.L().b("VastAd", "Failed to retrieve trackers of invalid type '" + r6 + "' and events '" + Arrays.toString(r7) + "'");
    L41:
        return Collections.emptySet();
    L36:
        return this.v;
    }

    public void b(String r4) {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.b("html_template", r4);
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        JsonUtils.putString(this.adObject, "html_template", r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public dq d1() {
        return this.s;
    }

    public eq e1() {
        return this.q;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof bq) == true) goto L9;
        return false;
    L9:
        if (super.equals(r5) == true) goto L11;
        return false;
    L11:
        bq r6 = (bq) r5;
        String r1 = this.l;
        if (r1 == null) goto L17;
        if (r1.equals(r6.l) == false) goto L18;
    L19:
        String r2 = this.m;
        if (r2 == null) goto L25;
        if (r2.equals(r6.m) == false) goto L26;
    L27:
        kq r3 = this.n;
        if (r3 == null) goto L33;
        if (r3.equals(r6.n) == false) goto L34;
    L35:
        oq r4 = this.p;
        if (r4 == null) goto L41;
        if (r4.equals(r6.p) == false) goto L42;
    L43:
        eq r7 = this.q;
        if (r7 == null) goto L49;
        if (r7.equals(r6.q) == false) goto L50;
    L51:
        dq r8 = this.s;
        if (r8 == null) goto L57;
        if (r8.equals(r6.s) == false) goto L58;
    L59:
        Set r9 = this.u;
        if (r9 == null) goto L65;
        if (r9.equals(r6.u) == false) goto L66;
    L67:
        Set r10 = this.v;
        Set r11 = r6.v;
        if (r10 != null) goto L74;
        if (r11 == null) goto L75;
        return false;
    L75:
        return true;
    L74:
        return r10.equals(r11);
    L66:
        return false;
    L65:
        if (r6.u == null) goto L67;
    L58:
        return false;
    L57:
        if (r6.s == null) goto L59;
    L50:
        return false;
    L49:
        if (r6.q == null) goto L51;
    L42:
        return false;
    L41:
        if (r6.p == null) goto L43;
    L34:
        return false;
    L33:
        if (r6.n == null) goto L35;
    L26:
        return false;
    L25:
        if (r6.m == null) goto L27;
    L18:
        return false;
    L17:
        if (r6.l == null) goto L19;
        goto L18
    }

    public String g1() {
        return getStringFromAdObject("html_template", "");
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public /* bridge */ /* synthetic */ ig getAdEventTracker() {
        return getAdEventTracker();
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public og getAdEventTracker() {
        return this.t;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        return this.o;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        return this.fullResponse;
    }

    public Uri h1() {
        String r0 = getStringFromAdObject("html_template_url", null);
        if (StringUtils.isValidString(r0) == true) goto L5;
        return null;
    L5:
        return Uri.parse(r0);
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public boolean hasVideoUrl() {
        oq r0 = this.p;
        if (r0 == null) goto L10;
        List r1 = r0.f();
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.size() <= 0) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public int hashCode() {
        int r0 = super.hashCode() * 31;
        String r1 = this.l;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.m;
        if (r5 == null) goto L9;
        int r6 = r5.hashCode();
    L10:
        int r7 = (r4 + r6) * 31;
        kq r8 = this.n;
        if (r8 == null) goto L13;
        int r9 = r8.hashCode();
    L14:
        int r10 = (r7 + r9) * 31;
        oq r11 = this.p;
        if (r11 == null) goto L17;
        int r12 = r11.hashCode();
    L18:
        int r13 = (r10 + r12) * 31;
        eq r14 = this.q;
        if (r14 == null) goto L21;
        int r15 = r14.hashCode();
    L22:
        int r16 = (r13 + r15) * 31;
        dq r17 = this.s;
        if (r17 == null) goto L25;
        int r18 = r17.hashCode();
    L26:
        int r19 = (r16 + r18) * 31;
        Set r20 = this.u;
        if (r20 == null) goto L29;
        int r21 = r20.hashCode();
    L30:
        int r22 = (r19 + r21) * 31;
        Set r23 = this.v;
        if (r23 == null) goto L34;
        r2 = r23.hashCode();
    L34:
        return r22 + r2;
    L29:
        r21 = 0;
        goto L30
    L25:
        r18 = 0;
        goto L26
    L21:
        r15 = 0;
        goto L22
    L17:
        r12 = 0;
        goto L18
    L13:
        r9 = 0;
        goto L14
    L9:
        r6 = 0;
        goto L10
    L5:
        r3 = 0;
        goto L6
    }

    public c i1() {
        if ("companion_ad".equalsIgnoreCase(getStringFromAdObject("vast_first_caching_operation", "companion_ad")) == false) goto L7;
        return c.a;
    L7:
        return c.b;
    }

    @Override // com.applovin.impl.sdk.ad.b, com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.hg
    public boolean isOpenMeasurementEnabled() {
        if (getBooleanFromAdObject("omsdk_enabled", Boolean.TRUE) == true) goto L5;
    L7:
        return false;
    L5:
        if (this.s == null) goto L7;
        return true;
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri j() {
        oq r0 = this.p;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri j0() {
        return j();
    }

    public hq k1() {
        oq r0 = this.p;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.e();
    }

    public long l1() {
        return getLongFromAdObject("real_close_delay", 0);
    }

    public kq m1() {
        return this.n;
    }

    public oq o1() {
        return this.p;
    }

    public pq p1() {
        Long r0 = c4.f(this.sdk);
        oq r1 = this.p;
        if (r0 == null) goto L5;
        long r2 = r0.longValue();
    L7:
        return r1.a(r2);
    L5:
        r2 = 0;
        goto L7
    }

    public boolean q1() {
        if (k1() == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean r1() {
        return getBooleanFromAdObject("vast_immediate_ad_load", Boolean.TRUE);
    }

    @Override // com.applovin.impl.sdk.ad.b
    public Uri s0() {
        pq r0 = p1();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.d();
    }

    public void s1() {
        ql r0 = this.synchronizedAdObject;
        if (r0 == null) goto L5;
        r0.c("vast_is_streaming");
        return;
    L5:
        Object r1 = this.adObjectLock;
        monitor-enter(r1);
        this.adObject.remove("vast_is_streaming");     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public boolean t1() {
        return getBooleanFromAdObject("cache_companion_ad", Boolean.TRUE);
    }

    @Override // com.applovin.impl.sdk.ad.AppLovinAdImpl
    public String toString() {
        return "VastAd{title='" + this.l + "', adDescription='" + this.m + "', systemInfo=" + this.n + ", videoCreative=" + this.p + ", companionAd=" + this.q + ", adVerifications=" + this.s + ", impressionTrackers=" + this.u + ", errorTrackers=" + this.v + '}';
    }

    public boolean u1() {
        return getBooleanFromAdObject("cache_video", Boolean.TRUE);
    }

    public boolean v1() {
        return getBooleanFromAdObject("vast_fire_click_trackers_on_html_clicks", Boolean.FALSE);
    }

    public boolean w1() {
        return getBooleanFromAdObject("iopms", Boolean.FALSE);
    }

    public boolean x1() {
        return getBooleanFromAdObject("iopmsfsr", Boolean.TRUE);
    }
}
