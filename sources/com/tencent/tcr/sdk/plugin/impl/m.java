package com.tencent.tcr.sdk.plugin.impl;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tencent.tcr.sdk.api.AsyncCallback;
import com.tencent.tcr.sdk.api.AudioSink;
import com.tencent.tcr.sdk.api.CustomDataChannel;
import com.tencent.tcr.sdk.api.Gamepad;
import com.tencent.tcr.sdk.api.Keyboard;
import com.tencent.tcr.sdk.api.Mouse;
import com.tencent.tcr.sdk.api.TcrSession;
import com.tencent.tcr.sdk.api.TcrSessionConfig;
import com.tencent.tcr.sdk.api.TouchScreen;
import com.tencent.tcr.sdk.api.data.CursorImageInfo;
import com.tencent.tcr.sdk.api.data.CursorState;
import com.tencent.tcr.sdk.api.data.MultiUser;
import com.tencent.tcr.sdk.api.data.MultiUserSeatInfo;
import com.tencent.tcr.sdk.api.data.RemoteDesktopInfo;
import com.tencent.tcr.sdk.api.data.RoleApplyInfo;
import com.tencent.tcr.sdk.api.data.ScreenConfig;
import com.tencent.tcr.sdk.api.data.StatsInfo;
import com.tencent.tcr.sdk.api.view.TcrRenderView;
import com.tencent.tcr.sdk.plugin.bean.AckGuestApplyResp;
import com.tencent.tcr.sdk.plugin.bean.AckMicStatus;
import com.tencent.tcr.sdk.plugin.bean.AckSyncSeatInfoResp;
import com.tencent.tcr.sdk.plugin.bean.ApplySeatChangeAck;
import com.tencent.tcr.sdk.plugin.bean.AutoLoginResp;
import com.tencent.tcr.sdk.plugin.bean.ClientMediaAck;
import com.tencent.tcr.sdk.plugin.bean.CursorAck;
import com.tencent.tcr.sdk.plugin.bean.CursorData;
import com.tencent.tcr.sdk.plugin.bean.CursorStateResponse;
import com.tencent.tcr.sdk.plugin.bean.CursorStyle;
import com.tencent.tcr.sdk.plugin.bean.DesktopRes;
import com.tencent.tcr.sdk.plugin.bean.DisconnectResponse;
import com.tencent.tcr.sdk.plugin.bean.EventBase;
import com.tencent.tcr.sdk.plugin.bean.GamePadAxis;
import com.tencent.tcr.sdk.plugin.bean.GamePadEvent;
import com.tencent.tcr.sdk.plugin.bean.GamePadTrigger;
import com.tencent.tcr.sdk.plugin.bean.HeartBeatRequest;
import com.tencent.tcr.sdk.plugin.bean.HeartBeatResponse;
import com.tencent.tcr.sdk.plugin.bean.KeyBoardEvent;
import com.tencent.tcr.sdk.plugin.bean.KmRemoteDeviceEnv;
import com.tencent.tcr.sdk.plugin.bean.MetricSigKey;
import com.tencent.tcr.sdk.plugin.bean.MicStatusResp;
import com.tencent.tcr.sdk.plugin.bean.MouseDeltaMove;
import com.tencent.tcr.sdk.plugin.bean.MouseKey;
import com.tencent.tcr.sdk.plugin.bean.MouseMove;
import com.tencent.tcr.sdk.plugin.bean.MouseScroll;
import com.tencent.tcr.sdk.plugin.bean.PasteTextConfig;
import com.tencent.tcr.sdk.plugin.bean.RttDetection;
import com.tencent.tcr.sdk.plugin.bean.SdkConfig;
import com.tencent.tcr.sdk.plugin.bean.SeatChangeAck;
import com.tencent.tcr.sdk.plugin.bean.SeatChangeResp;
import com.tencent.tcr.sdk.plugin.bean.ServerMediaAck;
import com.tencent.tcr.sdk.plugin.bean.ServerSession;
import com.tencent.tcr.sdk.plugin.bean.SoftwareDecoding;
import com.tencent.tcr.sdk.plugin.bean.StreamProfileConfig;
import com.tencent.tcr.sdk.plugin.bean.SvEvent;
import com.tencent.tcr.sdk.plugin.bean.SwitchIme;
import com.tencent.tcr.sdk.plugin.bean.TouchEvent;
import com.tencent.tcr.sdk.plugin.bean.VideoProfile;
import com.tencent.tcr.sdk.plugin.bean.VideoTransConfig;
import com.tencent.tcr.sdk.plugin.webrtc.b0;
import com.tencent.tcr.sdk.plugin.webrtc.s;
import com.tencent.tcr.sdk.plugin.webrtc.t;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.twebrtc.SessionDescription;
import org.twebrtc.VideoSink;

/* JADX INFO: loaded from: classes4.dex */
public class m implements com.tencent.tcr.sdk.plugin.webrtc.l.j, com.tencent.tcr.sdk.hide.i, Gamepad, Mouse, Keyboard, TouchScreen {
    public static final com.tencent.tcr.sdk.hide.g<Float> x = null;
    public final TcrSessionConfig a;
    public final String b;
    public volatile ServerSession c;
    public boolean d;
    public WeakReference<TcrRenderView> e;
    public volatile RemoteDesktopInfo f;
    public final Map<String, Bitmap> g;

    @NonNull
    public com.tencent.tcr.sdk.plugin.webrtc.l h;

    @NonNull
    public final com.tencent.tcr.sdk.plugin.impl.c i;
    public final Vector<TcrSession.Observer> j;
    public ScheduledFuture<?> k;
    public volatile String l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile VideoProfile o;
    public final Map<String, Float> p;
    public final com.tencent.tcr.sdk.plugin.manager.h q;
    public final Observer r;
    public final byte[] s;
    public volatile j t;
    public volatile boolean u;
    public long v;
    public KmRemoteDeviceEnv w;

    public class a implements com.tencent.tcr.sdk.plugin.impl.c.e<SeatChangeAck> {
        public final /* synthetic */ AsyncCallback a;

