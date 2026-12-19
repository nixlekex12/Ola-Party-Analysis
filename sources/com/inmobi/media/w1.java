package com.inmobi.media;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w1 implements g0<Bitmap> {

    @NotNull
    public final AdConfig.AdQualityConfig a;

    public w1(@NotNull AdConfig.AdQualityConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "adQualityConfig");
        this.a = r2;
    }

    @VisibleForTesting
    @NotNull
    public final Bitmap a(@NotNull Bitmap r17) {
        Intrinsics.checkNotNullParameter(r17, "bitmap");
        double r2 = ((double) r17.getWidth()) * (((double) this.a.getResizedPercentage()) / 100.0d);
        double r4 = ((double) r17.getHeight()) * (((double) this.a.getResizedPercentage()) / 100.0d);
        Bitmap r6 = Bitmap.createScaledBitmap(r17, (int) r2, (int) r4, true);
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();
        r17.compress(Bitmap.CompressFormat.JPEG, 100, r7);
        int r1 = r7.toByteArray().length;
        if (r1 > this.a.getMaxImageSize()) goto L6;
        Intrinsics.checkNotNullExpressionValue(r6, "scaledBitmap");
        return r6;
    L6:
        h0.a("BaseScreenShotProcess", "resize - original - " + r2 + "  - " + r4 + " - size - " + r1);
    L8:
        if (r1 <= this.a.getMaxImageSize()) goto L16;
        double r8 = Math.sqrt(((double) this.a.getMaxImageSize()) / ((double) r1));
        r2 = r2 * r8;
        r4 = r4 * r8;
        if (Math.floor(r2) > 0.0d) goto L15;
        if (Math.floor(r4) > 0.0d) goto L15;
        Intrinsics.checkNotNullExpressionValue(r6, "scaledBitmap");
        return r6;
    L15:
        r6 = Bitmap.createScaledBitmap(r6, (int) Math.floor(r2), (int) Math.floor(r4), true);
        r7.reset();
        r6.compress(Bitmap.CompressFormat.JPEG, 100, r7);
        r1 = r7.toByteArray().length;
        goto L8
    L16:
        h0.a("BaseScreenShotProcess", "resize - " + r2 + "  - " + r4 + " - " + r7.size());
        Intrinsics.checkNotNullExpressionValue(r6, "scaledBitmap");
        return r6;
    }
}
