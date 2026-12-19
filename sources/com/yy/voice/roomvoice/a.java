package com.yy.voice.roomvoice;

import android.content.Intent;
import android.os.Message;
import com.huawei.hms.android.HwBuildEx;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.toast.h;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.voice.base.bean.UserSpeakStatus;
import com.yy.hiyo.voice.base.channelvoice.IKtvLiveServiceExtend;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import com.yy.hiyo.voice.base.roomvoice.BaseVoiceRoom;
import com.yy.hiyo.voice.base.roomvoice.MultiplayerRoom;
import com.yy.hiyo.voice.base.roomvoice.RoomDef$RoomScene;
import com.yy.hiyo.voice.base.roomvoice.e;
import com.yy.mediaservice.x;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class a extends k implements com.yy.hiyo.voice.base.roomvoice.b, com.yy.hiyo.voice.base.roomvoice.c {
    private final ConcurrentHashMap<String, AbsVoiceRoom> a;
    private final ConcurrentHashMap<Long, UserSpeakStatus> b;
    private Stack<e> c;
    private boolean d;
    private com.yy.hiyo.voice.base.roomvoice.d f;
    private long g;
    private boolean h;
    private com.yy.mediaservice.room.b i;
    private com.yy.mediaservice.rtc.callback.b j;

    /* JADX INFO: renamed from: com.yy.voice.roomvoice.a$a, reason: collision with other inner class name */
    class C2719a implements com.yy.mediaservice.room.b {
        final /* synthetic */ a a;

        C2719a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.room.b
        public void M7(@NotNull com.yy.mediaservice.room.a r2, int r3) {
            if (r3 != com.yy.mediaservice.room.a.a8.d()) goto L7;
            if (r2 == null) goto L8;
            boolean r4 = g.a;
            r2.U(1);
            return;
        L8:
            return;
        }
    }

    class b extends com.yy.mediaservice.rtc.callback.e {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.voice.roomvoice.a$b$a, reason: collision with other inner class name */
        class C2720a extends u.i {
            final /* synthetic */ UserSpeakStatus a;
            final /* synthetic */ b b;

            C2720a(b r1, UserSpeakStatus r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                y r0 = y.a(com.yy.appbase.notify.a.C);
                r0.b = this.a;
                z.i().l(r0);
            }
        }

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.callback.e, com.yy.mediaservice.rtc.callback.b
        public void onSpeakingChanged(@NotNull Map<Long, Integer> r8) {
            if (r8 != null) goto L4;
            return;
        L4:
            if (r8.size() <= 0) goto L22;
            Iterator<Long> r0 = r8.keySet().iterator();
        L7:
            if (r0.hasNext() == false) goto L23;
            long r1 = r0.next().longValue();
            if (a.tO(this.a).get(Long.valueOf(r1)) != null) goto L11;
            a.tO(this.a).put(Long.valueOf(r1), new UserSpeakStatus(r1, r8.get(Long.valueOf(r1)).intValue()));
        L11:
            UserSpeakStatus r3 = (UserSpeakStatus) a.tO(this.a).get(Long.valueOf(r1));
            r3.setStatus(r8.get(Long.valueOf(r1)).intValue());
            if (u.O() == true) goto L13;
            u.W(new C2720a(this, r3));
            goto L7
        L13:
            y r2 = y.a(com.yy.appbase.notify.a.C);
            r2.b = r3;
            z.i().l(r2);
            goto L7
        L23:
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.u("mic_status", false);
        }
    }

    class d implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ a b;

        d(a r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.u("mic_status", this.a);
        }
    }

    public a(m r3) {
        super(r3);
        this.b = new ConcurrentHashMap();
        this.c = new Stack();
        this.g = 0;
        this.i = new C2719a(this);
        this.j = new b(this);
        ConcurrentHashMap<String, AbsVoiceRoom> r4 = new ConcurrentHashMap();
        this.a = r4;
        this.d = com.yy.base.utils.network.g.N(g.b);
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.framework.core.e.e, this);
        z.i().p(a0.E, this);
        z.i().p(GameNotificationDef.TEAM_GAME_DESTORY, this);
        z.i().p(GameNotificationDef.TEAM_GAME_START, this);
        this.f = new com.yy.hiyo.voice.base.roomvoice.d(r4);
    }

    private void AO(boolean r3) {
        e r0 = yO();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == false) goto L7;
        AbsVoiceRoom r4 = r0.a;
        int r1 = 3;
    L8:
        r4.changeToState(r1, 0);
        return;
    L7:
        r4 = r0.a;
        r1 = 1;
        goto L8
    }

    static /* synthetic */ ConcurrentHashMap tO(a r0) {
        return r0.b;
    }

    public static void vO(String r3, int r4, int r5, IKtvLiveServiceExtend.VoiceType r6) {
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "mic_failed");
        r0.h("sfield", r3);
        r0.f("ifield", r4);
        r0.f("ifieldtwo", r5);
        if (r6 != IKtvLiveServiceExtend.VoiceType.YYVOICE) goto L5;
        String r7 = "yyvoic";
    L6:
        r0.h("sfieldtwo", r7);
        i.M(r0);
        return;
    L5:
        r7 = "agora";
        goto L6
    }

    private void wO(boolean r3) {
        e r0 = yO();
        if (r0 == null) goto L9;
        if (r3 == false) goto L6;
        AbsVoiceRoom r4 = r0.a;
        int r1 = 1;
        int r2 = 0;
    L7:
        r4.changeToState(r1, r2);
        return;
    L6:
        r4 = r0.a;
        r1 = 3;
        r2 = 4;
        goto L7
    }

    private void xO(boolean r3, boolean r4) {
        Iterator<AbsVoiceRoom> r0 = this.a.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onNetValidChanged(r3, r4);
        goto L4
    }

    protected static void zO() {
        ((com.yy.hiyo.voice.base.bgpermission.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.bgpermission.b.class)).Nc(com.yy.hiyo.voice.base.bgpermission.a.a());
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.b
    public synchronized e Ia(String r6, @RoomDef$RoomScene int r7, com.yy.hiyo.voice.base.roomvoice.a r8) {
        monitor-enter(this);
        com.yy.base.logger.m.l("RoomModleController", "joinRoom sessionId: %s, type: %d", new Object[]{r6, Integer.valueOf(r7)});     // Catch: Throwable -> L23
        AbsVoiceRoom r0 = this.a.get(r6);     // Catch: Throwable -> L23
        if (r0 == null) goto L6;
    L15:
        r0.roomSceneType = r7;     // Catch: Throwable -> L23
        e r9 = yO();     // Catch: Throwable -> L23
        e r1 = new e(r0, r8);     // Catch: Throwable -> L23
        r0.roomSlots.add(r1);     // Catch: Throwable -> L23
        this.c.add(r1);     // Catch: Throwable -> L23
        r1.a.showWindow++;     // Catch: Throwable -> L23
        if (r9 == null) goto L20;
        AbsVoiceRoom r10 = r9.a;     // Catch: Throwable -> L23
        if (r10 == r0) goto L20;
        r10.changeToState(3, r7);     // Catch: Throwable -> L23
    L20:
        r0.changeToState(1, r7);     // Catch: Throwable -> L23
        monitor-exit(this);
        return r1;
    L6:
        if (r7 != 8) goto L8;
    L13:
        r0 = new MultiplayerRoom(r6, this);     // Catch: Throwable -> L23
    L14:
        this.a.put(r6, r0);     // Catch: Throwable -> L23
        goto L15
    L8:
        if (r7 == 9) goto L13;
        if (r7 == 11) goto L13;
        r0 = new BaseVoiceRoom(r6, this);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public void LJ(IKtvLiveServiceExtend.VoiceType r11) {
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        com.yy.base.logger.m.l("RoomModleController", "net wrok disable", new Object[0]);
        return;
    L6:
        x r0 = (x) getServiceManager().U(x.class);
        com.yy.mediaservice.room.a r3 = r0.Ji();
        if (r3 != null) goto L9;
    L12:
        com.yy.mediaservice.room.a r1 = r0.SE(r11.mSessionId, true);
        String r2 = new String(com.yy.voice.yyvoicemanager.yyvoicesdk.c.a.a(com.yy.appbase.account.b.n(), 600000, null));
        if (r1 == null) goto L18;
        r1.setSceneId(r11.mSceneId);
        r1.C(this.i);
        r1.c0(this.j);
        if (r1.y() == false) goto L17;
        r1.U(1);
        goto L18
    L17:
        r1.K(r2, true, null);
        r1.I(1, 0);
    L18:
        com.yy.voice.yyvoicemanager.d.a.i();
        return;
    L9:
        if (r3.B() == true) goto L12;
        com.yy.base.logger.m.w("RoomModleController", "in channel now!", new Object[0]);
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.b
    public ConcurrentHashMap<Long, UserSpeakStatus> Mm() {
        return this.b;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public synchronized int fE(String r9, boolean r10, boolean r11, IKtvLiveServiceExtend.VoiceType r12) {
        monitor-enter(this);
        yO();     // Catch: Throwable -> L36
        if (r10 == true) goto L6;
        uO(false, r9);     // Catch: Throwable -> L36
        if (getCurrentWindow() == null) goto L23;
        int r1 = getCurrentWindow().getWindowType();     // Catch: Throwable -> L36
        if (this.g <= 0) goto L22;
        vO(r9, r1, (int) ((System.currentTimeMillis() - this.g) / 1000), r12);     // Catch: Throwable -> L36
    L22:
        this.g = 0;     // Catch: Throwable -> L36
    L23:
        if (r12 == null) goto L32;
        com.yy.mediaservice.room.a r13 = ((x) getServiceManager().U(x.class)).SE(r9, false);     // Catch: Throwable -> L36
        if (r13 == null) goto L27;
        r13.exit();     // Catch: Throwable -> L36
    L27:
        com.yy.hiyo.channel.secretcall.a r14 = (com.yy.hiyo.channel.secretcall.a) getServiceManager().U(com.yy.hiyo.channel.secretcall.a.class);     // Catch: Throwable -> L36
        if (r14 == null) goto L32;
        if (r14.XK() == false) goto L32;
        com.yy.base.logger.m.l("RoomModleController", "secret call status:" + r14.XK(), new Object[0]);     // Catch: Throwable -> L36
        Message r15 = Message.obtain();     // Catch: Throwable -> L36
        r15.what = com.yy.appbase.a.p.f;     // Catch: Throwable -> L36
        v.r().v(r15);     // Catch: Throwable -> L36
    L32:
        if (r11 == false) goto L34;
        u.W(new d(this, r10));     // Catch: Throwable -> L36
    L34:
        monitor-exit(this);
        return 0;
    L6:
        if (com.yy.appbase.permission.helper.e.z(getActivity()) == true) goto L11;
        h.i(x0.k(R.string.permission_record_audio_access_instructions), 0, x0.b(R.color.warn_toast_bg), false);     // Catch: Throwable -> L36
        com.yy.base.logger.m.l("RoomModleController", "no promsion for mic", new Object[0]);     // Catch: Throwable -> L36
        u.W(new c(this));     // Catch: Throwable -> L36
        monitor-exit(this);
        return 1;
    L11:
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L16;
        h.c(x0.k(R.string.network_error), 0);     // Catch: Throwable -> L36
        com.yy.base.logger.m.l("RoomModleController", "net wrok disable", new Object[0]);     // Catch: Throwable -> L36
        monitor-exit(this);
        return 5;
    L16:
        uO(true, r9);     // Catch: Throwable -> L36
        this.g = System.currentTimeMillis();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public void gu(AbsVoiceRoom r2) {
        com.yy.hiyo.voice.base.roomvoice.d r0 = this.f;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public boolean hi(String r5) {
        com.yy.base.logger.m.l("RoomModleController", "getMicStatus sessionId=%s,mic_status=%s", new Object[]{r5, Boolean.valueOf(d1.g("mic_status", true))});
        return d1.g("mic_status", true);
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public void l7(AbsVoiceRoom r2, boolean r3) {
        com.yy.hiyo.voice.base.roomvoice.d r0 = this.f;
        if (r0 == null) goto L6;
        r0.g(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.b
    public void m6(e r7, @RoomDef$RoomScene int r8) {
        com.yy.base.logger.m.l("RoomModleController", "leaveRoom type: %d", new Object[]{Integer.valueOf(r8)});
        monitor-enter(this);
        if (r7 != null) goto L40;
    L34:
        com.yy.base.logger.m.d("RoomModleController", "leaveRoom room null", new Object[0]);     // Catch: Throwable -> L37
        monitor-exit(this);     // Catch: Throwable -> L37
        return;
    L40:
        T r0 = r7.a;     // Catch: Throwable -> L37
        if (r0 == 0) goto L34;
        AbsVoiceRoom r1 = this.a.get(r0.mSessionId);     // Catch: Throwable -> L37
        if (r1 != null) goto L11;
    L31:
        com.yy.base.logger.m.d("RoomModleController", "Room is already leave", new Object[0]);     // Catch: Throwable -> L37
        monitor-exit(this);     // Catch: Throwable -> L37
        return;
    L11:
        if (r1 != r7.a) goto L31;
        int r2 = r1.showWindow;     // Catch: Throwable -> L37
        if (r2 <= 0) goto L31;
        r1.showWindow = r2 - 1;     // Catch: Throwable -> L37
        this.c.remove(r7);     // Catch: Throwable -> L37
        if (r1.showWindow != 0) goto L18;
        this.a.remove(r1.mSessionId);     // Catch: Throwable -> L37
    L18:
        e r3 = yO();     // Catch: Throwable -> L37
        if (r3 != null) goto L21;
    L23:
        if (r3 != null) goto L25;
    L27:
        r7.a.changeToState(2, r8);     // Catch: Throwable -> L37
    L28:
        r7.a = null;     // Catch: Throwable -> L37
        monitor-exit(this);     // Catch: Throwable -> L37
        return;
    L25:
        if (r1.equals(r3.a) == false) goto L27;
    L21:
        if (r3.a.equals(r1) == true) goto L23;
        r7.a.changeToState(2, r8);     // Catch: Throwable -> L37
        r3.a.changeToState(1, r8);     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public void mv(AbsVoiceRoom r2, boolean r3) {
        com.yy.hiyo.voice.base.roomvoice.d r0 = this.f;
        if (r0 == null) goto L6;
        r0.e(r2, r3);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        int r0 = r5.a;
        if (r0 != com.yy.framework.core.e.p) goto L8;
        boolean r6 = com.yy.base.utils.network.g.N(g.b);
        boolean r1 = this.d;
        if (r6 == r1) goto L24;
        xO(r1, r6);
        this.d = r6;
        return;
    L24:
        return;
    L8:
        if (r0 != com.yy.framework.core.e.e) goto L13;
        if ((r5.b instanceof Boolean) == false) goto L26;
        com.yy.base.logger.m.l("RoomModleController", "N_FOREGROUND_CHANGE" + ((Boolean) r5.b), new Object[0]);
        wO(((Boolean) r5.b).booleanValue());
        return;
    L26:
        return;
    L13:
        if (r0 != GameNotificationDef.TEAM_GAME_START) goto L16;
        com.yy.base.logger.m.l("RoomModleController", "TEAM_GAME_START", new Object[0]);
        AO(true);
        return;
    L16:
        if (r0 != GameNotificationDef.TEAM_GAME_DESTORY) goto L19;
        com.yy.base.logger.m.l("RoomModleController", "TEAM_GAME_DESTORY", new Object[0]);
        AO(false);
        return;
    L19:
        if (r0 == a0.E) goto L21;
        return;
    L21:
        if ((r5.b instanceof Intent) == false) goto L31;
        com.yy.base.logger.m.l("RoomModleController", "NOTIFICATION_DELETED", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public void nq(AbsVoiceRoom r2) {
        com.yy.hiyo.voice.base.roomvoice.d r0 = this.f;
        if (r0 == null) goto L6;
        r0.n(r2);
        return;
    }

    protected void uO(boolean r7, String r8) {
        if (r7 == false) goto L11;
        boolean r9 = ((com.yy.hiyo.voice.base.bgpermission.b) ServiceManagerProxy.getService(com.yy.hiyo.voice.base.bgpermission.b.class)).pz(com.yy.hiyo.voice.base.bgpermission.a.a(), x0.k(R.string.voice_chatting), x0.k(R.string.notify_click_return));
        this.h = r9;
        if (r9 == false) goto L7;
        return;
    L7:
        if (com.yy.appbase.permission.helper.e.g(this.mContext) == false) goto L9;
        Message r10 = Message.obtain();
        r10.what = com.yy.framework.core.d.MIC_NOTIFYCATION_SHOW;
        r10.obj = r8;
        sendMessage(r10);
        return;
    L9:
        com.yy.base.logger.m.l("RoomModleController", "no notify permission", new Object[0]);
        return;
    L11:
        if (this.h == false) goto L14;
        zO();
        return;
    L14:
        if (com.yy.appbase.permission.helper.e.g(this.mContext) == false) goto L16;
        q1.k(this.mContext).cancel(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        return;
    L16:
        com.yy.base.logger.m.l("RoomModleController", "no notify permission", new Object[0]);
    }

    e yO() {
        if (this.c.size() != 0) goto L7;
        return null;
    L7:
        return this.c.peek();
    }

    @Override // com.yy.hiyo.voice.base.roomvoice.c
    public synchronized void zH() {
        monitor-enter(this);
        com.yy.base.logger.m.l("RoomModleController", "initMicStatus inittime = %s", new Object[]{Long.valueOf(d1.m("mic_status_init_time"))});     // Catch: Throwable -> L8
        if (d1.m("mic_status_init_time") >= s1.m()) goto L6;
        com.yy.base.logger.m.l("RoomModleController", "initMicStatus getStartTimeOfDay = %s", new Object[]{Long.valueOf(s1.m())});     // Catch: Throwable -> L8
        d1.x("mic_status_init_time", System.currentTimeMillis());     // Catch: Throwable -> L8
        d1.u("mic_status", true);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