        public a(m r1, AsyncCallback r2) {
            this.a = r2;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a() {
            AsyncCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFailure(100010, "timeout");
            return;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a(SeatChangeAck r2, String r3) {
            SeatChangeResp r4 = (SeatChangeResp) com.tencent.tcr.sdk.plugin.utils.b.a(r3, SeatChangeResp.class, true);
            if (r4 != null) goto L7;
            com.tencent.component.utils.d.b("TcrSessionImpl", "changeSeat() onResponse() fromJson fail.");
            AsyncCallback r5 = this.a;
            if (r5 == null) goto L16;
            r5.onFailure(100013, "rsp parse error");
            return;
        L16:
            return;
        L7:
            int r6 = r4.code;
            if (r6 != 0) goto L12;
            AsyncCallback r7 = this.a;
            if (r7 == null) goto L18;
            r7.onSuccess(null);
            return;
        L18:
            return;
        L12:
            Pair<Integer, String> r8 = com.tencent.tcr.sdk.plugin.impl.g.a(r6);
            AsyncCallback r9 = this.a;
            int r0 = ((Integer) r8.first).intValue();
            String r10 = (String) r8.second;
            if (r9 == null) goto L20;
            r9.onFailure(r0, r10);
            return;
        }
    }

    public class b implements com.tencent.tcr.sdk.plugin.impl.c.e<ApplySeatChangeAck> {
        public final /* synthetic */ AsyncCallback a;

        public b(m r1, AsyncCallback r2) {
            this.a = r2;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a() {
            AsyncCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFailure(100010, "timeout");
            return;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a(ApplySeatChangeAck r2, String r3) {
            SeatChangeResp r4 = (SeatChangeResp) com.tencent.tcr.sdk.plugin.utils.b.a(r3, SeatChangeResp.class, true);
            if (r4 != null) goto L7;
            com.tencent.component.utils.d.b("TcrSessionImpl", "applyChangeSeat() onResponse() fromJson fail.");
            AsyncCallback r5 = this.a;
            if (r5 == null) goto L16;
            r5.onFailure(100013, "rsp parse error");
            return;
        L16:
            return;
        L7:
            int r6 = r4.code;
            if (r6 != 0) goto L12;
            AsyncCallback r7 = this.a;
            if (r7 == null) goto L18;
            r7.onSuccess(null);
            return;
        L18:
            return;
        L12:
            Pair<Integer, String> r8 = com.tencent.tcr.sdk.plugin.impl.g.a(r6);
            AsyncCallback r9 = this.a;
            int r0 = ((Integer) r8.first).intValue();
            String r10 = (String) r8.second;
            if (r9 == null) goto L20;
            r9.onFailure(r0, r10);
            return;
        }
    }

    public class c implements com.tencent.tcr.sdk.plugin.impl.c.e<AckMicStatus> {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ AsyncCallback c;

        public c(m r1, String r2, int r3, AsyncCallback r4) {
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a() {
            AsyncCallback r0 = this.c;
            if (r0 == null) goto L6;
            r0.onFailure(100010, "timeout");
            return;
        }

        @Override // com.tencent.tcr.sdk.plugin.impl.c.e
        public void a(AckMicStatus r4, String r5) {
            com.tencent.component.utils.d.a("TcrSessionImpl", this.a + " setMicMute to " + this.b + " result:" + r5);
            MicStatusResp r6 = (MicStatusResp) com.tencent.tcr.sdk.plugin.utils.b.a(r5, MicStatusResp.class, true);
            if (r6 != null) goto L7;
            com.tencent.component.utils.d.b("TcrSessionImpl", "setMicMute() onResponse() fromJson fail.");
            AsyncCallback r7 = this.c;
            int r8 = 100013;
            if (r7 == null) goto L24;
            String r0 = "rsp parse error";
        L22:
            r7.onFailure(r8, r0);
            return;
        L24:
            return;
        L7:
            int r9 = r6.code;
            if (r9 != 0) goto L13;
            AsyncCallback r10 = this.c;
            if (r10 == null) goto L25;
            r10.onSuccess(null);
            return;
        L25:
            return;
        L13:
            if (r9 != 1002) goto L15;
            Pair r11 = new Pair(101002, "Only host user can call setMicMute() for others.");
        L19:
            AsyncCallback r12 = this.c;
            int r1 = ((Integer) r11.first).intValue();
            String r13 = (String) r11.second;
            if (r12 == null) goto L27;
            r0 = r13;
            r7 = r12;
            r8 = r1;
            goto L22
        L27:
            return;
        L15:
            if (r9 == 1004) goto L17;
            r11 = new Pair(100012, "Unknown error.");
            goto L19
        L17:
            r11 = new Pair(101004, "No such user, wrong userId.");
            goto L19
        }
    }

    public class d implements Observer {
        public final /* synthetic */ m a;

        public d(m r1) {
            this.a = r1;
        }

        @Override // java.util.Observer
        public void update(Observable r43, Object r44) {
            com.tencent.tcr.sdk.plugin.constant.b r0 = (com.tencent.tcr.sdk.plugin.constant.b) r44;
            com.tencent.tcr.sdk.plugin.manager.c r2 = com.tencent.tcr.sdk.plugin.manager.c.b.a;
            long r3 = r0.a();
            monitor-enter(r2);
        L52:
            th = move-exception;
            throw th;
        L5:
            if (r2.a.size() == 0) goto L41;
            r2.e = r3;     // Catch: Throwable -> L52
            if (r2.b != 0) goto L10;
        L11:
            r2.b = System.currentTimeMillis();     // Catch: Throwable -> L52
            int r4 = 0;
        L13:
            if (r4 >= r2.a.size()) goto L39;
            com.tencent.tcr.sdk.plugin.manager.c.a r5 = r2.a.get(r4);     // Catch: Throwable -> L52
            monitor-enter(r2);     // Catch: Throwable -> L52
            if (r2.c == true) goto L19;
        L33:
            monitor-exit(r2);     // Catch: Throwable -> L52
            r4 = r4 + 1;     // Catch: Throwable -> L52
            goto L13
        L19:
            if (r2.d == true) goto L33;
            long r10 = r2.e;     // Catch: Throwable -> L35
            if (r10 >= 0) goto L24;
        L32:
            r5.a = 0;     // Catch: Throwable -> L35
            goto L33
        L24:
            if (r10 > r5.b) goto L32;
            int r6 = r5.a + 1;     // Catch: Throwable -> L35
            r5.a = r6;     // Catch: Throwable -> L35
            if (r6 < r5.c) goto L33;
            com.tencent.component.utils.d.g("LowFpsDetector", "low frame rate in " + r5.a + " seconds");     // Catch: Throwable -> L35
            g r7 = (g) r5.d;     // Catch: Throwable -> L35
            if (r7.a.d() == false) goto L30;
            com.tencent.component.utils.d.a("TcrSessionImpl", "initLowFpsDetector() onEvent() mState=" + r7.a.t + " mIsDataChannelOpen=" + r7.a.u);     // Catch: Throwable -> L35
        L31:
            com.tencent.component.utils.d.a("LowFpsDetector", "连续" + r5.c + "s帧率低于" + r5.b);     // Catch: Throwable -> L35
            goto L32
        L30:
            r7.a.a(TcrSession.Event.CLIENT_LOW_FPS, "");     // Catch: Throwable -> L35
            goto L31
        L35:
            th = move-exception;
            throw th;     // Catch: Throwable -> L52
        L39:
            if (r2.e != 0) goto L41;
            com.tencent.component.utils.d.l("LowFpsDetector", "fps is zero");     // Catch: Throwable -> L52
            goto L41
        L10:
            if ((System.currentTimeMillis() - r2.b) >= 1000) goto L11;
        L41:
            monitor-exit(r2);
            com.tencent.tcr.sdk.plugin.manager.g.e.a.a(r0.b());
            m r8 = this.a;
            r8.getClass();
            r8.a(TcrSession.Event.CLIENT_STATS, new StatsInfo(r0.e, r0.f, r0.a(), r0.w, r0.k, r0.C, r0.l, r0.D, r0.t, r0.p, r0.G, r0.H, r0.P, r0.q, r0.m, r0.n, r0.o, r0.x, r0.L));
            m r9 = this.a;
            if (r9.d == true) goto L45;
            HeartBeatRequest r11 = new HeartBeatRequest();
            r11.timestamp = System.currentTimeMillis();
            r11.fps = String.valueOf(r0.a());
            r11.rtt = r0.h;
            r11.delay = String.valueOf(r0.M);
            r11.cpu = r0.e;
            r11.connectTime = r0.d;
            r11.bitrate = String.format(Locale.ENGLISH, "%.2f", new Object[]{Double.valueOf(r0.k * 1.0d)});
            r11.packetLost = String.valueOf(r0.p);
            r11.packetReceived = String.valueOf(r0.q);
            r11.nack = String.valueOf(r0.x);
            r11.gpu = r0.f;
            r11.inputDelay = r0.g;
            r11.rttDetect = new RttDetection();
            r9.i.a("hb", com.tencent.tcr.sdk.plugin.utils.b.a.u(r11));
        L45:
            ServerSession r12 = this.a.c;
            if (com.tencent.tcr.sdk.plugin.debug.b.a != null) goto L48;
            com.tencent.tcr.sdk.plugin.debug.b.a r13 = null;
        L49:
            if (r13 == null) goto L59;
            int r14 = com.tencent.tcr.sdk.plugin.debug.b.a.j;
            com.tencent.component.utils.k.c(new com.tencent.tcr.sdk.plugin.debug.a(r13, r0, r12));
            return;
        L59:
            return;
        L48:
            r13 = com.tencent.tcr.sdk.plugin.debug.b.a.get();
            goto L49
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ m b;

        public e(m r1, long r2, long r4) {
            this.b = r1;
            this.a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.d() == true) goto L7;
            com.tencent.component.utils.d.k("TcrSessionImpl", "IDleDetector !notifyEvent. mState=" + this.b.t + " mIsDataChannelOpen=" + this.b.u);
            return;
        L7:
            if ((SystemClock.elapsedRealtime() - this.b.v) >= 5000) goto L10;
            com.tencent.component.utils.d.k("TcrSessionImpl", "IDleDetector !notifyEvent for just connected");
            return;
        L10:
            com.tencent.component.utils.d.k("TcrSessionImpl", "IDleDetector notifyEvent");
            this.b.a(TcrSession.Event.CLIENT_IDLE, Long.valueOf(this.a));
        }
    }

    public class f implements com.tencent.tcr.sdk.plugin.impl.c.d {
        public final /* synthetic */ m a;

        public f(m r1) {
            this.a = r1;
        }

        public void a(@NonNull String r14, @NonNull Object r15) {
            if (this.a.t != j.f) goto L6;
            com.tencent.component.utils.d.l("TcrSessionImpl", "onPushMessage() mState=CLOSED. label=" + r14 + " msg=" + r15);
            return;
        L6:
            r14.getClass();
            byte r1 = 5;
            byte r4 = 4;
            boolean r9 = false;
            switch(r14.hashCode()) {
                case -549618719: goto L30;
                case 3169: goto L26;
                case 3322: goto L22;
                case 3426: goto L18;
                case 96393: goto L14;
                case 114287: goto L10;
                default: goto L8;
            };
        L8:
            byte r0 = -1;
        L33:
            switch(r0) {
                case 0: goto L156;
                case 1: goto L141;
                case 2: goto L114;
                case 3: goto L103;
                case 4: goto L156;
                case 5: goto L36;
                default: goto L34;
            };
        L34:
            String r16 = "onPushMessage() unknown label=" + r14 + " msg=" + r15;
        L35:
            com.tencent.component.utils.d.b("TcrSessionImpl", r16);
            return;
        L36:
            m r17 = this.a;
            String r18 = (String) r15;
            r17.getClass();
            SvEvent r2 = (SvEvent) com.tencent.tcr.sdk.plugin.utils.b.a(r18, SvEvent.class, true);
            if (r2 != null) goto L39;
        L102:
            StringBuilder r19 = new StringBuilder();
            String r3 = "onReceiveSvrMsg() SvEvent parse fail. msg=";
        L144:
            r19.append(r3);
            r19.append(r18);
        L145:
            String r110 = r19.toString();
        L159:
            com.tencent.component.utils.d.l("TcrSessionImpl", r110);
            return;
        L39:
            if (TextUtils.isEmpty(r2.type) == true) goto L102;
            com.google.gson.m r5 = r2.data;
            if (r5 == null) goto L102;
            r18 = r5.toString();
            String r6 = r2.type;
            r6.getClass();
            switch(r6.hashCode()) {
                case -1592875422: goto L78;
                case -896723856: goto L74;
                case -46599975: goto L70;
                case 564490880: goto L66;
                case 566560110: goto L62;
                case 752886970: goto L59;
                case 1060760675: goto L55;
                case 1769996535: goto L51;
                case 2006127646: goto L47;
                default: goto L45;
            };
        L45:
            r1 = -1;
        L81:
            switch(r1) {
                case 0: goto L98;
                case 1: goto L96;
                case 2: goto L92;
                case 3: goto L91;
                case 4: goto L90;
                case 5: goto L86;
                case 6: goto L85;
                case 7: goto L84;
                case 8: goto L83;
                default: goto L82;
            };
        L82:
            String r111 = "onReceiveSvrMsg() not handle. type =" + r6;
        L185:
            com.tencent.component.utils.d.a("TcrSessionImpl", r111);
            return;
        L83:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveSvrMsg() HitInput =" + r18);
            TcrSession.Event r7 = TcrSession.Event.INPUT_STATE_CHANGE;
        L97:
            r17.a(r7, r18);
            return;
        L84:
            r7 = TcrSession.Event.ARCHIVE_SAVE_STATUS;
            goto L97
        L85:
            r7 = TcrSession.Event.GAME_START_COMPLETE;
            goto L97
        L86:
            Object r8 = (ScreenConfig) com.tencent.tcr.sdk.plugin.utils.b.a(r18, ScreenConfig.class, true);
            if (r8 != null) goto L89;
            r19 = new StringBuilder();
            r3 = "onReceiveSvrMsg() EventScreenConfig fromJson fail. data=";
            goto L144
        L89:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveSvrMsg() EventScreenConfig =" + r18);
            com.tencent.tcr.sdk.plugin.manager.g.e.a.a("screen config:" + r18);
            TcrSession.Event r112 = TcrSession.Event.SCREEN_CONFIG_CHANGE;
        L155:
            r17.a(r112, r8);
            return;
        L90:
            r7 = TcrSession.Event.ARCHIVE_LOAD_STATUS;
            goto L97
        L91:
            r7 = TcrSession.Event.GAME_PROCESS_STOPPED;
            goto L97
        L92:
            AutoLoginResp r10 = (AutoLoginResp) com.tencent.tcr.sdk.plugin.utils.b.a(r18, AutoLoginResp.class, true);
            if (r10 != null) goto L95;
            r19 = new StringBuilder();
            r3 = "onReceiveSvrMsg() AutoLoginResp fromJson fail. data=";
            goto L144
        L95:
            r112 = TcrSession.Event.START_AUTO_LOGIN;
            r8 = Integer.valueOf(r10.status);
            goto L155
        L96:
            r7 = TcrSession.Event.INPUT_STATUS_CHANGED;
            goto L97
        L98:
            MetricSigKey r113 = (MetricSigKey) com.tencent.tcr.sdk.plugin.utils.b.a(r18, MetricSigKey.class, true);
            if (r113 != null) goto L101;
            r19 = new StringBuilder();
            r3 = "onReceiveSvrMsg() MetricSigKey fromJson fail. data=";
            goto L144
        L101:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveSvrMsg() sigKey=" + r113.sigKey);
            com.tencent.tcr.sdk.plugin.manager.g.e.a.b = r113.sigKey;
            return;
        L47:
            if (r6.equals("hit_input") == false) goto L45;
            r1 = 8;
            goto L81
        L51:
            if (r6.equals("archive_save_status") == false) goto L45;
            r1 = 7;
            goto L81
        L55:
            if (r6.equals("game_start_complete") == false) goto L45;
            r1 = 6;
            goto L81
        L59:
            if (r6.equals("screen_config_change") == true) goto L81;
        L62:
            if (r6.equals("archive_load_status") == false) goto L45;
            r1 = 4;
            goto L81
        L66:
            if (r6.equals("game_stopped") == false) goto L45;
            r1 = 3;
            goto L81
        L70:
            if (r6.equals("auto_login") == false) goto L45;
            r1 = 2;
            goto L81
        L74:
            if (r6.equals("client_input_status_changed") == false) goto L45;
            r1 = 1;
            goto L81
        L78:
            if (r6.equals("metric_sig_key") == false) goto L45;
            r1 = 0;
            goto L81
        L103:
            m r114 = this.a;
            r18 = (String) r15;
            r114.getClass();
            KmRemoteDeviceEnv r11 = (KmRemoteDeviceEnv) com.tencent.tcr.sdk.plugin.utils.b.a(r18, KmRemoteDeviceEnv.class, false);
            if (r11 != null) goto L106;
            r19 = new StringBuilder();
            r3 = "onReceiveKmMsg() not handled. data=";
            goto L144
        L106:
            if (r11.equals(r114.w) == true) goto L260;
            r114.w = r11;
            if (r11.isValid() == false) goto L111;
            int r12 = t.h;
            t r13 = t.a.a;
            r13.b.e = r11.cpu;
            r13.b.f = r11.gpu;
            r114.f = new RemoteDesktopInfo(r11.cursorShowing, r11.left, r11.top, r11.width, r11.height);
            r114.a(TcrSession.Event.REMOTE_DESKTOP_INFO, r114.f);
        L111:
            StringBuilder r115 = new StringBuilder();
            String r20 = "onReceiveKmMsg() handled. KmPcEnv data=";
        L112:
            r115.append(r20);
            r115.append(r18);
            com.tencent.component.utils.d.k("TcrSessionImpl", r115.toString());
            return;
        L260:
            return;
        L114:
            m r116 = this.a;
            r18 = (String) r15;
            r116.getClass();
            HeartBeatResponse r21 = (HeartBeatResponse) com.tencent.tcr.sdk.plugin.utils.b.a(r18, HeartBeatResponse.class, true);
            if (r21 != null) goto L117;
        L122:
            boolean r22 = false;
        L123:
            if (r22 == true) goto L261;
            DisconnectResponse r23 = (DisconnectResponse) com.tencent.tcr.sdk.plugin.utils.b.a(r18, DisconnectResponse.class, true);
            if (r23 != null) goto L128;
        L138:
            if (r9 == true) goto L262;
            r115 = new StringBuilder();
            r20 = "onReceiveHbMsg() not handle. msg=";
            goto L112
        L262:
            return;
        L128:
            if (r23.isValid() == false) goto L138;
            int r24 = 104001;
            int r25 = r23.code;
            if (r25 == 0) goto L136;
            if (r25 == 1) goto L135;
            if (r25 != 2) goto L137;
            r24 = 104004;
        L137:
            r116.a(r24, "handleDisconnectResponse() " + r23.message);
            r9 = true;
            goto L138
        L135:
            r24 = 104002;
            goto L137
        L136:
            r24 = 104003;
            goto L137
        L261:
            return;
        L117:
            if (r21.isValid() == false) goto L122;
            int r26 = t.h;
            t.a.a.b.h = System.currentTimeMillis() - r21.timestamp;
            if (TextUtils.equals(r116.l, r21.token) == true) goto L121;
            r116.l = r21.token;
            com.tencent.component.utils.d.g("TcrSessionImpl", "handleHeartBeatResponse() set mToken=" + r116.l);
        L121:
            r22 = true;
            goto L123
        L141:
            r17 = this.a;
            r18 = (String) r15;
            r17.getClass();
            CursorData r27 = (CursorData) com.tencent.tcr.sdk.plugin.utils.b.a(r18, CursorData.class, true);
            if (r27 != null) goto L147;
            r19 = new StringBuilder();
            r3 = "onReceiveCdMsg() cursorData fromJson fail. msg=";
            goto L144
        L147:
            if (TextUtils.equals(r27.dataType, "mouse") == false) goto L252;
            String r117 = r27.imgData;
            int r28 = r27.hotSpotX;
            int r29 = r27.hotSpotY;
            String r30 = r27.imgKey;
            boolean r31 = TextUtils.isEmpty(r117);
            if (r31 == false) goto L153;
            Bitmap r118 = r17.g.get(r30);
            if (r118 != null) goto L154;
            com.tencent.component.utils.d.l("TcrSessionImpl", "onReceiveCdMsg() img(" + r28 + "," + r29 + ") miss cache");
            r17.i.a("cd", com.tencent.tcr.sdk.plugin.utils.b.a.u(new CursorAck(r30, CursorAck.Type.NACK)));
            return;
        L154:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveCdMsg() img(" + r28 + "," + r29 + ") isImgDataEmpty=" + r31);
            r8 = new CursorImageInfo(r118, r28, r29);
            r112 = TcrSession.Event.CURSOR_IMAGE_INFO;
            goto L155
        L153:
            byte[] r119 = Base64.decode(r117, 0);
            r118 = BitmapFactory.decodeByteArray(r119, 0, r119.length);
            r17.g.put(r30, r118);
            r17.i.a("cd", com.tencent.tcr.sdk.plugin.utils.b.a.u(new CursorAck(r30, CursorAck.Type.ACK)));
            goto L154
        L252:
            return;
        L156:
            m r32 = this.a;
            com.google.gson.m r120 = (com.google.gson.m) r15;
            r32.getClass();
            com.google.gson.o r33 = r120.s("type");
            if (r33 != null) goto L160;
            r110 = "onReceiveAckOrCgMsg() not handle. jsonPrimitive=null. label=" + r14 + " data=" + r120;
            goto L159
        L160:
            String r34 = r33.g();
            r34.getClass();
            switch(r34.hashCode()) {
                case -1849634710: goto L179;
                case -1418010008: goto L175;
                case -774123166: goto L171;
                case -96895043: goto L167;
                case 765762947: goto L164;
                default: goto L162;
            };
        L162:
            r4 = -1;
        L183:
            switch(r4) {
                case 0: goto L209;
                case 1: goto L203;
                case 2: goto L198;
                case 3: goto L194;
                case 4: goto L186;
                default: goto L184;
            };
        L184:
            r111 = "onReceiveAckOrCgMsg() not handle. type=" + r34 + " label=" + r14 + " data=" + r120;
            goto L185
        L186:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveAckOrCgMsg() handle. type=" + r34 + " data=" + r120);
            String r121 = r120.toString();
            StringBuilder r122 = new StringBuilder();
            r122.append("onSubmitSeatChange:");
            r122.append(r121);
            com.tencent.component.utils.d.a("TcrSessionImpl", r122.toString());
            AckGuestApplyResp r123 = (AckGuestApplyResp) com.tencent.tcr.sdk.plugin.utils.b.a(r121, AckGuestApplyResp.class, true);
            if (r123 != null) goto L189;
            r16 = "onSubmitSeatChange() fromJson fail.";
            goto L35
        L189:
            String r35 = r123.userID;
            String r36 = r123.role;
            MultiUser.Role r37 = MultiUser.Role.PLAYER;
            if (r36.equals(r37.toString()) == true) goto L193;
            r37 = MultiUser.Role.VIEWER;
        L193:
            r32.a(TcrSession.Event.MULTI_USER_ROLE_APPLY, new RoleApplyInfo(r35, r37, r123.seatIndex));
            return;
        L194:
            ServerMediaAck r124 = (ServerMediaAck) com.tencent.tcr.sdk.plugin.utils.b.a(r120, ServerMediaAck.class);
            if (r124 != null) goto L197;
            r19 = new StringBuilder();
            String r38 = "onReceiveAckOrCgMsg() not handle. ServerMediaAck fromJson fail. data=";
        L206:
            r19.append(r38);
            r19.append(r120);
            goto L145
        L197:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveAckOrCgMsg() handle. data=" + r120);
            String r125 = "receive ServerMediaAck set remote offer:" + com.tencent.tcr.sdk.plugin.utils.e.a(r124.sdp);
            com.tencent.component.utils.d.a("TcrSessionImpl[SDP]", r125);
            com.tencent.tcr.sdk.plugin.manager.g.e.a.a(r125);
            com.tencent.tcr.sdk.plugin.webrtc.l r126 = r32.h;
            SessionDescription r39 = new SessionDescription(SessionDescription.Type.OFFER, r124.sdp);
        L202:
            r126.a(r39);
            return;
        L198:
            ClientMediaAck r127 = (ClientMediaAck) com.tencent.tcr.sdk.plugin.utils.b.a(r120, ClientMediaAck.class);
            if (r127 != null) goto L201;
            r19 = new StringBuilder();
            r38 = "onReceiveAckOrCgMsg() not handle. ClientMediaAck fromJson fail. data=";
            goto L206
        L201:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveAckOrCgMsg() handle. data=" + r120);
            String r128 = "receive ClientMediaAck set remote answer:" + com.tencent.tcr.sdk.plugin.utils.e.a(r127.sdp);
            com.tencent.component.utils.d.a("TcrSessionImpl[SDP]", r128);
            com.tencent.tcr.sdk.plugin.manager.g.e.a.a(r128);
            r126 = r32.h;
            r39 = new SessionDescription(SessionDescription.Type.ANSWER, r127.sdp);
            goto L202
        L203:
            CursorStateResponse r129 = (CursorStateResponse) com.tencent.tcr.sdk.plugin.utils.b.a(r120, CursorStateResponse.class);
            if (r129 != null) goto L207;
            r19 = new StringBuilder();
            r38 = "onReceiveAckOrCgMsg() CursorState fromJson fail. data=";
            goto L206
        L207:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveAckOrCgMsg() handle. type=" + r34 + " data=" + r120);
            TcrSession.Event r130 = TcrSession.Event.CURSOR_STATE_CHANGE;
            Object r40 = new CursorState(CursorStateResponse.getState(r129.state));
        L208:
            r32.a(r130, r40);
            return;
        L209:
            com.tencent.component.utils.d.a("TcrSessionImpl", "onReceiveAckOrCgMsg() handle. type=" + r34 + " data=" + r120);
            String r131 = r120.toString();
            StringBuilder r132 = new StringBuilder();
            r132.append("onSyncSeatInfo:");
            r132.append(r131);
            com.tencent.component.utils.d.g("TcrSessionImpl", r132.toString());
            AckSyncSeatInfoResp r133 = (AckSyncSeatInfoResp) com.tencent.tcr.sdk.plugin.utils.b.a(r131, AckSyncSeatInfoResp.class, true);
            if (r133 != null) goto L212;
            r110 = "onSyncSeatInfo() fromJson fail.";
            goto L159
        L212:
            ArrayList r41 = new ArrayList();
            List<MultiUser> r134 = r133.viewers;
            if (r134 == null) goto L215;
            r41.addAll(r134);
        L215:
            ArrayList r42 = new ArrayList();
            List<MultiUser> r135 = r133.players;
            if (r135 == null) goto L218;
            r42.addAll(r135);
        L218:
            ArrayList r136 = new ArrayList();
            r136.addAll(r42);
            r136.addAll(r41);
            String r43 = r32.c.userID;
            HashMap r44 = new HashMap();
            Iterator r137 = r136.iterator();
        L220:
            if (r137.hasNext() == false) goto L234;
            MultiUser r45 = (MultiUser) r137.next();
            int r46 = r45.micStatus;
            String r47 = r45.userID;
            if (r46 == 0) goto L226;
            if (r46 == 1) goto L226;
            if (r46 == 2) goto L226;
            com.tencent.component.utils.d.l("TcrSessionImpl", "setMicStatus() error micStatus:" + r46 + " for multiUser:" + r47);
        L226:
            if (r46 != 2) goto L228;
            boolean r48 = true;
        L230:
            if (TextUtils.equals(r43, r47) == true) goto L231;
            r44.put(r47, Boolean.valueOf(r48));
            goto L220
        L231:
            r32.a(r48, false);
            goto L220
        L228:
            r48 = false;
            goto L230
        L234:
            if (r44.isEmpty() == true) goto L236;
            com.tencent.tcr.sdk.plugin.webrtc.l r138 = r32.h;
            r138.getClass();
            com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.o(r138, r44));
        L236:
            r130 = TcrSession.Event.MULTI_USER_SEAT_INFO;
            r40 = new MultiUserSeatInfo(r32.c.userID, r42, r41, r133.maxPlayer, r133.playerLeft);
            goto L208
        L164:
            if (r34.equals("submit_seat_change") == true) goto L183;
        L167:
            if (r34.equals("user_update") == false) goto L162;
            r4 = 3;
            goto L183
        L171:
            if (r34.equals("user_sdk_update") == false) goto L162;
            r4 = 2;
            goto L183
        L175:
            if (r34.equals("cursor_state") == false) goto L162;
            r4 = 1;
            goto L183
        L179:
            if (r34.equals("sync_seats") == false) goto L162;
            r4 = 0;
            goto L183
        L10:
            if (r14.equals("svr") == false) goto L8;
            r0 = 5;
            goto L33
        L14:
            if (r14.equals("ack") == false) goto L8;
            r0 = 4;
            goto L33
        L18:
            if (r14.equals("km") == false) goto L8;
            r0 = 3;
            goto L33
        L22:
            if (r14.equals("hb") == false) goto L8;
            r0 = 2;
            goto L33
        L26:
            if (r14.equals("cd") == false) goto L8;
            r0 = 1;
            goto L33
        L30:
            if (r14.equals("cg_publisher") == false) goto L8;
            r0 = 0;
            goto L33
        }
    }

    public class g implements com.tencent.tcr.sdk.plugin.manager.c.InterfaceC0626c {
        public final /* synthetic */ m a;

        public g(m r1) {
            this.a = r1;
        }
    }

    public class h implements com.tencent.tcr.sdk.plugin.utils.d.a<String> {
        public h(m r1) {
        }

        @Override // com.tencent.tcr.sdk.plugin.utils.d.a
        public boolean a(String r2) {
            return !Pattern.matches(".*[|].*A", r2);
        }
    }

    public class i implements com.tencent.tcr.sdk.plugin.utils.d.a<String> {
        public final /* synthetic */ String a;

        public i(m r1, String r2) {
            this.a = r2;
        }

        @Override // com.tencent.tcr.sdk.plugin.utils.d.a
        public boolean a(String r2) {
            return TextUtils.equals(r2, this.a);
        }
    }

    public static final enum j extends Enum<j> {
        public static final j a = null;
        public static final j b = null;
        public static final j c = null;
        public static final j d = null;
        public static final j e = null;
        public static final j f = null;
        public static final /* synthetic */ j[] g = null;

        static {
            j r0 = new j("INIT", 0);
            a = r0;
            j r1 = new j("INITED", 1);
            b = r1;
            j r3 = new j("CONNECTED", 2);
            c = r3;
            j r5 = new j("PENDING_RECONNECT", 3);
            d = r5;
            j r7 = new j("RECONNECTING", 4);
            e = r7;
            j r9 = new j("CLOSED", 5);
            f = r9;
            g = new j[]{r0, r1, r3, r5, r7, r9};
        }

        public j(String r1, int r2) {
            super(r1, r2);
        }

        public static j valueOf(String r1) {
            return (j) Enum.valueOf(j.class, r1);
        }

        public static j[] values() {
            return (j[]) g.clone();
        }
    }

    static {
        x = new com.tencent.tcr.sdk.hide.g(Float.valueOf(0.0f), Float.valueOf(10.0f));
    }

    public m(@NonNull TcrSessionConfig r14, String r15) {
        this.g = new ConcurrentHashMap();
        this.j = new Vector();
        this.o = null;
        this.p = new ConcurrentHashMap();
        com.tencent.tcr.sdk.plugin.manager.h r0 = new com.tencent.tcr.sdk.plugin.manager.h();
        this.q = r0;
        d r1 = new d(this);
        this.r = r1;
        boolean r2 = false;
        this.s = new byte[0];
        this.t = j.a;
        this.u = false;
        this.v = 0;
        com.tencent.component.utils.d.g("TcrSessionImpl", "TcrSessionConfig:" + r14);
        this.a = r14;
        this.b = r15;
        b(r14.observer);
        a(r14);
        long r3 = Math.max(r14.idleThreshold, 5000);
        com.tencent.tcr.sdk.plugin.impl.e.a.a.a(new e(this, 5000, r3), r3);
        com.tencent.tcr.sdk.plugin.webrtc.l r16 = a(this);
        this.h = r16;
        r16.a(r0);
        this.i = new com.tencent.tcr.sdk.plugin.impl.c(this.h, this.d, new f(this));
        t.a().addObserver(r1);
        com.tencent.tcr.sdk.plugin.constant.b r17 = t.a().b();
        if (r14.videoFrameBufferCallback == null) goto L5;
        r2 = true;
    L5:
        r17.a0 = r2;
    }

    public static /* synthetic */ boolean a(m r0, boolean r1) {
        r0.u = r1;
        return r1;
    }

    @Override // com.tencent.tcr.sdk.hide.i
    @Nullable
    public RemoteDesktopInfo a() {
        return this.f;
    }

    public final com.tencent.tcr.sdk.plugin.webrtc.l a(com.tencent.tcr.sdk.plugin.webrtc.l.j r10) {
        Executor r0 = com.tencent.tcr.sdk.plugin.webrtc.l.v;
        com.tencent.tcr.sdk.plugin.webrtc.l.g r1 = new com.tencent.tcr.sdk.plugin.webrtc.l.g();
        com.tencent.tcr.sdk.plugin.manager.d r2 = com.tencent.tcr.sdk.plugin.manager.d.a.a;
        SharedPreferences r3 = r2.a;
        if (r3 == null) goto L14;
        r1.a = !r3.getBoolean("soft_decoding_enabled", false);
        SharedPreferences r4 = r2.a;
        if (r4 == null) goto L12;
        r1.f = r4.getInt("soft_decoding_threads_num", -1);
        TcrSessionConfig r5 = this.a;
        r1.g = r5.videoFrameBufferCallback;
        r1.e = this.b;
        r1.d = r5.enableLowLegacyRendering;
        r1.c = "true".equalsIgnoreCase(com.tencent.component.utils.h.a("log.tag.tcr.dump-stream", ""));
        r1.h = r10;
        TcrSessionConfig r11 = this.a;
        boolean r6 = r11.enableCustomAudioCapture;
        int r7 = r11.inputSampleRate;
        boolean r12 = r11.useStereoInput;
        r1.i = r6;
        r1.j = r7;
        r1.k = r12;
        com.tencent.component.utils.d.a("PeerConnectionClient", "Build PeerConnectionClient:" + r1);
        com.tencent.tcr.sdk.plugin.webrtc.l r13 = new com.tencent.tcr.sdk.plugin.webrtc.l(r1);
        int r8 = t.h;
        t r9 = t.a.a;
        if (r9.e == null) goto L9;
        com.tencent.component.utils.d.l("[PerfValueCollector]", "fetching stats is already started!");
    L10:
        return r13;
    L9:
        com.tencent.component.utils.d.a("[PerfValueCollector]", "start()");
        r9.b = new com.tencent.tcr.sdk.plugin.constant.b();
        r9.e = com.tencent.tcr.sdk.hide.j.b.scheduleAtFixedRate(new s(r9, r13), 1, 1, TimeUnit.SECONDS);
        goto L10
    L12:
        throw new IllegalStateException("mPref=null");
    L14:
        throw new IllegalStateException("mPref=null");
    }

    public void a(int r9, String r10) {
        byte[] r0 = this.s;
        monitor-enter(r0);
        j r1 = this.t;     // Catch: Throwable -> L55
        j r2 = j.f;     // Catch: Throwable -> L55
        if (r1 != r2) goto L9;
        com.tencent.component.utils.d.l("TcrSessionImpl", "doStop() reason=" + r9 + " but mState=" + this.t);     // Catch: Throwable -> L55
        monitor-exit(r0);     // Catch: Throwable -> L55
        return;
    L9:
        com.tencent.component.utils.d.g("TcrSessionImpl", "doStop() reason=" + r9 + " mState=" + this.t + " change to CLOSED.  " + r10);     // Catch: Throwable -> L55
        this.t = r2;     // Catch: Throwable -> L55
        a(TcrSession.Event.STATE_CLOSED, Integer.valueOf(r9));     // Catch: Throwable -> L55
        monitor-exit(r0);     // Catch: Throwable -> L55
        ScheduledFuture<?> r11 = this.k;
        if (r11 == null) goto L14;
        r11.cancel(false);
        this.k = null;
    L14:
        Vector<TcrSession.Observer> r12 = this.j;
        monitor-enter(r12);
        this.j.removeAllElements();     // Catch: Throwable -> L52
        monitor-exit(r12);     // Catch: Throwable -> L52
        int r13 = t.h;
        t r14 = t.a.a;
        r14.d();
        r14.deleteObserver(this.r);
        this.h.a(null);
        com.tencent.tcr.sdk.plugin.webrtc.l r3 = this.h;
        r3.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.i(r3));
        long r4 = System.currentTimeMillis() - q.a.a.a;
        HashMap r5 = new HashMap(4);
        r5.put("played_time", Long.valueOf(r4));
        switch(r9) {
            case 104002: goto L26;
            case 104003: goto L25;
            case 104004: goto L24;
            case 104005: goto L23;
            case 104006: goto L22;
            case 104007: goto L21;
            default: goto L20;
        };
    L20:
        long r6 = 9;
    L27:
        r5.put("game_stop", Long.valueOf(r6));
        Map<String, Object> r15 = r14.b.b();
        ((HashMap) r15).putAll(r5);
        com.tencent.tcr.sdk.plugin.manager.g r16 = com.tencent.tcr.sdk.plugin.manager.g.e.a;
        r16.a(r15);
        com.tencent.component.utils.d.g("TcrSessionImpl", "Session played=" + r4);
        com.tencent.tcr.sdk.plugin.manager.c r17 = com.tencent.tcr.sdk.plugin.manager.c.b.a;
        monitor-enter(r17);
        r17.a.clear();     // Catch: Throwable -> L49
        monitor-exit(r17);
        com.tencent.tcr.sdk.plugin.impl.e r18 = com.tencent.tcr.sdk.plugin.impl.e.a.a;
        ScheduledFuture<?> r7 = r18.c;
        if (r7 == null) goto L34;
        r7.cancel(false);
    L34:
        r18.c = null;
        r18.b = null;
        this.g.clear();
        ScheduledFuture<?> r19 = r16.c;
        if (r19 == null) goto L40;
        com.tencent.component.utils.d.g("TcrReporter", "stop() call cancel");
        if (r19.cancel(false) == true) goto L39;
        com.tencent.component.utils.d.l("TcrReporter", "stop() cancel fail");
    L39:
        com.tencent.tcr.sdk.hide.j.b.execute(new com.tencent.tcr.sdk.plugin.manager.f(r16));
    L40:
        r16.c = null;
        byte[] r8 = r16.f;
        monitor-enter(r8);
        r16.h = new ArrayList();     // Catch: Throwable -> L46
        monitor-exit(r8);     // Catch: Throwable -> L46
        int r20 = com.tencent.tcr.sdk.hide.l.h;
        com.tencent.tcr.sdk.hide.l.b.a.deleteObservers();
        com.tencent.component.utils.d.d();
        return;
    L46:
        th = move-exception;
        throw th;
    L49:
        th = move-exception;
        throw th;
    L21:
        r6 = 6;
        goto L27
    L22:
        r6 = 5;
        goto L27
    L23:
        r6 = 3;
        goto L27
    L24:
        r6 = 2;
        goto L27
    L25:
        r6 = 0;
        goto L27
    L26:
        r6 = 1;
    L52:
        th = move-exception;
        throw th;
    L55:
        th = move-exception;
        throw th;
    }

    public final void a(TcrSession.Event r4, Object r5) {
        Vector<TcrSession.Observer> r0 = this.j;
        monitor-enter(r0);
        Object[] r1 = this.j.toArray();     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        int r2 = r1.length - 1;
    L7:
        if (r2 < 0) goto L10;
        ((TcrSession.Observer) r1[r2]).onEvent(r4, r5);
        r2 = r2 - 1;
        goto L7
    L10:
        if (TcrSession.Event.CLIENT_STATS != r4) goto L12;
        return;
    L12:
        if (TcrSession.Event.REMOTE_DESKTOP_INFO != r4) goto L14;
        return;
    L14:
        if (TcrSession.Event.CURSOR_IMAGE_INFO == r4) goto L30;
        String r6 = "onEvent:" + r4;
        if (com.tencent.tcr.sdk.plugin.debug.b.a != null) goto L18;
        com.tencent.tcr.sdk.plugin.debug.b.a r7 = null;
    L19:
        if (r7 == null) goto L31;
        com.tencent.tcr.sdk.plugin.debug.b.a.a(r7, r6);
        return;
    L31:
        return;
    L18:
        r7 = com.tencent.tcr.sdk.plugin.debug.b.a.get();
        goto L19
    L30:
        return;
    L22:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.tcr.sdk.hide.i
    public void a(TcrSession.Observer r3) {
        Vector<TcrSession.Observer> r0 = this.j;
        monitor-enter(r0);
        this.j.removeElement(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void a(TcrSessionConfig r7) {
        int r0 = r7.lowFpsThresholdCount;
        int r8 = r7.lowFpsThresholdDuration;
        if (r0 <= (-1)) goto L13;
        if (r8 <= (-1)) goto L16;
        com.tencent.tcr.sdk.plugin.manager.c r1 = com.tencent.tcr.sdk.plugin.manager.c.b.a;
        g r2 = new g(this);
        monitor-enter(r1);
        r1.a.add(new com.tencent.tcr.sdk.plugin.manager.c.a(r0, r8, 0, r2));     // Catch: Throwable -> L10
        monitor-exit(r1);
        return;
    L10:
        th = move-exception;
        throw th;
    L16:
        return;
    }

    public final void a(String r4, float r5) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        com.tencent.tcr.sdk.plugin.webrtc.l r6 = this.h;
        h r0 = new h(this);
        r6.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.e(r6, r0, r5));
        return;
    L5:
        com.tencent.tcr.sdk.plugin.webrtc.l r1 = this.h;
        i r2 = new i(this, r4);
        r1.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.e(r1, r2, r5));
    }

    @Override // com.tencent.tcr.sdk.hide.i
    public void a(ByteBuffer r3) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "touch() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.a(r3, null);
    }

    public final void a(boolean r4, boolean r5) {
        if (this.d == false) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setEnableLocalAudio() is not supported.");
        return;
    L6:
        this.m = r4;
        com.tencent.tcr.sdk.plugin.webrtc.l r0 = this.h;
        r0.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.h(r0, r4, r5));
    }

