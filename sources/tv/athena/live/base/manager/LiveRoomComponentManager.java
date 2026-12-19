package tv.athena.live.base.manager;

import android.text.TextUtils;
import com.yy.liveplatform.proto.nano.LpfLiveinfo;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.MessageBinding;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.channel.IChannelService;
import tv.athena.live.api.roominfov2.RoomInfoV2Api;
import tv.athena.live.base.LiveRoomBzMode;
import tv.athena.live.basesdk.config.BaseDataConfig;
import tv.athena.live.basesdk.liveroom.ApplicationStatus;
import tv.athena.live.utils.j;
import tv.athena.live.utils.l;
import tv.athena.live.utils.n;
import tv.athena.live.utils.t;
import tv.athena.service.api.ConnectStatus;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.SvcStateEvent;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LiveRoomComponentManager extends g {
    private final String f;
    private IChannelService g;
    private boolean h;
    private boolean i;
    private ConnectStatus j;

    @Metadata
    public static final class a extends l.f<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> {
        final /* synthetic */ LiveRoomComponentManager b;
        final /* synthetic */ l.f c;
        final /* synthetic */ String d;

        a(LiveRoomComponentManager r1, l.f r2, String r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        @NotNull
        public LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2 a() {
            return new LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r4, @Nullable Exception r5) {
            Intrinsics.g(r4, "errorCode");
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "registerChannelBroadcast onMessageFail(" + r4 + ')');
            l.f r0 = this.c;
            if (r0 == null) goto L6;
            r0.onMessageFail(r4, r5);
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> r6) {
            Intrinsics.g(r6, "response");
            l.f r0 = this.c;
            if (r0 == null) goto L6;
            r0.onMessageSuccess(r6);
        L6:
            if (((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r6.getMessage()).code == 0) goto L8;
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "getLiveRoomInfo onFailed code = " + ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r6.getMessage()).code);
            return;
        L8:
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r1 = ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r6.getMessage()).liveRoomInfo;
            if (r1 == null) goto L13;
            HashMap<String, LpfLiveroomtemplateV2.LiveRoomInfoV2> r2 = j.c.d();
            String r3 = this.d;
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r4 = ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r6.getMessage()).liveRoomInfo;
            Intrinsics.d(r4, "response.message.liveRoomInfo");
            r2.put(r3, r4);
            ((RoomInfoV2Api) this.b.b(RoomInfoV2Api.class)).handleRoomInfoV2(r1, ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r6.getMessage()).timestamp);
            return;
        }
    }

    @Metadata
    public static final class b extends l.f<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> {
        final /* synthetic */ LiveRoomComponentManager b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        b(LiveRoomComponentManager r1, IDataCallback r2, String r3, long r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
        }

        @NotNull
        public LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2 a() {
            return new LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            IDataCallback r4 = this.c;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> r12) {
            Intrinsics.g(r12, "response");
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "registerChannelBroadcast onMessageSuccess " + ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).code + ' ' + ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).liveRoomInfo);
            t.d.b("startFromRegisterBroadcastByStreamRoomId", "endByParseRoomInfoV2FromNet");
            if (((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).code == 0) goto L7;
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "registerChannelBroadcast onFailed code = " + ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).code);
            IDataCallback r0 = this.c;
            if (r0 == null) goto L11;
            r0.onDataNotAvailable(((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).code, r12.getDescption());
            return;
        L11:
            return;
        L7:
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r1 = ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).liveRoomInfo;
            if (r1 == null) goto L13;
            HashMap<String, LpfLiveroomtemplateV2.LiveRoomInfoV2> r2 = j.c.d();
            String r3 = this.d;
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r4 = ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).liveRoomInfo;
            Intrinsics.d(r4, "response.message.liveRoomInfo");
            r2.put(r3, r4);
            ((RoomInfoV2Api) this.b.b(RoomInfoV2Api.class)).handleRoomInfoV2(r1, ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).timestamp);
            LiveRoomComponentManager.g(this.b, this.d, ((LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2) r12.getMessage()).liveRoomInfo, this.c, this.e, "通过网络获取RoomInfo信息 ");
            return;
        }
    }

    @Metadata
    public static final class c implements IDataCallback<Integer> {
        final /* synthetic */ long a;
        final /* synthetic */ LiveRoomComponentManager b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        c(long r1, LiveRoomComponentManager r3, IDataCallback r4, String r5, long r6) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public void a(int r5) {
            IDataCallback r6 = this.c;
            if (r6 == null) goto L5;
            r6.onDataLoaded(0);
        L5:
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "registerChannelBroadcast setCommonViewModel [sid : " + this.a + "]streamRoomId : " + this.d + " isExtraRequestUpdateLiveRoomInfo:" + BaseDataConfig.G() + ' ');
            tv.athena.live.base.manager.a r7 = this.b.a;
            if (r7 == null) goto L9;
            r7.q(this.d);
        L9:
            if (BaseDataConfig.G() == false) goto L11;
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "getLiveRoomInfo after registerChannelBroadcast");
            LiveRoomComponentManager.e(this.b, this.d, null);
        L11:
            n.i(tv.athena.live.constants.a.k.d(), System.currentTimeMillis() - this.e, "0");
        }

        @Override // tv.athena.live.api.IDataCallback
        public /* bridge */ /* synthetic */ void onDataLoaded(Integer r1) {
            a(r1.intValue());
        }

        @Override // tv.athena.live.api.IDataCallback
        public void onDataNotAvailable(int r5, @NotNull String r6) {
            Intrinsics.g(r6, "desc");
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "registerChannelBroadcast onServiceFailed code = " + r5 + ", desc = " + r6);
            tv.athena.live.base.manager.a r0 = this.b.a;
            if (r0 == null) goto L5;
            r0.m(Boolean.FALSE);
        L5:
            IDataCallback r1 = this.c;
            if (r1 == null) goto L8;
            r1.onDataNotAvailable(r5, r6);
        L8:
            n.i(tv.athena.live.constants.a.k.d(), System.currentTimeMillis() - this.e, String.valueOf(r5) + "-100");
        }
    }

    @Metadata
    public static final class d implements IDataCallback<Integer> {
        final /* synthetic */ long a;
        final /* synthetic */ LiveRoomComponentManager b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ String d;

        d(long r1, LiveRoomComponentManager r3, IDataCallback r4, String r5) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public void a(int r4) {
            IDataCallback r5 = this.c;
            if (r5 == null) goto L5;
            r5.onDataLoaded(0);
        L5:
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "unRegisterBroadcastByStreamRoomId [streamRoomId : " + this.d + " ][sid : " + this.a + ']');
        }

        @Override // tv.athena.live.api.IDataCallback
        public /* bridge */ /* synthetic */ void onDataLoaded(Integer r1) {
            a(r1.intValue());
        }

        @Override // tv.athena.live.api.IDataCallback
        public void onDataNotAvailable(int r4, @NotNull String r5) {
            Intrinsics.g(r5, "desc");
            tv.athena.live.utils.a.f(LiveRoomComponentManager.f(this.b), "unRegisterBroadcastByStreamRoomId onServiceFailed [ code = " + r4 + ", ][desc = " + r5 + " ]");
            IDataCallback r0 = this.c;
            if (r0 == null) goto L6;
            r0.onDataNotAvailable(r4, r5);
            return;
        }
    }

    public LiveRoomComponentManager() {
        this.f = "LiveRoomComponentManager";
        this.j = ConnectStatus.UNKNOWN;
    }

    public static final /* synthetic */ void e(LiveRoomComponentManager r0, String r1, l.f r2) {
        r0.l(r1, r2);
    }

    public static final /* synthetic */ String f(LiveRoomComponentManager r0) {
        return r0.f;
    }

    public static final /* synthetic */ void g(LiveRoomComponentManager r0, String r1, LpfLiveroomtemplateV2.LiveRoomInfoV2 r2, IDataCallback r3, long r4, String r6) {
        r0.u(r1, r2, r3, r4, r6);
    }

    private final void i() {
        if (this.h == false) goto L5;
        return;
    L5:
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L7;
        r2.onCreate();
        goto L7
    L11:
        this.h = true;
    }

    private final void j() {
        k();
        tv.athena.core.sly.a.a.c(this);
    }

    private final void k() {
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r0 = this.c.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Class<? extends tv.athena.live.base.arch.a> r1 = r0.next();
        tv.athena.live.base.arch.a r2 = this.c.get(r1);
        if (r2 == null) goto L4;
        r2.onDestroy();
        goto L4
    L8:
        this.h = false;
    }

    private final void l(String r4, l.f<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> r5) {
        LpfLiveroomtemplateV2.GetLiveRoomInfoReqV2 r0 = new LpfLiveroomtemplateV2.GetLiveRoomInfoReqV2();
        r0.streamRoomId = r4;
        j.c.c(r0, new a(this, r5, r4));
    }

    private final void m(LiveRoomBzMode r2) {
        int r3 = i.a[r2.ordinal()];
        if (r3 != 1) goto L5;
        IChannelService r4 = new tv.athena.live.channel.b();
    L10:
        this.g = r4;
        return;
    L5:
        if (r3 != 2) goto L8;
        r4 = (IChannelService) tv.athena.core.axis.a.a.a(IChannelService.class);
        goto L10
    L8:
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void p(LiveRoomComponentManager r0, String r1, Long r2, List r3, LiveRoomBzMode r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = LiveRoomBzMode.NORMAL;
    L8:
        r0.o(r1, r2, r3, r4);
    }

    private final void u(String r14, LpfLiveroomtemplateV2.LiveRoomInfoV2 r15, IDataCallback<Integer> r16, long r17, String r19) {
        Boolean r1 = null;
        if (r15 == null) goto L7;
        LpfLiveinfo.ChannelLiveInfo r0 = r15.channelInfo;
        if (r0 == null) goto L7;
        Long r2 = Long.valueOf(r0.sid);
    L8:
        tv.athena.live.utils.a.f(this.f, "registerChannelBroadcast " + r2);
        if (r2 == null) goto L41;
        long r9 = r2.longValue();
        tv.athena.live.base.manager.a r3 = this.a;
        if (r3 == null) goto L13;
        Long r4 = r3.d();
    L14:
        if (r4 != null) goto L17;
    L33:
        tv.athena.live.base.manager.a r5 = this.a;
        if (r5 == null) goto L36;
        r5.p(r9);
    L36:
        tv.athena.live.base.manager.a r6 = this.a;
        if (r6 == null) goto L39;
        r6.m(Boolean.TRUE);
    L39:
        this.i = true;
        tv.athena.live.channel.a.a.d(r9, new c(r9, this, r16, r14, r17));
        return;
    L17:
        if (r4.longValue() != r9) goto L33;
        tv.athena.live.base.manager.a r7 = this.a;
        if (r7 == null) goto L21;
        Boolean r8 = r7.a();
    L23:
        if (Intrinsics.c(r8, Boolean.TRUE) == false) goto L33;
        String r10 = this.f;
        StringBuilder r11 = new StringBuilder();
        r11.append("registerChannelBroadcast repeat ");
        tv.athena.live.base.manager.a r12 = this.a;
        if (r12 == null) goto L27;
        Long r13 = r12.d();
    L28:
        r11.append(r13);
        r11.append(' ');
        tv.athena.live.base.manager.a r18 = this.a;
        if (r18 == null) goto L31;
        r1 = r18.a();
    L31:
        r11.append(r1);
        tv.athena.live.utils.a.f(r10, r11.toString());
        return;
    L27:
        r13 = null;
        goto L28
    L21:
        r8 = null;
        goto L23
    L13:
        r4 = null;
        goto L14
    L41:
        return;
    L7:
        r2 = null;
        goto L8
    }

    @MessageBinding
    public final void appStatus(@NotNull ApplicationStatus r4) {
        Intrinsics.g(r4, "applicationStatus");
        tv.athena.live.utils.a.f(this.f, "appStatus [status : " + r4.a() + ']');
        int r5 = i.b[r4.a().ordinal()];
        if (r5 != 1) goto L5;
        String r6 = this.f;
        String r0 = "appOnBackground";
    L9:
        tv.athena.live.utils.a.f(r6, r0);
        return;
    L5:
        if (r5 != 2) goto L11;
        r6 = this.f;
        r0 = "appOnForeground";
        goto L9
    }

    public final void h() {
        tv.athena.live.utils.a.f(this.f, "activatingThunderHandle()  " + this);
        tv.athena.live.basesdk.thunderblotwrapper.e.h.a(this);
    }

    @Deprecated
    public final void n(@Nullable Long r9, @NotNull tv.athena.live.base.manager.b r10, @NotNull LiveRoomBzMode r11) {
        Intrinsics.g(r10, "config");
        Intrinsics.g(r11, "liveRoomBzMode");
        p(this, null, r9, r10.e(), r11, 1, null);
    }

    public final void o(@Nullable String r4, @Nullable Long r5, @NotNull List<String> r6, @NotNull LiveRoomBzMode r7) {
        Intrinsics.g(r6, "componentConfigs");
        Intrinsics.g(r7, "liveRoomBzMode");
        if (r5 == null) goto L5;
        this.a.n(r5.longValue());
    L5:
        tv.athena.live.utils.a.f(this.f, "initComponent( " + r4 + ", " + r5 + ", " + r6 + ", " + r7 + ')');
        this.b.i(r7);
        m(r7);
        this.b.h(this);
        this.b.g(this.a);
        tv.athena.live.base.manager.c r8 = new tv.athena.live.base.manager.c();
        Iterator<String> r9 = r6.iterator();
    L7:
        if (r9.hasNext() == false) goto L9;
        r8.a(r9.next());
        goto L7
    L9:
        d(r8.c());
        c();
        i();
        tv.athena.live.utils.a.f(this.f, "initComponent [ athLiveSdkVersion : 2.2.2282-duowan");
    }

    @MessageBinding
    public final void onRoomStatusEvent(@NotNull tv.athena.live.channel.d r4) {
        Intrinsics.g(r4, "event");
        if (r4.a() != 0) goto L6;
        tv.athena.live.utils.a.f(this.f, "onRoomStatusEvent roomId " + r4.b());
        tv.athena.live.base.manager.a r0 = this.a;
        Intrinsics.d(r0, "mCommonViewModel");
        r0.q(r4.b());
        return;
    }

    @MessageBinding
    public final void onSvcStateEvent(@NotNull SvcStateEvent r6) {
        Intrinsics.g(r6, "event");
        String r0 = this.f;
        StringBuilder r1 = new StringBuilder();
        r1.append("onSvcStateEvent ");
        r1.append(r6.getStatus());
        r1.append(' ');
        tv.athena.live.base.manager.a r3 = this.a;
        if (r3 == null) goto L5;
        String r4 = r3.e();
    L6:
        r1.append(r4);
        r1.append(' ');
        r1.append(BaseDataConfig.G());
        tv.athena.live.utils.a.f(r0, r1.toString());
        if (BaseDataConfig.G() == true) goto L9;
        return;
    L9:
        ConnectStatus r2 = this.j;
        if (r2 == ConnectStatus.CLOSED) goto L14;
        if (r2 == ConnectStatus.CONNECTING) goto L14;
    L20:
        this.j = r6.getStatus();
        return;
    L14:
        if (r6.getStatus() != ConnectStatus.CONNECTED) goto L20;
        tv.athena.live.base.manager.a r5 = this.a;
        if (r5 == null) goto L20;
        String r7 = r5.e();
        if (r7 == null) goto L20;
        tv.athena.live.utils.a.f(this.f, "getLiveRoomInfo after network connected");
        l(r7, null);
        goto L20
    L5:
        r4 = null;
        goto L6
    }

    public final void q(long r12, @Nullable String r14, @NotNull String r15, @Nullable String r16, @Nullable String r17, @Nullable String r18, @Nullable String r19, @Nullable IDataCallback<IChannelService.EnterChannelResult> r20) {
        Intrinsics.g(r15, "sid");
        tv.athena.live.utils.a.f(this.f, "joinRoom [uid : " + r12 + " ; sid: " + r15 + " ] [LiveRoomComponentManager : " + this + " ]");
        tv.athena.core.sly.a.a.b(this);
        h();
        IChannelService r1 = this.g;
        if (r1 == null) goto L5;
        r1.entranceChannel(r12, r14, r15, r16, r17, r18, r19, r20);
    L5:
        i();
    }

    public final void r(boolean r4) {
        tv.athena.live.utils.a.f(this.f, "leave isPreLoad:" + r4);
        Iterator<Class<? extends tv.athena.live.base.arch.a>> r5 = this.c.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        tv.athena.live.base.arch.a r0 = this.c.get(r5.next());
        if (r0 == null) goto L4;
        r0.onLeave();
        goto L4
    L8:
        IChannelService r6 = this.g;
        if (r6 == null) goto L11;
        r6.onLeave();
    L11:
        tv.athena.core.sly.a.a.c(this);
    }

    public final void s(long r4, @NotNull String r6) {
        Intrinsics.g(r6, "sid");
        tv.athena.live.utils.a.f(this.f, "leaveRoom uid:" + r4 + ", sid:" + r6);
        tv.athena.live.base.manager.a r0 = this.a;
        if (r0 == null) goto L7;
        Long r1 = r0.d();
        if (r1 == null) goto L7;
        r1.longValue();
        v(r6, null);
    L7:
        tv.athena.live.base.manager.a r2 = this.a;
        if (r2 != null) goto L10;
    L13:
        IChannelService r3 = this.g;
        if (r3 == null) goto L16;
        r3.leaveChannel(r4, r6);
    L16:
        j();
        return;
    L10:
        if (r2.d() == null) goto L12;
        v(r6, null);
    L12:
        r2.l();
        goto L13
    }

    public final void t(@NotNull String r11, @Nullable String r12, @Nullable IDataCallback<Integer> r13) {
        Intrinsics.g(r11, "streamRoomId");
        long r8 = System.currentTimeMillis();
        tv.athena.live.utils.a.f(this.f, "registerBroadcastByStreamRoomId [streamRoomId: " + r11 + "]  [roomInfoV2Msg : " + r12 + "]  [callback :" + r13 + ']');
        t r0 = t.d;
        r0.a("startFromRegisterBroadcastByStreamRoomId");
        if (r12 != null) goto L11;
    L9:
        l(r11, new b(this, r13, r11, r8));
        return;
    L11:
        LpfLiveroomtemplateV2.LiveRoomInfoV2 r14 = LpfLiveroomtemplateV2.LiveRoomInfoV2.parseFrom(tv.athena.util.encode.a.a(r12, 0));     // Catch: Exception -> L7
        HashMap<String, LpfLiveroomtemplateV2.LiveRoomInfoV2> r2 = j.c.d();     // Catch: Exception -> L7
        String r3 = r14.channelInfo.streamRoomId;     // Catch: Exception -> L7
        Intrinsics.d(r3, "roomInfoV2.channelInfo.streamRoomId");     // Catch: Exception -> L7
        Intrinsics.d(r14, "roomInfoV2");     // Catch: Exception -> L7
        r2.put(r3, r14);     // Catch: Exception -> L7
        r0.b("startFromRegisterBroadcastByStreamRoomId", "endByParseRoomInfoV2Msg");     // Catch: Exception -> L7
        u(r11, r14, r13, r8, "业务透传过来");     // Catch: Exception -> L7
        ((RoomInfoV2Api) b(RoomInfoV2Api.class)).handleRoomInfoV2(r14);     // Catch: Exception -> L7
        tv.athena.live.utils.a.f(this.f, "registerBroadcastByStreamRoomId 业务透传字段解析完毕");     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        tv.athena.live.utils.a.c(this.f, "registerBroadcastByStreamRoomId 解析出错 " + e.getMessage());
        goto L9
    }

    public final void v(@NotNull String r11, @Nullable IDataCallback<Integer> r12) {
        Intrinsics.g(r11, "streamRoomId");
        String r0 = this.f;
        StringBuilder r1 = new StringBuilder();
        r1.append("unRegisterBroadcastByStreamRoomId ");
        r1.append(r11);
        r1.append(' ');
        tv.athena.live.base.manager.a r4 = this.a;
        Boolean r5 = null;
        if (r4 == null) goto L5;
        String r6 = r4.e();
    L6:
        r1.append(r6);
        r1.append(' ');
        tv.athena.live.base.manager.a r7 = this.a;
        if (r7 == null) goto L9;
        Boolean r8 = r7.a();
    L10:
        r1.append(r8);
        r1.append(' ');
        r1.append(this.i);
        tv.athena.live.utils.a.f(r0, r1.toString());
        tv.athena.live.base.manager.a r2 = this.a;
        if (r2 == null) goto L13;
        r2.m(Boolean.FALSE);
    L13:
        tv.athena.live.base.manager.a r3 = this.a;
        if (r3 == null) goto L16;
        String r9 = r3.e();
    L18:
        if (TextUtils.equals(r11, r9) == true) goto L20;
    L26:
        this.i = false;
        tv.athena.live.base.manager.a r10 = this.a;
        if (r10 == null) goto L32;
        Long r13 = r10.d();
        if (r13 == null) goto L33;
        long r14 = r13.longValue();
        tv.athena.live.channel.a.a.h(r14, new d(r14, this, r12, r11));
        return;
    L33:
        return;
    L32:
        return;
    L20:
        if (this.i == true) goto L26;
        String r15 = this.f;
        StringBuilder r16 = new StringBuilder();
        r16.append("unRegisterBroadcastByStreamRoomId ");
        r16.append("fail ");
        r16.append(r11);
        r16.append(' ');
        tv.athena.live.base.manager.a r17 = this.a;
        if (r17 == null) goto L24;
        r5 = r17.a();
    L24:
        r16.append(r5);
        tv.athena.live.utils.a.f(r15, r16.toString());
        return;
    L16:
        r9 = null;
        goto L18
    L9:
        r8 = null;
        goto L10
    L5:
        r6 = null;
        goto L6
    }
}
