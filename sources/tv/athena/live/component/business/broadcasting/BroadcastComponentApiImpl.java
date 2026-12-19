package tv.athena.live.component.business.broadcasting;

import android.graphics.Bitmap;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.thunder.livesdk.IThunderMediaExtraInfoCallback;
import com.thunder.livesdk.LiveTranscoding;
import com.thunder.livesdk.ScreenRecordSource;
import com.thunder.livesdk.ThunderAudioFilePlayer;
import com.thunder.livesdk.ThunderCustomVideoSource;
import com.thunder.livesdk.ThunderEngine;
import com.thunder.livesdk.ThunderEventHandler;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.ThunderNotification;
import com.thunder.livesdk.ThunderRtcConstant;
import com.thunder.livesdk.ThunderVideoCanvas;
import com.thunder.livesdk.ThunderVideoEncodeParam;
import com.thunder.livesdk.ThunderVideoEncoderConfiguration;
import com.thunder.livesdk.video.IVideoCaptureObserver;
import com.yy.liveplatform.proto.nano.LpfHeartbeat;
import com.yy.liveplatform.proto.nano.LpfMedia;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import tv.athena.annotation.MessageBinding;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.LivePlatformConfig;
import tv.athena.live.api.broadcast.IAudioFilePlayer;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.api.broadcast.ILivePublishQualityListener;
import tv.athena.live.api.broadcast.bean.AthCatonPromptInfo;
import tv.athena.live.api.broadcast.bean.CatonPromptBroadcastInfo;
import tv.athena.live.api.broadcast.bean.LivePublishQuality;
import tv.athena.live.api.broadcast.bean.StartLiveParams;
import tv.athena.live.api.broadcast.bean.StartPreviewParams;
import tv.athena.live.api.wath.MediaType;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.component.videoeffect.IVideoEffectService;
import tv.athena.live.utils.v;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.ServiceBroadcastStrGroupEvent;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class BroadcastComponentApiImpl extends tv.athena.live.basesdk.thunderblotwrapper.a implements IBroadcastComponentApi {
    public static final a A = null;
    private tv.athena.live.component.business.broadcasting.d a;
    private BroadcastView b;
    private BroadcastComponent c;
    private boolean d;
    private IAudioFilePlayer e;
    private ILivePublishQualityListener f;
    private boolean g;
    private boolean h;
    private boolean i;
    private MediaType j;
    private tv.athena.live.component.business.broadcasting.screencap.c k;
    private ThunderEventHandler.LocalVideoStats l;
    private int m;
    private int n;
    private ArrayList<ThunderEventHandler.LocalVideoStats> o;
    private boolean p;
    private long q;
    private String r;
    private boolean s;
    private AthCatonPromptInfo t;

    @NotNull
    private final Runnable u;
    private tv.athena.live.vsprotocol.a v;
    private b w;
    private final Handler x;

    @NotNull
    private Runnable y;
    private final tv.athena.live.basesdk.thunderblotwrapper.d z;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface b {
        void a(double r1, long r3, long r5, long r7);

        boolean isOpen();
    }

    @Metadata
    public static final class c implements tv.athena.live.vsprotocol.a.b {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ IBroadcastComponentApi.SnapshotListener e;

        c(String r1, int r2, int r3, int r4, IBroadcastComponentApi.SnapshotListener r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // tv.athena.live.vsprotocol.a.b
        public void a(int r3, @NotNull String r4) {
            Intrinsics.g(r4, "path");
            this.e.onCaptureLocalScreenShot(r3, r4, null);
        }
    }

    @Metadata
    static final class d implements Runnable {
        final /* synthetic */ BroadcastComponentApiImpl a;

        d(BroadcastComponentApiImpl r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ThunderEventHandler.LocalVideoStats r0 = BroadcastComponentApiImpl.k(this.a);
            if (r0 == null) goto L6;
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "try push cdn pushCount:" + BroadcastComponentApiImpl.j(this.a));
            BroadcastComponentApiImpl r3 = this.a;
            BroadcastComponentApiImpl.n(r3, BroadcastComponentApiImpl.i(r3), r0.configBitRate, r0.configFrameRate, r0.configWidth, r0.configHeight, r0.codecType);
            return;
        }
    }

    @Metadata
    public static final class e implements Runnable {
        final /* synthetic */ BroadcastComponentApiImpl a;

        e(BroadcastComponentApiImpl r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            tv.athena.live.basesdk.thunderblotwrapper.d r1 = BroadcastComponentApiImpl.l(this.a);
            if (r1 == null) goto L37;
            JSONObject r2 = new JSONObject();     // Catch: Exception -> L33
            String r3 = "";
            tv.athena.live.basesdk.liveroom.b r4 = tv.athena.live.basesdk.liveroom.b.k();     // Catch: Exception -> L33
            Intrinsics.d(r4, "LivePlatformSdk.getInstance()");     // Catch: Exception -> L33
            LivePlatformConfig r5 = r4.l();     // Catch: Exception -> L33
            if (r5 == null) goto L16;
            Function0<Long> r6 = r5.getServerTime();     // Catch: Exception -> L33
            if (r6 == null) goto L16;
            JSONObject r7 = new JSONObject();     // Catch: Exception -> L33
            r7.put("current_time", r6.invoke().longValue());     // Catch: Exception -> L33
            String r8 = r7.toString();     // Catch: Exception -> L33
            Intrinsics.d(r8, "srcJsonObject.toString()");     // Catch: Exception -> L33
            Charset r9 = kotlin.text.b.b;     // Catch: Exception -> L33
            if (r8 == null) goto L14;
            byte[] r10 = r8.getBytes(r9);     // Catch: Exception -> L33
            Intrinsics.d(r10, "(this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L33
            r3 = tv.athena.util.encode.a.f(r10, 0);     // Catch: Exception -> L33
        L12:
            Intrinsics.d(r3, "Base64Utils.encodeToStri…                        )");     // Catch: Exception -> L33
        L28:
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "mSendPrivateMediaExtraDataRunnable srcString = " + r3);     // Catch: Exception -> L33
            if (TextUtils.isEmpty(r3) == false) goto L31;
            return;
        L31:
            r2.put("sendPrivateMediaExtraData", r3);     // Catch: Exception -> L33
            String r11 = r2.toString();     // Catch: Exception -> L33
            Intrinsics.d(r11, "jsonObject.toString()");     // Catch: Exception -> L33
            r1.i0(r11);     // Catch: Exception -> L33
            BroadcastComponentApiImpl.h(this.a).postDelayed(this, 1000);     // Catch: Exception -> L33
            return;
        L14:
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");     // Catch: Exception -> L33
        L16:
            if (tv.athena.live.ntp.e.i() == false) goto L28;
            if (tv.athena.live.ntp.e.j() == (-1)) goto L28;
            tv.athena.live.ntp.e.a r12 = tv.athena.live.ntp.e.f();     // Catch: Exception -> L33
            if (r12 == null) goto L28;
            JSONObject r13 = r12.a();     // Catch: Exception -> L33
            if (r13 == null) goto L28;
            String r14 = r13.toString();     // Catch: Exception -> L33
            Intrinsics.d(r14, "it.toString()");     // Catch: Exception -> L33
            Charset r15 = kotlin.text.b.b;     // Catch: Exception -> L33
            if (r14 == null) goto L27;
            byte[] r16 = r14.getBytes(r15);     // Catch: Exception -> L33
            Intrinsics.d(r16, "(this as java.lang.String).getBytes(charset)");     // Catch: Exception -> L33
            r3 = tv.athena.util.encode.a.f(r16, 0);     // Catch: Exception -> L33
            goto L12
        L27:
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");     // Catch: Exception -> L33
        L33:
            e = move-exception;
            tv.athena.live.utils.a.d("BroadcastComponentApiImpl", "mSendPrivateMediaExtraDataRunnable", e);
            Unit r0 = Unit.a;
            return;
        }
    }

    @Metadata
    public static final class f implements tv.athena.live.component.business.broadcasting.screencap.c.a {
        final /* synthetic */ BroadcastComponentApiImpl a;
        final /* synthetic */ Function1 b;

        f(BroadcastComponentApiImpl r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // tv.athena.live.component.business.broadcasting.screencap.c.a
        public void a(@Nullable MediaProjection r3) {
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "onData " + r3);
            if (r3 == null) goto L8;
            ScreenRecordSource r0 = new ScreenRecordSource(r3);
            tv.athena.live.basesdk.thunderblotwrapper.d r4 = BroadcastComponentApiImpl.l(this.a);
            if (r4 == null) goto L7;
            r4.Q(r0);
        L7:
            Function1 r5 = this.b;
            int r1 = 1;
        L9:
            r5.invoke(Integer.valueOf(r1));
            return;
        L8:
            r5 = this.b;
            r1 = 2;
            goto L9
        }
    }

    @Metadata
    static final class g implements Runnable {
        final /* synthetic */ BroadcastComponentApiImpl a;
        final /* synthetic */ FragmentActivity b;
        final /* synthetic */ Function1 c;

        g(BroadcastComponentApiImpl r1, FragmentActivity r2, Function1 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.openScreenCap(this.b, this.c);
        }
    }

    @Metadata
    public static final class h extends tv.athena.live.utils.l.f<LpfMedia.StreamPushCDNResp> {
        final /* synthetic */ BroadcastComponentApiImpl b;

        h(BroadcastComponentApiImpl r1) {
            this.b = r1;
        }

        @NotNull
        public LpfMedia.StreamPushCDNResp a() {
            return new LpfMedia.StreamPushCDNResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "isPushToCDN onMessageFail " + r3 + ' ' + BroadcastComponentApiImpl.j(this.b));
            BroadcastComponentApiImpl.p(this.b, false);
            BroadcastComponentApiImpl.h(this.b).removeCallbacks(this.b.r());
            if (BroadcastComponentApiImpl.j(this.b) > 6) goto L6;
            BroadcastComponentApiImpl.h(this.b).postDelayed(this.b.r(), 500);
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.StreamPushCDNResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "isPushToCDN onMessageSuccess " + ((LpfMedia.StreamPushCDNResp) r4.getMessage()).code);
            BroadcastComponentApiImpl.p(this.b, false);
            BroadcastComponentApiImpl.h(this.b).removeCallbacks(this.b.r());
            if (((LpfMedia.StreamPushCDNResp) r4.getMessage()).code != 0) goto L6;
            BroadcastComponentApiImpl.o(this.b, true);
            return;
        L6:
            if (BroadcastComponentApiImpl.j(this.b) > 6) goto L10;
            BroadcastComponentApiImpl.h(this.b).postDelayed(this.b.r(), 500);
            return;
        }
    }

    @Metadata
    public static final class i extends tv.athena.live.utils.l.f<LpfHeartbeat.ReportLivePublishMediaParamResp> {
        final /* synthetic */ BroadcastComponentApiImpl b;
        final /* synthetic */ LpfHeartbeat.ReportLivePublishMediaParamReq c;
        final /* synthetic */ String d;

        i(BroadcastComponentApiImpl r1, LpfHeartbeat.ReportLivePublishMediaParamReq r2, String r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        @NotNull
        public LpfHeartbeat.ReportLivePublishMediaParamResp a() {
            return new LpfHeartbeat.ReportLivePublishMediaParamResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("reportLivePublishMediaParam onMessageFail ");
            r0.append(r3);
            r0.append(", ");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", r0.toString());
            this.b.z(this.c);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfHeartbeat.ReportLivePublishMediaParamResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "reportLivePublishMediaParam onMessageSuccess " + ((LpfHeartbeat.ReportLivePublishMediaParamResp) r4.getMessage()).code);
            if (((LpfHeartbeat.ReportLivePublishMediaParamResp) r4.getMessage()).code == 0) goto L5;
            this.b.z(this.c);
            return;
        L5:
            if (((LpfHeartbeat.ReportLivePublishMediaParamResp) r4.getMessage()).qualityResult != null) goto L8;
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "reportLivePublishMediaParam qualityResult == null");
            return;
        L8:
            BroadcastComponentApiImpl r0 = this.b;
            String r1 = this.d;
            LpfHeartbeat.LivePublishQualityResult r5 = ((LpfHeartbeat.ReportLivePublishMediaParamResp) r4.getMessage()).qualityResult;
            Intrinsics.d(r5, "response.message.qualityResult");
            BroadcastComponentApiImpl.m(r0, r1, r5);
        }
    }

    @Metadata
    public static final class j implements b {
        final /* synthetic */ BroadcastComponentApiImpl a;

        j(BroadcastComponentApiImpl r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.component.business.broadcasting.BroadcastComponentApiImpl.b
        public void a(double r13, long r15, long r17, long r19) {
            AthCatonPromptInfo r1 = BroadcastComponentApiImpl.g(this.a);
            if (r1 != null) goto L5;
            return;
        L5:
            if (r1.isOpen() != true) goto L11;
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "onFrameHandle frameTime=" + r13 + ",beautyFrameTime=" + r15 + ",maxTime=" + r19 + ',' + this + "@BroadcastComponentApiImpl");
            tv.athena.live.component.business.broadcasting.caton.a r3 = tv.athena.live.component.business.broadcasting.caton.a.p;
            if (r3 == null) goto L12;
            r3.m(r13, r15, r17, r19);
            return;
        L12:
            return;
        }

        @Override // tv.athena.live.component.business.broadcasting.BroadcastComponentApiImpl.b
        public boolean isOpen() {
            AthCatonPromptInfo r0 = BroadcastComponentApiImpl.g(this.a);
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.isOpen();
        }
    }

    @Metadata
    public static final class k implements tv.athena.live.vsprotocol.d {
        k() {
        }

        @Override // tv.athena.live.vsprotocol.d
        public void a() {
            tv.athena.live.basesdk.thunderblotwrapper.e.h.c().e();
        }
    }

    @Metadata
    public static final class l implements tv.athena.live.vsprotocol.d {
        l() {
        }

        @Override // tv.athena.live.vsprotocol.d
        public void a() {
            tv.athena.live.basesdk.thunderblotwrapper.e.h.c().e();
        }
    }

    @Metadata
    public static final class m extends tv.athena.live.utils.l.f<LpfMedia.StreamStopCDNResp> {
        m() {
        }

        @NotNull
        public LpfMedia.StreamStopCDNResp a() {
            return new LpfMedia.StreamStopCDNResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("stopPushCdnReq onMessageFail ");
            r0.append(r3);
            r0.append(", ");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", r0.toString());
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.StreamStopCDNResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "stopPushCdnReq onMessageSuccess " + ((LpfMedia.StreamStopCDNResp) r3.getMessage()).code);
        }
    }

    static {
        A = new a(null);
    }

    public BroadcastComponentApiImpl(@NotNull tv.athena.live.basesdk.thunderblotwrapper.d r2) {
        Intrinsics.g(r2, "mThunderHandle");
        this.z = r2;
        this.d = true;
        this.n = 1;
        this.o = new ArrayList();
        this.r = v.a();
        this.s = true;
        this.u = new d(this);
        this.x = new Handler(Looper.getMainLooper());
        this.y = new e(this);
    }

    private final void A() {
        this.i = false;
        LpfMedia.StreamStopCDNReq r0 = new LpfMedia.StreamStopCDNReq();
        BroadcastComponent r1 = this.c;
        if (r1 == null) goto L9;
        tv.athena.live.base.manager.d r2 = r1.c();
        if (r2 == null) goto L9;
        tv.athena.live.base.manager.a r3 = r2.b();
        if (r3 == null) goto L9;
        String r4 = r3.e();
    L10:
        r0.streamRoomId = r4;
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "stopPushCdnReq");
        tv.athena.live.component.business.broadcasting.repository.a.a.h(r0, new m());
        return;
    L9:
        r4 = null;
        goto L10
    }

    public static final /* synthetic */ AthCatonPromptInfo g(BroadcastComponentApiImpl r0) {
        return r0.t;
    }

    public static final /* synthetic */ Handler h(BroadcastComponentApiImpl r0) {
        return r0.x;
    }

    public static final /* synthetic */ MediaType i(BroadcastComponentApiImpl r0) {
        return r0.j;
    }

    public static final /* synthetic */ int j(BroadcastComponentApiImpl r0) {
        return r0.m;
    }

    public static final /* synthetic */ ThunderEventHandler.LocalVideoStats k(BroadcastComponentApiImpl r0) {
        return r0.l;
    }

    public static final /* synthetic */ tv.athena.live.basesdk.thunderblotwrapper.d l(BroadcastComponentApiImpl r0) {
        return r0.z;
    }

    public static final /* synthetic */ void m(BroadcastComponentApiImpl r0, String r1, LpfHeartbeat.LivePublishQualityResult r2) {
        r0.u(r1, r2);
    }

    public static final /* synthetic */ void n(BroadcastComponentApiImpl r0, MediaType r1, int r2, int r3, int r4, int r5, int r6) {
        r0.w(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void o(BroadcastComponentApiImpl r0, boolean r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void p(BroadcastComponentApiImpl r0, boolean r1) {
        r0.i = r1;
    }

    private final void q(ThunderEventHandler.LocalVideoStats r3, String r4) {
        this.o.add(r3);
        AthCatonPromptInfo r0 = this.t;
        if (r0 != null) goto L5;
    L9:
        int r1 = this.o.size();
        if (r1 != this.n) goto L13;
        x(this.j, r3);
        t(r4);
        return;
    L13:
        if (r1 != BaseDataConfig.t()) goto L17;
        t(r4);
        this.o.clear();
        return;
    L17:
        return;
    L5:
        if (r0.isOpen() != true) goto L9;
        tv.athena.live.component.business.broadcasting.caton.a r2 = tv.athena.live.component.business.broadcasting.caton.a.p;
        if (r2 == null) goto L9;
        r2.n(r3);
        goto L9
    }

    private final void s() {
        StringBuilder r0 = new StringBuilder();
        r0.append("handleCatonPromptBroadcastInfo -----------");
        r0.append("----");
        AthCatonPromptInfo r1 = this.t;
        if (r1 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r1.isOpen());
    L6:
        r0.append(r2);
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", r0.toString());
        AthCatonPromptInfo r3 = this.t;
        if (r3 == null) goto L20;
        int r4 = 1;
        if (r3.isOpen() != true) goto L21;
        tv.athena.live.basesdk.thunderblotwrapper.d r5 = this.z;
        if (r5 == null) goto L22;
        ThunderVideoEncodeParam r6 = r5.w();
        if (r6 == null) goto L23;
        CatonPromptBroadcastInfo r7 = new CatonPromptBroadcastInfo();
        if (this.v != null) goto L18;
        r4 = 0;
    L18:
        r7.setCamera(r4);
        r7.setFrameRate(r6.frameRate);
        StringBuilder r8 = new StringBuilder();
        r8.append(r6.width);
        r8.append('*');
        r8.append(r6.height);
        r7.setQxd(r8.toString());
        tv.athena.live.component.business.broadcasting.caton.a.p.t(r7);
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    L5:
        r2 = null;
        goto L6
    }

    private final void t(String r2) {
        if (this.g == false) goto L5;
        y(r2);
        return;
    L5:
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "addLocalVideoStats [mStartReportLivePublishParams : " + this.g + ']');
    }

    private final void u(String r5, LpfHeartbeat.LivePublishQualityResult r6) {
        int r0 = r6.catonLevel;
        if (r0 != 1) goto L5;
        LivePublishQuality r1 = new LivePublishQuality(r5, String.valueOf(r6.liveUid), LivePublishQuality.CatTonLeval.NORMAL);
    L18:
        LivePublishQuality r7 = r1;
    L19:
        if (r7 != null) goto L21;
        return;
    L21:
        if (this.g == true) goto L23;
        return;
    L23:
        if (this.f == null) goto L37;
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "notifyLivePublishQuality " + r7);
        ILivePublishQualityListener r8 = this.f;
        if (r8 == null) goto L27;
        r8.notifyLivePublishQuality(r7);
    L27:
        AthCatonPromptInfo r9 = this.t;
        if (r9 != null) goto L30;
        return;
    L30:
        if (r9.isOpen() != true) goto L39;
        tv.athena.live.component.business.broadcasting.caton.a r10 = tv.athena.live.component.business.broadcasting.caton.a.p;
        if (r10 == null) goto L40;
        r10.k(r7);
        return;
    L40:
        return;
    L39:
        return;
    L37:
        return;
    L5:
        if (r0 != 2) goto L7;
        r1 = new LivePublishQuality(r5, String.valueOf(r6.liveUid), LivePublishQuality.CatTonLeval.WEAK);
        goto L18
    L7:
        if (r0 != 3) goto L9;
        r1 = new LivePublishQuality(r5, String.valueOf(r6.liveUid), LivePublishQuality.CatTonLeval.MEDIUM);
        goto L18
    L9:
        if (r0 != 4) goto L11;
        r1 = new LivePublishQuality(r5, String.valueOf(r6.liveUid), LivePublishQuality.CatTonLeval.HIGH);
        goto L18
    L11:
        if (r0 == 5) goto L13;
        r7 = null;
        goto L19
    L13:
        r1 = new LivePublishQuality(r5, String.valueOf(r6.liveUid), LivePublishQuality.CatTonLeval.DUMP);
        goto L18
    }

    private final void w(MediaType r9, int r10, int r11, int r12, int r13, int r14) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "pushCdnReq  isPushToCDN :" + this.h + " ; " + this.p + ';' + this.i + " ;" + r9 + " ;" + r10 + ';' + r11 + " ;" + r12 + " ;" + r13 + ";codecType:" + r14);
        if (this.h == true) goto L6;
        return;
    L6:
        if (this.p == false) goto L9;
        return;
    L9:
        if (this.i == false) goto L11;
        return;
    L11:
        BroadcastComponent r0 = this.c;
        if (r0 == null) goto L18;
        tv.athena.live.base.manager.d r1 = r0.c();
        if (r1 == null) goto L18;
        tv.athena.live.base.manager.a r2 = r1.b();
        if (r2 == null) goto L18;
        String r3 = r2.e();
    L20:
        if (TextUtils.isEmpty(r3) == false) goto L23;
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "pushCdnReq  streamRoomId :" + r3);
        return;
    L23:
        LpfMedia.StreamPushCDNReq r4 = new LpfMedia.StreamPushCDNReq();
        r4.streamRoomId = r3;
        int r5 = 2;
        int r6 = 0;
        if (r9 == null) goto L32;
        int r15 = tv.athena.live.component.business.broadcasting.b.a[r9.ordinal()];
        if (r15 == 1) goto L35;
        if (r15 == 2) goto L34;
        if (r15 == 3) goto L32;
        if (r15 != 4) goto L32;
        r5 = 3;
        goto L35
    L34:
        r5 = 1;
    L35:
        r4.mediaType = r5;
        LpfHeartbeat.ConfigMediaParam r16 = new LpfHeartbeat.ConfigMediaParam();
        r16.videoBitrate = r10;
        r16.videoFrameRate = r11;
        r16.videoWidth = r12;
        r16.videoHeight = r13;
        if (r14 != 3) goto L39;
        r6 = 1;
    L39:
        r16.videoCodec = r6;
        r4.configMediaParam = r16;
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "pushCdnReq  streamPushCDNReq videoCodec:" + r4.configMediaParam.videoCodec);
        r4.streamRoomId = r3;
        this.i = true;
        ThunderEventHandler.LocalVideoStats r17 = new ThunderEventHandler.LocalVideoStats();
        r17.configBitRate = r10;
        r17.configFrameRate = r11;
        r17.configWidth = r12;
        r17.configHeight = r13;
        r17.codecType = r14;
        this.l = r17;
        this.m++;
        tv.athena.live.component.business.broadcasting.repository.a.a.g(r4, new h(this));
        return;
    L32:
        r5 = 0;
    L18:
        r3 = null;
        goto L20
    }

    private final void x(MediaType r8, ThunderEventHandler.LocalVideoStats r9) {
        if (this.k == null) goto L13;
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.z;
        if (r1 != null) goto L7;
    L8:
        tv.athena.live.basesdk.thunderblotwrapper.d r2 = this.z;
        if (r2 == null) goto L13;
        if (r2.x() != 3) goto L13;
    L12:
        int r3 = r9.configBitRate;
        int r4 = r9.configFrameRate;
        int r5 = r9.configHeight;
        int r6 = r9.configWidth;
    L14:
        w(r8, r3, r4, r5, r6, r9.codecType);
        return;
    L7:
        if (r1.x() == 1) goto L12;
    L13:
        r3 = r9.configBitRate;
        r4 = r9.configFrameRate;
        r5 = r9.configWidth;
        r6 = r9.configHeight;
        goto L14
    }

    private final void y(String r8) {
        LpfHeartbeat.ConfigMediaParam r0 = new LpfHeartbeat.ConfigMediaParam();
        ArrayList r1 = new ArrayList();
        ThunderEventHandler.LocalVideoStats r2 = (ThunderEventHandler.LocalVideoStats) r.h0(this.o);
        r0.videoBitrate = r2.configBitRate;
        r0.videoFrameRate = r2.configFrameRate;
        r0.videoHeight = r2.configHeight;
        r0.videoWidth = r2.configWidth;
        int r3 = r2.codecType;
        Iterator<T> r4 = this.o.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ThunderEventHandler.LocalVideoStats r5 = (ThunderEventHandler.LocalVideoStats) r4.next();
        LpfHeartbeat.EncodeMediaParam r6 = new LpfHeartbeat.EncodeMediaParam();
        r6.transVideoBitrate = r5.targetBitRate;
        r6.videoBitrate = r5.encodedBitrate;
        r6.videoHeight = r5.encodedFrameHeight;
        r6.videoWidth = r5.encodedFrameWidth;
        r1.add(r6);
        goto L4
    L6:
        LpfHeartbeat.LivePublishMediaParam r7 = new LpfHeartbeat.LivePublishMediaParam();
        r7.configParam = r0;
        Object[] r9 = r1.toArray(new LpfHeartbeat.EncodeMediaParam[0]);
        if (r9 == null) goto L11;
        r7.encodeParams = (LpfHeartbeat.EncodeMediaParam[]) r9;
        r7.videoCodecType = r3;
        LpfHeartbeat.ReportLivePublishMediaParamReq r10 = new LpfHeartbeat.ReportLivePublishMediaParamReq();
        r10.param = r7;
        r10.streamRoomId = r8;
        tv.athena.live.component.business.broadcasting.repository.a.a.e(r10, new i(this, r10, r8));
        return;
    L11:
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer addPublishOriginStreamUrl(@NotNull String r2) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.URL);
        return this.z.a(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer addPublishTranscodingStreamUrl(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "taskId");
        Intrinsics.g(r3, RemoteMessageConst.Notification.URL);
        return this.z.b(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer addSubscribe(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "roomId");
        Intrinsics.g(r3, "uid");
        return this.z.c(r2, r3);
    }

    public final void b(@NotNull BroadcastComponent r3) {
        Intrinsics.g(r3, "broadcastComponent");
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "setComponent (" + r3 + ')');
        this.c = r3;
        this.b = r3.e();
        this.a = r3.f();
        this.e = new tv.athena.live.component.business.broadcasting.accessibility.audioFilePlayer.a(this.z);
        tv.athena.core.sly.a.a.b(this);
        this.z.A(this);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Bitmap captureLocalScreenShot() {
        return this.z.d();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void captureLocalScreenShot(@NotNull String r9, int r10, int r11, int r12, @NotNull IBroadcastComponentApi.SnapshotListener r13) {
        Intrinsics.g(r9, "path");
        Intrinsics.g(r13, "listener");
        tv.athena.live.vsprotocol.a r1 = this.v;
        if (r1 == null) goto L5;
        r1.h(r9, r10, r11, r12, new c(r9, r10, r11, r12, r13));
        return;
    L5:
        r13.onCaptureLocalScreenShot(0, null, this.z.d());
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void changeLiveMediaType(int r2, @NotNull IDataCallback<LpfMedia.UpdateMediaTypeResp> r3) {
        Intrinsics.g(r3, "callBack");
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L9;
        r1.changeLiveMediaType(r2, r3);
        return;
    L9:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void changeLiveRoomType(int r2, @NotNull IDataCallback<LpfMedia.ChangeLiveRoomTypeResp> r3) {
        Intrinsics.g(r3, "callBack");
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L9;
        r1.changeLiveRoomType(r2, r3);
        return;
    L9:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void checkLivePermission(int r2, @NotNull IDataCallback<LpfMedia.CheckLivePermissionResp> r3) {
        Intrinsics.g(r3, "callBack");
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L9;
        r1.checkLivePermission(r2, r3);
        return;
    L9:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public ThunderAudioFilePlayer createAudioFilePlayer() {
        return this.z.e();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void destroyAudioFilePlayer(@NotNull ThunderAudioFilePlayer r2) {
        Intrinsics.g(r2, "audioFilePlayer");
        this.z.f(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer disableAudioEngine() {
        return this.z.g();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer disableVideoEngine() {
        return this.z.h();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int enableAGC(boolean r2) {
        return this.z.i(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void enableAudio(boolean r3) {
        tv.athena.live.utils.a.f("BroadcastViewModel", "enableAudioEngine,isEnable:" + r3);
        this.z.G0(r3 ^ true);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void enableAudioDataIndication(boolean r2) {
        this.z.j(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer enableAudioEngine() {
        return this.z.k();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void enableAudioPlaySpectrum(boolean r2) {
        this.z.l(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer enableAudioVolumeIndication(int r2, int r3, int r4, int r5) {
        return this.z.m(r2, r3, r4, r5);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void enableCapturePcmDataCallBack(boolean r2, int r3, int r4) {
        this.z.n(r2, r3, r4);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer enableCaptureVolumeIndication(int r2, int r3, int r4, int r5) {
        return this.z.o(r2, r3, r4, r5);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer enableLocalVideoCapture(boolean r2) {
        return this.z.p(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void enableRenderPcmDataCallBack(boolean r2, int r3, int r4) {
        this.z.q(r2, r3, r4);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer enableVideoEngine() {
        return this.z.r();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi, tv.athena.live.base.arch.b
    @NotNull
    public Class<? extends IBroadcastComponentApi> getApiKey() {
        return IBroadcastComponentApi.class;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public IAudioFilePlayer getAudioFilePlayer() {
        return this.e;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int getPlayingVideoTransId(@NotNull String r2) {
        Intrinsics.g(r2, "uid");
        return this.z.t(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public ThunderEngine getThunderEngine() {
        return this.z.v();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int getVideoCaptureOrientation() {
        return this.z.x();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void isPushToCDN(@Nullable MediaType r3, boolean r4) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "isPushToCDN " + r3 + ",  " + r4);
        this.h = r4;
        if (r4 == false) goto L5;
        this.p = false;
        this.m = 0;
    L5:
        this.j = r3;
        if ((!this.o.isEmpty()) == false) goto L9;
        x(this.j, (ThunderEventHandler.LocalVideoStats) r.t0(this.o));
    L9:
        if (this.h == true) goto L12;
        A();
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void observeLivePublishQuality(boolean r4, @Nullable ILivePublishQualityListener r5) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "observeLivePublishQuality (" + r4 + ", " + r5 + ')');
        AthCatonPromptInfo r0 = this.t;
        if (r0 != null) goto L5;
    L9:
        this.g = r4;
        BroadcastComponent r1 = this.c;
        if (r1 == null) goto L21;
        tv.athena.live.base.manager.d r2 = r1.c();
        if (r2 == null) goto L21;
        tv.athena.live.base.manager.a r3 = r2.b();
        if (r3 == null) goto L21;
        String r6 = r3.e();
        if (r6 == null) goto L21;
        HashSet r7 = new HashSet();
        r7.add("StreamRoomId_" + r6);
        if (r4 == false) goto L20;
        this.f = r5;
        tv.athena.live.utils.l.e(r7);
        return;
    L20:
        this.f = null;
        tv.athena.live.utils.l.g(r7);
        return;
    L21:
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "observeLivePublishQuality failed streamRoomId == null");
        return;
    L5:
        if (r0.isOpen() != true) goto L9;
        tv.athena.live.component.business.broadcasting.caton.a r8 = tv.athena.live.component.business.broadcasting.caton.a.p;
        if (r8 == null) goto L9;
        r8.l(r5);
        goto L9
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void onDestroy() {
        tv.athena.core.sly.a.a.c(this);
        this.z.O0(this);
        Handler r0 = this.x;
        if (r0 == null) goto L5;
        r0.removeCallbacks(this.y);
    L5:
        this.p = false;
        tv.athena.live.component.business.utils.b.l.l();
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onFirstLocalVideoFrameSent(int r6) {
        super.onFirstLocalVideoFrameSent(r6);
        if (this.q == 0) goto L6;
        tv.athena.live.component.business.utils.b r7 = tv.athena.live.component.business.utils.b.l;
        String r0 = this.r;
        Intrinsics.d(r0, "mUUID");
        r7.q(r0, System.currentTimeMillis() - this.q, this.t);
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void onLeave() {
        tv.athena.core.sly.a.a.c(this);
        this.z.O0(this);
    }

    @MessageBinding
    public final void onLivePublishQualityResult(@Nullable ServiceBroadcastStrGroupEvent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (Intrinsics.c(r4.getServerName(), "lpfHeartbeat") == false) goto L21;
        LpfHeartbeat.LivePublishQualityResultCast r5 = LpfHeartbeat.LivePublishQualityResultCast.parseFrom(r4.getMessage());
        BroadcastComponent r0 = this.c;
        if (r0 == null) goto L14;
        tv.athena.live.base.manager.d r1 = r0.c();
        if (r1 == null) goto L14;
        tv.athena.live.base.manager.a r2 = r1.b();
        if (r2 == null) goto L14;
        String r3 = r2.e();
        if (r3 == null) goto L14;
    L16:
        if ((!Intrinsics.c(r5.streamRoomId, r3)) == true) goto L22;
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "onLivePublishQualityResult " + r5);
        LpfHeartbeat.LivePublishQualityResult r6 = r5.qualityResult;
        Intrinsics.d(r6, "livePublishQualityResultCast.qualityResult");
        u(r3, r6);
        return;
    L22:
        return;
    L14:
        r3 = "-1";
        goto L16
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onLocalVideoStats(@NotNull ThunderEventHandler.LocalVideoStats r3) {
        Intrinsics.g(r3, "stats");
        super.onLocalVideoStats(r3);
        BroadcastComponent r0 = this.c;
        if (r0 == null) goto L11;
        tv.athena.live.base.manager.d r1 = r0.c();
        if (r1 == null) goto L11;
        tv.athena.live.base.manager.a r2 = r1.b();
        if (r2 == null) goto L11;
        String r4 = r2.e();
        if (r4 == null) goto L11;
        q(r3, r4);
    L11:
        tv.athena.live.component.business.utils.b.l.n(r3.encodedBitrate, r3.configBitRate);
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onNetworkQuality(@Nullable String r2, int r3, int r4) {
        super.onNetworkQuality(r2, r3, r4);
        AthCatonPromptInfo r5 = this.t;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isOpen() != true) goto L11;
        tv.athena.live.component.business.broadcasting.caton.a r6 = tv.athena.live.component.business.broadcasting.caton.a.p;
        if (r6 == null) goto L12;
        r6.o(r2, r3);
        return;
    L12:
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onRoomStats(@Nullable ThunderNotification.RoomStats r3) {
        super.onRoomStats(r3);
        if (r3 == null) goto L6;
        tv.athena.live.component.business.utils.b.l.o(r3.lastmileDelay, -1);
        return;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onVideoSizeChanged(@Nullable String r8, int r9, int r10, int r11) {
        super.onVideoSizeChanged(r8, r9, r10, r11);
        this.o.clear();
        this.p = false;
        this.m = 0;
        if (this.k == null) goto L7;
        ThunderVideoEncodeParam r12 = this.z.w();
        if (r12 == null) goto L7;
        w(this.j, r12.codeRate, r12.frameRate, r9, r10, r12.codecType);
    L7:
        AthCatonPromptInfo r13 = this.t;
        if (r13 == null) goto L10;
        String r14 = r13.getEuid();
    L12:
        if (TextUtils.equals(r14, r8) == false) goto L20;
        tv.athena.live.component.business.broadcasting.d r15 = this.a;
        if (r15 == null) goto L18;
        tv.athena.live.component.business.broadcasting.e r16 = r15.a();
        if (r16 == null) goto L18;
        r16.c(r9, r10, this.v);
    L18:
        s();
        tv.athena.live.component.business.utils.b.l.p(r9, r10);
        return;
    L20:
        return;
    L10:
        r14 = null;
        goto L12
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void openScreenCap(@NotNull FragmentActivity r3, @NotNull final Function1<? super Integer, Unit> r4) {
        Intrinsics.g(r3, "attachHost");
        Intrinsics.g(r4, "callback");
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L5;
        tv.athena.live.component.business.broadcasting.screencap.c r0 = new tv.athena.live.component.business.broadcasting.screencap.c(r3, new f(this, r4));
        this.k = r0;
        r0.h(new AnonymousClass2(r4));
        return;
    L5:
        new Handler(Looper.getMainLooper()).post(new g(this, r3, r4));
    }

    @NotNull
    public final Runnable r() {
        return this.u;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void registerAbsThunderEventListener(@NotNull tv.athena.live.basesdk.thunderblotwrapper.a r2) {
        Intrinsics.g(r2, "listener");
        this.z.A(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int registerVideoCaptureFrameObserver(@NotNull IVideoCaptureObserver r2) {
        Intrinsics.g(r2, "observer");
        return this.z.B(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    /* JADX INFO: renamed from: registerVideoCaptureFrameObserver */
    public Integer mo1010registerVideoCaptureFrameObserver(@Nullable IVideoCaptureObserver r2) {
        return this.z.C(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int registerVideoCaptureTextureObserver(@NotNull IGPUProcess r2) {
        Intrinsics.g(r2, "observer");
        return this.z.D(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    /* JADX INFO: renamed from: registerVideoCaptureTextureObserver */
    public Integer mo1011registerVideoCaptureTextureObserver(@Nullable IGPUProcess r2) {
        return this.z.E(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer removeLiveTranscodingTask(@NotNull String r2) {
        Intrinsics.g(r2, "taskId");
        return this.z.F(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer removePublishOriginStreamUrl(@NotNull String r2) {
        Intrinsics.g(r2, RemoteMessageConst.Notification.URL);
        return this.z.G(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer removeSubscribe(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "roomId");
        Intrinsics.g(r3, "uid");
        return this.z.H(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int sendMediaExtraInfo(@NotNull ByteBuffer r2, int r3) {
        Intrinsics.g(r2, RemoteMessageConst.DATA);
        return this.z.I(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer sendUserAppMsgData(@NotNull byte[] r2) {
        Intrinsics.g(r2, "msgData");
        return this.z.J(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setATHRtcVideoTransConfig(@NotNull tv.athena.live.basesdk.config.a r5) {
        Intrinsics.g(r5, "config");
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.z;
        if (r0 == null) goto L5;
        Integer r1 = r0.K(r5);
    L7:
        if (this.s == false) goto L13;
        tv.athena.live.component.business.broadcasting.d r2 = this.a;
        if (r2 == null) goto L13;
        tv.athena.live.component.business.broadcasting.e r3 = r2.a();
        if (r3 == null) goto L13;
        r3.c(0, 0, this.v);
    L13:
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "setATHRtcVideoTransConfig-------------" + r5 + ' ' + this.v + ' ' + r1);
        return r1;
    L5:
        r1 = null;
        goto L7
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setArea(int r2) {
        return this.z.L(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setAudioConfig(int r2, int r3, int r4) {
        return this.z.M(r2, r3, r4);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setAudioSourceType(int r2) {
        this.z.N(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setAudioVolumeIndication(int r2, int r3, int r4, int r5) {
        return this.z.O(r2, r3, r4, r5);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setCompressorParam(@NotNull ThunderRtcConstant.CompressorParam r2) {
        Intrinsics.g(r2, RemoteMessageConst.MessageBody.PARAM);
        return this.z.P(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setCustomVideoCamera(@Nullable tv.athena.live.vsprotocol.a r3) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "setCustomVideoCamera customVideoCamera = " + r3);
        this.v = r3;
        if (this.w != null) goto L5;
        this.w = new j(this);
    L5:
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L11;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L12;
        r1.d(r3, this.w);
        return;
    L12:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int setCustomVideoSource(@NotNull ThunderCustomVideoSource r2) {
        Intrinsics.g(r2, "videoSource");
        return this.z.Q(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setEnableCompressor(boolean r2) {
        return this.z.R(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setEnableEqualizer(boolean r2) {
        return this.z.S(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int setEnableInEarMonitor(boolean r2) {
        return this.z.T(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setEnableLimiter(boolean r2) {
        return this.z.U(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setEnableReverb(boolean r2) {
        return this.z.V(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setEqGains(@NotNull int[] r2) {
        Intrinsics.g(r2, "gains");
        return this.z.W(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setEqGainsParam(@NotNull float[] r2) {
        Intrinsics.g(r2, "gains");
        return this.z.X(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setExternalAudioProcessor(long r2) {
        this.z.Y(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setLimiterParam(@NotNull ThunderRtcConstant.LimterParam r2) {
        Intrinsics.g(r2, RemoteMessageConst.MessageBody.PARAM);
        return this.z.Z(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setLiveTranscodingTask(@NotNull String r2, @NotNull LiveTranscoding r3) {
        Intrinsics.g(r2, "taskId");
        Intrinsics.g(r3, "transcoding");
        return this.z.a0(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setLocalCanvasScaleMode(int r3) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "setLocalVideoMirrorMode------------- " + this.v);
        tv.athena.live.vsprotocol.a r0 = this.v;
        if (r0 == null) goto L8;
        if (r0 == null) goto L7;
        r0.a(r3);
    L7:
        return 0;
    L8:
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.z;
        if (r1 != null) goto L13;
        return null;
    L13:
        return r1.b0(r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setLocalVideoCanvas(@NotNull ThunderVideoCanvas r2) {
        Intrinsics.g(r2, "localThunderVideoCanvas");
        return this.z.c0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setLocalVideoMirrorMode(int r3) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "setLocalVideoMirrorMode-------------");
        tv.athena.live.vsprotocol.a r0 = this.v;
        if (r0 == null) goto L6;
        if (r0 != null) goto L11;
        return null;
    L11:
        return Integer.valueOf(r0.setLocalVideoMirrorMode(r3));
    L6:
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.z;
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.d0(r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int setMediaExtraInfoCallback(@NotNull IThunderMediaExtraInfoCallback r2) {
        Intrinsics.g(r2, "callback");
        return this.z.e0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setMediaMode(int r2) {
        return this.z.f0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setMicVolume(int r2) {
        return this.z.g0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setMultiVideoViewLayout(@NotNull ThunderMultiVideoViewParam r2) {
        Intrinsics.g(r2, "params");
        this.z.h0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setParameters(@NotNull String r2) {
        Intrinsics.g(r2, "options");
        return this.z.i0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setPreviewZOrderOnTop(boolean r2) {
        BroadcastView r0 = this.b;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int setRecordBackgroundSoundVolume(int r2) {
        return this.z.j0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setRemoteAudioStreamsVolume(@NotNull String r2, int r3) {
        Intrinsics.g(r2, "uid");
        this.z.k0(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setRemoteCanvasScaleMode(@NotNull String r2, int r3) {
        Intrinsics.g(r2, "uid");
        return this.z.l0(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setRemotePlayType(int r2) {
        this.z.m0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setRemoteVideoCanvas(@NotNull ThunderVideoCanvas r2) {
        Intrinsics.g(r2, "remoteView");
        return this.z.n0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setReverbExParameter(@NotNull ThunderRtcConstant.ReverbExParameter r2) {
        Intrinsics.g(r2, RemoteMessageConst.MessageBody.PARAM);
        return this.z.o0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Deprecated
    @Nullable
    public Integer setRoomConfig(int r2, int r3) {
        return this.z.p0(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setRoomMode(int r2) {
        this.z.q0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setRtcDefaultTransIdInAuto(int r2) {
        return this.z.r0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setSceneId(long r2) {
        this.z.s0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void setSoundEffect(int r2) {
        this.z.t0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setSubscribeVideoTransId(@NotNull String r2, int r3) {
        Intrinsics.g(r2, "uid");
        return this.z.u0(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setUse64bitUid(boolean r2) {
        return this.z.v0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int setVideoCaptureOrientation(int r2) {
        return this.z.w0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setVideoEncoderConfig(@NotNull ThunderVideoEncoderConfiguration r5) {
        Intrinsics.g(r5, "yyVideoConfig");
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.z;
        if (r0 == null) goto L5;
        Integer r1 = r0.x0(r5);
    L7:
        if (this.s == false) goto L13;
        tv.athena.live.component.business.broadcasting.d r2 = this.a;
        if (r2 == null) goto L13;
        tv.athena.live.component.business.broadcasting.e r3 = r2.a();
        if (r3 == null) goto L13;
        r3.c(0, 0, this.v);
    L13:
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "setVideoEncoderConfig-------------" + r5 + ' ' + this.v + ' ' + r1);
        return r1;
    L5:
        r1 = null;
        goto L7
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer setVoiceChanger(int r2) {
        return this.z.y0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public boolean startAudioSaver(@NotNull String r2, int r3, int r4) {
        Intrinsics.g(r2, "fileName");
        return this.z.A0(r2, r3, r4);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void startLive(@NotNull String r9, @NotNull String r10, @Nullable String r11, int r12, @Nullable IDataCallback<Integer> r13, @Nullable Integer r14) {
        Intrinsics.g(r9, "title");
        Intrinsics.g(r10, "coverUrl");
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L10;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L11;
        if (r14 != null) goto L8;
        Intrinsics.r();
    L8:
        r1.a(r9, r10, r11, r12, r14.intValue(), r13);
        return;
    L11:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void startLive(@NotNull StartLiveParams r2) {
        Intrinsics.g(r2, "startLiveParams");
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L9;
        r1.startLive(r2);
        return;
    L9:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void startPreview(@Nullable ViewGroup r4, int r5, @NotNull AthCatonPromptInfo r6) {
        Intrinsics.g(r6, "info");
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "startPreview-------------" + r4 + ' ' + this.v + ' ' + r6);
        this.t = r6;
        tv.athena.live.component.business.broadcasting.d r7 = this.a;
        if (r7 == null) goto L7;
        tv.athena.live.component.business.broadcasting.e r8 = r7.a();
        if (r8 == null) goto L7;
        r8.c(0, 0, this.v);
    L7:
        tv.athena.live.vsprotocol.a r9 = this.v;
        if (r9 == null) goto L18;
        if (r9 == null) goto L11;
        tv.athena.live.vsprotocol.b r10 = r9.e(r4, r5, new k());
    L12:
        IVideoEffectService r11 = (IVideoEffectService) tv.athena.core.axis.a.a.a(IVideoEffectService.class);
        if (r11 == null) goto L15;
        r11.setCustomVideoEffectHandler(r10);
    L15:
        tv.athena.live.basesdk.thunderblotwrapper.d r12 = this.z;
        if (r12 == null) goto L22;
        r12.d0(2);
        return;
    L22:
        return;
    L11:
        r10 = null;
        goto L12
    L18:
        BroadcastView r13 = this.b;
        if (r13 == null) goto L24;
        r13.j(r4);
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void startPreview(@Nullable ViewGroup r4, @NotNull StartPreviewParams r5, @NotNull AthCatonPromptInfo r6) {
        Intrinsics.g(r5, "params");
        Intrinsics.g(r6, "info");
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "startPreview-------------" + r4 + ' ' + this.v + ' ' + r6);
        this.t = r6;
        tv.athena.live.component.business.broadcasting.d r7 = this.a;
        if (r7 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r8 = r7.a();
        if (r8 == null) goto L8;
        r8.c(0, 0, this.v);
    L8:
        if (this.v == null) goto L19;
        tv.athena.live.vsprotocol.a.C2880a r9 = new tv.athena.live.vsprotocol.a.C2880a(r5.getMode(), r5.getSurfaceOnTop(), r5.getSurfaceMediaOverlay());
        tv.athena.live.vsprotocol.a r10 = this.v;
        if (r10 == null) goto L12;
        tv.athena.live.vsprotocol.b r11 = r10.g(r4, r9, new l());
    L13:
        IVideoEffectService r12 = (IVideoEffectService) tv.athena.core.axis.a.a.a(IVideoEffectService.class);
        if (r12 == null) goto L16;
        r12.setCustomVideoEffectHandler(r11);
    L16:
        tv.athena.live.basesdk.thunderblotwrapper.d r13 = this.z;
        if (r13 == null) goto L23;
        r13.d0(2);
        return;
    L23:
        return;
    L12:
        r11 = null;
        goto L13
    L19:
        BroadcastView r14 = this.b;
        if (r14 == null) goto L25;
        r14.j(r4);
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int startRecordBackgroundSound() {
        StringBuilder r0 = new StringBuilder();
        r0.append("startRecordBackgroundSound ");
        r0.append(this.k);
        r0.append(' ');
        r0.append(',');
        tv.athena.live.component.business.broadcasting.screencap.c r2 = this.k;
        if (r2 == null) goto L5;
        MediaProjection r3 = r2.e();
    L6:
        r0.append(r3);
        r0.append(',');
        r0.append(this.z);
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", r0.toString());
        tv.athena.live.component.business.broadcasting.screencap.c r1 = this.k;
        if (r1 == null) goto L12;
        MediaProjection r4 = r1.e();
        if (r4 == null) goto L14;
        tv.athena.live.basesdk.thunderblotwrapper.d r5 = this.z;
        r5.getClass();
        return r5.B0(r4);
    L14:
        return Integer.MIN_VALUE;
    L12:
        return Integer.MIN_VALUE;
    L5:
        r3 = null;
        goto L6
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer startVideoPreview() {
        return this.z.C0();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer stopAllRemoteAudioStreams(boolean r2) {
        return this.z.D0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer stopAllRemoteVideoStreams(boolean r2) {
        return this.z.E0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public boolean stopAudioSaver() {
        return this.z.F0();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void stopLive() {
        stopLive(null, null);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void stopLive(@Nullable String r2, @Nullable IDataCallback<LpfMedia.EndLiveResp> r3) {
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L9;
        r1.stopLive(r2, r3);
        return;
    L9:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void stopLive(@Nullable IDataCallback<LpfMedia.EndLiveResp> r3) {
        IAudioFilePlayer r0 = this.e;
        if (r0 == null) goto L5;
        r0.destroyAudioFilePlayer();
    L5:
        tv.athena.live.component.business.broadcasting.d r1 = this.a;
        if (r1 == null) goto L10;
        tv.athena.live.component.business.broadcasting.e r2 = r1.a();
        if (r2 == null) goto L10;
        r2.stopLive(null, r3);
    L10:
        BroadcastView r4 = this.b;
        if (r4 == null) goto L14;
        r4.g();
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer stopLocalAudioStream(boolean r2) {
        return this.z.G0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer stopLocalVideoStream(boolean r3) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "stopLocalVideoStream-------------" + r3 + ' ' + this.v);
        this.s = r3;
        if (r3 == false) goto L5;
        tv.athena.live.component.business.utils.b r0 = tv.athena.live.component.business.utils.b.l;
        r0.m();
        r0.l();
        this.x.removeCallbacks(this.y);
    L13:
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.z;
        if (r1 != null) goto L18;
        return null;
    L18:
        return r1.H0(r3);
    L5:
        AthCatonPromptInfo r2 = this.t;
        if (r2 != null) goto L8;
    L10:
        s();
        this.r = v.a();
        this.q = System.currentTimeMillis();
        tv.athena.live.component.business.utils.b.l.k();
        if (BaseDataConfig.M() == false) goto L13;
        this.x.post(this.y);
        goto L13
    L8:
        if (r2.isOpen() != true) goto L10;
        tv.athena.live.component.business.broadcasting.caton.a.p.s(this.t);
        goto L10
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void stopPreview() {
        tv.athena.live.utils.a.f("BroadcastViewModel", "stopPreview() " + this.v);
        if (this.v == null) goto L10;
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.z;
        if (r0 == null) goto L7;
        r0.H0(true);
    L7:
        tv.athena.live.vsprotocol.a r1 = this.v;
        if (r1 == null) goto L11;
        r1.stopPreview();
    L11:
        tv.athena.live.component.business.broadcasting.screencap.c r2 = this.k;
        if (r2 == null) goto L14;
        r2.i();
    L14:
        this.k = null;
        return;
    L10:
        this.z.H0(true);
        this.z.L0();
        goto L11
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public int stopRecordBackgroundSound() {
        return this.z.I0();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer stopRemoteAudioStream(@NotNull String r2, boolean r3) {
        Intrinsics.g(r2, "uid");
        return this.z.J0(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer stopRemoteVideoStream(@NotNull String r2, boolean r3) {
        Intrinsics.g(r2, "uid");
        return this.z.K0(r2, r3);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer stopVideoPreview() {
        tv.athena.live.utils.a.f("BroadcastViewModel", "stopPreview() " + this.v);
        tv.athena.live.vsprotocol.a r0 = this.v;
        if (r0 == null) goto L7;
        if (r0 == null) goto L6;
        r0.stopPreview();
    L6:
        int r1 = 0;
    L8:
        tv.athena.live.component.business.broadcasting.screencap.c r2 = this.k;
        if (r2 == null) goto L11;
        r2.i();
    L11:
        this.k = null;
        return Integer.valueOf(r1);
    L7:
        r1 = this.z.L0().intValue();
        goto L8
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void switchCamera() {
        boolean r0 = !this.d;
        this.d = r0;
        tv.athena.live.vsprotocol.a r2 = this.v;
        if (r2 == null) goto L9;
        if (r0 == false) goto L7;
        if (r2 == null) goto L13;
        r2.f(1);
        return;
    L13:
        return;
    L7:
        if (r2 == null) goto L15;
        r2.f(0);
        return;
    L15:
        return;
    L9:
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.z;
        if (r1 == null) goto L17;
        r1.M0(r0);
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer switchFrontCamera(boolean r3) {
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "switchFrontCamera bFront = " + r3 + ' ' + this.v);
        tv.athena.live.vsprotocol.a r0 = this.v;
        if (r0 != null) goto L5;
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = this.z;
        if (r1 != null) goto L17;
        return null;
    L17:
        return r1.M0(r3);
    L5:
        if (r3 == false) goto L8;
        if (r0 == null) goto L11;
        r0.f(1);
    L11:
        return 0;
    L8:
        if (r0 == null) goto L11;
        r0.f(0);
        goto L11
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void switchLocalVideoContainer(@Nullable ViewGroup r2) {
        BroadcastView r0 = this.b;
        if (r0 == null) goto L6;
        r0.l(r2);
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void takeMic(boolean r2) {
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L9;
        r1.takeMic(r2);
        return;
    L9:
        return;
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void unRegisterAbsThunderEventListener(@NotNull tv.athena.live.basesdk.thunderblotwrapper.a r2) {
        Intrinsics.g(r2, "listener");
        this.z.O0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void unRegisterAllAbsThunderEventListener() {
        this.z.N0();
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    @Nullable
    public Integer updateToken(@NotNull byte[] r2) {
        Intrinsics.g(r2, "token");
        return this.z.P0(r2);
    }

    @Override // tv.athena.live.api.broadcast.IBroadcastComponentApi
    public void uploadCoverUrl(@NotNull String r2, @Nullable IDataCallback<String> r3) {
        Intrinsics.g(r2, "imagePath");
        tv.athena.live.component.business.broadcasting.d r0 = this.a;
        if (r0 == null) goto L8;
        tv.athena.live.component.business.broadcasting.e r1 = r0.a();
        if (r1 == null) goto L9;
        r1.uploadCoverUrl(r2, r3);
        return;
    L9:
        return;
    }

    public final void v(@NotNull BroadcastComponent r3) {
        Intrinsics.g(r3, "broadcastComponent");
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "onCreate (" + r3 + ')');
        b(r3);
    }

    public final void z(@NotNull LpfHeartbeat.ReportLivePublishMediaParamReq r17) {
        Intrinsics.g(r17, "reportLivePublishMediaParamReq");
        LpfHeartbeat.EncodeMediaParam[] r4 = r17.param.encodeParams;
        if (r4.length != 1) goto L5;
        return;
    L5:
        Intrinsics.d(r4, "reportLivePublishMediaParamReq.param.encodeParams");
        int r7 = 0;
        Iterator r5 = kotlin.collections.j.h0(r4).iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        r7 = r7 + ((LpfHeartbeat.EncodeMediaParam) r5.next()).videoBitrate;
        goto L7
    L9:
        double r8 = r7;
        LpfHeartbeat.EncodeMediaParam[] r6 = r17.param.encodeParams;
        Intrinsics.d(r6, "reportLivePublishMediaParamReq.param.encodeParams");
        int r9 = kotlin.collections.j.h0(r6).size();
        double r10 = ((double) r17.param.configParam.videoBitrate) * ((double) r9);
        double r11 = r8 / r10;
        double r13 = BaseDataConfig.y();     // Catch: Exception -> L19
        String r0 = r17.streamRoomId;     // Catch: Exception -> L19
        tv.athena.live.utils.a.f("BroadcastComponentApiImpl", "safeStrategy [currentData : " + r8 + "] [size : " + r9 + "] [standardData : " + r10 + "] [percentage : " + r11 + "] [standardCalculaterate : " + r13 + "] [streamRoomId : " + r0 + ']');     // Catch: Exception -> L19
        if (r11 >= 0.0d) goto L14;
    L17:
        LpfHeartbeat.LivePublishQualityResult r3 = new LpfHeartbeat.LivePublishQualityResult();     // Catch: Exception -> L19
        r3.catonLevel = 1;     // Catch: Exception -> L19
        r3.liveUid = -1;     // Catch: Exception -> L19
        Intrinsics.d(r0, "streamRoomId");     // Catch: Exception -> L19
    L16:
        u(r0, r3);     // Catch: Exception -> L19
        return;
    L14:
        if (r11 > r13) goto L17;
        r3 = new LpfHeartbeat.LivePublishQualityResult();     // Catch: Exception -> L19
        r3.catonLevel = 4;     // Catch: Exception -> L19
        r3.liveUid = -1;     // Catch: Exception -> L19
        Intrinsics.d(r0, "streamRoomId");     // Catch: Exception -> L19
    L19:
        e = move-exception;
        tv.athena.live.utils.a.c("BroadcastComponentApiImpl", "safeStrategy [e : " + e.getMessage() + ']');
    }
}
