package com.yy.mobile.framework.revenuesdk.baseapi;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class c {

    @NotNull
    public static final a m = null;

    @NotNull
    private static final c n = null;

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private String c;
    private long d;

    @Nullable
    private String e;

    @Nullable
    private String f;

    @Nullable
    private String g;

    @Nullable
    private String h;

    @NotNull
    private PurchaseStatus i;

    @NotNull
    private RevenuePurchaseState j;
    private int k;

    @NotNull
    private String l;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a() {
            return c.a();
        }
    }

    static {
        m = new a(null);
        n = new c(null, null, null, 0, null, null, null, null, null, 511, null);
    }

    public c() {
        this(null, null, null, 0, null, null, null, null, null, 511, null);
    }

    public c(@Nullable String r2, @Nullable String r3, @Nullable String r4, long r5, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @NotNull PurchaseStatus r11) {
        Intrinsics.checkNotNullParameter(r11, "purchaseStatus");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = RevenuePurchaseState.UNSPECIFIED_STATE;
        this.l = "";
    }

    public /* synthetic */ c(String r12, String r13, String r14, long r15, String r17, String r18, String r19, String r20, PurchaseStatus r21, int r22, DefaultConstructorMarker r23) {
        String r2 = null;
        if ((r22 & 1) == 0) goto L5;
        String r1 = null;
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r3 = null;
    L11:
        if ((r22 & 4) == 0) goto L13;
        String r4 = null;
    L15:
        if ((r22 & 8) == 0) goto L17;
        long r5 = 0;
    L19:
        if ((r22 & 16) == 0) goto L21;
        String r7 = null;
    L23:
        if ((r22 & 32) == 0) goto L25;
        String r8 = null;
    L27:
        if ((r22 & 64) == 0) goto L29;
        String r9 = null;
    L31:
        if ((r22 & TJ.FLAG_FORCESSE3) != 0) goto L35;
        r2 = r20;
    L35:
        if ((r22 & 256) == 0) goto L37;
        PurchaseStatus r0 = PurchaseStatus.UNKNOWN;
    L38:
        this(r1, r3, r4, r5, r7, r8, r9, r2, r0);
        return;
    L37:
        r0 = r21;
        goto L38
    L29:
        r9 = r19;
        goto L31
    L25:
        r8 = r18;
        goto L27
    L21:
        r7 = r17;
        goto L23
    L17:
        r5 = r15;
        goto L19
    L13:
        r4 = r14;
        goto L15
    L9:
        r3 = r13;
        goto L11
    L5:
        r1 = r12;
        goto L7
    }

    public static final /* synthetic */ c a() {
        return n;
    }

    @NotNull
    public final c b() {
        c r13 = new c(null, null, null, 0, null, null, null, null, null, 511, null);
        r13.a = this.a;
        r13.b = this.b;
        r13.c = this.c;
        r13.d = this.d;
        r13.e = this.e;
        r13.f = this.f;
        r13.g = this.g;
        r13.h = this.h;
        r13.i = this.i;
        r13.j = this.j;
        return r13;
    }

    @Nullable
    public final String c() {
        return this.e;
    }

    @Nullable
    public final String d() {
        return this.c;
    }

    @Nullable
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L35;
        return false;
    L35:
        return true;
    }

    @Nullable
    public final String f() {
        return this.f;
    }

    public final int g() {
        return this.k;
    }

    @NotNull
    public final String h() {
        return this.l;
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        String r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (((r6 + r8) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31;
        String r10 = this.e;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f;
        if (r13 != null) goto L21;
        int r14 = 0;
    L22:
        int r15 = (r12 + r14) * 31;
        String r16 = this.g;
        if (r16 != null) goto L25;
        int r17 = 0;
    L26:
        int r18 = (r15 + r17) * 31;
        String r19 = this.h;
        if (r19 == null) goto L31;
        r1 = r19.hashCode();
    L31:
        return ((r18 + r1) * 31) + this.i.hashCode();
    L25:
        r17 = r16.hashCode();
        goto L26
    L21:
        r14 = r13.hashCode();
        goto L22
    L17:
        r11 = r10.hashCode();
        goto L18
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @Nullable
    public final String i() {
        return this.b;
    }

    @Nullable
    public final String j() {
        return this.g;
    }

    @Nullable
    public final String k() {
        return this.h;
    }

    @NotNull
    public final PurchaseStatus l() {
        return this.i;
    }

    @NotNull
    public final RevenuePurchaseState m() {
        return this.j;
    }

    public final void n(@Nullable String r1) {
        this.e = r1;
    }

    public final void o(@Nullable String r1) {
        this.c = r1;
    }

    public final void p(@Nullable String r1) {
        this.a = r1;
    }

    public final void q(@Nullable String r1) {
        this.f = r1;
    }

    public final void r(int r1) {
        this.k = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void t(@Nullable String r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "PayCallBackBean(orderId=" + this.a + ", productId=" + this.b + ", gpOrder=" + this.c + ", startTime=" + this.d + ", chOrderid=" + this.e + ", payLoad=" + this.f + ", purchaseData=" + this.g + ", purchaseSign=" + this.h + ", purchaseStatus=" + this.i + ')';
    }

    public final void u(@Nullable String r1) {
        this.g = r1;
    }

    public final void v(@Nullable String r1) {
        this.h = r1;
    }

    public final void w(@NotNull PurchaseStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void x(@NotNull RevenuePurchaseState r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void y(long r1) {
        this.d = r1;
    }
}
