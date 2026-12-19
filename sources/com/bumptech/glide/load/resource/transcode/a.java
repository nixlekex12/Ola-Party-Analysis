package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a implements e<Bitmap, byte[]> {
    private final Bitmap.CompressFormat a;
    private final int b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public a(@NonNull Bitmap.CompressFormat r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.bumptech.glide.load.resource.transcode.e
    @Nullable
    public t<byte[]> a(@NonNull t<Bitmap> r4, @NonNull com.bumptech.glide.load.f r5) {
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();
        r4.get().compress(this.a, this.b, r6);
        r4.a();
        return new com.bumptech.glide.load.resource.bytes.b(r6.toByteArray());
    }
}
