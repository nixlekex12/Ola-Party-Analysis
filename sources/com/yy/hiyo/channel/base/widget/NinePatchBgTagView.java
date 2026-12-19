package com.yy.hiyo.channel.base.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.lifecycle.Lifecycle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.databinding.t;
import com.yy.hiyo.mvp.base.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class NinePatchBgTagView extends YYConstraintLayout {

    @NotNull
    private final t d;

    @NotNull
    private String f;

    @NotNull
    private final x g;

    public NinePatchBgTagView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        t r6 = t.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…tTagViewBinding::inflate)");
        this.d = r6;
        this.f = "";
        this.g = new x(null, 1, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = t.b(r7, this);
        goto L7
    }

    @SuppressLint({"Recycle"})
    public NinePatchBgTagView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        t r8 = t.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tTagViewBinding::inflate)");
        this.d = r8;
        this.f = "";
        this.g = new x(null, 1, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = t.b(r9, this);
        goto L7
    }

    @NotNull
    public final x getMLifeCycleOwner() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g.E0(Lifecycle.Event.ON_START);
        this.g.E0(Lifecycle.Event.ON_RESUME);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.E0(Lifecycle.Event.ON_PAUSE);
        this.g.E0(Lifecycle.Event.ON_STOP);
        this.g.E0(Lifecycle.Event.ON_DESTROY);
    }

    public final void r3(@NotNull String r7, @Nullable String r8, @NotNull String r9, @Nullable String r10) {
        Intrinsics.checkNotNullParameter(r7, "bgNinePatchUrl");
        Intrinsics.checkNotNullParameter(r9, "leftIconUrl");
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        this.f = r10;
        this.d.g.setText(r8);
        NinePatchImageView r11 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.bgNinePatchImg");
        int r12 = x1.e;
        NinePatchImageView.r(r11, CommonExtensionsKt.C(r7, r12, 0, false, 6, null), 0, 2, null);
        com.yy.base.imageloader.g.Q(this.d.f, CommonExtensionsKt.C(r9, r12, 0, false, 6, null));
        YYSvgaImageView r13 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.bgIdSvga");
        com.yy.weight.extensions.k.J(r13);
    }

    public final void setFont(@NotNull FontUtils.FontType r3) {
        Intrinsics.checkNotNullParameter(r3, "fontType");
        YYTextView r0 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvName");
        com.yy.weight.extensions.k.D(r0, r3);
    }

    public final void setGrayImg(@NotNull RecycleImageView r3) {
        Intrinsics.checkNotNullParameter(r3, "imgView");
        ColorMatrix r0 = new ColorMatrix();
        r0.setSaturation(0.0f);
        r3.setColorFilter(new ColorMatrixColorFilter(r0));
    }

    public final void setTextColor(int r2) {
        this.d.g.setTextColor(r2);
    }

    public final void setTextColor(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.COLOR);
        this.d.g.setTextColor(com.yy.base.utils.i.f(r3, -1));
    }

    public final void setTextFont(@Nullable Typeface r2) {
        if (r2 == null) goto L5;
        FontUtils.d(this.d.g, r2);
        return;
    }

    public final void setTextSize(float r2) {
        this.d.g.setTextSize(r2);
    }

    public final void setTextSizeOfPx(float r3) {
        this.d.g.setTextSize(0, r3);
    }
}
