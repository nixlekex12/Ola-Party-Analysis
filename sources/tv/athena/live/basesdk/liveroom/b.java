package tv.athena.live.basesdk.liveroom;

import android.app.Application;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import tv.athena.live.api.ChannelSDKConfig;
import tv.athena.live.api.GslbSDKConfig;
import tv.athena.live.api.IAthDnsHostResolve;
import tv.athena.live.api.IChannelSDKManagerBridge;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.ILogDelegate;
import tv.athena.live.api.LivePlatformConfig;
import tv.athena.live.api.MediaSDKConfig;
import tv.athena.live.api.ServiceSDKConfig;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.basesdk.thunderblotwrapper.e;
import tv.athena.live.player.IAthLivePlayerEngine;
import tv.athena.live.utils.f;
import tv.athena.live.utils.k;
import tv.athena.live.utils.n;
import tv.athena.service.api.ISvcService;
import tv.athena.service.custom.AthCustomServiceImpl;
import tv.athena.service.transport.ATHCustomTransport;
import tv.athena.service.transport.g;

/* JADX INFO: loaded from: classes12.dex */
public final class b {
    private static b m;
    private static final List<String> n = null;
    private e a;
    private IAthLivePlayerEngine b;
    private IChannelSDKManagerBridge c;
    private ILogDelegate d;
    private Application e;
    private ChannelSDKConfig f;
    private String g;
    private LivePlatformConfig h;
    private ServiceSDKConfig i;
    private MediaSDKConfig j;
    private GslbSDKConfig k;
    private boolean l;

    class a implements k.b {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.utils.k.b
        public void a() {
            b.d(this.a, "get_astream_config_retry_error");
        }

        @Override // tv.athena.live.utils.k.b
        public void b() {
            b.b(this.a, "get_rtc_config_retry_error");
        }

        @Override // tv.athena.live.utils.k.b
        public void c() {
            b.c(this.a, "get_config_retry_error");
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.basesdk.liveroom.b$b, reason: collision with other inner class name */
    class C2846b implements IDataCallback<Integer> {
        final /* synthetic */ b a;

        C2846b(b r1) {
            this.a = r1;
        }

        public void a(Integer r3) {
            tv.athena.live.utils.a.f("LivePlatformSdk", "onDataLoaded result =" + r3);
            k.h();
        }

        @Override // tv.athena.live.api.IDataCallback
        public /* bridge */ /* synthetic */ void onDataLoaded(Integer r1) {
            a(r1);
        }

        @Override // tv.athena.live.api.IDataCallback
        public void onDataNotAvailable(int r3, @NotNull String r4) {
            tv.athena.live.utils.a.f("LivePlatformSdk", "onDataNotAvailable errorCode =" + r3 + ",desc=" + r4);
            k.m();
        }
    }

    class c implements IDataCallback<Integer> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        public void a(Integer r1) {
            k.e();
        }

        @Override // tv.athena.live.api.IDataCallback
        public /* bridge */ /* synthetic */ void onDataLoaded(Integer r1) {
            a(r1);
        }

        @Override // tv.athena.live.api.IDataCallback
        public void onDataNotAvailable(int r3, @NotNull String r4) {
            tv.athena.live.utils.a.f("LivePlatformSdk", "onDataNotAvailable errorCode=" + r3 + ",desc=" + r4);
            k.i();
        }
    }

    class d implements IDataCallback<Integer> {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        public void a(Integer r2) {
            k.f();
            b r3 = this.a;
            r3.r(b.e(r3));
            if (b.f(this.a) == null) goto L6;
            b.f(this.a).setVodConfigs(BaseDataConfig.F());
            return;
        }

        @Override // tv.athena.live.api.IDataCallback
        public /* bridge */ /* synthetic */ void onDataLoaded(Integer r1) {
            a(r1);
        }

        @Override // tv.athena.live.api.IDataCallback
        public void onDataNotAvailable(int r3, @NotNull String r4) {
            tv.athena.live.utils.a.f("LivePlatformSdk", "onDataNotAvailable errorCode=" + r3 + ",desc = " + r4);
            k.j();
        }
    }

