package com.yy.hiyo.user.profile.soloshow;

import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements com.yy.hiyo.user.base.photo.c {
    public o() {
    }

    @Override // com.yy.hiyo.user.base.photo.c
    @NotNull
    public com.yy.hiyo.user.base.photo.b vp(long r2, @NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "mWindow");
        return new PhotoContainerView(r2, r4);
    }
}
