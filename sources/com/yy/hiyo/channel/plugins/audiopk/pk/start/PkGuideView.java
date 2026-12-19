package com.yy.hiyo.channel.plugins.audiopk.pk.start;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.util.u;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PkGuideView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.databinding.a d;

    @NotNull
    private final Paint f;

    @NotNull
    private final Path g;

    @NotNull
    private final Path h;

    @JvmOverloads
    public PkGuideView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PkGuideView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.audiopk.databinding.a r8 = com.yy.hiyo.channel.plugins.audiopk.databinding.a.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, AudioPkGuideBinding::inflate)");
        this.d = r8;
        Paint r9 = new Paint();
        this.f = r9;
        this.g = new Path();
        this.h = new Path();
        com.yy.weight.extensions.k.J(this);
        setWillNotDraw(false);
        r9.setAntiAlias(true);
        r9.setColor(-654311424);
        r9.setStyle(Paint.Style.FILL);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.audiopk.databinding.a.b(r10, this);
        goto L7
    }

    public /* synthetic */ PkGuideView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(PkGuideView r0) {
        v3(r0);
    }

    public static /* synthetic */ void s3(PkGuideView r0) {
        z3(r0);
    }

    public static /* synthetic */ void t3(PkGuideView r0, View r1) {
        w3(r0, r1);
    }

    private static final void v3(PkGuideView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y3();
    }

    private static final void w3(PkGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.y3();
    }

    private static final void z3(PkGuideView r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    public final void B3(@NotNull List<? extends RectF> r9, @NotNull RectF r10) {
        Intrinsics.checkNotNullParameter(r9, "seatRect");
        Intrinsics.checkNotNullParameter(r10, "contributeRect");
        if (u.j(this) == false) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r0 = this.d.g.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) r0;
        r1.topMargin = (int) r9.get(0).top;
        r1.width = (((int) r9.get(1).right) - ((int) r9.get(0).left)) + w0.d(8);
        r1.height = (((int) r9.get(3).bottom) - ((int) r9.get(0).top)) + w0.d(16);
        this.d.g.setLayoutParams(r1);
        ViewGroup.LayoutParams r2 = this.d.d.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r2;
        r3.topMargin = ((int) r10.height()) - w0.d(48);
        this.d.d.setLayoutParams(r3);
        this.g.rewind();
        this.h.rewind();
        this.g.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), Path.Direction.CW);
        Iterator<T> r11 = r9.iterator();
    L7:
        if (r11.hasNext() == false) goto L9;
        this.h.addRoundRect((RectF) r11.next(), CommonExtensionsKt.d(10).floatValue(), CommonExtensionsKt.d(10).floatValue(), Path.Direction.CW);
        goto L7
    L9:
        Path r12 = new Path();
        float r4 = 4;
        r12.moveTo(r10.left, r10.top + w0.d(r4));
        r12.rLineTo(r10.centerX(), w0.d(r4));
        r12.rLineTo(CommonExtensionsKt.d(14).floatValue(), 0.0f);
        r12.rQuadTo(CommonExtensionsKt.d(4).floatValue(), 0.0f, CommonExtensionsKt.d(6).floatValue(), CommonExtensionsKt.d(14).floatValue());
        float r5 = 20;
        r12.lineTo(r10.right - w0.d(r5), r10.top + w0.d(r5));
        r12.lineTo(r10.right, r10.top);
        r12.lineTo(r10.right, r10.bottom);
        r12.rLineTo(0.0f, w0.d(-30));
        r12.lineTo(r10.left, r10.bottom - w0.d(30));
        r12.close();
        float r6 = w0.d(88);
        float r7 = w0.d(18);
        float r8 = w0.d(r4);
        float r13 = ((r10.left + (r10.width() / 2.0f)) - (r6 / 2.0f)) - r8;
        this.h.addRoundRect(new RectF(r13, r10.bottom - w0.d(54), (r6 + r13) + (2 * r8), r10.bottom - w0.d(14)), r7, r7, Path.Direction.CW);
        this.h.addPath(r12);
        this.h.op(this.g, Path.Op.REVERSE_DIFFERENCE);
        requestLayout();
        invalidate();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        r3.drawPath(this.h, this.f);
        super.dispatchDraw(r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void u3() {
        setAlpha(0.0f);
        com.yy.weight.extensions.k.Y(this);
        ViewCompat.e(this).b(1.0f).o();
        postDelayed(new a(this), 10000);
        setOnClickListener(new b(this));
    }

    public final void y3() {
        ViewCompat.e(this).b(0.0f).r(new c(this)).o();
    }
}
