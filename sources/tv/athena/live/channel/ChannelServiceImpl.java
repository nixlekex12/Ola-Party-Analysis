package tv.athena.live.channel;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.google.protobuf.nano.h;
import com.thunder.livesdk.ThunderEngine;
import com.yy.liveplatform.proto.nano.LpfChannel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;
import tv.athena.annotation.MessageBinding;
import tv.athena.annotation.ServiceRegister;
import tv.athena.klog.api.KLog;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.channel.IChannelService;
import tv.athena.live.player.IAthLivePlayerEngine;
import tv.athena.live.utils.LiveRoomBeatHeartUtils;
import tv.athena.live.utils.l;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.ServiceUnicastEvent;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = IChannelService.class)
@Metadata
public final class ChannelServiceImpl extends tv.athena.live.basesdk.thunderblotwrapper.a implements IChannelService {
    public static final a g = null;
    private final ArrayList<IChannelService.EnterChannelListener> a;
    private IDataCallback<IChannelService.EnterChannelResult> b;
    private LpfChannel.EntranceChannelResp c;
    private final Handler d;
    private boolean e;
    private long f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends l.f<LpfChannel.EntranceChannelResp> {
        final /* synthetic */ ChannelServiceImpl b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        b(ChannelServiceImpl r1, long r2, String r4, long r5) {
            this.b = r1;
            this.c = r2;
            this.d = r4;
            this.e = r5;
        }

        @NotNull
        public LpfChannel.EntranceChannelResp a() {
            return new LpfChannel.EntranceChannelResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r5, @Nullable Exception r6) {
            Intrinsics.g(r5, "errorCode");
            tv.athena.live.utils.a.f("ChannelServiceImpl", "entranceChannelReq " + r5.getResultCode() + " - [msg: " + r5.getDescription() + ']');
            IDataCallback r7 = ChannelServiceImpl.h(this.b);
            if (r7 == null) goto L5;
            r7.onDataNotAvailable(r5.getResultCode(), r5.getDescription());
        L5:
            ChannelServiceImpl.j(this.b, null);
            tv.athena.core.sly.a.a.a(new tv.athena.live.channel.c(-1, String.valueOf(this.c), System.currentTimeMillis()));
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfChannel.EntranceChannelResp> r6) {
            Intrinsics.g(r6, "response");
            tv.athena.live.utils.a.f("ChannelServiceImpl", "entranceChannelReq [code : " + r6.getResultCode() + ']' + ((LpfChannel.EntranceChannelResp) r6.getMessage()));
            if (((LpfChannel.EntranceChannelResp) r6.getMessage()).code != 0) goto L6;
            ChannelServiceImpl.k(this.b, (LpfChannel.EntranceChannelResp) r6.getMessage());
            ChannelServiceImpl.i(this.b, this.d, String.valueOf(this.c), String.valueOf(this.e));
            LiveRoomBeatHeartUtils.f.h(this.c, this.e);
            tv.athena.core.sly.a.C2841a r7 = tv.athena.core.sly.a.a;
            tv.athena.live.channel.c r0 = new tv.athena.live.channel.c(0, String.valueOf(this.c), System.currentTimeMillis());
        L5:
            r7.a(r0);
            return;
        L6:
            LiveRoomBeatHeartUtils.f.d();
            IDataCallback r1 = ChannelServiceImpl.h(this.b);
            if (r1 == null) goto L9;
            int r2 = ((LpfChannel.EntranceChannelResp) r6.getMessage()).code;
            String r8 = ((LpfChannel.EntranceChannelResp) r6.getMessage()).message;
            Intrinsics.d(r8, "response.message.message");
            r1.onDataNotAvailable(r2, r8);
        L9:
            ChannelServiceImpl.j(this.b, null);
            r7 = tv.athena.core.sly.a.a;
            r0 = new tv.athena.live.channel.c(-1, String.valueOf(this.c), System.currentTimeMillis());
            goto L5
        }
    }

    @Metadata
    public static final class c extends l.f<LpfChannel.InviteUserToChannelResp> {
        final /* synthetic */ IDataCallback b;

