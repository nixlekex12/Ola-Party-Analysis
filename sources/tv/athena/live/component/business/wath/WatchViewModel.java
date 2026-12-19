package tv.athena.live.component.business.wath;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.ThunderVideoCanvas;
import com.thunder.livesdk.video.ThunderPlayerMultiView;
import com.thunder.livesdk.video.ThunderPlayerView;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.z;
import kotlin.k;
import kotlin.reflect.l;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.roominfov2.RoomInfoV2Api;
import tv.athena.live.api.videoarea.VideoPositionWrapper;
import tv.athena.live.api.wath.AudienceCDNStatus;
import tv.athena.live.api.wath.AudienceLineStreamInfoListener;
import tv.athena.live.api.wath.MediaProtocol;
import tv.athena.live.api.wath.MicInfoListener;
import tv.athena.live.api.wath.RoomInfoV2Listener;
import tv.athena.live.api.wath.WatchComponentApi;
import tv.athena.live.api.wath.bean.LineStreamInfo;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.player.IAthLivePlayerEngine;
import tv.athena.live.utils.n;
import tv.athena.live.utils.t;
import tv.athena.live.utils.v;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class WatchViewModel implements tv.athena.live.base.arch.d, RoomInfoV2Api.RoomInfoV2Listener {
    static final /* synthetic */ l[] B = null;
    private static final String C = null;
    public static final a D = null;
    private Handler A;
    private final ConcurrentLinkedQueue<WeakReference<ViewGroup>> a;
    private WatchComponent b;
    private tv.athena.live.base.manager.a c;
    private tv.athena.live.basesdk.thunderblotwrapper.d d;
    private RoomInfoV2Api e;
    private tv.athena.live.component.business.wath.a f;
    private tv.athena.live.component.business.wath.b g;
    private AudienceLineStreamHandle h;
    private tv.athena.live.basesdk.thunderblotwrapper.a i;
    private final j j;
    private View k;
    private tv.athena.live.player.c l;
    private IAthLivePlayerEngine m;
    private ConcurrentHashMap<Integer, com.yy.videoplayer.videoview.a> n;
    private final ConcurrentHashMap<String, Integer> o;
    private final LinkedList<Integer> p;
    private final String q;
    private WatchComponentApi.ATHCdnPlayerConfig r;
    private String s;
    private Boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;
    private int y;
    private int z;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    static final class b implements Runnable {
        final /* synthetic */ ViewGroup a;

        b(ViewGroup r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup r0 = this.a;
            if (r0 == null) goto L6;
            r0.removeAllViews();
            return;
        }
    }

    @Metadata
    static final class c implements Runnable {
        final /* synthetic */ WatchViewModel a;
        final /* synthetic */ boolean b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ boolean d;
        final /* synthetic */ tv.athena.live.player.a f;
        final /* synthetic */ Ref$ObjectRef g;
        final /* synthetic */ Ref$BooleanRef h;
        final /* synthetic */ LineStreamInfo i;
        final /* synthetic */ tv.athena.live.player.bean.e j;

        c(WatchViewModel r1, boolean r2, ViewGroup r3, boolean r4, tv.athena.live.player.a r5, Ref$ObjectRef r6, Ref$BooleanRef r7, LineStreamInfo r8, tv.athena.live.player.bean.e r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r7;
            this.i = r8;
            this.j = r9;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            tv.athena.live.utils.a.a("WatchViewModel", "post------------");
            WatchViewModel r0 = this.a;
            monitor-enter(r0);
            tv.athena.live.utils.a.a("WatchViewModel", "synchronized------------mHasStopPlay=" + WatchViewModel.f(this.a) + ",mDefinition=" + WatchViewModel.e(this.a));     // Catch: Throwable -> L111
            if (WatchViewModel.f(this.a) == false) goto L8;
            monitor-exit(r0);
            return;
        L8:
            WatchViewModel.m(this.a, this.b);     // Catch: Throwable -> L111
            if (WatchViewModel.j(this.a) != null) goto L13;
            tv.athena.live.utils.a.c("WatchViewModel", "setBlitzMediaPlayer mPlayerView == null");     // Catch: Throwable -> L111
            monitor-exit(r0);
            return;
        L13:
            View r1 = WatchViewModel.j(this.a);     // Catch: Throwable -> L111
            Unit r2 = null;
            if (r1 == null) goto L16;
            ViewParent r3 = r1.getParent();     // Catch: Throwable -> L111
        L17:
            if (r3 == null) goto L28;
            tv.athena.live.utils.a.f("WatchViewModel", "");     // Catch: Throwable -> L111
            View r4 = WatchViewModel.j(this.a);     // Catch: Throwable -> L111
            if (r4 == null) goto L21;
            ViewParent r5 = r4.getParent();     // Catch: Throwable -> L111
        L23:
            if ((r5 instanceof ViewGroup) == true) goto L25;
            r5 = null;
        L25:
            ViewGroup r6 = (ViewGroup) r5;     // Catch: Throwable -> L111
            if (r6 == null) goto L28;
            r6.removeView(WatchViewModel.j(this.a));     // Catch: Throwable -> L111
            goto L28
        L21:
            r5 = null;
        L28:
            View r7 = WatchViewModel.j(this.a);     // Catch: Throwable -> L111
            if (r7 != null) goto L31;
        L36:
            ViewGroup r8 = this.c;     // Catch: Throwable -> L111
            if (r8 == null) goto L39;
            r8.addView(WatchViewModel.j(this.a), -1, -1);     // Catch: Throwable -> L111
        L39:
            WatchViewModel.l(this.a).add(new WeakReference(this.c));     // Catch: Throwable -> L111
            StringBuilder r9 = new StringBuilder();     // Catch: Throwable -> L111
            r9.append("setBlitzMediaPlayer");     // Catch: Throwable -> L111
            r9.append(" [ viewGroup: ");     // Catch: Throwable -> L111
            r9.append(this.c);     // Catch: Throwable -> L111
            r9.append("] ;");     // Catch: Throwable -> L111
            r9.append(" [visiblity : ");     // Catch: Throwable -> L111
            ViewGroup r10 = this.c;     // Catch: Throwable -> L111
            if (r10 == null) goto L42;
            Integer r11 = Integer.valueOf(r10.getVisibility());     // Catch: Throwable -> L111
        L43:
            r9.append(r11.intValue());     // Catch: Throwable -> L111
            r9.append(" ] ; ");     // Catch: Throwable -> L111
            r9.append(" [isInLayout : ");     // Catch: Throwable -> L111
            ViewGroup r12 = this.c;     // Catch: Throwable -> L111
            if (r12 == null) goto L46;
            Boolean r13 = Boolean.valueOf(r12.isInLayout());     // Catch: Throwable -> L111
        L47:
            r9.append(r13.booleanValue());     // Catch: Throwable -> L111
            r9.append(" ]");     // Catch: Throwable -> L111
            tv.athena.live.utils.a.f("WatchViewModel", r9.toString());     // Catch: Throwable -> L111
            StringBuilder r14 = new StringBuilder();     // Catch: Throwable -> L111
            r14.append("setBlitzMediaPlayer [isAttachedToWindow : ");     // Catch: Throwable -> L111
            ViewGroup r15 = this.c;     // Catch: Throwable -> L111
            if (r15 == null) goto L50;
            Boolean r16 = Boolean.valueOf(r15.isAttachedToWindow());     // Catch: Throwable -> L111
        L51:
            r14.append(r16.booleanValue());     // Catch: Throwable -> L111
            r14.append(" ]");     // Catch: Throwable -> L111
            tv.athena.live.utils.a.f("WatchViewModel", r14.toString());     // Catch: Throwable -> L111
            tv.athena.live.player.c r17 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r17 == null) goto L54;
            r17.j(this.c, WatchViewModel.h(this.a));     // Catch: Throwable -> L111
        L54:
            tv.athena.live.base.manager.a r18 = WatchViewModel.c(this.a);     // Catch: Throwable -> L111
            if (r18 == null) goto L57;
            Long r19 = r18.b();     // Catch: Throwable -> L111
        L58:
            String r20 = String.valueOf(r19);     // Catch: Throwable -> L111
            IAthLivePlayerEngine r21 = WatchViewModel.g(this.a);     // Catch: Throwable -> L111
            if (r21 == null) goto L61;
            r21.startPlayerEngine(r20);     // Catch: Throwable -> L111
        L61:
            tv.athena.live.player.c r22 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r22 == null) goto L64;
            Integer r23 = Integer.valueOf(r22.k(this.d));     // Catch: Throwable -> L111
        L65:
            tv.athena.live.utils.a.f("WatchViewModel", "setBlitzMediaPlayer enableMediaExtraInfoCallBack " + r23);     // Catch: Throwable -> L111
            tv.athena.live.player.c r24 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r24 == null) goto L68;
            r24.b(this.f);     // Catch: Throwable -> L111
        L68:
            tv.athena.live.utils.a.f("WatchViewModel", "setBlitzMediaPlayer finalUrl = " + ((String) this.g.element) + " ,isQuicResult = " + this.h.element);     // Catch: Throwable -> L111
            StringBuilder r25 = new StringBuilder();     // Catch: Throwable -> L111
            r25.append("setBlitzMediaPlayer setDataSource value: ");     // Catch: Throwable -> L111
            tv.athena.live.player.c r26 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r26 == null) goto L75;
            String r27 = (String) this.g.element;     // Catch: Throwable -> L111
            boolean r28 = this.h.element;     // Catch: Throwable -> L111
            if (this.i.getMediaProtocol() != MediaProtocol.DASH) goto L73;
            boolean r29 = true;
        L74:
            r26.a(r27, r28, r29);     // Catch: Throwable -> L111
            r2 = Unit.a;     // Catch: Throwable -> L111
            goto L75
        L73:
            r29 = false;
        L75:
            r25.append(r2);     // Catch: Throwable -> L111
            tv.athena.live.utils.a.f("WatchViewModel", r25.toString());     // Catch: Throwable -> L111
            tv.athena.live.player.c r30 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r30 == null) goto L78;
            r30.d(this.i.getVideoCodec());     // Catch: Throwable -> L111
        L78:
            tv.athena.live.player.c r31 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r31 == null) goto L82;
            r31.switchDefinition(WatchViewModel.e(this.a));     // Catch: Throwable -> L111
        L82:
            if (this.i.getMediaProtocol() != MediaProtocol.DASH) goto L86;
            tv.athena.live.player.c r32 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r32 == null) goto L86;
            r32.setDashLiveMode(WatchViewModel.d(this.a));     // Catch: Throwable -> L111
        L86:
            tv.athena.live.player.c r33 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r33 == null) goto L89;
            int r34 = r33.h();     // Catch: Throwable -> L111
        L90:
            WatchViewModel.q(this.a, r34);     // Catch: Throwable -> L111
            WatchViewModel.o(this.a, (String) this.g.element);     // Catch: Throwable -> L111
            WatchViewModel.n(this.a, Boolean.valueOf(this.h.element));     // Catch: Throwable -> L111
            WatchViewModel.p(this.a, true);     // Catch: Throwable -> L111
            WatchComponentApi.ATHCdnPlayerConfig r35 = WatchViewModel.b(this.a);     // Catch: Throwable -> L111
            if (r35 == null) goto L101;
            tv.athena.live.player.c r36 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r36 == null) goto L95;
            r36.f(r35.getVolume());     // Catch: Throwable -> L111
        L95:
            tv.athena.live.player.c r37 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r37 == null) goto L98;
            r37.setAvSyncStrategy(r35.getAvSyncStrategy());     // Catch: Throwable -> L111
        L98:
            tv.athena.live.player.c r38 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r38 == null) goto L101;
            r38.setAvAlignEnable(r35.getAvalignEnable());     // Catch: Throwable -> L111
        L101:
            String r39 = (String) this.g.element;     // Catch: Throwable -> L111
            boolean r40 = this.h.element;     // Catch: Throwable -> L111
            String r41 = this.i.getConfigResolution();     // Catch: Throwable -> L111
            if (r41 != null) goto L105;
            r41 = "-1";
        L105:
            tv.athena.live.player.bean.d r42 = new tv.athena.live.player.bean.d(r34, r39, r40, r41, this.i.getJoinUids(), this.i.getServiceProvider(), this.i.getMediaProtocol().getValue(), this.i.getVideoCodec());     // Catch: Throwable -> L111
            tv.athena.live.player.c r43 = WatchViewModel.h(this.a);     // Catch: Throwable -> L111
            if (r43 == null) goto L108;
            r43.g(this.j, r42);     // Catch: Throwable -> L111
        L108:
            tv.athena.live.utils.a.f("WatchViewModel", "setBlitzMediaPlayer startPlayStream " + r34);     // Catch: Throwable -> L111
            n.E(WatchViewModel.i(this.a));     // Catch: Throwable -> L111
            t.d.a("startFromSetCDNPlayer");     // Catch: Throwable -> L111
            tv.athena.live.constants.b.a r44 = tv.athena.live.constants.b.c;     // Catch: Throwable -> L111
            r44.d(r44.b() + 1);     // Catch: Throwable -> L111
            tv.athena.live.utils.a.f("WatchViewModel", "Play Count Statistics ThunderPlayCount = " + r44.a() + " , VodPlayCount = " + r44.b());     // Catch: Throwable -> L111
            Unit r45 = Unit.a;     // Catch: Throwable -> L111
            monitor-exit(r0);
            return;
        L89:
            r34 = -1;
            goto L90
        L64:
            r23 = null;
            goto L65
        L57:
            r19 = null;
            goto L58
        L50:
            r16 = null;
            goto L51
        L46:
            r13 = null;
            goto L47
        L42:
            r11 = null;
            goto L43
        L31:
            if ((r7 instanceof SurfaceView) == true) goto L33;
            r7 = null;
        L33:
            SurfaceView r46 = (SurfaceView) r7;     // Catch: Throwable -> L111
            if (r46 == null) goto L36;
            tv.athena.live.utils.a.f("WatchViewModel", "setZOrderOnTop  setZOrderMediaOverlay");     // Catch: Throwable -> L111
            r46.setZOrderOnTop(true);     // Catch: Throwable -> L111
            r46.setZOrderMediaOverlay(true);     // Catch: Throwable -> L111
            goto L36
        L16:
            r3 = null;
        L111:
            th = move-exception;
            throw th;
        }
    }

    @Metadata
    static final class d implements Runnable {
        final /* synthetic */ WatchViewModel a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ ThunderPlayerView c;

        d(WatchViewModel r1, ViewGroup r2, ThunderPlayerView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup r0 = this.b;
            if (r0 == null) goto L6;
            r0.removeAllViews();
            r0.addView(this.c, -1, -1);
            WatchViewModel.l(this.a).add(new WeakReference(r0));
            WatchViewModel.a(this.a, r0);
            return;
        }
    }

    @Metadata
    static final class e implements Runnable {
        final /* synthetic */ tv.athena.live.player.c a;
        final /* synthetic */ WatchViewModel b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ WatchComponentApi.CdnStopType d;

        e(tv.athena.live.player.c r1, WatchViewModel r2, ViewGroup r3, WatchComponentApi.CdnStopType r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            WatchViewModel r0 = this.b;
            monitor-enter(r0);
            tv.athena.live.utils.a.f("WatchViewModel", "stopBlitzMediaPlayer removeView");     // Catch: Throwable -> L13
            ViewGroup r1 = this.c;     // Catch: Throwable -> L13
            if (r1 == null) goto L7;
            r1.removeView(WatchViewModel.j(this.b));     // Catch: Throwable -> L13
        L7:
            n.y();     // Catch: Throwable -> L13
            Unit r2 = Unit.a;     // Catch: Throwable -> L13
            monitor-exit(r0);
            this.a.e();
            tv.athena.live.player.c r3 = WatchViewModel.h(this.b);
            if (r3 == null) goto L18;
            r3.b(null);
            return;
        L18:
            return;
        L13:
            th = move-exception;
            throw th;
        }
    }

    @Metadata
    static final class f implements Runnable {
        final /* synthetic */ ViewGroup a;

        f(ViewGroup r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup r0 = this.a;
            if (r0 == null) goto L6;
            r0.removeAllViews();
            return;
        }
    }

    @Metadata
    static final class g implements Runnable {
        final /* synthetic */ WatchViewModel a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ Bitmap d;
        final /* synthetic */ VideoPositionWrapper f;

        g(WatchViewModel r1, ArrayList r2, ViewGroup r3, Bitmap r4, VideoPositionWrapper r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewGroup r0 = this.c;
            if (r0 == null) goto L5;
            r0.removeAllViews();
        L5:
            ViewParent r1 = WatchViewModel.k(this.a).getParent();
            if ((r1 instanceof ViewGroup) == true) goto L8;
            r1 = null;
        L8:
            ViewGroup r2 = (ViewGroup) r1;
            if ((!Intrinsics.c(r2, this.c)) == false) goto L12;
            if (r2 == null) goto L12;
            r2.removeView(WatchViewModel.k(this.a));
        L12:
            ViewGroup r3 = this.c;
            if (r3 == null) goto L15;
            r3.addView(WatchViewModel.k(this.a), -1, -1);
        L15:
            ViewGroup r4 = this.c;
            if (r4 == null) goto L19;
            WatchViewModel.a(this.a, r4);
            return;
        }
    }

    static {
        B = new l[]{z.i(new PropertyReference1Impl(z.b(WatchViewModel.class), "mThunderPlayerMultiView", "getMThunderPlayerMultiView()Lcom/thunder/livesdk/video/ThunderPlayerMultiView;"))};
        D = new a(null);
        C = v.a();
    }

    public WatchViewModel() {
        this.a = new ConcurrentLinkedQueue();
        this.g = new tv.athena.live.component.business.wath.b();
        this.h = new AudienceLineStreamHandle();
        this.j = k.b(WatchViewModel$mThunderPlayerMultiView$2.INSTANCE);
        this.n = new ConcurrentHashMap();
        this.o = new ConcurrentHashMap();
        this.p = new LinkedList();
        this.q = v.a();
        this.u = true;
        this.x = -1;
        this.y = -1;
        this.A = new Handler(Looper.getMainLooper());
    }

    private final void B(boolean r12) {
        if (this.l != null) goto L29;
        StringBuilder r0 = new StringBuilder();
        r0.append("initPlayer ----------forceUse601ColorStandard=");
        WatchComponentApi.ATHCdnPlayerConfig r1 = this.r;
        View r2 = null;
        if (r1 == null) goto L7;
        Boolean r3 = Boolean.valueOf(r1.getForceUse601ColorStandard());
    L8:
        r0.append(r3);
        tv.athena.live.utils.a.f("WatchViewModel", r0.toString());
        IAthLivePlayerEngine r4 = this.m;
        if (r4 == null) goto L23;
        String r5 = C;
        Intrinsics.d(r5, "UUID");
        String r6 = this.q;
        Intrinsics.d(r6, "WATCH_VIEWMODEL_UUID");
        WatchComponentApi.ATHCdnPlayerConfig r7 = this.r;
        if (r7 == null) goto L13;
        int r8 = r7.getSamplerFilter();
    L14:
        WatchComponentApi.ATHCdnPlayerConfig r9 = this.r;
        if (r9 == null) goto L17;
        boolean r10 = r9.getForceUse601ColorStandard();
    L18:
        WatchComponentApi.ATHCdnPlayerConfig r11 = this.r;
        if (r11 == null) goto L21;
        boolean r13 = r11.getDirectRenderToSurface();
    L22:
        tv.athena.live.player.c r14 = r4.createPlayer(r5, r6, r8, r10, r13, this.u, r12);
    L24:
        this.l = r14;
        if (r14 == null) goto L27;
        r2 = r14.i(2);
    L27:
        this.k = r2;
        return;
    L21:
        r13 = false;
        goto L22
    L17:
        r10 = false;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L23:
        r14 = null;
        goto L24
    L7:
        r3 = null;
        goto L8
    }

    public static final /* synthetic */ void a(WatchViewModel r0, ViewGroup r1) {
        r0.r(r1);
    }

    public static final /* synthetic */ WatchComponentApi.ATHCdnPlayerConfig b(WatchViewModel r0) {
        return r0.r;
    }

    public static final /* synthetic */ tv.athena.live.base.manager.a c(WatchViewModel r0) {
        return r0.c;
    }

    public static final /* synthetic */ int d(WatchViewModel r0) {
        return r0.z;
    }

    public static final /* synthetic */ int e(WatchViewModel r0) {
        return r0.y;
    }

    public static final /* synthetic */ boolean f(WatchViewModel r0) {
        return r0.v;
    }

    public static final /* synthetic */ IAthLivePlayerEngine g(WatchViewModel r0) {
        return r0.m;
    }

    public static final /* synthetic */ tv.athena.live.player.c h(WatchViewModel r0) {
        return r0.l;
    }

    public static final /* synthetic */ int i(WatchViewModel r0) {
        return r0.x;
    }

    public static final /* synthetic */ View j(WatchViewModel r0) {
        return r0.k;
    }

    public static final /* synthetic */ ThunderPlayerMultiView k(WatchViewModel r0) {
        return r0.z();
    }

    public static final /* synthetic */ ConcurrentLinkedQueue l(WatchViewModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ void m(WatchViewModel r0, boolean r1) {
        r0.B(r1);
    }

    public static final /* synthetic */ void n(WatchViewModel r0, Boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void o(WatchViewModel r0, String r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void p(WatchViewModel r0, boolean r1) {
        r0.w = r1;
    }

    public static final /* synthetic */ void q(WatchViewModel r0, int r1) {
        r0.x = r1;
    }

    private final void r(ViewGroup r6) {
        ViewParent r0 = null;
        if (r6 == null) goto L5;
        ViewParent r1 = r6.getParent();
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (r6.getVisibility() != 0) goto L10;
        boolean r2 = true;
    L11:
        tv.athena.live.utils.a.f("WatchViewModel", "checkViewVisible [ view == " + r6 + "  ;   visible = " + r2 + "   viewAttach = " + r6.isAttachedToWindow() + " ]");
        ViewParent r7 = r6.getParent();
        if ((r7 instanceof ViewGroup) == false) goto L15;
        r0 = r7;
    L15:
        r((ViewGroup) r0);
        return;
    L10:
        r2 = false;
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    private final void y() {
        tv.athena.live.base.manager.a r0 = this.c;
        if (r0 == null) goto L14;
        String r1 = r0.e();
        if (r1 == null) goto L15;
        tv.athena.live.utils.a.f("WatchViewModel", "getLiveRoomInfoV2() streamRoomId = " + r1);
        WatchComponent r2 = this.b;
        if (r2 == null) goto L16;
        tv.athena.live.base.manager.g r3 = r2.d();
        if (r3 == null) goto L17;
        RoomInfoV2Api r4 = (RoomInfoV2Api) r3.b(RoomInfoV2Api.class);
        if (r4 == null) goto L18;
        r4.getLiveRoomInfoRespV2(r1);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    private final ThunderPlayerMultiView z() {
        j r0 = this.j;
        l r1 = B[0];
        return (ThunderPlayerMultiView) r0.getValue();
    }

    @Nullable
    public final HashMap<Integer, LpfLiveroomtemplateV2.LiveInterconnectStreamInfo> A() {
        tv.athena.live.component.business.wath.a r0 = this.f;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    public final boolean C() {
        tv.athena.live.player.c r0 = this.l;
        if (r0 == null) goto L7;
        Boolean r1 = r0.isHwDecodeEnabled();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return false;
    }

    public final void D() {
    }

    public final void E(@NotNull WatchComponent r3) {
        Intrinsics.g(r3, "component");
        tv.athena.live.utils.a.f("WatchViewModel", "onCreate(" + r3 + ')');
        L(r3);
    }

    public final void F() {
        tv.athena.live.utils.a.f("WatchViewModel", "onLeave---------------- " + this + ' ' + this.l);
        RoomInfoV2Api r0 = this.e;
        if (r0 == null) goto L5;
        r0.removeRoomInfoV2Listener(this);
    L5:
        tv.athena.live.player.c r1 = this.l;
        if (r1 == null) goto L10;
        r1.leave(this.x);
        IAthLivePlayerEngine r2 = this.m;
        if (r2 == null) goto L10;
        String r3 = C;
        Intrinsics.d(r3, "UUID");
        String r4 = this.q;
        Intrinsics.d(r4, "WATCH_VIEWMODEL_UUID");
        r2.destroyPlayer(r1, r3, r4, this.u);
    L10:
        tv.athena.live.basesdk.thunderblotwrapper.a r5 = this.i;
        if (r5 == null) goto L15;
        tv.athena.live.basesdk.thunderblotwrapper.d r6 = this.d;
        if (r6 == null) goto L15;
        r6.O0(r5);
    L15:
        this.l = null;
    }

    public final void G(@NotNull WatchComponentApi.ATHPlayerMode r2) {
        Intrinsics.g(r2, "mode");
        if (r2 != WatchComponentApi.ATHPlayerMode.MULTIINSTANCE) goto L5;
        boolean r3 = true;
    L6:
        this.u = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    public final int H(@NotNull ViewGroup r4, int r5, int r6) {
        Intrinsics.g(r4, "viewGroup");
        tv.athena.live.player.c r0 = this.l;
        int r1 = -100;
        if (r0 == null) goto L8;
        Integer r2 = r0.setAudioPlaySpectrumInfo(r4, r5, r6);
        if (r2 == null) goto L7;
        r1 = r2.intValue();
    L7:
        tv.athena.live.utils.a.f("WatchViewModel", "setAudioPlaySpectrumInfo [viewGroup: " + r4 + "] [spectrumLen : " + r5 + "] [notifyIntervalMS : " + r6 + "][value : " + r1 + ']');
    L8:
        return r1;
    }

    public final int I(@NotNull ViewGroup r8, int r9, int r10, int r11, int r12) {
        Intrinsics.g(r8, "viewGroup");
        tv.athena.live.player.c r1 = this.l;
        int r0 = -100;
        if (r1 == null) goto L8;
        Integer r2 = r1.setAudioVolumeIndication(r8, r9, r10, r11, r12);
        if (r2 == null) goto L7;
        r0 = r2.intValue();
    L7:
        tv.athena.live.utils.a.f("WatchViewModel", "setAudioVolumeIndication [viewGroup: " + r8 + "] [interval : " + r9 + "] [moreThanThd : " + r10 + "] [lessThanThd : " + r11 + "] [smooth : " + r12 + "] [value : " + r0 + ']');
    L8:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.String] */
    public final void J(@NotNull ViewGroup r20, @NotNull LineStreamInfo r21, boolean r22, @NotNull tv.athena.live.player.bean.e r23, @Nullable WatchComponentApi.ATHRewriteListener r24, boolean r25, @Nullable tv.athena.live.player.a r26) {
        Intrinsics.g(r20, "viewGroup");
        Intrinsics.g(r21, "lineStreamInfo");
        Intrinsics.g(r23, "playerStatisticsInfo");
        tv.athena.live.utils.a.f("WatchViewModel", "-------------------------------------setBlitzMediaPlayer---------------------------------");
        if (r21.getServiceProvider() != 0) goto L6;
        tv.athena.live.utils.a.c("WatchViewModel", "setBlitzMediaPlayer this lineStreamInfo is thunderbolt but use blitzMediaPlayer play " + r21);
        return;
    L6:
        String r2 = r23.b();
        if (r2 != null) goto L10;
        r2 = "";
    L10:
        n.D(r2);
        tv.athena.live.utils.a.f("WatchViewModel", "setBlitzMediaPlayer streamUrls = " + r21 + ".streamUrls");
        String r3 = r21.getStreamUrls().get(0);
        tv.athena.live.utils.a.f("WatchViewModel", "setBlitzMediaPlayer url = " + r3);
        boolean r5 = r21.isSupportQuic();
        boolean r6 = BaseDataConfig.I();
        Ref$BooleanRef r7 = new Ref$BooleanRef();
        boolean r11 = true;
        if (r5 == false) goto L14;
        if (r6 == false) goto L14;
        boolean r12 = true;
    L15:
        r7.element = r12;
        tv.athena.live.utils.a.f("WatchViewModel", "setBlitzMediaPlayer joinUids = " + r21.getJoinUids() + " ,isSupportQuic = " + r5 + " ,BaseDataConfig.isQuic() = " + r6 + " ,isQuicResult = " + r7.element);
        Ref$ObjectRef r13 = new Ref$ObjectRef();
        r13.element = r3;
        if (r24 == 0) goto L19;
        WatchComponentApi.ATHRewriteResult r0 = r24.onRewriteQuicOrUrl(r5, r6, r7.element, r3);
        r7.element = r0.isQuic();
        r13.element = r0.getUrl();
        tv.athena.live.utils.a.f("WatchViewModel", "rewriteQuicListener isQuicResult = " + r7.element + " ,finalUrl=" + ((String) r13.element));
    L19:
        if (r7.element == false) goto L25;
        String r1 = (String) r13.element;
        if (r1 == null) goto L25;
        if (h.P(r1, "https", false, 2, null) == true) goto L25;
        tv.athena.live.utils.a.f("WatchViewModel", "setBlitzMediaPlayer replaceFirst url");
        r13.element = h.L((String) r13.element, "http", "https", false, 4, null);
    L25:
        IAthLivePlayerEngine r4 = this.m;
        if (r4 == null) goto L32;
        String r8 = this.q;
        Intrinsics.d(r8, "WATCH_VIEWMODEL_UUID");
        String r9 = (String) r13.element;
        boolean r10 = r7.element;
        if (r21.getMediaProtocol() == MediaProtocol.DASH) goto L31;
        r11 = false;
    L31:
        r4.startDownloadMedia(r8, r9, r10, r11);
    L32:
        this.v = false;
        new Handler(Looper.getMainLooper()).post(new c(this, r22, r20, r25, r26, r13, r7, r21, r23));
        return;
    L14:
        r12 = false;
        goto L15
    }

    public final void K(long r3) {
        tv.athena.live.utils.a.f("WatchViewModel", "setBlitzSceneId sceneId = " + r3);
        tv.athena.live.player.c r0 = this.l;
        if (r0 == null) goto L6;
        r0.setSceneId(r3);
        return;
    }

    public final void L(@NotNull WatchComponent r3) {
        Intrinsics.g(r3, "component");
        this.b = r3;
        this.c = r3.c().b();
        WatchComponent r0 = this.b;
        if (r0 == null) goto L9;
        tv.athena.live.base.manager.g r1 = r0.d();
        if (r1 == null) goto L9;
        tv.athena.live.base.manager.d r2 = r1.a();
        if (r2 == null) goto L9;
        tv.athena.live.basesdk.thunderblotwrapper.d r4 = r2.e();
    L10:
        this.d = r4;
        RoomInfoV2Api r5 = (RoomInfoV2Api) r3.d().b(RoomInfoV2Api.class);
        this.e = r5;
        if (r5 == null) goto L13;
        r5.addRoomInfoV2Listener(this);
    L13:
        this.f = new tv.athena.live.component.business.wath.a(r3);
        this.m = (IAthLivePlayerEngine) tv.athena.core.axis.a.a.a(IAthLivePlayerEngine.class);
        tv.athena.live.utils.a.f("WatchViewModel", "setComponent init all params " + this);
        return;
    L9:
        r4 = null;
        goto L10
    }

    public final void M(int r3) {
        tv.athena.live.utils.a.f("WatchViewModel", "setDashLiveMode " + r3);
        this.z = r3;
    }

    public final void N(@NotNull Function1<? super AudienceLineStreamInfoListener, Unit> r2) {
        Intrinsics.g(r2, "listener");
        y();
        this.h.j(r2);
    }

    public final void O(@NotNull Function1<? super MicInfoListener, Unit> r2) {
        Intrinsics.g(r2, "micInfoListener");
        y();
        tv.athena.live.component.business.wath.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.l(r2);
        return;
    }

    public final void P(int r5) {
        monitor-enter(this);
        this.p.clear();     // Catch: Throwable -> L9
        ConcurrentHashMap<Integer, com.yy.videoplayer.videoview.a> r0 = this.n;     // Catch: Throwable -> L9
        int r1 = 0;
    L4:
        if (r1 >= r5) goto L6;
        com.yy.videoplayer.videoview.a r2 = new com.yy.videoplayer.videoview.a();     // Catch: Throwable -> L9
        r2.a = r1;     // Catch: Throwable -> L9
        r2.b = -1;     // Catch: Throwable -> L9
        r2.c = -1;     // Catch: Throwable -> L9
        r2.d = 1;     // Catch: Throwable -> L9
        r2.e = 1;     // Catch: Throwable -> L9
        r0.put(Integer.valueOf(r1), r2);     // Catch: Throwable -> L9
        this.p.add(Integer.valueOf(r1));     // Catch: Throwable -> L9
        r1 = r1 + 1;     // Catch: Throwable -> L9
        goto L4
    L6:
        tv.athena.live.utils.a.f("WatchViewModel", "setMultiVideoViewAmount size " + r0.size());     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void Q(@NotNull Function1<? super RoomInfoV2Listener, Unit> r2) {
        Intrinsics.g(r2, "listenerBuilder");
        y();
        this.g.i(r2);
    }

    public final void R(@NotNull ViewGroup r3, @NotNull LineStreamInfo r4) {
        Intrinsics.g(r3, "viewGroup");
        Intrinsics.g(r4, "lineStreamInfo");
        tv.athena.live.utils.a.f("WatchViewModel", "setThunderPlayerView " + r4 + " , " + r3);
        S(r3, r4, null);
    }

    public final void S(@NotNull ViewGroup r9, @NotNull LineStreamInfo r10, @Nullable tv.athena.live.basesdk.thunderblotwrapper.a r11) {
        Intrinsics.g(r9, "viewGroup");
        Intrinsics.g(r10, "lineStreamInfo");
        tv.athena.live.utils.a.f("WatchViewModel", "setThunderPlayerView " + r10 + " , " + r9 + ", " + r11);
        tv.athena.live.basesdk.liveroom.b r3 = tv.athena.live.basesdk.liveroom.b.k();
        Intrinsics.d(r3, "LivePlatformSdk.getInstance()");
        ThunderPlayerView r0 = new ThunderPlayerView(r3.h());
        this.A.post(new d(this, r9, r0));
        if (r10.getServiceProvider() != 0) goto L32;
        Uri r12 = Uri.parse(r10.getStreamUrls().get(0));
        Intrinsics.d(r12, "thunderUri");
        String r4 = r12.getAuthority();
        List<String> r13 = r12.getPathSegments();
        Intrinsics.d(r13, "thunderUri.pathSegments");
        String r14 = (String) r.h0(r13);
        tv.athena.live.utils.a.f("WatchViewModel", "setThunderPlayerView [streamRoomId : " + r4 + " ] , [streamUid : " + r14 + " ]");
        ThunderVideoCanvas r5 = new ThunderVideoCanvas(r0, 2, r14);
        this.i = r11;
        if (r11 == null) goto L9;
        tv.athena.live.utils.a.f("WatchViewModel", "setThunderPlayerView setAbsThunderListener " + r11);
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.d;
        if (r1 == null) goto L9;
        r1.A(r11);
    L9:
        tv.athena.live.base.manager.a r15 = this.c;
        if (r15 == null) goto L12;
        String r16 = r15.e();
    L13:
        tv.athena.live.utils.a.f("WatchViewModel", "setThunderPlayerView [streamRoomId : " + r4 + "] - [currentStreamRoomId : " + r16 + ']');
        if (Intrinsics.c(r4, r16) == false) goto L21;
        tv.athena.live.utils.a.f("WatchViewModel", "setThunderPlayerView stopRemoteVideoAndAudio [" + r14 + ']');
        tv.athena.live.basesdk.thunderblotwrapper.d r17 = this.d;
        if (r17 == null) goto L18;
        Intrinsics.d(r14, "streamUid");
        r17.J0(r14, false);
    L18:
        tv.athena.live.basesdk.thunderblotwrapper.d r18 = this.d;
        if (r18 == null) goto L26;
        Intrinsics.d(r14, "streamUid");
        r18.K0(r14, false);
    L26:
        tv.athena.live.basesdk.thunderblotwrapper.d r19 = this.d;
        if (r19 == null) goto L29;
        r19.n0(r5);
    L29:
        tv.athena.live.basesdk.thunderblotwrapper.d r110 = this.d;
        if (r110 == null) goto L34;
        Intrinsics.d(r14, "streamUid");
        r110.l0(r14, 2);
        return;
    L34:
        return;
    L21:
        tv.athena.live.utils.a.f("WatchViewModel", "setThunderPlayerView addSubscribe " + r4 + ", " + r14);
        if (r4 == null) goto L26;
        tv.athena.live.basesdk.thunderblotwrapper.d r111 = this.d;
        if (r111 == null) goto L26;
        Intrinsics.d(r14, "streamUid");
        r111.c(r4, r14);
        goto L26
    L12:
        r16 = null;
        goto L13
    L32:
        tv.athena.live.utils.a.c("WatchViewModel", "setThunderPlayerView this lineStreamInfo is not thunderbolt but use thunderbolt play " + r10);
    }

    public final void T(@NotNull String r5, @NotNull String r6, int r7) {
        Intrinsics.g(r5, "sid");
        Intrinsics.g(r6, "remoteUid");
        monitor-enter(this);
        tv.athena.live.utils.a.f("WatchViewModel", "startMultiRemotePreview sid: " + r5 + ", remoteUid: " + r6 + ", renderMode : " + r7 + "view=" + z());     // Catch: Throwable -> L28
        if (this.o.containsKey(r6) == false) goto L24;
        Integer r0 = this.o.get(r6);     // Catch: Throwable -> L28
        if (r0 == null) goto L26;
        r0.intValue();     // Catch: Throwable -> L28
        tv.athena.live.utils.a.f("WatchViewModel", "startMultiRemotePreview viewIndex : " + r0);     // Catch: Throwable -> L28
        ThunderVideoCanvas r1 = new ThunderVideoCanvas(z(), r7, r6, r0.intValue());     // Catch: Throwable -> L28
        tv.athena.live.basesdk.thunderblotwrapper.d r8 = this.d;     // Catch: Throwable -> L28
        Integer r2 = null;
        if (r8 == null) goto L11;
        Integer r9 = r8.n0(r1);     // Catch: Throwable -> L28
    L12:
        tv.athena.live.basesdk.thunderblotwrapper.d r3 = this.d;     // Catch: Throwable -> L28
        if (r3 == null) goto L15;
        Integer r4 = r3.l0(r6, 2);     // Catch: Throwable -> L28
    L16:
        tv.athena.live.basesdk.thunderblotwrapper.d r10 = this.d;     // Catch: Throwable -> L28
        if (r10 == null) goto L19;
        r10.K0(r6, false);     // Catch: Throwable -> L28
    L19:
        tv.athena.live.basesdk.thunderblotwrapper.d r11 = this.d;     // Catch: Throwable -> L28
        if (r11 == null) goto L22;
        r2 = r11.c(r5, r6);     // Catch: Throwable -> L28
    L22:
        tv.athena.live.utils.a.f("WatchViewModel", "startMultiRemotePreview  " + r9 + ", " + r4 + ' ' + r2);     // Catch: Throwable -> L28
    L23:
        Unit r12 = Unit.a;     // Catch: Throwable -> L28
        goto L26
    L15:
        r4 = null;
        goto L16
    L11:
        r9 = null;
    L26:
        monitor-exit(this);
        return;
    L24:
        tv.athena.live.utils.a.c("WatchViewModel", "startMultiRemotePreview  mCacheVideoPositionUids not have this uid " + r6);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    }

    public final void U(@NotNull LineStreamInfo r14, @Nullable WatchComponentApi.ATHRewriteListener r15) {
        Intrinsics.g(r14, "lineStreamInfo");
        tv.athena.live.utils.a.f("WatchViewModel", "-----------------------------------------startPreload-----------------------------------");
        if (r14.getServiceProvider() != 0) goto L6;
        tv.athena.live.utils.a.c("WatchViewModel", "startPreload this lineStreamInfo is thunderbolt but use blitzMediaPlayer play " + r14);
        return;
    L6:
        tv.athena.live.utils.a.f("WatchViewModel", "startPreload streamUrls = " + r14 + ".streamUrls");
        boolean r2 = false;
        String r1 = r14.getStreamUrls().get(0);
        tv.athena.live.utils.a.f("WatchViewModel", "startPreload url = " + r1);
        boolean r3 = r14.isSupportQuic();
        boolean r4 = BaseDataConfig.I();
        if (r3 == false) goto L10;
        if (r4 == false) goto L10;
        boolean r6 = true;
    L11:
        tv.athena.live.utils.a.f("WatchViewModel", "startPreload joinUids = " + r14.getJoinUids() + " ,isSupportQuic = " + r3 + " ,BaseDataConfig.isQuic() = " + r4 + " ,isQuicResult = " + r6);
        if (r15 == null) goto L14;
        WatchComponentApi.ATHRewriteResult r16 = r15.onRewriteQuicOrUrl(r3, r4, r6, r1);
        r6 = r16.isQuic();
        r1 = r16.getUrl();
        tv.athena.live.utils.a.f("WatchViewModel", "rewriteQuicListener isQuicResult = " + r6 + " ,finalUrl=" + r1);
    L14:
        String r7 = r1;
        if (r6 == false) goto L20;
        if (r7 == null) goto L20;
        if (h.P(r7, "https", false, 2, null) == true) goto L20;
        tv.athena.live.utils.a.f("WatchViewModel", "startPreload replaceFirst url");
        r7 = h.L(r7, "http", "https", false, 4, null);
    L20:
        IAthLivePlayerEngine r17 = this.m;
        if (r17 == null) goto L27;
        String r0 = this.q;
        Intrinsics.d(r0, "WATCH_VIEWMODEL_UUID");
        if (r14.getMediaProtocol() != MediaProtocol.DASH) goto L25;
        r2 = true;
    L25:
        r17.startDownloadMedia(r0, r7, r6, r2);
        return;
    L27:
        return;
    L10:
        r6 = false;
        goto L11
    }

    public final void V(@NotNull ViewGroup r9, @NotNull WatchComponentApi.CdnStopType r10) {
        Intrinsics.g(r9, "viewGroup");
        Intrinsics.g(r10, "type");
        monitor-enter(this);
        this.v = true;     // Catch: Throwable -> L30
        tv.athena.live.player.c r1 = this.l;     // Catch: Throwable -> L30
        if (r1 == null) goto L27;
        tv.athena.live.utils.a.f("WatchViewModel", "stopBlitzMediaPlayer this [viewGroup : " + r9 + " ],[type : " + r10 + ']');     // Catch: Throwable -> L30
        View r3 = this.k;     // Catch: Throwable -> L30
        if (r3 == null) goto L10;
        ViewParent r4 = r3.getParent();     // Catch: Throwable -> L30
    L11:
        tv.athena.live.utils.a.f("WatchViewModel", "stopBlitzMediaPlayer [blitzPlayerViewParent : " + r4 + ']');     // Catch: Throwable -> L30
        if (this.w == true) goto L14;
    L17:
        n.y();     // Catch: Throwable -> L30
        if (Intrinsics.c(r4, r9) == false) goto L20;
        this.A.post(new e(r1, this, r9, r10));     // Catch: Throwable -> L30
    L20:
        IAthLivePlayerEngine r11 = this.m;     // Catch: Throwable -> L30
        if (r11 == null) goto L27;
        String r12 = this.q;     // Catch: Throwable -> L30
        Intrinsics.d(r12, "WATCH_VIEWMODEL_UUID");     // Catch: Throwable -> L30
        String r0 = this.s;     // Catch: Throwable -> L30
        if (r0 != null) goto L26;
        r0 = "";
    L26:
        r11.stopDownloadMedia(r12, r0);     // Catch: Throwable -> L30
        goto L27
    L14:
        if (r10 != WatchComponentApi.CdnStopType.CANNEL) goto L16;
        n.K(this.x);     // Catch: Throwable -> L30
        r1.updateCannelType(this.x, true);     // Catch: Throwable -> L30
        goto L17
    L16:
        n.J(this.x);     // Catch: Throwable -> L30
        r1.updateCannelType(this.x, false);     // Catch: Throwable -> L30
        goto L17
    L10:
        r4 = null;
    L27:
        this.w = false;     // Catch: Throwable -> L30
        Unit r13 = Unit.a;     // Catch: Throwable -> L30
        monitor-exit(this);
        return;
    L30:
        th = move-exception;
        throw th;
    }

    public final void W(@NotNull String r5, @NotNull String r6) {
        Intrinsics.g(r5, "sid");
        Intrinsics.g(r6, "remoteUid");
        monitor-enter(this);
        tv.athena.live.utils.a.f("WatchViewModel", "stopMultiRemotePreview sid: " + r5 + ", remoteUid: " + r6);     // Catch: Throwable -> L20
        if (this.o.containsKey(r6) == true) goto L7;
        tv.athena.live.utils.a.f("WatchViewModel", "stopMultiRemotePreview mCacheVideoPositionUids has not this " + r6);     // Catch: Throwable -> L20
    L10:
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.d;     // Catch: Throwable -> L20
        Integer r1 = null;
        if (r0 == null) goto L13;
        Integer r2 = r0.K0(r6, true);     // Catch: Throwable -> L20
    L14:
        tv.athena.live.basesdk.thunderblotwrapper.d r3 = this.d;     // Catch: Throwable -> L20
        if (r3 == null) goto L17;
        r1 = r3.H(r5, r6);     // Catch: Throwable -> L20
    L17:
        tv.athena.live.utils.a.f("WatchViewModel", "stopRemotePreview [value : " + r2 + " ] [value2 : " + r1 + ']');     // Catch: Throwable -> L20
        Unit r7 = Unit.a;     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L13:
        r2 = null;
        goto L14
    L7:
        Integer r4 = this.o.get(r6);     // Catch: Throwable -> L20
        if (r4 == null) goto L10;
        r4.intValue();     // Catch: Throwable -> L20
        this.o.remove(r6);     // Catch: Throwable -> L20
        this.p.add(r4);     // Catch: Throwable -> L20
        tv.athena.live.utils.a.f("WatchViewModel", "stopMultiRemotePreview mDistributionPositions add " + r4);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    public final void X() {
        tv.athena.live.utils.a.f("WatchViewModel", "stopPreload WATCH_VIEWMODEL_UUID = " + this.q);
        IAthLivePlayerEngine r0 = this.m;
        if (r0 == null) goto L10;
        String r1 = this.q;
        Intrinsics.d(r1, "WATCH_VIEWMODEL_UUID");
        String r2 = this.s;
        if (r2 != null) goto L8;
        r2 = "";
    L8:
        r0.stopDownloadMedia(r1, r2);
        return;
    }

    public final void Y(@NotNull ViewGroup r6, @NotNull LineStreamInfo r7, @NotNull tv.athena.live.basesdk.thunderblotwrapper.a r8) {
        Intrinsics.g(r6, "viewGroup");
        Intrinsics.g(r7, "lineStreamInfo");
        Intrinsics.g(r8, "listener");
        tv.athena.live.utils.a.f("WatchViewModel", "stopThunderPlayerView [viewGroup : " + r6 + "] [lineStreamInfo : " + r7 + "] [listener: " + r8 + ']');
        if (r7.getServiceProvider() != 0) goto L19;
        this.A.post(new f(r6));
        Uri r9 = Uri.parse(r7.getStreamUrls().get(0));
        Intrinsics.d(r9, "thunderUri");
        String r10 = r9.getAuthority();
        List<String> r11 = r9.getPathSegments();
        Intrinsics.d(r11, "thunderUri.pathSegments");
        String r12 = (String) r.h0(r11);
        tv.athena.live.base.manager.a r0 = this.c;
        if (r0 == null) goto L7;
        String r1 = r0.e();
    L8:
        tv.athena.live.utils.a.f("WatchViewModel", "stopThunderPlayerView [streamUid: " + r12 + "] - [streamRoomId : " + r10 + "] - [currentStreamRoomId : " + r1 + ']');
        if (Intrinsics.c(r10, r1) == false) goto L13;
        tv.athena.live.utils.a.f("WatchViewModel", "stopThunderPlayerView stopRemoteVideo [" + r12 + ']');
        tv.athena.live.basesdk.thunderblotwrapper.d r13 = this.d;
        if (r13 == null) goto L20;
        Intrinsics.d(r12, "streamUid");
        r13.K0(r12, true);
        return;
    L20:
        return;
    L13:
        tv.athena.live.utils.a.f("WatchViewModel", "stopThunderPlayerView removeSubscribe " + r10 + ", " + r12);
        if (r10 == null) goto L22;
        tv.athena.live.basesdk.thunderblotwrapper.d r14 = this.d;
        if (r14 == null) goto L23;
        Intrinsics.d(r12, "streamUid");
        r14.H(r10, r12);
        return;
    L23:
        return;
    L22:
        return;
    L7:
        r1 = null;
        goto L8
    }

    public final void Z(int r3) {
        tv.athena.live.utils.a.f("WatchViewModel", "switchDefinition " + r3);
        this.y = r3;
        tv.athena.live.player.c r0 = this.l;
        if (r0 == null) goto L6;
        r0.switchDefinition(r3);
        return;
    }

    public final void a0(@NotNull WatchComponentApi.ATHCdnPlayerConfig r3) {
        Intrinsics.g(r3, "config");
        tv.athena.live.utils.a.f("WatchViewModel", "updateATHCdnPlayerConfig config = " + r3);
        this.r = r3;
        if (r3 == null) goto L14;
        tv.athena.live.player.c r0 = this.l;
        if (r0 == null) goto L7;
        r0.f(r3.getVolume());
    L7:
        tv.athena.live.player.c r1 = this.l;
        if (r1 == null) goto L10;
        r1.setAvSyncStrategy(r3.getAvSyncStrategy());
    L10:
        tv.athena.live.player.c r2 = this.l;
        if (r2 == null) goto L15;
        r2.setAvAlignEnable(r3.getAvalignEnable());
        return;
    L15:
        return;
    }

    public final void b0(@NotNull ArrayList<VideoPositionWrapper> r9, @Nullable VideoPositionWrapper r10, @Nullable Bitmap r11, @Nullable ViewGroup r12) {
        Intrinsics.g(r9, "videoPositionWrappers");
        monitor-enter(this);
        tv.athena.live.utils.a.f("WatchViewModel", "updateMultiVideoViewLayoutParam videoSize=" + r9.size());     // Catch: Throwable -> L46
        this.A.post(new g(this, r9, r12, r11, r10));     // Catch: Throwable -> L46
        ThunderMultiVideoViewParam r13 = new ThunderMultiVideoViewParam();     // Catch: Throwable -> L46
        r13.mBgBitmap = r11;     // Catch: Throwable -> L46
        com.yy.videoplayer.videoview.a r14 = new com.yy.videoplayer.videoview.a();     // Catch: Throwable -> L46
        r13.mBgPosition = r14;     // Catch: Throwable -> L46
        if (r10 == null) goto L7;
        r14.a = r10.getPosition();     // Catch: Throwable -> L46
        r13.mBgPosition.b = r10.getX();     // Catch: Throwable -> L46
        r13.mBgPosition.c = r10.getY();     // Catch: Throwable -> L46
        r13.mBgPosition.d = r10.getWidth();     // Catch: Throwable -> L46
        r13.mBgPosition.e = r10.getHeight();     // Catch: Throwable -> L46
        tv.athena.live.utils.a.f("WatchViewModel", " bgPositionWrapper x = " + r10.getX() + " y = " + r10.getY() + " w = " + r10.getWidth() + " h = " + r10.getHeight() + ']');     // Catch: Throwable -> L46
    L7:
        Set<Integer> r15 = this.n.keySet();     // Catch: Throwable -> L46
        Intrinsics.d(r15, "mVideoPositions.keys");     // Catch: Throwable -> L46
        Iterator<T> r16 = r15.iterator();     // Catch: Throwable -> L46
    L9:
        if (r16.hasNext() == false) goto L20;
        com.yy.videoplayer.videoview.a r17 = this.n.get((Integer) r16.next());     // Catch: Throwable -> L46
        if (r17 == null) goto L13;
        r17.b = -1;     // Catch: Throwable -> L46
    L13:
        if (r17 == null) goto L16;
        r17.c = -1;     // Catch: Throwable -> L46
    L16:
        if (r17 == null) goto L18;
        r17.d = 0;     // Catch: Throwable -> L46
    L18:
        if (r17 == null) goto L9;
        r17.e = 0;     // Catch: Throwable -> L46
        goto L9
    L20:
        Iterator<T> r18 = r9.iterator();     // Catch: Throwable -> L46
    L22:
        if (r18.hasNext() == false) goto L34;
        VideoPositionWrapper r19 = (VideoPositionWrapper) r18.next();     // Catch: Throwable -> L46
        tv.athena.live.utils.a.f("WatchViewModel", "updateMultiVideoViewLayoutParam videoPositionWrappers [uid : " + r19.getUid() + " ; x:  " + r19.getX() + " ; y: " + r19.getY() + " ; width : " + r19.getWidth() + " ; height : " + r19.getHeight() + " ]");     // Catch: Throwable -> L46
        com.yy.videoplayer.videoview.a r110 = new com.yy.videoplayer.videoview.a();     // Catch: Throwable -> L46
        if (this.o.containsKey(r19.getUid()) == true) goto L25;
        if (this.p.size() > 0) goto L32;
        tv.athena.live.utils.a.f("WatchViewModel", "updateMultiVideoViewLayoutParam mDistributionPositions have not value");     // Catch: Throwable -> L46
        goto L22
    L32:
        Integer r2 = this.p.removeFirst();     // Catch: Throwable -> L46
        Intrinsics.d(r2, "videoIndex");     // Catch: Throwable -> L46
        r110.a = r2.intValue();     // Catch: Throwable -> L46
        r110.b = r19.getX();     // Catch: Throwable -> L46
        r110.c = r19.getY();     // Catch: Throwable -> L46
        r110.d = r19.getWidth();     // Catch: Throwable -> L46
        r110.e = r19.getHeight();     // Catch: Throwable -> L46
        this.o.put(r19.getUid(), r2);     // Catch: Throwable -> L46
        this.n.put(r2, r110);     // Catch: Throwable -> L46
        String r111 = "WatchViewModel";
        String r112 = "updateMultiVideoViewLayoutParam disPatch [uid: " + r19.getUid() + " - videoIndex : " + r2 + ']';     // Catch: Throwable -> L46
    L29:
        tv.athena.live.utils.a.f(r111, r112);     // Catch: Throwable -> L46
        goto L22
    L25:
        Integer r3 = this.o.get(r19.getUid());     // Catch: Throwable -> L46
        if (r3 != null) goto L28;
        Intrinsics.r();     // Catch: Throwable -> L46
    L28:
        Intrinsics.d(r3, "mCacheVideoPositionUids[it.uid]!!");     // Catch: Throwable -> L46
        int r4 = r3.intValue();     // Catch: Throwable -> L46
        r110.a = r4;     // Catch: Throwable -> L46
        r110.b = r19.getX();     // Catch: Throwable -> L46
        r110.c = r19.getY();     // Catch: Throwable -> L46
        r110.d = r19.getWidth();     // Catch: Throwable -> L46
        r110.e = r19.getHeight();     // Catch: Throwable -> L46
        this.n.put(Integer.valueOf(r4), r110);     // Catch: Throwable -> L46
        r111 = "WatchViewModel";
        r112 = "updateMultiVideoViewLayoutParam match [uid : " + r19.getUid() + " - videoIndex : " + r4 + ']';     // Catch: Throwable -> L46
        goto L29
    L34:
        ArrayList<com.yy.videoplayer.videoview.a> r20 = new ArrayList();     // Catch: Throwable -> L46
        Set<Integer> r113 = this.n.keySet();     // Catch: Throwable -> L46
        Intrinsics.d(r113, "mVideoPositions.keys");     // Catch: Throwable -> L46
        Iterator<T> r114 = r113.iterator();     // Catch: Throwable -> L46
    L36:
        if (r114.hasNext() == false) goto L41;
        Integer r115 = (Integer) r114.next();     // Catch: Throwable -> L46
        com.yy.videoplayer.videoview.a r0 = this.n.get(r115);     // Catch: Throwable -> L46
        if (r0 != null) goto L40;
        Intrinsics.r();     // Catch: Throwable -> L46
    L40:
        Intrinsics.d(r0, "mVideoPositions[it]!!");     // Catch: Throwable -> L46
        com.yy.videoplayer.videoview.a r1 = r0;     // Catch: Throwable -> L46
        tv.athena.live.utils.a.f("WatchViewModel", "updateMultiVideoViewLayoutParam videoPosition [index: " + r1.a + " ;videoIndex : " + r115 + " ;x : " + r1.b + " ;y : " + r1.c + " width : " + r1.d + " ;height : " + r1.e + " ;");     // Catch: Throwable -> L46
        r20.add(r1);     // Catch: Throwable -> L46
        goto L36
    L41:
        r13.mVideoPositions = r20;     // Catch: Throwable -> L46
        r13.mView = z();     // Catch: Throwable -> L46
        r13.mViewId = z().hashCode();     // Catch: Throwable -> L46
        tv.athena.live.basesdk.thunderblotwrapper.d r21 = this.d;     // Catch: Throwable -> L46
        if (r21 == null) goto L44;
        r21.h0(r13);     // Catch: Throwable -> L46
        Unit r22 = Unit.a;     // Catch: Throwable -> L46
    L44:
        monitor-exit(this);
        return;
    L46:
        th = move-exception;
        throw th;
    }

    @Override // tv.athena.live.api.roominfov2.RoomInfoV2Api.RoomInfoV2Listener
    public void onRoomInfoV2Change(@NotNull LpfLiveroomtemplateV2.LiveRoomInfoV2 r5) {
        Intrinsics.g(r5, "roomInfoV2");
        tv.athena.live.utils.a.f("WatchViewModel", "onRoomInfoV2Change");
        this.g.a(r5);
        tv.athena.live.component.business.wath.a r0 = this.f;
        if (r0 == null) goto L5;
        tv.athena.live.component.business.wath.a.h(r0, r5, false, 2, null);
    L5:
        this.h.g(r5);
    }

    public final void s() {
        monitor-enter(this);
        tv.athena.live.utils.a.f("WatchViewModel", "destroy " + this);     // Catch: Throwable -> L33
        Iterator<WeakReference<ViewGroup>> r0 = this.a.iterator();     // Catch: Throwable -> L33
    L5:
        if (r0.hasNext() == false) goto L7;
        this.A.post(new b(r0.next().get()));     // Catch: Throwable -> L33
        goto L5
    L7:
        RoomInfoV2Api r1 = this.e;     // Catch: Throwable -> L33
        if (r1 == null) goto L10;
        r1.removeRoomInfoV2Listener(this);     // Catch: Throwable -> L33
    L10:
        this.a.clear();     // Catch: Throwable -> L33
        tv.athena.live.component.business.wath.a r2 = this.f;     // Catch: Throwable -> L33
        if (r2 == null) goto L13;
        r2.k();     // Catch: Throwable -> L33
    L13:
        this.g.h();     // Catch: Throwable -> L33
        this.h.i();     // Catch: Throwable -> L33
        tv.athena.live.player.c r3 = this.l;     // Catch: Throwable -> L33
        if (r3 == null) goto L18;
        r3.leave(this.x);     // Catch: Throwable -> L33
        IAthLivePlayerEngine r4 = this.m;     // Catch: Throwable -> L33
        if (r4 == null) goto L18;
        String r5 = C;     // Catch: Throwable -> L33
        Intrinsics.d(r5, "UUID");     // Catch: Throwable -> L33
        String r6 = this.q;     // Catch: Throwable -> L33
        Intrinsics.d(r6, "WATCH_VIEWMODEL_UUID");     // Catch: Throwable -> L33
        r4.destroyPlayer(r3, r5, r6, this.u);     // Catch: Throwable -> L33
    L18:
        tv.athena.live.basesdk.thunderblotwrapper.a r7 = this.i;     // Catch: Throwable -> L33
        if (r7 == null) goto L23;
        tv.athena.live.basesdk.thunderblotwrapper.d r8 = this.d;     // Catch: Throwable -> L33
        if (r8 == null) goto L23;
        r8.O0(r7);     // Catch: Throwable -> L33
    L23:
        IAthLivePlayerEngine r9 = this.m;     // Catch: Throwable -> L33
        if (r9 == null) goto L30;
        String r10 = this.q;     // Catch: Throwable -> L33
        Intrinsics.d(r10, "WATCH_VIEWMODEL_UUID");     // Catch: Throwable -> L33
        String r11 = this.s;     // Catch: Throwable -> L33
        if (r11 != null) goto L29;
        r11 = "";
    L29:
        r9.stopDownloadMedia(r10, r11);     // Catch: Throwable -> L33
    L30:
        this.o.clear();     // Catch: Throwable -> L33
        this.n.clear();     // Catch: Throwable -> L33
        this.l = null;     // Catch: Throwable -> L33
        Unit r12 = Unit.a;     // Catch: Throwable -> L33
        monitor-exit(this);
        return;
    L33:
        th = move-exception;
        throw th;
    }

    public final int t(@NotNull ViewGroup r4, boolean r5) {
        Intrinsics.g(r4, "viewGroup");
        tv.athena.live.player.c r0 = this.l;
        int r1 = -100;
        if (r0 == null) goto L8;
        Integer r2 = r0.enableAudioDataIndication(r4, r5);
        if (r2 == null) goto L7;
        r1 = r2.intValue();
    L7:
        tv.athena.live.utils.a.f("WatchViewModel", "enableAudioDataIndication [viewGroup: " + r4 + "] [enablePlay : " + r5 + "] [value : " + r1 + ']');
    L8:
        return r1;
    }

    public final int u(@NotNull ViewGroup r4, boolean r5) {
        Intrinsics.g(r4, "viewGroup");
        tv.athena.live.player.c r0 = this.l;
        int r1 = -100;
        if (r0 == null) goto L8;
        Integer r2 = r0.enableAudioPlaySpectrum(r4, r5);
        if (r2 == null) goto L7;
        r1 = r2.intValue();
    L7:
        tv.athena.live.utils.a.f("WatchViewModel", "enableAudioPlaySpectrum [viewGroup: " + r4 + "] [enable : " + r5 + "] [value : " + r1 + ']');
    L8:
        return r1;
    }

    public final int v(@NotNull ViewGroup r4, boolean r5, int r6, int r7) {
        Intrinsics.g(r4, "viewGroup");
        tv.athena.live.player.c r0 = this.l;
        int r1 = -100;
        if (r0 == null) goto L8;
        Integer r2 = r0.enableRenderPcmDataCallBack(r4, r5, r6, r7);
        if (r2 == null) goto L7;
        r1 = r2.intValue();
    L7:
        tv.athena.live.utils.a.f("WatchViewModel", "enableRenderPcmDataCallBack [viewGroup: " + r4 + "] [enable : " + r5 + "] [sampleRate: " + r6 + "] [channel : " + r7 + "] [value : " + r1 + ']');
    L8:
        return r1;
    }

    @Nullable
    public final AudienceCDNStatus w() {
        AudienceLineStreamHandle r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.b();
    }

    @Nullable
    public final List<LineStreamInfo> x() {
        return this.h.c();
    }
}
