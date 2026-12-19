package com.yy.framework.core.ui.gradienttextview;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends CharacterStyle implements UpdateAppearance {
    private final float a;
    private final float b;
    private final float c;
    private final float d;

    @NotNull
    private final a f;

    public b(float r2, float r3, float r4, float r5, @NotNull a r6) {
        Intrinsics.checkNotNullParameter(r6, "gradientColor");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@Nullable TextPaint r10) {
        if (r10 == null) goto L6;
        r10.setShader(new LinearGradient(this.a, this.b, this.c, this.d, r.T0(this.f.a()), null, Shader.TileMode.CLAMP));
        return;
    }
}
