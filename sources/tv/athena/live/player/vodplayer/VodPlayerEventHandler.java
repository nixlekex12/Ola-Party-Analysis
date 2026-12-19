package tv.athena.live.player.vodplayer;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.transvod.player.OnPlayerAVExtraInfoListener;
import com.yy.transvod.player.OnPlayerCachePositionUpdateListener;
import com.yy.transvod.player.OnPlayerErrorListener;
import com.yy.transvod.player.OnPlayerFirstVideoFrameShowListener;
import com.yy.transvod.player.OnPlayerInfoListener;
import com.yy.transvod.player.OnPlayerLoadingUpdateListener;
import com.yy.transvod.player.OnPlayerNetRequestStatusListener;
import com.yy.transvod.player.OnPlayerPlayCompletionListener;
import com.yy.transvod.player.OnPlayerPlayPositionUpdateListener;
import com.yy.transvod.player.OnPlayerStateUpdateListener;
import com.yy.transvod.player.VodPlayer;
import com.yy.transvod.player.common.MixAudioExtraInfo;
import com.yy.transvod.player.common.MixVideoExtraInfo;
import com.yy.transvod.player.common.NetRequestStatusInfo;
import com.yy.transvod.player.common.VideoExtraInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import tv.athena.annotation.MessageBinding;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.player.IAthLivePlayerStatisticsService;
import tv.athena.live.utils.n;
import tv.athena.live.utils.t;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class VodPlayerEventHandler {
    public static final a w = null;
    private tv.athena.live.player.a a;
    private int b;
    private int c;
    private int d;
    private ConcurrentHashMap<String, tv.athena.live.player.bean.c> e;
    private final ConcurrentLinkedQueue<tv.athena.live.player.bean.c> f;
    private final ConcurrentLinkedQueue<tv.athena.live.player.bean.a> g;
    private tv.athena.live.player.vodplayer.e h;
    private int i;
    private List<Long> j;
    private long k;
    private String l;
    private final OnPlayerPlayCompletionListener m;
    private final OnPlayerLoadingUpdateListener n;
    private final d o;
    private final OnPlayerErrorListener p;
    private final g q;
    private final OnPlayerFirstVideoFrameShowListener r;
    private final OnPlayerPlayPositionUpdateListener s;
    private final OnPlayerStateUpdateListener t;
    private final OnPlayerNetRequestStatusListener u;
    private final OnPlayerAVExtraInfoListener v;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements tv.athena.live.player.vodplayer.utils.a.InterfaceC2879a {
        final /* synthetic */ VodPlayerEventHandler a;

        b(VodPlayerEventHandler r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.player.vodplayer.utils.a.InterfaceC2879a
        public void a(@NotNull String r10, @NotNull String r11, @NotNull byte[] r12) {
            Intrinsics.g(r10, RemoteMessageConst.Notification.URL);
            Intrinsics.g(r11, "uid");
            Intrinsics.g(r12, "privateInfo");
            boolean r2 = VodPlayerEventHandler.a(this.a);     // Catch: Exception -> L54
            if (r2 == false) goto L7;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "onATHTimeDelay mJoinUids is empty, url=" + r10 + ",uid=" + r11 + ",timeDelay=" + r12 + ",enable=" + BaseDataConfig.M());     // Catch: Exception -> L54
        L7:
            if (BaseDataConfig.M() == true) goto L9;
            return;
        L9:
            List r13 = VodPlayerEventHandler.c(this.a);     // Catch: Exception -> L54
            if (r13 == null) goto L12;
            Boolean r14 = Boolean.valueOf(r13.isEmpty());     // Catch: Exception -> L54
        L14:
            if (r14.booleanValue() == false) goto L19;
            if (r2 == false) goto L58;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "mJoinUids is empty");     // Catch: Exception -> L54
            return;
        L58:
            return;
        L19:
            if (TextUtils.equals(String.valueOf(((Number) VodPlayerEventHandler.c(this.a).get(0)).longValue()), r11) == true) goto L23;
            if (r2 == false) goto L59;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "!TextUtils.equals(mJoinUids[0].toString(), uid)");     // Catch: Exception -> L54
            return;
        L59:
            return;
        L23:
            tv.athena.live.basesdk.liveroom.b r15 = tv.athena.live.basesdk.liveroom.b.k();     // Catch: Exception -> L54
            Intrinsics.d(r15, "LivePlatformSdk.getInstance()");     // Catch: Exception -> L54
            Function0<Long> r16 = r15.l().getServerTime();     // Catch: Exception -> L54
            if (r16 == null) goto L29;
            Long r17 = r16.invoke();     // Catch: Exception -> L54
            if (r17 == null) goto L29;
            long r18 = r17.longValue();     // Catch: Exception -> L54
        L31:
            if (r18 <= 0) goto L39;
            byte[] r19 = tv.athena.util.encode.a.b(r12, 0);     // Catch: Exception -> L54
            Intrinsics.d(r19, "Base64Utils.decode(\n    …                        )");     // Catch: Exception -> L54
            long r3 = tv.athena.live.ntp.e.j() - new JSONObject(new String(r19, kotlin.text.b.b)).getLong("current_time");     // Catch: Exception -> L54
            if (r2 == false) goto L35;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "setTimeDelay timeDelay " + r3);     // Catch: Exception -> L54
        L35:
            IAthLivePlayerStatisticsService r110 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);     // Catch: Exception -> L54
            if (r110 == null) goto L60;
            r110.setTimeDelay(VodPlayerEventHandler.e(this.a), r3, "");     // Catch: Exception -> L54
            return;
        L60:
            return;
        L39:
            if (tv.athena.live.ntp.e.i() == true) goto L41;
        L50:
            if (r2 == false) goto L52;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "TrueTime.isInitialized() && TrueTime.now() != -1L");     // Catch: Exception -> L54
        L52:
            tv.athena.live.utils.k.c();     // Catch: Exception -> L54
            return;
        L41:
            if (tv.athena.live.ntp.e.j() == (-1)) goto L50;
            byte[] r111 = tv.athena.util.encode.a.b(r12, 0);     // Catch: Exception -> L54
            Intrinsics.d(r111, "Base64Utils.decode(\n    …                        )");     // Catch: Exception -> L54
            tv.athena.live.ntp.e.a r112 = tv.athena.live.ntp.e.a.c(new String(r111, kotlin.text.b.b));     // Catch: Exception -> L54
            if (r112 == null) goto L62;
            tv.athena.live.ntp.e.a r113 = tv.athena.live.ntp.e.f();     // Catch: Exception -> L54
            long r4 = r113.a - r112.a;     // Catch: Exception -> L54
            if (r2 == false) goto L47;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "setTimeDelay timeDelay " + r4);     // Catch: Exception -> L54
        L47:
            String r114 = tv.athena.live.ntp.e.a.b(r112, r113);     // Catch: Exception -> L54
            IAthLivePlayerStatisticsService r115 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);     // Catch: Exception -> L54
            if (r115 == null) goto L63;
            r115.setTimeDelay(VodPlayerEventHandler.e(this.a), r4, r114);     // Catch: Exception -> L54
            return;
        L63:
            return;
        L62:
            return;
        L29:
            r18 = 0;
            goto L31
        L12:
            r14 = null;
        L54:
            e = move-exception;
            tv.athena.live.utils.a.d("VodPlayerEventHandler", "onATHTimeDelay", e);
        }

        @Override // tv.athena.live.player.vodplayer.utils.a.InterfaceC2879a
        public void b(@Nullable VodPlayer r32, @Nullable ArrayList<MixVideoExtraInfo> r33) {
            VodPlayerEventHandler r2 = this.a;
            monitor-enter(r2);
            boolean r3 = VodPlayerEventHandler.a(this.a);     // Catch: Throwable -> L30 Exception -> L32
            if (r3 == false) goto L7;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "onSEIMixVideoExtraInfo ---------");     // Catch: Throwable -> L30 Exception -> L32
        L7:
            ArrayList r4 = new ArrayList();     // Catch: Throwable -> L30 Exception -> L32
            if (r33 == null) goto L28;
            int r5 = 0;
            Iterator r6 = r33.iterator();     // Catch: Throwable -> L23 Exception -> L25
        L12:
            if (r6.hasNext() == false) goto L28;
            Object r7 = r6.next();     // Catch: Throwable -> L23 Exception -> L25
            int r8 = r5 + 1;
            if (r5 >= 0) goto L17;
            r.v();     // Catch: Throwable -> L30 Exception -> L32
        L17:
            MixVideoExtraInfo r9 = (MixVideoExtraInfo) r7;     // Catch: Throwable -> L23 Exception -> L25
            if (r3 == false) goto L20;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "onRecvMixVideoInfo [position : " + r5 + ",   frameContentType : " + r9.content + " uid :  " + r9.uid + ']');     // Catch: Throwable -> L30 Exception -> L32
        L20:
            Iterator r27 = r6;
            boolean r29 = r3;
            ArrayList r30 = r4;
            r30.add(new tv.athena.live.player.bean.g(r9.uid, r9.width, r9.height, r9.cropX, r9.cropY, r9.cropW, r9.cropH, r9.layoutX, r9.layoutY, r9.layoutW, r9.layoutH, r9.canvasW, r9.canvasH, r9.zOrder, r9.alpha, r9.content));     // Catch: Throwable -> L23 Exception -> L25
            r4 = r30;
            r6 = r27;
            r5 = r8;
            r3 = r29;
            goto L12
        L25:
            e = e;
        L33:
            tv.athena.live.utils.a.d("VodPlayerEventHandler", "onATHSEIMixVideoExtraInfo", e);     // Catch: Throwable -> L30
        L34:
            Unit r0 = Unit.a;     // Catch: Throwable -> L30
            monitor-exit(r2);
            return;
        L23:
            th = th;
        L37:
            monitor-exit(r2);
            throw th;
        L28:
            VodPlayerEventHandler.g(this.a, r33, r32, r3);     // Catch: Throwable -> L30 Exception -> L32
        L32:
            e = e;
        L30:
            th = th;
            goto L37
        }

        @Override // tv.athena.live.player.vodplayer.utils.a.InterfaceC2879a
        public void c(@Nullable ArrayList<VideoExtraInfo> r9) {
            VodPlayerEventHandler r0 = this.a;
            monitor-enter(r0);
            if (r9 != null) goto L29;
        L16:
            VodPlayerEventHandler.f(this.a, r9);     // Catch: Throwable -> L20 Exception -> L22
            if (VodPlayerEventHandler.a(this.a) == false) goto L24;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "onATHSEIVideoExtraInfo ---------");     // Catch: Throwable -> L20 Exception -> L22
        L22:
            e = move-exception;
            tv.athena.live.utils.a.d("VodPlayerEventHandler", "onATHSEIVideoExtraInfo", e);     // Catch: Throwable -> L20
        L20:
            th = move-exception;
            throw th;
        L24:
            Unit r10 = Unit.a;     // Catch: Throwable -> L20
            monitor-exit(r0);
            return;
        L29:
            Iterator<T> r1 = r9.iterator();     // Catch: Throwable -> L20 Exception -> L22
        L7:
            if (r1.hasNext() == false) goto L16;
            VideoExtraInfo r2 = (VideoExtraInfo) r1.next();     // Catch: Throwable -> L20 Exception -> L22
            byte[] r3 = r2.mStrExtraInfo;     // Catch: Throwable -> L20 Exception -> L22
            if (r3 == null) goto L7;
            ByteBuffer r4 = ByteBuffer.wrap(r3);     // Catch: Throwable -> L20 Exception -> L22
            Intrinsics.d(r4, "ByteBuffer.wrap(it)");     // Catch: Throwable -> L20 Exception -> L22
            if (VodPlayerEventHandler.a(this.a) == false) goto L13;
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "onATHSEIVideoExtraInfo " + r2);     // Catch: Throwable -> L20 Exception -> L22
        L13:
            tv.athena.live.player.a r5 = VodPlayerEventHandler.b(this.a);     // Catch: Throwable -> L20 Exception -> L22
            if (r5 == null) goto L7;
            r5.g(VodPlayerEventHandler.d(this.a), r2.mUid, r4, r3.length);     // Catch: Throwable -> L20 Exception -> L22
            goto L7
        }
    }

    @Metadata
    public static final class c implements OnPlayerAVExtraInfoListener {
        final /* synthetic */ VodPlayerEventHandler a;

        c(VodPlayerEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.transvod.player.OnPlayerAVExtraInfoListener
        public void onDSEMixAudioExtraInfoV1(@Nullable VodPlayer r5, int r6, @Nullable ArrayList<MixAudioExtraInfo> r7) {
            VodPlayerEventHandler r8 = this.a;
            monitor-enter(r8);
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "onDSEMixAudioExtraInfo ---------");     // Catch: Throwable -> L14 Exception -> L16
            ArrayList<? extends tv.athena.live.player.bean.f> r0 = new ArrayList();     // Catch: Throwable -> L14 Exception -> L16
            if (r7 == null) goto L10;
            Iterator<T> r9 = r7.iterator();     // Catch: Throwable -> L14 Exception -> L16
        L8:
            if (r9.hasNext() == false) goto L10;
            MixAudioExtraInfo r1 = (MixAudioExtraInfo) r9.next();     // Catch: Throwable -> L14 Exception -> L16
            r0.add(new tv.athena.live.player.bean.f(r1.uid, r1.volume));     // Catch: Throwable -> L14 Exception -> L16
        L10:
            tv.athena.live.player.a r10 = VodPlayerEventHandler.b(this.a);     // Catch: Throwable -> L14 Exception -> L16
            if (r10 == null) goto L18;
            r10.d(VodPlayerEventHandler.d(this.a), r0, r6);     // Catch: Throwable -> L14 Exception -> L16
            Unit r11 = Unit.a;     // Catch: Throwable -> L14 Exception -> L16
        L18:
            monitor-exit(r8);
            return;
        L14:
            th = move-exception;
            throw th;
        L16:
            e = move-exception;
            tv.athena.live.utils.a.d("VodPlayerEventHandler", "onDSEMixAudioExtraInfo", e);     // Catch: Throwable -> L14
            Unit r12 = Unit.a;     // Catch: Throwable -> L14
            goto L18
        }

        @Override // com.yy.transvod.player.OnPlayerAVExtraInfoListener
        public void onSEIAudioOriginalData(@Nullable VodPlayer r1, @Nullable byte[] r2, int r3) {
            VodPlayerEventHandler.h(this.a, r1, r2);
        }

        @Override // com.yy.transvod.player.OnPlayerAVExtraInfoListener
        public void onSEIMixVideoExtraInfoV1(@Nullable VodPlayer r1, @Nullable ArrayList<MixVideoExtraInfo> r2) {
        }

        @Override // com.yy.transvod.player.OnPlayerAVExtraInfoListener
        public void onSEIVideoExtraInfoV1(@Nullable VodPlayer r1, @Nullable ArrayList<VideoExtraInfo> r2) {
        }

        @Override // com.yy.transvod.player.OnPlayerAVExtraInfoListener
        public void onSEIVideoOriginalData(@Nullable VodPlayer r1, @Nullable byte[] r2, int r3) {
            VodPlayerEventHandler.h(this.a, r1, r2);
        }
    }

    @Metadata
    public static final class d implements OnPlayerCachePositionUpdateListener {
        d() {
        }

        @Override // com.yy.transvod.player.OnPlayerCachePositionUpdateListener
        public void onPlayerCachePositionUpdate(@Nullable VodPlayer r2, long r3) {
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "wws loading percent = " + r3);
        }

        @Override // com.yy.transvod.player.OnPlayerCachePositionUpdateListener
        public void onPlayerCacheWriteToDiskCompleted(@Nullable VodPlayer r2, @Nullable String r3) {
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "wws loading percent = " + r3);
        }
    }

    @Metadata
    static final class e implements OnPlayerErrorListener {
        final /* synthetic */ VodPlayerEventHandler a;

        e(VodPlayerEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.transvod.player.OnPlayerErrorListener
        public final void onPlayerError(VodPlayer r2, String r3, int r4, int r5) {
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "OnPlayerErrorListener what= " + r4 + " , extra = " + r5 + " url = " + r3);
            n.f(r4, VodPlayerEventHandler.e(this.a));
            tv.athena.live.player.a r6 = VodPlayerEventHandler.b(this.a);
            if (r6 == null) goto L6;
            r6.e(VodPlayerEventHandler.d(this.a), r4, r5);
            return;
        }
    }

    @Metadata
    static final class f implements OnPlayerFirstVideoFrameShowListener {
        final /* synthetic */ VodPlayerEventHandler a;

        f(VodPlayerEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.transvod.player.OnPlayerFirstVideoFrameShowListener
        public final void onPlayerFirstVideoFrameShow(VodPlayer r3, int r4, int r5, int r6) {
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "wws first frame show");
            n.e("0", VodPlayerEventHandler.e(this.a));
            n.y();
            t.d.b("startFromSetCDNPlayer", "endByCdnPlayerVideoPlay");
            tv.athena.live.player.a r7 = VodPlayerEventHandler.b(this.a);
            if (r7 == null) goto L6;
            r7.j(VodPlayerEventHandler.d(this.a), r4, r5, r6);
            return;
        }
    }

    @Metadata
    public static final class g implements OnPlayerInfoListener {
        final /* synthetic */ VodPlayerEventHandler a;

        g(VodPlayerEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.transvod.player.OnPlayerInfoListener
        public void onPlayerInfo(@Nullable VodPlayer r1, int r2, long r3) {
            if (r2 != 4) goto L5;
            tv.athena.live.player.a r4 = VodPlayerEventHandler.b(this.a);
            if (r4 == null) goto L16;
            r4.h(r3);
            return;
        L16:
            return;
        L5:
            if (r2 != 5) goto L17;
            tv.athena.live.player.a r5 = VodPlayerEventHandler.b(this.a);
            if (r5 == null) goto L14;
            r5.i(r3);
            return;
        L14:
            return;
        }

        @Override // com.yy.transvod.player.OnPlayerInfoListener
        public void onPlayerVideoQualityChange(@Nullable String r3) {
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "onPlayerVideoQualityChange " + r3);
        }

        @Override // com.yy.transvod.player.OnPlayerInfoListener
        public void onPlayerVideoSizeUpdate(@Nullable VodPlayer r3, int r4, int r5) {
            tv.athena.live.player.a r6 = VodPlayerEventHandler.b(this.a);
            if (r6 == null) goto L5;
            r6.k(VodPlayerEventHandler.d(this.a), r4, r5);
        L5:
            IAthLivePlayerStatisticsService r7 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
            if (r7 == null) goto L9;
            int r0 = VodPlayerEventHandler.e(this.a);
            StringBuilder r1 = new StringBuilder();
            r1.append(r4);
            r1.append('*');
            r1.append(r5);
            r7.updateQxd(r0, r1.toString());
            return;
        }
    }

    @Metadata
    static final class h implements OnPlayerLoadingUpdateListener {
        public static final h a = null;

        static {
            a = new h();
        }

        h() {
        }

        @Override // com.yy.transvod.player.OnPlayerLoadingUpdateListener
        public final void onLoadingUpdate(VodPlayer r2, int r3) {
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "wws loading percent = " + r3);
        }
    }

    @Metadata
    static final class i implements OnPlayerNetRequestStatusListener {
        final /* synthetic */ VodPlayerEventHandler a;

        i(VodPlayerEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.transvod.player.OnPlayerNetRequestStatusListener
        public final void onPlayerNetRequestStatus(VodPlayer r1, int r2, NetRequestStatusInfo r3) {
            tv.athena.live.player.a r4 = VodPlayerEventHandler.b(this.a);
            if (r4 == null) goto L6;
            r4.f(VodPlayerEventHandler.d(this.a), r2);
            return;
        }
    }

    @Metadata
    public static final class j implements OnPlayerPlayCompletionListener {
        j() {
        }

        @Override // com.yy.transvod.player.OnPlayerPlayCompletionListener
        public void onPlayerPlayCompletion(@NotNull VodPlayer r2) {
            Intrinsics.g(r2, "player");
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "wws play completion");
        }

        @Override // com.yy.transvod.player.OnPlayerPlayCompletionListener
        public void onPlayerPlayCompletionOneLoop(@NotNull VodPlayer r2) {
            Intrinsics.g(r2, "player");
            tv.athena.live.utils.a.f("VodPlayerEventHandler", "wws play completionOneLoop");
        }
    }

    @Metadata
    static final class k implements OnPlayerStateUpdateListener {
        final /* synthetic */ VodPlayerEventHandler a;

        k(VodPlayerEventHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.transvod.player.OnPlayerStateUpdateListener
        public final void onPlayerStateUpdate(VodPlayer r2, int r3, int r4) {
            tv.athena.live.utils.a.c("VodPlayerEventHandler", "newState = " + r3);
            tv.athena.live.player.a r5 = VodPlayerEventHandler.b(this.a);
            if (r5 == null) goto L6;
            r5.c(VodPlayerEventHandler.d(this.a), r3, r4);
            return;
        }
    }

    @Metadata
    static final class l implements OnPlayerPlayPositionUpdateListener {
        public static final l a = null;

        static {
            a = new l();
        }

        l() {
        }

        @Override // com.yy.transvod.player.OnPlayerPlayPositionUpdateListener
        public final void onPlayerPlayPositionUpdate(VodPlayer r1, long r2) {
        }
    }

    static {
        w = new a(null);
    }

    public VodPlayerEventHandler() {
        this.b = -1;
        this.c = -1;
        this.d = 2;
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentLinkedQueue();
        this.g = new ConcurrentLinkedQueue();
        this.i = -1;
        this.j = new ArrayList();
        this.l = "";
        this.m = new j();
        this.n = h.a;
        this.o = new d();
        this.p = new e(this);
        this.q = new g(this);
        this.r = new f(this);
        this.s = l.a;
        this.t = new k(this);
        this.u = new i(this);
        this.v = new c(this);
        tv.athena.core.sly.a.a.b(this);
        this.k = 0;
    }

    public static final /* synthetic */ boolean a(VodPlayerEventHandler r0) {
        return r0.i();
    }

    public static final /* synthetic */ tv.athena.live.player.a b(VodPlayerEventHandler r0) {
        return r0.a;
    }

    public static final /* synthetic */ List c(VodPlayerEventHandler r0) {
        return r0.j;
    }

    public static final /* synthetic */ tv.athena.live.player.vodplayer.e d(VodPlayerEventHandler r0) {
        return r0.h;
    }

    public static final /* synthetic */ int e(VodPlayerEventHandler r0) {
        return r0.i;
    }

    public static final /* synthetic */ void f(VodPlayerEventHandler r0, ArrayList r1) {
        r0.j(r1);
    }

    public static final /* synthetic */ void g(VodPlayerEventHandler r0, ArrayList r1, VodPlayer r2, boolean r3) {
        r0.k(r1, r2, r3);
    }

    public static final /* synthetic */ void h(VodPlayerEventHandler r0, VodPlayer r1, byte[] r2) {
        r0.l(r1, r2);
    }

    private final boolean i() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.k) <= 3000) goto L5;
        this.k = r0;
        return true;
    L5:
        return false;
    }

    private final void j(ArrayList<VideoExtraInfo> r5) {
        if (r5 == null) goto L15;
        int r0 = 0;
        Iterator<T> r6 = r5.iterator();
    L5:
        if (r6.hasNext() == false) goto L20;
        Object r1 = r6.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L9;
        r.v();
    L9:
        VideoExtraInfo r3 = (VideoExtraInfo) r1;
        if (r3 == null) goto L14;
        IAthLivePlayerStatisticsService r4 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r4 == null) goto L14;
        r4.addAnchorUid(this.i, r3.mUid);
    L14:
        r0 = r2;
        goto L5
    L20:
        return;
    }

    private final void k(ArrayList<MixVideoExtraInfo> r20, VodPlayer r21, boolean r22) {
        if (this.c != (-1)) goto L5;
    L48:
        if (r22 == false) goto L55;
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "handleBlitzMixVideoInfos [playerContainHeight : " + this.c + "][playerContainWidth : " + this.b + ']');
        return;
    L55:
        return;
    L5:
        if (this.b == (-1)) goto L48;
        this.f.clear();
        this.g.clear();
        if (r20 == null) goto L46;
        Iterator r0 = r20.iterator();
    L11:
        if (r0.hasNext() == false) goto L46;
        MixVideoExtraInfo r1 = (MixVideoExtraInfo) r0.next();
        String r2 = r1.uid;
        int r14 = r1.zOrder;
        float r15 = r1.alpha;
        float r3 = r1.canvasH;
        float r4 = r1.canvasW;
        float r5 = r4 / r3;
        int r6 = this.b;
        int r9 = this.c;
        float r8 = r6 / r9;
        if (r5 <= r8) goto L27;
        float r12 = r3 / r9;
        float r11 = 2;
        float r13 = ((r4 / r12) - r6) / r11;
        int r10 = (int) (r1.layoutY / r12);
        r1.layoutY = r10;
        Iterator r16 = r0;
        int r7 = (int) (r1.layoutW / r12);
        r1.layoutW = r7;
        int r17 = r10;
        int r18 = (int) (r1.layoutH / r12);
        r1.layoutH = r18;
        int r19 = r18;
        int r110 = (int) (r1.layoutX / r12);
        r1.layoutX = r110;
        if (r110 != 0) goto L19;
        if (r7 > r6) goto L19;
        float r23 = r7;
    L18:
        r7 = (int) (r23 - r13);
        int r111 = 0;
    L29:
        if (r5 >= r8) goto L44;
        float r24 = r4 / r6;
        float r25 = 2;
        float r26 = ((r3 / r24) - r9) / r25;
        int r112 = (int) (r1.layoutW / r24);
        r1.layoutW = r112;
        int r27 = (int) (r1.layoutH / r24);
        r1.layoutH = r27;
        int r28 = (int) (r1.layoutX / r24);
        r1.layoutX = r28;
        int r29 = (int) (r1.layoutY / r24);
        r1.layoutY = r29;
        if (r29 != 0) goto L35;
        if (r27 > r9) goto L35;
        int r30 = (int) (r27 - r26);
    L34:
        int r113 = r30;
        r112 = r112;
        r111 = r28;
        int r114 = 0;
    L45:
        Intrinsics.d(r2, "uid");
        tv.athena.live.player.bean.c r31 = new tv.athena.live.player.bean.c(r2, r111, r114, r112, r113, r14, r15);
        this.f.add(r31);
        this.g.add(new tv.athena.live.player.bean.a(r2, r31, r1.content));
        r0 = r16;
    L35:
        if (r29 != 0) goto L38;
        if (r27 <= r9) goto L38;
        r30 = (int) (r27 - (r26 * r25));
    L38:
        if (r29 != 0) goto L40;
    L42:
        r114 = (int) (r29 - r26);
        r113 = (int) (r27 - r26);
    L43:
        r111 = r28;
        goto L45
    L40:
        if (((r29 - r26) + r27) > r9) goto L42;
        r114 = (int) (r29 - r26);
        r113 = r27;
        goto L43
    L44:
        r112 = r7;
        r114 = r17;
        r113 = r19;
    L19:
        if (r110 != 0) goto L22;
        if (r7 <= r6) goto L22;
        r23 = r7;
        r13 = r13 * r11;
    L22:
        if (r110 != 0) goto L24;
    L26:
        r111 = (int) (r110 - r13);
        r7 = (int) (r7 - r13);
        goto L29
    L24:
        if (((r110 - r13) + r7) > r6) goto L26;
        r111 = (int) (r110 - r13);
        goto L29
    L27:
        r16 = r0;
        r7 = 0;
        r111 = 0;
        r17 = 0;
        r19 = 0;
    L46:
        o(r21, this.b, this.c, this.d, this.f, r22);
        n(r21, this.b, this.c, this.d, this.g);
    }

    private final void l(VodPlayer r4, byte[] r5) {
        tv.athena.live.player.vodplayer.utils.a.a.a(r4, this.l, r5, new b(this));
    }

    private final void q(int r3) {
        this.i = r3;
        tv.athena.live.player.bean.b r4 = new tv.athena.live.player.bean.b();
        if ((!this.j.isEmpty()) == false) goto L5;
        r4.b(this.j);
    L5:
        IAthLivePlayerStatisticsService r0 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r0 == null) goto L9;
        r0.addATHLivePlayerStatistics(this.i, r4);
        return;
    }

    private final void u(boolean r3) {
        IAthLivePlayerStatisticsService r0 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r0 == null) goto L6;
        r0.setIsSupportQuic(this.i, r3);
        return;
    }

    private final void v(tv.athena.live.player.bean.e r3, tv.athena.live.player.bean.d r4) {
        IAthLivePlayerStatisticsService r0 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r0 == null) goto L5;
        r0.setPlayerStatisticsInfo(this.i, r3, r4);
    L5:
        if (r3 == null) goto L8;
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "setPlayerStatisticsInfo scene =" + r3.i() + ",euid =" + r3.a() + ",euid =" + r3.c() + ",euid =" + r3.d() + ",firstAccessExtend=" + r3.g());
        return;
    }

    private final void w(String r3) {
        this.k = 0;
        this.l = r3;
        IAthLivePlayerStatisticsService r0 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r0 == null) goto L5;
        r0.setPlayerUrl(this.i, r3);
    L5:
        n.C(this.i, r3);
    }

    public final void A(@Nullable VodPlayer r2) {
        if (r2 == null) goto L5;
        r2.setOnPlayerLoadingUpdateListener(this.n);
        r2.setOnPlayerPlayPositionUpdateListener(this.s);
        r2.setOnPlayerCachePositionUpdateListener(this.o);
        r2.setOnPlayerStateUpdateListener(this.t);
        r2.setOnPlayerInfoListener(this.q);
        r2.setOnPlayerPlayCompletionListener(this.m);
        r2.setOnPlayerAVExtraInfoListener(this.v);
        r2.setOnPlayerErrorListener(this.p);
        r2.setOnPlayerFirstVideoFrameShowListener(this.r);
        r2.setOnPlayerNetRequestStatusListener(this.u);
        return;
    }

    public final void B() {
        tv.athena.core.sly.a.a.c(this);
    }

    public final void C(int r2, boolean r3) {
        IAthLivePlayerStatisticsService r4 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r4 == null) goto L6;
        r4.updateCannelType(this.i, r3);
        return;
    }

    public final void m(int r3) {
        IAthLivePlayerStatisticsService r0 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r0 == null) goto L6;
        r0.leave(r3);
        return;
    }

    public final void n(@Nullable VodPlayer r7, int r8, int r9, int r10, @NotNull ConcurrentLinkedQueue<tv.athena.live.player.bean.a> r11) {
        Intrinsics.g(r11, "infos");
        tv.athena.live.player.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(this.h, r8, r9, r10, new ArrayList(r11));
        return;
    }

    public final void o(@Nullable VodPlayer r8, int r9, int r10, int r11, @NotNull ConcurrentLinkedQueue<tv.athena.live.player.bean.c> r12, boolean r13) {
        Intrinsics.g(r12, "infos");
        if (r13 == false) goto L5;
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "onATHRecMixVideoInfo [player : " + r8 + " ;width:  " + r9 + " ; height: " + r10 + " ; scaleType : " + r11 + ", size : " + r12.size());
    L5:
        tv.athena.live.player.a r1 = this.a;
        if (r1 == null) goto L8;
        r1.b(this.h, r9, r10, r11, new ArrayList(r12));
    L8:
        this.e.clear();
        Iterator<T> r14 = r12.iterator();
    L10:
        if (r14.hasNext() == false) goto L15;
        tv.athena.live.player.bean.c r15 = (tv.athena.live.player.bean.c) r14.next();
        if (r13 == false) goto L14;
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "onATHRecMixVideoInfo bean " + r15);
    L14:
        ConcurrentHashMap<String, tv.athena.live.player.bean.c> r16 = this.e;
        String r17 = r15.a();
        Intrinsics.d(r15, "it");
        r16.put(r17, r15);
        goto L10
    }

    @MessageBinding
    public final void onChannelStatusEvent(@NotNull tv.athena.live.channel.c r7) {
        Intrinsics.g(r7, "event");
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "onChannelStatusEvent status =" + r7.c() + " ,sid =" + r7.b() + ", enterTime =" + r7.a());
        if (r7.c() != (-1)) goto L18;
        tv.athena.core.axis.a.C2840a r1 = tv.athena.core.axis.a.a;
        IAthLivePlayerStatisticsService r3 = (IAthLivePlayerStatisticsService) r1.a(IAthLivePlayerStatisticsService.class);
        String r4 = null;
        if (r3 == null) goto L7;
        tv.athena.live.player.bean.b r5 = r3.getATHLivePlayerStatistics(this.i);
    L8:
        if (r5 == null) goto L13;
        tv.athena.live.player.bean.e r6 = r5.n();
        if (r6 == null) goto L13;
        r4 = r6.c();
    L13:
        if (TextUtils.equals(r4, r7.b()) == false) goto L19;
        IAthLivePlayerStatisticsService r8 = (IAthLivePlayerStatisticsService) r1.a(IAthLivePlayerStatisticsService.class);
        if (r8 == null) goto L20;
        r8.doLiveingFirstAccess(this.i, -1, "");
        return;
    L20:
        return;
    L19:
        return;
    L7:
        r5 = null;
        goto L8
    }

    @MessageBinding
    public final void onGslbStatusEvent(@NotNull tv.athena.live.player.vodplayer.a r3) {
        Intrinsics.g(r3, "event");
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "onGslbStatusEvent host =" + r3.b() + " ,gslbTime =" + r3.a());
        IAthLivePlayerStatisticsService r0 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r0 == null) goto L6;
        r0.setGslbTime(this.i, r3.a());
        return;
    }

    public final void p() {
        B();
    }

    public final void r(@NotNull tv.athena.live.player.bean.e r2, @NotNull tv.athena.live.player.bean.d r3) {
        Intrinsics.g(r2, "playerStatisticsInfo");
        Intrinsics.g(r3, "playerStatisticsExtraInfo");
        this.j = r3.b();
        q(r3.d());
        v(r2, r3);
        w(r3.g());
        u(r3.f());
    }

    public final void s(@Nullable tv.athena.live.player.a r3) {
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "setCallback " + r3);
        this.a = r3;
    }

    public final void t(@NotNull ViewGroup r2) {
        Intrinsics.g(r2, "viewGroup");
        this.c = r2.getHeight();
        this.b = r2.getWidth();
        this.e.clear();
        tv.athena.live.utils.a.f("VodPlayerEventHandler", "setContainer " + this.b + ", " + this.c);
    }

    public final void x(int r1) {
        this.d = r1;
    }

    public final void y(long r3) {
        IAthLivePlayerStatisticsService r0 = (IAthLivePlayerStatisticsService) tv.athena.core.axis.a.a.a(IAthLivePlayerStatisticsService.class);
        if (r0 == null) goto L6;
        r0.setSceneId(this.i, r3);
        return;
    }

    public final void z(@Nullable tv.athena.live.player.vodplayer.e r1) {
        this.h = r1;
    }
}
