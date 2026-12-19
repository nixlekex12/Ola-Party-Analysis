package com.yy.hiyo.ktvtool.model.extra;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomData;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.ktvtool.base.common.KTVBaseModel;
import com.yy.hiyo.ktvtool.base.common.f;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class KTVExtHandler extends KTVBaseModel {
    private com.yy.hiyo.channel.cbase.module.ktv.room.a<KTVRoomSongInfo> mAddSongNotify;
    private com.yy.hiyo.channel.cbase.module.ktv.room.a<List<com.yy.hiyo.channel.cbase.module.ktv.bean.b>> mDeleteSongNotify;
    private com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> mSetTopSongNotify;
    private com.yy.hiyo.channel.cbase.module.ktv.room.a<com.yy.hiyo.channel.cbase.module.ktv.bean.b> mTerminateSongNotify;

    public KTVExtHandler(com.yy.hiyo.ktvtool.base.common.d r1) {
        super(r1);
        this.mAddSongNotify = new a(this);
        this.mDeleteSongNotify = new b(this);
        this.mTerminateSongNotify = new c(this);
        this.mSetTopSongNotify = new d(this);
    }

    public static /* synthetic */ void b(KTVExtHandler r0, KTVRoomSongInfo r1) {
        r0.handleAddNotify(r1);
    }

    public static /* synthetic */ void c(KTVExtHandler r0, com.yy.hiyo.channel.cbase.module.ktv.bean.b r1) {
        r0.handleSetTopSongNotify(r1);
    }

    public static /* synthetic */ void e(KTVExtHandler r0, List r1) {
        r0.handleDeleteSongNotify(r1);
    }

    public static /* synthetic */ void f(KTVExtHandler r0, com.yy.hiyo.channel.cbase.module.ktv.bean.b r1) {
        r0.handleTerminateSongNotify(r1);
    }

    private void handleAddNotify(KTVRoomSongInfo r12) {
        if (r12 != null) goto L5;
        return;
    L5:
        if (getContext() != null) goto L7;
        return;
    L7:
        if (getContext().a() != null) goto L9;
        return;
    L9:
        if (getContext().a().isDestroy() == false) goto L12;
        return;
    L12:
        if (getKtvManager().a().getCurrentKTVRoomData() != null) goto L14;
        return;
    L14:
        String r7 = p1.p(x0.k(R.string.tips_add_song_public_screen), new Object[]{r12.getSongName()});
        IPublicScreenModulePresenter r0 = (IPublicScreenModulePresenter) getContext().a().getPresenter(IPublicScreenModulePresenter.class);
        PureTextMsg r13 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j(getContext().a().getChannel().e(), r7, getContext().a().getChannel().t3().H1(r12.getUid()), r12.getUid());
        r13.setMsgState(1);
        if (r0.pf() == null) goto L20;
        r0.pf().b8(r13);
        return;
    }

    private void handleDeleteSongNotify(List<com.yy.hiyo.channel.cbase.module.ktv.bean.b> r12) {
        if (r.f(r12) == false) goto L5;
        return;
    L5:
        if (r12.size() <= 1) goto L7;
        return;
    L7:
        if (getContext() != null) goto L9;
        return;
    L9:
        if (getContext().a() != null) goto L11;
        return;
    L11:
        if (getContext().a().isDestroy() == false) goto L14;
        return;
    L14:
        if (r12.size() == 1) goto L16;
        return;
    L16:
        if (getKtvManager().a().getCurrentKTVRoomData() != null) goto L18;
        return;
    L18:
        com.yy.hiyo.channel.cbase.module.ktv.bean.b r13 = r12.get(0);
        if (r13 != null) goto L22;
        return;
    L22:
        if (r13.b() == 0) goto L24;
        return;
    L24:
        KTVRoomSongInfo r2 = r13.a();
        if (r2 != null) goto L27;
        return;
    L27:
        String r7 = p1.p(x0.k(R.string.tips_delete_song_public_screen), new Object[]{r2.getSongName()});
        IPublicScreenModulePresenter r0 = (IPublicScreenModulePresenter) getContext().a().getPresenter(IPublicScreenModulePresenter.class);
        PureTextMsg r14 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j(getContext().a().getChannel().e(), r7, getContext().a().getChannel().t3().H1(r13.c()), r13.c());
        r14.setMsgState(1);
        if (r0.pf() == null) goto L36;
        r0.pf().b8(r14);
        return;
    }

    private void handleSetTopSongNotify(com.yy.hiyo.channel.cbase.module.ktv.bean.b r12) {
        if (r12 != null) goto L4;
        return;
    L4:
        if (getContext().a().isDestroy() == true) goto L15;
        KTVRoomSongInfo r0 = r12.a();
        if (r0 != null) goto L9;
        return;
    L9:
        String r7 = p1.p(x0.k(R.string.tips_set_top_song_public_screen), new Object[]{r0.getSongName()});
        IPublicScreenModulePresenter r1 = (IPublicScreenModulePresenter) getContext().a().getPresenter(IPublicScreenModulePresenter.class);
        PureTextMsg r13 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j(getContext().a().getChannel().e(), r7, getContext().a().getChannel().t3().H1(r12.c()), r12.c());
        r13.setMsgState(1);
        if (r1.pf() == null) goto L14;
        r1.pf().b8(r13);
        return;
    L14:
        return;
    }

    private void handleTerminateSongNotify(com.yy.hiyo.channel.cbase.module.ktv.bean.b r12) {
        if (r12 != null) goto L4;
        return;
    L4:
        if (r12.a() != null) goto L6;
        return;
    L6:
        if (getContext() != null) goto L8;
        return;
    L8:
        if (getContext().a() != null) goto L10;
        return;
    L10:
        if (getContext().a().isDestroy() == false) goto L13;
        return;
    L13:
        if (r12.b() == 1) goto L15;
        return;
    L15:
        KTVRoomData r0 = getKtvManager().a().getCurrentKTVRoomData();
        if (r0 != null) goto L19;
        return;
    L19:
        if (r0.getCurrentSongInfo() != null) goto L21;
        return;
    L21:
        String r7 = p1.p(x0.k(R.string.tips_terminate_song_public_screen), new Object[]{r12.a().getSongName()});
        IPublicScreenModulePresenter r1 = (IPublicScreenModulePresenter) getContext().a().getPresenter(IPublicScreenModulePresenter.class);
        PureTextMsg r13 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().j(getContext().a().getChannel().e(), r7, getContext().a().getChannel().t3().H1(r12.c()), r12.c());
        r13.setMsgState(1);
        if (r1.pf() == null) goto L29;
        r1.pf().b8(r13);
        return;
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onCreate(f r3) {
        super.onCreate(r3);
        com.yy.base.featurelog.d.b("FTKTVPlayer", "KTVExtHandler onKTVCreate", new Object[0]);
        getKtvManager().a().registerAddSongNotify(this.mAddSongNotify);
        getKtvManager().a().registerDelSongNotify(this.mDeleteSongNotify);
        getKtvManager().a().registerTerminateSongNotify(this.mTerminateSongNotify);
        getKtvManager().a().registerSetTopSongNotify(this.mSetTopSongNotify);
    }

    @Override // com.yy.hiyo.ktvtool.base.common.KTVBaseModel, com.yy.hiyo.ktvtool.base.common.e
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.featurelog.d.b("FTKTVPlayer", "KTVExtHandler onKTVDestroy", new Object[0]);
        getKtvManager().a().unRegisterAddSongNotify(this.mAddSongNotify);
        getKtvManager().a().unRegisterDelSongNotify(this.mDeleteSongNotify);
        getKtvManager().a().unRegisterTerminateSongNotify(this.mTerminateSongNotify);
        getKtvManager().a().unRegisterSetTopSongNotify(this.mSetTopSongNotify);
    }
}
