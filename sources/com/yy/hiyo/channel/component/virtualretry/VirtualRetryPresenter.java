package com.yy.hiyo.channel.component.virtualretry;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.c7;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VirtualRetryPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    public static final a n = null;

    @Nullable
    private Boolean h;

    @NotNull
    private String i;

    @Nullable
    private d j;

    @Nullable
    private com.yy.hiyo.channel.component.virtualretry.a k;

    @NotNull
    private final b l;

    @NotNull
    private final Runnable m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.component.virtualretry.a {
        final /* synthetic */ VirtualRetryPresenter a;

        b(VirtualRetryPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.virtualretry.a
        public void a() {
            com.yy.hiyo.channel.component.virtualretry.a r0 = VirtualRetryPresenter.kf(this.a);
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    static {
        n = new a(null);
    }

    public VirtualRetryPresenter() {
        this.i = "hide";
        this.l = new b(this);
        this.m = new com.yy.hiyo.channel.component.virtualretry.b(this);
    }

    public static /* synthetic */ void jf(VirtualRetryPresenter r0) {
        sf(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.virtualretry.a kf(VirtualRetryPresenter r0) {
        return r0.k;
    }

    private final void lf(boolean r4) {
        m.l("VirtualRetryPresenter", "bindGame bind:" + r4, new Object[0]);
        GameInfo r0 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        if (r0 == null) goto L8;
        GameDownloadInfo r2 = r0.downloadInfo;
        Intrinsics.checkNotNullExpressionValue(r2, "gameInfo.downloadInfo");
        if (r4 == false) goto L7;
        mf(r2);
        goto L8
    L7:
        uf(r2);
    L8:
        if (r0 == null) goto L20;
        List<String> r1 = r0.getComDependGids();
        if (r1 == null) goto L29;
        Iterator<T> r3 = r1.iterator();
    L13:
        if (r3.hasNext() == false) goto L30;
        GameInfo r5 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid((String) r3.next());
        if (r5 == null) goto L13;
        GameDownloadInfo r6 = r5.downloadInfo;
        Intrinsics.checkNotNullExpressionValue(r6, "comGameInfo.downloadInfo");
        if (r4 == true) goto L18;
        uf(r6);
        goto L13
    L18:
        mf(r6);
        goto L13
    L30:
        return;
    L29:
        return;
    }

    private final void mf(GameDownloadInfo r2) {
        com.yy.base.event.kvo.a.a(r2, this, "onGameStatusUpdate");
    }

    private final boolean nf() {
        Boolean r1 = this.h;
        if (r1 == null) goto L6;
        Intrinsics.e(r1);
        return r1.booleanValue();
    L6:
        GameInfo r2 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        if (r2 != null) goto L10;
        return true;
    L10:
        this.h = Boolean.FALSE;
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r2) == true) goto L13;
        m.l("VirtualRetryPresenter", "need download " + r2.gid, new Object[0]);
        this.h = Boolean.TRUE;
    L13:
        List<String> r3 = r2.getComDependGids();
        if (r3 == null) goto L23;
        Iterator<T> r4 = r3.iterator();
    L17:
        if (r4.hasNext() == false) goto L23;
        GameInfo r5 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid((String) r4.next());
        if (r5 == null) goto L17;
        if (((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r5) == true) goto L17;
        m.l("VirtualRetryPresenter", "need download " + r5.gid, new Object[0]);
        this.h = Boolean.TRUE;
    L23:
        Boolean r0 = this.h;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    private static final void sf(VirtualRetryPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("VirtualRetryPresenter", "showRetryRunnable", new Object[0]);
        r3.tf(true);
    }

    private final void uf(GameDownloadInfo r2) {
        com.yy.base.event.kvo.a.h(r2, this, "onGameStatusUpdate");
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        u.Z(this.m);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.j = null;
        this.k = null;
        u.Z(this.m);
        lf(false);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onGameStatusUpdate(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        com.yy.base.event.kvo.e r6 = r5.t();
        Intrinsics.checkNotNullExpressionValue(r6, "event.source<GameDownloadInfo>()");
        if (((GameDownloadInfo) r6).getState() != GameDownloadInfo.DownloadState.download_finish) goto L8;
        this.h = null;
        if (nf() == true) goto L9;
        u.Z(this.m);
        u.X(this.m, c7.b.a() * ((long) 1000));
        return;
    L9:
        return;
    }

    public final void pf() {
        m.l("VirtualRetryPresenter", "removeRetryTask", new Object[0]);
        u.Z(this.m);
    }

    public final void qf() {
        m.l("VirtualRetryPresenter", "saveStatus", new Object[0]);
        this.h = null;
        if (nf() == false) goto L5;
        this.i = "downloading";
        lf(true);
        return;
    L5:
        this.i = "loading";
        lf(false);
        u.Z(this.m);
        u.X(this.m, c7.b.a() * ((long) 1000));
    }

    public final void rf(@NotNull com.yy.hiyo.channel.component.virtualretry.a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.k = r2;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        d r0 = new d(r1, this.l);
        this.j = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        d r5 = this.j;
        if (r5 == null) goto L9;
        r5.t3("hide", null);
        return;
    }

    public final void tf(boolean r5) {
        boolean r0 = getChannel().M2().a().getLoadGameCompleted();
        if (r0 == false) goto L5;
        u.Z(this.m);
    L5:
        m.l("VirtualRetryPresenter", "showRetryView visible:" + r5 + " completed:" + r0, new Object[0]);
        String r1 = null;
        if (r5 == false) goto L14;
        if (r0 == true) goto L14;
        GameInfo r6 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        d r2 = this.j;
        if (r2 == null) goto L18;
        String r3 = this.i;
        if (r6 == null) goto L13;
        r1 = r6.getBgPicUrl();
    L13:
        r2.t3(r3, r1);
        return;
    L18:
        return;
    L14:
        d r7 = this.j;
        if (r7 == null) goto L20;
        r7.t3("hide", null);
        return;
    }
}
