package com.yy.hiyo.teamup.list.event;

import com.yy.hiyo.channel.module.recommend.base.bean.v0;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends com.yy.appbase.common.event.a {

    @NotNull
    private final v0 a;

    @NotNull
    public final v0 a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof h) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((h) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("OnQuickJoinGameClick(type=");
        r0.append(this.a.d());
        r0.append(", name=");
        r0.append(this.a.c());
        r0.append(", gid=");
        GameInfo r1 = this.a.a();
        if (r1 == null) goto L5;
        String r2 = r1.gid;
    L6:
        r0.append(r2);
        r0.append(')');
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
