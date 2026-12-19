package com.tencent.tcr.sdk.plugin.debug;

import com.tencent.tcr.sdk.plugin.bean.ServerSession;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Runnable {
    public final /* synthetic */ com.tencent.tcr.sdk.plugin.constant.b a;
    public final /* synthetic */ ServerSession b;
    public final /* synthetic */ b.a c;

    public a(b.a r1, com.tencent.tcr.sdk.plugin.constant.b r2, ServerSession r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a r1 = this.c;
        com.tencent.tcr.sdk.plugin.constant.b r2 = this.a;
        ServerSession r3 = this.b;
        r1.getClass();
        if (r3 != null) goto L5;
        com.tencent.component.utils.d.l("DebugViewManager", "setSdkTextInternal()serverSession=null");
        return;
    L5:
        r1.c.a("Time", r1.a.format(Long.valueOf(System.currentTimeMillis())), true, false);
        r1.c.a("Client Version:", "3.17.0", false, true);
        r1.c.a("Build Time:", "20231117_1057", false, true);
        c r4 = r1.c;
        long r5 = r2.F;
        TimeUnit r9 = TimeUnit.SECONDS;
        long r10 = r9.toHours(r5);
        long r12 = r9.toMinutes(r5) - (r9.toHours(r5) * 60);
        long r14 = r9.toSeconds(r5) - (r9.toMinutes(r5) * 60);
        Locale r6 = Locale.ENGLISH;
        r4.a("Played:", String.format(r6, "%d:%d:%d", new Object[]{Long.valueOf(r10), Long.valueOf(r12), Long.valueOf(r14)}), false, true);
        String r7 = r3.getOcIp();
        String r11 = r3.serverIp;
        String r13 = r3.serverVersion;
        String r15 = r3.requestID;
        String r16 = r3.instanceType;
        String r8 = r3.region;
        r1.d.setText(b.a.a("Server Version: %s", new Object[]{r13}) + b.a.a("RequestId: %s", new Object[]{r15}) + b.a.a("ServerIp: %s", new Object[]{r11}) + b.a.a("OC Ip: %s", new Object[]{r7}) + b.a.a("InstanceType: %s", new Object[]{r16}) + b.a.a("Region: %s", new Object[]{r8}));
        String r17 = r2.L;
        String r18 = r2.O;
        long r19 = r2.u;
        long r110 = r2.v;
        long r111 = r2.b;
        long r112 = r2.c;
        long r20 = r2.d;
        long r113 = r2.a;
        r1.e.setText(b.a.a("Codec: %s", new Object[]{r17}) + b.a.a("CodecImpl: %s", new Object[]{r18}) + b.a.a("Resolution: %s x %s", new Object[]{Long.valueOf(r19), Long.valueOf(r110)}) + b.a.a("1stAudioPacket/1stVideoPacket: %sms/%sms", new Object[]{Long.valueOf(r111), Long.valueOf(r112)}) + b.a.a("connectTime/1stRender: %sms/%sms", new Object[]{Long.valueOf(r20), Long.valueOf(r113)}));
        long r21 = r2.o;
        long r114 = r2.m;
        long r115 = r2.n;
        long r22 = r2.q;
        long r23 = r2.r;
        long r116 = (long) r2.p;
        long r24 = r2.z;
        long r117 = r2.A;
        long r118 = r2.y;
        long r119 = r2.G;
        String r120 = String.format(r6, "%.1f", new Object[]{Double.valueOf(r2.H)});
        String r0 = String.format(r6, "%.1f", new Object[]{Double.valueOf(r2.I)});
        String r121 = r1.b.format((r2.l / 1024.0d) / 1024.0d);
        String r25 = r1.b.format((r2.t / 1024.0d) / 1024.0d);
        String r26 = r1.b.format((r2.C / 1024.0d) / 1024.0d);
        String r27 = r1.b.format((r2.D / 1024.0d) / 1024.0d);
        long r28 = r2.W;
        long r29 = r2.X;
        int r35 = r2.a();
        r1.f.setText(b.a.a("Frames: Received/Decode/Drop: %s/%s/%s", new Object[]{Long.valueOf(r21), Long.valueOf(r114), Long.valueOf(r115)}) + b.a.a("Video Packet: Received/Sent/Lost: %s/%s/%s", new Object[]{Long.valueOf(r22), Long.valueOf(r23), Long.valueOf(r116)}) + b.a.a("Audio Packet: Received/Sent/Lost: %s/%s/%s", new Object[]{Long.valueOf(r24), Long.valueOf(r117), Long.valueOf(r118)}) + b.a.a("FreezeCnt/FreezeDuration/FreezeLast10s: %s/%s/%s", new Object[]{Long.valueOf(r119), r120, r0}) + b.a.a("VideoBitrate(Received): %sMbit/s", new Object[]{r121}) + b.a.a("VideoBitrate(sent): %sMbit/s", new Object[]{r25}) + b.a.a("AudioBitrate(Received): %sMbit/s", new Object[]{r26}) + b.a.a("AudioBitrate(Sent): %sMbit/s", new Object[]{r27}) + b.a.a("Fps:Received/Decode/Render: %s/%s/%s", new Object[]{Long.valueOf(r28), Long.valueOf(r29), Integer.valueOf(r35)}));
        long r30 = r2.Y;
        long r31 = r2.Z;
        int r32 = r2.N;
        int r33 = r2.K;
        int r34 = r2.M;
        long r122 = r2.w;
        long r123 = r2.g;
        long r36 = r2.x;
        r1.g.setText(b.a.a("Stun Ping(Request/Response): %s/%s", new Object[]{Long.valueOf(r30), Long.valueOf(r31)}) + b.a.a("JitterBuffer: %sms", new Object[]{Integer.valueOf(r32)}) + b.a.a("RTT: %sms", new Object[]{Long.valueOf(r122)}) + b.a.a("Gate_RTT: %sms", new Object[]{0L}) + b.a.a("Baidu_RTT: %sms", new Object[]{0L}) + b.a.a("Ack Cost: %sms", new Object[]{Long.valueOf(r123)}) + b.a.a("Nack: %s", new Object[]{Long.valueOf(r36)}) + b.a.a("Target Delay: %sms", new Object[]{Integer.valueOf(r33)}) + b.a.a("Current Delay: %sms", new Object[]{Integer.valueOf(r34)}));
    }
}
