package com.yy.hiyo.wallet.base;

import android.os.Bundle;
import com.hgrouter.HgRouter;
import com.yy.appbase.unifyconfig.config.LcAdConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class x {

    @NotNull
    public static final x a = null;

    static {
        a = new x();
    }

    private x() {
    }

    public final void a(@NotNull LcAdConfig r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        Bundle r1 = new Bundle();
        r1.putParcelable("config", r3);
        HgRouter.s("/wallet/ad/lc", r1);
    }
}
