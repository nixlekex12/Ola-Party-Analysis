package com.yy.hiyo.channel.plugins.party3d.spacesound;

import com.duowan.hiyo.virtualscene.base.d;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.fd;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.SoundSpaceBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.mvp.base.h;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class SpaceSoundPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a n = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;
    private boolean i;
    private boolean j;

    @Nullable
    private Boolean k;

    @NotNull
    private final b l;

    @NotNull
    private final j1 m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ SpaceSoundPresenter a;

        b(SpaceSoundPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r2, @NotNull ChannelPluginData r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            this.a.uf(null);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Intrinsics.checkNotNullParameter(r4, "beforePlugin");
            this.a.uf(null);
        }
    }

    static {
        n = new a(null);
    }

    public SpaceSoundPresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.l = new b(this);
        this.m = new com.yy.hiyo.channel.plugins.party3d.spacesound.a(this);
    }

    public static /* synthetic */ void jf(SpaceSoundPresenter r0, List r1) {
        tf(r0, r1);
    }

    private final void kf() {
        m.l("SpaceSoundPresenter", "bindObserver", new Object[0]);
        this.h.d(getChannel().M2().a());
    }

    private final void lf() {
        m.l("SpaceSoundPresenter", "closeSpaceSound", new Object[0]);
        com.yy.mediaservice.room.a r1 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r1 == null) goto L5;
        r1.c(false);
    L5:
        qf(false);
    }

    private final void mf(boolean r4) {
        m.l("SpaceSoundPresenter", "enableBlueToothHQAudio: enable:" + r4, new Object[0]);
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("EnableBlueToothHQAudio", r4);
        com.yy.mediaservice.room.a r5 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r5 == null) goto L6;
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.toString()");
        r5.setParameters(r1);
        return;
    }

    private final void pf() {
        if (isDestroyed() == false) goto L6;
        return;
    L6:
        if (getChannel().T2().W8() == false) goto L8;
        this.i = true;
        rf();
    L8:
        sf();
    }

    private final void qf(boolean r3) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        EnableSpaceSoundBean r0 = new EnableSpaceSoundBean();
        r0.setOpen(r3);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.EnableSpaceSoundNotify, r0);
    }

    private final void rf() {
        m.l("SpaceSoundPresenter", "openSpaceSound", new Object[0]);
        com.yy.mediaservice.room.a r1 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r1 == null) goto L5;
        r1.c(true);
    L5:
        float r2 = fd.b.g(cf());
        com.yy.mediaservice.room.a r0 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r0 == null) goto L8;
        r0.d(r2);
    L8:
        qf(true);
    }

    private final void sf() {
        m.l("SpaceSoundPresenter", "registerSeatChange", new Object[0]);
        getChannel().T2().o2(this.m);
    }

    private static final void tf(SpaceSoundPresenter r4, List r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.l("SpaceSoundPresenter", "seat update", new Object[0]);
        if (r4.getChannel().T2().W8() == false) goto L17;
        if (r4.i == true) goto L7;
        r4.rf();
    L7:
        r4.i = true;
        if (e0.f(r4.getChannel().T2().H(com.yy.appbase.account.b.n())) == false) goto L14;
        if (r4.j == true) goto L12;
        r4.mf(false);
    L12:
        r4.j = true;
        return;
    L14:
        if (r4.j == false) goto L20;
        r4.mf(true);
    L20:
        r4.j = false;
        return;
    L17:
        if (r4.i == false) goto L19;
        r4.lf();
    L19:
        r4.i = false;
        goto L20
    }

    private final void vf() {
        m.l("SpaceSoundPresenter", "unBindObserver", new Object[0]);
        this.h.a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        if (nf() == false) goto L7;
        m.l("SpaceSoundPresenter", "SoundSpaceEnable true", new Object[0]);
        kf();
        return;
    L7:
        m.l("SpaceSoundPresenter", "SoundSpaceEnable false", new Object[0]);
        lf();
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L9;
        m.l("SpaceSoundPresenter", "handleLoadCompleted", new Object[0]);
        if (nf() == false) goto L7;
        pf();
        return;
    L7:
        lf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(this.l);
    }

    public final boolean nf() {
        Boolean r0 = this.k;
        if (r0 == null) goto L6;
    L4:
        Intrinsics.e(r0);
        return r0.booleanValue();
    L6:
        r0 = Boolean.valueOf(((d) ServiceManagerProxy.getService(d.class)).zv(cf()));
        this.k = r0;
        goto L4
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().T2().Q6(this.m);
        getChannel().R2().k1(this.l);
        if (nf() == false) goto L5;
        qf(false);
    L5:
        vf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public final void uf(@Nullable Boolean r1) {
        this.k = r1;
    }

    public final void wf(@NotNull List<SoundSpaceBean> r6) {
        Intrinsics.checkNotNullParameter(r6, "list");
        if (nf() == false) goto L10;
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L16;
        SoundSpaceBean r0 = (SoundSpaceBean) r7.next();
        com.yy.mediaservice.room.a r1 = ((com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class)).Ji();
        if (r1 == null) goto L6;
        r1.b(r0.getUid(), r0.getLocation(), r0.getForward());
        goto L6
    L16:
        return;
    }
}
