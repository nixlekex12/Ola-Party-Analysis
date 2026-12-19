package com.yy.hiyo.bbs.base.bean.sectioninfo;

import com.yy.base.utils.x1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class m extends b {

    @Nullable
    private ArrayList<PostImage> a;

    @Nullable
    private ArrayList<com.yy.weight.span.d> b;

    @Nullable
    private com.yy.weight.span.d c;
    private int d;

    public m() {
    }

    private final void e(List<PostImage> r1) {
        f(r1);
    }

    private final void f(List<PostImage> r8) {
        if (r8 == null) goto L5;
        int r1 = r8.size();
    L6:
        if (r1 <= 0) goto L29;
        com.yy.hiyo.bbs.bussiness.post.c r2 = new com.yy.hiyo.bbs.bussiness.post.c(r8);
        r2.a();
        this.b = r2.f();
        this.c = r2.m();
        this.d = r2.g();
        ArrayList<com.yy.weight.span.d> r3 = this.b;
        if (r3 == null) goto L34;
        Iterator<T> r4 = r3.iterator();
        int r5 = 0;
    L11:
        if (r4.hasNext() == false) goto L35;
        Object r6 = r4.next();
        int r7 = r5 + 1;
        if (r5 >= 0) goto L15;
        r.v();
    L15:
        com.yy.weight.span.d r9 = (com.yy.weight.span.d) r6;
        boolean r10 = true;
        String r11 = x1.v(r9.a, r9.b, true);
        Intrinsics.checkNotNullExpressionValue(r11, "getThumbnailPostfixPx(si…width, size.height, true)");
        if (r8 == null) goto L18;
        int r12 = r8.size();
    L19:
        if (r12 <= r5) goto L28;
        Intrinsics.e(r8);
        PostImage r13 = r8.get(r5);
        String r14 = r13.getMThumbnail();
        if (r14 != null) goto L23;
    L26:
        if (r10 == false) goto L28;
        r13.setMThumbnail(r13.getMUrl() + r11);
        goto L28
    L23:
        if (r14.length() == 0) goto L26;
        r10 = false;
    L28:
        r5 = r7;
        goto L11
    L18:
        r12 = 0;
        goto L19
    L35:
        return;
    L34:
        return;
    L29:
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Nullable
    public final ArrayList<PostImage> a() {
        return this.a;
    }

    @Nullable
    public final com.yy.weight.span.d b() {
        return this.c;
    }

    @Nullable
    public final ArrayList<com.yy.weight.span.d> c() {
        return this.b;
    }

    public final void d(@Nullable ArrayList<PostImage> r1) {
        e(r1);
        this.a = r1;
    }
}
