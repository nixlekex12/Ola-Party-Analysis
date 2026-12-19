package com.yy.hiyo.channel.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class SvgaProgressView extends YYConstraintLayout {

    @NotNull
    public static final a l = null;

    @NotNull
    private final YYView d;

    @NotNull
    private final YYSvgaImageView f;

    @NotNull
    private final YYSvgaImageView g;
    private boolean h;

    @Nullable
    private com.yy.hiyo.dyres.inner.d i;

    @Nullable
    private com.yy.hiyo.dyres.inner.d j;
    private float k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public SvgaProgressView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        View.inflate(r2, getLayoutId(), this);
        View r4 = findViewById(R.id.progressDivide);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.progressDivide)");
        this.d = (YYView) r4;
        View r5 = findViewById(R.id.leftSvgaImg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.leftSvgaImg)");
        this.f = (YYSvgaImageView) r5;
        View r6 = findViewById(R.id.rightSvgaImg);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.rightSvgaImg)");
        this.g = (YYSvgaImageView) r6;
    }

    private final void D3(float r3) {
        s3();
        YYView r0 = this.d;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L7;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        r2.z = r3;
        r0.setLayoutParams(r2);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    private final void r3(long r4, YYSvgaImageView r6, com.yy.hiyo.dyres.inner.d r7, boolean r8) {
        if (r4 > 0) goto L5;
        r6.I();
        r6.setVisibility(4);
        return;
    L5:
        if (r6.m() == false) goto L8;
        if (r8 == true) goto L8;
        return;
    L8:
        r6.setVisibility(0);
        if (r7 == null) goto L13;
        DyResLoader.a.m(r6, r7, true);
        return;
    }

    public static /* synthetic */ void v3(SvgaProgressView r0, long r1, boolean r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 2) == 0) goto L6;
        r3 = false;
    L6:
        r0.u3(r1, r3);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLeftVisibility");
    }

    public static /* synthetic */ void y3(SvgaProgressView r0, long r1, boolean r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 2) == 0) goto L6;
        r3 = false;
    L6:
        r0.w3(r1, r3);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateRightVisibility");
    }

    public final void B3(float r1) {
        D3(r1);
    }

    public final void C3(int r2) {
        D3(r2 / 100.0f);
    }

    public int getLayoutId() {
        return R.layout.layout_svga_progress;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3() {
        if (this.h == false) goto L5;
        return;
    L5:
        int r0 = getHeight();
        float r1 = this.k;
        if (r1 <= 0.0f) goto L8;
        int r2 = (int) (r0 * r1);
    L10:
        if (this.h == true) goto L21;
        if (r2 <= 0) goto L22;
        YYSvgaImageView r3 = this.f;
        ViewGroup.LayoutParams r4 = r3.getLayoutParams();
        if (r4 == null) goto L20;
        r4.width = r2;
        r3.setLayoutParams(r4);
        YYSvgaImageView r5 = this.g;
        ViewGroup.LayoutParams r6 = r5.getLayoutParams();
        if (r6 == null) goto L18;
        r6.width = r2;
        r5.setLayoutParams(r6);
        this.h = true;
        return;
    L18:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L20:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L22:
        return;
    L21:
        return;
    L8:
        r2 = getWidth();
        goto L10
    }

    public final void setDimensionRatio(float r1) {
        this.k = r1;
    }

    public final void t3() {
        this.f.I();
        this.g.I();
    }

    public final void u3(long r7, boolean r9) {
        r3(r7, this.f, this.i, r9);
    }

    public final void w3(long r7, boolean r9) {
        r3(r7, this.g, this.j, r9);
    }

    public final void z3(@NotNull com.yy.hiyo.dyres.inner.d r2, @NotNull com.yy.hiyo.dyres.inner.d r3) {
        Intrinsics.checkNotNullParameter(r2, "left");
        Intrinsics.checkNotNullParameter(r3, "right");
        this.i = r2;
        this.j = r3;
    }
}
