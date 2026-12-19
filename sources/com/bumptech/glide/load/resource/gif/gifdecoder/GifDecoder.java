package com.bumptech.glide.load.resource.gif.gifdecoder;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface GifDecoder {

    @Retention(RetentionPolicy.SOURCE)
    public @interface GifDecodeStatus {
    }

    public interface a {
        @NonNull
        byte[] a(int r1);

        @NonNull
        Bitmap b(int r1, int r2, @NonNull Bitmap.Config r3);

        void c(@NonNull Bitmap r1);

        @NonNull
        int[] d(int r1);

        void e(@NonNull byte[] r1);

        void f(@NonNull int[] r1);
    }

    int a();

    void advance();

    void b(@NonNull Bitmap.Config r1);

    void c();

    void clear();

    int d();

    int e();

    int f();

    int g();

    @NonNull
    ByteBuffer getData();

    @Nullable
    Bitmap getNextFrame();
}
