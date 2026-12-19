package com.yy.hiyo.channel.module.recommend.mixmodule;

import android.view.View;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class TabInfo {

    @NotNull
    private final TabType a;

    @NotNull
    private final Function0<View> b;

    @NotNull
    private final j c;

    /* JADX WARN: Multi-variable type inference failed */
    public TabInfo(@NotNull TabType r2, @NotNull Function0<? extends View> r3) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "pageProvider");
        this.a = r2;
        this.b = r3;
        this.c = k.b(new TabInfo$page$2(this));
    }

    @NotNull
    public final View a() {
        return (View) this.c.getValue();
    }

    @NotNull
    public final Function0<View> b() {
        return this.b;
    }

    @NotNull
    public final TabType c() {
        return this.a;
    }
}
