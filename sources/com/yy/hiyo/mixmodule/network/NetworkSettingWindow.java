package com.yy.hiyo.mixmodule.network;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class NetworkSettingWindow extends DefaultWindow {

    @NotNull
    private final f a;

    public NetworkSettingWindow(@NotNull Context r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        super(r2, r3, "network_setting");
        f r0 = new f(r2, r3);
        this.a = r0;
        getBarLayer().addView(r0);
    }

    @NotNull
    public final f getMPage() {
        return this.a;
    }
}
