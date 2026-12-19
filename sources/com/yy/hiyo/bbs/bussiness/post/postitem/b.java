package com.yy.hiyo.bbs.bussiness.post.postitem;

import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.PostImage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;
    private static int b;

    static {
        a = new b();
    }

    private b() {
    }

    private final ArrayList<com.yy.weight.span.d> a() {
        int r0 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r3 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        b = (r3 + r0) + x0.d(R.dimen.post_grid_margin);
        ArrayList<com.yy.weight.span.d> r1 = new ArrayList(5);
        r1.add(com.yy.weight.span.d.a(r3, r3));
        r1.add(com.yy.weight.span.d.a(r3, r3));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        return r1;
    }

    private final ArrayList<com.yy.weight.span.d> b(Integer r4, Integer r5) {
        if (r4 == null) goto L16;
        if (r5 == null) goto L16;
        if (r4.intValue() <= 0) goto L16;
        if (r5.intValue() <= 0) goto L16;
        if (Intrinsics.c(r4, r5) == true) goto L16;
        if (r4.intValue() <= r5.intValue()) goto L15;
        int r6 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r2 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        int r7 = (int) (r2 / 2.0f);
        b = (r7 + r6) + x0.d(R.dimen.post_grid_margin);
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
        b = r7;
    L16:
        r6 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        b = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        r7 = r6;
        r2 = r7;
        goto L17
    }

    private final com.yy.weight.span.d c(Integer r3, Integer r4) {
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
        b = r7;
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

    private final ArrayList<com.yy.weight.span.d> f() {
        int r0 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r3 = ((((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3) * 2) + x0.d(R.dimen.post_grid_margin);
        b = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        ArrayList<com.yy.weight.span.d> r1 = new ArrayList(6);
        r1.add(com.yy.weight.span.d.a(r3, r3));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        r1.add(com.yy.weight.span.d.a(r0, r0));
        return r1;
    }

    private final ArrayList<com.yy.weight.span.d> g(Integer r6, Integer r7) {
        if (r6 == null) goto L16;
        if (r7 == null) goto L16;
        if (r6.intValue() <= 0) goto L16;
        if (r7.intValue() <= 0) goto L16;
        if (Intrinsics.c(r6, r7) == true) goto L16;
        if (r6.intValue() <= r7.intValue()) goto L15;
        int r8 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        int r9 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        b = r9;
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
        b = r13;
        r10 = r11;
        r8 = r13;
        r2 = r5;
        r1 = r12;
    L16:
        int r14 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - (x0.d(R.dimen.post_grid_margin) * 2)) / 3;
        int r15 = (r14 * 2) + x0.d(R.dimen.post_grid_margin);
        b = r15;
        r1 = r14;
        r2 = r15;
        r8 = r2;
        goto L17
    }

    private final com.yy.weight.span.d h(Integer r4, Integer r5) {
        if (r4 == null) goto L16;
        if (r5 == null) goto L16;
        if (r4.intValue() <= 0) goto L16;
        if (r5.intValue() <= 0) goto L16;
        if (Intrinsics.c(r4, r5) == true) goto L16;
        if (r4.intValue() <= r5.intValue()) goto L15;
        int r6 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        int r7 = (r6 - x0.d(R.dimen.post_grid_margin)) / 2;
        b = r6;
    L17:
        com.yy.weight.span.d r8 = com.yy.weight.span.d.a(r6, r7);
        Intrinsics.checkNotNullExpressionValue(r8, "of(showWidth, showHeight)");
        return r8;
    L15:
        r7 = a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2);
        r6 = (r7 - x0.d(R.dimen.post_grid_margin)) / 2;
        b = r7;
    L16:
        r6 = ((a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2)) - x0.d(R.dimen.post_grid_margin)) / 2;
        b = r6;
        r7 = r6;
        goto L17
    }

    @Nullable
    public final com.yy.weight.span.d d() {
        return com.yy.weight.span.d.a(a1.f().m() - (x0.d(R.dimen.post_left_margin) * 2), b);
    }

    @Nullable
    public final ArrayList<com.yy.weight.span.d> e(@Nullable List<PostImage> r5) {
        ArrayList<com.yy.weight.span.d> r0 = new ArrayList();
        if (r5 == null) goto L20;
        PostImage r1 = (PostImage) r.h0(r5);
        Integer r2 = null;
        if (r1 == null) goto L7;
        Integer r3 = r1.getMWidth();
    L8:
        if (r1 == null) goto L11;
        r2 = r1.getMHeight();
    L11:
        switch(r5.size()) {
            case 0: goto L21;
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L25;
            case 4: goto L24;
            case 5: goto L23;
            case 6: goto L22;
            default: goto L22;
        };
    L16:
        ArrayList<com.yy.weight.span.d> r4 = new ArrayList(2);
        com.yy.weight.span.d r6 = a.h(r3, r2);
        r4.add(r6);
    L18:
        r4.add(r6);
        return r4;
    L17:
        r4 = new ArrayList(1);
        r6 = a.c(r3, r2);
        goto L18
    L21:
        return r0;
    L22:
        return a.f();
    L23:
        return a.a();
    L24:
        return a.b(r3, r2);
    L25:
        return a.g(r3, r2);
    L7:
        r3 = null;
        goto L8
    L20:
        return r0;
    }
}
