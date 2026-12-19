package com.zing.zalo.zalosdk.core.helper;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public class BitmapHelper {
    public BitmapHelper() {
    }

    public static Bitmap b64ToImage(String r2) {
        byte[] r3 = android.util.Base64.decode(r2, 0);
        return BitmapFactory.decodeByteArray(r3, 0, r3.length);
    }

    static int calculateInSampleSize(BitmapFactory.Options r4, int r5, int r6) {
        int r0 = r4.outHeight;
        int r7 = r4.outWidth;
        if (r0 > r6) goto L7;
        if (r7 > r5) goto L7;
        return 1;
    L7:
        int r1 = Math.round(r0 / r6);
        int r2 = Math.round(r7 / r5);
        if (r1 < r2) goto L13;
        r1 = r2;
    L13:
        if (((r7 * r0) / (r1 * r1)) <= ((r5 * r6) * 2)) goto L16;
        r1 = r1 + 1;
        goto L13
    L16:
        return r1;
    }

    public static void deleteFilePhoto(String r1) {
        File r0 = new File(r1);     // Catch: Exception -> L6
        if (r0.exists() == false) goto L9;
        r0.delete();     // Catch: Exception -> L6
        return;
    L9:
        return;
    }

    public static Bitmap getBitmapReSampleSize(byte[] r12, int r13) {
        BitmapFactory.Options r0 = new BitmapFactory.Options();     // Catch: Exception -> L10
        r0.inJustDecodeBounds = true;     // Catch: Exception -> L10
        BitmapFactory.decodeByteArray(r12, 0, r12.length, r0);     // Catch: Exception -> L10
        int r2 = 1;
    L3:
        double r6 = r13;
        if ((((double) (r0.outWidth * r0.outHeight)) * (1.0d / Math.pow(r2, 2.0d))) <= r6) goto L6;
        r2 = r2 + 1;     // Catch: Exception -> L10
        goto L3
    L6:
        if (r2 <= 1) goto L9;
        BitmapFactory.Options r14 = new BitmapFactory.Options();     // Catch: Exception -> L10
        r14.inSampleSize = r2 - 1;     // Catch: Exception -> L10
        Bitmap r15 = BitmapFactory.decodeByteArray(r12, 0, r12.length, r14);     // Catch: Exception -> L10
        double r3 = r14.outWidth;     // Catch: Exception -> L10
        double r4 = r14.outHeight;     // Catch: Exception -> L10
        double r7 = Math.sqrt(r6 / (r3 / r4));     // Catch: Exception -> L10
        Bitmap r16 = Bitmap.createScaledBitmap(r15, (int) ((r7 / r4) * r3), (int) r7, true);     // Catch: Exception -> L10
        r15.recycle();     // Catch: Exception -> L10
        return r16;
    L9:
        return BitmapFactory.decodeByteArray(r12, 0, r12.length);
    L10:
        return null;
    }

    public static int getBitmapSize(Bitmap r1) {
        return r1.getRowBytes() * r1.getHeight();
    }

    public static Bitmap getDownsampledBitmap(Bitmap r3, int r4) {
        if (r3 != null) goto L4;
        return r3;
    L4:
        if (r3.getWidth() != 0) goto L6;
        return r3;
    L6:
        if (r3.getHeight() != 0) goto L8;
        return r3;
    L8:
        if (r4 < 16) goto L26;
        int r0 = 0;
        int r1 = getBitmapSize(r3);
    L11:
        if (r1 <= r4) goto L13;
        r0 = r0 + 1;
        r1 = r1 / 4;
        goto L11
    L13:
        Bitmap r5 = Bitmap.createScaledBitmap(r3, r3.getWidth() >> r0, r3.getHeight() >> r0, true);
        if (r5 != null) goto L18;
        return null;
    L18:
        if (getBitmapSize(r5) > r4) goto L20;
        return r5;
    L20:
        return Bitmap.createScaledBitmap(r5, r5.getWidth() >> 1, r5.getHeight() >> 1, true);
    L26:
        return r3;
    }

    public static String getRealPathFromURI(Context r6, Uri r7) {
        Cursor r8 = r6.getContentResolver().query(r7, null, null, null, null);
        if (r8 == null) goto L7;
        r8.moveToFirst();
        String r9 = r8.getString(r8.getColumnIndex("_data"));
        r8.close();
        return r9;
    L7:
        return r7.getPath();
    }

    public static Bitmap handleSamplingAndRotationBitmap(Context r3, Uri r4, int r5, int r6, String r7) throws IOException {
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        InputStream r1 = r3.getContentResolver().openInputStream(r4);
        BitmapFactory.decodeStream(r1, null, r0);
        r1.close();
        r0.inSampleSize = calculateInSampleSize(r0, r5, r6);
        r0.inJustDecodeBounds = false;
        return rotateImageIfRequired(BitmapFactory.decodeStream(r3.getContentResolver().openInputStream(r4), null, r0), r7);
    }

    public static Bitmap rotateImage(Bitmap r7, float r8) {
        Matrix r5 = new Matrix();
        r5.postRotate(r8);
        return Bitmap.createBitmap(r7, 0, 0, r7.getWidth(), r7.getHeight(), r5, true);
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private static Bitmap rotateImage(Bitmap r7, int r8) {
        Matrix r5 = new Matrix();
        r5.postRotate(r8);
        Bitmap r9 = Bitmap.createBitmap(r7, 0, 0, r7.getWidth(), r7.getHeight(), r5, true);
        r7.recycle();
        return r9;
    }

    static Bitmap rotateImageIfRequired(Bitmap r2, String r3) throws IOException {
        int r4 = new ExifInterface(r3).getAttributeInt("Orientation", 1);
        if (r4 != 3) goto L5;
        int r5 = 180;
    L11:
        return rotateImage(r2, r5);
    L5:
        if (r4 != 6) goto L7;
        r5 = 90;
        goto L11
    L7:
        if (r4 == 8) goto L9;
        return r2;
    L9:
        r5 = 270;
        goto L11
    }

    public static byte[] toByteArray(Bitmap r3) {
        if (r3 == null) goto L4;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        r3.compress(Bitmap.CompressFormat.JPEG, 80, r0);
        return r0.toByteArray();
    L4:
        return new byte[0];
    }
}
