package com.yy.hiyo.channel.plugins.general.party.panel;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final View a;

    @NotNull
    private CharSequence b;

    public d(@NotNull View r2, @NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "title");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final CharSequence a() {
        return this.b;
    }

    @NotNull
    public final View b() {
        return this.a;
    }
}
