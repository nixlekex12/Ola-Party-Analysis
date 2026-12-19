package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class sc extends w1 {

    @NotNull
    public final WeakReference<View> b;

    public sc(@NotNull View r2, @NotNull AdConfig.AdQualityConfig r3) {
        Intrinsics.checkNotNullParameter(r2, "adView");
        Intrinsics.checkNotNullParameter(r3, "adQualityConfig");
        super(r3);
        this.b = new WeakReference(r2);
    }

    @Override // com.inmobi.media.g0
    public Bitmap a() {
        long r0 = System.currentTimeMillis();
        View r2 = this.b.get();
        if (r2 == null) goto L11;
        Intrinsics.checkNotNullParameter(r2, "adView");
        Bitmap r4 = Bitmap.createBitmap(r2.getMeasuredWidth(), r2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas r5 = new Canvas(r4);
        Drawable r6 = r2.getBackground();
        if (r6 == null) goto L8;
        r6.draw(r5);
    L9:
        r2.draw(r5);
        if (r4 == null) goto L11;
        h0.a("ScreenShotProcess", Intrinsics.o("success - time taken - ", Long.valueOf(System.currentTimeMillis() - r0)));
        return a(r4);
    L8:
        r5.drawColor(-1);
    L11:
        h0.a("ScreenShotProcess", "view reference lost. aborting...");
        h0.a("ScreenShotProcess", Intrinsics.o("fail - time taken - ", Long.valueOf(System.currentTimeMillis() - r0)));
        return null;
    }
}
