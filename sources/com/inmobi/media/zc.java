package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zc implements g0<String> {

    @NotNull
    public final byte[] a;

    @NotNull
    public final String b;

    public zc(@NotNull byte[] r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "imageBytes");
        Intrinsics.checkNotNullParameter(r3, "location");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.inmobi.media.g0
    public String a() {
        byte[] r0 = this.a;
        Bitmap r1 = BitmapFactory.decodeByteArray(r0, 0, r0.length);
        Intrinsics.checkNotNullExpressionValue(r1, "bitmap");
        String r2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r2, "randomUUID().toString()");
        String r3 = Intrinsics.o(r2, ".jpg");
        File r4 = new File(this.b);
        if (r4.exists() == true) goto L5;
        r4.mkdirs();
    L5:
        r1.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(new File(this.b + '/' + r3)));
        h0.a("StoreProcess", "screenshot file saved");
        return this.b + '/' + r3;
    }
}