        c(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfChannel.InviteUserToChannelResp a() {
            return new LpfChannel.InviteUserToChannelResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("ChannelCommonImpl", "inviteUserToChannelReq onMessageFail code " + r2);
            IDataCallback r4 = this.b;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfChannel.InviteUserToChannelResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("ChannelCommonImpl", "inviteUserToChannelReq onMessageSuccess code " + r3.getResultCode());
            IDataCallback r0 = this.b;
            if (r0 == null) goto L6;
            r0.onDataLoaded(Integer.valueOf(((LpfChannel.InviteUserToChannelResp) r3.getMessage()).code));
            return;
        }
    }

    @Metadata
    static final class d implements Runnable {
        final /* synthetic */ ChannelServiceImpl a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        d(ChannelServiceImpl r1, String r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ChannelServiceImpl.g(this.a) == true) goto L9;
            tv.athena.live.utils.a.f("ChannelServiceImpl", "joinRoom overtime channelId = " + this.b + " uid = " + this.c);
            IDataCallback r0 = ChannelServiceImpl.h(this.a);
            if (r0 == null) goto L7;
            r0.onDataNotAvailable(401, "join thunder Room overtime");
        L7:
            ChannelServiceImpl.j(this.a, null);
            return;
        }
    }

    @Metadata
    public static final class e extends l.f<LpfChannel.EntranceChannelResp> {
        e() {
        }

        @NotNull
        public LpfChannel.EntranceChannelResp a() {
            return new LpfChannel.EntranceChannelResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("ChannelServiceImpl", "leaveChannel request fail errorCode = " + r2);
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfChannel.EntranceChannelResp> r2) {
            Intrinsics.g(r2, "response");
            tv.athena.live.utils.a.f("ChannelServiceImpl", "leaveChannel request success ");
        }
    }

    static {
        g = new a(null);
    }

    public ChannelServiceImpl() {
        this.a = new ArrayList();
        this.d = new Handler(Looper.getMainLooper());
        this.f = -1;
        tv.athena.core.sly.a.a.b(this);
    }

    public static final /* synthetic */ boolean g(ChannelServiceImpl r0) {
        return r0.e;
    }

    public static final /* synthetic */ IDataCallback h(ChannelServiceImpl r0) {
        return r0.b;
    }

    public static final /* synthetic */ void i(ChannelServiceImpl r0, String r1, String r2, String r3) {
        r0.o(r1, r2, r3);
    }

