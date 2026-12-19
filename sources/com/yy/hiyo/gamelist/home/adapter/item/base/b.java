package com.yy.hiyo.gamelist.home.adapter.item.base;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.weight.YYPlaceHolderView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private static final a m = null;

    @NotNull
    private final YYPlaceHolderView a;
    private final boolean b;
    private final boolean c;

    @Nullable
    private GameDownloadingView d;

    @Nullable
    private GameInfo e;
    private int f;
    private int g;

    @NotNull
    private e h;
    private int i;

    @Nullable
    private String j;
    private float k;

    @Nullable
    private d l;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.base.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC1878b implements Runnable {
        final /* synthetic */ b a;
        final /* synthetic */ GameInfo b;

        public RunnableC1878b(b r1, GameInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.c(this.a, this.b);
            if (b.b(this.a) == null) goto L10;
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L11;
            i r1 = (i) r0.U(i.class);
            if (r1 == null) goto L12;
            r1.removeGameInfoListener(b.b(this.a));
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    static {
        m = new a(null);
    }

    public b(@NotNull YYPlaceHolderView r2, boolean r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "placeholder");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = CommonExtensionsKt.d(50).intValue();
        this.h = new e(true, true, true, true);
        this.i = 10;
    }

    public /* synthetic */ b(YYPlaceHolderView r2, boolean r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = false;
    L8:
        this(r2, r3, r4);
    }

    public static /* synthetic */ void a(b r0, String r1, i r2) {
        f(r0, r1, r2);
    }

    public static final /* synthetic */ d b(b r0) {
        return r0.l;
    }

    public static final /* synthetic */ void c(b r0, GameInfo r1) {
        r0.o(r1);
    }

    private final void e(final String r4) {
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        i r2 = (i) r1.U(i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByGid(r4);
    L8:
        if (r3 != null) goto L12;
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L14;
        r5.d(i.class, new com.yy.hiyo.gamelist.home.adapter.item.base.a(this, r4));
        return;
    L14:
        return;
    L12:
        o(r3);
        return;
    L7:
        r3 = null;
        goto L8
    }

    private static final void f(b r2, String r3, i r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$gid");
        d r0 = new d();
        r2.l = r0;
        Intrinsics.e(r0);
        r0.a(r3, new WeakReference(r2));
        r4.addGameInfoListener(r2.l, true);
    }

    private final void g() {
        if (this.d == null) goto L5;
        return;
    L5:
        if (this.a.getParent() == null) goto L15;
        GameDownloadingView r0 = new GameDownloadingView(this.a.getContext());
        this.a.c(r0);
        r0.setBorderRadius(this.i);
        r0.setType(2);
        r0.setNeedStrongLight(true);
        r0.setProgressBarWidth(this.f);
        r0.setDefaultProgressBarWidth(this.f);
        r0.setDefaultLightWidth(CommonExtensionsKt.d(Float.valueOf(195.0f)).intValue());
        r0.setSimpleProgressSize(this.b);
        r0.setProgressOnly(this.c);
        r0.setProgressTips(this.j);
        float r1 = this.k;
        if (r1 <= 0.0f) goto L9;
        r0.setProgressTextSize(r1);
    L9:
        int r2 = this.g;
        if (r2 <= 0) goto L12;
        r0.setProgressBarHeight(r2);
    L12:
        this.d = r0;
        return;
    }

    private final void o(GameInfo r2) {
        if (this.d != null) goto L12;
        GameInfo r0 = this.e;
        if (r2 != null) goto L7;
        if (r0 == null) goto L11;
        com.yy.base.event.kvo.a.e(r0.downloadInfo, this);
    L11:
        this.e = r2;
        return;
    L7:
        if (Intrinsics.c(r2, r0) == true) goto L19;
        this.e = r2;
        com.yy.base.event.kvo.a.c(r2.downloadInfo, this);
        return;
    L19:
        return;
    L12:
        GameInfo r1 = this.e;
        if (r1 == null) goto L15;
        com.yy.base.event.kvo.a.e(r1.downloadInfo, this);
    L15:
        GameDownloadingView r3 = this.d;
        if (r3 == null) goto L18;
        r3.setGameInfo(r2);
    L18:
        r2 = null;
        goto L11
    }

    private final void s() {
        GameDownloadingView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setMarkBackground(-1291845632);
        r0.setGameInfo(this.e);
        r0.setRadius(this.h.c(), this.h.d(), this.h.a(), this.h.b());
        return;
    }

    public final void d(int r2, long r3) {
        g();
        GameDownloadingView r0 = this.d;
        if (r0 == null) goto L6;
        r0.checkStartHighLight(r2, r3);
        return;
    }

    public final void h(@NotNull String r3, @Nullable GameInfoSource r4, @Nullable List<GameInfo> r5) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        GameInfo r6 = null;
        Object r7 = null;
        if (r5 == null) goto L11;
        Iterator<T> r8 = r5.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        Object r0 = r8.next();
        if (Intrinsics.c(((GameInfo) r0).gid, r3) == false) goto L6;
        r7 = r0;
    L10:
        r6 = (GameInfo) r7;
    L11:
        if (r6 == null) goto L17;
        u.X(new RunnableC1878b(this, r6), 0);
        return;
    }

    public final void i(@NotNull AGameItemData r2) {
        Intrinsics.checkNotNullParameter(r2, "itemData");
        j(r2.getGid());
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        GameInfo r0 = this.e;
        if (r0 == null) goto L5;
        String r1 = r0.gid;
    L7:
        if (Intrinsics.c(r1, r2) == true) goto L9;
        e(r2);
        return;
    L9:
        o(this.e);
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void k(int r1) {
        this.i = r1;
    }

    public final void l(boolean r2, boolean r3, boolean r4, boolean r5) {
        this.h = new e(r2, r3, r4, r5);
        GameDownloadingView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setRadius(r2, r3, r4, r5);
        return;
    }

    public final void m(@Nullable String r2) {
        this.j = r2;
        if (CommonExtensionsKt.k(r2) == false) goto L16;
        GameInfo r0 = this.e;
        if (r0 == null) goto L9;
        GameDownloadInfo r1 = r0.downloadInfo;
        if (r1 == null) goto L9;
        Boolean r3 = Boolean.valueOf(r1.isDownloading());
    L11:
        if (com.yy.appbase.extension.a.a(r3) == false) goto L17;
        GameDownloadingView r4 = this.d;
        if (r4 == null) goto L18;
        r4.setProgressTips(r2);
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r3 = null;
        goto L11
    }

    public final void n(@NotNull GameDownloadingView.IDownloadViewListener r2) {
        Intrinsics.checkNotNullParameter(r2, "stateListener");
        g();
        GameDownloadingView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setDownloadViewListener(r2);
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onGameStateChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        GameDownloadInfo.DownloadState r0 = (GameDownloadInfo.DownloadState) r3.o();
        GameDownloadInfo.DownloadState r1 = (GameDownloadInfo.DownloadState) r3.p();
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source<GameDownloadInfo>()");
        GameDownloadInfo r5 = (GameDownloadInfo) r4;
        if (r0 != GameDownloadInfo.DownloadState.download_finish) goto L5;
        return;
    L5:
        if (r0 != GameDownloadInfo.DownloadState.download_not) goto L7;
        return;
    L7:
        if (r0 != GameDownloadInfo.DownloadState.download_fail) goto L9;
        return;
    L9:
        if (r5.downloadType != GameDownloadInfo.DownloadType.by_hand) goto L15;
        g();
        s();
        return;
    }

    public final void p(int r1) {
        this.f = r1;
    }

    public final void q() {
        GameDownloadingView r0 = this.d;
        if (r0 == null) goto L6;
        r0.canStartAnimation();
        return;
    }

    public final void r() {
        GameDownloadingView r0 = this.d;
        if (r0 == null) goto L6;
        r0.stopAllAnimation();
        return;
    }
}
