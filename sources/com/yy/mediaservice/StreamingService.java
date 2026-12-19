package com.yy.mediaservice;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.u6;
import com.yy.base.utils.ToastUtils;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.mediaservice.rtc.bean.PreviewMode;
import com.yy.mediaservice.rtc.bean.PreviewQuality;
import com.yy.mediaservice.rtccomponent.TbVideoComponent;
import com.yy.yylite.commonbase.crash.CrashSdk;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.broadcast.ILivePublishQualityListener;
import tv.athena.live.api.broadcast.bean.LivePublishQuality;
import tv.athena.live.api.broadcast.bean.LivePublishQualityV2;

/* JADX INFO: loaded from: classes10.dex */
public final class StreamingService implements d0, com.yy.framework.core.t {

    @NotNull
    public static final a n = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final String c;

    @NotNull
    private final CopyOnWriteArraySet<e0> d;

    @NotNull
    private final CopyOnWriteArraySet<com.yy.hiyo.voice.base.channelvoice.e> f;

    @NotNull
    private final CopyOnWriteArraySet<Runnable> g;
    private volatile int h;

    @NotNull
    private PreviewQuality i;

    @NotNull
    private PreviewMode j;

    @Nullable
    private Bitmap k;

    @Nullable
    private com.yy.mediaservice.room.b l;

