package com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    private final View a;

    @NotNull
    private final String b;

    @NotNull
    private final TabId c;

    public e(@NotNull View r2, @NotNull String r3, @NotNull TabId r4) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "title");
        Intrinsics.checkNotNullParameter(r4, "id");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final View b() {
        return this.a;
    }
}
