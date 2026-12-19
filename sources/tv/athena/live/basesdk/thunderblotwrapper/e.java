package tv.athena.live.basesdk.thunderblotwrapper;

import android.app.Application;
import android.os.Looper;
import com.thunder.livesdk.IThunderLogCallback;
import com.thunder.livesdk.ThunderEngine;
import com.thunder.livesdk.ThunderEngineConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.MediaSDKConfig;
import tv.athena.live.base.manager.g;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.utils.n;
import tv.athena.live.utils.t;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class e {

    @Nullable
    private static ThunderEngine a;

    @NotNull
    private static final b b = null;
    private static g c;
    private static boolean d;
    private static final IThunderLogCallback e = null;
    private static boolean f;
    private static boolean g;
    public static final e h = null;

    @Metadata
    static final class a implements IThunderLogCallback {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // com.thunder.livesdk.IThunderLogCallback
        public final void onThunderLogWithLevel(int r2, String r3, String r4) {
            if (r2 != 0) goto L4;
        L17:
            tv.athena.live.utils.a.e().i(r3, r4);
            return;
        L4:
            if (r2 != 1) goto L6;
            tv.athena.live.utils.a.e().d(r3, r4);
            return;
        L6:
            if (r2 == 2) goto L17;
            if (r2 != 3) goto L10;
            tv.athena.live.utils.a.e().w(r3, r4);
            return;
        L10:
            if (r2 != 4) goto L12;
            tv.athena.live.utils.a.e().e(r3, r4);
            return;
        L12:
            if (r2 == 10) goto L17;
        }
    }

    static {
        h = new e();
        b = new b();
        e = a.a;
    }

    private e() {
    }

    public final void a(@NotNull g r3) {
        Intrinsics.g(r3, "componentManager");
        if (c == null) goto L7;
        d r0 = r3.a().e();
        if (r0 == null) goto L7;
        r0.z0(null);
    L7:
        d r1 = r3.a().e();
        if (r1 == null) goto L10;
        r1.z0(a);
    L10:
        c = r3;
    }

    public final boolean b() {
        return f;
    }

    @NotNull
    public final b c() {
        return b;
    }

    public final boolean d() {
        return d;
    }

    @Nullable
    public final ThunderEngine e() {
        return a;
    }

    @Nullable
    public final d f(@Nullable g r4) {
        tv.athena.live.utils.a.f("ThunderHandleManager", "getThunderHandle (" + r4 + ") ; mCurrentComponentManager = " + c);
        if (r4 != null) goto L7;
        tv.athena.live.utils.a.c("ThunderHandleManager", "getThunderHandle componentManager must not be null");
        return null;
    L7:
        if ((!Intrinsics.c(r4, c)) == false) goto L10;
        tv.athena.live.utils.a.f("ThunderHandleManager", "this componentManager：" + r4 + " not the mCurrentComponentManager : " + c + " you should activiting by joinRoom or use activatingThunderHandle method");
        return new d();
    L10:
        return null;
    }

    public final void g(@NotNull MediaSDKConfig r14) {
        Intrinsics.g(r14, "config");
        if (a == null) goto L5;
        return;
    L5:
        MediaSDKConfig.MediaLoadNativeListener r0 = r14.getMediaLoadNativeListener();
        if (r0 == null) goto L8;
        tv.athena.live.utils.a.f("ThunderHandleManager", "onLoadMediaNatviceSo-------------");
        ArrayList r2 = new ArrayList();
        r2.add("yydec265");
        r2.add("ffmpeg-neon");
        r2.add("thunder");
        r0.onLoadMediaNatviceSo(r2);
    L8:
        Application r1 = r14.getContext();
        String r3 = r14.getAppId();
        long r4 = r14.getSceneId();
        IThunderLogCallback r5 = r14.getLogCallback();
        int r6 = r14.getThunderLogLevel();
        int r7 = r14.getRemotePlayType();
        Looper r8 = r14.getLooper();
        int r9 = r14.getAreaType();
        StringBuilder r10 = new StringBuilder();
        r10.append("initialize appid = ");
        r10.append(r3);
        r10.append(", ");
        r10.append("; sceneId = ");
        r10.append(r4);
        r10.append(", ");
        r10.append("; areaType = ");
        r10.append(r9);
        r10.append(", ");
        r10.append("; callback = ");
        r10.append(r5);
        r10.append(", ");
        r10.append("; logLevel = ");
        r10.append(r6);
        r10.append(' ');
        r10.append("; remotePlayType=");
        r10.append(r7);
        r10.append("; rtcTransport=");
        r10.append(r14.getRtcTransport());
        r10.append("; thunderCustomServiceChannelEnable=");
        r10.append(BaseDataConfig.J());
        r10.append("; threadName = ");
        Thread r11 = Thread.currentThread();
        Intrinsics.d(r11, "Thread.currentThread()");
        r10.append(r11.getName());
        tv.athena.live.utils.a.f("ThunderHandleManager", r10.toString());
        ThunderEngineConfig r12 = new ThunderEngineConfig();
        r12.appId = r3;
        r12.areaType = r9;
        r12.context = r1;
        r12.sceneId = r4;
        r12.handler = b;
        if (r14.getRtcTransport() != null) goto L11;
    L13:
        ThunderEngine.registerCustomServiceChannel(null);
    L14:
        if (r8 == null) goto L16;
        tv.athena.live.utils.a.f("ThunderHandleManager", "initialize create ThunderEngine by looper " + r8);
        ThunderEngine r15 = ThunderEngine.createWithLoop(r12, r8);
    L17:
        a = r15;
        ThunderEngine.setLogLevel(r6);
        ThunderEngine r16 = a;
        if (r16 != null) goto L20;
        Intrinsics.r();
    L20:
        tv.athena.live.utils.a.f("ThunderHandleManager", "setRemotePlayType " + r7 + " , result=" + r16.setRemotePlayType(r7));
        if (r5 == null) goto L23;
        ThunderEngine.setLogCallback(r5);
        return;
    L23:
        ThunderEngine.setLogCallback(e);
        return;
    L16:
        r15 = ThunderEngine.createEngine(r12);
        goto L17
    L11:
        if (BaseDataConfig.J() == false) goto L13;
        tv.athena.service.transport.g r17 = r14.getRtcTransport();
        Intrinsics.d(r17, "it.rtcTransport");
        ThunderEngine.registerCustomServiceChannel(new AthThunderCustomServiceChannel(r17));
        goto L14
    }

    public final int h(@NotNull byte[] r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.g(r5, "token");
        Intrinsics.g(r6, "roomName");
        Intrinsics.g(r7, "uid");
        int r1 = -1000;
        if (f == false) goto L6;
        tv.athena.live.utils.a.f("ThunderHandleManager", "has been JoinRoom");
        return -1000;
    L6:
        tv.athena.live.utils.a.f("ThunderHandleManager", "joinRoom [token : " + r5 + "; roomName : " + r6 + " ; uid : " + r7 + ']');
        ThunderEngine r0 = a;
        if (r0 == null) goto L9;
        r1 = r0.joinRoom(r5, r6, r7);
    L9:
        t r8 = t.d;
        r8.c();
        r8.a("startFromUseJoinRoom");
        n.g = r7;
        if (r1 != 0) goto L12;
        tv.athena.live.utils.a.f("ThunderHandleManager", "JoinRoom Success");
        f = true;
        g = true;
        n.F(System.currentTimeMillis());
    L13:
        return r1;
    L12:
        n.g(String.valueOf(r1), 0);
        goto L13
    }

    public final void i() {
        if (f == true) goto L7;
        tv.athena.live.utils.a.f("ThunderHandleManager", "you are not joinRoom ");
        return;
    L7:
        if (g == true) goto L9;
        n.h();
    L9:
        tv.athena.live.utils.a.f("ThunderHandleManager", "leaveRoom");
        ThunderEngine r0 = a;
        if (r0 == null) goto L12;
        r0.leaveRoom();
    L12:
        f = false;
        n.w();
    }

    public final void j(int r2) {
        ThunderEngine r0 = a;
        if (r0 == null) goto L6;
        r0.setArea(r2);
        return;
    }

    public final void k(boolean r1) {
        d = r1;
    }
}
