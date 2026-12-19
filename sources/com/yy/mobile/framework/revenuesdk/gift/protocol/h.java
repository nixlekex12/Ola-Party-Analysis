package com.yy.mobile.framework.revenuesdk.gift.protocol;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h extends com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a {

    @NotNull
    public static final a n = null;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final long d;
    private final int e;
    private final int f;

    @NotNull
    private final String g;
    private final int h;
    private final int i;

    @NotNull
    private final String j;
    private final int k;
    private final int l;

    @NotNull
    private final List<Integer> m;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public h(@NotNull String r2, @NotNull String r3, long r4, int r6, int r7, @NotNull String r8, int r9, int r10, @NotNull String r11, int r12, int r13, @NotNull List<Integer> r14) {
        Intrinsics.checkNotNullParameter(r2, "seq");
        Intrinsics.checkNotNullParameter(r3, "ticket");
        Intrinsics.checkNotNullParameter(r8, "clientVersion");
        Intrinsics.checkNotNullParameter(r11, "countryCode");
        Intrinsics.checkNotNullParameter(r14, "propsIds");
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
    }

    public /* synthetic */ h(String r18, String r19, long r20, int r22, int r23, String r24, int r25, int r26, String r27, int r28, int r29, List r30, int r31, DefaultConstructorMarker r32) {
        if ((r31 & 2) == 0) goto L5;
        String r5 = "";
    L7:
        if ((r31 & 4) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r31 & 32) == 0) goto L13;
        String r10 = "";
    L15:
        if ((r31 & 64) == 0) goto L17;
        int r11 = 0;
    L19:
        if ((r31 & TJ.FLAG_FORCESSE3) == 0) goto L21;
        int r12 = 1;
    L23:
        if ((r31 & 256) == 0) goto L25;
        String r13 = "";
    L27:
        if ((r31 & 512) == 0) goto L29;
        int r14 = 0;
    L31:
        if ((r31 & Segment.SHARE_MINIMUM) == 0) goto L33;
        int r15 = 0;
    L35:
        if ((r31 & 2048) == 0) goto L37;
        List r16 = kotlin.collections.r.m();
    L38:
        this(r18, r5, r6, r22, r23, r10, r11, r12, r13, r14, r15, r16);
        return;
    L37:
        r16 = r30;
        goto L38
    L33:
        r15 = r29;
        goto L35
    L29:
        r14 = r28;
        goto L31
    L25:
        r13 = r27;
        goto L27
    L21:
        r12 = r26;
        goto L23
    L17:
        r11 = r25;
        goto L19
    L13:
        r10 = r24;
        goto L15
    L9:
        r6 = r20;
        goto L11
    L5:
        r5 = r19;
        goto L7
    }

    private final JSONArray d(List<Integer> r3) {
        JSONArray r0 = new JSONArray();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.put(((Number) r4.next()).intValue());
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a
    public void a() {
        JSONObject r0 = new JSONObject();     // Catch: JSONException -> L4
        r0.put("cmd", 1082);     // Catch: JSONException -> L4
        r0.put("seq", this.b);     // Catch: JSONException -> L4
        r0.put("uid", this.d);     // Catch: JSONException -> L4
        r0.put("appId", this.e);     // Catch: JSONException -> L4
        r0.put("usedChannel", this.f);     // Catch: JSONException -> L4
        r0.put("clientVersion", this.g);     // Catch: JSONException -> L4
        r0.put("version", this.h);     // Catch: JSONException -> L4
        r0.put("compress", this.i);     // Catch: JSONException -> L4
        r0.put("countryCode", this.j);     // Catch: JSONException -> L4
        r0.put("liveCategoryId", this.k);     // Catch: JSONException -> L4
        r0.put("currencyType", this.l);     // Catch: JSONException -> L4
        r0.put("propsIds", d(this.m));     // Catch: JSONException -> L4
        String r1 = r0.toString();     // Catch: JSONException -> L4
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.toString()");     // Catch: JSONException -> L4
    L6:
        int r3 = this.e;
        String r5 = this.c;
        this.a = new com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.b(1082, r3, 0, r5, "", r1);
        return;
    L4:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GetPropsDetailRequest", "constructPSCIMessageRequest", e);
        r1 = "";
        goto L6
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof h) == true) goto L8;
        return false;
    L8:
        h r9 = (h) r8;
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
        if (Intrinsics.c(this.j, r9.j) == true) goto L36;
        return false;
    L36:
        if (this.k == r9.k) goto L39;
        return false;
    L39:
        if (this.l == r9.l) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.m, r9.m) == true) goto L44;
        return false;
    L44:
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + this.e) * 31) + this.f) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l) * 31) + this.m.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetPropsDetailRequest(seq=" + this.b + ", ticket=" + this.c + ", uid=" + this.d + ", appId=" + this.e + ", usedChannel=" + this.f + ", clientVersion=" + this.g + ", version=" + this.h + ", compress=" + this.i + ", countryCode=" + this.j + ", liveCategoryId=" + this.k + ", currencyType=" + this.l + ", propsIds=" + this.m + ')';
    }
}
