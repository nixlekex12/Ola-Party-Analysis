package com.yy.hiyo.channel.plugins.cp.room.panel;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class HeartSvgaView extends YYFrameLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.cp.databinding.d a;
    private final double b;
    private double c;

    @NotNull
    private final Function0<Unit> d;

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

    public HeartSvgaView(@NotNull Context r7, @NotNull AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "attributeSet");
        super(r7, r8);
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r1 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.cp.databinding.d r10 = com.yy.hiyo.channel.plugins.cp.databinding.d.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…eartViewBinding::inflate)");
        this.a = r10;
        this.b = (((double) a1.f().m()) * 0.25d) * 0.55d;
        this.d = new HeartSvgaView$runnable$1(this);
        double r2 = (((double) a1.f().m()) * 0.36d) - ((double) w0.d(20));
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r3 = r10.d;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.plugins.cp.d.c;
        Intrinsics.checkNotNullExpressionValue(r4, "cp_progress");
        r0.m(r3, r4, true);
        YYSvgaImageView r11 = r10.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.progressSvga");
        ViewGroup.LayoutParams r12 = r11.getLayoutParams();
        if (r12 == null) goto L12;
        FrameLayout.LayoutParams r13 = (FrameLayout.LayoutParams) r12;
        int r5 = (int) r2;
        r13.width = r5;
        r13.height = r5;
        r13.topMargin = (int) (r2 * 0.33d);
        r11.setLayoutParams(r13);
        return;
    L12:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r14 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r10 = com.yy.hiyo.channel.plugins.cp.databinding.d.c(r14, this, true);
        goto L7
    }

    public static final /* synthetic */ double gc(HeartSvgaView r2) {
        return r2.c;
    }

    public static final /* synthetic */ void hc(HeartSvgaView r0, double r1) {
        r0.c = r1;
    }

    public final void M() {
        this.a.d.A();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(double r6) {
        if (r6 <= 1.0d) goto L6;
        r6 = 1.0d;
    L8:
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, this, "");
        r0.setDuration(1000);
        r0.setInterpolator(new AccelerateDecelerateInterpolator());
        double r1 = this.b * r6;
        m.l("HeartSvgaView", "updateProgress transAnimY " + r1 + ", progress " + r6, new Object[0]);
        r0.play(g.b(this.a.d, "translationY", new float[]{-((float) r1)}));
        r0.start();
        if (this.a.d.m() == true) goto L12;
        this.a.d.A();
        return;
    L12:
        return;
    L6:
        if (r6 >= 0.0d) goto L8;
        r6 = 0.0d;
        goto L8
    }
}
