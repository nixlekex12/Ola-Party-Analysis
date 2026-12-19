package com.yy.hiyo.game.framework.download.stat;

import android.content.Context;
import com.yy.appbase.account.b;
import com.yy.base.env.l;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static void a(String r8, GameDownloadInfo.DownloadType r9, long r10, String r12, boolean r13) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20024991").p("function_id", r12).p("gid", r8);
        String r3 = "0";
        if (b.n() <= 0) goto L5;
        String r1 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("load_page", r1);
        if (r9 != GameDownloadInfo.DownloadType.silent) goto L9;
        String r11 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.a r14 = r2.p("download_type", r11);
        if (g.Q(com.yy.base.g.b) == false) goto L13;
        String r4 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.a r15 = r14.p("network_environment", r4);
        if (l.M.equals(r8) == false) goto L17;
        String r16 = "1";
    L18:
        com.yy.yylite.commonbase.hiido.a r17 = r15.p("pre_download_mode", r16).p("deeplink", l.N);
        if (r13 == false) goto L21;
        r3 = "1";
    L21:
        com.yy.yylite.commonbase.hiido.a r18 = r17.p("is_pre_download", r3);
        if (p1.n(r12, "load_start") == true) goto L24;
        r18.p("load_time", String.valueOf(r10));
    L24:
        i.O(r18);
        return;
    L17:
        r16 = "0";
        goto L18
    L13:
        r4 = "0";
        goto L14
    L9:
        r11 = "0";
        goto L10
    L5:
        r1 = "1";
        goto L6
    }

    public static void b(Context r3, GameInfo r4, int r5) {
        StatisContent r0 = new StatisContent();
        r0.f("res", 2);
        r0.h("uid", String.valueOf(b.n()));
        r0.h("net", String.valueOf(g.G(r3)));
        String r2 = "1";
        r0.h("dgroup", "1");
        r0.h("subgroup", String.valueOf(r4.getGameMode()));
        r0.h("hynet", String.valueOf(g.G(r3)));
        r0.f("downloadtype", r5);
        if (g.N(r3) == true) goto L6;
        r2 = "0";
    L6:
        r0.h("netc", r2);
        r0.h("act", "hagodownload");
        i.M(r0);
    }

    public static void c(String r6, GameDownloadInfo.DownloadType r7, long r8, boolean r10) {
        a(r6, r7, r8, "load_success", r10);
    }

    public static void d(String r6, GameDownloadInfo.DownloadType r7, long r8, boolean r10) {
        a(r6, r7, r8, "load_fail", r10);
    }

    public static void e(String r6, GameDownloadInfo.DownloadType r7, boolean r8) {
        a(r6, r7, 0, "load_start", r8);
    }
}
