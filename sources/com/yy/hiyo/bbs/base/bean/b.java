package com.yy.hiyo.bbs.base.bean;

import android.util.SparseArray;
import com.yy.appbase.service.home.DiscoverPageType;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final a F = null;

    @NotNull
    private static final b G = null;
    private final int A;

    @NotNull
    private final String B;

    @NotNull
    private final String C;
    private final boolean D;
    private final long E;
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private boolean g;

    @NotNull
    private String h;
    private int i;

    @Nullable
    private String j;

    @Nullable
    private String k;

    @Nullable
    private final j l;

    @Nullable
    private final v0 m;

    @Nullable
    private final i0 n;
    private final int o;
    private final int p;
    private final int q;
    private final boolean r;

    @Nullable
    private final Map<String, w> s;

    @NotNull
    private final String t;
    private final int u;

    @Nullable
    private final SparseArray<c1> v;

    @Nullable
    private final DiscoverPageType w;

    @Nullable
    private final s0 x;
    private final boolean y;
    private final int z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a() {
            return b.a();
        }
    }

    static {
        F = new a(null);
        int r3 = 500;
        int r4 = 12;
        int r5 = 150;
        int r6 = 150;
        int r7 = 60;
        int r8 = 80;
        boolean r9 = false;
        String r10 = null;
        int r11 = 0;
        String r12 = null;
        String r13 = null;
        j r14 = null;
        v0 r15 = null;
        i0 r16 = null;
        int r17 = 0;
        int r18 = 0;
        int r19 = 0;
        boolean r20 = false;
        Map r21 = null;
        String r22 = null;
        int r23 = 0;
        SparseArray r24 = null;
        G = new b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, DiscoverPageType.PEOPLE, null, false, 0, 0, null, null, false, 0, 2143289280, null);
    }

    public b(int r7, int r8, int r9, int r10, int r11, int r12, boolean r13, @NotNull String r14, int r15, @Nullable String r16, @Nullable String r17, @Nullable j r18, @Nullable v0 r19, @Nullable i0 r20, int r21, int r22, int r23, boolean r24, @Nullable Map<String, w> r25, @NotNull String r26, int r27, @Nullable SparseArray<c1> r28, @Nullable DiscoverPageType r29, @Nullable s0 r30, boolean r31, int r32, int r33, @NotNull String r34, @NotNull String r35, boolean r36, long r37) {
        Intrinsics.checkNotNullParameter(r14, "showPublishBubbleContent");
        Intrinsics.checkNotNullParameter(r26, "userLocation");
        Intrinsics.checkNotNullParameter(r34, "topCommentJumpUrl");
        Intrinsics.checkNotNullParameter(r35, "introduceTopCommentUrl");
        this.a = r7;
        this.b = r8;
        this.c = r9;
        this.d = r10;
        this.e = r11;
        this.f = r12;
        this.g = r13;
        this.h = r14;
        this.i = r15;
        this.j = r16;
        this.k = r17;
        this.l = r18;
        this.m = r19;
        this.n = r20;
        this.o = r21;
        this.p = r22;
        this.q = r23;
        this.r = r24;
        this.s = r25;
        this.t = r26;
        this.u = r27;
        this.v = r28;
        this.w = r29;
        this.x = r30;
        this.y = r31;
        this.z = r32;
        this.A = r33;
        this.B = r34;
        this.C = r35;
        this.D = r36;
        this.E = r37;
    }

    public /* synthetic */ b(int r36, int r37, int r38, int r39, int r40, int r41, boolean r42, String r43, int r44, String r45, String r46, j r47, v0 r48, i0 r49, int r50, int r51, int r52, boolean r53, Map r54, String r55, int r56, SparseArray r57, DiscoverPageType r58, s0 r59, boolean r60, int r61, int r62, String r63, String r64, boolean r65, long r66, int r68, DefaultConstructorMarker r69) {
        if ((r68 & 16) == 0) goto L5;
        int r7 = 60;
    L7:
        if ((r68 & 32) == 0) goto L9;
        int r8 = 80;
    L11:
        if ((r68 & 64) == 0) goto L13;
        boolean r9 = false;
    L15:
        if ((r68 & TJ.FLAG_FORCESSE3) == 0) goto L17;
        String r10 = "";
    L19:
        if ((r68 & 256) == 0) goto L21;
        int r11 = 2;
    L23:
        if ((r68 & 512) == 0) goto L25;
        String r12 = null;
    L27:
        if ((r68 & Segment.SHARE_MINIMUM) == 0) goto L29;
        String r13 = null;
    L31:
        if ((r68 & 2048) == 0) goto L33;
        j r14 = null;
    L35:
        if ((r68 & 4096) == 0) goto L37;
        v0 r15 = null;
    L39:
        if ((r68 & Segment.SIZE) == 0) goto L41;
        i0 r16 = null;
    L43:
        if ((r68 & 16384) == 0) goto L45;
        int r17 = 0;
    L47:
        if ((32768 & r68) == 0) goto L49;
        int r18 = 20;
    L51:
        if ((65536 & r68) == 0) goto L53;
        int r19 = 120;
    L55:
        if ((131072 & r68) == 0) goto L57;
        boolean r20 = false;
    L59:
        if ((262144 & r68) == 0) goto L61;
        Map r21 = null;
    L63:
        if ((524288 & r68) == 0) goto L65;
        String r22 = "";
    L67:
        if ((1048576 & r68) == 0) goto L69;
        int r23 = 0;
    L71:
        if ((2097152 & r68) == 0) goto L73;
        SparseArray r24 = null;
    L75:
        if ((4194304 & r68) == 0) goto L77;
        DiscoverPageType r25 = null;
    L79:
        if ((8388608 & r68) == 0) goto L81;
        s0 r26 = null;
    L83:
        if ((16777216 & r68) == 0) goto L85;
        boolean r27 = false;
    L87:
        if ((33554432 & r68) == 0) goto L89;
        int r28 = 16;
    L91:
        if ((67108864 & r68) == 0) goto L93;
        int r29 = 99;
    L95:
        if ((134217728 & r68) == 0) goto L97;
        String r30 = "";
    L99:
        if ((268435456 & r68) == 0) goto L101;
        String r31 = "";
    L103:
        if ((536870912 & r68) == 0) goto L105;
        boolean r32 = false;
    L107:
        if ((r68 & 1073741824) == 0) goto L109;
        long r33 = 3600;
    L110:
        this(r36, r37, r38, r39, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33);
        return;
    L109:
        r33 = r66;
        goto L110
    L105:
        r32 = r65;
        goto L107
    L101:
        r31 = r64;
        goto L103
    L97:
        r30 = r63;
        goto L99
    L93:
        r29 = r62;
        goto L95
    L89:
        r28 = r61;
        goto L91
    L85:
        r27 = r60;
        goto L87
    L81:
        r26 = r59;
        goto L83
    L77:
        r25 = r58;
        goto L79
    L73:
        r24 = r57;
        goto L75
    L69:
        r23 = r56;
        goto L71
    L65:
        r22 = r55;
        goto L67
    L61:
        r21 = r54;
        goto L63
    L57:
        r20 = r53;
        goto L59
    L53:
        r19 = r52;
        goto L55
    L49:
        r18 = r51;
        goto L51
    L45:
        r17 = r50;
        goto L47
    L41:
        r16 = r49;
        goto L43
    L37:
        r15 = r48;
        goto L39
    L33:
        r14 = r47;
        goto L35
    L29:
        r13 = r46;
        goto L31
    L25:
        r12 = r45;
        goto L27
    L21:
        r11 = r44;
        goto L23
    L17:
        r10 = r43;
        goto L19
    L13:
        r9 = r42;
        goto L15
    L9:
        r8 = r41;
        goto L11
    L5:
        r7 = r40;
        goto L7
    }

    public static final /* synthetic */ b a() {
        return G;
    }

    public final boolean A() {
        return this.r;
    }

    public final long b() {
        return this.E;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.o;
    }

    @Nullable
    public final DiscoverPageType e() {
        return this.w;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r9.k) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.l, r9.l) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.m, r9.m) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.n, r9.n) == true) goto L51;
        return false;
    L51:
        if (this.o == r9.o) goto L54;
        return false;
    L54:
        if (this.p == r9.p) goto L57;
        return false;
    L57:
        if (this.q == r9.q) goto L60;
        return false;
    L60:
        if (this.r == r9.r) goto L63;
        return false;
    L63:
        if (Intrinsics.c(this.s, r9.s) == true) goto L66;
        return false;
    L66:
        if (Intrinsics.c(this.t, r9.t) == true) goto L69;
        return false;
    L69:
        if (this.u == r9.u) goto L72;
        return false;
    L72:
        if (Intrinsics.c(this.v, r9.v) == true) goto L75;
        return false;
    L75:
        if (this.w == r9.w) goto L78;
        return false;
    L78:
        if (Intrinsics.c(this.x, r9.x) == true) goto L81;
        return false;
    L81:
        if (this.y == r9.y) goto L84;
        return false;
    L84:
        if (this.z == r9.z) goto L87;
        return false;
    L87:
        if (this.A == r9.A) goto L90;
        return false;
    L90:
        if (Intrinsics.c(this.B, r9.B) == true) goto L93;
        return false;
    L93:
        if (Intrinsics.c(this.C, r9.C) == true) goto L96;
        return false;
    L96:
        if (this.D == r9.D) goto L99;
        return false;
    L99:
        if (this.E == r9.E) goto L101;
        return false;
    L101:
        return true;
    }

    @Nullable
    public final Map<String, w> f() {
        return this.s;
    }

    @NotNull
    public final String g() {
        return this.C;
    }

    public final int h() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v34, types: [int] */
    /* JADX WARN: Type inference failed for: r0v48, types: [int] */
    /* JADX WARN: Type inference failed for: r0v58, types: [int] */
    /* JADX WARN: Type inference failed for: r1v29, types: [int] */
    /* JADX WARN: Type inference failed for: r1v44, types: [int] */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31;
        boolean r1 = this.g;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (((((r0 + r3) * 31) + this.h.hashCode()) * 31) + this.i) * 31;
        String r5 = this.j;
        int r6 = 0;
        if (r5 != null) goto L8;
        int r7 = 0;
    L9:
        int r8 = (r4 + r7) * 31;
        String r9 = this.k;
        if (r9 != null) goto L12;
        int r10 = 0;
    L13:
        int r11 = (r8 + r10) * 31;
        j r12 = this.l;
        if (r12 != null) goto L16;
        int r13 = 0;
    L17:
        int r14 = (r11 + r13) * 31;
        v0 r15 = this.m;
        if (r15 != null) goto L20;
        int r16 = 0;
    L21:
        int r17 = (r14 + r16) * 31;
        i0 r18 = this.n;
        if (r18 != null) goto L24;
        int r19 = 0;
    L25:
        int r20 = (((((((r17 + r19) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31;
        boolean r21 = this.r;
        ?? r22 = r21;
        if (r21 == false) goto L28;
        r22 = 1;
    L28:
        int r23 = (r20 + r22) * 31;
        Map<String, w> r24 = this.s;
        if (r24 != null) goto L31;
        int r25 = 0;
    L32:
        int r26 = (((((r23 + r25) * 31) + this.t.hashCode()) * 31) + this.u) * 31;
        SparseArray<c1> r27 = this.v;
        if (r27 != null) goto L35;
        int r28 = 0;
    L36:
        int r29 = (r26 + r28) * 31;
        DiscoverPageType r30 = this.w;
        if (r30 != null) goto L39;
        int r31 = 0;
    L40:
        int r32 = (r29 + r31) * 31;
        s0 r33 = this.x;
        if (r33 == null) goto L44;
        r6 = r33.hashCode();
    L44:
        int r34 = (r32 + r6) * 31;
        boolean r35 = this.y;
        ?? r36 = r35;
        if (r35 == false) goto L47;
        r36 = 1;
    L47:
        int r37 = (((((((((r34 + r36) * 31) + this.z) * 31) + this.A) * 31) + this.B.hashCode()) * 31) + this.C.hashCode()) * 31;
        boolean r38 = this.D;
        if (r38 == true) goto L52;
        r2 = r38;
    L52:
        return ((r37 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.E);
    L39:
        r31 = r30.hashCode();
        goto L40
    L35:
        r28 = r27.hashCode();
        goto L36
    L31:
        r25 = r24.hashCode();
        goto L32
    L24:
        r19 = r18.hashCode();
        goto L25
    L20:
        r16 = r15.hashCode();
        goto L21
    L16:
        r13 = r12.hashCode();
        goto L17
    L12:
        r10 = r9.hashCode();
        goto L13
    L8:
        r7 = r5.hashCode();
        goto L9
    }

    @Nullable
    public final String i() {
        return this.k;
    }

    @Nullable
    public final String j() {
        return this.j;
    }

    public final int k() {
        return this.f;
    }

    public final int l() {
        return this.a;
    }

    public final int m() {
        return this.b;
    }

    @Nullable
    public final s0 n() {
        return this.x;
    }

    public final int o() {
        return this.A;
    }

    public final int p() {
        return this.z;
    }

    public final boolean q() {
        return this.g;
    }

    @NotNull
    public final String r() {
        return this.h;
    }

    public final int s() {
        return this.i;
    }

    @Nullable
    public final v0 t() {
        return this.m;
    }

    @NotNull
    public String toString() {
        return "BBSConfig(publishMax=" + this.a + ", publishMaxLine=" + this.b + ", commentMax=" + this.c + ", replayMax=" + this.d + ", maxRecordSeconds=" + this.e + ", postSummaryLimit=" + this.f + ", showPublishBubble=" + this.g + ", showPublishBubbleContent=" + this.h + ", showPublishBubbleTimeLimit=" + this.i + ", postNoticeImage=" + this.j + ", postButtonImage=" + this.k + ", commentConf=" + this.l + ", tagConf=" + this.m + ", newUserConf=" + this.n + ", createTagTicket=" + this.o + ", tagNameLimit=" + this.p + ", tagTextLimit=" + this.q + ", isUgcTagOpen=" + this.r + ", gameConf=" + this.s + ", userLocation=" + this.t + ", cityNewPostCount=" + this.u + ", videoConf=" + this.v + ", defaultDiscoverPageType=" + this.w + ", selfIeTag=" + this.x + ", useWrongTag=" + this.y + ", selfIeTagMinAge=" + this.z + ", selfIeTagMaxAge=" + this.A + ", topCommentJumpUrl=" + this.B + ", introduceTopCommentUrl=" + this.C + ", isChannelShareGroup=" + this.D + ", channelShareIntervalSecond=" + this.E + ')';
    }

    public final int u() {
        return this.p;
    }

    public final int v() {
        return this.q;
    }

    @NotNull
    public final String w() {
        return this.B;
    }

    public final boolean x() {
        return this.y;
    }

    @Nullable
    public final SparseArray<c1> y() {
        return this.v;
    }

    public final boolean z() {
        return this.D;
    }
}
