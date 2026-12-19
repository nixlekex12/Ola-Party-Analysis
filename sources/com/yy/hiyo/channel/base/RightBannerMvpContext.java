package com.yy.hiyo.channel.base;

import android.content.Context;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RightBannerMvpContext extends PageMvpContext {
    public RightBannerMvpContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, "rightBanner");
    }
}
