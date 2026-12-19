package com.yy.hiyo.game.framework.download;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import java.io.File;

/* JADX INFO: loaded from: classes8.dex */
public class j {
    private static String a = null;
    private static int b = -1;
    private static long c = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            File r0 = com.yy.base.g.b.getFilesDir();
            StringBuilder r1 = new StringBuilder();
            r1.append(r0.getAbsolutePath());
            String r2 = File.separator;
            r1.append(r2);
            r1.append("game");
            r1.append(r2);
            r1.append("cocos");
            r1.append(r2);
            w1.B(new File(r1.toString()));
            w1.B(new File(com.yy.base.utils.filestorage.b.l().j() + r2 + "game" + r2 + "cocos" + r2));
        }
    }

    static {
    }

    public static boolean a() {
        com.yy.base.logger.m.l("GameDownloadUtils", "checkSDCardAvailableSize sSDCardAvailable 1: " + b, new Object[0]);
        if (b != 1) goto L10;
        long r4 = SystemClock.uptimeMillis();
        if (r4 <= 0) goto L10;
        if ((r4 - c) >= 10000) goto L10;
        return true;
    L10:
        if (w1.X() <= 62914560) goto L12;
        int r0 = 1;
    L13:
        b = r0;
        com.yy.base.logger.m.l("GameDownloadUtils", "checkSDCardAvailableSize sSDCardAvailable 2: " + b, new Object[0]);
        c = SystemClock.uptimeMillis();
        if (b != 1) goto L17;
        return true;
    L17:
        return false;
    L12:
        r0 = 0;
        goto L13
    }

    public static void b() {
        com.yy.base.logger.m.l("GameDownloadUtils", "clearOldGameFolder", new Object[0]);
        u.q(new a());
    }

    public static void c() {
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        GameVersion.a.w();
    }

    public static boolean d(BasicGameInfo r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(h(r2)) == false) goto L8;
        return false;
    L8:
        GameVersion.a.x(r2.gid, true, true);
        return true;
    }

    public static String e() {
        return f();
    }

    public static String f() {
        if (p1.G(a) == true) goto L5;
        File r0 = com.yy.base.g.b.getFilesDir();
        StringBuilder r1 = new StringBuilder();
        r1.append(r0.getAbsolutePath());
        String r2 = File.separator;
        r1.append(r2);
        r1.append("game");
        r1.append(r2);
        r1.append("lua");
        r1.append(r2);
        String r3 = r1.toString();
        a = r3;
        return r3;
    L5:
        return a;
    }

    public static String g(String r2, String r3) {
        return e() + r2 + File.separator + i(r2, r3);
    }

    public static String h(@NonNull BasicGameInfo r2) {
        GameVersion r0 = GameVersion.a;
        if (TextUtils.isEmpty(r0.H(r2.gid)) == false) goto L5;
        String r1 = r2.getModulerVer();
    L7:
        return g(r2.gid, r1);
    L5:
        r1 = r0.H(r2.gid);
        goto L7
    }

    static String i(String r1, String r2) {
        return r1 + "_" + r2 + ".pkg";
    }

    public static String j() {
        return e() + com.yy.appbase.account.b.n() + File.separator + "game_state.config";
    }

    public static String k(@NonNull BasicGameInfo r1) {
        return g(r1.gid, r1.getModulerVer());
    }

    public static String l(@NonNull BasicGameInfo r3) {
        return GameVersion.a.R(r3.getGid()) + "_" + r3.getModulerMd5() + ".patch";
    }

    public static String m() {
        return e() + "pre_download" + File.separator;
    }

    public static String n(@NonNull BasicGameInfo r2) {
        return m() + o(r2);
    }

    public static String o(@NonNull BasicGameInfo r1) {
        return i(r1.getGid(), r1.getModulerVer());
    }

    public static String p(@NonNull BasicGameInfo r2) {
        return e() + r2.getGid() + File.separator;
    }
}
