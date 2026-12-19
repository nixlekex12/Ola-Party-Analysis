package com.yy.hiyo.channel.module.main.game;

import com.yy.hiidostatis.api.StatisContent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l {

    @NotNull
    public static final l a = null;

    static {
        a = new l();
    }

    private l() {
    }

    public final void a(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "perfData");
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("sfield", r4);
        r0.f("ifield", r5);
        r0.h("perftype", "team_up_pref");
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }
}
