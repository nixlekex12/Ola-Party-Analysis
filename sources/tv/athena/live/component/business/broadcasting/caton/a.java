package tv.athena.live.component.business.broadcasting.caton;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.thunder.livesdk.ThunderEventHandler;
import com.yy.base.taskexecutor.hook.f;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.ILivePublishQualityListener;
import tv.athena.live.api.broadcast.bean.AthCatonPromptInfo;
import tv.athena.live.api.broadcast.bean.CatonPromptBroadcastInfo;
import tv.athena.live.api.broadcast.bean.LivePublishQuality;
import tv.athena.live.api.broadcast.bean.LivePublishQualityV2;
import tv.athena.live.api.broadcast.bean.LiveRobotQuality;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.player.statistics.StatisticsReport;
import tv.athena.live.utils.d;
import tv.athena.live.utils.v;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {
    private static final HandlerThread a = null;
    private static Handler b;
    private static AthCatonPromptInfo c;
    private static CatonPromptBroadcastInfo d;
    private static ILivePublishQualityListener e;
    private static long f;
    private static String g;
    private static long h;
    private static ConcurrentLinkedQueue<Integer> i;
    private static ConcurrentLinkedQueue<Long> j;
    private static ConcurrentLinkedQueue<Long> k;
    private static ConcurrentLinkedQueue<Long> l;
    private static ConcurrentLinkedQueue<Integer> m;
    private static ConcurrentLinkedQueue<ThunderEventHandler.LocalVideoStats> n;
    private static int o;
    public static final a p = null;

    /* JADX INFO: renamed from: tv.athena.live.component.business.broadcasting.caton.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class HandlerC2857a extends Handler {
        final /* synthetic */ a a;

        HandlerC2857a(a r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(@Nullable Message r14) {
            Integer r0 = null;
            if (r14 == null) goto L5;
            Integer r1 = Integer.valueOf(r14.what);
        L7:
            if (r1 == null) goto L27;
            if (r1.intValue() != 10001) goto L27;
            StringBuilder r2 = new StringBuilder();     // Catch: Exception -> L24
            r2.append("handleMessage NOTIFY_FRAME_ARRIVED mCurrentFrameRate=");     // Catch: Exception -> L24
            a r4 = a.p;     // Catch: Exception -> L24
            r2.append(a.c(r4));     // Catch: Exception -> L24
            tv.athena.live.utils.a.f("CatonPromptStrategyImpl", r2.toString());     // Catch: Exception -> L24
            if (a.c(r4) > 0) goto L14;
            return;
        L14:
            if (r14 == null) goto L16;
            Object r3 = r14.obj;     // Catch: Exception -> L24
        L18:
            if ((r3 instanceof b) == true) goto L20;
            r3 = null;
        L20:
            b r5 = (b) r3;     // Catch: Exception -> L24
            if (r5 == null) goto L74;
            a.f(r4, r5.d(), r5.a(), r5.b(), r5.c());     // Catch: Exception -> L24
        L74:
            StringBuilder r6 = new StringBuilder();
            r6.append(" what = ");
            if (r14 == null) goto L77;
            r0 = Integer.valueOf(r14.what);
        L77:
            r6.append(r0);
            tv.athena.live.utils.a.f("CatonPromptStrategyImpl", r6.toString());
            return;
        L16:
            r3 = null;
        L24:
            e = move-exception;
            tv.athena.live.utils.a.d("CatonPromptStrategyImpl", "handleMessage", e);
        L27:
            if (r1 == null) goto L33;
            if (r1.intValue() != 10005) goto L33;
            a.a(a.p, 0, LivePublishQuality.CatTonLeval.HIGH, 0, 2);
        L33:
            if (r1 == null) goto L43;
            if (r1.intValue() != 10002) goto L43;
            a r7 = a.p;
            CatonPromptBroadcastInfo r8 = a.b(r7);
            if (r8 == null) goto L40;
            int r9 = r8.getFrameRate();
        L41:
            tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "handleMessage " + r9 + " ," + a.c(r7));
            a.g(r7, r9);
            goto L74
        L40:
            r9 = 0;
        L43:
            if (r1 == null) goto L61;
            if (r1.intValue() != 10003) goto L61;
            if (r14 == null) goto L49;
            Object r10 = r14.obj;
        L51:
            if ((r10 instanceof ThunderEventHandler.LocalVideoStats) == true) goto L53;
            r10 = null;
        L53:
            ThunderEventHandler.LocalVideoStats r11 = (ThunderEventHandler.LocalVideoStats) r10;
            if (r11 == null) goto L74;
            ConcurrentLinkedQueue r12 = a.d(a.p);
            if (r12 == null) goto L58;
            Boolean r13 = Boolean.valueOf(r12.add(r11));
        L59:
            r13.booleanValue();
            goto L74
        L58:
            r13 = null;
            goto L59
        L49:
            r10 = null;
        L61:
            if (r1 == null) goto L74;
            if (r1.intValue() != 10004) goto L74;
            if (r14 == null) goto L67;
            Object r15 = r14.obj;
        L69:
            if ((r15 instanceof c) == true) goto L71;
            r15 = null;
        L71:
            c r16 = (c) r15;
            if (r16 == null) goto L74;
            a.e(a.p).add(Integer.valueOf(r16.a()));
            goto L74
        L67:
            r15 = null;
            goto L69
        L5:
            r1 = null;
            goto L7
        }
    }

    @Metadata
    public static final class b {
        private final double a;
        private final long b;
        private final long c;
        private final long d;

        public b(double r1, long r3, long r5, long r7) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
            this.d = r7;
        }

        public final long a() {
            return this.b;
        }

        public final long b() {
            return this.c;
        }

        public final long c() {
            return this.d;
        }

        public final double d() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L5;
        L25:
            return true;
        L5:
            if ((r8 instanceof b) == false) goto L24;
            b r9 = (b) r8;
            if (Double.compare(this.a, r9.a) != 0) goto L24;
            if (this.b != r9.b) goto L11;
            boolean r1 = true;
        L12:
            if (r1 == false) goto L24;
            if (this.c != r9.c) goto L16;
            boolean r2 = true;
        L17:
            if (r2 == false) goto L24;
            if (this.d != r9.d) goto L21;
            boolean r10 = true;
        L22:
            if (r10 == false) goto L24;
        L21:
            r10 = false;
            goto L22
        L16:
            r2 = false;
            goto L17
        L11:
            r1 = false;
        L24:
            return false;
        }

        public int hashCode() {
            long r0 = Double.doubleToLongBits(this.a);
            int r1 = ((int) (r0 ^ (r0 >>> 32))) * 31;
            long r3 = this.b;
            int r2 = (r1 + ((int) (r3 ^ (r3 >>> 32)))) * 31;
            long r4 = this.c;
            int r5 = (r2 + ((int) (r4 ^ (r4 >>> 32)))) * 31;
            long r6 = this.d;
            return r5 + ((int) (r6 ^ (r6 >>> 32)));
        }

        @NotNull
        public String toString() {
            return "FrameInfo(processTime=" + this.a + ", beautyFrameTime=" + this.b + ", encodeTime=" + this.c + ", maxTime=" + this.d + ")";
        }
    }

    @Metadata
    public static final class c {
        private final int a;

        public c(int r1) {
            this.a = r1;
        }

        public final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L5;
        L13:
            return true;
        L5:
            if ((r4 instanceof c) == true) goto L7;
        L12:
            return false;
        L7:
            if (this.a != ((c) r4).a) goto L9;
            boolean r5 = true;
        L10:
            if (r5 == false) goto L12;
        L9:
            r5 = false;
            goto L10
        }

        public int hashCode() {
            return this.a;
        }

        @NotNull
        public String toString() {
            return "TxQuality(txQuality=" + this.a + ")";
        }
    }

    static {
        a r0 = new a();
        p = r0;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("CatonPromptStrategyImpl", "\u200btv.athena.live.component.business.broadcasting.caton.CatonPromptStrategyImpl", "tv.athena.live.component.business.broadcasting.caton.CatonPromptStrategyImpl#<clinit>");
        a = r1;
        f = System.currentTimeMillis();
        g = v.a();
        h = System.currentTimeMillis();
        h = System.currentTimeMillis();
        f.h(r1, "\u200btv.athena.live.component.business.broadcasting.caton.CatonPromptStrategyImpl").start();
        b = new HandlerC2857a(r0, r1.getLooper());
        i = new ConcurrentLinkedQueue();
        j = new ConcurrentLinkedQueue();
        k = new ConcurrentLinkedQueue();
        l = new ConcurrentLinkedQueue();
        m = new ConcurrentLinkedQueue();
        n = new ConcurrentLinkedQueue();
    }

    private a() {
    }

    public static final /* synthetic */ void a(a r0, int r1, LivePublishQuality.CatTonLeval r2, long r3, int r5) {
        r0.h(r1, r2, r3, r5);
    }

    public static final /* synthetic */ CatonPromptBroadcastInfo b(a r0) {
        return d;
    }

    public static final /* synthetic */ int c(a r0) {
        return o;
    }

    public static final /* synthetic */ ConcurrentLinkedQueue d(a r0) {
        return n;
    }

    public static final /* synthetic */ ConcurrentLinkedQueue e(a r0) {
        return m;
    }

    public static final /* synthetic */ void f(a r0, double r1, long r3, long r5, long r7) {
        r0.i(r1, r3, r5, r7);
    }

    public static final /* synthetic */ void g(a r0, int r1) {
        r0.q(r1);
    }

    private final void h(int r23, LivePublishQuality.CatTonLeval r24, long r25, int r27) {
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "doReport reson=" + r23 + ",catTonLeval=" + r24);
        Iterator<T> r2 = i.iterator();
        int r5 = 0;
    L4:
        if (r2.hasNext() == false) goto L6;
        Integer r6 = (Integer) r2.next();
        Intrinsics.d(r6, "it");
        r5 = r5 + r6.intValue();
        goto L4
    L6:
        float r3 = (r5 * 1.0f) / i.size();
        Iterator<T> r7 = i.iterator();
        float r8 = 0.0f;
    L8:
        if (r7.hasNext() == false) goto L10;
        Integer r9 = (Integer) r7.next();
        r8 = r8 + ((r9.intValue() - r3) * (r9.intValue() - r3));
        goto L8
    L10:
        float r10 = r8 / i.size();
        int[] r11 = r.T0(i);
        int r12 = j(r11);
        float r13 = r12;
        if (r13 >= (o * BaseDataConfig.w())) goto L17;
        if (r12 >= BaseDataConfig.A()) goto L17;
        if (r10 >= BaseDataConfig.v()) goto L17;
    L18:
        int r14 = 1;
    L21:
        if ((!m.isEmpty()) == false) goto L27;
        Iterator<T> r15 = m.iterator();
        int r16 = 0;
    L24:
        if (r15.hasNext() == false) goto L26;
        Integer r4 = (Integer) r15.next();
        Intrinsics.d(r4, "it");
        r16 = r16 + r4.intValue();
        goto L24
    L26:
        int r17 = r16 / m.size();
    L29:
        if (r17 >= 4) goto L37;
        if (r24 != LivePublishQuality.CatTonLeval.HIGH) goto L34;
        r17 = 4;
        goto L37
    L34:
        if (r24 != LivePublishQuality.CatTonLeval.DUMP) goto L37;
        r17 = 5;
    L37:
        if ((!n.isEmpty()) == false) goto L43;
        int r1 = ((ThunderEventHandler.LocalVideoStats) r.g0(n)).configBitRate;
        Iterator<T> r18 = n.iterator();
        int r19 = 0;
    L40:
        if (r18.hasNext() == false) goto L42;
        r19 = r19 + ((ThunderEventHandler.LocalVideoStats) r18.next()).encodedBitrate;
        goto L40
    L42:
        int r110 = r19 / n.size();
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "handFrameArrived configBirate=" + r1 + ",encodedBitrate=" + r110 + " ,conclusion=" + r14 + "，networkQuality=" + r17);
    L45:
        if ((!j.isEmpty()) == false) goto L47;
        String r20 = j.toString();
        Intrinsics.d(r20, "mProcessMaxTimeList.toString()");
    L48:
        LivePublishQualityV2 r0 = new LivePublishQualityV2(new LiveRobotQuality(r14, r23, r11), r17, r1, r110);
        ILivePublishQualityListener r21 = e;
        if (r21 == null) goto L51;
        r21.notifyLivePublishQualityV2(r0);
        Unit r22 = Unit.a;
    L51:
        Iterator r26 = k.iterator();
        long r111 = 0;
        int r28 = r17;
        String r29 = r20;
        long r30 = 0;
    L53:
        if (r26.hasNext() == false) goto L55;
        Iterator r210 = r26;
        Long r31 = (Long) r26.next();
        Intrinsics.d(r31, "it");
        r30 = r30 + r31.longValue();
        r26 = r210;
        goto L53
    L55:
        float r32 = (r30 * 1.0f) / k.size();
        if ((!l.isEmpty()) == false) goto L62;
        Iterator<T> r33 = l.iterator();
    L59:
        if (r33.hasNext() == false) goto L61;
        Long r34 = (Long) r33.next();
        Intrinsics.d(r34, "it");
        r111 = r111 + r34.longValue();
        goto L59
    L61:
        r111 = r111 / ((long) l.size());
    L62:
        long r35 = r111;
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "onFrameProcess value=" + r12 + ",mCurrentFrameRate=" + o + "，mProcessTimeList=" + i + ",conclusion=" + r14 + ",variance=" + r10);
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r36 = new tv.athena.live.player.statistics.hiido.fpflow.b.C2874b().b(new tv.athena.live.player.statistics.hiido.b.a().b("lpfcatonpromptflow").a());
        tv.athena.live.player.statistics.common.a r112 = tv.athena.live.player.statistics.common.a.d;
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r37 = r36.c(Long.parseLong(r112.a()));
        AthCatonPromptInfo r113 = c;
        if (r113 == null) goto L67;
        String r114 = r113.getEuid();
        if (r114 == null) goto L67;
    L68:
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r38 = r37.i(r114);
        AthCatonPromptInfo r115 = c;
        if (r115 == null) goto L73;
        String r116 = r115.getCln();
        if (r116 == null) goto L73;
    L74:
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r39 = r38.f(r116);
        AthCatonPromptInfo r117 = c;
        if (r117 == null) goto L79;
        String r118 = r117.getAppinfo();
        if (r118 == null) goto L79;
    L80:
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r40 = r39.d(r118).r(r112.c());
        AthCatonPromptInfo r119 = c;
        if (r119 == null) goto L85;
        String r120 = r119.getFd1();
        if (r120 == null) goto L85;
    L86:
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r41 = r40.k(r120);
        AthCatonPromptInfo r121 = c;
        if (r121 == null) goto L91;
        String r122 = r121.getFd2();
        if (r122 == null) goto L91;
    L92:
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r42 = r41.l(r122);
        AthCatonPromptInfo r123 = c;
        if (r123 == null) goto L97;
        String r124 = r123.getHdid();
        if (r124 == null) goto L97;
    L98:
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r43 = r42.m(r124).h(2);
        AthCatonPromptInfo r125 = c;
        if (r125 == null) goto L103;
        String r126 = r125.getVer();
        if (r126 == null) goto L103;
    L104:
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r44 = r43.x(r126);
        String r127 = g;
        Intrinsics.d(r127, "mUUID");
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r45 = r44.v(r127);
        d.a r128 = d.b;
        tv.athena.live.player.statistics.hiido.fpflow.b.C2874b r46 = r45.q(r128.a()).n(r128.b());
        CatonPromptBroadcastInfo r129 = d;
        if (r129 == null) goto L109;
        String r130 = r129.getQxd();
        if (r130 == null) goto L109;
        String r131 = r130;
    L110:
        tv.athena.live.component.business.broadcasting.caton.b.C2858b r47 = new tv.athena.live.component.business.broadcasting.caton.b.C2858b().b(r46.s(r131).a());
        CatonPromptBroadcastInfo r132 = d;
        if (r132 == null) goto L113;
        int r133 = r132.getFrameRate();
    L114:
        tv.athena.live.component.business.broadcasting.caton.b.C2858b r48 = r47.n(r133);
        CatonPromptBroadcastInfo r134 = d;
        if (r134 == null) goto L117;
        int r135 = r134.getCamera();
    L118:
        tv.athena.live.component.business.broadcasting.caton.b.C2858b r49 = r48.f(r135);
        String r136 = i.toString();
        Intrinsics.d(r136, "mProcessTimeList.toString()");
        tv.athena.live.component.business.broadcasting.caton.b.C2858b r50 = r49.m(r136).c(r3).r((int) (System.currentTimeMillis() - f)).q((int) (System.currentTimeMillis() - h)).u(r10).p(r13);
        String r51 = k.toString();
        Intrinsics.d(r51, "mBeautyFrameTimeList.toString()");
        tv.athena.live.component.business.broadcasting.caton.b.C2858b r52 = r50.e(r51).l(r29).h(r1).i(r110).d(r32);
        String r53 = l.toString();
        Intrinsics.d(r53, "mEncodeFrameTimeList.toString()");
        tv.athena.live.component.business.broadcasting.caton.b.C2858b r54 = r52.k(r53).s(r28);
        String r55 = m.toString();
        Intrinsics.d(r55, "mTxQualityList.toString()");
        String r56 = r54.t(r55).j(r35).g(r14).o(r27).a().a();
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "handleMessage result = " + r56);
        StatisticsReport.e.a().d(r56);
        r();
        return;
    L117:
        r135 = -1;
        goto L118
    L113:
        r133 = -1;
    L109:
        r131 = "-1";
    L103:
        r126 = "-1";
    L97:
        r124 = "-1";
    L91:
        r122 = "-1";
    L85:
        r120 = "-1";
    L79:
        r118 = "-1";
    L73:
        r116 = "-1";
    L67:
        r114 = "-1";
        goto L68
    L47:
        r20 = "-1";
        goto L48
    L43:
        r1 = -1;
        r110 = -1;
        goto L45
    L27:
        r17 = -1;
    L17:
        if (r25 > BaseDataConfig.z()) goto L18;
        r14 = 0;
        goto L21
    }

    private final void i(double r7, long r9, long r11, long r13) {
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "handFrameArrived processTime=" + r7 + ",beautyFrameTime=" + r9 + ",encodeTime=" + r11 + ",maxTime=" + r13);
        i.add(Integer.valueOf((int) (((double) 1000) / r7)));
        j.add(Long.valueOf(r13));
        l.add(Long.valueOf(r11));
        k.add(Long.valueOf(r9));
        if (r13 > BaseDataConfig.z()) goto L7;
        if (i.size() == BaseDataConfig.C()) goto L7;
        return;
    L7:
        if (r13 <= BaseDataConfig.z()) goto L9;
        int r1 = 1;
    L11:
        if (i.size() != BaseDataConfig.C()) goto L13;
        int r5 = 0;
    L14:
        h(r1, LivePublishQuality.CatTonLeval.NORMAL, r13, r5);
        return;
    L13:
        r5 = 1;
        goto L14
    L9:
        r1 = 0;
        goto L11
    }

    private final int p(int[] r3, int r4, int r5) {
        int r0 = r3[r4];
    L3:
        if (r4 >= r5) goto L17;
    L4:
        if (r4 >= r5) goto L8;
        if (r3[r5] < r0) goto L8;
        r5 = r5 - 1;
    L8:
        if (r4 >= r5) goto L11;
        r3[r4] = r3[r5];
        r4 = r4 + 1;
    L11:
        if (r4 >= r5) goto L15;
        if (r3[r4] > r0) goto L15;
        r4 = r4 + 1;
    L15:
        if (r4 >= r5) goto L3;
        r3[r5] = r3[r4];
        r5 = r5 - 1;
        goto L3
    L17:
        r3[r4] = r0;
        return r4;
    }

    private final void q(int r3) {
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "reset frameRate=" + r3);
        o = r3;
        r();
    }

    private final void r() {
        i.clear();
        k.clear();
        m.clear();
        n.clear();
        j.clear();
        l.clear();
        f = System.currentTimeMillis();
    }

    public final int j(@NotNull int[] r5) {
        Intrinsics.g(r5, "nums");
        if (r5.length != 0) goto L5;
        return 0;
    L5:
        int r0 = r5.length - 1;
        int r2 = p(r5, 0, r0);
        if ((r5.length % 2) != 0) goto L14;
    L8:
        if (r2 == ((r5.length / 2) - 1)) goto L20;
        if (r2 > ((r5.length / 2) - 1)) goto L11;
        r2 = p(r5, r2 + 1, r0);
        goto L8
    L11:
        r2 = p(r5, 0, r2 - 1);
    L20:
        return r5[r2];
    L14:
        if (r2 == (r5.length / 2)) goto L20;
        if (r2 > (r5.length / 2)) goto L17;
        r2 = p(r5, r2 + 1, r0);
        goto L14
    L17:
        r2 = p(r5, 0, r2 - 1);
        goto L14
    }

    public final void k(@NotNull LivePublishQuality r3) {
        Intrinsics.g(r3, "it");
        if (r3.getCatTonLeval() != LivePublishQuality.CatTonLeval.DUMP) goto L5;
    L6:
        Handler r4 = b;
        if (r4 == null) goto L9;
        Message r5 = r4.obtainMessage(10005);
    L10:
        Handler r0 = b;
        if (r0 == null) goto L15;
        r0.sendMessage(r5);
        return;
    L15:
        return;
    L9:
        r5 = null;
        goto L10
    L5:
        if (r3.getCatTonLeval() == LivePublishQuality.CatTonLeval.HIGH) goto L6;
    }

    public void l(@Nullable ILivePublishQualityListener r1) {
        e = r1;
    }

    public void m(double r14, long r16, long r18, long r20) {
        StringBuilder r0 = new StringBuilder();     // Catch: Exception -> L20
        r0.append("onFrameProcess processTime=");     // Catch: Exception -> L20
        r0.append(r14);     // Catch: Exception -> L20
        r0.append(",mHandler=");     // Catch: Exception -> L20
        r0.append(b);     // Catch: Exception -> L20
        r0.append(',');     // Catch: Exception -> L20
        r0.append(this);     // Catch: Exception -> L18
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", r0.toString());     // Catch: Exception -> L18
        if (r14 > 0) goto L8;
        return;
    L8:
        Handler r1 = b;     // Catch: Exception -> L18
        if (r1 == null) goto L11;
        Message r2 = r1.obtainMessage(10001);     // Catch: Exception -> L18
    L12:
        if (r2 == null) goto L14;
        r2.obj = new b(r14, r16, r18, r20);     // Catch: Exception -> L18
    L14:
        Handler r3 = b;     // Catch: Exception -> L18
        if (r3 == null) goto L28;
        r3.sendMessage(r2);     // Catch: Exception -> L18
        return;
    L28:
        return;
    L11:
        r2 = null;
    L18:
        e = e;
    L22:
        tv.athena.live.utils.a.d("CatonPromptStrategyImpl", "onFrameProcess", e);
        return;
    L20:
        e = e;
        goto L22
    }

    public final void n(@NotNull ThunderEventHandler.LocalVideoStats r3) {
        Intrinsics.g(r3, "localVideoStats");
        if (r3.encodedFrameWidth < 65535) goto L5;
        return;
    L5:
        if (r3.encodedFrameHeight >= 65535) goto L19;
        Handler r0 = b;
        if (r0 == null) goto L10;
        Message r1 = r0.obtainMessage(10003);
    L11:
        if (r1 == null) goto L13;
        r1.obj = r3;
    L13:
        Handler r4 = b;
        if (r4 == null) goto L18;
        r4.sendMessage(r1);
        return;
    L18:
        return;
    L10:
        r1 = null;
        goto L11
    }

    public final void o(@Nullable String r4, int r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onTxQualityNotify uid=");
        r0.append(r4);
        r0.append(",txQuality=");
        r0.append(r5);
        r0.append(",euid=");
        AthCatonPromptInfo r1 = c;
        Message r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getEuid();
    L6:
        r0.append(r3);
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", r0.toString());
        if (TextUtils.equals(r4, "0") == false) goto L17;
        Handler r6 = b;
        if (r6 == null) goto L11;
        r2 = r6.obtainMessage(10004);
    L11:
        if (r2 == null) goto L13;
        r2.obj = new c(r5);
    L13:
        Handler r7 = b;
        if (r7 == null) goto L18;
        r7.sendMessage(r2);
        return;
    L18:
        return;
    L17:
        return;
    L5:
        r3 = null;
        goto L6
    }

    public final void s(@Nullable AthCatonPromptInfo r2) {
        r();
        c = r2;
        g = v.a();
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "updateAthCatonPromptInfo " + c);
    }

    public final void t(@Nullable CatonPromptBroadcastInfo r5) {
        d = r5;
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "updateCatonPromptBroadcastInfo " + d);
        CatonPromptBroadcastInfo r6 = d;
        if (r6 == null) goto L12;
        tv.athena.live.utils.a.f("CatonPromptStrategyImpl", "updateCatonPromptBroadcastInfo " + r6.getQxd() + ',' + r6.getFrameRate() + ',' + r6.getCamera());
        Handler r7 = b;
        if (r7 == null) goto L7;
        Message r8 = r7.obtainMessage(10002);
    L8:
        Handler r0 = b;
        if (r0 == null) goto L13;
        r0.sendMessage(r8);
        return;
    L13:
        return;
    L7:
        r8 = null;
        goto L8
    }
}