    public static final /* synthetic */ void j(ChannelServiceImpl r0, IDataCallback r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void k(ChannelServiceImpl r0, LpfChannel.EntranceChannelResp r1) {
        r0.c = r1;
    }

    private final void l(long r4, String r6, long r7, boolean r9, String r10, String r11, String r12, String r13, l.f<LpfChannel.EntranceChannelResp> r14) {
        if (r7 > 0) goto L5;
        return;
    L5:
        if (r4 <= 0) goto L16;
        tv.athena.live.utils.a.f("ChannelServiceImpl", "channelModel.entranceChannel()  sid: " + r7 + ",uid: " + r4 + ", username: " + r6 + ", extend: " + r13);
        if (TextUtils.isEmpty(r6) == false) goto L9;
        r6 = String.valueOf(r4);
        tv.athena.live.utils.a.f("ChannelServiceImpl", "entranceChannel userName = " + r6);
    L9:
        LpfChannel.EntranceChannelReq r0 = new LpfChannel.EntranceChannelReq();
        r0.sid = r7;
        r0.uid = r4;
        r0.op = r9;
        r0.userName = r6;
        r0.password = r10;
        r0.token = r11;
        r0.positionToken = r12;
        if (r13 != null) goto L13;
        r13 = "";
    L13:
        r0.extend = r13;
        tv.athena.live.utils.a.f("ChannelServiceImpl", "entranceChannel req: " + r0);
        tv.athena.live.channel.a.a.a(r0, r14);
        return;
    }

    static /* synthetic */ void m(ChannelServiceImpl r15, long r16, String r18, long r19, boolean r21, String r22, String r23, String r24, String r25, l.f r26, int r27, Object r28) {
        if ((r27 & 2) == 0) goto L5;
        String r6 = "";
    L7:
        if ((r27 & 16) == 0) goto L9;
        String r10 = "";
    L11:
        if ((r27 & 32) == 0) goto L13;
        String r11 = "";
    L15:
        if ((r27 & 64) == 0) goto L17;
        String r12 = "";
    L19:
        if ((r27 & TJ.FLAG_FORCESSE3) == 0) goto L21;
        String r13 = "";
    L22:
        r15.l(r16, r6, r19, r21, r10, r11, r12, r13, r26);
        return;
    L21:
        r13 = r25;
        goto L22
    L17:
        r12 = r24;
        goto L19
    L13:
        r11 = r23;
        goto L15
    L9:
        r10 = r22;
        goto L11
    L5:
        r6 = r18;
        goto L7
    }

    private final void n(ServiceUnicastEvent r5) {
        if ("inviteUserToChannelNotice".equals(r5.getFuncName()) == true) goto L5;
        return;
    L5:
        if ("lpfChannel".equals(r5.getServerName()) == false) goto L19;
        LpfChannel.InviteUserToChannelNotice r6 = LpfChannel.InviteUserToChannelNotice.parseFrom(r5.getMessage());     // Catch: Exception -> L11
        KLog.i("ChannelServiceImpl", "inviteUserToChannelNotice,unicast:" + r6);     // Catch: Exception -> L11
        Iterator<IChannelService.EnterChannelListener> r1 = this.a.iterator();     // Catch: Exception -> L11
    L8:
        if (r1.hasNext() == false) goto L20;
        IChannelService.EnterChannelListener r2 = r1.next();     // Catch: Exception -> L11
        Intrinsics.d(r6, "unicast");     // Catch: Exception -> L11
        r2.onEnterChannel(r6);     // Catch: Exception -> L11
        goto L8
    L20:
        return;
    L11:
        e = move-exception;
        KLog.e("ChannelServiceImpl", "parse inviteUserToChannelNotice fail", e, new Object[0]);
        return;
    }

    private final void o(String r4, String r5, String r6) {
        this.f = Long.parseLong(r5);
        tv.athena.live.basesdk.thunderblotwrapper.e r0 = tv.athena.live.basesdk.thunderblotwrapper.e.h;
        r0.i();
        ThunderEngine r1 = r0.e();
        if (r1 == null) goto L5;
        r1.stopAllRemoteAudioStreams(true);
    L5:
        ThunderEngine r2 = r0.e();
        if (r2 == null) goto L8;
        r2.stopAllRemoteVideoStreams(true);
    L8:
        r0.c().g(this);
        if (r4 == null) goto L15;
        byte[] r7 = r4.getBytes(kotlin.text.b.b);
        Intrinsics.d(r7, "(this as java.lang.String).getBytes(charset)");
        int r8 = r0.h(r7, r5, r6);
        tv.athena.live.utils.a.f("ChannelServiceImpl", "call joinRoom = " + r5 + " uid = " + r6 + " joinRes=" + r8);
        if (r8 >= 0) goto L13;
        tv.athena.live.utils.a.f("ChannelServiceImpl", "joinRoom thunder failed channelId = " + r5 + " uid = " + r6);
    L13:
        this.e = false;
        this.d.removeCallbacksAndMessages(null);
        this.d.postDelayed(new d(this, r5, r6), 3000);
        return;
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void addEnterChannelListener(@NotNull IChannelService.EnterChannelListener r2) {
        Intrinsics.g(r2, "listener");
        if (this.a.contains(r2) == true) goto L6;
        this.a.add(r2);
        return;
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void entranceChannel(long r14, @Nullable String r16, long r17, @Nullable String r19, @Nullable String r20, @Nullable String r21, @Nullable String r22, @Nullable IDataCallback<IChannelService.EnterChannelResult> r23) {
        if (r14 > 0) goto L5;
    L6:
        tv.athena.live.utils.a.c("ChannelServiceImpl", "uid and sid must be greater than 0");
    L7:
        tv.athena.core.axis.a.a.a(IAthLivePlayerEngine.class);
        tv.athena.live.channel.a.e(tv.athena.live.channel.a.a, r17, null, 2, null);
        this.b = r23;
        this.c = null;
        tv.athena.core.sly.a.a.a(new tv.athena.live.channel.c(0, String.valueOf(r17), System.currentTimeMillis()));
        l(r14, r16, r17, true, r19, r20, r21, r22, new b(this, r17, r20, r14));
        return;
    L5:
        if (r17 > 0) goto L7;
        goto L6
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void entranceChannel(long r1, @Nullable String r3, @NotNull String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable IDataCallback<IChannelService.EnterChannelResult> r9) {
        Intrinsics.g(r4, "sid");
        throw new AndroidRuntimeException("****** 当前不支持String类型的SID ******");
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void inviteUserToChannelReq(long r10, long r12, @NotNull long[] r14, @NotNull String r15, @Nullable IDataCallback<Integer> r16) {
        Intrinsics.g(r14, "toUids");
        Intrinsics.g(r15, "extend");
        tv.athena.live.channel.a.a.b(r10, r12, r14, r15, new c(r16));
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void leaveChannel(long r16, long r18) {
        tv.athena.live.utils.a.f("ChannelServiceImpl", "leaveChannel sid = " + r18 + " current_sid = " + this.f + " uid = " + r16);
        long r6 = this.f;
        if (r6 != (-1)) goto L5;
    L7:
        LiveRoomBeatHeartUtils.f.d();
        tv.athena.live.channel.a.a.g(r18);
        m(this, r16, null, r18, false, null, null, null, null, new e(), 242, null);
        return;
    L5:
        if (r18 != r6) goto L7;
        tv.athena.live.basesdk.thunderblotwrapper.e r0 = tv.athena.live.basesdk.thunderblotwrapper.e.h;
        r0.c().i(this);
        r0.i();
        goto L7
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void leaveChannel(long r1, @NotNull String r3) {
        Intrinsics.g(r3, "sid");
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onError(int r3) {
        super.onError(r3);
        tv.athena.live.utils.a.f("ChannelServiceImpl", "joinRoom onError uid");
        IDataCallback<IChannelService.EnterChannelResult> r4 = this.b;
        if (r4 == null) goto L5;
        r4.onDataNotAvailable(400, "joinRoom onError");
    L5:
        this.b = null;
        this.e = true;
    }

    @Override // tv.athena.live.basesdk.thunderblotwrapper.a, com.thunder.livesdk.ThunderEventHandler
    public void onJoinRoomSuccess(@Nullable String r4, @Nullable String r5, int r6) {
        super.onJoinRoomSuccess(r4, r5, r6);
        tv.athena.live.utils.a.f("ChannelServiceImpl", "joinRoom success uid = " + r5);
        IDataCallback<IChannelService.EnterChannelResult> r7 = this.b;
        if (r7 == null) goto L5;
        r7.onDataLoaded(new IChannelService.EnterChannelResult(0, this.c));
    L5:
        if (r4 == null) goto L7;
        tv.athena.live.utils.a.f("ChannelServiceImpl", "joinRoom success post RoomStatusEvent ");
        tv.athena.core.sly.a.a.a(new tv.athena.live.channel.d(0, r4));
    L7:
        this.b = null;
        this.c = null;
        this.e = true;
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void onLeave() {
        tv.athena.core.sly.a.a.c(this);
    }

    @MessageBinding
    public final void registerUnicast(@NotNull ServiceUnicastEvent r4) {
        Intrinsics.g(r4, "event");
        KLog.i("ChannelServiceImpl", "funcName:", new Object[]{r4.getFuncName()});
        String r0 = r4.getFuncName();
        if (r0.hashCode() == (-1123036692)) goto L6;
        return;
    L6:
        if (r0.equals("inviteUserToChannelNotice") == false) goto L9;
        n(r4);
        return;
    }

    @Override // tv.athena.live.api.channel.IChannelService
    public void removeEnterChannelListener(@NotNull IChannelService.EnterChannelListener r2) {
        Intrinsics.g(r2, "listener");
        if (this.a.contains(r2) == false) goto L6;
        this.a.remove(r2);
        return;
    }
}
