package com.yy.hiyo.game.framework;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hago.gamesdk.cache.GameZipProcessor;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ComDepGameManagerPresenter {

    @NotNull
    private final GameInfo a;

    @NotNull
    private final Context b;

    @NotNull
    private final String c;

    @NotNull
    private final r<Integer> d;

    @NotNull
    private final Map<String, t<Integer>> e;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private final List<String> g;

    @NotNull
    private final ConcurrentHashMap<String, String> h;

    public static final class a implements com.yy.hago.gamesdk.interfaces.a<String> {
        final /* synthetic */ ComDepGameManagerPresenter a;
        final /* synthetic */ GameInfo b;

        a(ComDepGameManagerPresenter r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            this.a.j().add(r4);
            m.d(this.a.l(), "unzip success " + r4, new Object[0]);
            ConcurrentHashMap<String, String> r0 = this.a.k();
            String r1 = this.b.gid;
            Intrinsics.checkNotNullExpressionValue(r1, "gInfo.gid");
            r0.put(r1, r4);
            t r5 = (t) ComDepGameManagerPresenter.c(this.a).get(this.b.gid);
            if (r5 == null) goto L6;
            r5.n(4);
            return;
        }

        @Override // com.yy.hago.gamesdk.interfaces.a
        public void onError(int r1, @Nullable String r2) {
            t r3 = (t) ComDepGameManagerPresenter.c(this.a).get(this.b.gid);
            if (r3 == null) goto L6;
            r3.n(5);
            return;
        }

        @Override // com.yy.hago.gamesdk.interfaces.a
        public /* bridge */ /* synthetic */ void onSuccess(String r1) {
            a(r1);
        }
    }

    public ComDepGameManagerPresenter(@NotNull GameInfo r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        Intrinsics.checkNotNullParameter(r3, "mContext");
        this.a = r2;
        this.b = r3;
        this.c = "ComDepGameDownloadPresenter";
        this.d = new r();
        this.e = new LinkedHashMap();
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = new ArrayList();
        this.h = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(Function1 r0, Object r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ boolean b(ComDepGameManagerPresenter r0) {
        return r0.e();
    }

    public static final /* synthetic */ Map c(ComDepGameManagerPresenter r0) {
        return r0.e;
    }

    public static final /* synthetic */ void d(ComDepGameManagerPresenter r0, GameInfo r1) {
        r0.n(r1);
    }

    private final boolean e() {
        Iterator<Map.Entry<String, t<Integer>>> r0 = this.e.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        Integer r1 = r0.next().getValue().f();
        if (r1 == null) goto L10;
        if (r1.intValue() == 4) goto L4;
        return false;
    L10:
        return false;
    L12:
        return true;
    }

    private static final void g(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final boolean h(GameInfo r2) {
        return ((IGameService) ServiceManagerProxy.getService(IGameService.class)).ak(r2);
    }

    private final boolean i(GameInfo r5) {
        IGameService r0 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        kotlin.collections.r.l0(this.e.keySet(), r5.gid);
        this.f.e(r5.gid, r5.downloadInfo);
        return r0.Wf(r5, GameDownloadInfo.DownloadType.no_pause);
    }

    private final void n(GameInfo r8) {
        GameZipProcessor r0 = new GameZipProcessor();
        String r2 = com.yy.hiyo.game.framework.download.j.h(r8);
        GameVersion r1 = GameVersion.a;
        String r3 = r8.gid;
        Intrinsics.checkNotNullExpressionValue(r3, "gInfo.gid");
        if (TextUtils.isEmpty(r1.H(r3)) == false) goto L5;
        String r4 = r8.getModulerVer();
        Intrinsics.checkNotNullExpressionValue(r4, "gInfo.modulerVer");
    L6:
        boolean r6 = r8.isUnityGame();
        a r5 = new a(this, r8);
        Context r7 = this.b;
        Intrinsics.checkNotNullExpressionValue(r2, "zipPath");
        String r9 = r8.getGid();
        Intrinsics.checkNotNullExpressionValue(r9, "gInfo.getGid()");
        r0.s(r7, r2, r9, p1.V(r4), r5, r6);
        return;
    L5:
        String r10 = r8.gid;
        Intrinsics.checkNotNullExpressionValue(r10, "gInfo.gid");
        r4 = r1.H(r10);
        goto L6
    }

    public final void f() {
        m.l(this.c, "checkComDepGameDownload " + this.a.getComDependGids(), new Object[0]);
        List<String> r0 = this.a.getComDependGids();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L23;
        Iterator<String> r2 = this.a.getComDependGids().iterator();
    L12:
        if (r2.hasNext() == false) goto L34;
        String r3 = r2.next();
        final GameInfo r4 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByIdWithTypeOrAll(r3, GameInfoSource.THREE_D);
        if (r4 == null) goto L15;
        t<Integer> r5 = new t();
        Map<String, t<Integer>> r6 = this.e;
        Intrinsics.checkNotNullExpressionValue(r3, "comDenpenGid");
        r6.put(r3, r5);
        r<Integer> r7 = this.d;
        final Function1<Integer, Unit> r8 = new ComDepGameManagerPresenter$checkComDepGameDownload$1(this, r4);
        r7.r(r5, new d(r8));
        if (h(r4) == true) goto L19;
        m.l(this.c, "start download com:" + r4.gid, new Object[0]);
        i(r4);
        goto L12
    L19:
        t<Integer> r9 = this.e.get(r4.gid);
        if (r9 == null) goto L12;
        r9.n(2);
        goto L12
    L15:
        m.d(this.c, "checkComDepGameDownload isFinishAll" + r3 + " gameInfo null", new Object[0]);
        this.d.q(3);
        return;
    L34:
        return;
    L23:
        this.d.q(4);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @NotNull
    public final List<String> j() {
        return this.g;
    }

    @NotNull
    public final ConcurrentHashMap<String, String> k() {
        return this.h;
    }

    @NotNull
    public final String l() {
        return this.c;
    }

    @NotNull
    public final r<Integer> m() {
        return this.d;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onDownloadStateChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r5 = (GameDownloadInfo) r4;
        if (r5.getState() != GameDownloadInfo.DownloadState.download_finish) goto L10;
        t<Integer> r6 = this.e.get(r5.gameId);
        if (r6 == null) goto L31;
        int r0 = 2;
    L8:
        r6.q(Integer.valueOf(r0));
        return;
    L31:
        return;
    L10:
        if (r5.getState() != GameDownloadInfo.DownloadState.download_fail) goto L16;
        r6 = this.e.get(r5.gameId);
        if (r6 == null) goto L32;
        r0 = 3;
        goto L8
    L32:
        return;
    L16:
        if (r5.getState() != GameDownloadInfo.DownloadState.download_not) goto L22;
        r6 = this.e.get(r5.gameId);
        if (r6 == null) goto L33;
        r0 = 0;
        goto L8
    L33:
        return;
    L22:
        if (r5.getState() != GameDownloadInfo.DownloadState.download_start) goto L24;
    L25:
        r6 = this.e.get(r5.gameId);
        if (r6 == null) goto L34;
        r0 = 1;
        goto L8
    L34:
        return;
    L24:
        if (r5.getState() == GameDownloadInfo.DownloadState.downloading) goto L25;
    }
}
