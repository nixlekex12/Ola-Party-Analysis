package com.tencent.tcr.sdk.plugin.constant;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tencent.component.utils.d;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public volatile long A;
    public volatile long B;
    public volatile long C;
    public volatile long D;
    public volatile long E;
    public volatile long F;
    public volatile long G;
    public double H;
    public double I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public volatile long f854J;
    public volatile int K;
    public volatile String L;
    public volatile int M;
    public volatile int N;
    public volatile String O;
    public volatile int P;
    public volatile int Q;
    public volatile int R;
    public volatile int S;
    public volatile int T;
    public volatile int U;
    public volatile int V;
    public volatile int W;
    public volatile int X;
    public volatile long Y;
    public volatile long Z;
    public volatile long a;
    public volatile boolean a0;
    public volatile long b;
    public volatile boolean b0;
    public volatile long c;
    public volatile long d;
    public volatile String e;
    public volatile String f;
    public volatile long g;
    public volatile long h;
    public volatile boolean i;
    public volatile int j;
    public volatile long k;
    public volatile long l;
    public volatile long m;
    public volatile long n;
    public volatile long o;
    public volatile int p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;
    public volatile long u;
    public volatile long v;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public volatile long z;

    public b() {
        this.e = "";
        this.f = "";
        this.i = false;
        this.a0 = false;
        this.b0 = true;
    }

    public int a() {
        if (this.i == false) goto L6;
        return this.j;
    L6:
        return this.V;
    }

    public Map<String, Object> b() {
        HashMap r0 = new HashMap();
        r0.put("stun_ping_req", Long.valueOf(this.Y));
        r0.put("stun_ping_resp", Long.valueOf(this.Z));
        r0.put("first_frame_to_decoded_ms", Integer.valueOf(this.Q));
        if (TextUtils.isEmpty(this.e) == true) goto L10;
        String r2 = this.e;
        r0.put("cpu", Float.valueOf(Float.parseFloat(r2)));     // Catch: NumberFormatException -> L7
    L7:
        e = move-exception;
        d.b("PerfValue", "putParamsIfValueIsFloat error, key: cpu, value: " + r2 + " e:" + e);
    L10:
        if (TextUtils.isEmpty(this.f) == true) goto L12;
        r0.put("gpu", this.f);
    L12:
        r0.put("load_cost_time", Long.valueOf(this.d));
        r0.put("input_delay", Long.valueOf(this.g));
        r0.put("rtt", Long.valueOf(this.h));
        r0.put("raw_rtt", Long.valueOf(this.w));
        if (this.b0 == false) goto L15;
        r0.put("frame_resolution", String.format(Locale.ENGLISH, "%dx%d", new Object[]{Long.valueOf(this.u), Long.valueOf(this.v)}));
        r0.put("freeze_duration", Double.valueOf(this.H));
        r0.put("freeze_count", Long.valueOf(this.G));
        r0.put("freeze_duration_last_10seconds", Double.valueOf(this.I));
        r0.put("frame_decoded", Long.valueOf(this.m));
        r0.put("frame_dropped", Long.valueOf(this.n));
        r0.put("frame_received", Long.valueOf(this.o));
        r0.put("jitter_buffer", Integer.valueOf(this.N));
        r0.put("fps", Integer.valueOf(a()));
        r0.put("bit_rate", Double.valueOf(this.k * 1.0d));
        r0.put("nack", Long.valueOf(this.x));
        r0.put("packet_received", Long.valueOf(this.q));
        r0.put("packet_lost", Integer.valueOf(this.p));
        r0.put("video_packet_sent", Long.valueOf(this.r));
        r0.put("bytes_received", Long.valueOf(this.E));
        r0.put("audio_packet_lost", Integer.valueOf(this.y));
        r0.put("audio_packet_received", Long.valueOf(this.z));
        r0.put("audio_packet_sent", Long.valueOf(this.A));
        r0.put("codec_name", this.L);
        r0.put("codec_impl", this.O);
        r0.put("interfame_delay_max_ms", Integer.valueOf(this.U));
        r0.put("delay", Integer.valueOf(this.M));
        r0.put("render_frame_rate", Integer.valueOf(this.V));
        r0.put("receive_frame_rate", Integer.valueOf(this.W));
        r0.put("decoded_frame_rate", Integer.valueOf(this.X));
        r0.put("target_delay", Integer.valueOf(this.K));
        r0.put("decode_ms", Integer.valueOf(this.P));
        r0.put("max_decode_ms", Integer.valueOf(this.R));
        r0.put("render_delay_ms", Integer.valueOf(this.S));
        r0.put("min_playout_delay_ms", Integer.valueOf(this.T));
        r0.put("has_video_frame_cb", Boolean.valueOf(this.a0));
    L15:
        return r0;
    }

    @NonNull
    public String toString() {
        return "PerfValue{, firstFrameRenderDelay=" + this.a + ", firstAudioPacketReceived=" + this.b + ", firstVideoPacketReceived=" + this.c + ", connectTime=" + this.d + ", cpu='" + this.e + "', gpu='" + this.f + "', responseCost=" + this.g + ", srFrameRateOutput=" + this.j + ", fps=" + a() + ", bitrate=" + this.k + ", videoBitrate=" + this.l + ", videoPacketsSent=" + this.r + ", videoBytesSent=" + this.s + ", framesDecoded=" + this.m + ", framesDropped=" + this.n + ", framesReceived=" + this.o + ", packetsLost=" + this.p + ", packetsRecved=" + this.q + ", frameWidth=" + this.u + ", frameHeight=" + this.v + ", rtt=" + this.w + ", nackCount=" + this.x + ", audioPacketsLost=" + this.y + ", audioPacketsReceived=" + this.z + ", audioPacketsSent=" + this.A + ", audioBytesSent=" + this.B + ", audioBitrate=" + this.C + ", bytesReceived=" + this.E + ", playTime=" + this.F + ", freezeCount=" + this.G + ", totalFreezesDuration=" + this.H + ", freezeDuringLast10s=" + this.I + ", timestamp=" + this.f854J + ", googTargetDelayMs='" + this.K + "', googCurrentDelayMs='" + this.M + "', googJitterBufferMs='" + this.N + "', codecImplementationName='" + this.O + "', googDecodeMs='" + this.P + "', googFirstFrameReceivedToDecodedMs='" + this.Q + "', googMaxDecodeMs='" + this.R + "', googRenderDelayMs='" + this.S + "', googMinPlayoutDelayMs='" + this.T + "', googInterframeDelayMax='" + this.U + "', googFrameRateOutput='" + this.V + "', googFrameRateReceived='" + this.W + "', googFrameRateDecoded='" + this.X + "', stunPingRequest='" + this.Y + "', stunPingResponse='" + this.Z + "'}";
    }
}
