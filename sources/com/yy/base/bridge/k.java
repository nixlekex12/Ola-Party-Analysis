package com.yy.base.bridge;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements com.yy.base.memoryrecycle.a.InterfaceC0811a {
    public k() {
    }

    @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
    public boolean a() {
        return SystemUtils.t();
    }

    @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
    public boolean b() {
        return com.yy.base.g.b();
    }

    @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
    public boolean c() {
        return e0.f();
    }

    @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
    public void d(@NotNull YYTextView r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "textView");
        if (r5 != (-1)) goto L5;
        return;
    L5:
        FontUtils.FontType r0 = null;
        if (r5 == 0) goto L19;
        if (r5 != 1) goto L9;
        r0 = FontUtils.FontType.HagoTitle;
    L20:
        if (r0 == null) goto L23;
        r4.setTypeface(FontUtils.b(r0));
    L23:
        if (r0 == FontUtils.FontType.HagoTitle) goto L25;
        return;
    L25:
        if (e0.b() == false) goto L29;
        r4.getPaint().setFakeBoldText(true);
        return;
    L29:
        return;
    L9:
        if (r5 != 2) goto L11;
        r0 = FontUtils.FontType.ROBOTO_REGULAR;
        goto L20
    L11:
        if (r5 != 3) goto L13;
        r0 = FontUtils.FontType.ROBOTO_MEDIUM;
        goto L20
    L13:
        if (r5 == 4) goto L15;
        Log.e("YYTextView", "setHGFont: font type error");
        goto L20
    L15:
        r0 = FontUtils.FontType.ROBOTO_BOLD;
        goto L20
    L19:
        r0 = FontUtils.FontType.HagoNumber;
        goto L20
    }

    @Override // com.yy.base.memoryrecycle.a.InterfaceC0811a
    @NotNull
    public Bitmap e(@Nullable Drawable r2) {
        Bitmap r3 = com.yy.base.imageloader.g.m(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "getBitmapFromCustomDrawable(drawable)");
        return r3;
    }
}
