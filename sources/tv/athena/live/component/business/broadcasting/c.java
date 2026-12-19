package tv.athena.live.component.business.broadcasting;

import android.content.Context;
import android.text.TextUtils;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.thunder.livesdk.ThunderExternalVideoSource;
import com.thunder.livesdk.ThunderVideoEncodeParam;
import com.thunder.livesdk.ThunderVideoFrameConsumer;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import com.yy.liveplatform.proto.nano.LpfMedia;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.broadcast.bean.StartLiveParams;
import tv.athena.live.api.roominfo.RoomInfoApi;
import tv.athena.live.utils.LiveRoomBeatHeartUtils;
import tv.athena.live.utils.l;
import tv.athena.live.utils.r;
import tv.athena.live.utils.x;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class c extends tv.athena.live.basesdk.thunderblotwrapper.a implements tv.athena.live.component.business.broadcasting.e {
    public static final a l = null;
    private tv.athena.live.base.manager.d a;
    private BroadcastComponent b;
    private String c;
    private String d;
    private tv.athena.live.basesdk.thunderblotwrapper.d e;
    private final r<Long> f;
    private final r<String> g;
    private boolean h;
    private boolean i;
    private final ArrayList<String> j;
    private StartLiveParams k;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends l.f<LpfMedia.UpdateMediaTypeResp> {
        final /* synthetic */ c b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        b(c r1, IDataCallback r2, int r3, int r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
        }

        @NotNull
        public LpfMedia.UpdateMediaTypeResp a() {
            return new LpfMedia.UpdateMediaTypeResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("changeLiveMediaType onMessageFail ");
            r0.append(r3.getResultCode());
            r0.append(" - ");
            r0.append(r3.getDescription());
            r0.append(' ');
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("BroadcastViewModel", r0.toString());
            this.c.onDataNotAvailable(r3.getResultCode(), r3.getDescription());
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.UpdateMediaTypeResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("BroadcastViewModel", "changeLiveMediaType.onMessageSuccess " + ((LpfMedia.UpdateMediaTypeResp) r4.getMessage()));
            if (((LpfMedia.UpdateMediaTypeResp) r4.getMessage()).code != 0) goto L5;
            c.h(this.b, this.d, this.e);
            this.c.onDataLoaded(r4.getMessage());
            return;
        L5:
            IDataCallback r0 = this.c;
            int r1 = ((LpfMedia.UpdateMediaTypeResp) r4.getMessage()).code;
            String r5 = ((LpfMedia.UpdateMediaTypeResp) r4.getMessage()).toString();
            Intrinsics.d(r5, "response.message.toString()");
            r0.onDataNotAvailable(r1, r5);
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.broadcasting.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C2856c extends l.f<LpfMedia.ChangeLiveRoomTypeResp> {
        final /* synthetic */ IDataCallback b;

        C2856c(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfMedia.ChangeLiveRoomTypeResp a() {
            return new LpfMedia.ChangeLiveRoomTypeResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("changeLiveRoomType onMessageFail ");
            r0.append(r3.getResultCode());
            r0.append(" - ");
            r0.append(r3.getDescription());
            r0.append(' ');
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("BroadcastViewModel", r0.toString());
            this.b.onDataNotAvailable(r3.getResultCode(), r3.getDescription());
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.ChangeLiveRoomTypeResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("BroadcastViewModel", "changeLiveRoomType.onMessageSuccess " + ((LpfMedia.ChangeLiveRoomTypeResp) r4.getMessage()));
            if (((LpfMedia.ChangeLiveRoomTypeResp) r4.getMessage()).code != 0) goto L5;
            this.b.onDataLoaded(r4.getMessage());
            return;
        L5:
            IDataCallback r0 = this.b;
            int r1 = ((LpfMedia.ChangeLiveRoomTypeResp) r4.getMessage()).code;
            String r5 = ((LpfMedia.ChangeLiveRoomTypeResp) r4.getMessage()).toString();
            Intrinsics.d(r5, "response.message.toString()");
            r0.onDataNotAvailable(r1, r5);
        }
    }

    @Metadata
    public static final class d extends l.f<LpfMedia.CheckLivePermissionResp> {
        final /* synthetic */ IDataCallback b;

        d(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfMedia.CheckLivePermissionResp a() {
            return new LpfMedia.CheckLivePermissionResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("BroadcastViewModel", "checkLivePermission onMessageFail " + r2.getResultCode() + " - " + r2.getDescription());
            this.b.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.CheckLivePermissionResp> r3) {
            Intrinsics.g(r3, "response");
            if (r3.getResultCode() != 0) goto L5;
            this.b.onDataLoaded(r3.getMessage());
            return;
        L5:
            tv.athena.live.utils.a.f("BroadcastViewModel", "checkLivePermission code = " + r3.getResultCode());
            this.b.onDataNotAvailable(r3.getResultCode(), r3.getDescption());
        }
    }

    @Metadata
    public static final class e extends ThunderExternalVideoSource {
        final /* synthetic */ tv.athena.live.basesdk.thunderblotwrapper.d a;
        final /* synthetic */ c b;
        final /* synthetic */ tv.athena.live.vsprotocol.a c;
        final /* synthetic */ BroadcastComponentApiImpl.b d;

        e(tv.athena.live.basesdk.thunderblotwrapper.d r1, c r2, tv.athena.live.vsprotocol.a r3, BroadcastComponentApiImpl.b r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.thunder.livesdk.ThunderExternalVideoSource
        public int getThunderVideoBufferType() {
            return 2;
        }

        @Override // com.thunder.livesdk.ThunderExternalVideoSource, com.thunder.livesdk.ThunderCustomVideoSource
        public boolean onDispose() {
            tv.athena.live.utils.a.f("BroadcastViewModel", "onDispose ----------------" + this.c);
            tv.athena.live.vsprotocol.a r0 = this.c;
            if (r0 == null) goto L7;
            r0.onDispose();
            return true;
        L7:
            return true;
        }

        @Override // com.thunder.livesdk.ThunderExternalVideoSource, com.thunder.livesdk.ThunderCustomVideoSource
        public boolean onInitialize(@Nullable ThunderVideoFrameConsumer r5) {
            tv.athena.live.utils.a.f("BroadcastViewModel", "onInitialize " + r5 + "----------------" + this.c);
            tv.athena.live.vsprotocol.a r0 = this.c;
            if (r0 == null) goto L11;
            BroadcastComponentApiImpl.b r2 = this.d;
            ThunderVideoEncodeParam r3 = this.a.w();
            if (r3 == null) goto L7;
            int r4 = r3.frameRate;
        L8:
            r0.i(new tv.athena.live.component.business.broadcasting.a(r5, r2, r4));
            return true;
        L7:
            r4 = 0;
            goto L8
        L11:
            return true;
        }

        @Override // com.thunder.livesdk.ThunderExternalVideoSource, com.thunder.livesdk.ThunderCustomVideoSource
        public boolean onStart() {
            tv.athena.live.utils.a.f("BroadcastViewModel", "onStart ----------------" + this.c);
            tv.athena.live.vsprotocol.a r0 = this.c;
            if (r0 == null) goto L5;
            r0.b();
        L5:
            this.b.c(0, 0, this.c);
            return true;
        }

        @Override // com.thunder.livesdk.ThunderExternalVideoSource, com.thunder.livesdk.ThunderCustomVideoSource
        public boolean onStop() {
            tv.athena.live.utils.a.f("BroadcastViewModel", "onStop ----------------" + this.c);
            tv.athena.live.vsprotocol.a r0 = this.c;
            if (r0 == null) goto L7;
            r0.d();
            return true;
        L7:
            return true;
        }
    }

    @Metadata
    public static final class f extends l.f<LpfMedia.StartLiveResp> {
        final /* synthetic */ c b;

        f(c r1) {
            this.b = r1;
        }

        @NotNull
        public LpfMedia.StartLiveResp a() {
            return new LpfMedia.StartLiveResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            tv.athena.live.utils.a.f("BroadcastViewModel", "startLive onMessageFail errorCode = " + r3 + " , " + r4);
            c.s(this.b, r3.getResultCode(), null, 2, null);
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.StartLiveResp> r9) {
            Intrinsics.g(r9, "response");
            tv.athena.live.utils.a.f("BroadcastViewModel", "startLive onMessageSuccess " + ((LpfMedia.StartLiveResp) r9.getMessage()).code + " , " + ((LpfMedia.StartLiveResp) r9.getMessage()));
            if (((LpfMedia.StartLiveResp) r9.getMessage()).code != 0) goto L71;
            c.o(this.b, ((LpfMedia.StartLiveResp) r9.getMessage()).token);
            tv.athena.live.base.manager.d r0 = c.j(this.b);
            if (r0 == null) goto L9;
            tv.athena.live.base.manager.a r1 = r0.b();
            if (r1 == null) goto L9;
            r1.p(((LpfMedia.StartLiveResp) r9.getMessage()).sid);
        L9:
            tv.athena.live.base.manager.d r2 = c.j(this.b);
            if (r2 == null) goto L14;
            tv.athena.live.base.manager.a r3 = r2.b();
            if (r3 == null) goto L14;
            Long r4 = r3.b();
        L15:
            String r5 = String.valueOf(r4);
            if (((LpfMedia.StartLiveResp) r9.getMessage()).sid > 0) goto L21;
            String r10 = "startLive [sid : " + ((LpfMedia.StartLiveResp) r9.getMessage()).sid + ']';
        L18:
            tv.athena.live.utils.a.f("BroadcastViewModel", r10);
            return;
        L21:
            if (TextUtils.isEmpty(c.m(this.b)) == false) goto L24;
            r10 = "startLive mToken isEmpty";
            goto L18
        L24:
            if (TextUtils.isEmpty(r5) == false) goto L26;
            r10 = "startLive mUid isEmpty";
            goto L18
        L26:
            c.n(this.b, true);
            String[] r6 = ((LpfMedia.StartLiveResp) r9.getMessage()).pushCDNUrl;
            Intrinsics.d(r6, "response.message.pushCDNUrl");
            if (r6.length != 0) goto L29;
            boolean r7 = true;
        L31:
            if ((!r7) == false) goto L36;
            String[] r8 = ((LpfMedia.StartLiveResp) r9.getMessage()).pushCDNUrl;
            Intrinsics.d(r8, "response.message.pushCDNUrl");
            int r11 = r8.length;
            int r12 = 0;
        L33:
            if (r12 >= r11) goto L36;
            c.k(this.b).add(r8[r12]);
            r12 = r12 + 1;
        L36:
            if (tv.athena.live.basesdk.thunderblotwrapper.e.h.b() == true) goto L47;
            tv.athena.live.utils.a.f("BroadcastViewModel", "startLive 主播 joinRoom 房间");
            tv.athena.live.basesdk.thunderblotwrapper.d r13 = c.l(this.b);
            if (r13 == null) goto L48;
            String r14 = c.m(this.b);
            if (r14 != null) goto L42;
            Intrinsics.r();
        L42:
            Charset r15 = kotlin.text.b.b;
            if (r14 == null) goto L46;
            byte[] r16 = r14.getBytes(r15);
            Intrinsics.d(r16, "(this as java.lang.String).getBytes(charset)");
            r13.y(r16, String.valueOf(((LpfMedia.StartLiveResp) r9.getMessage()).sid), r5);
            goto L48
        L46:
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        L48:
            tv.athena.live.basesdk.thunderblotwrapper.d r17 = c.l(this.b);
            if (r17 == null) goto L51;
            r17.A(this.b);
        L51:
            tv.athena.live.basesdk.thunderblotwrapper.d r18 = c.l(this.b);
            if (r18 == null) goto L61;
            String r19 = c.m(this.b);
            if (r19 != null) goto L56;
            Intrinsics.r();
        L56:
            Charset r20 = kotlin.text.b.b;
            if (r19 == null) goto L60;
            byte[] r21 = r19.getBytes(r20);
            Intrinsics.d(r21, "(this as java.lang.String).getBytes(charset)");
            r18.P0(r21);
            goto L61
        L60:
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        L61:
            BroadcastComponent r22 = c.i(this.b);
            if (r22 == null) goto L70;
            tv.athena.live.base.manager.d r23 = r22.c();
            if (r23 == null) goto L70;
            FragmentActivity r24 = r23.a();
            if (r24 == null) goto L70;
            Window r25 = r24.getWindow();
            if (r25 == null) goto L70;
            r25.setFlags(TJ.FLAG_FORCESSE3, TJ.FLAG_FORCESSE3);
        L70:
            tv.athena.live.channel.a.e(tv.athena.live.channel.a.a, ((LpfMedia.StartLiveResp) r9.getMessage()).sid, null, 2, null);
            return;
        L47:
            this.b.y();
            c.q(this.b);
            c.g(this.b, 0, ((LpfMedia.StartLiveResp) r9.getMessage()).extend);
            goto L48
        L29:
            r7 = false;
        L14:
            r4 = null;
            goto L15
        L71:
            c.g(this.b, ((LpfMedia.StartLiveResp) r9.getMessage()).code, ((LpfMedia.StartLiveResp) r9.getMessage()).extend);
        }
    }

    @Metadata
    public static final class g extends l.f<LpfMedia.EndLiveResp> {
        final /* synthetic */ IDataCallback b;

        g(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfMedia.EndLiveResp a() {
            return new LpfMedia.EndLiveResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            tv.athena.live.utils.a.f("BroadcastViewModel", "endLiveReq onMessageFail errorCode = " + r3 + ", " + r4);
            IDataCallback r5 = this.b;
            if (r5 == null) goto L6;
            r5.onDataNotAvailable(r3.getResultCode(), r3.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.EndLiveResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("BroadcastViewModel", "endLiveReq onMessageSuccess " + ((LpfMedia.EndLiveResp) r3.getMessage()).code + " , " + ((LpfMedia.EndLiveResp) r3.getMessage()));
            if (((LpfMedia.EndLiveResp) r3.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            r0.onDataNotAvailable(((LpfMedia.EndLiveResp) r3.getMessage()).code, r3.getDescption());
            return;
        L11:
            return;
        L7:
            IDataCallback r1 = this.b;
            if (r1 == null) goto L13;
            r1.onDataLoaded(r3.getMessage());
            return;
        }
    }

    @Metadata
    public static final class h implements x.c {
        final /* synthetic */ c a;
        final /* synthetic */ String b;
        final /* synthetic */ IDataCallback c;

        h(c r1, String r2, IDataCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // tv.athena.live.utils.x.c
        public void a() {
            tv.athena.live.utils.a.f("BroadcastViewModel", "uploadCoverUrl onFail()");
            IDataCallback r0 = this.c;
            if (r0 == null) goto L6;
            r0.onDataNotAvailable(-1, "uploadCoverUrl fail");
            return;
        }

        @Override // tv.athena.live.utils.x.c
        public void onSuccess(@Nullable String r3) {
            c.p(this.a, r3);
            if (r3 == null) goto L7;
            IDataCallback r0 = this.c;
            if (r0 == null) goto L11;
            r0.onDataLoaded(r3);
            return;
        L11:
            return;
        L7:
            IDataCallback r4 = this.c;
            if (r4 == null) goto L13;
            r4.onDataNotAvailable(-1, "uploadCoverUrl fail");
            return;
        }
    }

    static {
        l = new a(null);
    }

    public c() {
        this.f = new r();
        this.g = new r();
        this.j = new ArrayList();
    }

    public static final /* synthetic */ void g(c r0, int r1, String r2) {
        r0.r(r1, r2);
    }

    public static final /* synthetic */ void h(c r0, int r1, int r2) {
        r0.t(r1, r2);
    }

    public static final /* synthetic */ BroadcastComponent i(c r0) {
        return r0.b;
    }

    public static final /* synthetic */ tv.athena.live.base.manager.d j(c r0) {
        return r0.a;
    }

    public static final /* synthetic */ ArrayList k(c r0) {
        return r0.j;
    }

    public static final /* synthetic */ tv.athena.live.basesdk.thunderblotwrapper.d l(c r0) {
        return r0.e;
    }

    public static final /* synthetic */ String m(c r0) {
        return r0.c;
    }

    public static final /* synthetic */ void n(c r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void o(c r0, String r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void p(c r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void q(c r0) {
        r0.x();
    }

    private final void r(int r3, String r4) {
        tv.athena.live.utils.a.f("BroadcastViewModel", "changeStartLiveStatus (" + r3 + ", " + r4 + ')');
        if (r3 == 0) goto L12;
        StartLiveParams r0 = this.k;
        if (r0 == null) goto L17;
        IDataCallback<Integer> r1 = r0.getCallback();
        if (r1 == null) goto L17;
        if (r4 != null) goto L11;
        r4 = "";
    L11:
        r1.onDataNotAvailable(r3, r4);
    L17:
        this.k = null;
        return;
    L12:
        StartLiveParams r5 = this.k;
        if (r5 == null) goto L17;
        IDataCallback<Integer> r6 = r5.getCallback();
        if (r6 == null) goto L17;
        r6.onDataLoaded(Integer.valueOf(r3));
        goto L17
    }

    static /* synthetic */ void s(c r0, int r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.r(r1, r2);
    }

    private final void stopPreview() {
        tv.athena.live.utils.a.f("BroadcastViewModel", "stopPreview()");
        A();
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L5;
        r0.L0();
    L5:
        LiveRoomBeatHeartUtils.f.j();
    }

    private final void t(int r5, int r6) {
        tv.athena.live.utils.a.f("BroadcastViewModel", "dispatchMediaTypeChanged  old=" + v(r5) + "  new=" + v(r6));
        if (r6 != 3) goto L7;
        tv.athena.live.utils.a.g("BroadcastViewModel", "None mediaType is invalid");
        return;
    L7:
        if (r6 != 1) goto L25;
        if (r5 == 0) goto L21;
        if (r5 == 2) goto L15;
        if (r5 != 3) goto L65;
        tv.athena.live.basesdk.thunderblotwrapper.d r7 = this.e;
        if (r7 == null) goto L61;
        r7.G0(false);
        return;
    L61:
        return;
    L65:
        return;
    L15:
        tv.athena.live.basesdk.thunderblotwrapper.d r8 = this.e;
        if (r8 == null) goto L18;
        r8.G0(false);
    L18:
        tv.athena.live.basesdk.thunderblotwrapper.d r9 = this.e;
        if (r9 == null) goto L63;
    L23:
        r9.H0(true);
        return;
    L63:
        return;
    L21:
        r9 = this.e;
        if (r9 != null) goto L23;
        return;
    L25:
        if (r6 != 2) goto L43;
        if (r5 == 0) goto L39;
        if (r5 == 1) goto L33;
        if (r5 != 3) goto L70;
        tv.athena.live.basesdk.thunderblotwrapper.d r10 = this.e;
        if (r10 == null) goto L66;
    L32:
        r10.H0(false);
        return;
    L66:
        return;
    L70:
        return;
    L33:
        tv.athena.live.basesdk.thunderblotwrapper.d r11 = this.e;
        if (r11 == null) goto L36;
        r11.G0(true);
    L36:
        r10 = this.e;
        if (r10 != null) goto L32;
        return;
    L39:
        tv.athena.live.basesdk.thunderblotwrapper.d r12 = this.e;
        if (r12 == null) goto L69;
        r12.G0(true);
        return;
    L69:
        return;
    L43:
        if (r6 != 0) goto L60;
        if (r5 == 1) goto L57;
        if (r5 == 2) goto L54;
        if (r5 != 3) goto L76;
        tv.athena.live.basesdk.thunderblotwrapper.d r13 = this.e;
        if (r13 == null) goto L51;
        r13.G0(false);
    L51:
        tv.athena.live.basesdk.thunderblotwrapper.d r14 = this.e;
        if (r14 == null) goto L71;
    L53:
        r14.H0(false);
        return;
    L71:
        return;
    L76:
        return;
    L54:
        tv.athena.live.basesdk.thunderblotwrapper.d r15 = this.e;
        if (r15 == null) goto L73;
        r15.G0(false);
        return;
    L73:
        return;
    L57:
        r14 = this.e;
        if (r14 != null) goto L53;
        return;
    }

    private final int u() {
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L28;
        tv.athena.live.base.manager.g r1 = r0.c();
        if (r1 == null) goto L33;
        RoomInfoApi r2 = (RoomInfoApi) r1.b(RoomInfoApi.class);
        if (r2 == null) goto L34;
        Map<Integer, LpfLiveinterconnect.LiveInterconnectInfo> r3 = r2.getMicInfos();
        if (r3 == null) goto L35;
        Iterator<T> r4 = r3.entrySet().iterator();
    L12:
        if (r4.hasNext() == false) goto L36;
        Map.Entry r5 = (Map.Entry) r4.next();
        tv.athena.live.base.manager.d r6 = this.a;
        Long r7 = null;
        if (r6 == null) goto L18;
        tv.athena.live.base.manager.a r8 = r6.b();
        if (r8 == null) goto L18;
        Long r9 = r8.b();
    L19:
        LpfLiveinterconnect.LiveInterconnectInfo r10 = (LpfLiveinterconnect.LiveInterconnectInfo) r5.getValue();
        if (r10 == null) goto L25;
        LpfUser.UserInfo r11 = r10.user;
        if (r11 == null) goto L25;
        r7 = Long.valueOf(r11.uid);
    L25:
        if (Intrinsics.c(r9, r7) == false) goto L12;
        return ((LpfLiveinterconnect.LiveInterconnectInfo) r5.getValue()).mediaType;
    L18:
        r9 = null;
        goto L19
    L36:
        return 3;
    L35:
        return 3;
    L34:
        return 3;
    L33:
        return 3;
    L28:
        return 3;
    }

    private final String v(int r2) {
        if (r2 != 0) goto L4;
        return "MT_AV";
    L4:
        if (r2 != 1) goto L6;
        return "MT_AUD";
    L6:
        if (r2 != 2) goto L8;
        return "MT_VIDEO";
    L8:
        if (r2 != 3) goto L15;
        return "MT_NONE";
    L15:
        return String.valueOf(r2);
    }

    private final void w() {
        Iterator<T> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        String r1 = (String) r0.next();
        tv.athena.live.basesdk.thunderblotwrapper.d r2 = this.e;
        if (r2 == null) goto L8;
        Integer r3 = r2.G(r1);
    L9:
        tv.athena.live.utils.a.f("BroadcastViewModel", "removePublishRtmpUrl " + r1 + " ; value = " + r3);
        goto L4
    L8:
        r3 = null;
        goto L9
    L10:
        this.j.clear();
    }

    private final void x() {
        Iterator<T> r0 = this.j.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        String r1 = (String) r0.next();
        tv.athena.live.basesdk.thunderblotwrapper.d r2 = this.e;
        if (r2 == null) goto L8;
        Integer r3 = r2.a(r1);
    L9:
        Integer r8 = r3;
        tv.athena.live.utils.a.f("BroadcastViewModel", "startPublishRtmpUrl [value : " + r8 + " ] ; [" + r1 + " ; 播放地址：" + (kotlin.text.h.J(kotlin.text.h.J(r1, "rtmp", "http", false, 4, null), "push", "pull", false, 4, null) + ".m3u8") + ']');     // Catch: Exception -> L12
    L12:
        e = move-exception;
        e.printStackTrace();
        goto L4
    L8:
        r3 = null;
        goto L9
    }

    private final void z() {
    }

    public void A() {
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L5;
        tv.athena.live.utils.a.f("BroadcastViewModel", "stopPublishStream()");
        r0.G0(true);
        r0.H0(true).intValue();
    L5:
        LiveRoomBeatHeartUtils.f.j();
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    @Deprecated
    public void a(@NotNull String r14, @NotNull String r15, @Nullable String r16, int r17, int r18, @Nullable IDataCallback<Integer> r19) {
        Intrinsics.g(r14, "title");
        Intrinsics.g(r15, "coverUrl");
        startLive(new StartLiveParams(r14, r15, r16, r17, null, 0, r18, false, r19, 176, null));
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void b(@NotNull BroadcastComponent r3) {
        Intrinsics.g(r3, "component");
        tv.athena.live.utils.a.f("BroadcastViewModel", "setComponent(" + r3 + ')');
        this.b = r3;
        if (r3 != null) goto L5;
        Intrinsics.r();
    L5:
        tv.athena.live.base.manager.d r4 = r3.c();
        this.a = r4;
        if (r4 == null) goto L8;
        tv.athena.live.basesdk.thunderblotwrapper.d r5 = r4.e();
    L9:
        this.e = r5;
        if (r5 == null) goto L13;
        r5.A(this);
        return;
    L13:
        return;
    L8:
        r5 = null;
        goto L9
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void c(int r4, int r5, @Nullable tv.athena.live.vsprotocol.a r6) {
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L21;
        ThunderVideoEncodeParam r1 = r0.w();
        if (r1 == null) goto L22;
        tv.athena.live.utils.a.f("BroadcastViewModel", "onVideoEncodeSizeChange width = " + r1.width + ",height = " + r1.height + ',' + r4 + ',' + r5);
        if (r4 == 0) goto L12;
        if (r5 == 0) goto L12;
        if (r6 == null) goto L14;
    L11:
        r6.c(r4, r5);
    L14:
        boolean r7 = r6 instanceof tv.athena.live.component.business.broadcasting.a;
        Object r8 = r6;
        if (r7 == true) goto L17;
        r8 = null;
    L17:
        tv.athena.live.component.business.broadcasting.a r9 = (tv.athena.live.component.business.broadcasting.a) r8;
        if (r9 == null) goto L23;
        r9.a(r1.frameRate);
        return;
    L23:
        return;
    L12:
        if (r6 == null) goto L14;
        r4 = r1.width;
        r5 = r1.height;
        goto L11
    L22:
        return;
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void changeLiveMediaType(int r8, @NotNull IDataCallback<LpfMedia.UpdateMediaTypeResp> r9) {
        Intrinsics.g(r9, "callBack");
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L7;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.d();
    L9:
        if (r2 != null) goto L11;
    L15:
        tv.athena.live.utils.a.f("BroadcastViewModel", "changeLiveMediaType() sid is invalid");
        r9.onDataNotAvailable(-1, "sid is invalid");
        return;
    L11:
        if (r2.longValue() <= 0) goto L15;
        LpfMedia.UpdateMediaTypeReq r3 = new LpfMedia.UpdateMediaTypeReq();
        r3.sid = r2.longValue();
        r3.mediaType = r8;
        tv.athena.live.component.business.broadcasting.repository.a.a.a(r3, new b(this, r9, u(), r8));
        tv.athena.live.utils.a.f("BroadcastViewModel", "changeLiveMediaType " + r3);
        return;
    L7:
        r2 = null;
        goto L9
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void changeLiveRoomType(int r8, @NotNull IDataCallback<LpfMedia.ChangeLiveRoomTypeResp> r9) {
        Intrinsics.g(r9, "callBack");
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L7;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.d();
    L9:
        if (r2 != null) goto L11;
    L15:
        tv.athena.live.utils.a.f("BroadcastViewModel", "changeLiveRoomType() sid is invalid");
        r9.onDataNotAvailable(-1, "sid is invalid");
        return;
    L11:
        if (r2.longValue() <= 0) goto L15;
        LpfMedia.ChangeLiveRoomTypeReq r3 = new LpfMedia.ChangeLiveRoomTypeReq();
        r3.sid = r2.longValue();
        r3.targetLiveBzType = r8;
        r3.positionStretchType = 2;
        tv.athena.live.component.business.broadcasting.repository.a.a.b(r3, new C2856c(r9));
        tv.athena.live.utils.a.f("BroadcastViewModel", "changeLiveRoomType " + r3);
        return;
    L7:
        r2 = null;
        goto L9
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void checkLivePermission(int r3, @NotNull IDataCallback<LpfMedia.CheckLivePermissionResp> r4) {
        Intrinsics.g(r4, "callBack");
        LpfMedia.CheckLivePermissionReq r0 = new LpfMedia.CheckLivePermissionReq();
        r0.liveBzType = r3;
        tv.athena.live.utils.a.f("BroadcastViewModel", "checkLivePermission " + r0);
        tv.athena.live.component.business.broadcasting.repository.a.a.c(r0, new d(r4));
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void d(@Nullable tv.athena.live.vsprotocol.a r3, @Nullable BroadcastComponentApiImpl.b r4) {
        tv.athena.live.utils.a.f("BroadcastViewModel", "setCustomVideoCamera " + r3);
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L6;
        r0.Q(new e(r0, this, r3, r4));
        return;
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void onDestroy() {
        tv.athena.live.utils.a.f("BroadcastViewModel", "onDestroy");
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L5;
        r0.O0(this);
    L5:
        this.h = false;
        this.i = false;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onJoinRoomSuccess(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.g(r3, "room");
        Intrinsics.g(r4, "uid");
        super.onJoinRoomSuccess(r3, r4, r5);
        tv.athena.live.utils.a.f("BroadcastViewModel", "onJoinRoomSuccess [room : " + r3 + "], [uid: " + r4 + " ], [elapsed : " + r5 + "] , [hasStartLive : " + this.h + ']');
        if (this.h == false) goto L5;
        s(this, 0, null, 2, null);
        y();
        x();
        z();
    L5:
        tv.athena.live.utils.a.f("BroadcastViewModel", "joinRoom success post RoomStatusEvent ");
        tv.athena.live.base.manager.d r6 = this.a;
        if (r6 == null) goto L11;
        tv.athena.live.base.manager.a r7 = r6.b();
        if (r7 == null) goto L12;
        r7.q(r3);
        return;
    L12:
        return;
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void onLeave() {
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L6;
        r0.O0(this);
        return;
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void startLive(@NotNull StartLiveParams r4) {
        Intrinsics.g(r4, "startLiveParams");
        LpfMedia.StartLiveReq r0 = new LpfMedia.StartLiveReq();
        r0.title = r4.getTitle();
        if (r4.getCoverUrl().length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        String r2 = r4.getCoverUrl();
    L12:
        r0.uploadCoverUrl = r2;
        r0.liveBzType = r4.getLiveBzType();
        r0.extend = r4.getExtend();
        String r3 = r4.getTargetSid();
        if (r3 == null) goto L15;
        r0.sid = Long.parseLong(r3);
    L15:
        r0.interconnectPosition = r4.getInterconnectPosition();
        tv.athena.live.utils.a.f("BroadcastViewModel", "startLive (" + r0 + ')');
        tv.athena.live.basesdk.thunderblotwrapper.d r5 = this.e;
        if (r5 == null) goto L18;
        r5.N(r4.getAudioSourceType());
    L18:
        this.k = r4;
        tv.athena.live.component.business.broadcasting.repository.a.a.f(r0, new f(this));
        return;
    L8:
        r2 = this.d;
        if (r2 != null) goto L12;
        r2 = "";
        goto L12
    L5:
        r1 = false;
        goto L6
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void stopLive(@Nullable String r3, @Nullable IDataCallback<LpfMedia.EndLiveResp> r4) {
        tv.athena.live.utils.a.f("BroadcastViewModel", "endLiveReq ");
        LpfMedia.EndLiveReq r5 = new LpfMedia.EndLiveReq();
        tv.athena.live.component.business.broadcasting.repository.a.a.d(r5, new g(r4));
        tv.athena.live.base.manager.d r6 = this.a;
        if (r6 == null) goto L9;
        tv.athena.live.base.manager.a r7 = r6.b();
        if (r7 == null) goto L9;
        Long r8 = r7.d();
        if (r8 == null) goto L9;
        long r9 = r8.longValue();
        tv.athena.live.channel.a.a.g(r9);
    L9:
        stopPreview();
        tv.athena.live.basesdk.thunderblotwrapper.d r10 = this.e;
        if (r10 == null) goto L12;
        r10.O0(this);
    L12:
        w();
        tv.athena.live.basesdk.thunderblotwrapper.d r11 = this.e;
        if (r11 == null) goto L15;
        r11.z();
    L15:
        LiveRoomBeatHeartUtils.f.j();
        this.h = false;
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void takeMic(boolean r3) {
        tv.athena.live.utils.a.f("BroadcastViewModel", "takeMic (" + r3 + ") ");
        this.i = r3;
        if (r3 == false) goto L5;
        y();
        z();
        return;
    L5:
        tv.athena.live.basesdk.thunderblotwrapper.d r4 = this.e;
        if (r4 == null) goto L8;
        r4.H0(true);
    L8:
        tv.athena.live.basesdk.thunderblotwrapper.d r5 = this.e;
        if (r5 == null) goto L13;
        r5.G0(true);
        return;
    }

    @Override // tv.athena.live.component.business.broadcasting.e
    public void uploadCoverUrl(@NotNull String r4, @Nullable IDataCallback<String> r5) {
        Intrinsics.g(r4, "imagePath");
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L7;
        FragmentActivity r1 = r0.a();
        if (r1 == null) goto L7;
        Context r2 = r1.getApplicationContext();
    L8:
        if (r2 == null) goto L11;
        tv.athena.live.utils.a.f("BroadcastViewModel", "uploadCoverUrl [" + r4 + ']');
        x.d().h(r2, r4, new h(this, r4, r5));
        return;
    L11:
        return;
    L7:
        r2 = null;
        goto L8
    }

    public void y() {
        tv.athena.live.basesdk.thunderblotwrapper.d r0 = this.e;
        if (r0 == null) goto L5;
        tv.athena.live.utils.a.f("BroadcastViewModel", "startPublishStream()");
        r0.G0(false);
        r0.H0(false).intValue();
    L5:
        BroadcastComponent r1 = this.b;
        Long r2 = null;
        if (r1 == null) goto L12;
        tv.athena.live.base.manager.d r3 = r1.c();
        if (r3 == null) goto L12;
        tv.athena.live.base.manager.a r4 = r3.b();
        if (r4 == null) goto L12;
        Long r5 = r4.d();
    L13:
        BroadcastComponent r6 = this.b;
        if (r6 == null) goto L20;
        tv.athena.live.base.manager.d r7 = r6.c();
        if (r7 == null) goto L20;
        tv.athena.live.base.manager.a r8 = r7.b();
        if (r8 == null) goto L20;
        r2 = r8.b();
    L20:
        if (r5 != null) goto L23;
        tv.athena.live.utils.a.c("BroadcastViewModel", "startLiveHeartbeat error, current sid is invalid");
        return;
    L23:
        if (r2 != null) goto L26;
        tv.athena.live.utils.a.c("BroadcastViewModel", "startLiveHeartbeat error, current uid is invalid");
        return;
    L26:
        LiveRoomBeatHeartUtils.f.i(r5.longValue(), r2.longValue());
        return;
    L12:
        r5 = null;
        goto L13
    }
}
