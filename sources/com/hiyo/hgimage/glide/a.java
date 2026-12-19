package com.hiyo.hgimage.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @JvmStatic
    @Nullable
    public static final Bitmap a(@Nullable Context r11, @Nullable Bitmap r12, int r13, float r14) {
        j r0 = RuntimeContextKt.e();
        if (r12 != null) goto L5;
    L15:
        if (r0 == null) goto L19;
        r0.info("BlurProcess", "blurByRenderscript source is null or recycled");
        return null;
    L19:
        return null;
    L5:
        if (r12.isRecycled() == true) goto L15;
        if (r14 <= 0.0f) goto L10;
        Matrix r9 = new Matrix();
        r9.setScale(r14, r14);
        Bitmap r2 = RuntimeContextKt.a().h(r12, 0, 0, r12.getWidth(), r12.getHeight(), r9, false);
        r12.recycle();
    L11:
        if (r0 == null) goto L13;
        r0.debug("BlurProcess", "get input bitmap count: " + n.a(r2, "") + ", scale:" + r14);
    L13:
        RenderScript r15 = RenderScript.create(r11);
        Allocation r16 = Allocation.createFromBitmap(r15, r2);
        Intrinsics.checkNotNullExpressionValue(r16, "createFromBitmap(renderScript, inputBmp)");
        Allocation r17 = Allocation.createTyped(r15, r16.getType());
        Intrinsics.checkNotNullExpressionValue(r17, "createTyped(renderScript, input.getType())");
        ScriptIntrinsicBlur r1 = ScriptIntrinsicBlur.create(r15, Element.U8_4(r15));
        Intrinsics.checkNotNullExpressionValue(r1, "create(renderScript, Element.U8_4(renderScript))");
        r1.setInput(r16);
        r1.setRadius(r13);
        r1.forEach(r17);
        r17.copyTo(r2);
        r16.destroy();
        r17.destroy();
        r1.destroy();
        r15.destroy();
        return r2;
    L10:
        r2 = RuntimeContextKt.a().f(r12);
        goto L11
    }
}
