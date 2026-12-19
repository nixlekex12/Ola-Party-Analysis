package com.yy.hiyo.game.framework.download;

import android.text.TextUtils;
import android.util.Log;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    private static class a {
        static d a;

        static {
            a = new d();
        }
    }

    public d() {
    }

    public static /* synthetic */ void a(d r0, String r1, k r2) {
        r0.k(r1, r2);
    }

    public static /* synthetic */ void b(k r0, GameInfo r1, int r2) {
        j(r0, r1, r2);
    }

    public static /* synthetic */ void c(d r0, k r1) {
        r0.i(r1);
    }

    private boolean e(GameInfo r13, k r14) {
        int r0 = p1.V(r13.getModulerVer());
        boolean r1 = GameVersion.a.N(r13, false);
        com.yy.base.logger.m.l("BuiltInGameManager", "checkGameFileValid valid: " + r1, new Object[0]);
        if (r1 == false) goto L6;
        l(r14, r13, 1);
        return true;
    L6:
        File r4 = new File(j.p(r13));
        if (r4.exists() == true) goto L9;
    L40:
        w1.B(r4);
        return false;
    L9:
        if (r4.isDirectory() == false) goto L40;
        File[] r2 = r4.listFiles();
        if (r2 == null) goto L40;
        if (r2.length <= 0) goto L40;
        int r5 = r2.length;
        int r6 = 0;
    L15:
        if (r6 >= r5) goto L40;
        File r7 = r2[r6];
        String r8 = r7.getName();
        if (TextUtils.isEmpty(r8) == true) goto L39;
        if (r8.endsWith(".pkg.tmp") == false) goto L23;
        int r9 = r8.length() - 8;
    L21:
        r8 = r8.substring(0, r9);
    L25:
        String[] r10 = r8.split("_");
        if (r10.length <= 0) goto L39;
        int r11 = p1.V(r10[r10.length - 1]);
        if (r0 < r11) goto L29;
        if (r11 != r0) goto L39;
        if (RemoteGameDebugService.k.b(r13.getGid()) == false) goto L34;
        if (w1.j(r7, r13.getModulerMd5(), 0) == false) goto L39;
        l(r14, r13, 2);
        return true;
    L34:
        return true;
    L29:
        l(r14, r13, 2);
        return true;
    L23:
        if (r8.endsWith(".pkg") == false) goto L25;
        r9 = r8.length() - 4;
    L39:
        r6 = r6 + 1;
        goto L15
    }

    private boolean f(String r11, String r12) {
        com.yy.base.logger.m.l("BuiltInGameManager", "copyAssetsFileToSd assetsPath: %s, sdPath: %s", new Object[]{r11, r12});
        InputStream r2 = null;
        InputStream r13 = com.yy.base.g.b.getAssets().open(r11);     // Catch: Throwable -> L28 Exception -> L30
        File r6 = s.b(r12 + ".tmp");     // Catch: Throwable -> L22 Exception -> L25
        FileOutputStream r7 = new FileOutputStream(r6);     // Catch: Throwable -> L22 Exception -> L25
    L60:
        byte[] r3 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L18 Exception -> L20
    L7:
        int r8 = r13.read(r3);     // Catch: Throwable -> L18 Exception -> L20
        if (r8 == (-1)) goto L10;
        r7.write(r3, 0, r8);     // Catch: Throwable -> L18 Exception -> L20
        goto L7
    L10:
        r7.flush();     // Catch: Throwable -> L18 Exception -> L20
        boolean r4 = r6.renameTo(s.b(r12));     // Catch: Throwable -> L18 Exception -> L20
        if (r4 == true) goto L52;
        com.yy.base.logger.m.d("BuiltInGameManager", "copyAssetsFileToSd rename failed sdFileTemp: %s, sdPath: %s", new Object[]{r6.getAbsolutePath(), r12});     // Catch: Throwable -> L18 Exception -> L20
    L52:
        r13.close();     // Catch: IOException -> L15
        r7.close();     // Catch: IOException -> L15
    L17:
        return r4;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("BuiltInGameManager", "copyAssetsFileToSd finally error: " + Log.getStackTraceString(e), new Object[0]);
    L20:
        e = e;
    L27:
        r2 = r13;
    L54:
        com.yy.base.logger.m.d("BuiltInGameManager", "copyAssetsFileToSd error: " + Log.getStackTraceString(e), new Object[0]);     // Catch: Throwable -> L42
        if (r2 != null) goto L56;
    L37:
        if (r7 == null) goto L41;
        r7.close();     // Catch: IOException -> L35
    L35:
        e = move-exception;
        com.yy.base.logger.m.d("BuiltInGameManager", "copyAssetsFileToSd finally error: " + Log.getStackTraceString(e), new Object[0]);
    L41:
        return false;
    L56:
        r2.close();     // Catch: IOException -> L35
    L42:
        th = th;
    L43:
        if (r2 != null) goto L58;
    L47:
        if (r7 == null) goto L51;
        r7.close();     // Catch: IOException -> L45
    L45:
        e = move-exception;
        com.yy.base.logger.m.d("BuiltInGameManager", "copyAssetsFileToSd finally error: " + Log.getStackTraceString(e), new Object[0]);
    L51:
        throw th;
    L58:
        r2.close();     // Catch: IOException -> L45
    L18:
        th = th;
    L24:
        r2 = r13;
    L25:
        e = e;
        r7 = null;
    L22:
        th = th;
        r7 = null;
        goto L24
    L30:
        e = e;
        r7 = null;
    L28:
        th = th;
        r7 = null;
        goto L43
    }

    public static d g() {
        return a.a;
    }

    private void h(String r8, k r9) {
        com.yy.base.logger.m.l("BuiltInGameManager", "handlerGameFile fileName: " + r8, new Object[0]);
        if (TextUtils.isEmpty(r8) == false) goto L5;
    L19:
        com.yy.base.logger.m.d("BuiltInGameManager", "built in game name format is error", new Object[0]);
        l(r9, null, 13);
        return;
    L5:
        if (r8.contains("__hg__") == false) goto L19;
        String[] r0 = r8.split("__hg__");
        if (r.j(r0) == false) goto L10;
    L17:
        l(r9, null, 13);
        return;
    L10:
        if (r0.length != 3) goto L17;
        GameInfo r1 = GameInfo.newBuilder(GameInfoSource.HOME).gid(r0[0]).modulerVer(r0[1]).modulerMd5(r0[2].replace(".pkg", "")).build();
        boolean r2 = e(r1, r9);
        com.yy.base.logger.m.l("BuiltInGameManager", "handlerGameFile valid: " + r2, new Object[0]);
        if (r2 == true) goto L21;
        boolean r10 = f("game/" + r8, j.k(r1));
        com.yy.base.logger.m.l("BuiltInGameManager", "handlerGameFile success: " + r10, new Object[0]);
        if (r10 == false) goto L16;
        l(r9, r1, 0);
        GameVersion.a.i(r1);
        return;
    L16:
        l(r9, r1, 12);
        return;
    }

    private /* synthetic */ void i(k r1) {
        m(r1);
    }

    private static /* synthetic */ void j(k r0, GameInfo r1, int r2) {
        r0.st(r1, r2);
    }

    private /* synthetic */ void k(String r1, k r2) {
        h(r1, r2);
    }

    private void l(final k r2, final GameInfo r3, final int r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        u.W(new c(r2, r3, r4));
    }

    private void m(final k r11) {
        String[] r4 = com.yy.appbase.util.d.c("game");     // Catch: IOException -> L16
        StringBuilder r5 = new StringBuilder();     // Catch: IOException -> L16
        r5.append("parseAssetGame game count: ");     // Catch: IOException -> L16
        if (r4 != null) goto L6;
        int r6 = -1;
    L7:
        r5.append(r6);     // Catch: IOException -> L16
        com.yy.base.logger.m.l("BuiltInGameManager", r5.toString(), new Object[0]);     // Catch: IOException -> L16
        if (r4 != null) goto L10;
    L14:
        l(r11, null, 10);     // Catch: IOException -> L16
        return;
    L10:
        if (r4.length <= 0) goto L14;
        int r7 = r4.length;     // Catch: IOException -> L16
        int r8 = 0;
    L12:
        if (r8 >= r7) goto L22;
        final String r9 = r4[r8];     // Catch: IOException -> L16
        com.yy.base.logger.m.l("BuiltInGameManager", "parseAssetGame game: " + r9, new Object[0]);     // Catch: IOException -> L16
        u.q(new b(this, r9, r11));     // Catch: IOException -> L16
        r8 = r8 + 1;     // Catch: IOException -> L16
        goto L12
    L22:
        return;
    L6:
        r6 = r4.length;     // Catch: IOException -> L16
    L16:
        e = move-exception;
        com.yy.base.logger.m.d("BuiltInGameManager", "parseAssetGameInfo error" + Log.getStackTraceString(e), new Object[0]);
        l(r11, null, 10);
    }

    public void d(final k r5) {
        if (com.yy.base.utils.g.e() == false) goto L8;
        boolean r0 = d1.g("env_debug_inner_game_load_type", true);
        com.yy.base.logger.m.l("BuiltInGameManager", "checkBuiltInGame opened: " + r0, new Object[0]);
        if (r0 == true) goto L8;
        l(r5, null, 10);
        return;
    L8:
        u.q(new com.yy.hiyo.game.framework.download.a(this, r5));
    }
}
