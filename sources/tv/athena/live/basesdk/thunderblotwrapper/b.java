package tv.athena.live.basesdk.thunderblotwrapper;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.thunder.livesdk.ThunderEventHandler;
import com.thunder.livesdk.ThunderNotification;
import com.thunder.livesdk.ThunderRtcConstant;
import com.thunder.livesdk.ThunderRtcVideoTransParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.utils.n;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b extends ThunderEventHandler {
    private static final String b = "AthLiveThunderEventCallback";
    public static final a c = null;
    private final ConcurrentLinkedQueue<tv.athena.live.basesdk.thunderblotwrapper.a> a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
        b = "AthLiveThunderEventCallback";
    }

    public b() {
        this.a = new ConcurrentLinkedQueue();
    }

    public final void e() {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onStartPreview()");     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().e();     // Catch: Throwable -> L10
        goto L5
    L7:
        e.h.k(true);     // Catch: Throwable -> L10
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void f() {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onStopPreview()");     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().f();     // Catch: Throwable -> L10
        goto L5
    L7:
        e.h.k(false);     // Catch: Throwable -> L10
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void g(@NotNull tv.athena.live.basesdk.thunderblotwrapper.a r4) {
        Intrinsics.g(r4, "listener");
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.a.contains(r4) == true) goto L7;
        tv.athena.live.utils.a.f(b, "registerThunderEventListener [size : " + this.a.size() + ']' + r4);     // Catch: Throwable -> L10
        this.a.add(r4);     // Catch: Throwable -> L10
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public final void h() {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "unRegisterAllRtcEventListener()");     // Catch: Throwable -> L6
        this.a.clear();     // Catch: Throwable -> L6
        Unit r0 = Unit.a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final void i(@NotNull tv.athena.live.basesdk.thunderblotwrapper.a r4) {
        Intrinsics.g(r4, "listener");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "unRegisterRtcEventListener [size : " + this.a.size() + ']' + r4);     // Catch: Throwable -> L7
        this.a.remove(r4);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioCapture3AData(@Nullable byte[] r9, int r10, int r11, int r12, boolean r13) {
        super.onAudioCapture3AData(r9, r10, r11, r12, r13);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onAudioCapture3AData(r9, r10, r11, r12, r13);
        goto L4
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioCapturePcmData(@NotNull byte[] r3, int r4, int r5, int r6) {
        Intrinsics.g(r3, RemoteMessageConst.DATA);
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onAudioCapturePcmData(r3, r4, r5, r6);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r7 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioCaptureStatus(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioPlayData(@NotNull byte[] r14, long r15, long r17, @NotNull String r19, long r20) {
        Intrinsics.g(r14, RemoteMessageConst.DATA);
        Intrinsics.g(r19, "uid");
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onAudioPlayData(r14, r15, r17, r19, r20);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r1 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioPlaySpectrumData(@NotNull byte[] r3) {
        Intrinsics.g(r3, RemoteMessageConst.DATA);
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onAudioPlaySpectrumData(r3);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioQuality(@NotNull String r4, int r5, short r6, short r7) {
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onAudioQuality(" + r4 + ", " + r5 + ", " + r6 + ", " + r7 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onAudioQuality(r4, r5, r6, r7);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r8 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioRenderPcmData(@NotNull byte[] r10, int r11, long r12, int r14, int r15) {
        Intrinsics.g(r10, RemoteMessageConst.DATA);
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onAudioRenderPcmData(r10, r11, r12, r14, r15);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r13 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onAudioRouteChanged(int r3) {
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onAudioRouteChanged(r3);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onBizAuthResult(boolean r4, int r5) {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onBizAuthResult(" + r4 + ", " + r5 + ')');     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onBizAuthResult(r4, r5);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r6 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onCaptureVolumeIndication(int r3, int r4, int r5) {
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onCaptureVolumeIndication(r3, r4, r5);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r6 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onConnectionInterrupted() {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onConnectionInterrupted()");     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onConnectionInterrupted();     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onConnectionLost() {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onConnectionLost()");     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onConnectionLost();     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onConnectionStatus(int r4) {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onConnectionStatus(" + r4 + ')');     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onConnectionStatus(r4);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onError(int r4) {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onError(" + r4 + ')');     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onError(r4);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onFirstLocalAudioFrameSent(int r5) {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onFirstLocalAudioFrameSent(" + r5 + ')');     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onFirstLocalAudioFrameSent(r5);     // Catch: Throwable -> L10
        goto L5
    L7:
        n.l("0", 0, 2, null);     // Catch: Throwable -> L10
        n.x();     // Catch: Throwable -> L10
        Unit r6 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onFirstLocalVideoFrameSent(int r5) {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onFirstLocalVideoFrameSent(" + r5 + ')');     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onFirstLocalVideoFrameSent(r5);     // Catch: Throwable -> L10
        goto L5
    L7:
        n.n("0", 0, 2, null);     // Catch: Throwable -> L10
        n.B();     // Catch: Throwable -> L10
        Unit r6 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onJoinRoomSuccess(@NotNull String r6, @NotNull String r7, int r8) {
        Intrinsics.g(r6, "room");
        Intrinsics.g(r7, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onJoinRoomSuccess(" + r6 + ", " + r7 + ", " + r8 + ')');     // Catch: Throwable -> L11
        Iterator<T> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        tv.athena.live.basesdk.thunderblotwrapper.a r1 = (tv.athena.live.basesdk.thunderblotwrapper.a) r0.next();     // Catch: Throwable -> L11
        tv.athena.live.utils.a.f(b, "onJoinRoomSuccess [size : " + this.a.size() + ']' + r1);     // Catch: Throwable -> L11
        r1.onJoinRoomSuccess(r6, r7, r8);     // Catch: Throwable -> L11
        goto L6
    L8:
        n.g("0", r8);     // Catch: Throwable -> L11
        n.z();     // Catch: Throwable -> L11
        Unit r9 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onLeaveRoom(@NotNull ThunderEventHandler.RoomStats r6) {
        Intrinsics.g(r6, "status");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onLeaveRoom(" + r6 + ')');     // Catch: Throwable -> L11
        Iterator<T> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        tv.athena.live.basesdk.thunderblotwrapper.a r1 = (tv.athena.live.basesdk.thunderblotwrapper.a) r0.next();     // Catch: Throwable -> L11
        tv.athena.live.utils.a.f(b, "onLeaveRoom [size : " + this.a.size() + ']' + r1);     // Catch: Throwable -> L11
        r1.onLeaveRoom(r6);     // Catch: Throwable -> L11
        goto L6
    L8:
        n.w();     // Catch: Throwable -> L11
        Unit r7 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onLocalAudioStats(@Nullable ThunderEventHandler.LocalAudioStats r3) {
        super.onLocalAudioStats(r3);
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onLocalAudioStats(r3);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r4 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onLocalVideoStats(@Nullable ThunderEventHandler.LocalVideoStats r6) {
        String r0 = b;
        StringBuilder r1 = new StringBuilder();
        r1.append("onLocalVideoStats [本地编码器输出帧率:");
        Integer r2 = null;
        if (r6 == null) goto L5;
        Integer r3 = Integer.valueOf(r6.encoderOutputFrameRate);
    L6:
        r1.append(r3);
        r1.append(']');
        r1.append("[视频编码码率: ");
        if (r6 == null) goto L9;
        Integer r4 = Integer.valueOf(r6.encodedBitrate);
    L10:
        r1.append(r4);
        r1.append("/kbps] ");
        r1.append("[视频编码 w: ");
        if (r6 == null) goto L13;
        Integer r5 = Integer.valueOf(r6.encodedFrameWidth);
    L14:
        r1.append(r5);
        r1.append(", h: ");
        if (r6 == null) goto L17;
        Integer r7 = Integer.valueOf(r6.encodedFrameHeight);
    L18:
        r1.append(r7);
        r1.append("] ");
        r1.append("[视频的编码类型: ");
        if (r6 == null) goto L21;
        Integer r8 = Integer.valueOf(r6.codecType);
    L22:
        r1.append(r8);
        r1.append(']');
        r1.append("[后台配置码率: ");
        if (r6 == null) goto L25;
        Integer r9 = Integer.valueOf(r6.configBitRate);
    L26:
        r1.append(r9);
        r1.append("] ");
        r1.append("[后台配置帧率: ");
        if (r6 == null) goto L29;
        Integer r10 = Integer.valueOf(r6.configFrameRate);
    L30:
        r1.append(r10);
        r1.append("] ");
        r1.append("[后台配置 w: ");
        if (r6 == null) goto L33;
        Integer r11 = Integer.valueOf(r6.configWidth);
    L34:
        r1.append(r11);
        r1.append(", h: ");
        if (r6 == null) goto L37;
        r2 = Integer.valueOf(r6.configHeight);
    L37:
        r1.append(r2);
        r1.append(']');
        tv.athena.live.utils.a.f(r0, r1.toString());
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r12 = this.a.iterator();     // Catch: Throwable -> L46
    L41:
        if (r12.hasNext() == false) goto L43;
        r12.next().onLocalVideoStats(r6);     // Catch: Throwable -> L46
        goto L41
    L43:
        Unit r13 = Unit.a;     // Catch: Throwable -> L46
        monitor-exit(this);
        return;
    L46:
        th = move-exception;
        throw th;
    L33:
        r11 = null;
        goto L34
    L29:
        r10 = null;
        goto L30
    L25:
        r9 = null;
        goto L26
    L21:
        r8 = null;
        goto L22
    L17:
        r7 = null;
        goto L18
    L13:
        r5 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onNetworkQuality(@NotNull String r4, int r5, int r6) {
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onNetworkQuality(" + r4 + ", " + r5 + 65292 + r6 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onNetworkQuality(r4, r5, r6);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r7 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onNetworkTypeChanged(int r4) {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onNetworkTypeChanged(" + r4 + ')');     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onNetworkTypeChanged(r4);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onParamsCallback(int r3, @Nullable String r4) {
        super.onParamsCallback(r3, r4);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onParamsCallback(r3, r4);
        goto L4
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onPlayVolumeIndication(@NotNull ThunderEventHandler.AudioVolumeInfo[] r3, int r4) {
        Intrinsics.g(r3, "speakers");
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onPlayVolumeIndication(r3, r4);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r5 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onPublishStreamToCDNStatus(@NotNull String r4, int r5) {
        Intrinsics.g(r4, RemoteMessageConst.Notification.URL);
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onPublishStreamToCDNStatus " + r4 + ", " + r5);     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onPublishStreamToCDNStatus(r4, r5);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r6 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRecvUserAppMsgData(@NotNull byte[] r3, @NotNull String r4) {
        Intrinsics.g(r3, RemoteMessageConst.DATA);
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRecvUserAppMsgData(r3, r4);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r5 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteAudioStatsOfUid(@Nullable String r3, @Nullable ThunderEventHandler.RemoteAudioStats r4) {
        super.onRemoteAudioStatsOfUid(r3, r4);
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRemoteAudioStatsOfUid(r3, r4);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r5 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteAudioStopped(@NotNull String r4, boolean r5) {
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onRemoteAudioStopped(" + r4 + ", " + r5 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRemoteAudioStopped(r4, r5);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r6 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoPlay(@NotNull String r7, int r8, int r9, int r10) {
        Intrinsics.g(r7, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onRemoteVideoPlay(" + r7 + ", " + r8 + ", " + r9 + ", " + r10 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRemoteVideoPlay(r7, r8, r9, r10);     // Catch: Throwable -> L11
        goto L6
    L8:
        n r11 = n.k;     // Catch: Throwable -> L11
        n.r(String.valueOf(r11.c(r7)), "0", 0, 4, null);     // Catch: Throwable -> L11
        r11.A(r7);     // Catch: Throwable -> L11
        Unit r12 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoStatsOfUid(@Nullable String r3, @Nullable ThunderEventHandler.RemoteVideoStats r4) {
        super.onRemoteVideoStatsOfUid(r3, r4);
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRemoteVideoStatsOfUid(r3, r4);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r5 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoStopped(@NotNull String r4, boolean r5) {
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onRemoteVideoStopped(" + r4 + ", " + r5 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRemoteVideoStopped(r4, r5);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r6 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRemoteVideoTransId(@Nullable String r4, @Nullable String r5, @Nullable ArrayList<ThunderRtcVideoTransParam> r6) {
        super.onRemoteVideoTransId(r4, r5, r6);
        tv.athena.live.utils.a.f(b, "onRemoteVideoTransId roomId=" + r4 + ",uid=" + r5 + ",videoTransParams=" + r6);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onRemoteVideoTransId(r4, r5, r6);
        goto L4
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onRoomStats(@NotNull ThunderNotification.RoomStats r4) {
        Intrinsics.g(r4, "stats");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onRoomStats(视频包的接收码率 " + r4.rxVideoBitrate + " bps 音频接收码率 " + r4.rxAudioBitrate + " bps -- RTT " + r4.lastmileDelay + "视频发送码率 " + r4.txVideoBitrate + " 音频发送码率 " + r4.txAudioBitrate + " bps)");     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onRoomStats(r4);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r5 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onSdkAuthResult(int r4) {
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onSdkAuthResult(" + r4 + ')');     // Catch: Throwable -> L10
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onSdkAuthResult(r4);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r5 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onSendAppMsgDataFailedStatus(int r3) {
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onSendAppMsgDataFailedStatus(r3);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onSetSubscribeVideoTransIdResult(@Nullable String r4, int r5, int r6) {
        super.onSetSubscribeVideoTransIdResult(r4, r5, r6);
        tv.athena.live.utils.a.f(b, "onSetSubscribeVideoTransIdResult uid =" + r4 + ",bizTransId =" + r5 + ",realTransId =" + r6);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().onSetSubscribeVideoTransIdResult(r4, r5, r6);
        goto L4
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onSwitchVideoTransIdResult(@Nullable String r5, @Nullable ThunderRtcConstant.ThunderSwitchVideoTransIdResult r6) {
        super.onSwitchVideoTransIdResult(r5, r6);
        String r0 = b;
        StringBuilder r1 = new StringBuilder();
        r1.append("onSwitchVideoTransIdResult uid =");
        r1.append(r5);
        r1.append(",result =");
        r1.append(r6);
        r1.append(",dstTransId=");
        Integer r2 = null;
        if (r6 == null) goto L5;
        Integer r3 = Integer.valueOf(r6.dstTransId);
    L6:
        r1.append(r3);
        r1.append(',');
        r1.append("currentTransId =");
        if (r6 == null) goto L9;
        Integer r4 = Integer.valueOf(r6.currentTransId);
    L10:
        r1.append(r4);
        r1.append(",status=");
        if (r6 == null) goto L13;
        r2 = Integer.valueOf(r6.status);
    L13:
        r1.append(r2);
        tv.athena.live.utils.a.f(r0, r1.toString());
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r7 = this.a.iterator();
    L15:
        if (r7.hasNext() == false) goto L17;
        r7.next().onSwitchVideoTransIdResult(r5, r6);
        goto L15
    L17:
        return;
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onTokenRequested() {
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onTokenRequested();     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onTokenWillExpire(@NotNull byte[] r4) {
        Intrinsics.g(r4, "token");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onTokenWillExpire(" + r4 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onTokenWillExpire(r4);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r5 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onUserBanned(boolean r3) {
        monitor-enter(this);
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r0.hasNext() == false) goto L7;
        r0.next().onUserBanned(r3);     // Catch: Throwable -> L10
        goto L5
    L7:
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onUserJoined(@NotNull String r4, int r5) {
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onUserJoined(" + r4 + ", " + r5 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onUserJoined(r4, r5);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r6 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onUserOffline(@NotNull String r4, int r5) {
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onUserOffline(" + r4 + ", " + r5 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onUserOffline(r4, r5);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r6 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onVideoCaptureStatus(int r1) {
    }

    @Override // com.thunder.livesdk.ThunderEventHandler
    public void onVideoSizeChanged(@NotNull String r4, int r5, int r6, int r7) {
        Intrinsics.g(r4, "uid");
        monitor-enter(this);
        tv.athena.live.utils.a.f(b, "onVideoSizeChanged(" + r4 + ", " + r5 + ", " + r6 + ", " + r7 + ')');     // Catch: Throwable -> L11
        Iterator<tv.athena.live.basesdk.thunderblotwrapper.a> r0 = this.a.iterator();     // Catch: Throwable -> L11
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().onVideoSizeChanged(r4, r5, r6, r7);     // Catch: Throwable -> L11
        goto L6
    L8:
        Unit r8 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
