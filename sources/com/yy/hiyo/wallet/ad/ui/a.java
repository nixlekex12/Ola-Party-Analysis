package com.yy.hiyo.wallet.ad.ui;

import android.content.Context;
import androidx.lifecycle.d0;
import com.yy.appbase.unifyconfig.config.LcAdConfig;
import com.yy.framework.core.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends d0 {
    public a() {
    }

    public final void Xe(@NotNull LcAdConfig r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "adConfig");
        Intrinsics.checkNotNullParameter(r3, "context");
        x.d(r3, r2.getLink());
    }
}
