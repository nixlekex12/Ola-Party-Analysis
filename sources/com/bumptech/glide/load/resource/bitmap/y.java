package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    private static final Paint a = null;
    private static final Paint b = null;
    private static final Paint c = null;
    private static final Set<String> d = null;
    private static final Lock e = null;

    class a implements b {
        final /* synthetic */ int a;

        a(int r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y.b
        public void a(Canvas r3, Paint r4, RectF r5) {
            int r0 = this.a;
            r3.drawRoundRect(r5, r0, r0, r4);
        }
    }

    private interface b {
        void a(Canvas r1, Paint r2, RectF r3);
    }

    private static final class c implements Lock {
        c() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
        }

        @Override // java.util.concurrent.locks.Lock
        @NonNull
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long r1, @NonNull TimeUnit r3) throws InterruptedException {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }
    }

    static {
        a = new Paint(6);
        b = new Paint(7);
        HashSet r0 = new HashSet(Arrays.asList(new String[]{"XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"}));
        d = r0;
        if (r0.contains(Build.MODEL) == false) goto L5;
        Lock r1 = new ReentrantLock();
    L6:
        e = r1;
        Paint r2 = new Paint(7);
        c = r2;
        r2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        return;
    L5:
        r1 = new c();
        goto L6
    }

    private static void a(@NonNull Bitmap r2, @NonNull Bitmap r3, Matrix r4) {
        Lock r0 = e;
        r0.lock();
        Canvas r1 = new Canvas(r3);     // Catch: Throwable -> L6
        r1.drawBitmap(r2, r4, a);     // Catch: Throwable -> L6
        d(r1);     // Catch: Throwable -> L6
        r0.unlock();
        return;
    L6:
        th = move-exception;
        e.unlock();
        throw th;
    }

    public static Bitmap b(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r6, @NonNull Bitmap r7, int r8, int r9) {
        if (r7.getWidth() == r8) goto L5;
    L7:
        Matrix r0 = new Matrix();
        float r3 = 0.0f;
        if ((r7.getWidth() * r9) <= (r7.getHeight() * r8)) goto L10;
        float r1 = r9 / r7.getHeight();
        r3 = (r8 - (r7.getWidth() * r1)) * 0.5f;
        float r2 = 0.0f;
    L11:
        r0.setScale(r1, r1);
        r0.postTranslate((int) (r3 + 0.5f), (int) (r2 + 0.5f));
        Bitmap r10 = r6.d(r8, r9, j(r7));
        q(r7, r10);
        a(r7, r10, r0);
        return r10;
    L10:
        r1 = r8 / r7.getWidth();
        r2 = (r9 - (r7.getHeight() * r1)) * 0.5f;
        goto L11
    L5:
        if (r7.getHeight() != r9) goto L7;
        return r7;
    }

    public static Bitmap c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r3, @NonNull Bitmap r4, int r5, int r6) {
        if (r4.getWidth() <= r5) goto L5;
    L8:
        com.bumptech.glide.util.m.u("TransformationUtils", 2);
        return e(r3, r4, r5, r6);
    L5:
        if (r4.getHeight() > r6) goto L8;
        com.bumptech.glide.util.m.u("TransformationUtils", 2);
        return r4;
    }

    private static void d(Canvas r1) {
        r1.setBitmap(null);
    }

    public static Bitmap e(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r4, @NonNull Bitmap r5, int r6, int r7) {
        if (r5.getWidth() == r6) goto L5;
    L8:
        float r8 = Math.min(r6 / r5.getWidth(), r7 / r5.getHeight());
        int r9 = Math.round(r5.getWidth() * r8);
        int r0 = Math.round(r5.getHeight() * r8);
        if (r5.getWidth() == r9) goto L11;
    L14:
        Bitmap r10 = r4.d((int) (r5.getWidth() * r8), (int) (r5.getHeight() * r8), j(r5));
        q(r5, r10);
        com.bumptech.glide.util.m.u("TransformationUtils", 2);
        Matrix r11 = new Matrix();
        r11.setScale(r8, r8);
        a(r5, r10, r11);
        return r10;
    L11:
        if (r5.getHeight() != r0) goto L14;
        com.bumptech.glide.util.m.u("TransformationUtils", 2);
        return r5;
    L5:
        if (r5.getHeight() != r7) goto L8;
        com.bumptech.glide.util.m.u("TransformationUtils", 2);
        return r5;
    }

    private static Bitmap f(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r3, @NonNull Bitmap r4) {
        Bitmap.Config r0 = g(r4);
        if (r0.equals(r4.getConfig()) == false) goto L5;
        return r4;
    L5:
        Bitmap r5 = r3.d(r4.getWidth(), r4.getHeight(), r0);
        new Canvas(r5).drawBitmap(r4, 0.0f, 0.0f, null);
        return r5;
    }

    @NonNull
    private static Bitmap.Config g(@NonNull Bitmap r2) {
        if (Build.VERSION.SDK_INT < 26) goto L9;
        if (Bitmap.Config.RGBA_F16.equals(r2.getConfig()) == false) goto L9;
        return Bitmap.Config.RGBA_F16;
    L9:
        return Bitmap.Config.ARGB_8888;
    }

    public static Lock h() {
        return e;
    }

    public static int i(int r0) {
        switch(r0) {
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L4;
            case 8: goto L4;
            default: goto L3;
        };
    L3:
        return 0;
    L4:
        return 270;
    L5:
        return 90;
    L6:
        return 180;
    }

    @NonNull
    private static Bitmap.Config j(@NonNull Bitmap r1) {
        if (r1.getConfig() == null) goto L6;
        return r1.getConfig();
    L6:
        return Bitmap.Config.ARGB_8888;
    }

    @VisibleForTesting
    static void k(int r5, Matrix r6) {
        switch(r5) {
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L8;
            case 6: goto L7;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L18;
        };
    L5:
        r6.setRotate(-90.0f);
        return;
    L6:
        r6.setRotate(-90.0f);
    L10:
        r6.postScale(-1.0f, 1.0f);
        return;
    L7:
        r6.setRotate(90.0f);
        return;
    L8:
        r6.setRotate(90.0f);
        goto L10
    L9:
        r6.setRotate(180.0f);
        goto L10
    L11:
        r6.setRotate(180.0f);
        return;
    L12:
        r6.setScale(-1.0f, 1.0f);
        return;
    }

    public static boolean l(int r0) {
        switch(r0) {
            case 2: goto L5;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        return true;
    }

    public static Bitmap m(@NonNull Bitmap r7, int r8) {
        if (r8 == 0) goto L12;
        Matrix r5 = new Matrix();     // Catch: Exception -> L5
        r5.setRotate(r8);     // Catch: Exception -> L5
        return Bitmap.createBitmap(r7, 0, 0, r7.getWidth(), r7.getHeight(), r5, true);
    L5:
        e = move-exception;
        if (com.bumptech.glide.util.m.u("TransformationUtils", 6) == false) goto L13;
        Log.e("TransformationUtils", "Exception when trying to orient image", e);
        return r7;
    L13:
        return r7;
    L12:
        return r7;
    }

    public static Bitmap n(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r4, @NonNull Bitmap r5, int r6) {
        if (l(r6) == true) goto L5;
        return r5;
    L5:
        Matrix r0 = new Matrix();
        k(r6, r0);
        RectF r7 = new RectF(0.0f, 0.0f, r5.getWidth(), r5.getHeight());
        r0.mapRect(r7);
        Bitmap r8 = r4.d(Math.round(r7.width()), Math.round(r7.height()), j(r5));
        r0.postTranslate(-r7.left, -r7.top);
        r8.setHasAlpha(r5.hasAlpha());
        a(r5, r8, r0);
        return r8;
    }

    public static Bitmap o(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r2, @NonNull Bitmap r3, int r4) {
        if (r4 <= 0) goto L4;
        boolean r0 = true;
    L5:
        com.bumptech.glide.util.l.a(r0, "roundingRadius must be greater than 0.");
        return p(r2, r3, new a(r4));
    L4:
        r0 = false;
        goto L5
    }

    private static Bitmap p(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.d r8, @NonNull Bitmap r9, b r10) {
        Bitmap.Config r0 = g(r9);
        Bitmap r1 = f(r8, r9);
        Bitmap r2 = r8.d(r1.getWidth(), r1.getHeight(), r0);
        r2.setHasAlpha(true);
        Shader.TileMode r4 = Shader.TileMode.CLAMP;
        BitmapShader r3 = new BitmapShader(r1, r4, r4);
        Paint r5 = new Paint();
        r5.setAntiAlias(true);
        r5.setShader(r3);
        RectF r6 = new RectF(0.0f, 0.0f, r2.getWidth(), r2.getHeight());
        Lock r7 = e;
        r7.lock();
        Canvas r11 = new Canvas(r2);     // Catch: Throwable -> L8
        r11.drawColor(0, PorterDuff.Mode.CLEAR);     // Catch: Throwable -> L8
        r10.a(r11, r5, r6);     // Catch: Throwable -> L8
        d(r11);     // Catch: Throwable -> L8
        r7.unlock();
        if (r1.equals(r9) == true) goto L7;
        r8.b(r1);
    L7:
        return r2;
    L8:
        th = move-exception;
        e.unlock();
        throw th;
    }

    public static void q(Bitmap r0, Bitmap r1) {
        r1.setHasAlpha(r0.hasAlpha());
    }
}
