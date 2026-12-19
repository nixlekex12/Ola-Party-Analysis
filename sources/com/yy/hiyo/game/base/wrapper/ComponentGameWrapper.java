package com.yy.hiyo.game.base.wrapper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.media.MediaExtInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.o0;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.bean.f;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.callback.b;
import com.yy.hiyo.game.service.callback.g;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.game.service.protocol.a;
import com.yy.hiyo.game.service.protocol.c;
import com.yy.hiyo.voice.base.bean.BgMusicState;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class ComponentGameWrapper implements IGameWrapper {
    private b componentGameFunc;
    private f context;
    private IGameFuncRegister funcRegister;
    private a gameLifeWrapper;
    private g gameViewCallback;
    private boolean hasShowBackgroundLog;
    private boolean hasShowNotGamingLog;
    private boolean hasShowViewHideLog;
    private boolean hasUserLeftGame;
    private boolean isShowing;
    private final c0 serviceManager;

    public ComponentGameWrapper(c0 r3) {
        this.gameLifeWrapper = new AnonymousClass1(this);
        this.funcRegister = null;
        this.gameViewCallback = null;
        this.serviceManager = r3;
        if (r3 == null) goto L5;
        return;
    L5:
        if (com.yy.base.g.f == true) goto L8;
        m.d("ComponentGameWrapper", "service manager can not be null", new Object[0]);
        return;
    L8:
        throw new RuntimeException("service manager can not be null");
    }

    static /* synthetic */ f access$000(ComponentGameWrapper r0) {
        return r0.context;
    }

    static /* synthetic */ boolean access$100(ComponentGameWrapper r0) {
        return r0.hasUserLeftGame;
    }

    static /* synthetic */ boolean access$102(ComponentGameWrapper r0, boolean r1) {
        r0.hasUserLeftGame = r1;
        return r1;
    }

    static /* synthetic */ boolean access$202(ComponentGameWrapper r0, boolean r1) {
        r0.isShowing = r1;
        return r1;
    }

    static /* synthetic */ b access$302(ComponentGameWrapper r0, b r1) {
        r0.componentGameFunc = r1;
        return r1;
    }

    private boolean canCallEvent2Game() {
        f r0 = this.context;
        if (r0 == null) goto L27;
        c0 r4 = this.serviceManager;
        if (r4 == null) goto L27;
        if (((com.yy.hiyo.game.service.f) r4.U(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L10;
        this.hasShowNotGamingLog = false;
        if (com.yy.base.g.t == false) goto L16;
        this.hasShowBackgroundLog = false;
        if (this.isShowing == false) goto L22;
        this.hasShowViewHideLog = false;
        return true;
    L22:
        if (this.hasShowViewHideLog == true) goto L24;
        m.l("ComponentGameWrapper", "speak status not call to game because current window is hide", new Object[0]);
        this.hasShowViewHideLog = true;
    L24:
        return false;
    L16:
        if (this.hasShowBackgroundLog == true) goto L18;
        m.l("ComponentGameWrapper", "speak status not call to game because app is at background", new Object[0]);
        this.hasShowBackgroundLog = true;
    L18:
        return false;
    L10:
        if (this.hasShowNotGamingLog == true) goto L12;
        m.l("ComponentGameWrapper", "speak status not call to game because app is not playing", new Object[0]);
        this.hasShowNotGamingLog = true;
    L12:
        return false;
    L27:
        m.d("ComponentGameWrapper", "params error,context:%s, manager:%s", new Object[]{r0, this.serviceManager});
        return false;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void appCallGameWithCallback(@NonNull String r2, @NonNull AppNotifyGameDefine r3, @NonNull IAppCallGameCallback r4) {
        b r0 = this.componentGameFunc;
        if (r0 == null) goto L6;
        r0.appCallGameWithCallback(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void appNotifyGame(long r2, AppNotifyGameDefine r4, Object r5) {
        b r0 = this.componentGameFunc;
        if (r0 == null) goto L6;
        r0.d(Long.toString(r2), r4, r5);
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void exit3DGame(@NonNull String r1, @Nullable n r2, int r3) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void exitGame(com.yy.hiyo.game.service.callback.m r4) {
        c0 r1 = this.serviceManager;
        if (r1 != null) goto L5;
    L7:
        m.d("ComponentGameWrapper", "exit game error!!!!!!!", new Object[0]);
        if (r4 == null) goto L12;
        r4.a(null, null);
        return;
    L12:
        return;
    L5:
        if (r1.U(com.yy.hiyo.game.service.f.class) == null) goto L7;
        ((com.yy.hiyo.game.service.f) this.serviceManager.U(com.yy.hiyo.game.service.f.class)).eM(r4);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void gen3dAvatarAndScene() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void getRoleState(long r1, long r3, @Nullable IAppCallGameCallback r5) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public boolean isPlayingRoomGame(String r3) {
        j r0 = ((com.yy.hiyo.game.service.f) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.f.class)).Xj();
        if ((r0 instanceof f) == false) goto L10;
        String r1 = r0.getPlayerSessionId();
        if (p1.E(r1) == false) goto L7;
        return false;
    L7:
        if (r1.equals(r3) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onBackKeyPressed() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onBgmStateChange(@NonNull BgMusicState r1) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onDetach(j r3) {
        b r1 = this.componentGameFunc;
        if (r1 != null) goto L5;
    L7:
        this.componentGameFunc = null;
        this.gameViewCallback = null;
        this.funcRegister = null;
        c0 r4 = this.serviceManager;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.U(com.yy.hiyo.game.service.f.class) == null) goto L14;
        ((com.yy.hiyo.game.service.f) this.serviceManager.U(com.yy.hiyo.game.service.f.class)).unRegisterGameLifecycle(this.gameLifeWrapper);
        return;
    L14:
        return;
    L5:
        if (r1.e() == null) goto L7;
        this.componentGameFunc.e().onDetach(r3);
        goto L7
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onHide(String r1) {
        this.isShowing = false;
        b r2 = this.componentGameFunc;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.e() == null) goto L9;
        this.componentGameFunc.e().onHide();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onMediaExtInfoChange(@NonNull MediaExtInfo r1) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onMicListStatusCallback(@org.jetbrains.annotations.Nullable List<? extends MicStatusBean> r2, @org.jetbrains.annotations.Nullable IComGameCallAppCallBack r3) {
        if (this.componentGameFunc == null) goto L9;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.isEmpty() == true) goto L11;
        r3.callGame(r2);
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onMicListStatusChange(@org.jetbrains.annotations.Nullable List<? extends MicStatusBean> r4) {
        if (this.componentGameFunc == null) goto L9;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.isEmpty() == true) goto L11;
        this.componentGameFunc.d(this.context.getPlayerSessionId(), AppNotifyGameDefine.NotifyRoomMicState, r4);
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onShow(String r1) {
        this.isShowing = true;
        b r2 = this.componentGameFunc;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.e() == null) goto L9;
        this.componentGameFunc.e().onShow();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onUserSpeakStatus(@NonNull List<? extends GameUserSpeakStatus> r1) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onUserSpeakStatus(Map<Long, Boolean> r6) {
        if (canCallEvent2Game() == true) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        if (r6 != null) goto L8;
    L13:
        b r7 = this.componentGameFunc;
        if (r7 == null) goto L18;
        r7.d(this.context.getPlayerSessionId(), AppNotifyGameDefine.NotifyRoomSpeaking, r0);
        return;
    L18:
        return;
    L8:
        if (r6.isEmpty() == true) goto L13;
        Iterator r8 = new HashMap(r6).entrySet().iterator();
    L11:
        if (r8.hasNext() == false) goto L13;
        Map.Entry r1 = (Map.Entry) r8.next();
        r0.add(new GameUserSpeakStatus(((Long) r1.getKey()).longValue(), ((Boolean) r1.getValue()).booleanValue() ? 1 : 0));
        goto L11
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openDiyPage() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openPhotoMode() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openPvp() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openVirtual() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void playAction(long r1, long r3, int r5) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void pvpVoucherChange() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void registerGameLifecycle(c r3) {
        if (r3 == null) goto L10;
        c0 r1 = this.serviceManager;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.U(com.yy.hiyo.game.service.f.class) == null) goto L12;
        ((com.yy.hiyo.game.service.f) this.serviceManager.U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(r3);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void setUserHasLeftGame() {
        this.hasUserLeftGame = true;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void start3DGame(@NonNull StartVirtualParam r1) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public synchronized boolean startGame(@NotNull final YYFrameLayout r5, GameInfo r6, String r7, String r8, t r9, String r10, String r11, boolean r12, boolean r13, @NonNull HashMap<String, Integer> r14) {
        monitor-enter(this);
        c0 r1 = this.serviceManager;     // Catch: Throwable -> L25
        if (r1 != null) goto L10;
        monitor-exit(this);
        return false;
    L10:
        if (r1.U(com.yy.hiyo.game.service.f.class) == null) goto L12;
        ((com.yy.hiyo.game.service.f) this.serviceManager.U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.gameLifeWrapper);     // Catch: Throwable -> L25
    L12:
        f r2 = new f(GameContextDef$JoinFrom.FROM_VOICE_ROOM);     // Catch: Throwable -> L25
        this.context = r2;     // Catch: Throwable -> L25
        r2.setGameInfo(r6);     // Catch: Throwable -> L25
        this.context.setGameUrl(r7);     // Catch: Throwable -> L25
        this.context.setPlayerSessionId(r8);     // Catch: Throwable -> L25
        this.context.setTrans(r12);     // Catch: Throwable -> L25
        this.context.setUseTextureView(r13);     // Catch: Throwable -> L25
        this.context.addExtendValue("extend_from_h5", r11);     // Catch: Throwable -> L25
        this.context.d = r10;     // Catch: Throwable -> L25
        if (this.funcRegister != null) goto L15;
        this.funcRegister = new AnonymousClass2(this);     // Catch: Throwable -> L25
    L15:
        this.context.a = this.funcRegister;     // Catch: Throwable -> L25
        if (this.gameViewCallback != null) goto L18;
        this.gameViewCallback = new AnonymousClass3(this, r5);     // Catch: Throwable -> L25
    L18:
        f r15 = this.context;     // Catch: Throwable -> L25
        r15.c = this.gameViewCallback;     // Catch: Throwable -> L25
        r15.b = r9;     // Catch: Throwable -> L25
        r15.addExtendValue("first_ent_type", o0.b(r14, "first_ent_type", 11));     // Catch: Throwable -> L25
        this.context.addExtendValue("second_ent_type", o0.b(r14, "second_ent_type", 2));     // Catch: Throwable -> L25
        if (((com.yy.hiyo.game.service.f) this.serviceManager.U(com.yy.hiyo.game.service.f.class)).Yx(r6, this.context) != 0) goto L21;
        boolean r16 = true;
    L22:
        m.l("ComponentGameWrapper", "join game ,game info:%s, gameurl: %s, success:%b", new Object[]{r6, r7, Boolean.valueOf(r16)});     // Catch: Throwable -> L25
        monitor-exit(this);
        return r16;
    L21:
        r16 = false;
    L25:
        th = move-exception;
        throw th;
    }
}
