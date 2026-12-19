package tv.athena.live.constants;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a {

    @NotNull
    private static final String a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;

    @NotNull
    private static final String d = null;

    @NotNull
    private static final String e = null;

    @NotNull
    private static final String f = null;

    @NotNull
    private static final String g = null;

    @NotNull
    private static final String h = null;

    @NotNull
    private static final String i = null;

    @NotNull
    private static final String j = null;
    public static final a k = null;

    static {
        k = new a();
        StringBuilder r0 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r1 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r1, "LivePlatformSdk.getInstance()");
        r0.append(r1.g());
        r0.append("/android/live/joinroom");
        a = r0.toString();
        StringBuilder r2 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r3 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r3, "LivePlatformSdk.getInstance()");
        r2.append(r3.g());
        r2.append("/android/live/startlive/video");
        b = r2.toString();
        StringBuilder r4 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r5 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r5, "LivePlatformSdk.getInstance()");
        r4.append(r5.g());
        r4.append("/android/live/startlive/audio");
        c = r4.toString();
        StringBuilder r6 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r7 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r7, "LivePlatformSdk.getInstance()");
        r6.append(r7.g());
        r6.append("/android/live/thunderplay");
        d = r6.toString();
        StringBuilder r8 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r9 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r9, "LivePlatformSdk.getInstance()");
        r8.append(r9.g());
        r8.append("/android/live/");
        e = r8.toString();
        StringBuilder r10 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r11 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r11, "LivePlatformSdk.getInstance()");
        r10.append(r11.g());
        r10.append("/android/live/registerBroadcastByStreamRoomId");
        f = r10.toString();
        StringBuilder r12 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r13 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r13, "LivePlatformSdk.getInstance()");
        r12.append(r13.g());
        r12.append("/android/live/errorinfo");
        g = r12.toString();
        StringBuilder r14 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r15 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r15, "LivePlatformSdk.getInstance()");
        r14.append(r15.g());
        r14.append("/android/live/subscribeBroadcast");
        h = r14.toString();
        StringBuilder r16 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r17 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r17, "LivePlatformSdk.getInstance()");
        r16.append(r17.g());
        r16.append("/android/live/subscribeStrBroadcast");
        i = r16.toString();
        StringBuilder r18 = new StringBuilder();
        tv.athena.live.basesdk.liveroom.b r19 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r19, "LivePlatformSdk.getInstance()");
        r18.append(r19.g());
        r18.append("/android/ntp");
        j = r18.toString();
    }

    private a() {
    }

    @NotNull
    public static final String c() {
        return j;
    }

    @NotNull
    public static final String g() {
        return h;
    }

    @NotNull
    public static final String h() {
        return i;
    }

    @NotNull
    public final String a() {
        return e;
    }

    @NotNull
    public final String b() {
        return a;
    }

    @NotNull
    public final String d() {
        return f;
    }

    @NotNull
    public final String e() {
        return c;
    }

    @NotNull
    public final String f() {
        return b;
    }

    @NotNull
    public final String i() {
        return d;
    }
}
