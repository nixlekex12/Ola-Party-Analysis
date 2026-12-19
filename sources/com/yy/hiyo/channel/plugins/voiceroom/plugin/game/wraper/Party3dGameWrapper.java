package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.wraper;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.media.MediaExtInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.s1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.callback.IAppCallGameCallback;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.wrapper.IGameWrapper;
import com.yy.hiyo.game.base.wrapper.StartVirtualParam;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.t;
import com.yy.hiyo.voice.base.bean.BgMusicState;
import com.yy.hiyo.voice.base.bean.GameUserSpeakStatus;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dGameWrapper implements IGameWrapper {

    @NotNull
    public static final a h = null;

    @Nullable
    private j a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private com.duowan.hiyo.virtualscene.c c;

    @NotNull
    private final e d;

    @NotNull
    private final b e;
    private boolean f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.duowan.hiyo.virtualscene.d {
        final /* synthetic */ Party3dGameWrapper a;

        b(Party3dGameWrapper r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "sessionId");
            com.duowan.hiyo.virtualscene.d.a.c(this, r4);
            m.l("Party3dGameWrapper", "onVirtualSceneLoadComplete", new Object[0]);
            j r0 = this.a.h();
            String r1 = null;
            if (r0 == null) goto L7;
            s1 r2 = r0.M2();
            if (r2 == null) goto L7;
            Party3dData r3 = r2.a();
        L8:
            if (r3 == null) goto L11;
            r3.setLoadGameCompleted(true);
        L11:
            j r5 = this.a.h();
            if (r5 == null) goto L14;
            r1 = r5.e();
        L14:
            com.yy.hiyo.channel.base.utils.c.c(r1).a("3D Game load finish", new Object[0]);
            return;
        L7:
            r3 = null;
            goto L8
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void b(int r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "sessionId");
            com.duowan.hiyo.virtualscene.d.a.b(this, r5, r6);
            j r0 = this.a.h();
            if (r0 == null) goto L7;
            s1 r1 = r0.M2();
            if (r1 == null) goto L7;
            Party3dData r2 = r1.a();
        L8:
            if (r2 == null) goto L11;
            r2.setRunningSessionId(null);
        L11:
            m.l("Party3dGameWrapper", "onVirtualSceneLeaved:" + r5, new Object[0]);
            j r3 = this.a.h();
            if (r3 == null) goto L16;
            s1 r4 = r3.M2();
            if (r4 == null) goto L16;
            r4.D1(false);
        L16:
            j r7 = this.a.h();
            if (r7 == null) goto L21;
            s1 r8 = r7.M2();
            if (r8 == null) goto L21;
            r8.v9(false);
        L21:
            this.a.n(r6);
            j r9 = this.a.h();
            if (r9 == null) goto L27;
            s1 r10 = r9.M2();
            if (r10 == null) goto L28;
            r10.q2(r5);
            return;
        L28:
            return;
        L27:
            return;
        L7:
            r2 = null;
            goto L8
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void c(@NotNull String r1) {
            com.duowan.hiyo.virtualscene.d.a.a(this, r1);
        }
    }

    public static final class c implements n {
        final /* synthetic */ Party3dGameWrapper a;
        final /* synthetic */ StartVirtualParam b;

        c(Party3dGameWrapper r1, StartVirtualParam r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.n
        public void onLeave() {
            Party3dGameWrapper.f(this.a, this.b);
        }
    }

    public static final class d implements com.duowan.hiyo.virtualscene.base.c {
        final /* synthetic */ StartVirtualParam a;
        final /* synthetic */ Party3dGameWrapper b;

        d(StartVirtualParam r1, Party3dGameWrapper r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        @NotNull
        public e0 a() {
            return this.a.getPanelLayer();
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        public void b() {
            this.b.k(true);
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        public void c() {
            this.b.j(true);
        }

        @Override // com.duowan.hiyo.virtualscene.base.c
        @Nullable
        public Map<String, Object> d(boolean r3) {
            if (r3 == false) goto L17;
            LinkedHashMap r4 = new LinkedHashMap();
            j r1 = this.b.h();
            if (r1 == null) goto L11;
            s1 r2 = r1.M2();
            if (r2 == null) goto L11;
            Map<String, Object> r5 = r2.L9();
            if (r5 == null) goto L11;
            r4.putAll(r5);
        L11:
            j r6 = this.b.h();
            if (r6 == null) goto L23;
            s1 r7 = r6.M2();
            if (r7 == null) goto L23;
            r7.I1(null);
        L23:
            return r4;
        L17:
            j r8 = this.b.h();
            if (r8 == null) goto L24;
            s1 r9 = r8.M2();
            if (r9 != null) goto L22;
            return null;
        L22:
            return r9.L9();
        L24:
            return null;
        }
    }

    public static final class e implements com.duowan.hiyo.virtualscene.base.a {
        final /* synthetic */ Party3dGameWrapper a;

        e(Party3dGameWrapper r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.virtualscene.base.a
        public void a(int r4, @NotNull String r5, @NotNull String r6, @Nullable com.duowan.hiyo.virtualscene.c r7, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, "sceneId");
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r8, "sessionId");
            m.l("Party3dGameWrapper", "onStartResult code:" + r4 + " sceneId:" + r5 + " msg:" + r6, new Object[0]);
            j r9 = this.a.h();
            Party3dData r0 = null;
            if (r9 == null) goto L5;
            String r10 = r9.e();
        L6:
            com.yy.hiyo.channel.base.utils.c.c(r10).a("3D Game start reuslt " + Party3dGameWrapper.d(this.a, r4), new Object[0]);
            j r11 = this.a.h();
            if (r11 == null) goto L11;
            s1 r12 = r11.M2();
            if (r12 == null) goto L11;
            r12.D1(Party3dGameWrapper.d(this.a, r4));
        L11:
            j r13 = this.a.h();
            if (r13 == null) goto L16;
            s1 r14 = r13.M2();
            if (r14 == null) goto L16;
            r14.v9(Party3dGameWrapper.d(this.a, r4));
        L16:
            if (r4 != 0) goto L19;
            Party3dGameWrapper.e(this.a, r7);
        L19:
            if (Party3dGameWrapper.d(this.a, r4) == false) goto L38;
            j r15 = this.a.h();
            if (r15 == null) goto L29;
            com.yy.hiyo.channel.base.service.plugin.a r16 = r15.R2();
            if (r16 == null) goto L29;
            ChannelPluginData r17 = r16.yf();
            if (r17 == null) goto L29;
            if (r17.getPluginId() == null) goto L29;
            Party3dGameWrapper r18 = this.a;
            Party3dGameWrapper.b(r18).Gd(r8, Party3dGameWrapper.c(r18));
        L29:
            j r19 = this.a.h();
            if (r19 == null) goto L34;
            s1 r20 = r19.M2();
            if (r20 == null) goto L34;
            r0 = r20.a();
        L34:
            if (r0 == null) goto L39;
            r0.setRunningSessionId(r8);
            return;
        L39:
            return;
        L38:
            return;
        L5:
            r10 = null;
            goto L6
        }
    }

    static {
        h = new a(null);
    }

    public Party3dGameWrapper() {
        this.b = k.b(Party3dGameWrapper$createService$2.INSTANCE);
        this.d = new e(this);
        this.e = new b(this);
    }

    public static /* synthetic */ void a(Party3dGameWrapper r0, StartVirtualParam r1) {
        l(r0, r1);
    }

    public static final /* synthetic */ com.duowan.hiyo.virtualscene.base.d b(Party3dGameWrapper r0) {
        return r0.g();
    }

    public static final /* synthetic */ b c(Party3dGameWrapper r0) {
        return r0.e;
    }

    public static final /* synthetic */ boolean d(Party3dGameWrapper r0, int r1) {
        return r0.i(r1);
    }

    public static final /* synthetic */ void e(Party3dGameWrapper r0, com.duowan.hiyo.virtualscene.c r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void f(Party3dGameWrapper r0, StartVirtualParam r1) {
        r0.m(r1);
    }

    private final com.duowan.hiyo.virtualscene.base.d g() {
        return (com.duowan.hiyo.virtualscene.base.d) this.b.getValue();
    }

    private final boolean i(int r2) {
        if (r2 == 0) goto L8;
        if (r2 == 1) goto L9;
        return false;
    L9:
        return true;
    L8:
        return true;
    }

    private static final void l(Party3dGameWrapper r1, StartVirtualParam r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$startParam");
        r1.m(r2);
    }

    private final void m(StartVirtualParam r5) {
        m.l("Party3dGameWrapper", "startGameInner: sessionId:" + r5.getSessionId(), new Object[0]);
        String r1 = r5.getSceneId();
        GameInfo r2 = r5.getGameInfo();
        Intrinsics.e(r2);
        String r3 = r2.gid;
        Intrinsics.checkNotNullExpressionValue(r3, "startParam.gameInfo!!.gid");
        com.duowan.hiyo.virtualscene.base.bean.b r0 = new com.duowan.hiyo.virtualscene.base.bean.b(r1, r3, r5.getSessionId());
        r0.q(r5.getGameContainer());
        r0.s(r5.getLoadingToast());
        r0.p(r5.getCid());
        r0.A(new d(r5, this));
        r0.v(r5.getStartType());
        r0.r(r5.getEnterChannelTime());
        Uri r4 = r5.getEnterExtUri();
        if (r4 != null) goto L5;
    L7:
        String r6 = r5.getEnterExtParam();
        if (r6 != null) goto L10;
    L12:
        j r7 = this.a;
        if (r7 == null) goto L17;
        s1 r8 = r7.M2();
        if (r8 == null) goto L17;
        r8.D1(true);
    L17:
        g().wk(r0, this.d, r5.getRoomGameBridge());
        return;
    L10:
        if (this.f == true) goto L12;
        r0.c().put("enter_params", r6);
        goto L12
    L5:
        if (this.g == true) goto L7;
        r0.c().put("deep_link", r4);
        goto L7
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void appCallGameWithCallback(@NotNull String r2, @NotNull AppNotifyGameDefine r3, @NotNull IAppCallGameCallback r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.appCallGameWithCallback(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void appNotifyGame(long r4, @Nullable AppNotifyGameDefine r6, @Nullable Object r7) {
        if (r6 == null) goto L9;
        CocosProxyType r5 = r6.getEvent();
        if (r5 == null) goto L9;
        if (r5.getEvent() != 2001) goto L9;
        boolean r8 = true;
    L10:
        Integer r0 = null;
        if (r8 == true) goto L19;
        StringBuilder r9 = new StringBuilder();
        r9.append("appNotifyGame event:");
        if (r6 == null) goto L17;
        CocosProxyType r2 = r6.getEvent();
        if (r2 == null) goto L17;
        Integer r3 = Integer.valueOf(r2.getEvent());
    L18:
        r9.append(r3);
        m.b("Party3dGameWrapper", r9.toString(), new Object[0]);
    L17:
        r3 = null;
    L19:
        if (r6 == null) goto L29;
        com.duowan.hiyo.virtualscene.base.d r10 = g();     // Catch: Exception -> L22
        String r11 = com.yy.base.utils.json.a.o(r7);     // Catch: Exception -> L22
        Intrinsics.checkNotNullExpressionValue(r11, "toJson(jsonObject)");     // Catch: Exception -> L22
        r10.yB(r11, r6);     // Catch: Exception -> L22
        return;
    L22:
        StringBuilder r12 = new StringBuilder();
        r12.append("appNotifyGame catch e event:");
        CocosProxyType r13 = r6.getEvent();
        if (r13 == null) goto L25;
        r0 = Integer.valueOf(r13.getEvent());
    L25:
        r12.append(r0);
        m.d("Party3dGameWrapper", r12.toString(), new Object[0]);
        return;
    L29:
        return;
    L9:
        r8 = false;
        goto L10
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void exit3DGame(@NotNull String r4, @Nullable n r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "sessionId");
        m.l("Party3dGameWrapper", "exitGame leaveScene roomId:" + r4, new Object[0]);
        g().In(r4, r6, r5);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void exitGame(@Nullable com.yy.hiyo.game.service.callback.m r1) {
        IGameWrapper.DefaultImpls.exitGame(this, r1);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void gen3dAvatarAndScene() {
        m.l("Party3dGameWrapper", "gen3dAvatarAndScene", new Object[0]);
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.gen3dAvatarAndScene();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void getRoleState(long r10, long r12, @Nullable IAppCallGameCallback r14) {
        m.l("Party3dGameWrapper", "getRoleState uidOne: " + r10 + ", uidTwo: " + r12, new Object[0]);
        com.duowan.hiyo.virtualscene.c r3 = this.c;
        if (r3 == null) goto L6;
        r3.getRoleState(r10, r12, r14);
        return;
    }

    @Nullable
    public final j h() {
        return this.a;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public boolean isPlayingRoomGame(@Nullable String r3) {
        j r4 = this.a;
        if (r4 == null) goto L9;
        s1 r5 = r4.M2();
        if (r5 == null) goto L9;
        if (r5.If() != true) goto L9;
        return true;
    L9:
        return false;
    }

    public final void j(boolean r1) {
        this.g = r1;
    }

    public final void k(boolean r1) {
        this.f = r1;
    }

    public final void n(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        g().uL(r3, this.e);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onBackKeyPressed() {
        m.l("Party3dGameWrapper", "onBackKeyPressed", new Object[0]);
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.onBackKeyPressed();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onBgmStateChange(@NotNull BgMusicState r4) {
        Intrinsics.checkNotNullParameter(r4, "bgMusicState");
        m.l("Party3dGameWrapper", "onBgmStateChange(" + r4 + ')', new Object[0]);
        appNotifyGame(1, AppNotifyGameDefine.BgmStateChangeNotify, r4);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onDetach(@Nullable com.yy.hiyo.game.service.bean.j r1) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onHide(@Nullable String r3) {
        m.l("Party3dGameWrapper", "onHide pauseScene:" + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onMediaExtInfoChange(@NotNull MediaExtInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "mediaExtInfo");
        m.l("Party3dGameWrapper", "onMediaExtInfoChange(" + r4 + ')', new Object[0]);
        appNotifyGame(1, AppNotifyGameDefine.NotifyMediaExtInfoChange, r4);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onMicListStatusCallback(@Nullable List<? extends MicStatusBean> r4, @Nullable IComGameCallAppCallBack r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onMicListStatusCallback micStatusBeanList:");
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.size());
    L6:
        r0.append(r1);
        m.l("Party3dGameWrapper", r0.toString(), new Object[0]);
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.isEmpty() == true) goto L14;
        if (r5 == null) goto L15;
        r5.callGame(r4);
        return;
    L15:
        return;
    L14:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onMicListStatusChange(@Nullable List<? extends MicStatusBean> r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onMicListStatusChange micStatusBeanList:");
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.size());
    L6:
        r0.append(r1);
        m.b("Party3dGameWrapper", r0.toString(), new Object[0]);
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.isEmpty() == true) goto L13;
        com.duowan.hiyo.virtualscene.base.d r2 = g();
        String r5 = com.yy.base.utils.json.a.o(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "toJson(micStatusBeanList)");
        r2.yB(r5, AppNotifyGameDefine.NotifyRoomMicState);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onShow(@Nullable String r3) {
        m.l("Party3dGameWrapper", "onShow resumeScene:" + r3, new Object[0]);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onUserSpeakStatus(@NotNull List<? extends GameUserSpeakStatus> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        appNotifyGame(1, AppNotifyGameDefine.NotifyRoomSpeaking, r4);
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void onUserSpeakStatus(@Nullable Map<Long, Boolean> r1) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openDiyPage() {
        m.l("Party3dGameWrapper", "openDiyPage", new Object[0]);
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.d("", AppNotifyGameDefine.openDiyMain);
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openPhotoMode() {
        m.l("Party3dGameWrapper", "openPhotoMode", new Object[0]);
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.openPhotoMode();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openPvp() {
        m.l("Party3dGameWrapper", "openPvp", new Object[0]);
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.openPvp();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void openVirtual() {
        m.l("Party3dGameWrapper", "openVirtual", new Object[0]);
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void playAction(long r10, long r12, int r14) {
        m.l("Party3dGameWrapper", "playAction", new Object[0]);
        com.duowan.hiyo.virtualscene.c r3 = this.c;
        if (r3 == null) goto L6;
        r3.playAction(r10, r12, r14);
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void pvpVoucherChange() {
        m.l("Party3dGameWrapper", "pvpVoucherChange", new Object[0]);
        com.duowan.hiyo.virtualscene.c r0 = this.c;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void registerGameLifecycle(@Nullable com.yy.hiyo.game.service.protocol.c r1) {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void setUserHasLeftGame() {
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public void start3DGame(@NotNull final StartVirtualParam r7) {
        Intrinsics.checkNotNullParameter(r7, "startParam");
        StringBuilder r0 = new StringBuilder();
        r0.append("startGame GameInfo:");
        GameInfo r1 = r7.getGameInfo();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.gid;
    L6:
        r0.append(r3);
        r0.append(", sessionId: ");
        r0.append(r7.getSessionId());
        m.l("Party3dGameWrapper", r0.toString(), new Object[0]);
        if (r7.getGameInfo() == null) goto L41;
        l r4 = (l) ServiceManagerProxy.getService(l.class);
        if (r4 == null) goto L11;
        j r5 = r4.tm(r7.getCid());
    L12:
        this.a = r5;
        if (r5 == null) goto L19;
        s1 r6 = r5.M2();
        if (r6 == null) goto L19;
        Party3dData r8 = r6.a();
        if (r8 == null) goto L19;
        String r9 = r8.getRunningSessionId();
    L20:
        StringBuilder r10 = new StringBuilder();
        r10.append("start3DGame preSessionId: ");
        if (r9 != null) goto L23;
        String r11 = "";
    L24:
        r10.append(r11);
        m.l("Party3dGameWrapper", r10.toString(), new Object[0]);
        if (CommonExtensionsKt.k(r9) == false) goto L37;
        if (r7.getStartType() == 2) goto L37;
        com.duowan.hiyo.virtualscene.base.d r12 = g();
        j r13 = this.a;
        if (r13 == null) goto L35;
        s1 r14 = r13.M2();
        if (r14 == null) goto L35;
        Party3dData r15 = r14.a();
        if (r15 == null) goto L35;
        r2 = r15.getRunningSessionId();
    L35:
        Intrinsics.e(r2);
        r12.In(r2, 0, new c(this, r7));
        return;
    L37:
        if (s8.b.a() == false) goto L39;
        u.W(new com.yy.hiyo.channel.plugins.voiceroom.plugin.game.wraper.a(this, r7));
        return;
    L39:
        m(r7);
        return;
    L23:
        r11 = r9;
    L19:
        r9 = null;
        goto L20
    L11:
        r5 = null;
        goto L12
    L41:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.wrapper.IGameWrapper
    public boolean startGame(@NotNull YYFrameLayout r1, @Nullable GameInfo r2, @Nullable String r3, @Nullable String r4, @Nullable t r5, @Nullable String r6, @Nullable String r7, boolean r8, boolean r9, @NotNull HashMap<String, Integer> r10) {
        return IGameWrapper.DefaultImpls.startGame(this, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }
}
