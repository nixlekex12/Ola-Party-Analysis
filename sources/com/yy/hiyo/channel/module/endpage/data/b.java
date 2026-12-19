package com.yy.hiyo.channel.module.endpage.data;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetEndPageRes;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a p = null;
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final boolean f;
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final int m;
    private long n;

    @Nullable
    private d o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a(@NotNull GetEndPageRes r23) {
            Intrinsics.checkNotNullParameter(r23, CrashHianalyticsData.MESSAGE);
            Integer r3 = r23.show_time;
            Intrinsics.checkNotNullExpressionValue(r3, "show_time");
            int r4 = r3.intValue();
            Integer r5 = r23.enter_count;
            Intrinsics.checkNotNullExpressionValue(r5, "enter_count");
            int r6 = r5.intValue();
            Integer r7 = r23.enter_count_delta;
            Intrinsics.checkNotNullExpressionValue(r7, "enter_count_delta");
            int r8 = r7.intValue();
            Integer r9 = r23.fan_count;
            Intrinsics.checkNotNullExpressionValue(r9, "fan_count");
            int r10 = r9.intValue();
            Integer r11 = r23.fan_count_delta;
            Intrinsics.checkNotNullExpressionValue(r11, "fan_count_delta");
            int r12 = r11.intValue();
            Boolean r13 = r23.recommend;
            Intrinsics.checkNotNullExpressionValue(r13, "recommend");
            boolean r14 = r13.booleanValue();
            Integer r15 = r23.exposure_delta;
            Intrinsics.checkNotNullExpressionValue(r15, "exposure_delta");
            int r16 = r15.intValue();
            Integer r17 = r23.audio_show_time;
            Intrinsics.checkNotNullExpressionValue(r17, "audio_show_time");
            int r18 = r17.intValue();
            Integer r19 = r23.audio_enter_count;
            Intrinsics.checkNotNullExpressionValue(r19, "audio_enter_count");
            int r110 = r19.intValue();
            Integer r111 = r23.audio_fan_count;
            Intrinsics.checkNotNullExpressionValue(r111, "audio_fan_count");
            int r112 = r111.intValue();
            Integer r113 = r23.video_show_time;
            Intrinsics.checkNotNullExpressionValue(r113, "video_show_time");
            int r114 = r113.intValue();
            Integer r115 = r23.video_enter_count;
            Intrinsics.checkNotNullExpressionValue(r115, "video_enter_count");
            int r116 = r115.intValue();
            Integer r117 = r23.video_fan_count;
            Intrinsics.checkNotNullExpressionValue(r117, "video_fan_count");
            return new b(r4, r6, r8, r10, r12, r14, r16, r18, r110, r112, r114, r116, r117.intValue(), r23.start_time.longValue() * ((long) 1000), null);
        }
    }

    static {
        p = new a(null);
    }

    public b() {
        this(0, 0, 0, 0, 0, false, 0, 0, 0, 0, 0, 0, 0, 0, null, 32767, null);
    }

    public b(int r4, int r5, int r6, int r7, int r8, boolean r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, long r17, @Nullable d r19) {
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r7;
        this.e = r8;
        this.f = r9;
        this.g = r10;
        this.h = r11;
        this.i = r12;
        this.j = r13;
        this.k = r14;
        this.l = r15;
        this.m = r16;
        this.n = r17;
        this.o = r19;
    }

    public /* synthetic */ b(int r17, int r18, int r19, int r20, int r21, boolean r22, int r23, int r24, int r25, int r26, int r27, int r28, int r29, long r30, d r32, int r33, DefaultConstructorMarker r34) {
        int r2 = 0;
        if ((r33 & 1) == 0) goto L5;
        int r1 = 0;
    L7:
        if ((r33 & 2) == 0) goto L9;
        int r3 = 0;
    L11:
        if ((r33 & 4) == 0) goto L13;
        int r4 = 0;
    L15:
        if ((r33 & 8) == 0) goto L17;
        int r5 = 0;
    L19:
        if ((r33 & 16) == 0) goto L21;
        int r6 = 0;
    L23:
        if ((r33 & 32) == 0) goto L25;
        boolean r7 = false;
    L27:
        if ((r33 & 64) == 0) goto L29;
        int r8 = 0;
    L31:
        if ((r33 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r9 = 0;
    L35:
        if ((r33 & 256) == 0) goto L37;
        int r10 = 0;
    L39:
        if ((r33 & 512) == 0) goto L41;
        int r11 = 0;
    L43:
        if ((r33 & Segment.SHARE_MINIMUM) == 0) goto L45;
        int r12 = 0;
    L47:
        if ((r33 & 2048) == 0) goto L49;
        int r13 = 0;
    L51:
        if ((r33 & 4096) != 0) goto L55;
        r2 = r29;
    L55:
        if ((r33 & Segment.SIZE) == 0) goto L57;
        long r14 = 0;
    L59:
        if ((r33 & 16384) == 0) goto L61;
        d r0 = null;
    L62:
        this(r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r2, r14, r0);
        return;
    L61:
        r0 = r32;
        goto L62
    L57:
        r14 = r30;
        goto L59
    L49:
        r13 = r28;
        goto L51
    L45:
        r12 = r27;
        goto L47
    L41:
        r11 = r26;
        goto L43
    L37:
        r10 = r25;
        goto L39
    L33:
        r9 = r24;
        goto L35
    L29:
        r8 = r23;
        goto L31
    L25:
        r7 = r22;
        goto L27
    L21:
        r6 = r21;
        goto L23
    L17:
        r5 = r20;
        goto L19
    L13:
        r4 = r19;
        goto L15
    L9:
        r3 = r18;
        goto L11
    L5:
        r1 = r17;
        goto L7
    }

    public final int a() {
        return this.i;
    }

    public final int b() {
        return this.j;
    }

    public final int c() {
        return this.h;
    }

    public final int d() {
        return this.b;
    }

    public final int e() {
        return this.c;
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
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L45;
        return false;
    L45:
        if (this.m == r9.m) goto L48;
        return false;
    L48:
        if (this.n == r9.n) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.o, r9.o) == true) goto L53;
        return false;
    L53:
        return true;
    }

    public final int f() {
        return this.d;
    }

    public final int g() {
        return this.e;
    }

    @Nullable
    public final d h() {
        return this.o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    public int hashCode() {
        int r0 = ((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31;
        boolean r1 = this.f;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (((((((((((((((((r0 + r2) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31) + this.m) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.n)) * 31;
        d r4 = this.o;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return r3 + r5;
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    public final boolean i() {
        return this.f;
    }

    public final long j() {
        return this.n;
    }

    public final int k() {
        return this.a;
    }

    public final int l() {
        return this.l;
    }

    public final int m() {
        return this.m;
    }

    public final int n() {
        return this.k;
    }

    public final void o(@Nullable d r1) {
        this.o = r1;
    }

    @NotNull
    public String toString() {
        return "EndPageData(showTime=" + this.a + ", enterCount=" + this.b + ", enterCountDelta=" + this.c + ", fanCount=" + this.d + ", fanCountDelta=" + this.e + ", recommend=" + this.f + ", exposureDelta=" + this.g + ", audioShowTime=" + this.h + ", audioEnterCount=" + this.i + ", audioFanCount=" + this.j + ", videoShowTime=" + this.k + ", videoEnterCount=" + this.l + ", videoFanCount=" + this.m + ", roomCreateTime=" + this.n + ", localData=" + this.o + ')';
    }
}
