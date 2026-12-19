package com.yy.hiyo.game.framework.download;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.s;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.bean.DownloadGameErrorInfo;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GamePatchInfo;
import com.yy.hiyo.game.base.helper.GameReportV1;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class i {
    private final Map<String, Long> a;
    private downloader.c b;
    private final List<String> c;
    private final Map<GameDownloadInfo.DownloadType, List<downloader.c>> d;

    class a implements Runnable {
        final /* synthetic */ BasicGameInfo a;
        final /* synthetic */ i b;

        a(i r1, BasicGameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            w1.v0(j.p(this.a), new String[]{j.h(this.a)});
        }
    }

    class b implements Runnable {
        final /* synthetic */ BasicGameInfo a;
        final /* synthetic */ i b;

        b(i r1, BasicGameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.e(this.b, this.a);
        }
    }

    class c implements Runnable {
        final /* synthetic */ BasicGameInfo a;
        final /* synthetic */ i b;

        c(i r1, BasicGameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            s.e(j.p(this.a));
        }
    }

    class d implements Runnable {
        final /* synthetic */ BasicGameInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ i d;

        d(i r1, BasicGameInfo r2, int r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.f(this.d, this.a, this.b, this.c);
        }
    }

    class e implements Runnable {
        final /* synthetic */ GameDownloadInfo.DownloadType a;
        final /* synthetic */ downloader.c b;
        final /* synthetic */ i c;

        e(i r1, GameDownloadInfo.DownloadType r2, downloader.c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.q(this.c, this.a, this.b) == false) goto L8;
            downloader.c r0 = i.s(this.c);
            com.yy.base.logger.m.o();
            if (r0 == null) goto L8;
            r0.a();
        L8:
            if (this.a == GameDownloadInfo.DownloadType.silent) goto L11;
            i.u(this.c, this.b);
            return;
        }
    }

    class f implements com.yy.hiyo.game.framework.download.patch.a.b {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ GameDownloadInfo.DownloadType c;
        final /* synthetic */ int d;
        final /* synthetic */ i e;

        f(i r1, String r2, String r3, GameDownloadInfo.DownloadType r4, int r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.hiyo.game.framework.download.patch.a.b
        public void a(BasicGameInfo r5) {
            com.yy.base.featurelog.d.b("FTPatch", "gameid = " + r5.getGid() + " patch onSucess", new Object[0]);
            com.yy.hiyo.game.framework.download.patch.a.g(r5.getGid());
            w1.B(new File(this.a));
            r5.patchInfo.patching = false;
            if (r5.downloadInfo.isPreDownload == true) goto L6;
            w1.B(new File(this.b));
            i.x(this.e, r5);
            return;
        }

        @Override // com.yy.hiyo.game.framework.download.patch.a.b
        public void b(BasicGameInfo r5, String r6) {
            com.yy.base.featurelog.d.b("FTPatch", "gameid = " + r5.getGid() + " patch onError", new Object[0]);
            com.yy.hiyo.game.framework.download.patch.a.f(r5.getGid(), r6);
            w1.B(new File(this.a));
            GamePatchInfo r7 = r5.patchInfo;
            r7.isPatch = false;
            r7.patchError = true;
            i.j(this.e, this.c, r5, this.d, false);
        }
    }

    private class g implements downloader.e {
        BasicGameInfo a;
        GameDownloadInfo.DownloadType b;
        String c;
        String d;
        String e;
        int f;
        final /* synthetic */ i g;

        g(i r1, BasicGameInfo r2, GameDownloadInfo.DownloadType r3, int r4) {
            this.g = r1;
            this.a = r2;
            this.b = r3;
            this.f = r4;
            this.e = j.k(r2);
            this.c = j.p(r2);
            if (r2.patchInfo.isPatch == false) goto L5;
            String r5 = j.l(r2);
        L6:
            this.d = r5;
            return;
        L5:
            r5 = j.o(r2);
            goto L6
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r7) {
            boolean r2 = false;
            com.yy.base.logger.m.l("GameDL", "onStart downloader: %s, mCanDownload: %b, type: %s, fullPath: %s, url: %s", new Object[]{i.t(this.g, r7), Boolean.valueOf(i.m(this.g).isEmpty()), this.b, this.e, this.a.getModulerUrl()});
            com.yy.base.logger.m.l("GameDL", "onStart isPreload: " + this.a.downloadInfo.isPreDownload + ", downloader.isFromPreload: " + r7.f, new Object[0]);
            i.n(this.g, this.a);
            i.o(this.g, r7);
            com.yy.base.logger.m.l("GameDL", " after setDownloadingTask mDownloadingType: %s, mDownloadingTask: %s", new Object[]{i.p(this.g), i.s(this.g)});
            if (i.r(this.g, this.b) == true) goto L6;
            com.yy.base.logger.m.l("GameDL", "onStart delete: %s", new Object[]{i.t(this.g, r7)});
            r7.a();
            return;
        L6:
            BasicGameInfo r0 = this.a;
            if (r0.downloadInfo.isPreDownload == false) goto L9;
        L10:
            r2 = true;
        L11:
            com.yy.hiyo.game.framework.download.stat.a.e(r0.gid, this.b, r2);
            i.y(this.g).put(this.a.getGid(), Long.valueOf(System.currentTimeMillis()));
            if (this.a.downloadInfo.getState() == GameDownloadInfo.DownloadState.downloading) goto L14;
            this.a.downloadInfo.setState(GameDownloadInfo.DownloadState.download_start);
        L14:
            i.i(this.g, this.a);
            return;
        L9:
            if (r7.f == false) goto L11;
            goto L10
        }

        @Override // downloader.e
        public void c(downloader.c r7, long r8, long r10) {
            com.yy.base.logger.m.o();
            i.l(this.g, this.a, r8, r10);
        }

        @Override // downloader.e
        public void d(downloader.c r9, int r10, String r11) {
            boolean r3 = true;
            com.yy.base.logger.m.d("GameDL", "onError downloader: %s, fullPath: %s, url: %s, errorType: %s, errorInfo: %s", new Object[]{i.t(this.g, r9), this.e, this.a.getModulerUrl(), Integer.valueOf(r10), r11});
            StringBuilder r0 = new StringBuilder();
            r0.append("onError downloader url: ");
            if (r9 != null) goto L5;
            String r5 = "";
        L6:
            r0.append(r5);
            com.yy.base.logger.m.l("GameDL", r0.toString(), new Object[0]);
            StringBuilder r1 = new StringBuilder();
            r1.append("onError isPreDownload: ");
            r1.append(this.a.downloadInfo.isPreDownload);
            r1.append(", downloader.isFromPreload: ");
            if (r9 != null) goto L9;
        L11:
            boolean r6 = false;
        L12:
            r1.append(r6);
            com.yy.base.logger.m.l("GameDL", r1.toString(), new Object[0]);
            if (r11 != null) goto L15;
        L17:
            boolean r2 = false;
        L18:
            if (r10 != 3) goto L20;
        L45:
            i.g(this.g, this.a, this.b);
            i r12 = this.g;
            if (i.h(r12, i.s(r12), r9) == false) goto L48;
            i.i(this.g, this.a);
        L48:
            if (r2 == false) goto L52;
            this.g.B0();
            return;
        L52:
            return;
        L20:
            if (r10 == (-2)) goto L45;
            if (r10 == (-4)) goto L45;
            if (r10 == (-3)) goto L45;
            i.v(this.g, r9);
            GamePatchInfo r4 = this.a.patchInfo;
            boolean r7 = r4.isPatch;
            r4.isPatch = false;
            r4.patchError = true;
            com.yy.base.logger.m.l("GameDL", "onError isPatch: " + r7, new Object[0]);
            BasicGameInfo r8 = this.a;
            if (r8.downloadInfo.isPreDownload == true) goto L33;
            if (r9 != null) goto L30;
        L32:
            r3 = false;
            goto L33
        L30:
            if (r9.f == false) goto L32;
        L33:
            if (r3 == false) goto L35;
            o.a.c(r8.gid, r8.getModulerVer(), r10);
        L35:
            i r13 = this.g;
            if (r7 == false) goto L38;
            i.j(r13, this.b, this.a, this.f, false);
        L42:
            if (r2 == false) goto L51;
            this.g.B0();
            return;
        L51:
            return;
        L38:
            Long r14 = (Long) i.y(r13).remove(this.a.getGid());
            if (r14 == null) goto L41;
            com.yy.hiyo.game.framework.download.stat.a.d(this.a.getGid(), this.b, Math.abs(System.currentTimeMillis() - r14.longValue()), r3);
        L41:
            i.k(this.g, this.a, r10, r11);
            goto L42
        L15:
            if (r11.contains("write failed: ENOSPC") == false) goto L17;
            r2 = true;
            goto L18
        L9:
            if (r9.f == false) goto L11;
            r6 = true;
            goto L12
        L5:
            r5 = r9.h();
            goto L6
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r11) {
            boolean r0 = true;
            r11.e = true;
            com.yy.base.logger.m.l("GameDL", "onComplete downloader: %s,  fullPath: %s, url: %s", new Object[]{i.t(this.g, r11), this.e, this.a.getModulerUrl()});
            i.v(this.g, r11);
            this.a.downloadInfo.setState(GameDownloadInfo.DownloadState.download_complete);
            if (r11.c == false) goto L5;
            i.w(this.g, this.c, this.d, this.a, this.b, this.f);
        L8:
            com.yy.base.logger.m.l("GameDL", "onComplete gid: " + this.a.gid + ", hashCode: " + this.a.hashCode() + ", isPreDownload: " + this.a.downloadInfo.isPreDownload + ", downloader.isPreload: " + r11.f, new Object[0]);
            if (this.a.downloadInfo.isPreDownload == false) goto L11;
        L14:
            if (r0 == false) goto L16;
            com.yy.base.logger.m.l("GameDL", "preDownload success.file path:" + this.d, new Object[0]);
            o r12 = o.a;
            BasicGameInfo r1 = this.a;
            r12.c(r1.gid, r1.getModulerVer(), 0);
        L16:
            Long r13 = (Long) i.y(this.g).remove(this.a.getGid());
            if (r13 == null) goto L20;
            com.yy.hiyo.game.framework.download.stat.a.c(this.a.getGid(), this.b, Math.abs(System.currentTimeMillis() - r13.longValue()), r0);
            return;
        L20:
            return;
        L11:
            if (r11.f == true) goto L14;
            r0 = false;
            goto L14
        L5:
            BasicGameInfo r2 = this.a;
            if (r2.downloadInfo.isPreDownload == true) goto L8;
            i.x(this.g, r2);
            goto L8
        }
    }

    public i() {
        this.a = new HashMap(3);
        this.c = new ArrayList();
        this.d = new ConcurrentHashMap();
    }

    private boolean A(GameDownloadInfo.DownloadType r2) {
        if (B() == false) goto L5;
    L8:
        return true;
    L5:
        if (r2 == GameDownloadInfo.DownloadType.no_pause) goto L8;
        return false;
    }

    private void A0(final BasicGameInfo r7, File r8, final GameDownloadInfo.DownloadType r9, final int r10, int r11, final boolean r12) {
        w1.B(r8);
        u.W(new h(this, r9, r7, r10, r12));
        o.a.a(r7.gid, r7.getModulerVer(), r11);
    }

    private boolean B() {
        return this.c.isEmpty();
    }

    private void C0(downloader.c r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.l("GameDL", "removeDownloader downloader: %s", new Object[]{T(r4)});
        String r5 = r4.h();
        downloader.c r0 = this.b;
        if (r0 != null) goto L7;
    L9:
        D0(r5);
        return;
    L7:
        if (p1.k(r5, r0.h()) == false) goto L9;
        this.b = null;
        goto L9
    }

    private void D(downloader.c r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.e == false) goto L11;
        com.yy.base.logger.m.l("GameDL", "checkDownloadFileFinish had download finish %s", new Object[]{T(r4)});
        downloader.e r0 = r4.b();
        if (r0 == null) goto L9;
        r0.f(r4);
    L9:
        F0(r4);
        return;
    L11:
        if (r4.i() == true) goto L15;
        r4.k();
        return;
    }

    private void D0(String r7) {
        Iterator<List<downloader.c>> r0 = this.d.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        List<downloader.c> r1 = r0.next();
        ArrayList r2 = new ArrayList();
        Iterator<downloader.c> r3 = r1.iterator();
    L7:
        if (r3.hasNext() == false) goto L13;
        downloader.c r4 = r3.next();
        if (r4 == null) goto L7;
        if (p1.k(r4.h(), r7) == false) goto L7;
        r2.add(r4);
        goto L7
    L13:
        r1.removeAll(r2);
        goto L4
    }

    private int E(BasicGameInfo r4, boolean r5) {
        if (GameVersion.a.N(r4, r5) == false) goto L7;
        com.yy.base.logger.m.l("GameDL", "checkGamePkgValid game file is valid, don't need to download again", new Object[0]);
        r4.downloadInfo.setState(GameDownloadInfo.DownloadState.download_finish);
        return 0;
    L7:
        if (TextUtils.isEmpty(r4.getModulerUrl()) == false) goto L12;
        com.yy.base.logger.m.l("GameDL", "checkGamePkgValid download url is empty", new Object[0]);
        int r6 = 100;
        String r0 = "download game url is empty";
    L9:
        n0(r4, r6, r0);
        return r6;
    L12:
        if (j.a() == true) goto L14;
        r6 = 101;
        r0 = "sdcard available size is not enough";
        goto L9
    L14:
        return 1;
    }

    private boolean E0(@NonNull BasicGameInfo r9, GameDownloadInfo.DownloadType r10) {
        com.yy.base.logger.m.l("GameDL", "replaceSameTaskInstance gid: " + r9.gid + ", type: " + r10, new Object[0]);
        downloader.c r0 = downloader.b.u().s(r9.getModulerUrl());
        if (r0 != null) goto L5;
    L18:
        com.yy.base.logger.m.l("GameDL", "replaceSameTaskInstance downloader is null or no callback", new Object[0]);
        return false;
    L5:
        if ((r0.b() instanceof g) == false) goto L18;
        com.yy.base.logger.m.l("GameDL", "replaceSameTaskInstance the same download task url had in queue, url: %s", new Object[]{r9.getModulerUrl()});
        g r4 = (g) r0.b();
        com.yy.base.logger.m.l("GameDL", "replaceSameTaskInstance current type: " + r4.b.getValue(), new Object[0]);
        int r5 = r4.b.getValue();
        GameDownloadInfo.DownloadType r6 = GameDownloadInfo.DownloadType.by_hand;
        if (r5 >= r6.getValue()) goto L12;
        if (r10.getValue() < r6.getValue()) goto L12;
        return false;
    L12:
        if (r4.a == r9) goto L18;
        com.yy.base.logger.m.w("GameDL", "replaceSameTaskInstance same url but different instance, gid: %s, old: %s, new: %s", new Object[]{r9.getGid(), Integer.valueOf(r4.a.hashCode()), Integer.valueOf(r9.hashCode())});
        if (this.b != r0) goto L16;
        L0(r4.a);
        M0(r9);
    L16:
        r4.a = r9;
        return true;
    }

    private void F(downloader.c r5) {
        List<downloader.c> r0 = this.d.get(GameDownloadInfo.DownloadType.silent);
        if (com.yy.base.logger.m.o() == true) goto L6;
        com.yy.base.logger.m.l("GameDL", "checkSilenceAndStop silent size: %s", new Object[]{Integer.valueOf(r.t(r0))});
    L6:
        if (r.f(r0) == true) goto L17;
        Iterator<downloader.c> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L27;
        downloader.c r2 = r1.next();
        if (W() != GameDownloadInfo.DownloadType.silent) goto L9;
        if (Q(this.b, r2) == true) goto L9;
        if (Q(r5, r2) == true) goto L9;
        r2.a();
        goto L9
    L27:
        return;
    }

    private void F0(downloader.c r2) {
        downloader.c r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        C0(r2);
        return;
    L5:
        if (Q(r0, r2) == false) goto L7;
        this.b = null;
        goto L7
    }

    private void G() {
        int r0 = Y();
        com.yy.base.logger.m.l("GameDL", "checkSilenceOrStart noSilence: %d", new Object[]{Integer.valueOf(r0)});
        if (r0 != 0) goto L13;
        List<downloader.c> r1 = this.d.get(GameDownloadInfo.DownloadType.silent);
        if (com.yy.base.logger.m.o() == true) goto L8;
        com.yy.base.logger.m.l("GameDL", "checkSilenceOrStart silent size: %s", new Object[]{Integer.valueOf(r.t(r1))});
    L8:
        if (r.f(r1) == true) goto L14;
        downloader.c r2 = r1.get(0);
        if (r2.i() == true) goto L15;
        r2.k();
        return;
    L15:
        return;
    L14:
        return;
    }

    private void G0(String r2) {
        downloader.c r0 = this.b;
        if (r0 != null) goto L5;
    L7:
        D0(r2);
        return;
    L5:
        if (p1.k(r2, r0.h()) == false) goto L7;
        this.b = null;
        goto L7
    }

    private void I(String r8, String r9, BasicGameInfo r10, GameDownloadInfo.DownloadType r11, int r12) {
        com.yy.base.featurelog.d.b("FTPatch", "downloader.mIsPatch = true", new Object[0]);
        com.yy.base.featurelog.d.b("FTPatch", "gameInfo.getModulerUrl() = " + r10.getModulerUrl(), new Object[0]);
        com.yy.base.featurelog.d.b("FTPatch", "gameInfo.getModulerMd5() = " + r10.getModulerMd5(), new Object[0]);
        String r13 = r8 + r9;
        String r14 = j.p(r10) + j.i(r10.getGid(), GameVersion.a.H(r10.getGid()));
        com.yy.hiyo.game.framework.download.patch.a.e(r10.getGid());
        com.yy.hiyo.game.framework.download.patch.a.d(r14, r10, r13, new f(this, r13, r14, r11, r12));
    }

    private void I0() {
        u.q(new com.yy.hiyo.game.framework.download.e(this));
    }

    private int J(GameDownloadInfo.DownloadType r7, @NonNull BasicGameInfo r8, int r9, boolean r10) {
        int r1 = E(r8, false);
        boolean r2 = RemoteGameDebugService.k.f(r8.getGid());
        com.yy.base.logger.m.l("GameDL", "download isDebugGame: " + r2 + ", valid: " + r1, new Object[0]);
        if (r2 == false) goto L5;
        r1 = 1;
    L5:
        if (r1 != 0) goto L8;
        return 0;
    L8:
        if (r1 != 100) goto L10;
    L18:
        return 1;
    L10:
        if (r1 == 101) goto L18;
        if (E0(r8, r7) == false) goto L16;
        return 2;
    L16:
        if (O(r7, r8, r9, r10) == false) goto L18;
        return 2;
    }

    private void J0(BasicGameInfo r3) {
        downloader.c r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0.b() instanceof g) == false) goto L13;
        BasicGameInfo r1 = ((g) this.b.b()).a;
        if (r1 != r3) goto L9;
        return;
    L9:
        if (p1.k(r1.gid, r3.gid) == false) goto L15;
        ((g) this.b.b()).a = r3;
        return;
    L15:
        return;
    }

    private void K0(downloader.c r4) {
        Object[] r0 = new Object[1];
        if (r4 == null) goto L5;
        String r1 = r4.h();
    L6:
        r0[0] = r1;
        com.yy.base.logger.m.l("GameDL", "setDownloadingTask downloader: %s", r0);
        this.b = r4;
        return;
    L5:
        r1 = "";
        goto L6
    }

    private void L0(BasicGameInfo r4) {
        BasicGameInfo r0 = V();
        if (r0 == null) goto L7;
        if (r4 != r0) goto L8;
        com.yy.base.logger.m.l("GameDL", "unwatchGameInfo gid: %s", new Object[]{r0.getGid()});
        com.yy.base.event.kvo.a.e(r0.downloadInfo, this);
        return;
    L8:
        return;
    }

    private void M0(BasicGameInfo r4) {
        if (r4.downloadInfo.downloadType.getValue() < GameDownloadInfo.DownloadType.by_hand.getValue()) goto L10;
        com.yy.base.logger.m.l("GameDL", "watchGameInfo gid: %s", new Object[]{r4});
        BasicGameInfo r0 = V();
        if (r0 == r4) goto L8;
        if (r0 == null) goto L8;
        com.yy.base.event.kvo.a.e(r0.downloadInfo, this);
    L8:
        J0(r4);
        com.yy.base.event.kvo.a.c(r4.downloadInfo, this);
        return;
    }

    private boolean N(@NonNull BasicGameInfo r7, GameDownloadInfo.DownloadType r8, int r9, boolean r10) {
        com.yy.base.logger.m.l("GameDL", "downloadGame gid: " + r7.gid + ", size: " + r.t(this.d.get(r8)) + ", type: " + r8 + ", priority: " + r9 + ", isFromPreload: " + r10, new Object[0]);
        GameDownloadInfo.DownloadType r0 = GameDownloadInfo.DownloadType.by_hand;
        if (r8 != r0) goto L5;
    L8:
        boolean r4 = true;
    L10:
        if (U(r7, r4) == true) goto L12;
        return false;
    L12:
        com.yy.base.logger.m.l("GameDL", "downloadGame current state: " + r7.downloadInfo.getState() + ", current type: " + r7.downloadInfo.downloadType, new Object[0]);
        GameDownloadInfo.DownloadState r3 = r7.downloadInfo.getState();
        GameDownloadInfo.DownloadState r5 = GameDownloadInfo.DownloadState.download_wait;
        if (r3 != r5) goto L15;
        return false;
    L15:
        GameDownloadInfo r6 = r7.downloadInfo;
        if (r6.downloadType != r8) goto L25;
        if (r6.getState() != GameDownloadInfo.DownloadState.download_start) goto L20;
    L23:
        return false;
    L20:
        if (r7.downloadInfo.getState() == GameDownloadInfo.DownloadState.downloading) goto L23;
        if (r7.downloadInfo.getState() == GameDownloadInfo.DownloadState.download_complete) goto L23;
    L25:
        if (r7.downloadInfo.downloadType.getValue() >= r8.getValue()) goto L28;
        r7.downloadInfo.downloadType = r8;
    L28:
        if (r7.downloadInfo.downloadType.getValue() < r0.getValue()) goto L38;
        if (c0() == true) goto L32;
        M0(r7);
        r7.downloadInfo.setState(GameDownloadInfo.DownloadState.download_start);
        goto L38
    L32:
        if (r7.downloadInfo.getState() == GameDownloadInfo.DownloadState.download_start) goto L38;
        if (r7.downloadInfo.getState() == GameDownloadInfo.DownloadState.downloading) goto L38;
        r7.downloadInfo.setState(r5);
    L38:
        if (J(r8, r7, r9, r10) != 0) goto L41;
        return true;
    L41:
        return false;
    L5:
        if (r8 == GameDownloadInfo.DownloadType.no_pause) goto L8;
        r4 = false;
        goto L10
    }

    private synchronized boolean O(GameDownloadInfo.DownloadType r10, @NonNull BasicGameInfo r11, int r12, boolean r13) {
        monitor-enter(this);
        com.yy.base.logger.m.l("GameDL", "downloadGameAsync gid: " + r11.gid + ", type: " + r10 + ", priority: " + r12 + ", isFromPreload: " + r13, new Object[0]);     // Catch: Throwable -> L98
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L98
        r1.append("downloadGameAsync isPatch: ");     // Catch: Throwable -> L98
        r1.append(r11.patchInfo.isPatch);     // Catch: Throwable -> L98
        r1.append(", patching: ");     // Catch: Throwable -> L98
        r1.append(r11.patchInfo.patching);     // Catch: Throwable -> L98
        com.yy.base.logger.m.l("GameDL", r1.toString(), new Object[0]);     // Catch: Throwable -> L98
        GamePatchInfo r0 = r11.patchInfo;     // Catch: Throwable -> L98
        if (r0.isPatch == false) goto L12;
        if (r0.patching == false) goto L12;
        if (r10 != GameDownloadInfo.DownloadType.silent) goto L12;
        monitor-exit(this);
        return false;
    L12:
        if (n.a() == true) goto L14;
    L24:
        GameVersion r2 = GameVersion.a;     // Catch: Throwable -> L98
        boolean r3 = r2.M(r11.gid);     // Catch: Throwable -> L98
        String r4 = r2.H(r11.gid);     // Catch: Throwable -> L98
        String r5 = r2.R(r11.gid);     // Catch: Throwable -> L98
        boolean r6 = r2.O(r11.gid);     // Catch: Throwable -> L98
        if (d1.g("diable_game_patch", true) == true) goto L39;
        GamePatchInfo r7 = r11.patchInfo;     // Catch: Throwable -> L98
        if (r6 == true) goto L32;
        if (r3 == false) goto L32;
        if (r7.patchError == true) goto L32;
        boolean r8 = true;
    L33:
        r7.isPatch = r8;     // Catch: Throwable -> L98
        if ((r11 instanceof GameInfo) == false) goto L37;
        r7.isPatch = false;     // Catch: Throwable -> L98
    L37:
        if (com.yy.base.env.l.E() == false) goto L39;
        com.yy.base.featurelog.d.b("FTPatch", "isAlreadyDownload = " + r3 + "info.isPatch = " + r11.patchInfo.isPatch + "  info.gid = " + r11.getGid() + " version = " + r4 + " md5 = " + r5 + " grayGame = " + r6, new Object[0]);     // Catch: Throwable -> L98
    L32:
        r8 = false;
    L39:
        String r9 = r11.getModulerUrl();     // Catch: Throwable -> L98
        if (p1.E(r9) == false) goto L42;
    L50:
        String r14 = RemoteGameDebugService.k.e(r9, r11.getGid());     // Catch: Throwable -> L98
        if (p1.E(r14) == false) goto L53;
        r14 = X(r11);     // Catch: Throwable -> L98
        boolean r15 = false;
    L54:
        com.yy.base.env.l.E();     // Catch: Throwable -> L98
        if (TextUtils.isEmpty(r14) == false) goto L59;
        com.yy.base.logger.m.d("GameDL", "downloadUrl: %s is empty, game info : %s", new Object[]{r14, r11});     // Catch: Throwable -> L98
        monitor-exit(this);
        return false;
    L59:
        GamePatchInfo r16 = r11.patchInfo;     // Catch: Throwable -> L98
        if (r16.isPatch == false) goto L65;
        String r17 = Z(r11);     // Catch: Throwable -> L98
        com.yy.base.featurelog.d.b("FTPatch", "patchUrl = " + r17, new Object[0]);     // Catch: Throwable -> L98
        r11.patchInfo.patching = true;     // Catch: Throwable -> L98
        if (p1.E(r17) == false) goto L64;
        GamePatchInfo r18 = r11.patchInfo;     // Catch: Throwable -> L98
        r18.isPatch = false;     // Catch: Throwable -> L98
        r18.patching = false;     // Catch: Throwable -> L98
    L67:
        if (r11.downloadInfo.isPreDownload == false) goto L69;
        String r19 = j.m();     // Catch: Throwable -> L98
    L71:
        if (r11.patchInfo.isPatch == false) goto L73;
        String r20 = j.l(r11);     // Catch: Throwable -> L98
    L75:
        if (com.yy.base.g.f == false) goto L77;
        boolean r21 = r11.patchInfo.isPatch;     // Catch: Throwable -> L98
    L77:
        downloader.c.a r22 = new downloader.c.a(r14, r19, r20);     // Catch: Throwable -> L98
        r22.j(r12);     // Catch: Throwable -> L98
        r22.m(true);     // Catch: Throwable -> L98
        r22.n(DownloadBussinessGroup.a);     // Catch: Throwable -> L98
        if ((r11 instanceof GameInfo) == false) goto L81;
        r22.q(String.valueOf(((GameInfo) r11).getGameMode()));     // Catch: Throwable -> L98
    L81:
        if (r11.patchInfo.isPatch == true) goto L84;
        if (r15 == true) goto L84;
        r22.h("md5", r11.getModulerMd5());     // Catch: Throwable -> L98
    L84:
        r22.f(new g(this, r11, r10, r12));     // Catch: Throwable -> L98
        if (r11.patchInfo.isPatch == false) goto L87;
        r22.i(1);     // Catch: Throwable -> L98
        r22.n(DownloadBussinessGroup.h);     // Catch: Throwable -> L98
    L87:
        r22.g(r10.getValue());     // Catch: Throwable -> L98
        if (r10 != GameDownloadInfo.DownloadType.silent) goto L90;
        r22.p(b0());     // Catch: Throwable -> L98
        r22.k(-1);     // Catch: Throwable -> L98
    L91:
        downloader.c r110 = r22.a();     // Catch: Throwable -> L98
        r110.d = r10.getValue();     // Catch: Throwable -> L98
        r110.c = r11.patchInfo.isPatch;     // Catch: Throwable -> L98
        r110.f = r13;     // Catch: Throwable -> L98
        z(r10, r110);     // Catch: Throwable -> L98
        if (A(r10) == false) goto L96;
        r110.k();     // Catch: Throwable -> L98
        com.yy.base.logger.m.o();     // Catch: Throwable -> L98
        if (f0(r10, r110) == false) goto L96;
        u.r(new e(this, r10, r110), 100);     // Catch: Throwable -> L98
    L96:
        monitor-exit(this);
        return true;
    L90:
        r22.p(-1);     // Catch: Throwable -> L98
        r22.k(50);     // Catch: Throwable -> L98
        goto L91
    L73:
        r20 = j.o(r11);     // Catch: Throwable -> L98
        goto L75
    L69:
        r19 = j.p(r11);     // Catch: Throwable -> L98
        goto L71
    L64:
        r14 = r17;
        goto L67
    L65:
        r16.patchError = false;     // Catch: Throwable -> L98
        goto L67
    L53:
        r15 = true;
        goto L54
    L42:
        if (r9.endsWith(".zip") == false) goto L50;
        if ((r11 instanceof GameInfo) == false) goto L50;
        if (h0((GameInfo) r11) == true) goto L50;
        com.yy.base.logger.m.l("GameDL", "can not download the zip package!!has update to lua,use the pkg package,gameinfo:%s", new Object[]{r11});     // Catch: Throwable -> L98
        n0(r11, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "url is zip package");     // Catch: Throwable -> L98
        monitor-exit(this);
        return false;
    L14:
        if (e0(r11) == false) goto L24;
        com.yy.base.logger.m.l("GameDL", "already pre downloaded complete file. isPreDownload :" + r11.downloadInfo.isPreDownload, new Object[0]);     // Catch: Throwable -> L98
        if (r11.downloadInfo.isPreDownload == false) goto L20;
        monitor-exit(this);
        return true;
    L20:
        if (d0(r11, r10, r12, r13) == false) goto L24;
        com.yy.base.logger.m.l("GameDL", "handleExistPkg success.", new Object[0]);     // Catch: Throwable -> L98
        monitor-exit(this);
        return true;
    L98:
        th = move-exception;
        throw th;
    }

    private boolean Q(downloader.c r1, downloader.c r2) {
        if (r1 != r2) goto L5;
        return true;
    L5:
        if (r1 == null) goto L9;
        if (r2 != null) goto L8;
        return false;
    L8:
        return p1.k(r1.h(), r2.h());
    L9:
        return false;
    }

    @Nullable
    private downloader.c R(downloader.c r6) {
        if (this.d.isEmpty() == true) goto L17;
        if (r6 == null) goto L17;
        String r7 = r6.h();
        Iterator<List<downloader.c>> r0 = this.d.values().iterator();
    L8:
        if (r0.hasNext() == false) goto L17;
        Iterator<downloader.c> r2 = r0.next().iterator();
    L11:
        if (r2.hasNext() == false) goto L8;
        downloader.c r3 = r2.next();
        if (r3 == null) goto L11;
        if (p1.k(r3.h(), r7) == false) goto L11;
        return r3;
    L17:
        return null;
    }

    private BasicGameInfo S(downloader.c r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3.b() instanceof g) == true) goto L8;
        return null;
    L8:
        return ((g) r3.b()).a;
    }

    private String T(downloader.c r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3.b() instanceof g) == true) goto L8;
        return null;
    L8:
        return ((g) r3.b()).a.gid;
    }

    private boolean U(BasicGameInfo r6, boolean r7) {
        if ((r6 instanceof GameInfo) == false) goto L18;
        GameInfo r0 = (GameInfo) r6;
        com.yy.base.logger.m.l("GameDL", "gameStatusToDownload gid: %s, isFixing: %b, isFull: %b", new Object[]{r6.gid, Boolean.valueOf(r0.isFixing()), Boolean.valueOf(r0.isFull())});
        if (r0.isBetaTest() == false) goto L9;
        if (r7 == false) goto L18;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_beta_test_game), 1);
        goto L18
    L9:
        if (r0.isFull() == false) goto L14;
        if (r7 == false) goto L12;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_full), 1);
    L12:
        return false;
    L14:
        if (r0.isFixing() == false) goto L18;
        if (r7 == false) goto L17;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.game_maintening), 1);
    L17:
        return false;
    L18:
        return true;
    }

    private BasicGameInfo V() {
        return S(this.b);
    }

    private GameDownloadInfo.DownloadType W() {
        downloader.c r0 = this.b;
        if (r0 == null) goto L8;
        downloader.e r1 = r0.b();
        if ((r1 instanceof g) == true) goto L7;
        return null;
    L7:
        return ((g) r1).b;
    L8:
        return null;
    }

    private String X(BasicGameInfo r4) {
        String r5 = r4.getModulerUrl();
        if (com.yy.appbase.envsetting.a.j().f() != EnvSettingType.Dev) goto L9;
        r5 = r5.replace(new URI(r5).getHost(), "test-xhcomponent.oss-cn-shenzhen.aliyuncs.com");     // Catch: Exception -> L6
    L12:
    L11:
        return r5;
    L9:
        if (com.yy.appbase.envsetting.a.j().f() != EnvSettingType.Test) goto L11;
        r5 = r5.replace(new URI(r5).getHost(), "kaixindou.kaixindou.net");     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.yy.base.logger.m.e("GameDL", e);
        goto L11
    }

    private int Y() {
        List<downloader.c> r0 = this.d.get(GameDownloadInfo.DownloadType.by_hand);
        List<downloader.c> r1 = this.d.get(GameDownloadInfo.DownloadType.no_pause);
        CopyOnWriteArrayList r2 = null;
        if (r0 == null) goto L5;
        CopyOnWriteArrayList r3 = new CopyOnWriteArrayList(r0);
    L6:
        if (r1 == null) goto L8;
        r2 = new CopyOnWriteArrayList(r1);
    L8:
        int r4 = 0;
        if (r3 == null) goto L11;
        int r5 = r3.size();
    L12:
        if (r2 == null) goto L15;
        r4 = r2.size();
    L15:
        return r5 + r4;
    L11:
        r5 = 0;
        goto L12
    L5:
        r3 = null;
        goto L6
    }

    @NonNull
    private String Z(@NonNull BasicGameInfo r4) {
        return com.yy.hiyo.game.framework.download.patch.a.b(r4.getGid(), GameVersion.a.R(r4.getGid()), r4.getModulerMd5());
    }

    public static /* synthetic */ void a(i r0, GameDownloadInfo.DownloadType r1, BasicGameInfo r2, int r3, boolean r4) {
        r0.l0(r1, r2, r3, r4);
    }

    private String a0(BasicGameInfo r3) {
        return j.m() + j.o(r3);
    }

    public static /* synthetic */ void b(i r0, BasicGameInfo r1) {
        r0.j0(r1);
    }

    private long b0() {
        if (com.yy.base.g.f == false) goto L6;
        return 102;
    L6:
        int r0 = d1.l("slientdownloadlimit", 100);
        if (r0 > 20) goto L9;
        return -1;
    L9:
        if (r0 < 1000) goto L11;
        return -1;
    L11:
        return (r0 * Segment.SHARE_MINIMUM) / 1000;
    }

    public static /* synthetic */ void c(i r0, File r1, BasicGameInfo r2, GameDownloadInfo.DownloadType r3, int r4, boolean r5) {
        r0.k0(r1, r2, r3, r4, r5);
    }

    private boolean c0() {
        Map<GameDownloadInfo.DownloadType, List<downloader.c>> r0 = this.d;
        GameDownloadInfo.DownloadType r1 = GameDownloadInfo.DownloadType.by_hand;
        if (r.f(r0.get(r1)) == true) goto L5;
    L8:
        return true;
    L5:
        if (r.f(this.d.get(r1)) == false) goto L8;
        return false;
    }

    public static /* synthetic */ void d(i r0) {
        r0.m0();
    }

    private boolean d0(final BasicGameInfo r9, final GameDownloadInfo.DownloadType r10, final int r11, final boolean r12) {
        final File r2 = new File(a0(r9));
        u.q(new com.yy.hiyo.game.framework.download.f(this, r2, r9, r10, r11, r12));
        return true;
    }

    static /* synthetic */ void e(i r0, BasicGameInfo r1) {
        r0.t0(r1);
    }

    private boolean e0(BasicGameInfo r1) {
        return w1.j0(a0(r1));
    }

    static /* synthetic */ void f(i r0, BasicGameInfo r1, int r2, String r3) {
        r0.p0(r1, r2, r3);
    }

    private boolean f0(GameDownloadInfo.DownloadType r3, downloader.c r4) {
        if (this.b != null) goto L5;
    L11:
        return false;
    L5:
        if (W() != GameDownloadInfo.DownloadType.silent) goto L11;
        if (r3.getValue() < GameDownloadInfo.DownloadType.by_hand.getValue()) goto L11;
        if (Q(this.b, r4) == true) goto L11;
        return true;
    }

    static /* synthetic */ boolean g(i r0, BasicGameInfo r1, GameDownloadInfo.DownloadType r2) {
        return r0.E0(r1, r2);
    }

    static /* synthetic */ boolean h(i r0, downloader.c r1, downloader.c r2) {
        return r0.Q(r1, r2);
    }

    private boolean h0(GameInfo r2) {
        if (r2.isUnityGame() == false) goto L5;
    L8:
        return true;
    L5:
        if (r2.isWebGame() == true) goto L8;
        return false;
    }

    static /* synthetic */ void i(i r0, BasicGameInfo r1) {
        r0.M0(r1);
    }

    static /* synthetic */ boolean j(i r0, GameDownloadInfo.DownloadType r1, BasicGameInfo r2, int r3, boolean r4) {
        return r0.O(r1, r2, r3, r4);
    }

    private /* synthetic */ void j0(BasicGameInfo r3) {
        r3.downloadInfo.setState(GameDownloadInfo.DownloadState.download_complete);
        v0(r3);
    }

    static /* synthetic */ void k(i r0, BasicGameInfo r1, int r2, String r3) {
        r0.n0(r1, r2, r3);
    }

    private /* synthetic */ void k0(File r14, final BasicGameInfo r15, GameDownloadInfo.DownloadType r16, int r17, boolean r18) {
        String r0 = n0.c(r14);
        com.yy.base.logger.m.l("GameDL", "handleExistPreloadPkg existFile: " + r14.getAbsolutePath() + ", fileMd5: " + r0 + ", infoMd5: " + r15.getModulerMd5(), new Object[0]);
        if (p1.g(r15.getModulerMd5(), r0) == true) goto L30;
        PreDownloadError r1 = PreDownloadError.MD5_NOT_EQUALS;
    L23:
        A0(r15, r14, r16, r17, r1.getCode(), r18);
        return;
    L30:
        File r2 = new File(j.p(r15) + j.o(r15));     // Catch: Exception -> L19
        if (r2.exists() == true) goto L25;
        w1.b(j.p(r15), false);     // Catch: Exception -> L19
        r2.createNewFile();     // Catch: Exception -> L19
    L25:
    L17:
        e = e;
    L21:
        com.yy.base.logger.m.d("GameDL", "handleExistPreloadPkg error: " + Log.getStackTraceString(e), new Object[0]);
        r1 = PreDownloadError.MOVE_FILE_ERROR;
        goto L23
    L28:
        if (r14.renameTo(r2) == false) goto L13;
        u.W(new com.yy.hiyo.game.framework.download.g(this, r15));     // Catch: Exception -> L15
        o.a.a(r15.gid, r15.getModulerVer(), 0);     // Catch: Exception -> L15
    L27:
        return;
    L13:
        A0(r15, r14, r16, r17, PreDownloadError.MOVE_FILE_ERROR.getCode(), r18);     // Catch: Exception -> L15
    L15:
        e = e;
    L19:
        e = e;
        goto L21
    }

    static /* synthetic */ void l(i r0, BasicGameInfo r1, long r2, long r4) {
        r0.u0(r1, r2, r4);
    }

    private /* synthetic */ void l0(GameDownloadInfo.DownloadType r1, BasicGameInfo r2, int r3, boolean r4) {
        O(r1, r2, r3, r4);
    }

    static /* synthetic */ List m(i r0) {
        return r0.c;
    }

    private /* synthetic */ void m0() {
        downloader.c r0 = this.b;
        if (r0 == null) goto L5;
        D(r0);
    L5:
        Iterator<Map.Entry<GameDownloadInfo.DownloadType, List<downloader.c>>> r1 = this.d.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L16;
        Map.Entry<GameDownloadInfo.DownloadType, List<downloader.c>> r2 = r1.next();
        if (r2.getKey().getValue() < GameDownloadInfo.DownloadType.by_hand.getValue()) goto L7;
        Iterator<downloader.c> r3 = r2.getValue().iterator();
    L12:
        if (r3.hasNext() == false) goto L7;
        downloader.c r4 = r3.next();
        if (this.b == r4) goto L12;
        D(r4);
        goto L12
    L16:
        G();
    }

    static /* synthetic */ void n(i r0, BasicGameInfo r1) {
        r0.s0(r1);
    }

    private void n0(@NonNull BasicGameInfo r2, int r3, String r4) {
        if (r3 != 3) goto L5;
        return;
    L5:
        if (r3 != (-2)) goto L7;
        return;
    L7:
        if (r3 != (-4)) goto L9;
        return;
    L9:
        if (r3 != (-3)) goto L12;
        return;
    L12:
        if (r3 != 4) goto L14;
        u.q(new c(this, r2));
    L14:
        u.U(new d(this, r2, r3, r4));
        G();
    }

    static /* synthetic */ void o(i r0, downloader.c r1) {
        r0.K0(r1);
    }

    static /* synthetic */ GameDownloadInfo.DownloadType p(i r0) {
        return r0.W();
    }

    @UiThread
    private void p0(@NonNull BasicGameInfo r9, int r10, String r11) {
        GameDownloadInfo r0 = r9.downloadInfo;
        r0.downloadErrCode = r10;
        r0.downloadErrInfo = r11;
        r0.setState(GameDownloadInfo.DownloadState.download_fail);
        L0(r9);
        y r1 = y.a(com.yy.appbase.notify.a.k);
        DownloadGameErrorInfo r2 = new DownloadGameErrorInfo();
        r2.gameInfo = r9;
        r2.code = r10;
        r2.msg = r11;
        r1.b = r2;
        z.i().l(r1);
        GameReportV1.Companion r3 = GameReportV1.Companion;
        String r4 = r9.gid;
        if (r9.patchInfo.isPatch == false) goto L5;
        String r12 = "2";
    L6:
        r3.reportGameDownload(r4, r12, 0, String.valueOf(r2.code));
        return;
    L5:
        r12 = "1";
        goto L6
    }

    static /* synthetic */ boolean q(i r0, GameDownloadInfo.DownloadType r1, downloader.c r2) {
        return r0.f0(r1, r2);
    }

    private void q0() {
        y r0 = y.a(com.yy.appbase.notify.a.h);
        z.i().l(r0);
    }

    static /* synthetic */ boolean r(i r0, GameDownloadInfo.DownloadType r1) {
        return r0.A(r1);
    }

    private void r0() {
        y r0 = y.a(com.yy.appbase.notify.a.i);
        r0.b = Integer.valueOf(Y());
        z.i().l(r0);
    }

    static /* synthetic */ downloader.c s(i r0) {
        return r0.b;
    }

    private void s0(@NonNull BasicGameInfo r2) {
        y r0 = y.a(com.yy.appbase.notify.a.g);
        r0.b = r2;
        z.i().l(r0);
    }

    static /* synthetic */ String t(i r0, downloader.c r1) {
        return r0.T(r1);
    }

    @UiThread
    private void t0(@NonNull BasicGameInfo r9) {
        r9.downloadInfo.setState(GameDownloadInfo.DownloadState.download_finish);
        L0(r9);
        y r0 = y.a(com.yy.appbase.notify.a.j);
        r9.waitDownloadGames = Y();
        r0.b = r9;
        z.i().l(r0);
        GameReportV1.Companion r2 = GameReportV1.Companion;
        String r3 = r9.gid;
        if (r9.patchInfo.isPatch == false) goto L5;
        String r10 = "2";
    L6:
        r2.reportGameDownload(r3, r10, 0, "0");
        return;
    L5:
        r10 = "1";
        goto L6
    }

    static /* synthetic */ void u(i r0, downloader.c r1) {
        r0.F(r1);
    }

    private void u0(@NonNull BasicGameInfo r4, long r5, long r7) {
        com.yy.base.logger.m.o();
        GameDownloadInfo.DownloadState r0 = r4.downloadInfo.getState();
        GameDownloadInfo.DownloadState r1 = GameDownloadInfo.DownloadState.downloading;
        if (r0 == r1) goto L6;
        r4.downloadInfo.setState(r1);
    L6:
        if (r4.downloadInfo.getTotalBytes() == r5) goto L8;
        r4.downloadInfo.setTotalBytes(r5);
    L8:
        r4.downloadInfo.setProgress(r7);
    }

    static /* synthetic */ void v(i r0, downloader.c r1) {
        r0.F0(r1);
    }

    private void v0(@NonNull BasicGameInfo r11) {
        long r0 = p1.V(r11.getModulerVer());
        GameVersion r2 = GameVersion.a;
        long r3 = p1.V(r2.H(r11.gid));
        boolean r5 = r2.O(r11.getGid());
        com.yy.base.logger.m.l("GameDL", "onSucceed gid: " + r11.gid + ", infoVer: " + r0 + ", localVer: " + r3 + ", isSaveGrayGame: " + r5, new Object[0]);
        if (r5 == false) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r2.i(r11);
    L12:
        if (u.O() == false) goto L16;
        t0(r11);
        if (r1 == false) goto L19;
        u.q(new a(this, r11));
    L19:
        G();
        return;
    L16:
        u.W(new b(this, r11));
        if (r1 == false) goto L19;
        w1.v0(j.p(r11), new String[]{j.h(r11)});
        goto L19
    L5:
        if (r3 < r0) goto L8;
        r1 = false;
        goto L9
    }

    static /* synthetic */ void w(i r0, String r1, String r2, BasicGameInfo r3, GameDownloadInfo.DownloadType r4, int r5) {
        r0.I(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void x(i r0, BasicGameInfo r1) {
        r0.v0(r1);
    }

    static /* synthetic */ Map y(i r0) {
        return r0.a;
    }

    private void y0(String r10) {
        Iterator<Map.Entry<GameDownloadInfo.DownloadType, List<downloader.c>>> r0 = this.d.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        Map.Entry<GameDownloadInfo.DownloadType, List<downloader.c>> r1 = r0.next();
        if (r.f(r1.getValue()) == true) goto L4;
        Iterator<downloader.c> r5 = r1.getValue().iterator();
    L10:
        if (r5.hasNext() == false) goto L4;
        downloader.c r6 = r5.next();
        BasicGameInfo r7 = S(r6);
        if (p1.k(r7.gid, r10) == true) goto L10;
        com.yy.base.logger.m.l("GameDL", "pauseAllDownloadTask stop task: %s, type: %s", new Object[]{r7.gid, r1.getKey()});
        r6.a();
        goto L10
    L14:
        downloader.c r2 = this.b;
        if (r2 == null) goto L29;
        BasicGameInfo r3 = S(r2);
        if (p1.k(r3.gid, r10) == true) goto L30;
        com.yy.base.logger.m.l("GameDL", "pauseAllDownloadTask stop downloading task: %s", new Object[]{r3.gid});
        this.b.a();
        return;
    L30:
        return;
    }

    private void z(GameDownloadInfo.DownloadType r5, downloader.c r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        downloader.c r0 = R(r6);
        if (r0 == null) goto L7;
        com.yy.base.logger.m.l("GameDL", "addDownloader removeDownloader old: %s", new Object[]{T(r0)});
        C0(r0);
    L7:
        List<downloader.c> r1 = this.d.get(r5);
        if (r1 != null) goto L10;
        r1 = new CopyOnWriteArrayList();
        this.d.put(r5, r1);
    L10:
        r1.add(r6);
    }

    private void z0() {
        Iterator<Map.Entry<GameDownloadInfo.DownloadType, List<downloader.c>>> r0 = this.d.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L17;
        Map.Entry<GameDownloadInfo.DownloadType, List<downloader.c>> r1 = r0.next();
        if (r1.getKey() == GameDownloadInfo.DownloadType.no_pause) goto L4;
        if (r.f(r1.getValue()) == true) goto L4;
        Iterator<downloader.c> r2 = r1.getValue().iterator();
    L12:
        if (r2.hasNext() == false) goto L4;
        downloader.c r3 = r2.next();
        if (r3.d == 3) goto L12;
        r3.a();
        goto L12
    L17:
        if (this.b != null) goto L19;
        return;
    L19:
        if (W() == GameDownloadInfo.DownloadType.no_pause) goto L34;
        this.b.a();
        return;
    }

    public void B0() {
        List<downloader.c> r0 = this.d.remove(GameDownloadInfo.DownloadType.silent);
        if (com.yy.base.logger.m.o() == true) goto L6;
        com.yy.base.logger.m.l("GameDL", "cancelAutoDownload silent size: %s", new Object[]{Integer.valueOf(r.t(r0))});
    L6:
        if (r.f(r0) == true) goto L22;
        Iterator<downloader.c> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L16;
        downloader.c r2 = r1.next();
        if (W() != GameDownloadInfo.DownloadType.silent) goto L15;
        if (Q(this.b, r2) == false) goto L15;
        this.b = null;
    L15:
        r2.a();
        goto L9
    L16:
        r0.clear();
        return;
    }

    public void C(BasicGameInfo r7) {
        if (com.yy.base.logger.m.o() == true) goto L5;
        com.yy.base.logger.m.l("GameDL", "cancelDownload info: %s", new Object[]{r7});
    L5:
        if (r7 == null) goto L23;
        String r0 = r7.getModulerUrl();
        if (r7.patchInfo.isPatch == false) goto L9;
        r0 = Z(r7);
        r7.patchInfo.isPatch = false;
    L9:
        downloader.c r4 = downloader.b.u().s(r0);
        Object[] r1 = new Object[1];
        if (r4 == null) goto L12;
        String r5 = r4.h();
    L13:
        r1[0] = r5;
        com.yy.base.logger.m.l("GameDL", "cancelDownload is downloading task: %s", r1);
        L0(r7);
        Context r2 = com.yy.base.g.b;
        GameInfo r3 = (GameInfo) r7;
        if (r4 == null) goto L16;
        int r6 = r4.d;
    L17:
        com.yy.hiyo.game.framework.download.stat.a.b(r2, r3, r6);
        downloader.b.u().D(r0);
        G0(r0);
        r7.downloadInfo.downloadType = GameDownloadInfo.DownloadType.none;
        boolean r8 = GameVersion.a.N(r7, false);
        GameDownloadInfo r9 = r7.downloadInfo;
        if (r8 == false) goto L20;
        GameDownloadInfo.DownloadState r10 = GameDownloadInfo.DownloadState.download_finish;
    L21:
        r9.setState(r10);
        return;
    L20:
        r10 = GameDownloadInfo.DownloadState.download_not;
        goto L21
    L16:
        r6 = -1;
        goto L17
    L12:
        r5 = "";
        goto L13
    }

    public void H(BasicGameInfo r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (this.d.isEmpty() == false) goto L6;
        return;
    L6:
        String r0 = r9.getModulerUrl();
        Iterator<List<downloader.c>> r1 = this.d.values().iterator();
        downloader.c r2 = null;
        List<downloader.c> r3 = null;
    L8:
        if (r1.hasNext() == false) goto L34;
        List<downloader.c> r4 = r1.next();
        Iterator<downloader.c> r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L17;
        downloader.c r6 = r5.next();
        if (r6 == null) goto L11;
        if (p1.k(r6.h(), r0) == false) goto L11;
        r3 = r4;
        r2 = r6;
    L17:
        if (r2 == null) goto L8;
        if (r3 == null) goto L8;
        r3.remove(r2);
        GameDownloadInfo r10 = r9.downloadInfo;
        com.yy.base.logger.m.l("GameDL", "deleteDownloadAndRest ,match!!!,state:%s", new Object[]{r10.getState()});
        r10.setState(GameDownloadInfo.DownloadState.download_not);
        r10.setProgress(0);
        r10.setTotalBytes(0);
        return;
    }

    public void H0(String r5) {
        int r0 = this.c.size();
        Object[] r1 = new Object[5];
        r1[0] = r5;
        r1[1] = Integer.valueOf(r0);
        r1[2] = Integer.valueOf(r.t(this.d.get(GameDownloadInfo.DownloadType.silent)));
        r1[3] = Integer.valueOf(r.t(this.d.get(GameDownloadInfo.DownloadType.by_hand)));
        downloader.c r2 = this.b;
        if (r2 == null) goto L5;
        String r3 = r2.h();
    L6:
        r1[4] = r3;
        com.yy.base.logger.m.l("GameDL", "restartAllDownload business: %s, mCanDownload: %s, mSilentDownloaders.size: %s, mDownloaders.size: %s, mDownloadingTask: %s", r1);
        this.c.remove(r5);
        if (r0 > 0) goto L9;
        return;
    L9:
        if (B() == false) goto L13;
        r0();
        I0();
        return;
    L13:
        return;
    L5:
        r3 = "";
        goto L6
    }

    public boolean K(@NonNull BasicGameInfo r2) {
        return L(r2, GameDownloadInfo.DownloadType.by_hand);
    }

    public boolean L(@NonNull BasicGameInfo r2, GameDownloadInfo.DownloadType r3) {
        if (r3 != GameDownloadInfo.DownloadType.silent) goto L5;
        int r0 = 10;
    L7:
        return M(r2, r3, r0);
    L5:
        r0 = 100;
        goto L7
    }

    public boolean M(@NonNull BasicGameInfo r2, GameDownloadInfo.DownloadType r3, int r4) {
        return N(r2, r3, r4, false);
    }

    public boolean P(@NonNull BasicGameInfo r2, GameDownloadInfo.DownloadType r3, int r4) {
        return N(r2, r3, r4, true);
    }

    public boolean g0(String r2) {
        return GameVersion.a.M(r2);
    }

    public boolean i0(BasicGameInfo r2) {
        if (E(r2, true) == 0) goto L7;
        return false;
    L7:
        return true;
    }

    public void o0(boolean r4, boolean r5) {
        Object[] r0 = new Object[7];
        r0[0] = Boolean.valueOf(r4);
        r0[1] = Boolean.valueOf(r5);
        r0[2] = Integer.valueOf(this.c.size());
        r0[3] = W();
        r0[4] = Integer.valueOf(r.t(this.d.get(GameDownloadInfo.DownloadType.silent)));
        r0[5] = Integer.valueOf(r.t(this.d.get(GameDownloadInfo.DownloadType.by_hand)));
        downloader.c r1 = this.b;
        if (r1 == null) goto L5;
        String r2 = r1.h();
    L6:
        r0[6] = r2;
        com.yy.base.logger.m.l("GameDL", "onNetworkChanged oldValid: %s, newValid: %s, mCanDownload: %b, mDownloadingType: %d, mSilentDownloaders.size: %s, mDownloaders.size: %s, mDownloadingTask: %s", r0);
        if (B() == true) goto L9;
        return;
    L9:
        if (r4 != r5) goto L11;
        return;
    L11:
        if (r4 == false) goto L13;
        z0();
        return;
    L13:
        I0();
        return;
    L5:
        r2 = "";
        goto L6
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class)
    public void onState(com.yy.base.event.kvo.b r4) {
        if (r4.i() == false) goto L5;
        return;
    L5:
        GameDownloadInfo r0 = (GameDownloadInfo) r4.t();
        com.yy.base.logger.m.o();
        BasicGameInfo r1 = V();
        if (r4.p() == GameDownloadInfo.DownloadState.downloading) goto L10;
        if (r4.p() == GameDownloadInfo.DownloadState.download_start) goto L10;
        return;
    L10:
        if (r4.o() != GameDownloadInfo.DownloadState.download_pause) goto L14;
        C(r1);
        return;
    }

    public void w0(String r2) {
        x0(r2, "");
    }

    public void x0(String r4, String r5) {
        Object[] r0 = new Object[7];
        r0[0] = r4;
        r0[1] = r5;
        r0[2] = Integer.valueOf(this.c.size());
        r0[3] = Integer.valueOf(r.t(this.d.get(GameDownloadInfo.DownloadType.silent)));
        r0[4] = Integer.valueOf(r.t(this.d.get(GameDownloadInfo.DownloadType.by_hand)));
        r0[5] = W();
        downloader.c r1 = this.b;
        if (r1 == null) goto L5;
        String r2 = r1.h();
    L6:
        r0[6] = r2;
        com.yy.base.logger.m.l("GameDL", "pauseAllDownload business: %s, gid: %s, mCanDownload: %s,mSilentDownloaders.size: %s, mDownloaders.size: %s, mDownloadingType: %s, mDownloadingTask: %s", r0);
        if (r.e(r5) == true) goto L10;
        y0(r5);
    L10:
        if (B() == true) goto L12;
    L15:
        this.c.add(r4);
        return;
    L12:
        if (r.e(r5) == true) goto L14;
        z0();
    L14:
        q0();
        goto L15
    L5:
        r2 = "";
        goto L6
    }
}
