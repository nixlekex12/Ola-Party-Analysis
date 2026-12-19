package com.yy.hiyo.bbs.bussiness.discovery;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends YYTextView {

    @Nullable
    private LinearGradient a;
    private int b;
    private int c;

    @Nullable
    private Paint d;
    private float f;

    @Nullable
    private RectF g;

    public e(@Nullable Context r1) {
        super(r1);
        this.b = -1;
        this.c = -1;
    }

    public final void b() {
        if (d() == false) goto L6;
        this.a = null;
        setBackgroundResource(R.drawable.bg_discover_new_tab_default);
        invalidate();
        return;
    }

    public final boolean d() {
        if (this.b != (-1)) goto L5;
    L7:
        return false;
    L5:
        if (this.c == (-1)) goto L7;
        return true;
    }

    public final boolean e(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "startColor");
        Intrinsics.checkNotNullParameter(r3, "endColor");
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L11;
        this.b = com.yy.base.utils.i.f(r2, -1);
        this.c = com.yy.base.utils.i.f(r3, -1);
        return true;
    L11:
        return false;
    }

    public final boolean f() {
        int r0 = this.b;
        if (r0 == (-1)) goto L16;
        int r3 = this.c;
        if (r3 == (-1)) goto L16;
        if (r0 != r3) goto L12;
        setBackgroundColor(r0);
        return true;
    L12:
        if (this.d != null) goto L14;
        Paint r1 = new Paint();
        this.d = r1;
        Intrinsics.e(r1);
        r1.setAntiAlias(true);
    L14:
        this.a = new LinearGradient(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), new int[]{this.b, this.c}, null, Shader.TileMode.CLAMP);
        invalidate();
        return true;
    L16:
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onDraw(@NotNull Canvas r8) {
        Intrinsics.checkNotNullParameter(r8, "canvas");
        Paint r0 = this.d;
        if (r0 == null) goto L15;
        LinearGradient r1 = this.a;
        if (r1 == null) goto L15;
        if (r0 == null) goto L9;
        r0.setShader(r1);
    L9:
        float r4 = getMeasuredWidth();
        float r5 = getMeasuredHeight();
        if (this.f <= 0.0f) goto L14;
        RectF r2 = this.g;
        if (r2 == null) goto L14;
        Intrinsics.e(r2);
        r2.right = r4;
        r2.bottom = r5;
        RectF r3 = this.g;
        Intrinsics.e(r3);
        float r6 = this.f;
        Paint r7 = this.d;
        Intrinsics.e(r7);
        r8.drawRoundRect(r3, r6, r6, r7);
    L14:
        Paint r9 = this.d;
        Intrinsics.e(r9);
        r8.drawRect(0.0f, 0.0f, r4, r5, r9);
    L15:
        super.onDraw(r8);
    }

    public final void setRound(float r5) {
        this.g = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.f = r5;
    }
}
