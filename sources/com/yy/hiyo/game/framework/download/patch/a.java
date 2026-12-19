package com.yy.hiyo.game.framework.download.patch;

import com.yy.base.featurelog.d;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.framework.download.j;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.yylite.commonbase.hiido.i;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.download.patch.a$a, reason: collision with other inner class name */
    class RunnableC1829a implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ BasicGameInfo b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        RunnableC1829a(b r1, BasicGameInfo r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) goto L6;
            return;
        L6:
            if (p1.n(GameVersion.a.R(this.b.gid), this.b.getModulerMd5()) == false) goto L10;
            d.b("FTPatch", "gameid = " + this.b.gid + "当前文件已经是最新文件", new Object[0]);
            return;
        L10:
            if (g.f == false) goto L13;
            ToastUtils.q(g.b, "start patch", 0);
        L13:
            if (p1.E(this.c) == false) goto L15;
        L18:
            StringBuilder r0 = new StringBuilder();
            r0.append("gameid = ");
            r0.append(this.b.getGid());
            r0.append(" patch onError oldFilePath = ");
            r0.append(this.c);
            r0.append("  patchPath = ");
            r0.append(this.d);
            r0.append(" !patchPath.contains(GameDownloadUtils.getPatchName(gameInfo)) = ");
            r0.append(!this.d.contains(j.l(this.b)));
            String r1 = r0.toString();
            d.b("FTPatch", r1, new Object[0]);
            this.a.b(this.b, r1);
        L19:
            String r2 = a.a(this.b);
            File r5 = new File(this.c);
            File r6 = new File(this.d);
            boolean r7 = r5.exists();
            boolean r8 = r6.exists();
            d.b("FTPatch", "gameid = " + this.b.getGid() + " oldFileExists = " + r7 + "  patchFileExists = " + r8, new Object[0]);
            if (r7 == false) goto L44;
            if (r8 == false) goto L44;
        L38:
            e = move-exception;
            if (g.f == false) goto L42;
            ToastUtils.q(g.b, "gameid = " + this.b.getGid() + " patch exception, 文件非patch文件？", 0);
        L42:
            String r3 = "gameid = " + this.b.getGid() + " patch exception = " + e;
            d.b("FTPatch", r3, new Object[0]);
            e.printStackTrace();
            w1.B(new File(r2));
            this.a.b(this.b, r3);
            return;
        L24:
            if (downloader.bspatch.a.a(new File(this.c), new File(r2), new File(this.d), 0) != 1) goto L36;
            boolean r4 = w1.j(new File(r2), this.b.getModulerMd5(), 0);     // Catch: IOException -> L38
            d.b("FTPatch", "gameid = " + this.b.getGid() + " patch md5  isQquals = " + r4, new Object[0]);     // Catch: IOException -> L38
            if (r4 == false) goto L32;
            if (g.f == false) goto L30;
            ToastUtils.q(g.b, "gameid = " + this.b.getGid() + "patch sucess", 0);     // Catch: IOException -> L38
        L30:
            this.a.a(this.b);     // Catch: IOException -> L38
            return;
        L32:
            if (g.f == false) goto L34;
            ToastUtils.q(g.b, "gameid = " + this.b.getGid() + "patch fail! md5 不正确", 0);     // Catch: IOException -> L38
        L34:
            String r9 = "gameid = " + this.b.getGid() + " patch onError md5  isQquals = false";     // Catch: IOException -> L38
            d.b("FTPatch", r9, new Object[0]);     // Catch: IOException -> L38
            w1.B(new File(r2));     // Catch: IOException -> L38
            this.a.b(this.b, r9);     // Catch: IOException -> L38
            return;
        L36:
            w1.B(new File(r2));
            this.a.b(this.b, "未知错误！");
            return;
        L44:
            StringBuilder r10 = new StringBuilder();
            r10.append("gameid = ");
            r10.append(this.b.getGid());
            r10.append(" patch onError !oldFileExists = ");
            r10.append(!r7);
            r10.append("  !patchFileExists = ");
            r10.append(!r8);
            String r11 = r10.toString();
            d.b("FTPatch", r11, new Object[0]);
            this.a.b(this.b, r11);
            return;
        L15:
            if (p1.E(this.d) == true) goto L18;
            if (this.d.contains(j.l(this.b)) == true) goto L19;
            goto L18
        }
    }

    public interface b {
        void a(BasicGameInfo r1);

        void b(BasicGameInfo r1, String r2);
    }

    public static String a(BasicGameInfo r1) {
        if (r1.downloadInfo.isPreDownload == false) goto L6;
        return j.n(r1);
    L6:
        return j.k(r1);
    }

    public static String b(String r2, String r3, String r4) {
        if (p1.G(c()) == true) goto L7;
        return "";
    L7:
        return c() + "/" + r2 + "/" + r3 + "-" + r4 + ".patch";
    }

    private static String c() {
        return d1.p("patch_host", "");
    }

    public static void d(String r3, BasicGameInfo r4, String r5, b r6) {
        d.b("FTPatch", "gameid = " + r4.getGid() + " oldFilePath = " + r3 + "   patchPath = " + r5, new Object[0]);
        u.q(new RunnableC1829a(r6, r4, r3, r5));
    }

    public static void e(String r3) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("ifield", "1");
        r0.h("sfield", r3);
        r0.h("perftype", "download_patch");
        i.M(r0);
    }

    public static void f(String r1, String r2) {
        h(false, r1, r2);
    }

    public static void g(String r2) {
        h(true, r2, "");
    }

    private static void h(boolean r3, String r4, String r5) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        if (r3 == false) goto L5;
        String r6 = "1";
    L6:
        r0.h("ifield", r6);
        r0.h("sfield", r4);
        r0.h("sfieldtwo", r5);
        r0.h("perftype", "download_patch_stat");
        i.M(r0);
        return;
    L5:
        r6 = "0";
        goto L6
    }
}
