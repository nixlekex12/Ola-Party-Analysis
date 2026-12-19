package com.yy.weight.extensions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import androidx.appcompat.widget.x0;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    public static final class a implements com.yy.base.imageloader.g.d {
        final /* synthetic */ String a;
        final /* synthetic */ Function1<Boolean, Unit> b;
        final /* synthetic */ SVGADynamicEntity c;
        final /* synthetic */ String d;

        /* JADX WARN: Multi-variable type inference failed */
        a(String r1, Function1<? super Boolean, Unit> r2, SVGADynamicEntity r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            com.yy.base.logger.m.d(com.yy.base.extensions.a.a(this), "loadImageFroSvga error url:" + this.a, new Object[0]);
            Function1<Boolean, Unit> r4 = this.b;
            if (r4 == null) goto L6;
            r4.invoke(Boolean.FALSE);
            return;
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.c.n(r3, this.d);
            Function1<Boolean, Unit> r4 = this.b;
            if (r4 == null) goto L6;
            r4.invoke(Boolean.TRUE);
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    private static final StaticLayout a(CharSequence r12, TextPaint r13, float r14) {
        if (r14 <= 0.0f) goto L5;
        CharSequence r3 = TextUtils.ellipsize(r12, r13, w0.d(r14), TextUtils.TruncateAt.END);
    L7:
        if (Build.VERSION.SDK_INT < 23) goto L14;
        StaticLayout.Builder r15 = u0.a(r12, 0, r12.length(), r13, 0);
        Intrinsics.checkNotNullExpressionValue(r15, "obtain(\n            text…h, textPaint, 0\n        )");
        x0.a(androidx.appcompat.widget.w0.a(v0.a(r15, Layout.Alignment.ALIGN_NORMAL), 0.0f, 1.0f), false);
        if (r14 <= 0.0f) goto L11;
        c1.a(r15, 1);
    L11:
        StaticLayout r16 = d1.a(r15);
        Intrinsics.checkNotNullExpressionValue(r16, "staticLayout.build()");
        return r16;
    L14:
        return new StaticLayout(r3, 0, r3.length(), r13, 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    L5:
        r3 = r12;
        goto L7
    }

    @NotNull
    public static final TextPaint b(@NotNull z r1, @Nullable TextPaint r2, float r3, @Nullable String r4, @NotNull Paint.Align r5) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r5, "align");
        if (r2 != null) goto L6;
        r2 = new TextPaint();
    L6:
        if (r4 != null) goto L8;
    L11:
        boolean r0 = true;
    L12:
        if (r0 == false) goto L14;
        int r6 = -16777216;
    L15:
        r2.setColor(r6);
        if (r3 < 0.0f) goto L18;
        int r7 = w0.d(r3);
    L19:
        r2.setTextSize(r7);
        r2.setTextAlign(r5);
        r2.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        return r2;
    L18:
        r7 = w0.n(15.0f);
        goto L19
    L14:
        r6 = Color.parseColor(r4);
        goto L15
    L8:
        if (r4.length() == 0) goto L11;
        r0 = false;
        goto L12
    }

    public static final void c(@NotNull z r1, @NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull SVGADynamicEntity r5, @Nullable Function1<? super Boolean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "dynamicEntity");
        com.yy.base.imageloader.g.H(r2, r3, new a(r3, r6, r5, r4));
    }

    public static /* synthetic */ void d(z r6, Context r7, String r8, String r9, SVGADynamicEntity r10, Function1 r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L5;
        r11 = null;
    L5:
        c(r6, r7, r8, r9, r10, r11);
    }

    public static final void e(@NotNull z r1, @NotNull SVGADynamicEntity r2, @NotNull String r3, @NotNull String r4, @Nullable TextPaint r5, float r6, @Nullable String r7, @NotNull Paint.Align r8, float r9) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "dynamicEntity");
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r8, "align");
        if (r5 != null) goto L5;
        r5 = b(r1, r5, r6, r7, r8);
    L11:
        r2.q(a(r3, r5, r9), r4);
        return;
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L8;
        r5.setColor(Color.parseColor(r7));
    L8:
        if (r6 <= 0.0f) goto L11;
        r5.setTextSize(w0.d(r6));
        goto L11
    }

    public static /* synthetic */ void f(z r12, SVGADynamicEntity r13, String r14, String r15, TextPaint r16, float r17, String r18, Paint.Align r19, float r20, int r21, Object r22) {
        if ((r21 & 8) == 0) goto L5;
        TextPaint r7 = null;
    L7:
        if ((r21 & 16) == 0) goto L9;
        float r8 = 0.0f;
    L11:
        if ((r21 & 32) == 0) goto L13;
        String r9 = null;
    L15:
        if ((r21 & 64) == 0) goto L17;
        Paint.Align r10 = Paint.Align.LEFT;
    L19:
        if ((r21 & TJ.FLAG_FORCESSE3) == 0) goto L21;
        float r11 = 0.0f;
    L22:
        e(r12, r13, r14, r15, r7, r8, r9, r10, r11);
        return;
    L21:
        r11 = r20;
        goto L22
    L17:
        r10 = r19;
        goto L19
    L13:
        r9 = r18;
        goto L15
    L9:
        r8 = r17;
        goto L11
    L5:
        r7 = r16;
        goto L7
    }
}
