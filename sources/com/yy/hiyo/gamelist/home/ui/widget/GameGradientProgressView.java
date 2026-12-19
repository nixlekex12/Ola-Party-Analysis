package com.yy.hiyo.gamelist.home.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameGradientProgressView extends View {
    private float a;
    private Paint b;
    private Paint c;

    @NotNull
    private final int[] d;
    private final float f;

    @JvmOverloads
    public GameGradientProgressView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GameGradientProgressView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.d = new int[]{Color.parseColor("#FFBB00"), Color.parseColor("#FF8000")};
        this.f = w0.d(5);
        a(r3, r4);
        b();
    }

    public /* synthetic */ GameGradientProgressView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void a(Context r1, AttributeSet r2) {
    }

    private final void b() {
        Paint r0 = new Paint(1);
        r0.setColor(com.yy.base.utils.i.e("#B3E8AC3E"));
        this.b = r0;
        Paint r1 = new Paint(1);
        r1.setStyle(Paint.Style.FILL);
        this.c = r1;
        LinearGradient r2 = new LinearGradient(0.0f, 0.0f, getWidth() * this.a, 0.0f, this.d, null, Shader.TileMode.CLAMP);
        Paint r3 = this.c;
        if (r3 != null) goto L5;
        Intrinsics.x("gradientPaint");
        r3 = null;
    L5:
        r3.setShader(r2);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r12) {
        Intrinsics.checkNotNullParameter(r12, "canvas");
        super.onDraw(r12);
        float r0 = getWidth();
        float r9 = getHeight();
        float r7 = this.f;
        Paint r1 = this.b;
        if (r1 != null) goto L5;
        Intrinsics.x("backgroundPaint");
        Paint r8 = null;
    L6:
        r12.drawRoundRect(0.0f, 0.0f, r0, r9, r7, r7, r8);
        float r2 = this.a;
        if (r2 <= 0.0f) goto L13;
        float r5 = r0 * r2;
        float r10 = this.f;
        Paint r3 = this.c;
        if (r3 != null) goto L11;
        Intrinsics.x("gradientPaint");
        r3 = null;
    L11:
        r12.drawRoundRect(0.0f, 0.0f, r5, r9, r10, r10, r3);
        return;
    L13:
        return;
    L5:
        r8 = r1;
        goto L6
    }

    public final void setProgress(float r3) {
        boolean r0 = false;
        if (0.0f <= r3) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.a = r3;
        invalidate();
        return;
    L10:
        return;
    L5:
        if (r3 > 1.0f) goto L7;
        r0 = true;
        goto L7
    }
}
