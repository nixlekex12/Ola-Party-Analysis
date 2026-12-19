package com.tencent.tcr.sdk.plugin.webrtc;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.concurrent.ScheduledFuture;
import org.twebrtc.RTCStats;
import org.twebrtc.RTCStatsCollectorCallback;
import org.twebrtc.RTCStatsReport;
import org.twebrtc.StatsObserver;
import org.twebrtc.StatsReport;

/* JADX INFO: loaded from: classes4.dex */
public class t extends Observable implements RTCStatsCollectorCallback, StatsObserver {
    public static final /* synthetic */ int h = 0;
    public final double[] a;
    public com.tencent.tcr.sdk.plugin.constant.b b;

    @Nullable
    public b c;

    @Nullable
    public b d;

    @Nullable
    public volatile ScheduledFuture<?> e;
    public boolean f;
    public boolean g;

    public static class a {
        public static final t a = null;

        static {
            a = new t();
        }
    }

    public static class b {
        public long a;
        public long b;
        public int c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;
        public long l;
        public long m;
        public double n;
        public double o;
        public long p;
        public long q;
        public long r;
        public int s;
        public long t;
        public long u;
        public long v;
        public long w;
        public long x;

        public b() {
        }

        public String toString() {
            return "StatsRecord{timestamp=" + this.a + ", videoPacketsReceived=" + this.b + ", videoPacketsLost=" + this.c + ", nackCount=" + this.d + ", bytesReceived=" + this.e + ", videoBytesReceived=" + this.f + ", frameWidth=" + this.g + ", frameHeight=" + this.h + ", framesReceived=" + this.i + ", framesDecoded=" + this.j + ", framesDropped=" + this.k + ", rtt=" + this.l + ", freezeCount=" + this.m + ", totalFreezesDuration=" + this.n + ", totalRoundTripTime=" + this.o + ", responsesReceived=" + this.p + ", audioPacketsReceived=" + this.r + ", audioPacketsLost=" + this.s + ", audioBytesReceived=" + this.t + ", audioPacketsSent=" + this.u + ", audioBytesSent=" + this.v + ", videoPacketsSent=" + this.w + ", videoBytesSent=" + this.x + '}';
        }
    }

    public t() {
        this.a = new double[10];
        this.b = new com.tencent.tcr.sdk.plugin.constant.b();
        this.f = false;
        this.g = false;
    }

    public static t a() {
        return a.a;
    }

    public static <T> T a(Class<T> r2, Map<String, Object> r3, String r4) {
        Object r5 = r3.get(r4);
        if (r2.isInstance(r5) == false) goto L7;
        return r2.cast(r5);
    L7:
        throw new RuntimeException("The value of key:" + r4 + " is not type:" + r2.getName());
    }

    public static BigInteger a(Map<String, Object> r1, String r2) {
        return (BigInteger) a(BigInteger.class, r1, r2);
    }

    public com.tencent.tcr.sdk.plugin.constant.b b() {
        return this.b;
    }

    public final void c() {
        if (this.f == true) goto L5;
        return;
    L5:
        if (this.g == false) goto L9;
        setChanged();
        notifyObservers(this.b);
        clearChanged();
        com.tencent.component.utils.d.k("[PerfValueCollector]", "update perf:" + this.b);
        this.f = false;
        this.g = false;
        return;
    }

    public void d() {
        com.tencent.component.utils.d.a("[PerfValueCollector]", "stop()");
        ScheduledFuture<?> r0 = this.e;
        if (r0 == null) goto L5;
        r0.cancel(true);
    L5:
        this.e = null;
        this.c = null;
        this.d = null;
    }

