package tv.athena.live.player.vodplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.yy.transvod.player.PlayerOptions;
import com.yy.transvod.player.VodPlayer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.basesdk.config.BaseDataConfig;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class AthLiveMediaPlayerFactory {

    @NotNull
    private static final j e = null;
    private static boolean f;
    public static final a g = null;
    private ConcurrentHashMap<String, tv.athena.live.player.c> a;
    private ConcurrentHashMap<String, Runnable> b;
    private ConcurrentLinkedQueue<String> c;
    private Handler d;

    @Metadata
    public static final class a {
        static final /* synthetic */ l[] a = null;

        static {
            a = new l[]{z.i(new PropertyReference1Impl(z.b(a.class), "instance", "getInstance()Ltv/athena/live/player/vodplayer/AthLiveMediaPlayerFactory;"))};
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final AthLiveMediaPlayerFactory a() {
            j r0 = AthLiveMediaPlayerFactory.a();
            l r1 = a[0];
            return (AthLiveMediaPlayerFactory) r0.getValue();
        }

        public final void b(boolean r1) {
            AthLiveMediaPlayerFactory.d(r1);
        }
    }

    @Metadata
    public final class b implements Runnable {
        private String a;
        final /* synthetic */ AthLiveMediaPlayerFactory b;

        public b(@NotNull AthLiveMediaPlayerFactory r2, String r3) {
            Intrinsics.g(r3, "uuid");
            this.b = r2;
            this.a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder r0 = new StringBuilder();
            r0.append("releasePlayerRunnable run before size = ");
            ConcurrentHashMap r1 = AthLiveMediaPlayerFactory.c(this.b);
            Integer r2 = null;
            if (r1 == null) goto L5;
            Integer r3 = Integer.valueOf(r1.size());
        L6:
            r0.append(r3.intValue());
            r0.append(' ');
            tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", r0.toString());
            ConcurrentLinkedQueue r4 = AthLiveMediaPlayerFactory.b(this.b);
            if (r4 == null) goto L9;
            Boolean r5 = Boolean.valueOf(r4.isEmpty());
        L11:
            if (r5.booleanValue() == false) goto L17;
            ConcurrentHashMap r6 = AthLiveMediaPlayerFactory.c(this.b);
            if (r6 == null) goto L17;
            tv.athena.live.player.c r7 = (tv.athena.live.player.c) r6.remove(this.a);
            if (r7 == null) goto L17;
            r7.c();
        L17:
            StringBuilder r8 = new StringBuilder();
            r8.append("releasePlayerRunnable run after size = ");
            ConcurrentHashMap r9 = AthLiveMediaPlayerFactory.c(this.b);
            if (r9 == null) goto L20;
            r2 = Integer.valueOf(r9.size());
        L20:
            r8.append(r2.intValue());
            r8.append(' ');
            tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", r8.toString());
            return;
        L9:
            r5 = null;
            goto L11
        L5:
            r3 = null;
            goto L6
        }
    }

    static {
        g = new a(null);
        e = k.a(LazyThreadSafetyMode.SYNCHRONIZED, AthLiveMediaPlayerFactory$Companion$instance$2.INSTANCE);
    }

    private AthLiveMediaPlayerFactory() {
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentLinkedQueue();
        this.d = new Handler(Looper.getMainLooper());
    }

    public /* synthetic */ AthLiveMediaPlayerFactory(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ j a() {
        return e;
    }

    public static final /* synthetic */ ConcurrentLinkedQueue b(AthLiveMediaPlayerFactory r0) {
        return r0.c;
    }

    public static final /* synthetic */ ConcurrentHashMap c(AthLiveMediaPlayerFactory r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(boolean r0) {
        f = r0;
    }

    @NotNull
    public final tv.athena.live.player.c e(@Nullable Context r5, @Nullable String r6, @NotNull String r7, @NotNull String r8, int r9, boolean r10, boolean r11, boolean r12, boolean r13) {
        Intrinsics.g(r7, "uuid");
        Intrinsics.g(r8, "userUUID");
        StringBuilder r0 = new StringBuilder();
        r0.append("getAthLiveMediaPlayer cacheDirectory =");
        r0.append(r6);
        r0.append(" ,uuid =");
        r0.append(r7);
        r0.append(",userUUID =");
        r0.append(r8);
        r0.append(" ,");
        r0.append("forceUse601ColorStandard = ");
        r0.append(r10);
        r0.append(",directRenderToSurface = ");
        r0.append(r11);
        r0.append(",samplerFilter ");
        r0.append('=');
        r0.append(r9);
        r0.append(",isMultiInstance=");
        r0.append(r12);
        r0.append(",size=");
        ConcurrentHashMap<String, tv.athena.live.player.c> r1 = this.a;
        Integer r2 = null;
        Runnable r3 = null;
        if (r1 == null) goto L5;
        Integer r4 = Integer.valueOf(r1.size());
    L6:
        r0.append(r4.intValue());
        r0.append(' ');
        r0.append(f);
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", r0.toString());
        ConcurrentLinkedQueue<String> r14 = this.c;
        if (r14 == null) goto L9;
        r14.add(r8);
    L9:
        if (r12 == false) goto L11;
        r7 = r8;
    L11:
        ConcurrentHashMap<String, tv.athena.live.player.c> r15 = this.a;
        if (r15 == null) goto L23;
        tv.athena.live.player.c r16 = r15.get(r7);
        if (r16 == null) goto L23;
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", "player is not null");
        Handler r17 = this.d;
        if (r17 == null) goto L21;
        ConcurrentHashMap<String, Runnable> r18 = this.b;
        if (r18 == null) goto L20;
        r3 = r18.remove(r7);
    L20:
        r17.removeCallbacks(r3);
    L21:
        Intrinsics.d(r16, "it");
        return r16;
    L23:
        VodPlayerEventHandler r19 = new VodPlayerEventHandler();
        PlayerOptions r110 = new PlayerOptions();
        if (TextUtils.isEmpty(r6) == false) goto L26;
        r6 = "/sdcard/yy_video/";
    L26:
        r110.cacheDirectory = r6;
        if (BaseDataConfig.H() == false) goto L29;
    L32:
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", "getAthLiveMediaPlayer isHardCodecBlack -------------");
        r110.videoCodec = 0;
        r110.directRenderToSurface = false;
    L33:
        r110.audioCodec = 0;
        r110.videoSeekMode = 1;
        r110.playerMode = 2;
        r110.usingSurfaceView = !r13;
        VodPlayer r20 = new VodPlayer(r5, r110);
        r19.A(r20);
        e r21 = new e(r20);
        r19.z(r21);
        ConcurrentHashMap<String, tv.athena.live.player.c> r22 = this.a;
        if (r22 == null) goto L36;
        tv.athena.live.player.c r23 = r22.put(r7, r21);
    L36:
        r21.l(r19);
        StringBuilder r24 = new StringBuilder();
        r24.append("mPlayers size = ");
        ConcurrentHashMap<String, tv.athena.live.player.c> r25 = this.a;
        if (r25 == null) goto L39;
        r2 = Integer.valueOf(r25.size());
    L39:
        r24.append(r2.intValue());
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", r24.toString());
        return r21;
    L29:
        if (f == true) goto L32;
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", "getAthLiveMediaPlayer isNotHardCodecBlack -------------");
        r110.videoCodec = 1;
        r110.forceUse601ColorStandard = r10;
        r110.samplerFilter = r9;
        r110.directRenderToSurface = r11;
        goto L33
    L5:
        r4 = null;
        goto L6
    }

    public final void f(@NotNull String r8, @NotNull String r9, boolean r10) {
        Intrinsics.g(r8, "uuid");
        Intrinsics.g(r9, "userUUID");
        StringBuilder r0 = new StringBuilder();
        r0.append("releasePlayer before uuid =");
        r0.append(r8);
        r0.append("，userUUID=");
        r0.append(r9);
        r0.append(",size = ");
        ConcurrentHashMap<String, tv.athena.live.player.c> r3 = this.a;
        Integer r4 = null;
        if (r3 == null) goto L5;
        Integer r5 = Integer.valueOf(r3.size());
    L6:
        r0.append(r5.intValue());
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", r0.toString());
        ConcurrentLinkedQueue<String> r1 = this.c;
        if (r1 == null) goto L9;
        Boolean r2 = Boolean.valueOf(r1.contains(r9));
    L11:
        if (r2.booleanValue() == false) goto L38;
        ConcurrentHashMap<String, tv.athena.live.player.c> r6 = this.a;
        if (r6 == null) goto L17;
        tv.athena.live.player.c r7 = r6.get(r9);
        if (r7 == null) goto L17;
        r7.unregister();
    L17:
        ConcurrentLinkedQueue<String> r11 = this.c;
        if (r11 == null) goto L20;
        r11.remove(r9);
    L20:
        if (r10 == false) goto L26;
        ConcurrentHashMap<String, tv.athena.live.player.c> r12 = this.a;
        if (r12 == null) goto L39;
        tv.athena.live.player.c r13 = r12.remove(r9);
        if (r13 == null) goto L39;
        r13.c();
    L39:
        StringBuilder r14 = new StringBuilder();
        r14.append("releasePlayer after uuid =");
        r14.append(r8);
        r14.append("，userUUID=");
        r14.append(r9);
        r14.append(",size = ");
        ConcurrentHashMap<String, tv.athena.live.player.c> r15 = this.a;
        if (r15 == null) goto L42;
        r4 = Integer.valueOf(r15.size());
    L42:
        r14.append(r4.intValue());
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", r14.toString());
        return;
    L26:
        ConcurrentLinkedQueue<String> r16 = this.c;
        if (r16 == null) goto L29;
        Boolean r17 = Boolean.valueOf(r16.isEmpty());
    L31:
        if (r17.booleanValue() == false) goto L39;
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", "releasePlayer -----------");
        b r18 = new b(this, r8);
        ConcurrentHashMap<String, Runnable> r19 = this.b;
        if (r19 == null) goto L35;
        Runnable r20 = r19.put(r8, r18);
    L35:
        Handler r21 = this.d;
        if (r21 == null) goto L39;
        r21.postDelayed(r18, 3000);
        goto L39
    L29:
        r17 = null;
        goto L31
    L38:
        tv.athena.live.utils.a.f("AthLiveMediaPlayerFactory", "releasePlayer !mPlayerUsers?.contains(userUUID)");
        goto L39
    L9:
        r2 = null;
        goto L11
    L5:
        r5 = null;
        goto L6
    }
}
