package com.yy.game.gamemodule.simplegame;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    private final HashMap<String, com.yy.hiyo.game.service.bean.indiegame.a> a;

    public b() {
        this.a = new HashMap();
    }

    public final void a(@NotNull com.yy.hiyo.game.service.bean.indiegame.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.a.put(r3.a(), r3);
    }

    public final boolean b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        return this.a.containsKey(r2);
    }
}
