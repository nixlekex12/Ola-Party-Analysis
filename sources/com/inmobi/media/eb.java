package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class eb extends w1 {

    @NotNull
    public final Window b;

    @NotNull
    public final AtomicBoolean c;

    public eb(@NotNull Window r2, @NotNull AdConfig.AdQualityConfig r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "config");
        super(r3);
        this.b = r2;
        this.c = new AtomicBoolean(false);
    }

    public static final void a(Ref$BooleanRef r1, eb r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "$isSuccess");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != 0) goto L5;
        r1.element = true;
    L5:
        h0.a("PixelCopyScreenShotProcess", Intrinsics.o("capture result - success - ", Boolean.valueOf(r1.element)));
        r2.c.set(true);
    }

    @Override // com.inmobi.media.g0
    public /* bridge */ /* synthetic */ Bitmap a() {
        return b();
    }

    @RequiresApi
    @WorkerThread
    @Nullable
    public Bitmap b() {
        long r0 = System.currentTimeMillis();
        int r2 = this.b.getDecorView().getWidth();
        int r3 = this.b.getDecorView().getHeight();
        Bitmap r4 = Bitmap.createBitmap(r2, r3, Bitmap.Config.ARGB_8888);
        Rect r5 = new Rect(0, 0, r2, r3);
        final Ref$BooleanRef r6 = new Ref$BooleanRef();
        int r7 = this.b.getDecorView().getLayerType();
        this.b.getDecorView().setLayerType(0, null);
        com.applovin.impl.sdk.h0.a(this.b, r5, r4, new fg(r6, this), new Handler(Looper.getMainLooper()));
    L4:
        if (this.c.get() == true) goto L6;
        Thread.sleep(500);
        goto L4
    L6:
        h0.a("PixelCopyScreenShotProcess", "success - " + r6.element + " - time - " + (System.currentTimeMillis() - r0));
        this.b.getDecorView().setLayerType(r7, null);
        if (r6.element == false) goto L11;
        h0.a("PixelCopyScreenShotProcess", "success");
        Intrinsics.checkNotNullExpressionValue(r4, "bitmap");
        return a(r4);
    L11:
        return null;
    }
}
