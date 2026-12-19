package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
public final class o implements ImageHeaderParser {
    public o() {
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int a(@NonNull ByteBuffer r1, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r2) throws IOException {
        return c(com.bumptech.glide.util.a.f(r1), r2);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public ImageHeaderParser.ImageType b(@NonNull InputStream r1) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int c(@NonNull InputStream r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) throws IOException {
        int r4 = new ExifInterface(r2).c("Orientation", 1);
        if (r4 != 0) goto L6;
        return -1;
    L6:
        return r4;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public ImageHeaderParser.ImageType d(@NonNull ByteBuffer r1) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
