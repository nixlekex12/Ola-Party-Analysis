package com.yy.hiyo.game.framework.core.base;

import com.yy.hiyo.game.framework.bean.GamePlayInfo;
import com.yy.hiyo.game.framework.core.gameview.e;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @JvmField
    @Nullable
    public e<? extends com.yy.hiyo.game.framework.core.gameview.b> a;
    public GamePlayInfo b;

    @NotNull
    private String c;
    private int d;

    public b() {
        this.c = "";
    }

    public final void a() {
        this.a = null;
        this.c = "";
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final GamePlayInfo c() {
        GamePlayInfo r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mGamePlayInfo");
        return null;
    }

    public final int d() {
        return this.d;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void f(int r1) {
        this.d = r1;
    }
}
