package com.opensource.svgaplayer.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends g<byte[]> {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    @Override // com.opensource.svgaplayer.bitmap.g
    public /* bridge */ /* synthetic */ Bitmap b(byte[] r1, BitmapFactory.Options r2) {
        return c(r1, r2);
    }

    @Nullable
    public Bitmap c(@NotNull byte[] r3, @NotNull BitmapFactory.Options r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "ops");
        return h.b(r3, 0, r3.length, r4);
    }
}
