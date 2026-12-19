package com.yy.base.imageloader.webpanim;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.Keep;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class WebpBitmapDecodeFactory {
    public WebpBitmapDecodeFactory() {
    }

    @Keep
    public static Bitmap getNativeDecodeByteArray(byte[] r0, int r1, int r2, BitmapFactory.Options r3, float r4, byte[] r5) {
        return nativeDecodeByteArray(r0, r1, r2, r3, r4, r5);
    }

    @Keep
    public static Bitmap getNativeDecodeStream(InputStream r0, BitmapFactory.Options r1, float r2, byte[] r3) {
        return nativeDecodeStream(r0, r1, r2, r3);
    }

    @Keep
    private static native Bitmap nativeDecodeByteArray(byte[] r0, int r1, int r2, BitmapFactory.Options r3, float r4, byte[] r5);

    @Keep
    private static native Bitmap nativeDecodeStream(InputStream r0, BitmapFactory.Options r1, float r2, byte[] r3);
}
