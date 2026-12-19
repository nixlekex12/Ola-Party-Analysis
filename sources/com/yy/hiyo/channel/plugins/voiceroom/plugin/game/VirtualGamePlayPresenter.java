package com.yy.hiyo.channel.plugins.voiceroom.plugin.game;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter;
import com.yy.hiyo.channel.component.music.MusicHelper;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.wraper.Party3dGameWrapper;
import com.yy.hiyo.channel.service.party3d.Party3dPopupManager;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.wrapper.IGameWrapper;
import com.yy.hiyo.game.base.wrapper.StartVirtualParam;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VirtualGamePlayPresenter extends AbsGamePlayPresenter implements a0.a {

    @NotNull
    public static final a A = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a x;

    @NotNull
    private CopyOnWriteArraySet<Long> y;

    @NotNull
    private final kotlin.j z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ VirtualGamePlayPresenter a;

        public b(VirtualGamePlayPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.openVirtual();
        }
    }

    static {
        A = new a(null);
    }

    public VirtualGamePlayPresenter() {
        this.x = new com.yy.base.event.kvo.helper.a(this);
        this.y = new CopyOnWriteArraySet();
        this.z = kotlin.k.b(new VirtualGamePlayPresenter$mediaExtInfoSender$2(this));
    }

    private final void Tf() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "bindObserver", new Object[0]);
        this.x.d(getChannel().M2().a());
    }

    private final String Uf() {
        Object r0 = getChannel().v().extra.get("openDress");
        Boolean r1 = Boolean.TRUE;
        if (Intrinsics.c(r0, r1) == false) goto L9;
        HashMap<String, Object> r2 = getChannel().v().extra;
        if (r2 == null) goto L7;
        LinkedHashMap r3 = new LinkedHashMap();
        r3.putAll(r2);
        getChannel().M2().I1(r3);
    L7:
        return "openDressUp";
    L9:
        if (Intrinsics.c(getChannel().v().extra.get("sceneUpgrade"), r1) == true) goto L14;
        return "";
    L14:
        return "sceneUpgrade";
    }

    private final a0 Vf() {
        return (a0) this.z.getValue();
    }

    private final void Wf() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "unBindObserver", new Object[0]);
        this.x.a();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.a0.a
    public boolean Lb() {
        if (MusicHelper.c() != 1) goto L5;
        return true;
    L5:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IKTV3dGamePresenter.class) == true) goto L7;
    L9:
        return false;
    L7:
        if (((IKTV3dGamePresenter) getPresenter(IKTV3dGamePresenter.class)).o3() == false) goto L9;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.AbsGamePlayPresenter
    protected void Nf(@NotNull Map<Long, Boolean> r8) {
        Intrinsics.checkNotNullParameter(r8, "speakList");
        List<m1> r0 = getChannel().T2().Af();
        ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        m1 r3 = (m1) r2.next();
        boolean r4 = this.y.contains(Long.valueOf(r3.b));
        Boolean r5 = r8.get(Long.valueOf(r3.b));
        if (r5 == null) goto L8;
        ?? r6 = r5.booleanValue();
    L9:
        if (r4 == r6) goto L4;
        GameUserSpeakStatus r7 = new GameUserSpeakStatus(r3.b, r6);
        r7.setIndex(r3.a);
        r1.add(r7);
        goto L4
    L8:
        r6 = r4;
        goto L9
    L11:
        Iterator<Map.Entry<Long, Boolean>> r9 = r8.entrySet().iterator();
    L13:
        if (r9.hasNext() == false) goto L19;
        Map.Entry<Long, Boolean> r10 = r9.next();
        if (r10.getValue().booleanValue() == true) goto L16;
        this.y.remove(r10.getKey());
        goto L13
    L16:
        this.y.add(r10.getKey());
        goto L13
    L19:
        if ((!r1.isEmpty()) == true) goto L21;
        return;
    L21:
        if (vf() == null) goto L36;
        IGameWrapper r11 = vf();
        Intrinsics.e(r11);
        r11.onUserSpeakStatus(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void exit3DGame(@NotNull String r4, @Nullable com.yy.hiyo.game.service.callback.n r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "exit3DGame", new Object[0]);
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.exit3DGame(r4, r5, r6);
        return;
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void exitGame(@Nullable com.yy.hiyo.game.service.callback.m r1) {
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void gen3dAvatarAndScene() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "gen3dAvatarAndScene", new Object[0]);
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.gen3dAvatarAndScene();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void getRoleState(long r10, long r12, @Nullable IAppCallGameCallback r14) {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "getRoleState uidOne: " + r10 + ", uidTwo: " + r12, new Object[0]);
        IGameWrapper r3 = vf();
        if (r3 == null) goto L6;
        r3.getRoleState(r10, r12, r14);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game", sourceClass = Party3dData.class)
    public final void handleInGame(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (getChannel().M2().If() == false) goto L6;
        Mf(Bf());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.a.InterfaceC1667a
    public void hd(@NotNull AppNotifyGameDefine r4, @Nullable Object r5) {
        Intrinsics.checkNotNullParameter(r4, "event");
        StringBuilder r0 = new StringBuilder();
        r0.append("sendMsgtoGame event:");
        CocosProxyType r1 = r4.getEvent();
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.getEvent());
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", r0.toString(), new Object[0]);
        IGameWrapper r3 = vf();
        if (r3 == null) goto L10;
        r3.appNotifyGame(0, r4, r5);
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.AbsGamePlayPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        Tf();
        Vf().r();
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public boolean isGaming() {
        IGameWrapper r0 = vf();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isPlayingRoomGame(e()) != true) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter
    public void jf(@NotNull String r2, @NotNull AppNotifyGameDefine r3, @NotNull IAppCallGameCallback r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "callback");
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.appCallGameWithCallback(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter
    public void kf(boolean r9, long r10) {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "onBgMusicStateChanged " + r9 + ", " + r10, new Object[0]);
        if (r9 == true) goto L21;
        LinkedHashMap r0 = new LinkedHashMap();
        HashMap<Long, Boolean> r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().D3().E8().getSpeakList();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.channel.media….getMediaData().speakList");
        Iterator<Map.Entry<Long, Boolean>> r2 = r1.entrySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L16;
        Map.Entry<Long, Boolean> r3 = r2.next();
        Long r4 = r3.getKey();
        Boolean r5 = r3.getValue();
        if (r4 != null) goto L11;
    L14:
        Intrinsics.checkNotNullExpressionValue(r4, "t");
        Intrinsics.checkNotNullExpressionValue(r5, "u");
    L15:
        r0.put(r4, r5);
        goto L6
    L11:
        if (r4.longValue() != r10) goto L14;
        if (r9 == false) goto L14;
        Intrinsics.checkNotNullExpressionValue(r4, "t");
        r5 = Boolean.FALSE;
        goto L15
    L16:
        Nf(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.a0.a
    @Nullable
    public IGameWrapper n7() {
        return vf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void onBackKeyPressed() {
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.onBackKeyPressed();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.AbsGamePlayPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        Vf().n();
        super.onDestroy();
        Wf();
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game", sourceClass = Party3dData.class)
    public final void onInGameChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getOpenVirtual() == false) goto L6;
        getChannel().M2().a().setOpenVirtual(false);
        com.yy.base.taskexecutor.u.X(new b(this), 4000);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.game.AbsGamePlayPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @KvoMethodAnnotation(name = "openVirtual", sourceClass = Party3dData.class)
    public final void onOpenVirtualChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue(false)");
        if (((Boolean) r3).booleanValue() == true) goto L5;
        return;
    L5:
        if (hf() == false) goto L9;
        getChannel().M2().a().setOpenVirtual(false);
        openVirtual();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void openDiyPage() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "openDiyPage", new Object[0]);
        getChannel().d().k(Party3dPopupManager.h.a());
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.openDiyPage();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void openPhotoMode() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "openPhotoMode", new Object[0]);
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.openPhotoMode();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void openPvp() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "openPvp", new Object[0]);
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.openPvp();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void openVirtual() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "openVirtual", new Object[0]);
        getChannel().d().k(Party3dPopupManager.h.b());
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.openVirtual();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void playAction(long r10, long r12, int r14) {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "playAction: " + r10 + ' ' + r12 + ' ' + r14, new Object[0]);
        IGameWrapper r3 = vf();
        if (r3 == null) goto L6;
        r3.playAction(r10, r12, r14);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void pvpVoucherChange() {
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", "pvpVoucherChange", new Object[0]);
        IGameWrapper r0 = vf();
        if (r0 == null) goto L6;
        r0.pvpVoucherChange();
        return;
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void registerGameLifecycle(@Nullable com.yy.hiyo.game.service.protocol.c r1) {
    }

    @Override // com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter, com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void start3DGame(@NotNull com.yy.framework.core.ui.e0 r5, @Nullable YYFrameLayout r6, @Nullable GameInfo r7, int r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r5, "panelLayer");
        Intrinsics.checkNotNullParameter(r9, "loadingToast");
        StringBuilder r0 = new StringBuilder();
        r0.append("start3DGame gid:");
        Uri r1 = null;
        if (r7 == null) goto L5;
        String r2 = r7.gid;
    L6:
        r0.append(r2);
        r0.append(" view:");
        r0.append(r6);
        com.yy.base.logger.m.l("VirtualGamePlayPresenter", r0.toString(), new Object[0]);
        if (vf() != null) goto L9;
    L10:
        Pf(new Party3dGameWrapper());
    L11:
        Intrinsics.e(r6);
        StartVirtualParam r3 = new StartVirtualParam(r5, r6);
        r3.setGameInfo(r7);
        r3.setRoomGameBridge(getRoomGameBridge());
        r3.setCid(e());
        StringBuilder r10 = new StringBuilder();
        r10.append(e());
        if (r7 == null) goto L14;
        String r11 = r7.gid;
    L15:
        if (r11 != null) goto L17;
        r11 = "";
    L17:
        r10.append(r11);
        r3.setSessionId(r10.toString());
        r3.setStartType(r8);
        r3.setLoadingToast(r9);
        r3.setEnterChannelTime(getChannel().v().enterStartTime);
        Object r12 = getChannel().v().getExtra("deep_link", null);
        if ((r12 instanceof Uri) == false) goto L20;
        r1 = (Uri) r12;
    L20:
        r3.setEnterExtUri(r1);
        r3.setEnterExtParam(Uf());
        r3.setSceneId(cf());
        IGameWrapper r13 = vf();
        Intrinsics.e(r13);
        r13.start3DGame(r3);
        return;
    L14:
        r11 = null;
        goto L15
    L9:
        if ((vf() instanceof Party3dGameWrapper) == true) goto L11;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.gamemode.GameMvp.IPresenter
    public void unRegisterGameLifecycle(@Nullable com.yy.hiyo.game.service.protocol.c r1) {
    }
}
