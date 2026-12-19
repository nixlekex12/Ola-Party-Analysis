package tv.athena.live.component.business.link_mic;

import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.MessageBinding;
import tv.athena.annotation.ServiceRegister;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.link_mic.ILinkMicService;
import tv.athena.live.utils.l;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.ServiceUnicastEvent;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = ILinkMicService.class)
@Metadata
public final class LinkMicServiceImpl implements ILinkMicService {
    public static final a g = null;
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final ArrayList<ILinkMicService.LinkMicUnicastListener> e;
    private final tv.athena.live.component.business.link_mic.repository.a f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends l.f<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> {
        final /* synthetic */ IDataCallback b;

        b(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.ReplyInviteLiveInterconnectResp a() {
            return new LpfLiveinterconnect.ReplyInviteLiveInterconnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "refuseInviteLiveInterconnectReq onMessageFail [errorCode : " + r2.getResultCode() + ']');
            IDataCallback r4 = this.b;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "refuseInviteLiveInterconnectReq onMessageSuccess [code : " + ((LpfLiveinterconnect.ReplyInviteLiveInterconnectResp) r3.getMessage()).code + ']');
            if (((LpfLiveinterconnect.ReplyInviteLiveInterconnectResp) r3.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            r0.onDataNotAvailable(((LpfLiveinterconnect.ReplyInviteLiveInterconnectResp) r3.getMessage()).code, r3.getDescption());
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

    static {
        g = new a(null);
    }

    public LinkMicServiceImpl() {
        this.a = "inviteLiveInterconnectUnicast";
        this.b = "inviteLiveInterconnectResultUnicast";
        this.c = "liveInterconnectEndUnicast";
        this.d = "applyConnectUpdateUnicast";
        this.e = new ArrayList();
        this.f = new tv.athena.live.component.business.link_mic.repository.a();
        tv.athena.core.sly.a.a.b(this);
    }

    private final void a(byte[] r4) {
        LpfLiveinterconnect.InviteLiveInterconnectResultUnicast r5 = LpfLiveinterconnect.InviteLiveInterconnectResultUnicast.parseFrom(r4);
        tv.athena.live.utils.a.f("LinkMicServiceImpl", "handInviteLiveInterconnectResultUnicast [inviteconnectResultUnicast : " + r5 + ']');
        Iterator<ILinkMicService.LinkMicUnicastListener> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ILinkMicService.LinkMicUnicastListener r1 = r0.next();
        Intrinsics.d(r5, "inviteconnectResultUnicast");
        r1.onInviteLiveInterconnectResult(r5);
        goto L4
    }

    private final void b(byte[] r4) {
        LpfLiveinterconnect.InviteLiveInterconnectUnicast r5 = LpfLiveinterconnect.InviteLiveInterconnectUnicast.parseFrom(r4);
        tv.athena.live.utils.a.f("LinkMicServiceImpl", "handleInviteLiveInterconnectUnicast [inviteLiveInterconnectUnicast : " + r5 + ']');
        Iterator<ILinkMicService.LinkMicUnicastListener> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ILinkMicService.LinkMicUnicastListener r1 = r0.next();
        Intrinsics.d(r5, "inviteLiveInterconnectUnicast");
        r1.onInviteLiveInterconnect(r5);
        goto L4
    }

    private final void c(byte[] r4) {
        LpfLiveinterconnect.LiveInterconnectEndUnicast r5 = LpfLiveinterconnect.LiveInterconnectEndUnicast.parseFrom(r4);
        tv.athena.live.utils.a.f("LinkMicServiceImpl", "handleLiveInterconnectEndUnicast [liveInterconnectEndUnicast : " + r5 + ']');
        Iterator<ILinkMicService.LinkMicUnicastListener> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ILinkMicService.LinkMicUnicastListener r1 = r0.next();
        Intrinsics.d(r5, "liveInterconnectEndUnicast");
        r1.onLiveInterconnectEnd(r5);
        goto L4
    }

    private final void d(byte[] r4) {
        LpfLiveinterconnect.ApplyConnectUpdateUnicast r5 = LpfLiveinterconnect.ApplyConnectUpdateUnicast.parseFrom(r4);
        tv.athena.live.utils.a.f("LinkMicServiceImpl", "handleLiveInterconnectUpdateUnicast [" + r5 + ']');
        Iterator<ILinkMicService.LinkMicUnicastListener> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ILinkMicService.LinkMicUnicastListener r1 = r0.next();
        Intrinsics.d(r5, "unicastEvent");
        r1.onApplyConnectListUpdated(r5);
        goto L4
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicService
    public void addLinkMicUnicastListener(@NotNull ILinkMicService.LinkMicUnicastListener r3) {
        Intrinsics.g(r3, "listener");
        ArrayList<ILinkMicService.LinkMicUnicastListener> r0 = this.e;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.e.contains(r3) == true) goto L7;
        this.e.add(r3);     // Catch: Throwable -> L10
    L7:
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r0);
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicService
    public void refuseInviteLiveInterconnectReq(long r6, @NotNull LpfLiveinterconnect.LiveInterconnectInfo r8, int r9, int r10, boolean r11, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r12) {
        Intrinsics.g(r8, "replyInviteUserInfo");
        if (r6 > 0) goto L8;
        tv.athena.live.utils.a.f("LinkMicViewModel", "refuseInviteLiveInterconnectReq [sid : " + r6 + ']');
        if (r12 == null) goto L10;
        r12.onDataNotAvailable(-1000, "当前频道号值 异常");
        return;
    L10:
        return;
    L8:
        LpfLiveinterconnect.ReplyInviteLiveInterconnectReq r2 = new LpfLiveinterconnect.ReplyInviteLiveInterconnectReq();
        r2.sid = r6;
        r2.isAccept = false;
        r2.replyInviteUserInfo = r8;
        r2.businessType = r9;
        r2.position = r10;
        r2.isAutoReject = r11;
        tv.athena.live.utils.a.f("LinkMicViewModel", "refuseInviteLiveInterconnectReq [req : " + r2 + ']');
        this.f.j(r2, new b(r12));
    }

    @MessageBinding
    public final void registerUnicast(@NotNull ServiceUnicastEvent r3) {
        Intrinsics.g(r3, "event");
        String r0 = r3.getFuncName();
        if (Intrinsics.c(r0, this.a) == false) goto L6;
        b(r3.getMessage());
        return;
    L6:
        if (Intrinsics.c(r0, this.b) == false) goto L9;
        a(r3.getMessage());
        return;
    L9:
        if (Intrinsics.c(r0, this.c) == false) goto L12;
        c(r3.getMessage());
        return;
    L12:
        if (Intrinsics.c(r0, this.d) == false) goto L18;
        d(r3.getMessage());
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicService
    public void removeLinkMicUnicastListener(@NotNull ILinkMicService.LinkMicUnicastListener r3) {
        Intrinsics.g(r3, "listener");
        ArrayList<ILinkMicService.LinkMicUnicastListener> r0 = this.e;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.e.contains(r3) == false) goto L7;
        this.e.remove(r3);     // Catch: Throwable -> L10
    L7:
        Unit r4 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(r0);
    }
}
