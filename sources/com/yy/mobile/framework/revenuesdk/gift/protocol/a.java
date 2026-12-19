package com.yy.mobile.framework.revenuesdk.gift.protocol;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a extends com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a {

    @NotNull
    public static final C2666a v = null;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final long d;
    private final int e;
    private final int f;

    @NotNull
    private final String g;
    private final long h;
    private final long i;
    private final long j;
    private final int k;
    private final int l;

    @NotNull
    private final String m;

    @NotNull
    private final String n;
    private final int o;

    @NotNull
    private final String p;
    private final int q;

    @NotNull
    private final String r;
    private final int s;
    private final int t;
    private final int u;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.gift.protocol.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2666a {
        private C2666a() {
        }

        public /* synthetic */ C2666a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        v = new C2666a(null);
    }

    public a(@NotNull String r10, @NotNull String r11, long r12, int r14, int r15, @NotNull String r16, long r17, long r19, long r21, int r23, int r24, @NotNull String r25, @NotNull String r26, int r27, @NotNull String r28, int r29, @NotNull String r30, int r31, int r32, int r33) {
        Intrinsics.checkNotNullParameter(r10, "seq");
        Intrinsics.checkNotNullParameter(r11, "ticket");
        Intrinsics.checkNotNullParameter(r16, "clientVersion");
        Intrinsics.checkNotNullParameter(r25, "lastMd5Hash");
        Intrinsics.checkNotNullParameter(r26, "filterPropsTypes");
        Intrinsics.checkNotNullParameter(r28, "countryCode");
        Intrinsics.checkNotNullParameter(r30, "expand");
        this.b = r10;
        this.c = r11;
        this.d = r12;
        this.e = r14;
        this.f = r15;
        this.g = r16;
        this.h = r17;
        this.i = r19;
        this.j = r21;
        this.k = r23;
        this.l = r24;
        this.m = r25;
        this.n = r26;
        this.o = r27;
        this.p = r28;
        this.q = r29;
        this.r = r30;
        this.s = r31;
        this.t = r32;
        this.u = r33;
    }

    public /* synthetic */ a(String r29, String r30, long r31, int r33, int r34, String r35, long r36, long r38, long r40, int r42, int r43, String r44, String r45, int r46, String r47, int r48, String r49, int r50, int r51, int r52, int r53, DefaultConstructorMarker r54) {
        if ((r53 & 2) == 0) goto L5;
        String r5 = "";
    L7:
        if ((r53 & 32) == 0) goto L9;
        String r10 = "";
    L11:
        if ((r53 & 64) == 0) goto L13;
        long r11 = 0;
    L15:
        if ((r53 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        long r13 = 0;
    L19:
        if ((r53 & 256) == 0) goto L21;
        long r15 = 0;
    L23:
        if ((r53 & 512) == 0) goto L25;
        int r17 = 0;
    L27:
        if ((r53 & Segment.SHARE_MINIMUM) == 0) goto L29;
        int r18 = 0;
    L31:
        if ((r53 & 2048) == 0) goto L33;
        String r19 = "";
    L35:
        if ((r53 & 4096) == 0) goto L37;
        String r20 = "";
    L39:
        if ((r53 & Segment.SIZE) == 0) goto L41;
        int r21 = 1;
    L43:
        if ((r53 & 16384) == 0) goto L45;
        String r22 = "";
    L47:
        if ((32768 & r53) == 0) goto L49;
        int r23 = 0;
    L51:
        if ((65536 & r53) == 0) goto L53;
        String r24 = "";
    L55:
        if ((131072 & r53) == 0) goto L57;
        int r25 = 0;
    L59:
        if ((262144 & r53) == 0) goto L61;
        int r26 = 0;
    L63:
        if ((r53 & 524288) == 0) goto L65;
        int r27 = 0;
    L66:
        this(r29, r5, r31, r33, r34, r10, r11, r13, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27);
        return;
    L65:
        r27 = r52;
        goto L66
    L61:
        r26 = r51;
        goto L63
    L57:
        r25 = r50;
        goto L59
    L53:
        r24 = r49;
        goto L55
    L49:
        r23 = r48;
        goto L51
    L45:
        r22 = r47;
        goto L47
    L41:
        r21 = r46;
        goto L43
    L37:
        r20 = r45;
        goto L39
    L33:
        r19 = r44;
        goto L35
    L29:
        r18 = r43;
        goto L31
    L25:
        r17 = r42;
        goto L27
    L21:
        r15 = r40;
        goto L23
    L17:
        r13 = r38;
        goto L19
    L13:
        r11 = r36;
        goto L15
    L9:
        r10 = r35;
        goto L11
    L5:
        r5 = r30;
        goto L7
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a
    public void a() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L10
        r0.put("cmd", 1081);     // Catch: JSONException -> L10
        r0.put("seq", this.b);     // Catch: JSONException -> L10
        r0.put("uid", this.d);     // Catch: JSONException -> L10
        r0.put("appId", this.e);     // Catch: JSONException -> L10
        r0.put("usedChannel", this.f);     // Catch: JSONException -> L10
        r0.put("clientVersion", this.g);     // Catch: JSONException -> L10
        r0.put("sid", this.h);     // Catch: JSONException -> L10
        r0.put("ssid", this.i);     // Catch: JSONException -> L10
        r0.put("recvUid", this.j);     // Catch: JSONException -> L10
        r0.put("version", this.k);     // Catch: JSONException -> L10
        r0.put("md5VersionOnly", this.l);     // Catch: JSONException -> L10
        r0.put("lastMd5Hash", this.m);     // Catch: JSONException -> L10
        r0.put("filterPropsTypes", this.n);     // Catch: JSONException -> L10
        r0.put("compress", this.o);     // Catch: JSONException -> L10
        r0.put("countryCode", this.p);     // Catch: JSONException -> L10
        r0.put("liveCategoryId", this.q);     // Catch: JSONException -> L10
        if (this.r.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        r0.put("expand", this.r);     // Catch: JSONException -> L10
    L8:
        r0.put("currencyType", this.s);     // Catch: JSONException -> L10
        r0.put("showDiyProps", this.t);     // Catch: JSONException -> L10
        r0.put("showHot", this.u);     // Catch: JSONException -> L10
        String r2 = r0.toString();     // Catch: JSONException -> L10
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObject.toString()");     // Catch: JSONException -> L10
    L12:
        int r3 = this.e;
        String r5 = this.c;
        this.a = new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.b(1081, r3, 0, r5, "", r2);
        return;
    L5:
        r1 = false;
    L10:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GetPropsByAppIdRequest", "constructPSCIMessageRequest", e);
        r2 = "";
        goto L12
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (Intrinsics.c(this.b, r9.b) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.c, r9.c) == true) goto L15;
        return false;
    L15:
        if (this.d == r9.d) goto L18;
        return false;
    L18:
        if (this.e == r9.e) goto L21;
        return false;
    L21:
        if (this.f == r9.f) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.g, r9.g) == true) goto L27;
        return false;
    L27:
        if (this.h == r9.h) goto L30;
        return false;
    L30:
        if (this.i == r9.i) goto L33;
        return false;
    L33:
        if (this.j == r9.j) goto L36;
        return false;
    L36:
        if (this.k == r9.k) goto L39;
        return false;
    L39:
        if (this.l == r9.l) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.m, r9.m) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.n, r9.n) == true) goto L48;
        return false;
    L48:
        if (this.o == r9.o) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.p, r9.p) == true) goto L54;
        return false;
    L54:
        if (this.q == r9.q) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.r, r9.r) == true) goto L60;
        return false;
    L60:
        if (this.s == r9.s) goto L63;
        return false;
    L63:
        if (this.t == r9.t) goto L66;
        return false;
    L66:
        if (this.u == r9.u) goto L68;
        return false;
    L68:
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e) * 31) + this.f) * 31) + this.g.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.j)) * 31) + this.k) * 31) + this.l) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o) * 31) + this.p.hashCode()) * 31) + this.q) * 31) + this.r.hashCode()) * 31) + this.s) * 31) + this.t) * 31) + this.u;
    }

    @NotNull
    public String toString() {
        return "GetChannelPropsListRequest(seq=" + this.b + ", ticket=" + this.c + ", uid=" + this.d + ", appId=" + this.e + ", usedChannel=" + this.f + ", clientVersion=" + this.g + ", sid=" + this.h + ", ssid=" + this.i + ", recvUid=" + this.j + ", version=" + this.k + ", md5VersionOnly=" + this.l + ", lastMd5Hash=" + this.m + ", filterPropsTypes=" + this.n + ", compress=" + this.o + ", countryCode=" + this.p + ", liveCategoryId=" + this.q + ", expand=" + this.r + ", currencyType=" + this.s + ", showDiyProps=" + this.t + ", showHot=" + this.u + ')';
    }
}
