package com.yy.hiyo.channel.plugins.party3d.ktv;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.g1;
import com.yy.hiyo.channel.base.bean.v1;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.ktvtool.base.bean.PopularProgress;
import com.yy.hiyo.mvp.base.h;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class KTV3dGamePresenter extends IKTV3dGamePresenter {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;
    private boolean i;

    @NotNull
    private final v1 j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public KTV3dGamePresenter() {
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.j = new v1();
    }

    private final com.yy.hiyo.ktvtool.base.service.b nf() {
        com.yy.hiyo.ktvtool.base.service.b r0 = ((KTV3dPresenter) getPresenter(KTV3dPresenter.class)).kf();
        pf(r0);
        return r0;
    }

    private final void pf(com.yy.hiyo.ktvtool.base.service.b r3) {
        if (this.i == true) goto L7;
        if (r3 == null) goto L8;
        this.h.d(r3.a());
        this.h.d(r3.e().getData().getPopularProgress());
        this.i = true;
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        nf();
    }

    @Override // com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter
    @NotNull
    public v1 jf() {
        com.yy.hiyo.ktvtool.base.service.b r0 = nf();
        if (r0 == null) goto L5;
        KTVRoomSongInfo r1 = r0.a();
    L6:
        v1 r2 = new v1();
        if (r1 != null) goto L9;
    L17:
        m.l("KTV3dGamePresenter", "getCurSingerInfo: " + r2, new Object[0]);
        return r2;
    L9:
        if (r1.getUid() <= 0) goto L17;
        r2.d(r1.getUid());
        int r3 = r1.getStatus();
        int r4 = 2;
        if (r3 == 0) goto L15;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L15;
        r4 = 0;
    L16:
        r2.c(r4);
    L15:
        r4 = 1;
        goto L16
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter
    @NotNull
    public g1 kf() {
        g1 r0 = new g1();
        com.yy.hiyo.ktvtool.base.service.b r1 = nf();
        if (r1 == null) goto L7;
        KTVRoomSongInfo r2 = r1.a();
        if (r2.getUid() <= 0) goto L7;
        r0.b(r2.getUid());
        r0.a(r1.e().getData().getPopularProgress().getCurLevel());
    L7:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter
    public boolean lf() {
        boolean r0 = getChannel().R2().yf().isKtv3D();
        m.l("KTV3dGamePresenter", "isKTVOpen: " + r0, new Object[0]);
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter
    public void mf() {
        m.l("KTV3dGamePresenter", "openChoosePanel", new Object[0]);
        com.yy.hiyo.ktvtool.base.service.b r0 = nf();
        if (r0 == null) goto L5;
        r0.b();
    L5:
        com.yy.hiyo.ktvtool.base.report.a.a.h(e(), cf());
    }

    @Override // com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter
    public boolean o3() {
        com.yy.hiyo.ktvtool.base.service.b r0 = nf();
        if (r0 == null) goto L9;
        KTVRoomSongInfo r1 = r0.a();
        if (r1 == null) goto L9;
        if (r1.getStatus() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h.a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "kvo_cur_level", sourceClass = PopularProgress.class)
    public final void onLevelChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n(0);
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(0)");
        int r5 = ((Number) r4).intValue();
        com.yy.hiyo.ktvtool.base.service.b r0 = nf();
        if (r0 == null) goto L7;
        KTVRoomSongInfo r1 = r0.a();
        if (r1 == null) goto L7;
        long r2 = r1.getUid();
    L8:
        rf(r2, r5);
        return;
    L7:
        r2 = 0;
        goto L8
    }

    @KvoMethodAnnotation(name = "uid", sourceClass = KTVRoomSongInfo.class)
    public final void onSingerChange(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        Object r6 = r5.n(0L);
        Intrinsics.checkNotNullExpressionValue(r6, "event.caseNewValue(0L)");
        long r0 = ((Number) r6).longValue();
        m.l("KTV3dGamePresenter", "onSingerChange uid = " + r0, new Object[0]);
        this.j.d(r0);
    }

    @KvoMethodAnnotation(name = "status", sourceClass = KTVRoomSongInfo.class)
    public final void onSongStatusChanged(@NotNull com.yy.base.event.kvo.b r11) {
        Intrinsics.checkNotNullParameter(r11, "event");
        Integer r0 = (Integer) r11.p();
        Integer r1 = (Integer) r11.o();
        com.yy.base.event.kvo.e r12 = r11.t();
        Intrinsics.checkNotNullExpressionValue(r12, "event.source<KTVRoomSongInfo>()");
        KTVRoomSongInfo r13 = (KTVRoomSongInfo) r12;
        m.l("KTV3dGamePresenter", "onSongStatusChanged old value: %s,new value: %s, uid: %s", new Object[]{r0, r1, Long.valueOf(r13.getUid())});
        if (Intrinsics.c(r0, r1) == true) goto L77;
        if (r1 != null) goto L7;
    L8:
        if (r1 != null) goto L11;
    L13:
        if (r1 != null) goto L16;
    L20:
        if (r0 != null) goto L23;
    L24:
        if (r0 != null) goto L27;
    L28:
        if (r0 != null) goto L31;
        return;
    L31:
        if (r0.intValue() == 1) goto L33;
        return;
    L33:
        if (r1 != null) goto L36;
    L37:
        if (r1 != null) goto L40;
        return;
    L40:
        if (r1.intValue() != 3) goto L81;
    L41:
        if (r1 != null) goto L44;
    L49:
        if (r1 != null) goto L52;
        return;
    L52:
        if (r1.intValue() != 3) goto L84;
        com.yy.hiyo.ktvtool.base.service.b r2 = nf();
        Long r3 = null;
        if (r2 == null) goto L58;
        List<KTVRoomSongInfo> r4 = r2.c();
        if (r4 == null) goto L58;
        KTVRoomSongInfo r5 = (KTVRoomSongInfo) r.j0(r4);
    L59:
        Object[] r6 = new Object[4];
        r6[0] = r13.getSongId();
        if (r5 == null) goto L62;
        String r8 = r5.getSongId();
    L63:
        r6[1] = r8;
        r6[2] = Long.valueOf(r13.getUid());
        if (r5 == null) goto L66;
        r3 = Long.valueOf(r5.getUid());
    L66:
        r6[3] = r3;
        m.l("KTV3dGamePresenter", "curSongId: %s, next songId: %s, curUid: %s, nextUid: %s", r6);
        if (r5 == null) goto L71;
        if (r5.getUid() != r13.getUid()) goto L71;
        return;
    L71:
        if (this.j.a() == 0) goto L86;
        this.j.c(0);
        long r7 = r13.getUid();
    L48:
        qf(r7);
        return;
    L86:
        return;
    L62:
        r8 = null;
    L58:
        r5 = null;
        goto L59
    L84:
        return;
    L44:
        if (r1.intValue() != (-1)) goto L49;
        if (this.j.a() == 0) goto L82;
        this.j.c(0);
        r7 = this.j.b();
        goto L48
    L82:
        return;
    L81:
        return;
    L36:
        if (r1.intValue() == (-1)) goto L41;
    L27:
        if (r0.intValue() == 2) goto L33;
    L23:
        if (r0.intValue() == 0) goto L33;
    L16:
        if (r1.intValue() != 1) goto L20;
        if (this.j.a() == 2) goto L78;
        this.j.c(2);
        tf(this.j.b());
        return;
    L78:
        return;
    L11:
        if (r1.intValue() != 2) goto L13;
    L74:
        if (this.j.a() == 1) goto L87;
        this.j.c(1);
        sf(this.j.b());
        return;
    L87:
        return;
    L7:
        if (r1.intValue() == 0) goto L74;
    }

    public void qf(long r4) {
        m.l("KTV3dGamePresenter", "notifyEnd uid: " + r4, new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.KtvSingerEndNotify, new f(r4));
    }

    public void rf(long r4, int r6) {
        m.l("KTV3dGamePresenter", "notifyPopularLvChange uid: " + r4 + ", lv: " + r6, new Object[0]);
        IGamePlayPresenter r0 = (IGamePlayPresenter) getPresenter(IGamePlayPresenter.class);
        AppNotifyGameDefine r1 = AppNotifyGameDefine.KtvPopularLvChangeNotify;
        g1 r2 = new g1();
        r2.b(r4);
        r2.a(r6);
        Unit r5 = Unit.a;
        r0.hd(r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter
    public void setVisible(boolean r4) {
        m.l("KTV3dGamePresenter", "setVisible: " + r4, new Object[0]);
        ((KTV3dPresenter) getPresenter(KTV3dPresenter.class)).setVisible(r4);
    }

    public void sf(long r4) {
        m.l("KTV3dGamePresenter", "notifyReady uid: " + r4, new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.KtvSingerReadyNotify, new f(r4));
    }

    public void tf(long r4) {
        m.l("KTV3dGamePresenter", "notifySinging uid: " + r4, new Object[0]);
        ((IGamePlayPresenter) getPresenter(IGamePlayPresenter.class)).hd(AppNotifyGameDefine.KtvSingerSingingNotify, new f(r4));
    }
}
