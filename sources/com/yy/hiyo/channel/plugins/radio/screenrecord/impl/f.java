package com.yy.hiyo.channel.plugins.radio.screenrecord.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ycloud.mediarecord.AudioRecorder;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import com.yy.mediaservice.x;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
public final class f extends g implements com.yy.mediaservice.rtc.callback.b {

    @NotNull
    public static final b r = null;

    @NotNull
    private final String g;

    @NotNull
    private final t0 h;
    private long i;
    private int j;

    @NotNull
    private final LinkedList<Integer> k;

    @NotNull
    private final LinkedList<byte[]> l;

    @NotNull
    private final LinkedList<byte[]> m;

    @NotNull
    private final LinkedList<a> n;

    @Nullable
    private Handler o;
    private boolean p;
    private boolean q;

    public static final class a {

        @NotNull
        private byte[] a;
        private long b;

        public a(@NotNull byte[] r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "input");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final byte[] a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        r = new b(null);
    }

    public f(@NotNull String r2, @NotNull t0 r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "mediaService");
        this.g = r2;
        this.h = r3;
        this.k = new LinkedList();
        this.l = new LinkedList();
        this.m = new LinkedList();
        this.n = new LinkedList();
    }

    public static /* synthetic */ void i(f r0, int r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void j(f r0) {
        v(r0);
    }

    public static /* synthetic */ void k(f r0, byte[] r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void l(f r0) {
        u(r0);
    }

    public static /* synthetic */ void m(f r0, byte[] r1) {
        o(r0, r1);
    }

    private final void n(boolean r6) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager()!!.ge…diaComponent::class.java)");
        com.yy.mediaservice.room.a r2 = x.a.a((x) r1, this.g, false, 2, null);
        if (r2 == null) goto L9;
        r2.enableRenderPcmDataCallBack(r6, 16000, 1);
        if (r6 == false) goto L7;
        r2.D(16000, 1);
        return;
    L7:
        r2.H();
        return;
    }

    private static final void o(f r6, byte[] r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        MediaCodec r0 = r6.b();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6.i >= 1) goto L8;
        r6.i = System.nanoTime();
    L8:
        r6.m.add(r7);
        if ((r6.m.size() - r6.l.size()) <= 10) goto L11;
        r6.p = true;
    L11:
        r6.q = false;
        r6.w(r0);
    }

    private static final void p(f r6, byte[] r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        MediaCodec r0 = r6.b();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6.i >= 1) goto L8;
        r6.i = System.nanoTime();
    L8:
        r6.l.add(r7);
        if ((r6.l.size() - r6.m.size()) <= 10) goto L11;
        r6.q = true;
    L11:
        r6.p = false;
        r6.w(r0);
    }

    private static final void q(f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        MediaCodec r0 = r2.b();
        if (r0 != null) goto L5;
        return;
    L5:
        r2.k.add(Integer.valueOf(r3));
        r2.x(r0);
    }

    private final boolean r(MediaCodec r14, byte[] r15, long r16, int r18) {
        long r10 = r16 / ((long) 1000);     // Catch: Throwable -> L13
        ByteBuffer r2 = r14.getInputBuffer(r18);     // Catch: Throwable -> L13
        if (r15.length != 0) goto L6;
        boolean r3 = true;
    L7:
        if (r3 == true) goto L11;
        if (r2 == null) goto L11;
        r2.put(r15);     // Catch: Throwable -> L13
        r14.queueInputBuffer(r18, 0, r15.length, r10, 0);     // Catch: Throwable -> L13
    L12:
        return true;
    L11:
        r14.queueInputBuffer(r18, 0, 0, r10, 4);     // Catch: Throwable -> L13
        com.yy.base.logger.m.l(AudioRecorder.TAG, "Input BUFFER_FLAG_END_OF_STREAM " + r10, new Object[0]);     // Catch: Throwable -> L13
        goto L12
    L6:
        r3 = false;
    L13:
        th = move-exception;
        com.yy.base.logger.m.c(AudioRecorder.TAG, "_offerAudioEncoder exception " + r18, th, new Object[0]);
        return false;
    }

    private static final void u(f r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.hgrouter.service.b r1 = r0.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getServiceManager()!!.ge…diaComponent::class.java)");
        com.yy.mediaservice.room.a r2 = x.a.a((x) r1, r5.g, false, 2, null);
        if (r2 == null) goto L5;
        r2.c0(r5);
    L5:
        r5.n(true);
    }

    private static final void v(f r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        r5.n(false);
        c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        com.hgrouter.service.b r2 = r1.U(x.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getServiceManager()!!.ge…diaComponent::class.java)");
        com.yy.mediaservice.room.a r0 = x.a.a((x) r2, r5.g, false, 2, null);
        if (r0 == null) goto L6;
        r0.T(r5);
        return;
    }

    private final void w(MediaCodec r9) {
    L3:
        if (this.m.size() > 0) goto L7;
        if (this.q == true) goto L7;
        return;
    L7:
        if (this.l.size() <= 0) goto L9;
    L12:
        byte[] r1 = null;
        int r2 = 0;
        if (this.l.isEmpty() == false) goto L15;
        byte[] r0 = null;
    L17:
        if (this.m.isEmpty() == true) goto L20;
        r1 = this.m.remove(0);
    L20:
        if (r0 != null) goto L22;
        r0 = r1;
    L28:
        if (r0 == null) goto L29;
        int r3 = this.j;
        long r4 = (((long) r3) * (((((long) r0.length) * 1000000000) * 1) / ((long) 32000))) + this.i;
        this.j = r3 + 1;
        this.n.add(new a(r0, r4));
        x(r9);
        boolean r5 = com.yy.base.g.a;
        goto L3
    L29:
        return;
    L22:
        if (r1 == null) goto L28;
        byte[] r6 = new byte[r0.length];
        int r7 = r0.length;
    L25:
        if (r2 >= r7) goto L27;
        r6[r2] = (byte) ((r1[r2] + r0[r2]) / 2);
        r2 = r2 + 1;
        goto L25
    L27:
        r0 = r6;
        goto L28
    L15:
        r0 = this.l.remove(0);
        goto L17
    L9:
        if (this.p == true) goto L12;
    }

    private final boolean x(MediaCodec r9) {
        if (this.n.size() > 0) goto L5;
    L8:
        return false;
    L5:
        if (this.k.size() <= 0) goto L8;
        a r0 = this.n.remove(0);
        Intrinsics.checkNotNullExpressionValue(r0, "audioDataList.removeAt(0)");
        a r1 = r0;
        Integer r2 = this.k.remove(0);
        Intrinsics.checkNotNullExpressionValue(r2, "availIndex.removeAt(0)");
        int r7 = r2.intValue();
        return r(r9, r1.a(), r1.b(), r7);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.g
    @NotNull
    protected MediaFormat a() {
        MediaFormat r0 = new MediaFormat();
        r0.setString("mime", "audio/mp4a-latm");
        r0.setInteger("aac-profile", 2);
        r0.setInteger("sample-rate", 16000);
        r0.setInteger("channel-count", 1);
        r0.setInteger("bitrate", 128000);
        r0.setInteger("max-input-size", 320);
        return r0;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.screenrecord.impl.g
    public void h() {
        u.W(new e(this));
        this.n.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        this.o = null;
        super.h();
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5) {
        com.yy.mediaservice.rtc.callback.b.a.a(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCapturePcmData(@Nullable final byte[] r1, int r2, int r3, int r4) {
        com.yy.mediaservice.rtc.callback.b.a.b(this, r1, r2, r3, r4);
        if (r1 != null) goto L5;
        return;
    L5:
        boolean r5 = com.yy.base.g.a;
        Handler r6 = this.o;
        if (r6 == null) goto L9;
        r6.post(new c(this, r1));
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureStatusChange(@NotNull MediaConstant$AudioStatus r1) {
        com.yy.mediaservice.rtc.callback.b.a.c(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioCaptureTimestamp(int r1) {
        com.yy.mediaservice.rtc.callback.b.a.d(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayData(@Nullable final byte[] r1, long r2, long r4, @Nullable String r6, long r7) {
        com.yy.mediaservice.rtc.callback.b.a.e(this, r1, r2, r4, r6, r7);
        if (r1 != null) goto L5;
        return;
    L5:
        boolean r3 = com.yy.base.g.a;
        Handler r5 = this.o;
        if (r5 == null) goto L9;
        r5.post(new com.yy.hiyo.channel.plugins.radio.screenrecord.impl.b(this, r1));
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlaySpectrumData(@Nullable byte[] r1) {
        com.yy.mediaservice.rtc.callback.b.a.f(this, r1);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onAudioPlayTimestamp(@NotNull Map<Long, Integer> r1) {
        com.yy.mediaservice.rtc.callback.b.a.g(this, r1);
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(@NotNull MediaCodec r2, final int r3) {
        Intrinsics.checkNotNullParameter(r2, "codec");
        Handler r4 = this.o;
        if (r4 == null) goto L6;
        r4.post(new com.yy.hiyo.channel.plugins.radio.screenrecord.impl.a(this, r3));
        return;
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvMediaExtraInfo(@Nullable String r1, @Nullable MediaEntity r2) {
        com.yy.mediaservice.rtc.callback.b.a.h(this, r1, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onRecvUserAppMsgData(@Nullable byte[] r1, @Nullable String r2) {
        com.yy.mediaservice.rtc.callback.b.a.i(this, r1, r2);
    }

    @Override // com.yy.mediaservice.rtc.callback.b
    public void onSpeakingChanged(@NotNull Map<Long, Integer> r1) {
        com.yy.mediaservice.rtc.callback.b.a.j(this, r1);
    }

    public final void s(@Nullable Handler r1) {
        this.o = r1;
    }

    public final boolean t() {
        this.i = 0;
        this.j = 0;
        g();
        com.yy.base.logger.m.l(AudioRecorder.TAG, "Start Record : " + this.n.size() + ' ' + this.k.size(), new Object[0]);
        this.n.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        u.W(new d(this));
        return true;
    }
}
