package com.hiyo.hgimage.urlhandler;

import android.widget.ImageView;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.glide.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {
    public a() {
    }

    @Override // com.hiyo.hgimage.urlhandler.b
    public void a(@NotNull ImageData<?> r7) {
        Intrinsics.checkNotNullParameter(r7, "imageData");
        ImageView r0 = r7.B();
        if (r0 == null) goto L54;
        com.hiyo.hgimage.a r1 = com.hiyo.hgimage.b.a();
        boolean r2 = true;
        if (r1 != null) goto L7;
    L9:
        boolean r3 = false;
    L10:
        if (r3 == true) goto L12;
    L18:
        int r4 = r7.G();
        if (r4 > 0) goto L30;
        if (r4 == Integer.MIN_VALUE) goto L30;
        r4 = r0.getWidth();
        if (r4 <= 0) goto L24;
    L28:
        if (r4 <= 0) goto L30;
        r7.o0(r4);
        goto L30
    L24:
        if (r0.getLayoutParams() == null) goto L26;
        r4 = r0.getLayoutParams().width;
    L26:
        if (r4 > 0) goto L28;
        r4 = r0.getMeasuredWidth();
    L30:
        int r5 = r7.o();
        if (r5 > 0) goto L43;
        if (r5 == Integer.MIN_VALUE) goto L43;
        int r6 = r0.getHeight();
        if (r6 <= 0) goto L36;
    L40:
        r5 = r6;
    L41:
        if (r5 <= 0) goto L43;
        r7.V(r5);
        goto L43
    L36:
        if (r0.getLayoutParams() == null) goto L38;
        r6 = r0.getLayoutParams().height;
    L38:
        if (r6 > 0) goto L40;
        r5 = r0.getMeasuredHeight();
    L43:
        com.hiyo.hgimage.a r8 = com.hiyo.hgimage.b.a();
        if (r8 != null) goto L46;
    L48:
        r2 = false;
    L49:
        if (r2 == false) goto L55;
        j r9 = RuntimeContextKt.e();
        if (r9 == null) goto L56;
        r9.debug("ImageSizeChecker", "checkLoadSize w: " + r4 + ", h: " + r5);
        return;
    L56:
        return;
    L55:
        return;
    L46:
        if (r8.a() != true) goto L48;
    L12:
        if (r7.G() == 0) goto L17;
        if (r7.o() != 0) goto L18;
    L17:
        throw new RuntimeException("传入的宽${width}高${height}不能为0，请检查!");
    L7:
        if (r1.a() != true) goto L9;
        r3 = true;
        goto L10
    }
}
