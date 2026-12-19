package com.yy.hiyo.ktvtool.panel.utils;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static void a(String r3, int r4) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "ktv_play_song");
        r0.h("sfield", r3);
        r0.f("ifield", r4);
        i.M(r0);
    }
}
