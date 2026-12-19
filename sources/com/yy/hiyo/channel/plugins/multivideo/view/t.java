package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class t extends YYFrameLayout {

    @NotNull
    private final String a;

    public t(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        super(r2);
        this.a = "full";
    }

    private final ViewGroup.LayoutParams gc(com.yy.hiyo.voice.base.bean.i r4) {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r4.e(), r4.a());
        r0.topMargin = r4.g();
        r0.setMarginStart(r4.f());
        return r0;
    }

    @NotNull
    public final String getFULL_TAG() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hc() {
        removeAllViews();
    }

    public final void jc(long r1) {
        View r2 = findViewWithTag(Long.valueOf(r1));
        if ((r2 instanceof u) == false) goto L5;
        u r3 = (u) r2;
    L6:
        if (r3 == null) goto L9;
        r3.U();
        return;
    L9:
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void lc(long r4, @NotNull com.yy.hiyo.voice.base.bean.i r6) {
        Intrinsics.checkNotNullParameter(r6, "videoPosition");
        View r0 = findViewWithTag(Long.valueOf(r4));
        if ((r0 instanceof u) == false) goto L5;
        u r1 = (u) r0;
    L6:
        if (r1 != null) goto L10;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        r1 = new u(r2);
        r1.setTag(Long.valueOf(r4));
    L8:
        r1.X(r4, this, gc(r6));
        return;
    L10:
        if (r1.V() == false) goto L12;
        r1.U();
        goto L8
    L12:
        r1.setLayoutParams(gc(r6));
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void mc(@NotNull ArrayList<com.yy.hiyo.voice.base.bean.i> r4) {
        Intrinsics.checkNotNullParameter(r4, "videoLayoutParams");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L13;
        com.yy.hiyo.voice.base.bean.i r0 = (com.yy.hiyo.voice.base.bean.i) r5.next();
        View r1 = findViewWithTag(Long.valueOf(r0.d()));
        if ((r1 instanceof u) == false) goto L8;
        u r2 = (u) r1;
    L9:
        if (r2 == null) goto L4;
        if (r2.V() == true) goto L4;
        r2.setLayoutParams(gc(r0));
        goto L4
    L8:
        r2 = null;
        goto L9
    }
}