    @NotNull
    private final c m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PreviewQuality.values().length];
            r0[PreviewQuality.KTV.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L19:
            r0[PreviewQuality.LOW.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L27:
            r0[PreviewQuality.NORMAL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L21:
            r0[PreviewQuality.HIGH.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[PreviewQuality.EXTRA_HIGH.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L17:
            r0[PreviewQuality.EXTREMELY_LOW.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L9:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c implements ILivePublishQualityListener {
        final /* synthetic */ StreamingService a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[LivePublishQuality.CatTonLeval.values().length];
                r0[LivePublishQuality.CatTonLeval.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
            L19:
                r0[LivePublishQuality.CatTonLeval.WEAK.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
            L27:
                r0[LivePublishQuality.CatTonLeval.NORMAL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
            L21:
                r0[LivePublishQuality.CatTonLeval.MEDIUM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
            L23:
                r0[LivePublishQuality.CatTonLeval.HIGH.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
            L17:
                r0[LivePublishQuality.CatTonLeval.DUMP.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
            L9:
                a = r0;
            }
        }

        c(StreamingService r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.api.broadcast.ILivePublishQualityListener
        public void notifyLivePublishQuality(@NotNull LivePublishQuality r10) {
            Intrinsics.checkNotNullParameter(r10, "livePublishQuality");
            char r1 = 0;
            com.yy.base.logger.m.l("StreamingService", "notifyLivePublishQuality " + r10, new Object[0]);
            if (com.yy.voice.yyvoicemanager.yyvoicesdk.b.a.a() == false) goto L5;
            return;
        L5:
            switch(a.a[r10.getCatTonLeval().ordinal()]) {
                case 1: goto L12;
                case 2: goto L11;
                case 3: goto L10;
                case 4: goto L9;
                case 5: goto L8;
                case 6: goto L7;
                default: goto L12;
            };
        L7:
            r1 = 5;
            goto L12
        L8:
            r1 = 4;
            goto L12
        L9:
            r1 = 3;
            goto L12
        L10:
            r1 = 2;
            goto L12
        L11:
            r1 = 1;
        L12:
            if (r1 == 0) goto L27;
            Iterator r0 = StreamingService.h(this.a).iterator();
        L15:
            if (r0.hasNext() == false) goto L28;
            com.yy.hiyo.voice.base.channelvoice.e r6 = (com.yy.hiyo.voice.base.channelvoice.e) r0.next();
            String r7 = r10.getUid();
            if (r1 == 4) goto L21;
            if (r1 == 5) goto L21;
            int r8 = 1;
        L22:
            r6.B4(r7, r8);
        L21:
            r8 = 2;
            goto L22
        L28:
            return;
        }

        @Override // tv.athena.live.api.broadcast.ILivePublishQualityListener
        public void notifyLivePublishQualityV2(@NotNull LivePublishQualityV2 r11) {
            Intrinsics.checkNotNullParameter(r11, "livePublishQuality");
            boolean r0 = false;
            com.yy.base.logger.m.l("StreamingService", "notifyLivePublishQualityV2", new Object[0]);
            if (com.yy.voice.yyvoicemanager.yyvoicesdk.b.a.a() == false) goto L17;
            float r1 = r11.getEncodedBitrate() / r11.getConfigBitRate();
            if (r1 >= 0.0f) goto L7;
            r1 = 0.0f;
        L7:
            com.yy.base.logger.m.l("StreamingService", "机器卡顿: " + r11.getRobotQuality().getConclusion() + " reason:" + r11.getRobotQuality().getReason() + " networkQuality:" + r11.getNetworkQuality() + " 配置码率:" + r11.getConfigBitRate() + " 实际码率:" + r11.getEncodedBitrate() + " rate:" + r1, new Object[0]);
            if (com.yy.base.g.f == false) goto L11;
            ToastUtils.q(com.yy.base.g.b, "机器卡顿: " + r11.getRobotQuality().getConclusion() + " \" +\n                    \"reason:" + r11.getRobotQuality().getReason() + " networkQuality:" + r11.getNetworkQuality() + " 配置码率:" + r11.getConfigBitRate() + " 实际码率:" + r11.getEncodedBitrate() + " rate:" + r1, 0);
        L11:
            if (r11.getRobotQuality().getConclusion() != 1) goto L13;
            r0 = true;
        L13:
            Iterator r2 = StreamingService.h(this.a).iterator();
        L15:
            if (r2.hasNext() == false) goto L19;
            ((com.yy.hiyo.voice.base.channelvoice.e) r2.next()).F4(r0, r11.getNetworkQuality(), r1);
            goto L15
        L19:
            return;
        }
    }

    public static final class d implements com.yy.mediaservice.room.b {
        final /* synthetic */ StreamingService a;
        final /* synthetic */ com.yy.mediaservice.room.a b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ com.yy.mediaservice.rtc.bean.b d;

        d(StreamingService r1, com.yy.mediaservice.room.a r2, ViewGroup r3, com.yy.mediaservice.rtc.bean.b r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.mediaservice.room.b
        public void M7(@NotNull com.yy.mediaservice.room.a r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "room");
            if (r4 != com.yy.mediaservice.room.a.a8.d()) goto L8;
            StreamingService.A(this.a, this.b, this.c, this.d);
            com.yy.mediaservice.room.b r5 = StreamingService.t(this.a);
            if (r5 == null) goto L9;
            this.b.e0(r5);
            return;
        L9:
            return;
        }
    }

    static {
        n = new a(null);
    }

    public StreamingService() {
        this.a = kotlin.k.b(StreamingService$mPreviewRtcComponent$2.INSTANCE);
        this.b = kotlin.k.b(StreamingService$mMaskService$2.INSTANCE);
        this.c = "-1";
        this.d = new CopyOnWriteArraySet();
        this.f = new CopyOnWriteArraySet();
        this.g = new CopyOnWriteArraySet();
        this.i = PreviewQuality.HIGH;
        this.j = PreviewMode.NORMAL;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.o, this);
        this.m = new c(this);
    }

    public static final /* synthetic */ void A(StreamingService r0, com.yy.mediaservice.room.a r1, ViewGroup r2, com.yy.mediaservice.rtc.bean.b r3) {
        r0.K(r1, r2, r3);
    }

    public static final /* synthetic */ void C(StreamingService r0, com.yy.mediaservice.rtc.bean.b r1) {
        r0.N(r1);
    }

    private final void D(final Function0<Unit> r2) {
        com.yy.voice.yyvoicemanager.b.c(new y0(r2));
    }

    private static final void E(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final com.yy.voice.yyvoicemanager.maskservice.d H() {
        return (com.yy.voice.yyvoicemanager.maskservice.d) this.b.getValue();
    }

    private final z J() {
        return (z) this.a.getValue();
    }

    private final void K(final com.yy.mediaservice.room.a r2, final ViewGroup r3, final com.yy.mediaservice.rtc.bean.b r4) {
        D(new StreamingService$startStreamingInner$1(r2, r4, this, r3));
    }

    private final void N(com.yy.mediaservice.rtc.bean.b r6) {
        if (r6.l() != PreviewMode.MULTI_CONNECT) goto L5;
        return;
    L5:
        if (r6.l() == PreviewMode.CONNECT) goto L34;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "live_info");
        r0.f("ifield", com.yy.base.utils.w0.i());
        r0.f("ifieldtwo", com.yy.base.utils.w0.f());
        r0.f("ifieldthree", r6.j());
        PreviewQuality r7 = r6.n();
        int r1 = 2;
        switch(b.a[r7.ordinal()]) {
            case 1: goto L16;
            case 2: goto L31;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            default: goto L10;
        };
    L11:
        r1 = 1;
        goto L31
    L12:
        r1 = 5;
        goto L31
    L13:
        r1 = 4;
        goto L31
    L14:
        r1 = 3;
    L31:
        r0.f("ifieldfour", r1);
        com.yy.yylite.commonbase.hiido.i.M(r0);
        return;
    L10:
        throw new NoWhenBranchMatchedException();
    L16:
        if (com.yy.base.utils.g.e() == false) goto L23;
        int r8 = com.yy.base.utils.d1.l("KTV_LIVE_CONFIG_SELECT", 0);
        if (r8 == 1) goto L22;
        if (r8 != 2) goto L23;
        int r9 = 6;
    L24:
        if (r9 != (-1)) goto L26;
        r9 = u6.b.b();
    L26:
        if (r9 != (-1)) goto L28;
        r9 = u6.b.a();
    L28:
        if (r9 == (-1)) goto L11;
        r1 = r9;
        goto L31
    L22:
        r9 = 1;
    L23:
        r9 = -1;
        goto L24
    }

    private static final void O(com.yy.hiyo.voice.base.bean.g r1) {
        Intrinsics.checkNotNullParameter(r1, "$effect");
        VideoEffectWrapper.a.f(r1);
    }

    public static /* synthetic */ void b(Function0 r0) {
        E(r0);
    }

    public static /* synthetic */ void c(com.yy.hiyo.voice.base.bean.g r0) {
        O(r0);
    }

    public static final /* synthetic */ CopyOnWriteArraySet d(StreamingService r0) {
        return r0.g;
    }

    public static final /* synthetic */ PreviewMode e(StreamingService r0) {
        return r0.j;
    }

    public static final /* synthetic */ PreviewQuality f(StreamingService r0) {
        return r0.i;
    }

    public static final /* synthetic */ CopyOnWriteArraySet h(StreamingService r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.voice.yyvoicemanager.maskservice.d i(StreamingService r0) {
        return r0.H();
    }

    public static final /* synthetic */ z l(StreamingService r0) {
        return r0.J();
    }

    public static final /* synthetic */ c n(StreamingService r0) {
        return r0.m;
    }

    public static final /* synthetic */ String p(StreamingService r0) {
        return r0.c;
    }

    public static final /* synthetic */ CopyOnWriteArraySet q(StreamingService r0) {
        return r0.d;
    }

    public static final /* synthetic */ int s(StreamingService r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.mediaservice.room.b t(StreamingService r0) {
        return r0.l;
    }

    public static final /* synthetic */ void u(StreamingService r0, Bitmap r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void v(StreamingService r0, PreviewMode r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void x(StreamingService r0, PreviewQuality r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void y(StreamingService r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void z(StreamingService r0, com.yy.mediaservice.room.b r1) {
        r0.l = r1;
    }

    @Override // com.yy.mediaservice.d0
    @Nullable
    public Bitmap Fp() {
        return this.k;
    }

    @Override // com.yy.mediaservice.d0
    public void I4(@NotNull final PreviewMode r2) {
        Intrinsics.checkNotNullParameter(r2, "mode");
        D(new StreamingService$switchMode$1(this, r2));
    }

    @Override // com.yy.mediaservice.d0
    public void JH(boolean r2) {
        D(new StreamingService$setMirrorMode$1(r2, this));
    }

    @Override // com.yy.mediaservice.d0
    public void Kn(final boolean r2) {
        D(new StreamingService$switchCam$1(this, r2));
    }

    @Override // com.yy.mediaservice.d0
    public void LH(@NotNull final com.yy.hiyo.voice.base.bean.g r3) {
        Intrinsics.checkNotNullParameter(r3, "effect");
        if (this.h == 3) goto L5;
        VideoEffectWrapper.a.f(r3);
        return;
    L5:
        this.g.add(new z0(r3));
    }

    @Override // com.yy.mediaservice.d0
    public void NB(@NotNull final PreviewQuality r2) {
        Intrinsics.checkNotNullParameter(r2, "quality");
        D(new StreamingService$switchQuality$1(this, r2));
    }

    @Override // com.yy.mediaservice.d0
    public void Nv(@NotNull com.yy.hiyo.voice.base.channelvoice.e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f.remove(r2);
    }

    @Override // com.yy.mediaservice.d0
    public void O5(@Nullable final com.yy.appbase.callback.b<Bitmap> r2) {
        D(new StreamingService$captureSnapshot$1(this, r2));
    }

    @Override // com.yy.mediaservice.d0
    public void ON() {
        if (this.h != 0) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("StreamingService", "stopStreaming", new Object[0]);
        this.h = 0;
        D(new StreamingService$stopStreaming$1(this));
    }

    @Override // com.yy.mediaservice.d0
    public void TE(@NotNull ViewGroup r6, @NotNull com.yy.mediaservice.rtc.bean.b r7) {
        Intrinsics.checkNotNullParameter(r6, "container");
        Intrinsics.checkNotNullParameter(r7, "options");
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IMediaComponent::class.java)");
        com.yy.mediaservice.room.a r1 = x.a.a((x) r0, r7.o(), false, 2, null);
        if (r1 != null) goto L6;
        com.yy.base.logger.m.w("StreamingService", "you should create a media room first!", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("StreamingService", "startStreaming " + r7 + ", container:" + r6, new Object[0]);
        if (r1.y() == false) goto L9;
        K(r1, r6, r7);
    L10:
        CrashSdk.INSTANCE.addExtend("isUserLiving", "true");
        N(r7);
        return;
    L9:
        this.h = 3;
        com.yy.base.logger.m.l("StreamingService", "wait to join media room", new Object[0]);
        d r2 = new d(this, r1, r6, r7);
        this.l = r2;
        Intrinsics.e(r2);
        r1.C(r2);
        goto L10
    }

    @Override // com.yy.mediaservice.d0
    public void Tv(@NotNull final ViewGroup r8, final boolean r9, final boolean r10, final boolean r11) {
        Intrinsics.checkNotNullParameter(r8, "container");
        this.h = 1;
        D(new StreamingService$startPreview$1(this, r9, r10, r11, r8));
    }

    @Override // com.yy.mediaservice.d0
    public void Ve(@NotNull com.yy.hiyo.voice.base.bean.c r2, @Nullable com.yy.appbase.callback.b<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r2, "mask");
        D(new StreamingService$useMask$1(this, r2, r3));
    }

    @Override // com.yy.mediaservice.d0
    public void W7(final int r2) {
        D(new StreamingService$setRecordScreenOrientation$1(r2));
    }

    @Override // com.yy.mediaservice.d0
    public void eE(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.d.add(r2);
    }

    @Override // com.yy.mediaservice.d0
    public void hL(@NotNull final com.yy.hiyo.voice.base.bean.h r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        com.yy.base.logger.m.l("StreamingService", "initVideoEffectConfig", new Object[0]);
        D(new StreamingService$initVideoEffectConfig$1(r4));
    }

    @Override // com.yy.mediaservice.d0
    public boolean isStreaming() {
        if (this.h != 2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.mediaservice.d0
    public void jy(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.d.remove(r2);
    }

    @Override // com.yy.mediaservice.d0
    public void ld() {
        D(StreamingService$releaseVideoEffect$1.INSTANCE);
    }

    @Override // com.yy.mediaservice.d0
    public void mm() {
        Bitmap r0 = this.k;
        if (r0 == null) goto L5;
        r0.recycle();
    L5:
        this.k = null;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        if (r3 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        if (r4 == true) goto L10;
        return;
    L10:
        if (this.h != 0) goto L14;
        com.yy.base.logger.m.l("StreamingService", "low memory, clear cache view", new Object[0]);
        TbVideoComponent.e.b(null);
        return;
    L14:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.o) goto L7;
        r4 = true;
        goto L8
    }

    @Override // com.yy.mediaservice.d0
    public void oF(@NotNull com.yy.hiyo.voice.base.channelvoice.e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.f.add(r2);
    }

    @Override // com.yy.mediaservice.d0
    public void q1() {
        this.h = 0;
        D(StreamingService$stopRecordScreen$1.INSTANCE);
    }

    @Override // com.yy.mediaservice.d0
    public void qt(@NotNull final String r11, @NotNull final FragmentActivity r12, @Nullable final com.yy.appbase.callback.b<Boolean> r13) {
        Intrinsics.checkNotNullParameter(r11, "roomId");
        Intrinsics.checkNotNullParameter(r12, "activity");
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IMediaComponent::class.java)");
        final com.yy.mediaservice.room.a r5 = x.a.a((x) r0, r11, false, 2, null);
        if (r5 != null) goto L6;
        com.yy.base.logger.m.w("StreamingService", "you should create a media room first!", new Object[0]);
        return;
    L6:
        this.h = 2;
        D(new StreamingService$startRecordScreen$1(r5, r12, this, r11, r13));
    }

    @Override // com.yy.mediaservice.d0
    public void stopPreview() {
        D(new AnonymousClass1(this));
    }

    @Override // com.yy.mediaservice.d0
    public void zA(@NotNull final String r2, @Nullable final com.yy.appbase.callback.b<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        D(new StreamingService$userArGift$1(this, r2, r3));
    }
}
