package com.yy.hiyo.channel.component.common.dialog;

import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.weight.bubble.BubbleFrameLayout;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final View b;
    private final boolean c;
    private final boolean d;

    @Nullable
    private final BubbleFrameLayout e;

    @Nullable
    private final View f;

    @NotNull
    private final Direction[] g;

    @NotNull
    private final j h;
    private final boolean i;

    @Nullable
    private final Function0<Unit> j;

    @Nullable
    private final Function0<Unit> k;

    public a(@NotNull ViewGroup r2, @NotNull View r3, boolean r4, boolean r5, @Nullable BubbleFrameLayout r6, @Nullable View r7, @NotNull Direction[] r8, @NotNull j r9, boolean r10, @Nullable Function0<Unit> r11, @Nullable Function0<Unit> r12) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "contentView");
        Intrinsics.checkNotNullParameter(r8, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        Intrinsics.checkNotNullParameter(r9, "offSet");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
    }

    public /* synthetic */ a(ViewGroup r16, View r17, boolean r18, boolean r19, BubbleFrameLayout r20, View r21, Direction[] r22, j r23, boolean r24, Function0 r25, Function0 r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 4) == 0) goto L5;
        boolean r6 = true;
    L7:
        if ((r27 & 8) == 0) goto L9;
        boolean r7 = false;
    L11:
        if ((r27 & 16) == 0) goto L13;
        BubbleFrameLayout r8 = null;
    L15:
        if ((r27 & 32) == 0) goto L17;
        View r9 = null;
    L19:
        if ((r27 & 64) == 0) goto L21;
        Direction[] r10 = Direction.Companion.a();
    L23:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L25;
        j r11 = new j(0, 0, 3, null);
    L27:
        if ((r27 & 256) == 0) goto L29;
        boolean r12 = true;
    L31:
        if ((r27 & 512) == 0) goto L33;
        Function0 r13 = null;
    L35:
        if ((r27 & Segment.SHARE_MINIMUM) == 0) goto L37;
        Function0 r14 = null;
    L38:
        this(r16, r17, r6, r7, r8, r9, r10, r11, r12, r13, r14);
        return;
    L37:
        r14 = r26;
        goto L38
    L33:
        r13 = r25;
        goto L35
    L29:
        r12 = r24;
        goto L31
    L25:
        r11 = r23;
        goto L27
    L21:
        r10 = r22;
        goto L23
    L17:
        r9 = r21;
        goto L19
    L13:
        r8 = r20;
        goto L15
    L9:
        r7 = r19;
        goto L11
    L5:
        r6 = r18;
        goto L7
    }

    public final boolean a() {
        return this.i;
    }

    @Nullable
    public final View b() {
        return this.f;
    }

    @Nullable
    public final BubbleFrameLayout c() {
        return this.e;
    }

    @NotNull
    public final ViewGroup d() {
        return this.a;
    }

    @NotNull
    public final View e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (this.i == r6.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r6.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r6.k) == true) goto L41;
        return false;
    L41:
        return true;
    }

    @NotNull
    public final Direction[] f() {
        return this.g;
    }

    @NotNull
    public final j g() {
        return this.h;
    }

    @Nullable
    public final Function0<Unit> h() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        boolean r1 = this.c;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.d;
        ?? r6 = r5;
        if (r5 == false) goto L8;
        r6 = 1;
    L8:
        int r7 = (r4 + r6) * 31;
        BubbleFrameLayout r8 = this.e;
        int r9 = 0;
        if (r8 != null) goto L11;
        int r10 = 0;
    L12:
        int r11 = (r7 + r10) * 31;
        View r12 = this.f;
        if (r12 != null) goto L15;
        int r13 = 0;
    L16:
        int r14 = (((((r11 + r13) * 31) + Arrays.hashCode(this.g)) * 31) + this.h.hashCode()) * 31;
        boolean r15 = this.i;
        if (r15 == true) goto L20;
        r2 = r15;
    L20:
        int r16 = (r14 + r2) * 31;
        Function0<Unit> r17 = this.j;
        if (r17 != null) goto L23;
        int r18 = 0;
    L24:
        int r19 = (r16 + r18) * 31;
        Function0<Unit> r20 = this.k;
        if (r20 == null) goto L29;
        r9 = r20.hashCode();
    L29:
        return r19 + r9;
    L23:
        r18 = r17.hashCode();
        goto L24
    L15:
        r13 = r12.hashCode();
        goto L16
    L11:
        r10 = r8.hashCode();
        goto L12
    }

    @Nullable
    public final Function0<Unit> i() {
        return this.j;
    }

    public final boolean j() {
        return this.d;
    }

    public final boolean k() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "DialogParam(container=" + this.a + ", contentView=" + this.b + ", isCenter=" + this.c + ", isBubble=" + this.d + ", bubbleLayout=" + this.e + ", bubbleAnchorTo=" + this.f + ", direction=" + Arrays.toString(this.g) + ", offSet=" + this.h + ", autoHideOnTouchOutSize=" + this.i + ", onOutSideClick=" + this.j + ", onDismiss=" + this.k + ')';
    }
}