    static {
        n = Arrays.asList(new String[]{"lpfLiveRoomTemplateV2", "lpfHeartbeat"});
    }

    private b() {
        this.g = "";
        this.a = e.h;
        tv.athena.core.axis.a.C2840a r0 = tv.athena.core.axis.a.a;
        this.b = (IAthLivePlayerEngine) r0.a(IAthLivePlayerEngine.class);
        this.c = (IChannelSDKManagerBridge) r0.a(IChannelSDKManagerBridge.class);
    }

    public static /* synthetic */ Unit a(g r0, tv.athena.service.transport.a r1, String r2) {
        return w(r0, r1, r2);
    }

    static /* synthetic */ void b(b r0, String r1) {
        r0.n(r1);
    }

    static /* synthetic */ void c(b r0, String r1) {
        r0.o(r1);
    }

    static /* synthetic */ void d(b r0, String r1) {
        r0.i(r1);
    }

    static /* synthetic */ LivePlatformConfig e(b r0) {
        return r0.h;
    }

    static /* synthetic */ IAthLivePlayerEngine f(b r0) {
        return r0.b;
    }

    private void i(String r2) {
        BaseDataConfig.p(new c(this), r2);
    }

    public static final b k() {
        if (m != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (m != null) goto L9;
        m = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return m;
    }

    private void n(String r2) {
        BaseDataConfig.D(new C2846b(this), r2);
    }

    private void o(String r3) {
        ServiceSDKConfig r0 = this.i;
        if (r0 == null) goto L5;
        String r1 = r0.getLoginUid();
    L6:
        BaseDataConfig.s(r1, new d(this), r3);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private void s(MediaSDKConfig r9) {
        Application r1 = r9.getContext();
        String r2 = r9.getAppId();
        Long r0 = Long.valueOf(r9.getSceneId());
        String r6 = r9.getCacheDirectory();
        Looper r7 = r9.getLooper();
        this.b.initialize(r1, r2, r0.longValue(), tv.athena.live.player.b.a(), r6, r7);
    }

    private void t(MediaSDKConfig r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.a.g(r2);
        s(r2);
    }

    private void u(ServiceSDKConfig r8, String r9) {
        if (r8 != null) goto L6;
        return;
    L6:
        if (r8.isNeedInitService() == false) goto L27;
        final g r1 = r8.getMLpfTransport();
        AthCustomServiceImpl r2 = null;
        if (r1 == null) goto L15;
        r2 = new AthCustomServiceImpl(new ATHCustomTransportWrapper(r1));
        if ((r1 instanceof ATHCustomTransport) == false) goto L15;
        Iterator<String> r3 = n.iterator();
    L13:
        if (r3.hasNext() == false) goto L15;
        ((ATHCustomTransport) r1).n(r3.next(), new tv.athena.live.basesdk.liveroom.a(r1));
    L15:
        if (r2 != null) goto L17;
        return;
    L17:
        ISvcService r4 = (ISvcService) tv.athena.core.axis.a.a.a(ISvcService.class);
        if (r4 == null) goto L28;
        tv.athena.live.utils.a.f("LivePlatformSdk", "initService()");     // Catch: Exception -> L21
        r4.config().setAppId(Long.valueOf(r9).longValue()).setDefaultRouteArgs(r8.getRouteArgs()).setIService(r2).apply();     // Catch: Exception -> L21
        return;
    L21:
        e = move-exception;
        tv.athena.live.utils.a.f("LivePlatformSdk", "initService error: " + Log.getStackTraceString(e));
        return;
    L28:
        return;
    }

    private static /* synthetic */ Unit w(g r0, tv.athena.service.transport.a r1, String r2) {
        ((ATHCustomTransport) r0).h(r1, r2);
        return null;
    }

    private void x(ILogDelegate r1) {
        this.d = r1;
    }

    public String g() {
        MediaSDKConfig r0 = this.j;
        if (r0 != null) goto L5;
        return "0";
    L5:
        return r0.getAppId();
    }

    public Application h() {
        return this.e;
    }

    public String j() {
        return this.g;
    }

    public LivePlatformConfig l() {
        return this.h;
    }

    public ILogDelegate m() {
        return this.d;
    }

    public void p(LivePlatformConfig r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.h = r3;
        MediaSDKConfig r0 = r3.getMediaConfig();
        this.j = r0;
        if (r0 == null) goto L7;
        Application r1 = r0.getContext();
    L8:
        this.e = r1;
        this.f = r3.getChannelConfig();
        this.g = r3.getCompAppId();
        ServiceSDKConfig r2 = r3.getServiceSDKConfig();
        this.i = r2;
        if (r2 != null) goto L11;
    L13:
        this.k = r3.getGslbSDKConfig();
        x(r3.getLogDelegate());
        BaseDataConfig.P(r3.getChannelBroadcastGroupType());
        t(this.j);
        q(this.f);
        u(this.i, this.g);
        tv.athena.live.ntp.e.e().n(this.e);
        k.n(new a(this));
        o(null);
        i(null);
        ServiceSDKConfig r4 = this.i;
        if (r4 == null) goto L17;
        BaseDataConfig.R(r4.getLoginUid());
        return;
    L17:
        return;
    L11:
        if (r2.getLoginUid() == null) goto L13;
        n.g = this.i.getLoginUid();
        goto L13
    L7:
        r1 = null;
        goto L8
    }

    public void q(ChannelSDKConfig r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        String r0 = r10.getChatRoomRegion();
        if (TextUtils.isEmpty(r0) == false) goto L7;
        r0 = "chn";
    L7:
        String r8 = r0;
        IChannelSDKManagerBridge r1 = this.c;
        if (r1 == null) goto L11;
        r1.init(r10.getContext(), r10.getAppId(), r10.getToken(), r10.getOpenRegion(), r10.getNeedInitHMR(), r8);
        return;
    }

    public void r(LivePlatformConfig r7) {
        if (r7 != null) goto L6;
        tv.athena.live.utils.a.f("LivePlatformSdk", "initGslbSDKConfig config == null");
        return;
    L6:
        String[] r1 = BaseDataConfig.r();
        if (r1 != null) goto L10;
        tv.athena.live.utils.a.f("LivePlatformSdk", "initGslbSDKConfig values == null");
        return;
    L10:
        int r2 = r1.length;
        ArrayList<String> r3 = new ArrayList();
        int r4 = 0;
    L12:
        if (r4 >= (r2 - 1)) goto L14;
        r3.add(r1[r4]);
        r4 = r4 + 1;
        goto L12
    L14:
        IAthDnsHostResolve r5 = r7.getMIAthDnsHostResolve();
        if (r5 == null) goto L18;
        r5.onPreResolveHost(r3);
        tv.athena.live.utils.a.f("LivePlatformSdk", "use IAthDnsHostResolve =" + r5);
        return;
    L18:
        f r0 = f.d;
        r0.b(r7);
        r0.d(r3, 0);
    }

    public boolean v() {
        ServiceSDKConfig r0 = this.i;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getMLpfTransport() == null) goto L11;
        return true;
    L11:
        return false;
    }

    public void y() {
        tv.athena.live.utils.a.f("LivePlatformSdk", "tryLoadTransvodSo --------------- mHasLoadTransvodSo=" + this.l);
        if (this.l == true) goto L10;
        this.l = true;
        MediaSDKConfig r0 = this.j;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getMediaLoadNativeListener() == null) goto L12;
        tv.athena.live.utils.a.f("LivePlatformSdk", "tryLoadTransvodSo --------------- load");
        ArrayList r1 = new ArrayList();
        r1.add("ffmpeg-neon");
        r1.add("yydec265");
        r1.add("crypto.1.1");
        r1.add("ssl.1.1");
        r1.add("transvod");
        this.j.getMediaLoadNativeListener().onLoadMediaNatviceSo(r1);
        return;
    L12:
        return;
    }

    public void z(String r1, String r2) {
        k.d(r2);
        BaseDataConfig.R(r1);
        if (this.i == null) goto L6;
        n(null);
        return;
    }
}
