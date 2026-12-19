package com.vungle.ads.internal.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.util.Base64;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class f extends ImageView {
    public f(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "watermark");
        super(r4);
        byte[] r6 = Base64.decode(r5, 0);
        Intrinsics.checkNotNullExpressionValue(r6, "overlayBytes");
        Bitmap r7 = BitmapFactory.decodeByteArray(r6, 0, r6.length);
        BitmapDrawable r1 = new BitmapDrawable(r4.getResources(), r7);
        Shader.TileMode r8 = Shader.TileMode.REPEAT;
        r1.setTileModeXY(r8, r8);
        r1.setTargetDensity(r4.getResources().getDisplayMetrics());
        setBackground(r1);
        setClickable(false);
        setFocusable(false);
    }
}
