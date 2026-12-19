package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class GradientTextView extends YYTextView {

    @NotNull
    private final int[] a;

    @NotNull
    private final float[] b;

    public GradientTextView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        this.a = new int[]{x0.b(R.color.color_ffba8b), x0.b(R.color.color_ffba8b), x0.b(R.color.white), x0.b(R.color.color_ffb25a), x0.b(R.color.color_ffb25a)};
        this.b = new float[]{0.0f, 0.15f, 0.3f, 0.6f, 1.0f};
    }

    @NotNull
    public final float[] getPosition() {
        return this.b;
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
        getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getHeight(), this.a, this.b, Shader.TileMode.CLAMP));
        return;
    }
}