    @Override // org.twebrtc.StatsObserver
    public void onComplete(StatsReport[] r26) {
        StatsReport[] r1 = r26;
        int r2 = r1.length;
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r4 >= r2) goto L95;
        StatsReport r6 = r1[r4];
        Locale r7 = Locale.ENGLISH;
        Object[] r5 = new Object[1];
        r5[r3] = r6;
        com.tencent.component.utils.d.k("[PerfValueCollector]", String.format(r7, "StatsReport:%s", r5));
        com.tencent.tcr.sdk.plugin.constant.b r8 = this.b;
        if (r6.type.equals("ssrc") == true) goto L8;
    L93:
        int r16 = r2;
        int r17 = r4;
    L94:
        r4 = r17 + 1;
        r3 = 0;
        r1 = r26;
        r2 = r16;
        goto L4
    L8:
        if (r6.id.matches("ssrc_\\d+_recv") == false) goto L93;
        StatsReport.Value[] r9 = r6.values;
        int r10 = r9.length;
        String r11 = "";
        r16 = r2;
        r17 = r4;
        String r12 = "";
        String r13 = r12;
        int r0 = 0;
        int r14 = 0;
        int r15 = 0;
        int r18 = 0;
        int r19 = 0;
        int r110 = 0;
        int r111 = 0;
        int r112 = 0;
        int r113 = 0;
        int r114 = 0;
        int r115 = 0;
        int r20 = 0;
    L10:
        if (r19 >= r10) goto L58;
        int r21 = r10;
        StatsReport.Value r22 = r9[r19];
        StatsReport.Value[] r23 = r9;
        int r24 = r18;
        if (r22.name.equals("mediaType") == false) goto L15;
        r11 = r22.value;
    L15:
        if (r22.name.equals("googCodecName") == false) goto L18;
        r12 = r22.value;
    L18:
        if (r22.name.equals("googTargetDelayMs") == false) goto L21;
        r110 = Integer.parseInt(r22.value);
    L21:
        if (r22.name.equals("googJitterBufferMs") == false) goto L24;
        r111 = Integer.parseInt(r22.value);
    L24:
        if (r22.name.equals("codecImplementationName") == false) goto L27;
        r13 = r22.value;
    L27:
        if (r22.name.equals("googCurrentDelayMs") == false) goto L30;
        r112 = Integer.parseInt(r22.value);
    L30:
        if (r22.name.equals("googDecodeMs") == false) goto L33;
        r113 = Integer.parseInt(r22.value);
    L33:
        if (r22.name.equals("googFirstFrameReceivedToDecodedMs") == false) goto L36;
        r3 = Integer.parseInt(r22.value);
    L36:
        if (r22.name.equals("googMaxDecodeMs") == false) goto L39;
        r14 = Integer.parseInt(r22.value);
    L39:
        if (r22.name.equals("googRenderDelayMs") == false) goto L42;
        r15 = Integer.parseInt(r22.value);
    L42:
        if (r22.name.equals("googMinPlayoutDelayMs") == false) goto L45;
        r0 = Integer.parseInt(r22.value);
    L45:
        if (r22.name.equals("googInterfameDelayMax") == false) goto L47;
        r18 = Integer.parseInt(r22.value);
    L48:
        int r25 = r0;
        if (r22.name.equals("googFrameRateOutput") == false) goto L52;
        r114 = Integer.parseInt(r22.value);
    L52:
        if (r22.name.equals("googFrameRateReceived") == false) goto L55;
        r115 = Integer.parseInt(r22.value);
    L55:
        if (r22.name.equals("googFrameRateDecoded") == false) goto L57;
        r20 = Integer.parseInt(r22.value);
    L57:
        r19 = r19 + 1;
        r10 = r21;
        r9 = r23;
        r0 = r25;
        goto L10
    L47:
        r18 = r24;
        goto L48
    L58:
        int r27 = r18;
        if ("video".equals(r11) == false) goto L94;
        if (TextUtils.isEmpty(r12) == true) goto L63;
        r8.L = r12;
    L63:
        if (r110 == 0) goto L65;
        r8.K = r110;
    L65:
        if (r111 == 0) goto L68;
        r8.N = r111;
    L68:
        if (TextUtils.isEmpty(r13) == true) goto L70;
        r8.O = r13;
    L70:
        if (r112 == 0) goto L72;
        r8.M = r112;
    L72:
        if (r113 == 0) goto L74;
        r8.P = r113;
    L74:
        if (r3 == 0) goto L76;
        r8.Q = r3;
    L76:
        if (r14 == 0) goto L78;
        r8.R = r14;
    L78:
        if (r15 == 0) goto L80;
        r8.S = r15;
    L80:
        if (r0 == 0) goto L82;
        r8.T = r0;
    L82:
        if (r27 == 0) goto L84;
        r8.U = r27;
    L84:
        int r28 = r114;
        if (r28 == 0) goto L87;
        r8.V = r28;
    L87:
        int r29 = r115;
        if (r29 == 0) goto L90;
        r8.W = r29;
    L90:
        int r30 = r20;
        if (r30 == 0) goto L94;
        r8.X = r30;
        goto L94
    L95:
        this.f = true;
        c();
    }

    @Override // org.twebrtc.RTCStatsCollectorCallback
    public void onStatsDelivered(@NonNull RTCStatsReport r17) {
        com.tencent.component.utils.d.k("[PerfValueCollector]", "onStatsDelivered.timestampUs:" + r17.getTimestampUs());
        Iterator<RTCStats> r3 = r17.getStatsMap().values().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        com.tencent.component.utils.d.k("[PerfValueCollector]", String.format(Locale.ENGLISH, "onStatsDelivered.stat:%s", new Object[]{r3.next()}));
        goto L4
    L6:
        b r4 = new b();
        Map<String, RTCStats> r5 = r17.getStatsMap();
        r4.a = (long) r17.getTimestampUs();
        Iterator<Map.Entry<String, RTCStats>> r6 = r5.entrySet().iterator();
    L8:
        if (r6.hasNext() == false) goto L104;
        Map.Entry<String, RTCStats> r7 = r6.next();
        Map<String, Object> r8 = r7.getValue().getMembers();
        String r9 = r7.getValue().getType();
        String r10 = (String) r8.get("kind");
        if ("inbound-rtp".equalsIgnoreCase(r9) == false) goto L26;
        if ("video".equalsIgnoreCase(r10) == false) goto L26;
        if (r8.get("packetsReceived") == null) goto L17;
        r4.b = ((Long) a(Long.class, r8, "packetsReceived")).longValue();
    L17:
        if (r8.get("packetsLost") == null) goto L20;
        r4.c = ((Integer) a(Integer.class, r8, "packetsLost")).intValue();
    L20:
        if (r8.get("nackCount") == null) goto L23;
        r4.d = ((Long) a(Long.class, r8, "nackCount")).longValue();
    L23:
        if (r8.get("bytesReceived") == null) goto L26;
        r4.f = a(r8, "bytesReceived").longValue();
    L26:
        if ("inbound-rtp".equalsIgnoreCase(r9) == false) goto L39;
        if ("audio".equalsIgnoreCase(r10) == false) goto L39;
        if (r8.get("packetsReceived") == null) goto L33;
        r4.r = ((Long) r8.get("packetsReceived")).longValue();
    L33:
        if (r8.get("packetsLost") == null) goto L36;
        r4.s = ((Integer) r8.get("packetsLost")).intValue();
    L36:
        if (r8.get("bytesReceived") == null) goto L39;
        r4.t = ((BigInteger) r8.get("bytesReceived")).longValue();
    L39:
        if ("transport".equalsIgnoreCase(r9) == false) goto L44;
        if (r8.get("bytesReceived") == null) goto L44;
        r4.e = a(r8, "bytesReceived").longValue();
    L44:
        if ("outbound-rtp".equalsIgnoreCase(r9) == false) goto L54;
        if ("audio".equalsIgnoreCase(r10) == false) goto L54;
        if (r8.get("packetsSent") == null) goto L51;
        r4.u = ((Long) a(Long.class, r8, "packetsSent")).longValue();
    L51:
        if (r8.get("bytesSent") == null) goto L54;
        r4.v = a(r8, "bytesSent").longValue();
    L54:
        if ("outbound-rtp".equalsIgnoreCase(r9) == false) goto L64;
        if ("video".equalsIgnoreCase(r10) == false) goto L64;
        if (r8.get("packetsSent") == null) goto L61;
        r4.w = ((Long) a(Long.class, r8, "packetsSent")).longValue();
    L61:
        if (r8.get("bytesSent") == null) goto L64;
        r4.x = a(r8, "bytesSent").longValue();
    L64:
        if ("track".equalsIgnoreCase(r9) == false) goto L89;
        if ("video".equalsIgnoreCase(r10) == false) goto L89;
        if (r8.get("frameWidth") == null) goto L71;
        r4.g = ((Long) a(Long.class, r8, "frameWidth")).longValue();
    L71:
        if (r8.get("frameHeight") == null) goto L74;
        r4.h = ((Long) a(Long.class, r8, "frameHeight")).longValue();
    L74:
        if (r8.get("framesReceived") == null) goto L77;
        r4.i = ((Long) a(Long.class, r8, "framesReceived")).longValue();
    L77:
        if (r8.get("framesDecoded") == null) goto L80;
        r4.j = ((Long) a(Long.class, r8, "framesDecoded")).longValue();
    L80:
        if (r8.get("framesDropped") == null) goto L83;
        r4.k = ((Long) a(Long.class, r8, "framesDropped")).longValue();
    L83:
        if (r8.get("freezeCount") == null) goto L86;
        r4.m = ((Long) a(Long.class, r8, "freezeCount")).longValue();
    L86:
        if (r8.get("totalFreezesDuration") == null) goto L89;
        r4.n = ((Double) a(Double.class, r8, "totalFreezesDuration")).doubleValue();
    L89:
        if ("candidate-pair".equalsIgnoreCase(r9) == false) goto L8;
        if (r8.get("currentRoundTripTime") == null) goto L94;
        r4.l = (long) (((Double) a(Double.class, r8, "currentRoundTripTime")).doubleValue() * 1000.0d);
    L94:
        if (r8.get("totalRoundTripTime") == null) goto L97;
        r4.o = ((Double) a(Double.class, r8, "totalRoundTripTime")).doubleValue();
    L97:
        if (r8.get("responsesReceived") == null) goto L100;
        r4.p = a(r8, "responsesReceived").longValue();
    L100:
        if (r8.get("requestsSent") == null) goto L8;
        r4.q = a(r8, "requestsSent").longValue();
        goto L8
    L104:
        if (this.d != null) goto L106;
        this.d = r4;
    L106:
        b r1 = this.c;
        if (r1 == null) goto L131;
        com.tencent.tcr.sdk.plugin.constant.b r2 = this.b;
        double[] r11 = this.a;
        b r12 = this.d;
        r2.Y = r4.q;
        r2.Z = r4.p;
        r2.o = r4.i;
        r2.m = r4.j;
        r2.n = r4.k;
        r2.p = r4.c;
        r2.x = r4.d;
        r2.q = r4.b;
        r2.y = r4.s;
        r2.z = r4.r;
        r2.A = r4.u;
        r2.B = r4.v;
        r2.r = r4.w;
        r2.s = r4.x;
        r2.u = r4.g;
        r2.v = r4.h;
        r2.w = r4.l;
        r2.E = r4.e;
        r2.f854J = r4.a;
        r2.F = ((r4.a - r12.a) / 1000000) + 1;
        long r13 = r4.a;
        long r14 = r1.a;
        if (r13 == r14) goto L131;
        long r15 = r13 - r14;
        long r16 = r4.e;
        if (r16 == 0) goto L113;
        r2.k = (long) ((((r16 - r1.e) * 8) * 1000000.0d) / r15);
    L113:
        long r18 = r4.f;
        if (r18 == 0) goto L116;
        r2.l = (long) ((((r18 - r1.f) * 8) * 1000000.0d) / r15);
    L116:
        long r19 = r4.t;
        if (r19 == 0) goto L119;
        r2.C = (long) ((((r19 - r1.t) * 8) * 1000000.0d) / r15);
    L119:
        long r20 = r4.x;
        if (r20 == 0) goto L122;
        r2.t = (long) ((((r20 - r1.x) * 8) * 1000000.0d) / r15);
    L122:
        long r21 = r4.v;
        if (r21 == 0) goto L125;
        r2.D = (long) ((((r21 - r1.v) * 8) * 1000000.0d) / r15);
    L125:
        long r22 = r4.m;
        if (r22 == 0) goto L131;
        r2.G = r22 - r1.m;
        r2.H = r4.n - r1.n;
        r2.I = r11[0];
        int r23 = 9;
    L128:
        if (r23 <= 0) goto L130;
        r2.I += r11[r23];
        r11[r23] = r11[r23 - 1];
        r23 = r23 - 1;
        goto L128
    L130:
        r11[0] = r2.H;
    L131:
        this.c = r4;
        this.g = true;
        c();
    }
}