    public final boolean a(String r3) {
        if (this.t == j.e) goto L9;
        com.tencent.component.utils.d.l("TcrSessionImpl", "checkStateDuringReconnection() stage=" + r3 + " mState=" + this.t);
        if (this.t == j.f) goto L7;
        com.tencent.component.utils.d.b("TcrSessionImpl", "checkStateDuringReconnection() unexpected mState!");
    L7:
        b("checkStateDuringReconnection() mState=" + this.t);
        return true;
    L9:
        return false;
    }

    @Override // com.tencent.tcr.sdk.hide.i
    public void b(TcrSession.Observer r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Vector<TcrSession.Observer> r0 = this.j;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.j.contains(r3) == true) goto L9;
        this.j.addElement(r3);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    }

    public final void b(String r3) {
        a(104006, "onReconnectFailure() reason=" + r3);
    }

    @Override // com.tencent.tcr.sdk.hide.i
    public boolean b() {
        return this.d;
    }

    @Override // com.tencent.tcr.sdk.hide.i
    @Nullable
    public TcrRenderView c() {
        WeakReference<TcrRenderView> r0 = this.e;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void changeSeat(String r4, MultiUser.Role r5, int r6, AsyncCallback<Void> r7) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "changeSeat() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        com.tencent.component.utils.d.g("TcrSessionImpl", "changeSeat() userId:" + r4 + " targetRole:" + r5 + " targetPlayerIndex:" + r6);
        if (TextUtils.isEmpty(r4) == true) goto L14;
        if (r5 == null) goto L14;
        if (r6 < 0) goto L14;
        this.i.a(new SeatChangeAck(r4, r5.toString(), r6), new a(this, r7));
        return;
    L14:
        if (r7 == null) goto L17;
        r7.onFailure(100011, "invalid param");
        return;
    }

