package tv.athena.live.utils;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class t {
    private static boolean a;
    private static final HashMap<String, Long> b = null;
    private static final a c = null;
    public static final t d = null;

    @Metadata
    public static final class a extends tv.athena.live.basesdk.thunderblotwrapper.a {
        a() {
        }

        @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
        public void onJoinRoomSuccess(@Nullable String r1, @Nullable String r2, int r3) {
            super.onJoinRoomSuccess(r1, r2, r3);
            tv.athena.live.utils.a.f("TimeConsumingUtil", "onJoinRoomSuccess");
            t.d.b("startFromUseJoinRoom", "endByOnJoinRoomSucces");
        }

        @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
        public void onRemoteVideoPlay(@Nullable String r1, int r2, int r3, int r4) {
            super.onRemoteVideoPlay(r1, r2, r3, r4);
            tv.athena.live.utils.a.f("TimeConsumingUtil", "onRemoteVideoPlay");
            t.d.b("startFromSetThunderView", "endByOnRemoteVideoPlay");
        }

        @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
        public void onVideoSizeChanged(@Nullable String r1, int r2, int r3, int r4) {
            super.onVideoSizeChanged(r1, r2, r3, r4);
            tv.athena.live.utils.a.f("TimeConsumingUtil", "onVideoSizeChanged");
            t.d.b("startFromSetThunderView", "endByOnVideoSizeChange");
        }
    }

    static {
        d = new t();
        b = new HashMap();
        c = new a();
    }

    private t() {
    }

    public final void a(@NotNull String r6) {
        Intrinsics.g(r6, RemoteMessageConst.Notification.TAG);
        HashMap<String, Long> r0 = b;
        if (r0.containsKey(r6) == false) goto L5;
        r0.put(r6, Long.valueOf(System.currentTimeMillis()));
        String r7 = "begin [" + r6 + " : " + r0.get(r6) + " ] ";
    L6:
        tv.athena.live.utils.a.f("TimeConsumingUtil", r7);
        return;
    L5:
        r7 = "begin doesn't not contain key: " + r6;
        goto L6
    }

    public final void b(@NotNull String r11, @NotNull String r12) {
        Intrinsics.g(r11, "startTag");
        Intrinsics.g(r12, "endTag");
        if (Intrinsics.c(r12, "endByCallBackAudienceMsg") == true) goto L5;
    L8:
        HashMap<String, Long> r0 = b;
        if (r0.containsKey(r11) == false) goto L14;
        long r4 = System.currentTimeMillis();
        Long r1 = r0.get(r11);
        if (r1 != null) goto L13;
        Intrinsics.r();
    L13:
        Intrinsics.d(r1, "startTimeCache[startTag]!!");
        long r2 = r1.longValue();
        String r13 = "end [from " + r11 + " (" + r2 + ") to " + r12 + " (" + r4 + ") cost " + (r4 - r2) + ']';
    L15:
        tv.athena.live.utils.a.f("TimeConsumingUtil", r13);
        return;
    L14:
        r13 = "end doesn't not contain key [" + r11 + ']';
        goto L15
    L5:
        if (a == false) goto L7;
        return;
    L7:
        a = true;
        goto L8
    }

    public final void c() {
        HashMap<String, Long> r0 = b;
        r0.put("startFromRegisterBroadcastByStreamRoomId", 0L);
        r0.put("startFromUseJoinRoom", 0L);
        r0.put("startFromSetThunderView", 0L);
        r0.put("startFromSetCDNPlayer", 0L);
        a = false;
        tv.athena.live.basesdk.thunderblotwrapper.b r1 = tv.athena.live.basesdk.thunderblotwrapper.e.h.c();
        if (r1 == null) goto L6;
        r1.g(c);
        return;
    }
}
