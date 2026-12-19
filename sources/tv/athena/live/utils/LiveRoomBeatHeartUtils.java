package tv.athena.live.utils;

import com.yy.liveplatform.proto.nano.LpfHeartbeat;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.MessageBinding;
import tv.athena.klog.api.KLog;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LiveRoomBeatHeartUtils {
    private static ScheduledExecutorService a;
    private static int b;
    private static int c;
    private static long d;
    private static long e;
    public static final LiveRoomBeatHeartUtils f = null;

    @Metadata
    static final class a implements Runnable {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveRoomBeatHeartUtils.b(LiveRoomBeatHeartUtils.f);
        }
    }

    @Metadata
    public static final class b extends l.f<LpfHeartbeat.LpfHeartbeatResp> {
        b() {
        }

        @NotNull
        public LpfHeartbeat.LpfHeartbeatResp a() {
            return new LpfHeartbeat.LpfHeartbeatResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r1, @Nullable Exception r2) {
            Intrinsics.g(r1, "serviceFailResult");
            KLog.i("LiveRoomBeatHeartUtils", "pingHeartbeat[" + LiveRoomBeatHeartUtils.a(LiveRoomBeatHeartUtils.f) + "].onMessageFail");
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfHeartbeat.LpfHeartbeatResp> r2) {
            Intrinsics.g(r2, "messageResponse");
            KLog.i("LiveRoomBeatHeartUtils", "pingHeartbeat[" + LiveRoomBeatHeartUtils.a(LiveRoomBeatHeartUtils.f) + "].onMessageSuccess");
        }
    }

    static {
        f = new LiveRoomBeatHeartUtils();
        b = -1;
        c = 1;
    }

    private LiveRoomBeatHeartUtils() {
    }

    public static final /* synthetic */ int a(LiveRoomBeatHeartUtils r0) {
        return b;
    }

    public static final /* synthetic */ void b(LiveRoomBeatHeartUtils r0) {
        r0.f();
    }

    private final void c() {
        ScheduledExecutorService r0 = a;
        if (r0 == null) goto L12;
        if (r0 != null) goto L7;
        Intrinsics.r();
    L7:
        if (r0.isShutdown() == true) goto L12;
        ScheduledExecutorService r1 = a;
        if (r1 != null) goto L11;
        Intrinsics.r();
    L11:
        r1.shutdownNow();
    L12:
        ScheduledExecutorService r2 = com.yy.base.taskexecutor.hook.a.j("\u200btv.athena.live.utils.LiveRoomBeatHeartUtils", "tv.athena.live.utils.LiveRoomBeatHeartUtils#checkThreadScheduledExecutor");
        a = r2;
        if (r2 != null) goto L15;
        Intrinsics.r();
    L15:
        r2.scheduleAtFixedRate(a.a, 0, 10, TimeUnit.SECONDS);
    }

    private final void e() {
        if (d > 0) goto L5;
        return;
    L5:
        if (e > 0) goto L7;
        return;
    L7:
        if (b <= 0) goto L13;
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "forceUpdateHeartbeatOnce [" + c + ", " + b + ", " + d + ", " + e + ']');
        f();
        return;
    }

    private final void f() {
        if (d > 0) goto L5;
    L9:
        tv.athena.live.utils.a.g("LiveRoomBeatHeartUtils", "pingHeartbeat ignore, null heartBeat params");
        return;
    L5:
        if (e <= 0) goto L9;
        LpfHeartbeat.LpfHeartbeatReq r0 = new LpfHeartbeat.LpfHeartbeatReq();
        r0.uid = e;
        r0.sid = d;
        r0.heartbeatType = b;
        r0.backgroundFlag = c;
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "pingHeartbeat " + r0);
        tv.athena.live.channel.a.a.f(r0, new b());
    }

    private final void g() {
        ScheduledExecutorService r0 = a;
        if (r0 != null) goto L5;
    L7:
        a = null;
        return;
    L5:
        if (r0.isShutdown() == true) goto L7;
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "endHeartbeat 关闭心跳");
        r0.shutdownNow();
        goto L7
    }

    @MessageBinding
    public final void appStatus(@NotNull ApplicationStatus r4) {
        Intrinsics.g(r4, "applicationStatus");
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "appStatus [status : " + r4.a() + ']');
        int r5 = h.a[r4.a().ordinal()];
        if (r5 != 1) goto L5;
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "appOnBackground");
        c = 0;
    L9:
        e();
        return;
    L5:
        if (r5 != 2) goto L11;
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "appOnForeground");
        c = 1;
        goto L9
    }

    public final void d() {
        d = 0;
        e = 0;
        b = -1;
        g();
    }

    public final void h(long r3, long r5) {
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "startChanelHeartbeat [" + r3 + ", " + r5 + ']');
        d = r3;
        e = r5;
        c = 1;
        b = 1;
        c();
    }

    public final void i(long r3, long r5) {
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "startLiveHeartbeat [" + r3 + ", " + r5 + ']');
        d = r3;
        e = r5;
        c = 1;
        b = 2;
        c();
    }

    public final void j() {
        tv.athena.live.utils.a.f("LiveRoomBeatHeartUtils", "tryResetChannelHeartbeat [" + d + ", " + e + ", " + b + ']');
        long r0 = d;
        if (r0 <= 0) goto L11;
        long r4 = e;
        if (r4 > 0) goto L7;
        return;
    L7:
        if (b <= 0) goto L13;
        h(r0, r4);
        return;
    L13:
        return;
    }
}
