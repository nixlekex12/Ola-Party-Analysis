package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class GradientLightUpTextView extends YYTextView {

    @NotNull
    private final int[] a;

    @NotNull
    private final float[] b;

    public GradientLightUpTextView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "attributeSet");
        super(r3, r4);
        this.a = new int[]{com.yy.base.utils.i.e("#ffe7ad"), com.yy.base.utils.i.e("#ffffff")};
        this.b = new float[]{0.0f, 1.0f};
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        super.onLayout(r9, r10, r11, r12, r13);
        if (r9 == false) goto L6;
        getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredHeight(), this.a, this.b, Shader.TileMode.MIRROR));
        return;
    }
}
