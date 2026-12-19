package com.yy.hiyo.record.imagecrop;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.mvp.base.BasePresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ImgScaleCropPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {

    @NotNull
    public static final a d = null;
    private static final int f = 0;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> a;
    private float b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<com.yy.base.image.compress.a> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
        f = w0.i();
    }

    public ImgScaleCropPresenter() {
        this.a = new com.yy.appbase.safelivedata.a();
        this.b = 1.0f;
        this.c = new com.yy.appbase.safelivedata.a();
    }

    private final BitmapFactory.Options bf(int r3, int r4, int r5, int r6) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = false;
        int r7 = r4 / r6;
        int r8 = r3 / r5;
        m.l("ImgScaleCropPresenter", "sourceW  " + r7 + "  " + r8, new Object[0]);
        if (r7 < 2) goto L6;
        if (r8 < 2) goto L6;
        r0.inSampleSize = Math.min(r7, r8);
    L6:
        return r0;
    }

    public final float Xe() {
        return this.b;
    }

    @NotNull
    public final Point Ye() {
        Integer r0 = this.a.f();
        if (r0 == null) goto L9;
        if (r0.intValue() != 3) goto L9;
        int r1 = f;
        return new Point(r1, (int) Math.floor(r1 / 1.3333334f));
    L9:
        if (r0 != null) goto L12;
    L14:
        if (r0 == null) goto L20;
        if (r0.intValue() != 0) goto L20;
        int r2 = f;
        return new Point(r2, (int) Math.floor(r2 / this.b));
    L20:
        if (r0 == null) goto L26;
        if (r0.intValue() != 4) goto L26;
        int r3 = f;
        return new Point(r3, (int) Math.floor(r3 / 1.7777778f));
    L26:
        if (r0 != null) goto L29;
    L31:
        int r4 = f;
        return new Point(r4, r4);
    L29:
        if (r0.intValue() != 5) goto L31;
        int r5 = f;
        return new Point(r5, (int) Math.floor(r5 / 2.0f));
    L12:
        if (r0.intValue() != 1) goto L14;
        int r6 = f;
        return new Point(r6, (int) Math.floor(r6 / 0.8f));
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Integer> Ze() {
        return this.a;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<com.yy.base.image.compress.a> af() {
        return this.c;
    }

    @Nullable
    public final Bitmap cf(@NotNull com.yy.base.image.compress.a r11) {
        Intrinsics.checkNotNullParameter(r11, "baseInfo");
        int r1 = r11.c;
        int r2 = r11.d;
        int r3 = f;
        if (r1 <= r2) goto L6;
        float r4 = 0.75f;
    L5:
        int r5 = kotlin.math.a.b(r3 * r4);
    L9:
        Bitmap r6 = x1.e(r11.b, bf(r1, r2, r3, r5));
        int r12 = x1.i(r11.b);
        Matrix r8 = new Matrix();
        if (r12 == 0) goto L13;
        r8.preRotate(r12);
    L13:
        if (r8.isIdentity() == false) goto L25;
        return r6;
    L25:
        Bitmap r7 = com.yy.base.memoryrecycle.b.d(r6, 0, 0, r6.getWidth(), r6.getHeight(), r8, false);     // Catch: Exception -> L22
        if (Intrinsics.c(r7, r6) == false) goto L18;
    L20:
        m.l("ImgScaleCropPresenter", "bitmap=== " + r12 + ' ' + r7.getWidth() + ' ' + r7.getHeight(), new Object[0]);     // Catch: Exception -> L22
        return r7;
    L18:
        if (r6.isRecycled() == true) goto L20;
        r6.recycle();     // Catch: Exception -> L22
    L22:
        e = move-exception;
        m.w("ImgScaleCropPresenter", "getconvBitmap fail= ", new Object[]{e});
        return r6;
    L6:
        if (r1 >= r2) goto L8;
        r4 = 1.25f;
        goto L5
    L8:
        r5 = r3;
        goto L9
    }

    public final void df(@NotNull com.yy.base.image.compress.a r4, @Nullable com.yy.hiyo.record.imageedit.model.b.C2270b r5, float r6) {
        Intrinsics.checkNotNullParameter(r4, "info");
        this.c.n(r4);
        float r0 = r4.c / r4.d;
        float r7 = 2.0f;
        int r1 = 0;
        if (r0 < 2.0f) goto L5;
    L4:
        this.b = r7;
        StringBuilder r8 = new StringBuilder();
        r8.append("setInitMediaInfo  ");
        if (r5 == null) goto L24;
        int r9 = r5.a();
    L25:
        r8.append(r9);
        m.l("ImgScaleCropPresenter", r8.toString(), new Object[0]);
        com.yy.appbase.safelivedata.a<Integer> r10 = this.a;
        if (r5 == null) goto L28;
        r1 = r5.a();
    L28:
        r10.n(Integer.valueOf(r1));
        return;
    L24:
        r9 = 0;
        goto L25
    L5:
        r7 = 1.7777778f;
        if (r0 >= 1.7777778f) goto L4;
        r7 = 1.3333334f;
        if (r0 >= 1.3333334f) goto L4;
        r7 = 1.0f;
        if (r0 >= 1.0f) goto L4;
        if (r6 != 0.0f) goto L17;
        boolean r2 = true;
    L18:
        if (r2 == false) goto L20;
        r7 = 0.8f;
        goto L4
    L20:
        r7 = l.b(r0, 1.0f / r6);
        goto L4
    L17:
        r2 = false;
        goto L18
    }
}
