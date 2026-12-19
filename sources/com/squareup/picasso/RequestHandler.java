package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import okio.Source;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RequestHandler {

    public static final class Result {
        private final Bitmap bitmap;
        private final int exifOrientation;
        private final Picasso.LoadedFrom loadedFrom;
        private final Source source;

        public Result(@NonNull Bitmap r3, @NonNull Picasso.LoadedFrom r4) {
            this((Bitmap) Utils.checkNotNull(r3, "bitmap == null"), null, r4, 0);
        }

        Result(@Nullable Bitmap r4, @Nullable Source r5, @NonNull Picasso.LoadedFrom r6, int r7) {
            boolean r0 = true;
            if (r4 == null) goto L5;
            boolean r2 = true;
        L6:
            if (r5 != null) goto L9;
            r0 = false;
        L9:
            if (r2 == r0) goto L13;
            this.bitmap = r4;
            this.source = r5;
            this.loadedFrom = (Picasso.LoadedFrom) Utils.checkNotNull(r6, "loadedFrom == null");
            this.exifOrientation = r7;
            return;
        L13:
            throw new AssertionError();
        L5:
            r2 = false;
            goto L6
        }

        public Result(@NonNull Source r3, @NonNull Picasso.LoadedFrom r4) {
            this(null, (Source) Utils.checkNotNull(r3, "source == null"), r4, 0);
        }

        @Nullable
        public Bitmap getBitmap() {
            return this.bitmap;
        }

        int getExifOrientation() {
            return this.exifOrientation;
        }

        @NonNull
        public Picasso.LoadedFrom getLoadedFrom() {
            return this.loadedFrom;
        }

        @Nullable
        public Source getSource() {
            return this.source;
        }
    }

    public RequestHandler() {
    }

    static void calculateInSampleSize(int r2, int r3, int r4, int r5, BitmapFactory.Options r6, Request r7) {
        if (r5 > r3) goto L6;
        if (r4 > r2) goto L6;
        int r8 = 1;
    L15:
        r6.inSampleSize = r8;
        r6.inJustDecodeBounds = false;
        return;
    L6:
        if (r3 != 0) goto L9;
        double r9 = r4 / r2;
    L8:
        r8 = (int) Math.floor(r9);
        goto L15
    L9:
        if (r2 != 0) goto L11;
        r9 = r5 / r3;
        goto L8
    L11:
        int r10 = (int) Math.floor(r5 / r3);
        int r11 = (int) Math.floor(r4 / r2);
        if (r7.centerInside == false) goto L14;
        r8 = Math.max(r10, r11);
        goto L15
    L14:
        r8 = Math.min(r10, r11);
        goto L15
    }

    static void calculateInSampleSize(int r6, int r7, BitmapFactory.Options r8, Request r9) {
        calculateInSampleSize(r6, r7, r8.outWidth, r8.outHeight, r8, r9);
    }

    static BitmapFactory.Options createBitmapOptions(Request r4) {
        boolean r0 = r4.hasSize();
        if (r4.config == null) goto L5;
        boolean r1 = true;
    L6:
        BitmapFactory.Options r2 = null;
        if (r0 == true) goto L11;
        if (r1 == true) goto L11;
        if (r4.purgeable == true) goto L11;
    L14:
        return r2;
    L11:
        r2 = new BitmapFactory.Options();
        r2.inJustDecodeBounds = r0;
        boolean r3 = r4.purgeable;
        r2.inInputShareable = r3;
        r2.inPurgeable = r3;
        if (r1 == false) goto L14;
        r2.inPreferredConfig = r4.config;
        goto L14
    L5:
        r1 = false;
        goto L6
    }

    static boolean requiresInSampleSize(BitmapFactory.Options r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.inJustDecodeBounds == false) goto L6;
        return true;
    }

    public abstract boolean canHandleRequest(Request r1);

    int getRetryCount() {
        return 0;
    }

    @Nullable
    public abstract Result load(Request r1, int r2) throws IOException;

    boolean shouldRetry(boolean r1, NetworkInfo r2) {
        return false;
    }

    boolean supportsReplay() {
        return false;
    }
}
