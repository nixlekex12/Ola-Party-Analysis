package com.yy.hiyo.driftbottle.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class GradientTextView extends YYTextView {

    @NotNull
    private final int[] a;

    @NotNull
    private final float[] b;

    public GradientTextView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        this.a = new int[]{x0.b(R.color.color_14aeff), x0.b(R.color.color_14aeff), x0.b(R.color.color_11c7d0), x0.b(R.color.color_0cea92), x0.b(R.color.color_75f182), x0.b(R.color.color_eef86f), x0.b(R.color.color_eef86f)};
        this.b = new float[]{0.0f, 0.15f, 0.3f, 0.5f, 0.7f, 0.9f, 1.0f};
        getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        getPaint().setStrokeWidth(1.4f);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        super.onLayout(r9, r10, r11, r12, r13);
        if (r9 == false) goto L6;
        getPaint().setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, this.a, this.b, Shader.TileMode.CLAMP));
        return;
    }
}
