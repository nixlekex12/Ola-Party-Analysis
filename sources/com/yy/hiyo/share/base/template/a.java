package com.yy.hiyo.share.base.template;

import com.yy.hiyo.share.base.h;
import com.yy.hiyo.share.base.n;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a implements h {
    public a() {
    }

    @NotNull
    protected final ShareData b(@NotNull n r3) {
        Intrinsics.checkNotNullParameter(r3, "bundle");
        HagoShareData r0 = r3.b();
        ShareData.b r1 = ShareData.builder();
        if (r0 == null) goto L5;
        r1.d(r0);
    L5:
        ShareData r4 = r1.i(r3.e()).h(r3.d()).f(r3.a()).b();
        Intrinsics.checkNotNullExpressionValue(r4, "builder.title(bundle.tit…etExt(bundle.ext).build()");
        return r4;
    }
}