    @Override // com.tencent.tcr.sdk.api.Keyboard
    public void checkKeyboardCapsLock(@NonNull AsyncCallback<String> r5) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "checkKeyboardCapsLock() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.a(new EventBase("capslock_state"), new com.tencent.tcr.sdk.plugin.impl.c.C0623c(null, null, r5));
    }

    @Override // com.tencent.tcr.sdk.api.Gamepad
    public void connectGamepad() {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "connectGamepad() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new EventBase("gamepadconnect")));
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public CustomDataChannel createCustomDataChannel(int r5, @NonNull CustomDataChannel.Observer r6) {
        com.tencent.tcr.sdk.plugin.impl.c r0 = this.i;
        if (r0.a.size() <= 3) goto L5;
        com.tencent.component.utils.d.b("DataChannelMgr", "createCustomDataChannel() fail for size>3. port=" + r5);
        return null;
    L5:
        com.tencent.tcr.sdk.plugin.impl.b r1 = r0.a.get(Integer.valueOf(r5));
        if (r1 == null) goto L8;
        StringBuilder r7 = new StringBuilder();
        String r2 = "createCustomDataChannel() find. port=";
    L9:
        r7.append(r2);
        r7.append(r5);
        com.tencent.component.utils.d.g("DataChannelMgr", r7.toString());
        return r1;
    L8:
        r1 = new com.tencent.tcr.sdk.plugin.impl.b(r5, r6, r0);
        r0.c.a(r1.b, r1);
        r0.a.put(Integer.valueOf(r5), r1);
        r7 = new StringBuilder();
        r2 = "createCustomDataChannel() create. port=";
        goto L9
    }

    public final boolean d() {
        if (this.t == j.c) goto L5;
    L7:
        return false;
    L5:
        if (this.u == false) goto L7;
        return true;
    }

    @Override // com.tencent.tcr.sdk.api.Gamepad
    public void disconnectGamepad() {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "disconnectGamepad() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new EventBase("gamepaddisconnect")));
    }

    public final void e() {
        if (d() == false) goto L6;
        com.tencent.component.utils.d.g("TcrSessionImpl", "notifyIfConnectedAndChannelOpen()");
        a(TcrSession.Event.STATE_CONNECTED, null);
        return;
    }

    public void f() {
        int r0 = this.t.ordinal();
        if (r0 != 1) goto L5;
        String r1 = "start() set remote answer success.";
    L15:
        com.tencent.component.utils.d.a("TcrSessionImpl[SDP]", r1);
        com.tencent.tcr.sdk.plugin.manager.g.e.a.a(r1);
        return;
    L5:
        if (r0 != 2) goto L7;
        r1 = "receive ClientMediaAck set remote answer success.";
        goto L15
    L7:
        if (r0 == 4) goto L10;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setRemoteSdp callback in an unexpected state!");
        r1 = "";
        goto L15
    L10:
        if (a("requestReconnect() setRemoteDescription()") == false) goto L12;
        return;
    L12:
        com.tencent.component.utils.d.g("TcrSessionImpl", "requestReconnect() onSuccess() waiting for onConnected()...");
        r1 = "reconnect set remote answer success.";
        goto L15
    }

    public final void g() {
        com.tencent.component.utils.d.g("TcrSessionImpl", "setLocalAVConfiguration");
        VideoProfile r0 = this.o;
        if (r0 == null) goto L5;
        com.tencent.tcr.sdk.plugin.webrtc.l r1 = this.h;
        r1.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.f(r1, r0));
    L5:
        Iterator<Map.Entry<String, Float>> r2 = this.p.entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        Map.Entry<String, Float> r3 = r2.next();
        a(r3.getKey(), r3.getValue().floatValue());
        goto L7
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public Gamepad getGamepad() {
        if (this.d == false) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "getGamePad() is not supported.");
        return null;
    L6:
        return this;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public Keyboard getKeyboard() {
        if (this.d == false) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "getKeyboard() is not supported.");
        return null;
    L6:
        return this;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public Mouse getMouse() {
        if (this.d == false) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "getMouse() is not supported.");
        return null;
    L6:
        return this;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public String getRequestId() {
        if (this.c != null) goto L5;
        return "";
    L5:
        return this.c.requestID;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public TouchScreen getTouchScreen() {
        if (this.d == false) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "getKeyboard() is not supported.");
        return null;
    L6:
        return this;
    }

    @Override // com.tencent.tcr.sdk.api.Gamepad
    public void onGamepadKey(int r4, boolean r5) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onGamepadKey() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new GamePadEvent("gamepadkey", r4, r5)));
    }

    @Override // com.tencent.tcr.sdk.api.Gamepad
    public void onGamepadStick(Gamepad.KeyType r3, int r4, int r5) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onGamepadStick() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new GamePadAxis(r3.toString(), r4, r5)));
    }

    @Override // com.tencent.tcr.sdk.api.Gamepad
    public void onGamepadTrigger(Gamepad.KeyType r3, int r4, boolean r5) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onGamepadTrigger() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new GamePadTrigger(r3.toString(), r4, r5)));
    }

    @Override // com.tencent.tcr.sdk.api.Keyboard
    public void onKeyboard(int r5, boolean r6) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onKeyboard() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new KeyBoardEvent("keyboard", r5, r6, 0)));
    }

    @Override // com.tencent.tcr.sdk.api.Keyboard
    public void onKeyboard(int r4, boolean r5, boolean r6) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onKeyboard() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        com.google.gson.e r0 = com.tencent.tcr.sdk.plugin.utils.b.a;
        if (r6 == false) goto L9;
        int r7 = 1;
    L10:
        this.i.b(r0.u(new KeyBoardEvent("keyboard", r4, r5, r7)));
        return;
    L9:
        r7 = 2;
        goto L10
    }

    @Override // com.tencent.tcr.sdk.api.Mouse
    public void onMouseDeltaMove(int r4, int r5) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onMouseDeltaMove() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new MouseDeltaMove(r4, r5)));
    }

    @Override // com.tencent.tcr.sdk.api.Mouse
    public void onMouseKey(Mouse.KeyType r3, boolean r4) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onMouseKey() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new MouseKey(r3.toString(), r4)));
    }

    @Override // com.tencent.tcr.sdk.api.Mouse
    public void onMouseMoveTo(int r4, int r5) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onMouseMoveTo() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new MouseMove(r4, r5)));
    }

    @Override // com.tencent.tcr.sdk.api.Mouse
    public void onMouseScroll(float r3) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "onMouseScroll() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new MouseScroll(r3)));
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void pasteText(String r6) {
        if (d() == true) goto L7;
        com.tencent.component.utils.d.l("TcrSessionImpl", "pasteText() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L7:
        if (this.d == false) goto L10;
        com.tencent.component.utils.d.l("TcrSessionImpl", "pasteText() is not supported.");
        return;
    L10:
        if (r6 != null) goto L12;
        r6 = "";
    L12:
        this.i.a(new PasteTextConfig(r6), new com.tencent.tcr.sdk.plugin.impl.c.C0623c("TcrSessionImpl", "pasteText()", null));
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void pauseStreaming() {
        if (d() == true) goto L7;
        com.tencent.component.utils.d.l("TcrSessionImpl", "pauseStreaming() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L7:
        if (this.d == false) goto L10;
        com.tencent.component.utils.d.l("TcrSessionImpl", "pauseStreaming() is not supported.");
        return;
    L10:
        com.tencent.tcr.sdk.plugin.manager.c r0 = com.tencent.tcr.sdk.plugin.manager.c.b.a;
        monitor-enter(r0);
        r0.d = true;     // Catch: Throwable -> L17
        monitor-exit(r0);
        com.tencent.component.utils.d.g("TcrSessionImpl", "pauseStreaming()");
        this.i.a(new VideoTransConfig("pause"), null);
        int r1 = t.h;
        t.a.a.b.b0 = false;
        return;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void release() {
        a(104005, "release session");
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void requestChangeSeat(String r4, MultiUser.Role r5, int r6, AsyncCallback<Void> r7) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "requestChangeSeat() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        com.tencent.component.utils.d.g("TcrSessionImpl", "applyChangeSeat() userId:" + r4 + " targetRole:" + r5 + " targetPlayerIndex:" + r6);
        if (TextUtils.isEmpty(r4) == true) goto L14;
        if (r5 == null) goto L14;
        if (r6 < 0) goto L14;
        this.i.a(new ApplySeatChangeAck(r4, r5.toString(), r6), new b(this, r7));
        return;
    L14:
        if (r7 == null) goto L17;
        r7.onFailure(100011, "invalid param");
        return;
    }

    @Override // com.tencent.tcr.sdk.api.Keyboard
    public void resetKeyboard() {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "resetKeyboard() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.a(new EventBase("keys_clean"), new com.tencent.tcr.sdk.plugin.impl.c.C0623c("TcrSessionImpl", "reset()", null));
    }

    @Override // com.tencent.tcr.sdk.api.Keyboard
    public void resetKeyboardCapsLock() {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "resetKeyboardCapsLock() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.a(new EventBase("reset_capslock"), new com.tencent.tcr.sdk.plugin.impl.c.C0623c("TcrSessionImpl", "resetKeyboardCapsLock()", null));
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void restartCloudApp() {
        if (d() == true) goto L7;
        com.tencent.component.utils.d.l("TcrSessionImpl", "restartCloudApp() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L7:
        if (this.d == false) goto L10;
        com.tencent.component.utils.d.l("TcrSessionImpl", "restartCloudApp() is not supported.");
        return;
    L10:
        com.tencent.component.utils.d.g("TcrSessionImpl", "restart cloud app");
        this.i.a(new VideoTransConfig("restart"), null);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void resumeStreaming() {
        if (d() == true) goto L7;
        com.tencent.component.utils.d.l("TcrSessionImpl", "resumeStreaming() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L7:
        if (this.d == false) goto L10;
        com.tencent.component.utils.d.l("TcrSessionImpl", "resumeStreaming() is not supported.");
        return;
    L10:
        com.tencent.component.utils.d.g("TcrSessionImpl", "resume game");
        com.tencent.tcr.sdk.plugin.manager.c r0 = com.tencent.tcr.sdk.plugin.manager.c.b.a;
        monitor-enter(r0);
        r0.d = false;     // Catch: Throwable -> L17
        monitor-exit(r0);
        this.i.a(new VideoTransConfig("resume"), null);
        int r1 = t.h;
        t.a.a.b.b0 = true;
        return;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void sendCustomAudioData(@NonNull ByteBuffer r3, long r4) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "sendCustomAudioData() mState=" + this.t);
        return;
    L6:
        com.tencent.tcr.sdk.plugin.webrtc.l r0 = this.h;
        if (r0.u == null) goto L10;
        r0.u.sendCustomAudioData(r3, r4);
        return;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setAudioSink(@Nullable AudioSink r4) {
        com.tencent.tcr.sdk.plugin.webrtc.l r0 = this.h;
        r0.getClass();
        com.tencent.component.utils.d.g("PeerConnectionClient", "setAudioSink " + r4);
        r0.t.b = new com.tencent.tcr.sdk.plugin.manager.b.a(r4, false);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setDisableCloudInput(boolean r3) {
        if (d() == true) goto L7;
        com.tencent.component.utils.d.l("TcrSessionImpl", "switchInputMethod() mState= mIsDataChannelOpen=" + this.u);
        return;
    L7:
        if (this.d == false) goto L10;
        com.tencent.component.utils.d.l("TcrSessionImpl", "switchInputMethod() is not supported.");
        return;
    L10:
        this.i.a(new SwitchIme(r3), null);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setEnableAudioPlaying(boolean r4) {
        com.tencent.tcr.sdk.plugin.webrtc.l r0 = this.h;
        r0.getClass();
        com.tencent.component.utils.d.g("PeerConnectionClient", "setEnableAudioTrackPlaying " + r4);
        r0.t.a = r4;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setEnableLocalAudio(boolean r2) {
        a(r2, true);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setEnableLocalVideo(boolean r5) {
        if (this.d == false) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setEnableLocalVideo() is not supported.");
        return;
    L6:
        this.n = r5;
        com.tencent.tcr.sdk.plugin.webrtc.l r0 = this.h;
        r0.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.g(r0, r5, true));
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setLocalVideoProfile(int r9, int r10, int r11, int r12, int r13, boolean r14) {
        if (this.d == false) goto L7;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setLocalVideoBitrate() is not supported.");
        return;
    L7:
        if (r9 >= 128) goto L9;
    L19:
        com.tencent.component.utils.d.b("TcrSessionImpl", "setLocalVideoProfile() width=" + r9 + " height=" + r10 + " fps=" + r11 + " minBitrate=" + r12 + " maxBitrate=" + r13);
        return;
    L9:
        if (r9 > 1920) goto L19;
        if (r10 < 128) goto L19;
        if (r10 > 1920) goto L19;
        if (r12 < 0) goto L19;
        if (r13 <= 0) goto L19;
        if (r12 > r13) goto L19;
        if (r11 <= 0) goto L19;
        this.o = new VideoProfile(r9, r10, r11, r12, r13, r14);
        com.tencent.tcr.sdk.plugin.webrtc.l r0 = this.h;
        VideoProfile r1 = this.o;
        r0.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.f(r0, r1));
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setMicMute(String r4, int r5, AsyncCallback<Void> r6) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setMicMute() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        com.tencent.component.utils.d.g("TcrSessionImpl", "setMicMute userID:" + r4 + " micStatus:" + r5);
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (r5 != 0) goto L10;
    L14:
        this.i.a(new AckMicStatus(r5, r4), new c(this, r4, r5, r6));
        return;
    L10:
        if (r5 == 1) goto L14;
        if (r5 == 2) goto L14;
    L17:
        if (r6 == null) goto L20;
        r6.onFailure(100011, "invalid param");
        return;
    }

    @Override // com.tencent.tcr.sdk.api.Mouse
    public void setMouseCursorStyle(@NonNull Mouse.CursorStyle r3) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setMouseCursorStyle() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.a(new CursorStyle(r3.toString()), null);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setRemoteAudioPlayProfile(float r4) {
        float r5 = ((Float) x.a(Float.valueOf(r4))).floatValue();
        this.p.put("", Float.valueOf(r5));
        a("", r5);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setRemoteDesktopResolution(int r5, int r6) {
        if (d() == true) goto L7;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setRemoteDesktopResolution() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L7:
        if (this.d == false) goto L10;
        this.i.a(ByteBuffer.wrap(new byte[]{83, 1, (byte) (r5 & 255), (byte) ((r5 >> 8) & 255), (byte) (r6 & 255), (byte) ((r6 >> 8) & 255)}), null);
        return;
    L10:
        this.i.a(new DesktopRes(r5, r6), null);
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setRemoteVideoProfile(int r10, int r11, int r12, AsyncCallback<String> r13) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "setRemoteVideoProfile() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        int r8 = Math.min(Math.max(10, r10), 60);
        int r5 = Math.min(Math.max(r12, 1000), 15000);
        com.tencent.component.utils.d.g("TcrSessionImpl", "setRemoteVideoProfile() fps=" + r8 + " bitrate=[" + r11 + "," + r5 + "]");
        if (this.d == false) goto L10;
        this.i.a(ByteBuffer.wrap(new byte[]{88, 1, (byte) (r11 & 255), (byte) ((r11 >> 8) & 255), (byte) (r5 & 255), (byte) ((r5 >> 8) & 255), (byte) (r8 & 255), 0}), null);
        return;
    L10:
        this.i.a(new StreamProfileConfig("res_mode", "", r5, r11, "Kbps", r8), new com.tencent.tcr.sdk.plugin.impl.c.C0623c("TcrSessionImpl", "setRemoteVideoProfile()", r13));
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setRenderView(@Nullable TcrRenderView r2) {
        if (r2 != null) goto L6;
        VideoSink r3 = null;
        this.e = null;
    L4:
        this.q.b = r3;
        return;
    L6:
        WeakReference<TcrRenderView> r0 = this.e;
        if (r0 != null) goto L9;
    L11:
        this.e = new WeakReference(r2);
        r3 = ((com.tencent.tcr.sdk.plugin.impl.i) r2).getVideoSink();
        goto L4
    L9:
        if (r0.get() != r2) goto L11;
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void setVideoSink(com.tencent.tcr.sdk.api.VideoSink r3) {
        com.tencent.tcr.sdk.plugin.manager.h r0 = this.q;
        if (r3 != null) goto L5;
        b0 r1 = null;
    L6:
        r0.a = r1;
        com.tencent.component.utils.d.g("TcrSessionImpl", "setVideoSink() videoSink=" + r3);
        return;
    L5:
        r1 = new b0(r3);
        goto L6
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public boolean start(@NonNull String r12) {
        int r2 = 0;
        if (this.t == j.b) goto L7;
        String r13 = "start() illegal mState=" + this.t;
    L5:
        com.tencent.component.utils.d.b("TcrSessionImpl", r13);
        return false;
    L7:
        ServerSession r0 = ServerSession.parseBase64ServerSession(r12);
        if (r0 != null) goto L10;
        r13 = "start() parse fail. serverSessionStr=" + r12;
        goto L5
    L10:
        q r14 = q.a.a;
        com.tencent.component.utils.d.g("TimeCost", "Session start");
        r14.a = System.currentTimeMillis();
        r14.b = false;
        r14.c = false;
        r14.d = false;
        r14.e = false;
        SdkConfig r15 = r0.sdkConfig;
        if (r15 == null) goto L15;
        SoftwareDecoding r16 = r15.softwareDecoding;
        if (r16 == null) goto L15;
        com.tencent.tcr.sdk.plugin.manager.d r1 = com.tencent.tcr.sdk.plugin.manager.d.a.a;
        r1.a("soft_decoding_enabled", r16.enabled);
        r1.a("soft_decoding_threads_num", r0.sdkConfig.softwareDecoding.decodingThreadsNum);
    L16:
        com.tencent.tcr.sdk.plugin.manager.g r17 = com.tencent.tcr.sdk.plugin.manager.g.e.a;
        r17.b = r0.metricKey;
        r17.a.put("oc_ip", r0.getOcIp());
        r17.a.put("server_ip", r0.getServerIp());
        r17.a.put("user_id", r0.userID);
        r17.a.put("game_id", r0.gameID);
        r17.a.put("region", r0.region);
        r17.a.put("request_id", r0.requestID);
        r17.a.put("instance_type", r0.instanceType);
        r17.a.put("server_version", r0.serverVersion);
        r17.a.put("android_os_version", Build.VERSION.RELEASE);
        String r3 = r0.hostUserID;
        if (r3 != null) goto L19;
        r3 = "";
    L19:
        r17.a.put("host_user_id", r3);
        String r4 = r0.userDistance;
        if (r4 != null) goto L22;
        r4 = "";
    L22:
        r17.a.put("user_distance", r4);
        String r5 = r0.gameID;
        if (r5 != null) goto L25;
        r5 = "";
    L25:
        r17.a.put("game_id", r5);
        long r6 = r0.appId;
        if (r6 <= 0) goto L28;
        Object r7 = Long.valueOf(r6);
    L29:
        r17.a.put(HiAnalyticsConstant.BI_KEY_APP_ID, r7);
        String r8 = r0.userIp;
        if (r8 != null) goto L32;
        r8 = "";
    L32:
        r17.a.put("user_ip", r8);
        r17.a("game_start", 1L);
        r17.d = TcrSdkPlugin.getRequestQueue();
        if (r17.c != null) goto L35;
        com.tencent.component.utils.d.g("TcrReporter", "start() scheduleAtFixedRate");
        r17.c = com.tencent.tcr.sdk.hide.j.b.scheduleAtFixedRate(new com.tencent.tcr.sdk.plugin.manager.e(r17), 0, 10, TimeUnit.SECONDS);
    L35:
        byte[] r9 = r17.f;
        monitor-enter(r9);
    L61:
        th = move-exception;
        throw th;
    L38:
        if (r17.h != null) goto L41;
        monitor-exit(r9);     // Catch: Throwable -> L61
    L50:
        com.tencent.component.utils.d.g("TcrSessionImpl", "start() serverSession=" + r0);
        com.tencent.tcr.sdk.plugin.manager.g.e.a.a("start() remote answer=" + com.tencent.tcr.sdk.plugin.utils.e.a(r0.sdp));
        this.c = r0;
        this.h.a(new SessionDescription(SessionDescription.Type.ANSWER, r0.sdp));
        if (TextUtils.equals("pc", r0.platform) == false) goto L53;
        com.tencent.tcr.sdk.plugin.constant.a r18 = com.tencent.tcr.sdk.plugin.constant.a.a;
    L55:
        if (r18 != com.tencent.tcr.sdk.plugin.constant.a.b) goto L59;
        ScreenConfig r19 = r0.screenConfig;
        if (r19 == null) goto L59;
        a(TcrSession.Event.SCREEN_CONFIG_CHANGE, new ScreenConfig(r19.orientation, r19.screenWidth, r19.screenHeight));
    L59:
        this.d = r0.isTcrJ();
        return true;
    L53:
        r18 = com.tencent.tcr.sdk.plugin.constant.a.b;
        goto L55
    L41:
        ArrayList<String> r10 = r17.h;     // Catch: Throwable -> L61
        r17.h = null;     // Catch: Throwable -> L61
        monitor-exit(r9);     // Catch: Throwable -> L61
        if (r10 == null) goto L50;
        if (r10.isEmpty() == true) goto L50;
    L47:
        if (r2 >= r10.size()) goto L49;
        r17.a(r10.get(r2));
        r2 = r2 + 1;
        goto L47
    L49:
        r10.clear();
        goto L50
    L28:
        r7 = "";
    L15:
        com.tencent.tcr.sdk.plugin.manager.d r110 = com.tencent.tcr.sdk.plugin.manager.d.a.a;
        r110.a("soft_decoding_enabled", false);
        r110.a("soft_decoding_threads_num", 5);
        goto L16
    }

    @Override // com.tencent.tcr.sdk.api.TcrSession
    public void syncRoomInfo() {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "syncRoomInfo() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.a(new EventBase("sync_seats"), null);
    }

    @Override // com.tencent.tcr.sdk.api.TouchScreen
    public void touch(float r13, float r14, int r15, int r16, int r17, int r18, long r19) {
        if (d() == true) goto L6;
        com.tencent.component.utils.d.l("TcrSessionImpl", "touch() mState=" + this.t + " mIsDataChannelOpen=" + this.u);
        return;
    L6:
        this.i.b(com.tencent.tcr.sdk.plugin.utils.b.a.u(new TouchEvent(r13, r14, r15, r16, r17, r18, r19)));
    }
}
