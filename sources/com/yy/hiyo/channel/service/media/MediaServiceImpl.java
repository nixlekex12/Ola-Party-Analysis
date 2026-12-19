package com.yy.hiyo.channel.service.media;

import android.app.Activity;
import android.os.SystemClock;
import androidx.annotation.MainThread;
import biz.MediaToken;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.MediaData;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.mediaservice.x;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MediaServiceImpl extends com.yy.hiyo.channel.service.a implements t0 {

    @NotNull
    public static final a E = null;

    @NotNull
    private final d A;

    @NotNull
    private final HashMap<Long, Boolean> B;

    @NotNull
    private final com.yy.mediaservice.rtc.callback.b C;

    @NotNull
    private final e D;

    @NotNull
    private final m d;

    @Nullable
    private Activity f;

    @NotNull
    private final MediaData g;

    @Nullable
    private com.yy.hiyo.channel.service.media.b h;

    @NotNull
    private final HashSet<Long> i;
    private boolean j;

    @Nullable
    private j1 k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private long p;
    private long q;
    private long r;

    @NotNull
    private AtomicInteger s;
    private long t;
    private boolean u;

    @Nullable
    private SoftReference<com.yy.hiyo.channel.base.service.intercepter.a> v;

    @Nullable
    private com.yy.hiyo.channel.base.service.intercepter.b w;

    @NotNull
    private final Runnable x;

    @Nullable
    private SceneAudioConfig y;

    @Nullable
    private SoftReference<com.yy.appbase.permission.helper.a> z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements z0 {
        final /* synthetic */ com.yy.appbase.permission.helper.a a;
        final /* synthetic */ MediaServiceImpl b;

        b(com.yy.appbase.permission.helper.a r1, MediaServiceImpl r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void R(long r4) {
            com.yy.appbase.permission.helper.a r5 = this.a;
            if (r5 == null) goto L5;
            r5.a(new String[0]);
        L5:
            c0 r6 = ServiceManagerProxy.d();
            Intrinsics.e(r6);
            com.hgrouter.service.b r7 = r6.U(x.class);
            Intrinsics.checkNotNullExpressionValue(r7, "getServiceManager()!!.ge…diaComponent::class.java)");
            String r0 = MediaServiceImpl.gi(this.b).e();
            Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
            com.yy.mediaservice.room.a r8 = x.a.a((x) r7, r0, false, 2, null);
            if (r8 == null) goto L8;
            r8.U(1);
        L8:
            MediaServiceImpl.Qi(this.b, true);
        }

        @Override // com.yy.hiyo.channel.base.service.z0
        public void onSuccess() {
            com.yy.appbase.permission.helper.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(new String[0]);
            return;
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ MediaServiceImpl a;
        final /* synthetic */ com.yy.mediaservice.room.a b;
        final /* synthetic */ int c;

        public static final class a implements z0 {
            final /* synthetic */ boolean a;
            final /* synthetic */ com.yy.mediaservice.room.a b;
            final /* synthetic */ MediaServiceImpl c;

            a(boolean r1, com.yy.mediaservice.room.a r2, MediaServiceImpl r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.channel.base.service.z0
            public void R(long r1) {
                if (this.a == false) goto L6;
                this.b.d0(1);
                MediaServiceImpl.Qi(this.c, false);
                return;
            }

            @Override // com.yy.hiyo.channel.base.service.z0
            public void onSuccess() {
            }
        }

        c(MediaServiceImpl r1, com.yy.mediaservice.room.a r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r10) {
            Intrinsics.checkNotNullParameter(r10, "permission");
            SoftReference r0 = MediaServiceImpl.Bi(this.a);
            if (r0 == null) goto L7;
            com.yy.appbase.permission.helper.a r1 = (com.yy.appbase.permission.helper.a) r0.get();
            if (r1 == null) goto L7;
            r1.a(r10);
        L7:
            MediaServiceImpl.Pi(this.a, null);
            com.yy.base.featurelog.d.a("FTVoice", "enablePublishMic but permission denied!", new Object[0]);
            MediaServiceImpl.Qi(this.a, false);
            if (this.c != 0) goto L10;
            int r3 = MediaServiceImpl.gi(this.a).T2().Eb(com.yy.appbase.account.b.n());
            MediaServiceImpl.vi(this.a).a(r3, com.yy.appbase.account.b.n(), false, null, true);
        L10:
            z.i().l(y.a(com.yy.hiyo.channel.service.media.a.a.a()));
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r11) {
            Intrinsics.checkNotNullParameter(r11, "permission");
            SoftReference r0 = MediaServiceImpl.Bi(this.a);
            if (r0 == null) goto L7;
            com.yy.appbase.permission.helper.a r1 = (com.yy.appbase.permission.helper.a) r0.get();
            if (r1 == null) goto L7;
            r1.b(r11);
        L7:
            MediaServiceImpl.Pi(this.a, null);
            boolean r12 = !this.b.R(1);
            this.b.U(1);
            MediaServiceImpl.Qi(this.a, true);
            if (1 != this.c) goto L10;
            MediaServiceImpl.vi(this.a).a(MediaServiceImpl.gi(this.a).T2().Eb(com.yy.appbase.account.b.n()), com.yy.appbase.account.b.n(), true, new a(r12, this.b, this.a), true);
        L10:
            z.i().l(y.a(com.yy.hiyo.channel.service.media.a.a.a()));
        }
    }

    public static final class d implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ MediaServiceImpl a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;

        d(MediaServiceImpl r1, com.yy.hiyo.channel.base.service.j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3) {
            com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@Nullable String r2, @Nullable ChannelPluginData r3) {
            com.yy.hiyo.channel.base.service.plugin.b.b(this, r2, r3);
            long r4 = this.b.q3(r3);
            com.yy.mediaservice.room.a r0 = this.a.N8();
            if (r0 == null) goto L6;
            r0.setSceneId(r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void n9(@Nullable String r3, boolean r4) {
            com.yy.mediaservice.room.a r5 = this.a.N8();
            if (r5 == null) goto L5;
            com.yy.hiyo.channel.base.service.j r0 = this.b;
            r5.setSceneId(r0.q3(r0.R2().yf()));
        L5:
            MediaServiceImpl r6 = this.a;
            com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r3 != null) goto L8;
            String r2 = "";
        L9:
            MediaServiceImpl.fi(r6, r3, r1.tm(r2).R2().yf());
            return;
        L8:
            r2 = r3;
            goto L9
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@Nullable String r6, @Nullable ChannelPluginData r7, @Nullable ChannelPluginData r8) {
            com.yy.mediaservice.room.a r0 = this.a.N8();
            if (r0 == null) goto L5;
            com.yy.hiyo.channel.base.service.j r1 = this.b;
            r0.setSceneId(r1.q3(r1.R2().yf()));
        L5:
            MediaServiceImpl r2 = this.a;
            String r3 = null;
            if (r8 == null) goto L8;
            String r4 = r8.getPluginId();
        L9:
            String r5 = "";
            if (r4 != null) goto L12;
            r4 = "";
        L12:
            MediaServiceImpl.Ri(r2, false, r4);
            MediaServiceImpl r9 = this.a;
            if (r8 == null) goto L15;
            r3 = r8.getPluginId();
        L15:
            if (r3 == null) goto L18;
            r5 = r3;
        L18:
            MediaServiceImpl.Ui(r9, false, true, r5);
            com.yy.base.env.l.s0(r6, 3);
            com.yy.base.env.l.s0(r6, 1);
            MediaServiceImpl.fi(this.a, r6, r7);
            return;
        L8:
            r4 = null;
            goto L9
        }
    }

    public static final class e implements com.yy.mediaservice.room.b {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;

        e(com.yy.hiyo.channel.base.service.j r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.room.b
        public void M7(@NotNull com.yy.mediaservice.room.a r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "room");
            if (r5 != com.yy.mediaservice.room.a.a8.d()) goto L9;
            com.yy.base.logger.m.l("MediaServiceImpl", "joinMultiRoom onJoinChannelSuccess channel %s", new Object[]{this.a});
            com.yy.hiyo.channel.base.service.j r6 = this.a;
            if (r6 == null) goto L7;
            com.yy.hiyo.channel.base.utils.c.c(r6.e()).a("Media Room Join Success:%s", new Object[]{this.a});
            return;
        L7:
            com.yy.hiyo.channel.base.utils.c.c(r6.e()).a("Media Room Join Success", new Object[0]);
            return;
        }
    }

    static {
        E = new a(null);
    }

    public MediaServiceImpl(@NotNull com.yy.hiyo.channel.base.service.j r5, @NotNull com.yy.hiyo.channel.service.data.l r6) {
        Intrinsics.checkNotNullParameter(r5, "channel");
        Intrinsics.checkNotNullParameter(r6, "localGroupDataManager");
        super(r5, r6);
        m r7 = new m();
        this.d = r7;
        this.g = new MediaData();
        this.i = new HashSet();
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = new AtomicInteger(0);
        this.t = -1;
        this.x = new com.yy.hiyo.channel.service.media.d(this);
        r7.c(Eg());
        this.A = new d(this, r5);
        this.B = new HashMap();
        this.C = new MediaServiceImpl$rtcAudioCallback$1(this, r5);
        this.D = new e(r5);
    }

    public static final /* synthetic */ SoftReference Bi(MediaServiceImpl r0) {
        return r0.z;
    }

    private static final void Ej(MediaServiceImpl r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Wj();
    }

    public static final /* synthetic */ HashMap Fi(MediaServiceImpl r0) {
        return r0.B;
    }

    public static final /* synthetic */ void Hi(MediaServiceImpl r0, boolean r1) {
        r0.l = r1;
    }

    private final void Hj() {
        if (this.k == null) goto L6;
        h1 r0 = this.a.T2();
        j1 r1 = this.k;
        Intrinsics.e(r1);
        r0.Q6(r1);
        return;
    }

    public static final /* synthetic */ void Mi(MediaServiceImpl r0, boolean r1) {
        r0.m = r1;
    }

    public static /* synthetic */ void Nh(MediaServiceImpl r0, MediaToken r1) {
        Zj(r0, r1);
    }

    public static final /* synthetic */ void Ni(MediaServiceImpl r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void Pi(MediaServiceImpl r0, SoftReference r1) {
        r0.z = r1;
    }

    public static final /* synthetic */ void Qi(MediaServiceImpl r0, boolean r1) {
        r0.Sj(r1);
    }

    public static final /* synthetic */ void Ri(MediaServiceImpl r0, boolean r1, String r2) {
        r0.Tj(r1, r2);
    }

    private final void Sj(boolean r6) {
        com.yy.base.env.l.q0(this.a.e(), r6);
        com.yy.base.logger.m.l("MediaServiceImpl", "mic change " + r6, new Object[0]);
        com.yy.hiyo.channel.base.service.plugin.a r0 = this.a.R2();
        String r2 = null;
        if (r0 == null) goto L7;
        ChannelPluginData r1 = r0.yf();
        if (r1 == null) goto L7;
        String r3 = r1.getPluginId();
    L8:
        String r4 = "";
        if (r3 != null) goto L11;
        r3 = "";
    L11:
        Tj(r6, r3);
        String r5 = this.a.e();
        if (r6 == false) goto L14;
        com.yy.base.env.l.r0(r5, 3);
    L15:
        if (r6 == true) goto L26;
        com.yy.hiyo.channel.base.service.plugin.a r7 = this.a.R2();
        if (r7 == null) goto L21;
        ChannelPluginData r8 = r7.yf();
        if (r8 == null) goto L21;
        r2 = r8.getPluginId();
    L21:
        if (r2 == null) goto L24;
        r4 = r2;
    L24:
        Uj(false, true, r4);
        com.yy.base.env.l.s0(this.a.e(), 1);
        return;
    L26:
        return;
    L14:
        com.yy.base.env.l.s0(r5, 3);
    L7:
        r3 = null;
        goto L8
    }

    public static /* synthetic */ void Th(MediaServiceImpl r0) {
        Ej(r0);
    }

    private final synchronized void Tj(boolean r9, String r10) {
        monitor-enter(this);
        if (r9 == false) goto L6;
        this.p = SystemClock.elapsedRealtime();     // Catch: Throwable -> L39
    L37:
        monitor-exit(this);
        return;
    L6:
        if (this.p <= 0) goto L37;
        long r0 = SystemClock.elapsedRealtime() - this.p;     // Catch: Throwable -> L39
        this.p = -1;     // Catch: Throwable -> L39
        EnterParam r11 = this.a.v();     // Catch: Throwable -> L39
        String r2 = null;
        if (r11 == null) goto L10;
        com.yy.hiyo.channel.base.bean.j1 r12 = (com.yy.hiyo.channel.base.bean.j1) r11.getExtra("ROOM_LIST_EVENT", null);     // Catch: Throwable -> L39
    L11:
        if (r12 == null) goto L13;
        String r3 = r12.x();     // Catch: Throwable -> L39
    L14:
        if (r3 != null) goto L16;
    L19:
        boolean r4 = true;
    L20:
        if (r4 == false) goto L26;
        EnterParam r5 = this.a.v();     // Catch: Throwable -> L39
        if (r5 == null) goto L25;
        r3 = (String) r5.getExtra("token", "");     // Catch: Throwable -> L39
        if (r3 != null) goto L26;
    L25:
        r3 = "";
    L26:
        String r6 = r3;
        RoomTrack r7 = RoomTrack.INSTANCE;     // Catch: Throwable -> L39
        String r8 = this.a.e();     // Catch: Throwable -> L39
        EnterParam r13 = this.a.v();     // Catch: Throwable -> L39
        if (r13 == null) goto L30;
        String r14 = Integer.valueOf(r13.entry).toString();     // Catch: Throwable -> L39
        if (r14 == null) goto L30;
    L31:
        if (r12 == null) goto L33;
        r2 = r12.u();     // Catch: Throwable -> L39
    L33:
        if (r2 != null) goto L35;
        String r15 = "";
    L36:
        r7.openVoiceTime(r8, r10, r14, r15, String.valueOf(r0), r6);     // Catch: Throwable -> L39
        goto L37
    L35:
        r15 = r2;
    L30:
        r14 = "";
        goto L31
    L16:
        if (r3.length() == 0) goto L19;
        r4 = false;
        goto L20
    L13:
        r3 = null;
        goto L14
    L10:
        r12 = null;
    L39:
        th = move-exception;
        throw th;
    }

    public static final /* synthetic */ void Ui(MediaServiceImpl r0, boolean r1, boolean r2, String r3) {
        r0.Uj(r1, r2, r3);
    }

    private final synchronized void Uj(boolean r10, boolean r11, String r12) {
        monitor-enter(this);
        if (r10 == false) goto L7;
        this.q = SystemClock.elapsedRealtime();     // Catch: Throwable -> L48
    L10:
        if (this.r <= 0) goto L46;
        long r2 = SystemClock.elapsedRealtime() - this.t;     // Catch: Throwable -> L48
        if (r11 == false) goto L14;
    L15:
        EnterParam r13 = this.a.v();     // Catch: Throwable -> L48
        String r14 = null;
        if (r13 == null) goto L18;
        com.yy.hiyo.channel.base.bean.j1 r15 = (com.yy.hiyo.channel.base.bean.j1) r13.getExtra("ROOM_LIST_EVENT", null);     // Catch: Throwable -> L48
    L19:
        if (r15 == null) goto L21;
        String r3 = r15.x();     // Catch: Throwable -> L48
    L22:
        if (r3 != null) goto L24;
    L27:
        boolean r4 = true;
    L28:
        if (r4 == false) goto L34;
        EnterParam r5 = this.a.v();     // Catch: Throwable -> L48
        if (r5 == null) goto L33;
        r3 = (String) r5.getExtra("token", "");     // Catch: Throwable -> L48
        if (r3 != null) goto L34;
    L33:
        r3 = "";
    L34:
        String r8 = r3;
        RoomTrack r6 = RoomTrack.INSTANCE;     // Catch: Throwable -> L48
        String r7 = this.a.e();     // Catch: Throwable -> L48
        EnterParam r9 = this.a.v();     // Catch: Throwable -> L48
        if (r9 == null) goto L38;
        String r16 = Integer.valueOf(r9.entry).toString();     // Catch: Throwable -> L48
        if (r16 == null) goto L38;
    L39:
        String r17 = r16;
        if (r15 == null) goto L42;
        r14 = r15.u();     // Catch: Throwable -> L48
    L42:
        if (r14 != null) goto L44;
        String r18 = "";
    L45:
        r6.speakVoiceTime(r7, r12, r17, r18, String.valueOf(this.r), r8);     // Catch: Throwable -> L48
        this.r = -1;     // Catch: Throwable -> L48
        this.t = SystemClock.elapsedRealtime();     // Catch: Throwable -> L48
        goto L46
    L44:
        r18 = r14;
    L38:
        r16 = "";
        goto L39
    L24:
        if (r3.length() == 0) goto L27;
        r4 = false;
        goto L28
    L21:
        r3 = null;
        goto L22
    L18:
        r15 = null;
        goto L19
    L14:
        if (r2 >= 60000) goto L15;
    L46:
        monitor-exit(this);
        return;
    L7:
        if (this.q <= 0) goto L10;
        this.r += SystemClock.elapsedRealtime() - this.q;     // Catch: Throwable -> L48
        this.q = -1;     // Catch: Throwable -> L48
    L48:
        th = move-exception;
        throw th;
    }

    private final void Vi() {
        if (this.k != null) goto L5;
        this.k = new h(this);
    L5:
        this.a.T2().o2(this.k);
    }

    public static /* synthetic */ void Wh(MediaServiceImpl r0) {
        zj(r0);
    }

    private static final void Yi(MediaServiceImpl r2, List r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L6;
        jk(r2, r3, null, 2, null);
        r2.rj(r3);
        return;
    }

    public static /* synthetic */ void Zh(MediaServiceImpl r0, List r1) {
        Yi(r0, r1);
    }

    private static final void Zj(MediaServiceImpl r5, MediaToken r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l("MediaServiceImpl", "fetchMediaToken onResponse %s", new Object[]{r6});
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.token == null) goto L12;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager()!!.ge…diaComponent::class.java)");
        String r2 = r5.a.e();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.channelId");
        com.yy.mediaservice.room.a r3 = x.a.a((x) r1, r2, false, 2, null);
        if (r3 == null) goto L9;
        r3.updateToken(r6.token.toByteArray());
    L9:
        Long r7 = r6.expire;
        Intrinsics.checkNotNullExpressionValue(r7, "data.expire");
        r5.mj(r7.longValue());
        return;
    }

    public static /* synthetic */ void bi(MediaServiceImpl r0) {
        wj(r0);
    }

    public static /* synthetic */ void ci(MediaServiceImpl r0, Ref$BooleanRef r1, MyChannelControlConfig r2) {
        ij(r0, r1, r2);
    }

    private final void cj(String r6, ChannelPluginData r7) {
        final Ref$BooleanRef r8 = new Ref$BooleanRef();
        com.yy.mediaservice.d r0 = t();
        if (r0 == null) goto L5;
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = r0.l();
    L6:
        com.yy.base.logger.m.l("MediaServiceImpl", "changeAudioAndVideoMute playingCdn:" + r1, new Object[0]);
        boolean r2 = true;
        if (r1 == null) goto L14;
        r8.element = true;
        com.yy.mediaservice.room.a r9 = N8();
        if (r9 == null) goto L11;
        r9.i0();
    L11:
        com.yy.mediaservice.room.a r10 = N8();
        if (r10 == null) goto L29;
        r10.stopAllRemoteVideoStreams(true);
    L29:
        c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L35;
        com.yy.hiyo.channel.base.l r12 = (com.yy.hiyo.channel.base.l) r11.U(com.yy.hiyo.channel.base.l.class);
        if (r12 == null) goto L36;
        r12.SJ(new com.yy.hiyo.channel.service.media.e(this, r8));
        return;
    L36:
        return;
    L35:
        return;
    L14:
        r8.element = false;
        if (r7 != null) goto L17;
    L19:
        r2 = false;
    L20:
        com.yy.mediaservice.room.a r13 = N8();
        if (r2 == false) goto L24;
        if (r13 == null) goto L26;
        r13.L();
    L26:
        com.yy.mediaservice.room.a r14 = N8();
        if (r14 == null) goto L29;
        r14.stopAllRemoteVideoStreams(false);
        goto L29
    L24:
        if (r13 == null) goto L26;
        r13.i0();
        goto L26
    L17:
        if (r7.isParty3D() == true) goto L19;
    L5:
        r1 = null;
        goto L6
    }

    private final void dk(List<m1> r12, com.yy.appbase.permission.helper.a r13) {
        if (p1.E(Eg()) == false) goto L8;
        com.yy.base.featurelog.d.b("FTVoiceRoom", "updateMyMicStatus voiceRoomId为空，锁房？", new Object[0]);
        if (r13 == null) goto L48;
        r13.a(new String[0]);
        return;
    L48:
        return;
    L8:
        int r0 = -1;
        Iterator<m1> r3 = r12.iterator();
        int r4 = 0;
    L10:
        if (r3.hasNext() == false) goto L15;
        int r5 = r4 + 1;
        if (r3.next().b == com.yy.appbase.account.b.n()) goto L13;
        r4 = r5;
        goto L10
    L13:
        r0 = r4;
    L15:
        com.yy.base.featurelog.d.b("FTVoiceRoom", "updateMyMicStatus meIndex=%s", new Object[]{Integer.valueOf(r0)});
        if (r0 >= 0) goto L18;
    L25:
        com.yy.hiyo.channel.base.service.intercepter.b r14 = this.w;
        if (r14 == null) goto L28;
        String r6 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r6, "channel.channelId");
        Boolean r15 = Boolean.valueOf(r14.a(r6));
    L29:
        boolean r16 = com.yy.appbase.extension.a.a(r15);
        if (this.a.t3().Le(com.yy.appbase.account.b.n()) == true) goto L43;
        if (r16 == true) goto L43;
        com.yy.mediaservice.room.a r17 = N8();
        if (r17 != null) goto L35;
    L37:
        boolean r18 = false;
    L38:
        if (r18 == false) goto L42;
        c0 r19 = ServiceManagerProxy.d();
        Intrinsics.e(r19);
        com.hgrouter.service.b r110 = r19.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r110, "getServiceManager()!!.ge…diaComponent::class.java)");
        String r7 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r7, "channel.channelId");
        com.yy.mediaservice.room.a r111 = x.a.a((x) r110, r7, false, 2, null);
        if (r111 == null) goto L42;
        r111.d0(1);
    L42:
        Sj(false);
        goto L43
    L35:
        if (r17.R(1) != true) goto L37;
        r18 = true;
    L43:
        if (r13 == null) goto L52;
        r13.a(new String[0]);
        return;
    L52:
        return;
    L28:
        r15 = null;
        goto L29
    L18:
        if (r0 >= r12.size()) goto L25;
        if (e0.f(r12.get(r0).c) == true) goto L22;
        T8(0, r13);
        return;
    L22:
        if (this.u == true) goto L49;
        p7(0, r13);
        return;
    }

    public static final /* synthetic */ void fi(MediaServiceImpl r0, String r1, ChannelPluginData r2) {
        r0.cj(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j gi(MediaServiceImpl r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean hi(MediaServiceImpl r0) {
        return r0.l;
    }

    private static final void ij(MediaServiceImpl r1, Ref$BooleanRef r2, MyChannelControlConfig r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$mute");
        if (r3.commonConfig.getEnableCompatibleParams() == false) goto L8;
        JSONObject r4 = com.yy.base.utils.json.a.e();
        r4.put("JoinWithSubscribeGroup", !r2.element);
        com.yy.mediaservice.room.a r5 = r1.N8();
        if (r5 == null) goto L9;
        String r6 = r4.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.toString()");
        r5.setParameters(r6);
        return;
    L9:
        return;
    }

    static /* synthetic */ void jk(MediaServiceImpl r0, List r1, com.yy.appbase.permission.helper.a r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.dk(r1, r2);
    }

    public static final /* synthetic */ boolean ki(MediaServiceImpl r0) {
        return r0.m;
    }

    private final void mj(long r6) {
        long r0 = r6 - ((long) 60);
        if (r0 <= 0) goto L7;
        r6 = r0;
    L7:
        if (r6 >= 0) goto L9;
        r6 = 5;
    L9:
        u.Z(this.x);
        u.X(this.x, r6 * ((long) 1000));
    }

    public static final /* synthetic */ boolean oi(MediaServiceImpl r0) {
        return r0.n;
    }

    @MainThread
    private final void rj(List<m1> r7) {
        Iterator<m1> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        m1 r0 = r8.next();
        if (this.i.contains(Long.valueOf(r0.b)) == false) goto L4;
        this.i.remove(Long.valueOf(r0.b));
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        com.hgrouter.service.b r2 = r1.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getServiceManager()!!.ge…diaComponent::class.java)");
        String r3 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.channelId");
        com.yy.mediaservice.room.a r4 = x.a.a((x) r2, r3, false, 2, null);
        if (r4 == null) goto L10;
        r4.E(r0.b, true);
    L10:
        com.yy.base.logger.m.l("MediaServiceImpl", "Unmute " + r0 + ".uid", new Object[0]);
        goto L4
    }

    public static final /* synthetic */ MediaData si(MediaServiceImpl r0) {
        return r0.g;
    }

    public static final /* synthetic */ AtomicInteger ui(MediaServiceImpl r0) {
        return r0.s;
    }

    public static final /* synthetic */ m vi(MediaServiceImpl r0) {
        return r0.d;
    }

    private static final void wj(MediaServiceImpl r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.permission.helper.e.z(r1.xj()) == true) goto L6;
        SeatTrack.INSTANCE.noVoicePermissionShow(r1.a.e());
        return;
    }

    private static final void zj(MediaServiceImpl r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("MediaServiceImpl", "joinMultiRoom:%s intercepted!", new Object[]{r2.a.e()});
    }

    public final void Aj(@NotNull ChannelPluginData r14) {
        Intrinsics.checkNotNullParameter(r14, "pluginData");
        com.yy.hiyo.channel.base.utils.c.c(this.a.e()).a("Media Room pre join", new Object[0]);
        if (this.g.getTokenInfo() == null) goto L25;
        long r2 = this.g.getTokenInfo().a();
        byte[] r0 = this.g.getTokenInfo().b();
        com.yy.base.logger.m.l("MediaServiceImpl", "joinMultiRoom expire %s, roomId %s", new Object[]{Long.valueOf(r2), this.a.e()});
        long r8 = this.a.q3(r14);
        JSONObject r5 = com.yy.base.utils.json.a.e();
        r5.put("PublishAudioToGroup", true);
        c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L14;
        x r11 = (x) r10.U(x.class);
        if (r11 == null) goto L14;
        String r12 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r12, "channel.channelId");
        com.yy.mediaservice.room.a r13 = r11.SE(r12, true);
        if (r13 == null) goto L14;
        r13.c0(this.C);
        r13.C(this.D);
        r13.setSceneId(r8);
        if (r0 != null) goto L13;
        r0 = new byte[0];
    L13:
        r13.K(new String(r0, kotlin.text.b.b), false, r5.toString());
    L14:
        com.yy.hiyo.channel.base.service.plugin.a r1 = this.a.R2();
        if (r1 == null) goto L17;
        r1.Y2(this.A);
    L17:
        SceneAudioConfig r3 = this.y;
        if (r3 == null) goto L20;
        t0.a.c(this, r3, false, 2, null);
    L20:
        mj(r2);
        if (this.h != null) goto L23;
        this.h = new com.yy.hiyo.channel.service.media.b();
    L23:
        com.yy.hiyo.channel.service.media.b r4 = this.h;
        Intrinsics.e(r4);
        r4.d(this.a.e());
        this.j = true;
        this.u = r14.isParty3D();
        com.yy.base.logger.m.l("MediaServiceImpl", "intercept3dAudio:" + this.u, new Object[0]);
        Vi();
        com.yy.hiyo.channel.base.utils.c.c(this.a.e()).a("Media Room Joining", new Object[0]);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @NotNull
    public MediaData E8() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @Nullable
    public com.yy.hiyo.channel.base.service.intercepter.a M7() {
        SoftReference<com.yy.hiyo.channel.base.service.intercepter.a> r0 = this.v;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @Nullable
    public com.yy.mediaservice.room.a N8() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager()!!.ge…diaComponent::class.java)");
        String r2 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.channelId");
        return x.a.a((x) r1, r2, false, 2, null);
    }

    public void Oj(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.f = r2;
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @MainThread
    public void P() {
        com.yy.base.logger.m.l("MediaServiceImpl", "exit room", new Object[0]);
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        com.hgrouter.service.b r2 = r1.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getServiceManager()!!.ge…diaComponent::class.java)");
        String r3 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.channelId");
        String r4 = null;
        com.yy.mediaservice.room.a r5 = x.a.a((x) r2, r3, false, 2, null);
        if (r5 == null) goto L5;
        r5.exit();
    L5:
        this.a.R2().k1(this.A);
        com.yy.hiyo.channel.service.media.b r6 = this.h;
        if (r6 == null) goto L8;
        Intrinsics.e(r6);
        r6.c();
        this.h = null;
    L8:
        this.i.clear();
        this.j = false;
        Hj();
        com.yy.hiyo.channel.base.service.plugin.a r7 = this.a.R2();
        if (r7 == null) goto L13;
        ChannelPluginData r8 = r7.yf();
        if (r8 == null) goto L13;
        String r9 = r8.getPluginId();
    L14:
        String r10 = "";
        if (r9 != null) goto L17;
        r9 = "";
    L17:
        Tj(false, r9);
        com.yy.hiyo.channel.base.service.plugin.a r11 = this.a.R2();
        if (r11 == null) goto L22;
        ChannelPluginData r12 = r11.yf();
        if (r12 == null) goto L22;
        r4 = r12.getPluginId();
    L22:
        if (r4 == null) goto L25;
        r10 = r4;
    L25:
        Uj(false, true, r10);
        com.yy.base.env.l.s0(this.a.e(), 3);
        com.yy.base.env.l.s0(this.a.e(), 1);
        this.q = -1;
        this.s.set(0);
        this.r = -1;
        this.p = -1;
        this.t = -1;
        return;
    L13:
        r9 = null;
        goto L14
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void T8(int r12, @Nullable com.yy.appbase.permission.helper.a r13) {
        if (ServiceManagerProxy.d() == null) goto L24;
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        if (r1.U(x.class) == null) goto L24;
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        com.hgrouter.service.b r3 = r2.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r3, "getServiceManager()!!.ge…diaComponent::class.java)");
        String r5 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        com.yy.mediaservice.room.a r4 = x.a.a((x) r3, r5, false, 2, null);
        if (r4 == null) goto L10;
        boolean r6 = r4.R(1);
    L11:
        com.yy.base.logger.m.l("MediaServiceImpl", "disablePublishMic enabled: " + r6 + ", optFrom: " + r12, new Object[0]);
        if (r6 == false) goto L21;
        c0 r7 = ServiceManagerProxy.d();
        Intrinsics.e(r7);
        com.hgrouter.service.b r0 = r7.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getServiceManager()!!.ge…diaComponent::class.java)");
        String r8 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r8, "channel.channelId");
        com.yy.mediaservice.room.a r9 = x.a.a((x) r0, r8, false, 2, null);
        if (r9 == null) goto L16;
        r9.d0(1);
    L16:
        Sj(false);
        if (1 != r12) goto L19;
        this.d.a(this.a.T2().Eb(com.yy.appbase.account.b.n()), com.yy.appbase.account.b.n(), false, new b(r13, this), true);
        return;
    L19:
        if (r13 == null) goto L29;
        r13.a(new String[0]);
        return;
    L29:
        return;
    L21:
        if (r13 == null) goto L31;
        r13.a(new String[0]);
        return;
    L31:
        return;
    L10:
        r6 = true;
    L24:
        com.yy.base.logger.m.l("MediaServiceImpl", "disablePublishMic but service null", new Object[0]);
        if (r13 == null) goto L32;
        r13.a(new String[0]);
        return;
    }

    public void Wj() {
        com.yy.base.logger.m.l("MediaServiceImpl", "updateMediaToken", new Object[0]);
        this.d.b(this.a.e(), new g(this));
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void a3(@Nullable com.yy.hiyo.channel.base.service.intercepter.a r2) {
        if (r2 != null) goto L4;
        SoftReference<com.yy.hiyo.channel.base.service.intercepter.a> r3 = null;
    L5:
        this.v = r3;
        return;
    L4:
        r3 = new SoftReference(r2);
        goto L5
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void a6(@Nullable com.yy.appbase.permission.helper.a r5) {
        com.yy.base.logger.m.l("MediaServiceImpl", "resumeRemoteAudio", new Object[0]);
        this.u = false;
        dk(r.X0(this.a.T2().E()), r5);
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void d9(@NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        SoftReference<com.yy.hiyo.channel.base.service.intercepter.a> r0 = this.v;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.intercepter.a r1 = r0.get();
    L6:
        if (r1 == null) goto L8;
        boolean r2 = r1.c(this.a, new f(this));
    L9:
        if (r2 == true) goto L12;
        Aj(r4);
        return;
    L12:
        return;
    L8:
        r2 = false;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void f4(long r9, boolean r11, @Nullable z0 r12) {
        int r2 = this.a.T2().Eb(r9);
        this.d.a(r2, r9, r11, r12, false);
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @Nullable
    public com.yy.mediaservice.g h() {
        com.yy.mediaservice.room.a r0 = N8();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.h();
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        u.Y(this.x);
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void p7(int r7, @Nullable com.yy.appbase.permission.helper.a r8) {
        com.yy.base.logger.m.l("MediaServiceImpl", "enablePublishMic , optForm: " + r7, new Object[0]);
        long r4 = com.yy.appbase.account.b.n();
        if (this.a.T2().Eb(r4) > 0) goto L11;
        if (this.a.T2().g6().isInOtherSeat(r4) == true) goto L11;
        com.yy.base.logger.m.d("MediaServiceImpl", "enablePublishMic but me not in seat!", new Object[0]);
        if (r8 == null) goto L38;
        r8.a(new String[0]);
        return;
    L38:
        return;
    L11:
        if (e0.e(this.a.T2().H(r4)) == true) goto L13;
    L20:
        c0 r0 = ServiceManagerProxy.d();
        com.yy.mediaservice.room.a r2 = null;
        if (r0 == null) goto L25;
        x r1 = (x) r0.U(x.class);
        if (r1 == null) goto L25;
        String r5 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        r2 = x.a.a(r1, r5, false, 2, null);
    L25:
        if (r2 != null) goto L31;
        com.yy.base.logger.m.l("MediaServiceImpl", "enablePublishMic but service null", new Object[0]);
        if (r8 == null) goto L40;
        r8.a(new String[0]);
        return;
    L40:
        return;
    L31:
        if (r2.R(1) == false) goto L36;
        com.yy.base.logger.m.l("MediaServiceImpl", "enablePublishMic but 这里有异步逻辑", new Object[0]);
        if (r8 == null) goto L41;
        r8.a(new String[0]);
        return;
    L41:
        return;
    L36:
        u.r(new com.yy.hiyo.channel.service.media.c(this), 1000);
        this.z = new SoftReference(r8);
        com.yy.appbase.permission.helper.e.J(xj(), new c(this, r2, r7));
        return;
    L13:
        if (this.a.t3().O(com.yy.appbase.account.b.n()) == true) goto L20;
        if (this.a.t3().N() == true) goto L20;
        com.yy.base.logger.m.d("MediaServiceImpl", "enablePublishMic but me is forbidden!", new Object[0]);
        if (r8 == null) goto L39;
        r8.a(new String[0]);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @Nullable
    public SceneAudioConfig pc() {
        return this.y;
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @Nullable
    public com.yy.mediaservice.c s() {
        com.yy.mediaservice.room.a r0 = N8();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.s();
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void sf(@Nullable com.yy.hiyo.channel.base.service.intercepter.b r1) {
        this.w = r1;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r2, @NotNull ChannelDetailInfo r3, @NotNull com.yy.hiyo.channel.base.bean.x r4) {
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.sh(r2, r3, r4);
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = false;
        this.g.setTokenInfo(r4.a);
        ChannelPluginData r5 = r4.b;
        if (r5 != null) goto L5;
        r5 = this.a.R2().yf();
    L5:
        Intrinsics.checkNotNullExpressionValue(r5, "data?.pluginData ?: chan…uginService.curPluginData");
        d9(r5);
        if (r2 == true) goto L8;
        return;
    L8:
        if (r4.b.isVideoMode() == false) goto L14;
        com.yy.mediaservice.room.a r6 = N8();
        if (r6 == null) goto L15;
        r6.a0();
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @Nullable
    public com.yy.mediaservice.d t() {
        com.yy.mediaservice.room.a r0 = N8();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.t();
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    @Nullable
    public com.yy.mediaservice.f v() {
        com.yy.mediaservice.room.a r0 = N8();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.v();
    }

    @Override // com.yy.hiyo.channel.base.service.t0
    public void xd(@NotNull SceneAudioConfig r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "config");
        this.y = r6;
        c0 r0 = ServiceManagerProxy.c();
        if (r0 == null) goto L10;
        x r1 = (x) r0.U(x.class);
        if (r1 == null) goto L11;
        String r2 = this.a.e();
        Intrinsics.checkNotNullExpressionValue(r2, "channel\n            .channelId");
        com.yy.mediaservice.room.a r3 = x.a.a(r1, r2, false, 2, null);
        if (r3 == null) goto L12;
        r3.setRoomMode(r6.getRoomMode());
        r3.I(r6.getProfile(), r6.getCommuteMode());
        JSONObject r8 = com.yy.base.utils.json.a.e();
        r8.put("EnableAecQualityFirst", r7);
        String r9 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "obtainJSONObject().apply…\n            }.toString()");
        r3.setParameters(r9);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void xh() {
        P();
        super.xh();
    }

    @Nullable
    public final Activity xj() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void zh(@NotNull EnterParam r2) {
        Intrinsics.checkNotNullParameter(r2, "enterParam");
    }
}
