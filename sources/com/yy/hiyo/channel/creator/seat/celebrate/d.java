package com.yy.hiyo.channel.creator.seat.celebrate;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.creator.databinding.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends l {

    @NotNull
    public static final a f = null;

    @Nullable
    private DefaultWindow a;

    @Nullable
    private com.yy.hiyo.channel.creator.service.d b;
    private int c;

    @NotNull
    private final i d;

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

    public d(@Nullable Context r5) {
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        i r7 = i.c(r2, this, false);     // Catch: Exception -> L5
    L7:
        this.d = r7;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        setContent(r7.b(), r0);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        r7.b.setOnClickListener(new com.yy.hiyo.channel.creator.seat.celebrate.a(this));
        r7.c.setOnClickListener(new b(this));
        r7.d.setOnClickListener(new c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = i.c(r8, this, false);
        goto L7
    }

    public static /* synthetic */ void U(d r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void V(d r0, View r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void W(d r0, View r1) {
        X(r0, r1);
    }

    private static final void X(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.creator.service.d r3 = r1.b;
        if (r3 == null) goto L5;
        r3.vd(r1.c);
    L5:
        r1.b0();
    }

    private static final void Y(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d0(6);
    }

    private static final void Z(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d0(7);
    }

    private final void d0(int r5) {
        this.c = r5;
        Drawable r0 = this.d.c.getDrawable();
        int r1 = 1;
        if (r5 != 6) goto L5;
        int r3 = 1;
    L6:
        r0.setLevel(r3);
        Drawable r2 = this.d.d.getDrawable();
        if (r5 == 7) goto L10;
        r1 = 0;
    L10:
        r2.setLevel(r1);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    public final void b0() {
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this, true);
    L7:
        this.a = null;
    }

    public final void c0(@NotNull DefaultWindow r2, int r3, @Nullable com.yy.hiyo.channel.creator.service.d r4) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.a = r2;
        this.b = r4;
        r2.getPanelLayer().xc(this, true);
        showBlackMask(true);
        d0(r3);
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = null;
    }
}
