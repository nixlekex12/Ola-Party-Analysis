package com.yy.hiyo.bbs.bussiness.post;

import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final a f = null;

    @Nullable
    private final List<PostImage> a;
    private int b;

    @Nullable
    private ArrayList<com.yy.weight.span.d> c;

    @Nullable
    private com.yy.weight.span.d d;
    private int e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public c(@Nullable List<PostImage> r1) {
        this.a = r1;
    }

    private final int b() {
        int r1 = 0;
        if (r.f(this.a) == false) goto L5;
        return 0;
    L5:
        List<PostImage> r0 = this.a;
        if (r0 == null) goto L8;
        int r2 = r0.size();
    L9:
        int r3 = a1.f().m();
        List<PostImage> r4 = this.a;
        if (r4 == null) goto L16;
        PostImage r5 = r4.get(0);
        if (r5 == null) goto L16;
        Integer r6 = r5.getMHeight();
        if (r6 == null) goto L16;
        int r7 = r6.intValue();
    L17:
        List<PostImage> r8 = this.a;
        if (r8 == null) goto L24;
        PostImage r9 = r8.get(0);
        if (r9 == null) goto L24;
        Integer r10 = r9.getMWidth();
        if (r10 == null) goto L24;
        r1 = r10.intValue();
    L24:
        float r11 = 1.25f;
        if (r2 != 1) goto L35;
        if (r7 == r1) goto L40;
        if (r7 == 0) goto L41;
        if (r1 == 0) goto L43;
        float r12 = r3;
        if (r7 <= r1) goto L33;
        float r13 = r12 * 1.25f;
    L42:
        return kotlin.math.a.b(r13);
    L33:
        r13 = ((r12 * 1.0f) * r7) / r1;
        goto L42
    L43:
        return r3;
    L41:
        return r3;
    L40:
        return r3;
    L35:
        if (r7 > r1) goto L39;
        r11 = 1.0f;
    L39:
        return kotlin.math.a.b(r11 * r3) + w0.d(12.0f);
    L16:
        r7 = 0;
        goto L17
    L8:
        r2 = 0;
        goto L9
    }

    private final ArrayList<com.yy.weight.span.d> c() {
        int r0 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r3 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        this.b = (r3 + r0) + x0.d(R.dimen.post_grid_margin);
        ArrayList<com.yy.weight.span.d> r1 = new ArrayList(5);
        r1.add(com.yy.weight.span.d.a(r3, r3));
        r1.add(com.yy.weight.span.d.a(r3, r3));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        return r1;
    }

    private final ArrayList<com.yy.weight.span.d> d(Integer r4, Integer r5) {
        if (r4 == null) goto L16;
        if (r5 == null) goto L16;
        if (r4.intValue() <= 0) goto L16;
        if (r5.intValue() <= 0) goto L16;
        if (Intrinsics.c(r4, r5) == true) goto L16;
        if (r4.intValue() <= r5.intValue()) goto L15;
        int r6 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r2 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        int r7 = (int) (r2 / 2.0f);
        this.b = (r7 + r6) + x0.d(R.dimen.post_grid_margin);
    L17:
        ArrayList<com.yy.weight.span.d> r0 = new ArrayList(4);
        r0.add(com.yy.weight.span.d.a(r2, r7));
        r0.add(com.yy.weight.span.d.a(r6, r6));
        r0.add(com.yy.weight.span.d.a(r6, r6));
        r0.add(com.yy.weight.span.d.a(r6, r6));
        return r0;
    L15:
        r6 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        r2 = (r6 * 2) + x0.d(R.dimen.post_grid_margin);
        r7 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        this.b = r7;
    L16:
        r6 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        this.b = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        r7 = r6;
        r2 = r7;
        goto L17
    }

    private final com.yy.weight.span.d e(Integer r3, Integer r4) {
        if (r3 == null) goto L17;
        if (r4 == null) goto L17;
        if (r3.intValue() <= 0) goto L17;
        if (r4.intValue() <= 0) goto L17;
        if (Intrinsics.c(r3, r4) == true) goto L17;
        if (r3.intValue() <= r4.intValue()) goto L15;
        float r5 = 1.3306452f;
    L16:
        int r6 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        int r7 = (int) (r6 / r5);
    L18:
        this.b = r7;
        com.yy.weight.span.d r8 = com.yy.weight.span.d.a(r6, r7);
        Intrinsics.checkNotNullExpressionValue(r8, "of(showWidth, showHeight)");
        return r8;
    L15:
        r5 = 0.80097085f;
    L17:
        r6 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        r7 = r6;
        goto L18
    }

    private final com.yy.weight.span.d h() {
        return com.yy.weight.span.d.a(a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2), this.b);
    }

    private final ArrayList<com.yy.weight.span.d> i() {
        ArrayList<com.yy.weight.span.d> r0 = new ArrayList();
        List<PostImage> r1 = this.a;
        if (r1 == null) goto L14;
        PostImage r2 = (PostImage) kotlin.collections.r.h0(r1);
        Integer r3 = r2.getMWidth();
        Integer r4 = r2.getMHeight();
        switch(r1.size()) {
            case 0: goto L15;
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L19;
            case 4: goto L18;
            case 5: goto L17;
            case 6: goto L16;
            default: goto L16;
        };
    L10:
        ArrayList<com.yy.weight.span.d> r5 = new ArrayList(2);
        com.yy.weight.span.d r6 = l(r3, r4);
        r5.add(r6);
    L12:
        r5.add(r6);
        return r5;
    L11:
        r5 = new ArrayList(1);
        r6 = e(r3, r4);
        goto L12
    L15:
        return r0;
    L16:
        return j();
    L17:
        return c();
    L18:
        return d(r3, r4);
    L19:
        return k(r3, r4);
    L14:
        return r0;
    }

    private final ArrayList<com.yy.weight.span.d> j() {
        int r0 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r3 = ((((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3) * 2) + x0.d(R.dimen.post_grid_margin);
        this.b = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        ArrayList<com.yy.weight.span.d> r1 = new ArrayList(6);
        r1.add(com.yy.weight.span.d.a(r3, r3));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        return r1;
    }

    private final ArrayList<com.yy.weight.span.d> k(Integer r6, Integer r7) {
        if (r6 == null) goto L16;
        if (r7 == null) goto L16;
        if (r6.intValue() <= 0) goto L16;
        if (r7.intValue() <= 0) goto L16;
        if (Intrinsics.c(r6, r7) == true) goto L16;
        if (r6.intValue() <= r7.intValue()) goto L15;
        int r8 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        int r9 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        this.b = r9;
        int r1 = r8;
        int r2 = r9;
    L17:
        int r10 = r1;
    L18:
        ArrayList<com.yy.weight.span.d> r3 = new ArrayList(3);
        r3.add(com.yy.weight.span.d.a(r2, r8));
        r3.add(com.yy.weight.span.d.a(r10, r1));
        r3.add(com.yy.weight.span.d.a(r10, r1));
        return r3;
    L15:
        int r11 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r12 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        int r4 = x0.d(R.dimen.post_grid_margin);
        int r5 = r4 + (r11 * 2);
        int r13 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        this.b = r13;
        r10 = r11;
        r8 = r13;
        r2 = r5;
        r1 = r12;
    L16:
        int r14 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r15 = (r14 * 2) + x0.d(R.dimen.post_grid_margin);
        this.b = r15;
        r1 = r14;
        r2 = r15;
        r8 = r2;
        goto L17
    }

    private final com.yy.weight.span.d l(Integer r4, Integer r5) {
        if (r4 == null) goto L16;
        if (r5 == null) goto L16;
        if (r4.intValue() <= 0) goto L16;
        if (r5.intValue() <= 0) goto L16;
        if (Intrinsics.c(r4, r5) == true) goto L16;
        if (r4.intValue() <= r5.intValue()) goto L15;
        int r6 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        int r7 = (r6 - x0.d(R.dimen.post_grid_margin)) / 2;
        this.b = r6;
    L17:
        com.yy.weight.span.d r8 = com.yy.weight.span.d.a(r6, r7);
        Intrinsics.checkNotNullExpressionValue(r8, "of(showWidth, showHeight)");
        return r8;
    L15:
        r7 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        r6 = (r7 - x0.d(R.dimen.post_grid_margin)) / 2;
        this.b = r7;
    L16:
        r6 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        this.b = r6;
        r7 = r6;
        goto L17
    }

    public final void a() {
        this.c = i();
        this.d = h();
        this.e = b();
    }

    @Nullable
    public final ArrayList<com.yy.weight.span.d> f() {
        return this.c;
    }

    public final int g() {
        return this.e;
    }

    @Nullable
    public final com.yy.weight.span.d m() {
        return this.d;
    }
}
