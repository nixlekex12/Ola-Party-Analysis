package com.yy.hiyo.channel.component.familygroup.setting.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.yy.framework.core.ui.dialog.popmenu.a {
    private final int e;

    public a(int r2, @NotNull String r3, int r4, @NotNull com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a r5) {
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r3, r4, r5);
        this.e = r2;
    }

    public final int b() {
        return this.e;
    }
}
