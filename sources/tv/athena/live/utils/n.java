package tv.athena.live.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiyo.pk.video.business.nation.PkNationPresenter;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class n {
    private static final HandlerThread a = null;
    private static long b;
    private static long c;
    private static long d;
    private static String e;
    private static HashMap<String, Long> f;

    @JvmField
    @NotNull
    public static String g;
    private static Handler h;
    private static Handler i;
    private static ConcurrentHashMap<Integer, b> j;
    public static final n k = null;

    @Metadata
    public static final class a extends Handler {
        final /* synthetic */ n a;

        a(n r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(@Nullable Message r8) {
            Integer r0 = null;
            if (r8 == null) goto L5;
            Integer r1 = Integer.valueOf(r8.what);
        L7:
            if (r1 == null) goto L13;
            if (r1.intValue() != 10001) goto L13;
            n.k("live_room_timeout", 60000);
            n.x();
        L44:
            StringBuilder r2 = new StringBuilder();
            r2.append(" what = ");
            if (r8 == null) goto L47;
            r0 = Integer.valueOf(r8.what);
        L47:
            r2.append(r0);
            tv.athena.live.utils.a.f("StatisticsUtils", r2.toString());
            return;
        L13:
            if (r1 == null) goto L19;
            if (r1.intValue() != 10002) goto L19;
            n.m("live_room_timeout", 60000);
            n.B();
        L19:
            if (r1 == null) goto L25;
            if (r1.intValue() != 10003) goto L25;
            n.g("live_room_timeout", 60000);
        L25:
            if (r1 != null) goto L28;
        L40:
            if (r8 == null) goto L42;
            Integer r3 = Integer.valueOf(r8.what);
        L43:
            n.q(String.valueOf(r3), "live_room_timeout", 60000);
            goto L44
        L42:
            r3 = null;
            goto L43
        L28:
            if (r1.intValue() != 10004) goto L40;
            if (r8 == null) goto L31;
            Object r4 = r8.obj;
        L33:
            if ((r4 instanceof Integer) == true) goto L35;
            r4 = null;
        L35:
            Integer r5 = (Integer) r4;
            if (r5 == null) goto L38;
            int r6 = r5.intValue();
        L39:
            n.e("live_room_timeout", r6);
            n.y();
            goto L44
        L38:
            r6 = -1;
            goto L39
        L31:
            r4 = null;
            goto L33
        L5:
            r1 = null;
            goto L7
        }
    }

    @Metadata
    public static final class b {

        @Nullable
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;

        @NotNull
        private String d;
        private long e;

        public b(@Nullable String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, long r6) {
            Intrinsics.g(r3, "httpCode");
            Intrinsics.g(r4, "dspeed");
            Intrinsics.g(r5, "dlsize");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public final long a() {
            return this.e;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        @NotNull
        public final String d() {
            return this.b;
        }

        @Nullable
        public final String e() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L5;
        L21:
            return true;
        L5:
            if ((r8 instanceof b) == false) goto L20;
            b r9 = (b) r8;
            if (Intrinsics.c(this.a, r9.a) == false) goto L20;
            if (Intrinsics.c(this.b, r9.b) == false) goto L20;
            if (Intrinsics.c(this.c, r9.c) == false) goto L20;
            if (Intrinsics.c(this.d, r9.d) == false) goto L20;
            if (this.e != r9.e) goto L17;
            boolean r10 = true;
        L18:
            if (r10 == false) goto L20;
        L17:
            r10 = false;
        L20:
            return false;
        }

        public final void f(@NotNull String r2) {
            Intrinsics.g(r2, "<set-?>");
            this.d = r2;
        }

        public final void g(@NotNull String r2) {
            Intrinsics.g(r2, "<set-?>");
            this.c = r2;
        }

        public final void h(@NotNull String r2) {
            Intrinsics.g(r2, "<set-?>");
            this.b = r2;
        }

        public int hashCode() {
            String r0 = this.a;
            int r1 = 0;
            if (r0 == null) goto L5;
            int r2 = r0.hashCode();
        L6:
            int r3 = r2 * 31;
            String r4 = this.b;
            if (r4 == null) goto L9;
            int r5 = r4.hashCode();
        L10:
            int r6 = (r3 + r5) * 31;
            String r7 = this.c;
            if (r7 == null) goto L13;
            int r8 = r7.hashCode();
        L14:
            int r9 = (r6 + r8) * 31;
            String r10 = this.d;
            if (r10 == null) goto L17;
            r1 = r10.hashCode();
        L17:
            int r11 = (r9 + r1) * 31;
            long r12 = this.e;
            return r11 + ((int) (r12 ^ (r12 >>> 32)));
        L13:
            r8 = 0;
            goto L14
        L9:
            r5 = 0;
            goto L10
        L5:
            r2 = 0;
            goto L6
        }

        public final void i(@Nullable String r1) {
            this.a = r1;
        }

        @NotNull
        public String toString() {
            return "CdnPlayReportInfo(playUrl=" + this.a + ", httpCode=" + this.b + ", dspeed=" + this.c + ", dlsize=" + this.d + ", cdnPlayTime=" + this.e + ")";
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ Ref$ObjectRef a;
        final /* synthetic */ long b;
        final /* synthetic */ Ref$ObjectRef c;
        final /* synthetic */ int d;

        c(Ref$ObjectRef r1, long r2, Ref$ObjectRef r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            n.t(n.k, (String) this.a.element, this.b, (String) this.c.element, this.d, null, 16, null);
            tv.athena.live.utils.a.f("StatisticsUtils", "stopCdnPlayer spendTime = " + this.b + " uri = " + ((String) this.a.element) + " code = " + ((String) this.c.element) + ",playerUid=" + this.d);
        }
    }

    @Metadata
    static final class d implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ Ref$ObjectRef b;
        final /* synthetic */ int c;

        d(long r1, Ref$ObjectRef r3, int r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            n.t(n.k, n.d(), this.a, (String) this.b.element, this.c, null, 16, null);
            tv.athena.live.utils.a.f("StatisticsUtils", "stopCdnPlayerTypeCannel spendTime = " + this.a + " uri = " + n.d() + " code = " + ((String) this.b.element) + ",playerUid=" + this.c);
        }
    }

    static {
        n r0 = new n();
        k = r0;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("StatisticsUtils", "\u200btv.athena.live.utils.StatisticsUtils", "tv.athena.live.utils.StatisticsUtils#<clinit>");
        a = r1;
        e = "";
        f = new HashMap();
        g = "";
        i = new Handler(Looper.getMainLooper());
        j = new ConcurrentHashMap();
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200btv.athena.live.utils.StatisticsUtils").start();
        h = new a(r0, r1.getLooper());
    }

    private n() {
    }

    @JvmStatic
    public static final void B() {
        c = 0;
        Handler r0 = h;
        if (r0 == null) goto L6;
        r0.removeMessages(10002);
        return;
    }

    @JvmStatic
    public static final void C(int r9, @NotNull String r10) {
        Intrinsics.g(r10, RemoteMessageConst.Notification.URL);
        tv.athena.live.utils.a.f("StatisticsUtils", "setCdnPlayInfo playerUid = " + r9 + ",url = " + r10 + ",size=" + j.size());
        b r0 = j.get(Integer.valueOf(r9));
        if (r0 != null) goto L5;
        j.put(Integer.valueOf(r9), new b(r10, "-1", "-1", "-1", System.currentTimeMillis()));
        return;
    L5:
        r0.i(r10);
        r0.h("-1");
        r0.g("-1");
        r0.f("-1");
    }

    @JvmStatic
    public static final void D(@NotNull String r2) {
        Intrinsics.g(r2, "cpSuffix");
        tv.athena.live.utils.a.f("StatisticsUtils", "setCdnPlaySuffix cpSuffix=" + r2);
        e = r2;
    }

    @JvmStatic
    public static final void E(int r3) {
        y();
        Handler r0 = h;
        if (r0 == null) goto L5;
        Message r1 = r0.obtainMessage(10004);
    L6:
        if (r1 == null) goto L8;
        r1.obj = Integer.valueOf(r3);
    L8:
        Handler r4 = h;
        if (r4 == null) goto L12;
        r4.sendMessageDelayed(r1, 60000);
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @JvmStatic
    public static final void F(long r2) {
        z();
        d = r2;
        Handler r3 = h;
        if (r3 == null) goto L5;
        Message r4 = r3.obtainMessage(10003);
    L6:
        Handler r5 = h;
        if (r5 == null) goto L10;
        r5.sendMessageDelayed(r4, 60000);
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @JvmStatic
    public static final void G(long r2) {
        x();
        b = r2;
        Handler r3 = h;
        if (r3 == null) goto L5;
        Message r4 = r3.obtainMessage(10001);
    L6:
        Handler r5 = h;
        if (r5 == null) goto L10;
        r5.sendMessageDelayed(r4, 60000);
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @JvmStatic
    public static final void H(long r2) {
        B();
        c = r2;
        Handler r3 = h;
        if (r3 == null) goto L5;
        Message r4 = r3.obtainMessage(10002);
    L6:
        Handler r5 = h;
        if (r5 == null) goto L10;
        r5.sendMessageDelayed(r4, 60000);
        return;
    L10:
        return;
    L5:
        r4 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.String] */
    @JvmStatic
    public static final void J(int r11) {
        b r0 = j.get(Integer.valueOf(r11));
        if (r0 == null) goto L35;
        long r7 = System.currentTimeMillis() - r0.a();
        Ref$ObjectRef r9 = new Ref$ObjectRef();
        if (r7 > 1000) goto L8;
        T r1 = "stop_cdn_player_0_1";
    L29:
        r9.element = r1;
        Ref$ObjectRef r6 = new Ref$ObjectRef();
        r6.element = d();
        Handler r2 = i;
        if (r2 == null) goto L32;
        Boolean r12 = Boolean.valueOf(r2.postDelayed(new c(r6, r7, r9, r11), PkNationPresenter.MAX_OVER_TIME));
    L33:
        r12.booleanValue();
        return;
    L32:
        r12 = null;
        goto L33
    L8:
        if (r7 > 2000) goto L11;
        r1 = "stop_cdn_player_1_2";
        goto L29
    L11:
        if (r7 > 3000) goto L14;
        r1 = "stop_cdn_player_2_3";
        goto L29
    L14:
        if (r7 > 6000) goto L17;
        r1 = "stop_cdn_player_3_6";
        goto L29
    L17:
        if (r7 > 10000) goto L20;
        r1 = "stop_cdn_player_6_10";
        goto L29
    L20:
        if (r7 > 20000) goto L23;
        r1 = "stop_cdn_player_10_20";
        goto L29
    L23:
        if (r7 > CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L26;
        r1 = "stop_cdn_player_20_30";
        goto L29
    L26:
        if (r7 > 60000) goto L28;
        r1 = "stop_cdn_player_30_60";
        goto L29
    L28:
        r1 = "stop_cdn_player_60_";
        goto L29
    }

    @JvmStatic
    public static final void K(int r5) {
        b r0 = j.get(Integer.valueOf(r5));
        if (r0 == null) goto L10;
        long r1 = System.currentTimeMillis() - r0.a();
        Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = "stop_cdn_player_swipe_cannel";
        Handler r3 = i;
        if (r3 == null) goto L7;
        Boolean r6 = Boolean.valueOf(r3.postDelayed(new d(r1, r2, r5), 10000));
    L8:
        r6.booleanValue();
        return;
    L7:
        r6 = null;
        goto L8
    }

    @JvmStatic
    public static final void L(int r2, @Nullable String r3) {
        tv.athena.live.utils.a.f("StatisticsUtils", "updateCdnDdspeed playerUid=" + r2 + ",dspeed=" + r3);
        b r4 = j.get(Integer.valueOf(r2));
        if (r4 == null) goto L9;
        if (r3 != null) goto L7;
        r3 = "-1";
    L7:
        r4.g(r3);
        return;
    }

    @JvmStatic
    public static final void M(int r2, @Nullable String r3) {
        tv.athena.live.utils.a.f("StatisticsUtils", "updateCdnDlsize playerUid=" + r2 + ",dlsize=" + r3);
        b r4 = j.get(Integer.valueOf(r2));
        if (r4 == null) goto L9;
        if (r3 != null) goto L7;
        r3 = "-1";
    L7:
        r4.f(r3);
        return;
    }

    @JvmStatic
    public static final void N(int r2, @Nullable String r3) {
        tv.athena.live.utils.a.f("StatisticsUtils", "updateCdnHttpCode playerUid=" + r2 + ",httpCode=" + r3);
        b r4 = j.get(Integer.valueOf(r2));
        if (r4 == null) goto L9;
        if (r3 != null) goto L7;
        r3 = "-1";
    L7:
        r4.h(r3);
        return;
    }

    @JvmStatic
    public static final void a(@NotNull String r10, long r11) {
        Intrinsics.g(r10, "what");
        Long r0 = f.get(r10);
        if (r0 == null) goto L6;
        long r12 = System.currentTimeMillis();
        Intrinsics.d(r0, "it");
        r11 = r12 - r0.longValue();
    L6:
        if (r11 != 0) goto L9;
        return;
    L9:
        if (r11 > 3000) goto L13;
        String r1 = "stop_thunder_player_0_3";
    L11:
        String r8 = r1;
        n r2 = k;
        tv.athena.live.constants.a r9 = tv.athena.live.constants.a.k;
        v(r2, r9.i(), r11, r8, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "StopThunderPlay spendTime = " + r11 + " uri = " + r9.i() + " code = " + r8 + " what = " + r10);
        return;
    L13:
        if (r11 > 6000) goto L16;
        r1 = "stop_thunder_player_3_6";
        goto L11
    L16:
        if (r11 > 10000) goto L18;
        r1 = "stop_thunder_player_6_10";
        goto L11
    L18:
        r1 = "stop_thunder_player_10_";
        goto L11
    }

    public static /* synthetic */ void b(String r0, long r1, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r1 = 0;
    L5:
        a(r0, r1);
    }

    @JvmStatic
    @NotNull
    public static final String d() {
        return tv.athena.live.constants.a.k.a() + e;
    }

    @JvmStatic
    public static final void e(@NotNull String r12, int r13) {
        Intrinsics.g(r12, "code");
        ConcurrentHashMap<Integer, b> r0 = j;
        if (r0 == null) goto L7;
        b r14 = r0.remove(Integer.valueOf(r13));
        if (r14 == null) goto L7;
        long r1 = r14.a();
    L8:
        long r2 = System.currentTimeMillis() - r1;
        v(k, d(), r2, r12, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyCdnPlay spendTime = " + r2 + " uri = " + d() + " code = " + r12);
        return;
    L7:
        r1 = System.currentTimeMillis();
        goto L8
    }

    @JvmStatic
    public static final void f(int r10, int r11) {
        b r12 = j.remove(Integer.valueOf(r11));
        if (r12 == null) goto L6;
        String r13 = "error_cdn_player_" + r10;
        long r0 = System.currentTimeMillis() - r12.a();
        y();
        v(k, d(), r0, r13, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyCdnPlayError spendTime = " + r0 + " uri = " + d() + " code = " + r13);
        return;
    }

    @JvmStatic
    public static final void g(@NotNull String r9, long r10) {
        Intrinsics.g(r9, "code");
        n r1 = k;
        tv.athena.live.constants.a r0 = tv.athena.live.constants.a.k;
        v(r1, r0.b(), r10, r9, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyJoinRoom spendTime = " + r10 + " uri = " + r0.b() + " code = " + r9);
        d = 0;
    }

    @JvmStatic
    public static final void h() {
        if (d == 0) goto L16;
        long r0 = System.currentTimeMillis() - d;
        if (r0 > 3000) goto L8;
        String r4 = "leave_room_0_3";
    L14:
        n r6 = k;
        tv.athena.live.constants.a r5 = tv.athena.live.constants.a.k;
        v(r6, r5.b(), r0, r4, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyLeaveRoom spendTime = " + r0 + " uri = " + r5.b() + " code = " + r4);
        d = 0;
        return;
    L8:
        if (r0 > 6000) goto L11;
        r4 = "leave_room_3_6";
        goto L14
    L11:
        if (r0 > 10000) goto L13;
        r4 = "leave_room_6_10";
        goto L14
    L13:
        r4 = "leave_room_10_";
        goto L14
    }

    @JvmStatic
    public static final void i(@NotNull String r1, long r2, @NotNull String r4) {
        Intrinsics.g(r1, "uri");
        Intrinsics.g(r4, "code");
        j(r1, r2, r4, null);
    }

    @JvmStatic
    public static final void j(@NotNull String r7, long r8, @NotNull String r10, @Nullable HashMap<String, String> r11) {
        Intrinsics.g(r7, "uri");
        Intrinsics.g(r10, "code");
        k.u(r7, r8, r10, r11);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyServiceApi spendTime = " + r8 + " uri = " + r7 + " code = " + r10 + " map = " + r11);
    }

    @JvmStatic
    public static final void k(@NotNull String r9, long r10) {
        Intrinsics.g(r9, "code");
        if (Intrinsics.c("0", r9) == false) goto L5;
        r10 = System.currentTimeMillis() - b;
    L5:
        n r0 = k;
        tv.athena.live.constants.a r8 = tv.athena.live.constants.a.k;
        v(r0, r8.e(), r10, r9, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyStartLiveForAudio spendTime = " + r10 + " uri = " + r8.e() + " code = " + r9);
    }

    public static /* synthetic */ void l(String r0, long r1, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r1 = 0;
    L5:
        k(r0, r1);
    }

    @JvmStatic
    public static final void m(@NotNull String r9, long r10) {
        Intrinsics.g(r9, "code");
        if (Intrinsics.c("0", r9) == false) goto L5;
        r10 = System.currentTimeMillis() - c;
    L5:
        n r0 = k;
        tv.athena.live.constants.a r8 = tv.athena.live.constants.a.k;
        v(r0, r8.f(), r10, r9, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyStartLiveForVideo spendTime = " + r10 + " uri = " + r8.f() + " code = " + r9);
    }

    public static /* synthetic */ void n(String r0, long r1, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r1 = 0;
    L5:
        m(r0, r1);
    }

    @JvmStatic
    public static final void o() {
        if (b == 0) goto L16;
        long r0 = System.currentTimeMillis() - b;
        if (r0 > 3000) goto L8;
        String r2 = "stop_live_audio_0_3";
    L14:
        n r4 = k;
        tv.athena.live.constants.a r3 = tv.athena.live.constants.a.k;
        v(r4, r3.e(), r0, r2, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyStopLiveForAudio spendTime = " + r0 + " uri = " + r3.e() + " code = " + r2);
        return;
    L8:
        if (r0 > 6000) goto L11;
        r2 = "stop_live_audio_3_6";
        goto L14
    L11:
        if (r0 > 10000) goto L13;
        r2 = "stop_live_audio_6_10";
        goto L14
    L13:
        r2 = "stop_live_audio_10_";
        goto L14
    }

    @JvmStatic
    public static final void p() {
        if (c == 0) goto L22;
        long r0 = System.currentTimeMillis() - c;
        if (r0 > 1000) goto L8;
        String r2 = "stop_live_video_0_1";
    L20:
        n r4 = k;
        tv.athena.live.constants.a r3 = tv.athena.live.constants.a.k;
        v(r4, r3.f(), r0, r2, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyStopLiveForVideo spendTime = " + r0 + " uri = " + r3.f() + " code = " + r2);
        return;
    L8:
        if (r0 > 2000) goto L11;
        r2 = "stop_live_video_1_2";
        goto L20
    L11:
        if (r0 > 3000) goto L14;
        r2 = "stop_live_video_2_3";
        goto L20
    L14:
        if (r0 > 6000) goto L17;
        r2 = "stop_live_video_3_6";
        goto L20
    L17:
        if (r0 > 10000) goto L19;
        r2 = "stop_live_video_6_10";
        goto L20
    L19:
        r2 = "stop_live_video_10_";
        goto L20
    }

    @JvmStatic
    public static final void q(@NotNull String r9, @NotNull String r10, long r11) {
        Intrinsics.g(r9, "what");
        Intrinsics.g(r10, "code");
        if (Intrinsics.c("0", r10) == false) goto L7;
        Long r0 = f.get(r9);
        if (r0 == null) goto L7;
        long r12 = System.currentTimeMillis();
        Intrinsics.d(r0, "it");
        r11 = r12 - r0.longValue();
    L7:
        n r1 = k;
        tv.athena.live.constants.a r8 = tv.athena.live.constants.a.k;
        v(r1, r8.i(), r11, r10, null, 8, null);
        tv.athena.live.utils.a.f("StatisticsUtils", "notifyThunderPlay spendTime = " + r11 + " uri = " + r8.i() + " code = " + r10 + " what = " + r9);
    }

    public static /* synthetic */ void r(String r0, String r1, long r2, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r2 = 0;
    L5:
        q(r0, r1, r2);
    }

    private final void s(String r9, long r10, String r12, int r13, HashMap<String, String> r14) {
        b r0 = j.remove(Integer.valueOf(r13));
        if (r0 == null) goto L20;
        if (r14 != null) goto L7;
        r14 = new HashMap();
    L7:
        HashMap<String, String> r7 = r14;
        r7.put("uid", g);
        String r15 = r0.e();
        if (r15 != null) goto L11;
        r15 = "-1";
    L11:
        r7.put("playUrl", r15);
        r7.put("httpCode", String.valueOf(r0.d()));
        r7.put("dspeed", String.valueOf(r0.c()));
        r7.put("dlsize", String.valueOf(r0.b()));
        tv.athena.live.utils.a.f("StatisticsUtils", "reportCdnReturnCode playerUid=" + r13 + ",uid = " + g + ",playUrl = " + r0.e() + ",httpCode = " + r0.d() + ",dspeed = " + r0.c() + ",dlsize = " + r0.b() + ",time=" + r10);
        if (r7.containsKey("transport_type") == true) goto L18;
        tv.athena.live.basesdk.liveroom.b r16 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r16, "LivePlatformSdk.getInstance()");
        if (r16.v() == false) goto L16;
        String r17 = "custom";
    L17:
        r7.put("transport_type", r17);
        goto L18
    L16:
        r17 = "yyservice";
    L18:
        HiidoSDK.o().y(50333, r9, r10, r12, r7);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void t(n r7, String r8, long r9, String r11, int r12, HashMap r13, int r14, Object r15) {
        if ((r14 & 16) == 0) goto L5;
        r13 = null;
    L5:
        r7.s(r8, r9, r11, r12, r13);
    }

    private final void u(String r8, long r9, String r11, HashMap<String, String> r12) {
        if (r12 != null) goto L5;
        r12 = new HashMap();
    L5:
        HashMap<String, String> r6 = r12;
        r6.put("uid", g);
        tv.athena.live.utils.a.f("StatisticsUtils", "reportReturnCode uid = " + g);
        if (r6.containsKey("transport_type") == true) goto L12;
        tv.athena.live.basesdk.liveroom.b r0 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r0, "LivePlatformSdk.getInstance()");
        if (r0.v() == false) goto L10;
        String r1 = "custom";
    L11:
        r6.put("transport_type", r1);
        goto L12
    L10:
        r1 = "yyservice";
    L12:
        HiidoSDK.o().y(50333, r8, r9, r11, r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void v(n r6, String r7, long r8, String r10, HashMap r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        r11 = null;
    L5:
        r6.u(r7, r8, r10, r11);
    }

    @JvmStatic
    public static final void w() {
        f.clear();     // Catch: Throwable -> L8
        Handler r1 = h;     // Catch: Throwable -> L8
        if (r1 == null) goto L6;
        r1.removeCallbacksAndMessages(null);     // Catch: Throwable -> L8
    L6:
        tv.athena.live.utils.a.f("StatisticsUtils", "resetAll");     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        tv.athena.live.utils.a.c("StatisticsUtils", "resetAll error " + th.getMessage());
    }

    @JvmStatic
    public static final void x() {
        b = 0;
        Handler r0 = h;
        if (r0 == null) goto L6;
        r0.removeMessages(10001);
        return;
    }

    @JvmStatic
    public static final void y() {
        tv.athena.live.utils.a.f("StatisticsUtils", "resetCdnPlayerTime");
        Handler r0 = h;
        if (r0 == null) goto L6;
        r0.removeMessages(10004);
        return;
    }

    @JvmStatic
    public static final void z() {
        d = 0;
        Handler r0 = h;
        if (r0 == null) goto L6;
        r0.removeMessages(10003);
        return;
    }

    public final void A(@NotNull String r5) {
        Intrinsics.g(r5, "uid");
        int r0 = c(r5);     // Catch: Throwable -> L8
        f.remove(String.valueOf(r0));     // Catch: Throwable -> L8
        Handler r1 = h;     // Catch: Throwable -> L8
        if (r1 == null) goto L6;
        r1.removeMessages(r0);     // Catch: Throwable -> L8
    L6:
        tv.athena.live.utils.a.f("StatisticsUtils", "resetThunderPlayTime uid = " + r5 + " + what = " + r0);     // Catch: Throwable -> L8
        return;
    }

    public final void I(@NotNull String r4, long r5) {
        Intrinsics.g(r4, "uid");
        A(r4);     // Catch: Throwable -> L12
        int r0 = c(r4);     // Catch: Throwable -> L12
        f.put(String.valueOf(r0), Long.valueOf(r5));     // Catch: Throwable -> L12
        Handler r6 = h;     // Catch: Throwable -> L12
        if (r6 == null) goto L6;
        Message r7 = r6.obtainMessage(r0);     // Catch: Throwable -> L12
    L7:
        Handler r8 = h;     // Catch: Throwable -> L12
        if (r8 == null) goto L10;
        r8.sendMessageDelayed(r7, 60000);     // Catch: Throwable -> L12
    L10:
        tv.athena.live.utils.a.f("StatisticsUtils", "setThunderPlayTime uid = " + r4 + " + what = " + r0);     // Catch: Throwable -> L12
        return;
    L6:
        r7 = null;
    }

    public final int c(@NotNull String r5) {
        Intrinsics.g(r5, "uid");
        return ((int) (Long.parseLong(r5) % ((long) HwBuildEx.VersionCodes.CUR_DEVELOPMENT))) + 20000;
    L6:
        return -1;
    }
}
