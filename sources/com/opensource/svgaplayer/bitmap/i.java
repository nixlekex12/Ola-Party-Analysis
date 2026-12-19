package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends g<String> {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    @Override // com.opensource.svgaplayer.bitmap.g
    public /* bridge */ /* synthetic */ Bitmap b(String r1, BitmapFactory.Options r2) {
        return c(r1, r2);
    }

    @Nullable
    public Bitmap c(@NotNull String r2, @NotNull BitmapFactory.Options r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "ops");
        return h.d(r2, r3);
    }
}
