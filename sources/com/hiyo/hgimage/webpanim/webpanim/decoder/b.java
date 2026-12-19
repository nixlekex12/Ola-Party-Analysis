package com.hiyo.hgimage.webpanim.webpanim.decoder;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.bumptech.glide.load.g<ByteBuffer, Bitmap> {
    private final a a;

    public b(a r1) {
        this.a = r1;
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull ByteBuffer r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<Bitmap> b(@NonNull ByteBuffer r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<Bitmap> c(@NonNull ByteBuffer r7, int r8, int r9, @NonNull com.bumptech.glide.load.f r10, @Nullable com.bumptech.glide.load.engine.g.b r11) throws IOException {
        return this.a.b(r7, r8, r9, r10, r11);
    }

    public boolean d(@NonNull ByteBuffer r2, @NonNull com.bumptech.glide.load.f r3) throws IOException {
        return this.a.d(r2, r3);
    }
}
