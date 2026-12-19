package tv.athena.live.component.business.link_mic;

import android.view.ViewGroup;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import com.yy.liveplatform.proto.nano.LpfMedia;
import java.nio.charset.Charset;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.broadcast.IBroadcastComponentApi;
import tv.athena.live.api.link_mic.ILinkMicService;
import tv.athena.live.api.roominfo.RoomInfoApi;
import tv.athena.live.api.videoarea.VideoAreaComponentApi;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class d implements tv.athena.live.base.arch.d, ILinkMicService.LinkMicUnicastListener {
    public static final a j = null;
    private tv.athena.live.base.manager.d a;
    private final tv.athena.live.component.business.link_mic.repository.a b;
    private tv.athena.live.basesdk.thunderblotwrapper.d c;
    private VideoAreaComponentApi d;
    private IBroadcastComponentApi e;
    private HashMap<String, String> f;
    private final t<LpfLiveinterconnect.ApplyConnectUpdateUnicast> g;
    private final tv.athena.live.component.business.link_mic.a h;

    @NotNull
    private final LinkMicComponent i;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends tv.athena.live.utils.l.f<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> {
        final /* synthetic */ d b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ Long d;

        b(d r1, IDataCallback r2, Long r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        @NotNull
        public LpfLiveinterconnect.ReplyInviteLiveInterconnectResp a() {
            return new LpfLiveinterconnect.ReplyInviteLiveInterconnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "acceptInviteLiveInterconnectReq onMessageFail [code : " + r2.getResultCode() + ']');
            IDataCallback r4 = this.c;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "acceptInviteLiveInterconnectReq onMessageSuccess [code : " + ((LpfLiveinterconnect.ReplyInviteLiveInterconnectResp) r3.getMessage()).code + ']');
            if (((LpfLiveinterconnect.ReplyInviteLiveInterconnectResp) r3.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.c;
            if (r0 == null) goto L14;
            r0.onDataNotAvailable(((LpfLiveinterconnect.ReplyInviteLiveInterconnectResp) r3.getMessage()).code, r3.getDescption());
            return;
        L14:
            return;
        L7:
            IDataCallback r1 = this.c;
            if (r1 == null) goto L10;
            r1.onDataLoaded(r3.getMessage());
        L10:
            RoomInfoApi r4 = (RoomInfoApi) this.b.n().d().b(RoomInfoApi.class);
            if (r4 == null) goto L16;
            r4.getLiveRoomInfo(this.d.longValue());
            return;
        }
    }

    @Metadata
    public static final class c extends tv.athena.live.utils.l.f<LpfLiveinterconnect.InviteLiveInterconnectResp> {
        final /* synthetic */ IDataCallback b;

        c(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.InviteLiveInterconnectResp a() {
            return new LpfLiveinterconnect.InviteLiveInterconnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "cancelSendInviteReq onMessageFail " + r2.getResultCode() + " - " + r2.getDescription());
            IDataCallback r4 = this.b;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.InviteLiveInterconnectResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "cancelSendInviteReq onMessageSuccess [" + ((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).code + "] ");
            if (((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            int r1 = ((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).code;
            String r5 = ((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).extend;
            Intrinsics.d(r5, "response.message.extend");
            r0.onDataNotAvailable(r1, r5);
            return;
        L11:
            return;
        L7:
            IDataCallback r2 = this.b;
            if (r2 == null) goto L13;
            r2.onDataLoaded(r4.getMessage());
            return;
        }
    }

    /* JADX INFO: renamed from: tv.athena.live.component.business.link_mic.d$d, reason: collision with other inner class name */
    @Metadata
    public static final class C2861d extends tv.athena.live.utils.l.f<LpfLiveinterconnect.CloseLiveInterconnectResp> {
        final /* synthetic */ d b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ Long d;

        C2861d(d r1, IDataCallback r2, Long r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        @NotNull
        public LpfLiveinterconnect.CloseLiveInterconnectResp a() {
            return new LpfLiveinterconnect.CloseLiveInterconnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "closeLiveInterconnectReq onMessageFail [code : " + r2.getResultCode() + ']');
            IDataCallback r4 = this.c;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.CloseLiveInterconnectResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "closeLiveInterconnectReq onMessageSuccess [code : " + ((LpfLiveinterconnect.CloseLiveInterconnectResp) r3.getMessage()).code + ']');
            if (((LpfLiveinterconnect.CloseLiveInterconnectResp) r3.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.c;
            if (r0 == null) goto L10;
            r0.onDataNotAvailable(((LpfLiveinterconnect.CloseLiveInterconnectResp) r3.getMessage()).code, r3.getDescption());
        L10:
            RoomInfoApi r4 = (RoomInfoApi) this.b.n().d().b(RoomInfoApi.class);
            if (r4 == null) goto L14;
            r4.getLiveRoomInfo(this.d.longValue());
            return;
        L14:
            return;
        L7:
            IDataCallback r1 = this.c;
            if (r1 == null) goto L10;
            r1.onDataLoaded(r3.getMessage());
            goto L10
        }
    }

    @Metadata
    public static final class e extends tv.athena.live.utils.l.f<LpfLiveinterconnect.DirectLiveInterconnectResp> {
        final /* synthetic */ IDataCallback b;

        e(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.DirectLiveInterconnectResp a() {
            return new LpfLiveinterconnect.DirectLiveInterconnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "directLiveInterconnectReq onMessageFail " + r2 + ' ');
            IDataCallback r4 = this.b;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.DirectLiveInterconnectResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "directLiveInterconnectReq onMessageSuccess [code : " + ((LpfLiveinterconnect.DirectLiveInterconnectResp) r3.getMessage()).code + ']');
            if (((LpfLiveinterconnect.DirectLiveInterconnectResp) r3.getMessage()).code != 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            r0.onDataLoaded(r3.getMessage());
            return;
        L11:
            return;
        L7:
            IDataCallback r1 = this.b;
            if (r1 == null) goto L13;
            r1.onDataNotAvailable(((LpfLiveinterconnect.DirectLiveInterconnectResp) r3.getMessage()).code, r3.getDescption());
            return;
        }
    }

    @Metadata
    public static final class f extends tv.athena.live.utils.l.f<LpfLiveinterconnect.GetApplyConnectListResp> {
        final /* synthetic */ IDataCallback b;

        f(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.GetApplyConnectListResp a() {
            return new LpfLiveinterconnect.GetApplyConnectListResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "getApplyConnectListReq onMessageFail " + r2 + ' ');
            IDataCallback r4 = this.b;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.GetApplyConnectListResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "getApplyConnectListReq onMessageSuccess [code : " + ((LpfLiveinterconnect.GetApplyConnectListResp) r3.getMessage()).code + ']');
            if (((LpfLiveinterconnect.GetApplyConnectListResp) r3.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            r0.onDataNotAvailable(((LpfLiveinterconnect.GetApplyConnectListResp) r3.getMessage()).code, r3.getDescption());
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
    public static final class g extends tv.athena.live.utils.l.f<LpfLiveinterconnect.GetInterconnectUserListResp> {
        final /* synthetic */ IDataCallback b;

        g(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.GetInterconnectUserListResp a() {
            return new LpfLiveinterconnect.GetInterconnectUserListResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("getInterConnectUserList onMessageFail ");
            r0.append(r3.getResultCode());
            r0.append(" -- ");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("LinkMicViewModel", r0.toString());
            IDataCallback r6 = this.b;
            if (r6 == null) goto L10;
            r6.onDataNotAvailable(r3.getResultCode(), r3.getDescription());
            return;
        L10:
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.GetInterconnectUserListResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "getInterConnectUserList onMessageSuccess [code : " + ((LpfLiveinterconnect.GetInterconnectUserListResp) r4.getMessage()).code + "]  [list: " + ((LpfLiveinterconnect.GetInterconnectUserListResp) r4.getMessage()).connectInfoUserList.length + "] ");
            if (((LpfLiveinterconnect.GetInterconnectUserListResp) r4.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            r0.onDataNotAvailable(((LpfLiveinterconnect.GetInterconnectUserListResp) r4.getMessage()).code, r4.getDescption());
            return;
        L11:
            return;
        L7:
            IDataCallback r1 = this.b;
            if (r1 == null) goto L13;
            r1.onDataLoaded(r4.getMessage());
            return;
        }
    }

    @Metadata
    public static final class h extends tv.athena.live.utils.l.f<LpfLiveinterconnect.OpLivePositionResp> {
        final /* synthetic */ IDataCallback b;

        h(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.OpLivePositionResp a() {
            return new LpfLiveinterconnect.OpLivePositionResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "opLivePositionReq onMessageFail " + r2);
            IDataCallback r4 = this.b;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.OpLivePositionResp> r4) {
            Intrinsics.g(r4, "response");
            if (((LpfLiveinterconnect.OpLivePositionResp) r4.getMessage()).code != 0) goto L7;
            tv.athena.live.utils.a.f("LinkMicViewModel", "opLivePositionReq success");
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            r0.onDataLoaded(r4.getMessage());
            return;
        L11:
            return;
        L7:
            tv.athena.live.utils.a.f("LinkMicViewModel", "opLivePositionReq fail code:" + ((LpfLiveinterconnect.OpLivePositionResp) r4.getMessage()).code + ",message:" + ((LpfLiveinterconnect.OpLivePositionResp) r4.getMessage()).message);
            IDataCallback r1 = this.b;
            if (r1 == null) goto L13;
            r1.onDataNotAvailable(((LpfLiveinterconnect.OpLivePositionResp) r4.getMessage()).code, r4.getDescption());
            return;
        }
    }

    @Metadata
    public static final class i extends tv.athena.live.utils.l.f<LpfLiveinterconnect.ApplyConnectResp> {
        final /* synthetic */ IDataCallback b;

        i(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.ApplyConnectResp a() {
            return new LpfLiveinterconnect.ApplyConnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("LinkMicViewModel", "sendApplyConnectReq onMessageFail " + r2 + ' ');
            IDataCallback r4 = this.b;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.ApplyConnectResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "sendApplyConnectReq onMessageSuccess [code : " + ((LpfLiveinterconnect.ApplyConnectResp) r3.getMessage()).code + ']');
            if (((LpfLiveinterconnect.ApplyConnectResp) r3.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            r0.onDataNotAvailable(((LpfLiveinterconnect.ApplyConnectResp) r3.getMessage()).code, r3.getDescption());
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
    public static final class j extends tv.athena.live.utils.l.f<LpfLiveinterconnect.BatchInviteLiveInterconnectResp> {
        final /* synthetic */ IDataCallback b;

        j(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.BatchInviteLiveInterconnectResp a() {
            return new LpfLiveinterconnect.BatchInviteLiveInterconnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("sendBatchInviteReq onMessageFail ");
            r0.append(r3.getResultCode());
            r0.append(" -- ");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("LinkMicViewModel", r0.toString());
            IDataCallback r6 = this.b;
            if (r6 == null) goto L10;
            r6.onDataNotAvailable(r3.getResultCode(), r3.getDescription());
            return;
        L10:
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.BatchInviteLiveInterconnectResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "sendBatchInviteReq onMessageSuccess [code : " + ((LpfLiveinterconnect.BatchInviteLiveInterconnectResp) r4.getMessage()).code + "] ");
            if (((LpfLiveinterconnect.BatchInviteLiveInterconnectResp) r4.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            int r1 = ((LpfLiveinterconnect.BatchInviteLiveInterconnectResp) r4.getMessage()).code;
            String r5 = ((LpfLiveinterconnect.BatchInviteLiveInterconnectResp) r4.getMessage()).message;
            Intrinsics.d(r5, "response.message.message");
            r0.onDataNotAvailable(r1, r5);
            return;
        L11:
            return;
        L7:
            IDataCallback r2 = this.b;
            if (r2 == null) goto L13;
            r2.onDataLoaded(r4.getMessage());
            return;
        }
    }

    @Metadata
    public static final class k extends tv.athena.live.utils.l.f<LpfLiveinterconnect.InviteLiveInterconnectResp> {
        final /* synthetic */ IDataCallback b;

        k(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveinterconnect.InviteLiveInterconnectResp a() {
            return new LpfLiveinterconnect.InviteLiveInterconnectResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("sendInviteReq onMessageFail ");
            r0.append(r3.getResultCode());
            r0.append(" -- ");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("LinkMicViewModel", r0.toString());
            IDataCallback r6 = this.b;
            if (r6 == null) goto L10;
            r6.onDataNotAvailable(r3.getResultCode(), r3.getDescription());
            return;
        L10:
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveinterconnect.InviteLiveInterconnectResp> r4) {
            Intrinsics.g(r4, "response");
            tv.athena.live.utils.a.f("LinkMicViewModel", "sendInviteReq onMessageSuccess [code : " + ((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).code + "] ");
            if (((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).code == 0) goto L7;
            IDataCallback r0 = this.b;
            if (r0 == null) goto L11;
            int r1 = ((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).code;
            String r5 = ((LpfLiveinterconnect.InviteLiveInterconnectResp) r4.getMessage()).extend;
            Intrinsics.d(r5, "response.message.extend");
            r0.onDataNotAvailable(r1, r5);
            return;
        L11:
            return;
        L7:
            IDataCallback r2 = this.b;
            if (r2 == null) goto L13;
            r2.onDataLoaded(r4.getMessage());
            return;
        }
    }

    @Metadata
    public static final class l extends tv.athena.live.utils.l.f<LpfMedia.GetLiveTokenResp> {
        final /* synthetic */ d b;
        final /* synthetic */ IDataCallback c;
        final /* synthetic */ boolean d;
        final /* synthetic */ String e;
        final /* synthetic */ Long f;

        l(d r1, IDataCallback r2, boolean r3, String r4, Long r5) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.f = r5;
        }

        @NotNull
        public LpfMedia.GetLiveTokenResp a() {
            return new LpfMedia.GetLiveTokenResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r2, @Nullable Exception r3) {
            Intrinsics.g(r2, "errorCode");
            tv.athena.live.utils.a.f("BroadcastViewModel", "getLiveToken() onMessageFail() " + r2);
            IDataCallback r4 = this.c;
            if (r4 == null) goto L6;
            r4.onDataNotAvailable(r2.getResultCode(), r2.getDescription());
            return;
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfMedia.GetLiveTokenResp> r5) {
            Intrinsics.g(r5, "response");
            tv.athena.live.utils.a.f("BroadcastViewModel", "takeMic " + this.d);
            int r0 = ((LpfMedia.GetLiveTokenResp) r5.getMessage()).code;
            if (r0 == 0) goto L7;
            tv.athena.live.utils.a.f("LinkMicViewModel", "getLiveToken() code = " + r0);
            IDataCallback r1 = this.c;
            if (r1 == null) goto L21;
            r1.onDataNotAvailable(r0, r5.getDescption());
            return;
        L21:
            return;
        L7:
            d.b(this.b).put(this.e, String.valueOf(this.f.longValue()));
            IBroadcastComponentApi r2 = d.c(this.b);
            if (r2 == null) goto L10;
            r2.takeMic(this.d);
        L10:
            tv.athena.live.basesdk.thunderblotwrapper.d r3 = d.d(this.b);
            if (r3 == null) goto L17;
            String r6 = ((LpfMedia.GetLiveTokenResp) r5.getMessage()).token;
            Intrinsics.d(r6, "response.message.token");
            Charset r4 = kotlin.text.b.b;
            if (r6 == null) goto L16;
            byte[] r7 = r6.getBytes(r4);
            Intrinsics.d(r7, "(this as java.lang.String).getBytes(charset)");
            r3.P0(r7);
            goto L17
        L16:
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        L17:
            IDataCallback r8 = this.c;
            if (r8 == null) goto L23;
            r8.onDataLoaded(0);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public d(@NotNull LinkMicComponent r8) {
        Intrinsics.g(r8, "component");
        this.i = r8;
        tv.athena.live.component.business.link_mic.repository.a r6 = new tv.athena.live.component.business.link_mic.repository.a();
        this.b = r6;
        this.f = new HashMap();
        this.g = new t();
        this.h = new tv.athena.live.component.business.link_mic.a(Long.MAX_VALUE, 3000, r6);
    }

    public static final /* synthetic */ HashMap b(d r0) {
        return r0.f;
    }

    public static final /* synthetic */ IBroadcastComponentApi c(d r0) {
        return r0.e;
    }

    public static final /* synthetic */ tv.athena.live.basesdk.thunderblotwrapper.d d(d r0) {
        return r0.c;
    }

    private final void h(long r16, long r18, @NotNull int r20, @NotNull int r21, IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r22) {
        tv.athena.live.base.manager.d r6 = this.a;
        if (r6 == null) goto L7;
        tv.athena.live.base.manager.a r7 = r6.b();
        if (r7 == null) goto L7;
        Long r8 = r7.d();
    L9:
        if (r8 != null) goto L15;
        tv.athena.live.utils.a.f("LinkMicViewModel", "cancelSendInviteReq sid == null");
        if (r22 == null) goto L34;
        r22.onDataNotAvailable(-1000, "当前频道号没有初始化");
        return;
    L34:
        return;
    L15:
        if (r8.longValue() > 0) goto L21;
        tv.athena.live.utils.a.f("LinkMicViewModel", "cancelSendInviteReq [sid : " + r8 + ']');
        if (r22 == null) goto L35;
        r22.onDataNotAvailable(-1000, "当前频道号 值异常");
        return;
    L35:
        return;
    L21:
        if (r16 > 0) goto L27;
        tv.athena.live.utils.a.f("LinkMicViewModel", "cancelSendInviteReq [inviteUid : " + r16 + ']');
        if (r22 == null) goto L36;
        r22.onDataNotAvailable(-1000, "inviteUid 值异常");
        return;
    L36:
        return;
    L27:
        if (r18 > 0) goto L32;
        tv.athena.live.utils.a.f("LinkMicViewModel", "cancelSendInviteReq [inviteSid : " + r18 + ']');
        if (r22 == null) goto L37;
        r22.onDataNotAvailable(-1000, "inviteSid 值异常");
        return;
    L37:
        return;
    L32:
        LpfLiveinterconnect.InviteLiveInterconnectReq r9 = new LpfLiveinterconnect.InviteLiveInterconnectReq();
        r9.sid = r8.longValue();
        r9.inviteUid = r16;
        r9.inviteSid = r18;
        r9.inviteType = r21;
        r9.isCancelInvite = true;
        r9.businessType = r20;
        tv.athena.live.utils.a.f("LinkMicViewModel", "cancelInviteReq [req : " + r9 + ']');
        this.b.g(r9, new c(r22));
        return;
    L7:
        r8 = null;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(d r6, long r7, int r9, String r10, IDataCallback r11, int r12, Object r13) {
        if ((r12 & 4) == 0) goto L5;
        r10 = "";
    L5:
        String r4 = r10;
        if ((r12 & 8) == 0) goto L8;
        r11 = null;
    L8:
        r6.j(r7, r9, r4, r11);
    }

    private final void v() {
        tv.athena.live.utils.a.f("LinkMicViewModel", "resetData()");
    }

    private final void w(long r7, int r9, long r10, int r12, IDataCallback<LpfLiveinterconnect.ApplyConnectResp> r13) {
        if (r7 > 0) goto L9;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendApplyConnectReq [anchorUid : " + r7 + ']');
        if (r13 == null) goto L16;
        r13.onDataNotAvailable(-1000, "anchorUid 值异常");
        return;
    L16:
        return;
    L9:
        if (r10 > 0) goto L14;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendApplyConnectReq [sid : " + r10 + ']');
        if (r13 == null) goto L17;
        r13.onDataNotAvailable(-1000, "sid 值异常");
        return;
    L17:
        return;
    L14:
        LpfLiveinterconnect.ApplyConnectReq r0 = new LpfLiveinterconnect.ApplyConnectReq();
        r0.sid = r10;
        r0.anchorUid = r7;
        r0.businessType = r9;
        r0.opType = r12;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendApplyConnectReq [req : " + r0 + ']');
        this.b.k(r0, new i(r13));
    }

    private final void z(long r16, long r18, int r20, String r21, @NotNull int r22, @NotNull int r23, int r24, IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r25) {
        tv.athena.live.base.manager.d r6 = this.a;
        if (r6 == null) goto L7;
        tv.athena.live.base.manager.a r7 = r6.b();
        if (r7 == null) goto L7;
        Long r8 = r7.d();
    L9:
        if (r8 != null) goto L15;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendInviteReq sid == null");
        if (r25 == null) goto L34;
        r25.onDataNotAvailable(-1000, "当前频道号没有初始化");
        return;
    L34:
        return;
    L15:
        if (r8.longValue() > 0) goto L21;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendInviteReq [sid : " + r8 + ']');
        if (r25 == null) goto L35;
        r25.onDataNotAvailable(-1000, "当前频道号值异常");
        return;
    L35:
        return;
    L21:
        if (r16 > 0) goto L27;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendInviteReq [inviteUid : " + r16 + ']');
        if (r25 == null) goto L36;
        r25.onDataNotAvailable(-1000, "inviteUid 值异常");
        return;
    L36:
        return;
    L27:
        if (r18 > 0) goto L32;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendInviteReq [inviteSid : " + r18 + ']');
        if (r25 == null) goto L37;
        r25.onDataNotAvailable(-1000, "inviteSid 值异常");
        return;
    L37:
        return;
    L32:
        LpfLiveinterconnect.InviteLiveInterconnectReq r9 = new LpfLiveinterconnect.InviteLiveInterconnectReq();
        r9.sid = r8.longValue();
        r9.inviteUid = r16;
        r9.inviteSid = r18;
        r9.inviteType = r23;
        r9.position = r20;
        r9.isCancelInvite = false;
        r9.extend = r21;
        r9.businessType = r22;
        r9.mediaType = r24;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendInviteReq [req : " + r9 + ']');
        this.b.g(r9, new k(r25));
        return;
    L7:
        r8 = null;
        goto L9
    }

    public final void A(@NotNull String r2, @NotNull String r3, @NotNull ViewGroup r4, int r5) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        Intrinsics.g(r4, "viewContainer");
        VideoAreaComponentApi r6 = (VideoAreaComponentApi) this.i.d().b(VideoAreaComponentApi.class);
        if (r6 == null) goto L5;
        r6.switchVideoContainer(r2, r3, r4);
    L5:
        this.f.put(r3, r2);
    }

    public final void B(@NotNull String r9, boolean r10, int r11, @Nullable IDataCallback<Integer> r12) {
        Intrinsics.g(r9, "uid");
        tv.athena.live.utils.a.f("LinkMicViewModel", "takeMic(" + r9 + ", " + r10 + ", " + r11 + ')');
        if (r10 == false) goto L19;
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L9;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L9;
        Long r2 = r1.d();
    L10:
        Long r7 = r2;
        if (r7 != null) goto L16;
        String r13 = "takeMic sid == null";
    L13:
        tv.athena.live.utils.a.f("LinkMicViewModel", r13);
        return;
    L16:
        if (r7.longValue() > 0) goto L18;
        r13 = "takeMic [sid : " + r7 + "] invalied";
        goto L13
    L18:
        tv.athena.live.utils.a.f("LinkMicViewModel", "takeMic [sid: " + r7 + ')');
        LpfMedia.GetLiveTokenReq r14 = new LpfMedia.GetLiveTokenReq();
        r14.sid = r7.longValue();
        this.b.f(r14, new l(this, r12, r10, r9, r7));
        return;
    L9:
        r2 = null;
        goto L10
    L19:
        this.f.remove(r9);
        IBroadcastComponentApi r15 = this.e;
        if (r15 == null) goto L22;
        r15.takeMic(r10);
    L22:
        if (r12 == null) goto L24;
        r12.onDataLoaded(0);
    L24:
        tv.athena.live.utils.a.f("LinkMicViewModel", "takeMic size = " + this.f.size());
    }

    public final void a(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r10, int r11, int r12, int r13, @Nullable String r14, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r15) {
        Intrinsics.g(r10, "replyInviteUserInfo");
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L7;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.d();
    L9:
        if (r2 != null) goto L15;
        tv.athena.live.utils.a.f("LinkMicViewModel", "acceptInviteLiveInterconnectReq sid == null");
        if (r15 == null) goto L22;
        r15.onDataNotAvailable(-1000, "当前频道号没有初始化");
        return;
    L22:
        return;
    L15:
        if (r2.longValue() > 0) goto L20;
        tv.athena.live.utils.a.f("LinkMicViewModel", "acceptInviteLiveInterconnectReq [sid: " + r2 + ']');
        if (r15 == null) goto L23;
        r15.onDataNotAvailable(-1000, "当前频道号值异常");
        return;
    L23:
        return;
    L20:
        LpfLiveinterconnect.ReplyInviteLiveInterconnectReq r3 = new LpfLiveinterconnect.ReplyInviteLiveInterconnectReq();
        r3.sid = r2.longValue();
        r3.isAccept = true;
        r3.replyInviteUserInfo = r10;
        r3.businessType = r11;
        r3.isAutoReject = false;
        r3.position = r12;
        r3.mediaType = r13;
        r3.extend = r14;
        tv.athena.live.utils.a.f("LinkMicViewModel", "acceptInviteLiveInterconnectReq [req : " + r3 + ']');
        this.b.j(r3, new b(this, r15, r2));
        return;
    L7:
        r2 = null;
        goto L9
    }

    @Deprecated
    public final void e(@NotNull String r3, @NotNull String r4, @NotNull ViewGroup r5, int r6) {
        Intrinsics.g(r3, "sid");
        Intrinsics.g(r4, "remoteUid");
        Intrinsics.g(r5, "viewContainer");
        tv.athena.live.utils.a.f("LinkMicViewModel", "addVideo 调用播放模块， 进行播放 [sid: " + r3 + "] - [remoteUid: " + r4 + "] - [viewContainer: " + r5 + "] - [businessType : " + r6 + ']');
        VideoAreaComponentApi r7 = (VideoAreaComponentApi) this.i.d().b(VideoAreaComponentApi.class);
        if (r7 == null) goto L5;
        r7.addVideo(r3, r4, r5);
    L5:
        this.f.put(r4, r3);
    }

    public final void f(long r9, int r11, long r12, @Nullable IDataCallback<LpfLiveinterconnect.ApplyConnectResp> r14) {
        w(r9, r11, r12, 0, r14);
    }

    public final void g(long r9, int r11, long r12, @Nullable IDataCallback<LpfLiveinterconnect.ApplyConnectResp> r14) {
        w(r9, r11, r12, 1, r14);
    }

    public final void i(long r9, long r11, @NotNull int r13, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r14) {
        h(r9, r11, r13, 1, r14);
    }

    public final void j(long r10, int r12, @Nullable String r13, @Nullable IDataCallback<LpfLiveinterconnect.CloseLiveInterconnectResp> r14) {
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L7;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.d();
    L9:
        if (r2 != null) goto L15;
        tv.athena.live.utils.a.f("LinkMicViewModel", "closeLiveInterconnectReq sid == null");
        if (r14 == null) goto L28;
        r14.onDataNotAvailable(-1000, "当前频道号未初始化");
        return;
    L28:
        return;
    L15:
        if (r2.longValue() > 0) goto L21;
        tv.athena.live.utils.a.f("LinkMicViewModel", "closeLiveInterconnectReq [sid : " + r2 + ']');
        if (r14 == null) goto L29;
        r14.onDataNotAvailable(-1000, "当前频道号值异常");
        return;
    L29:
        return;
    L21:
        if (r10 > 0) goto L26;
        tv.athena.live.utils.a.f("LinkMicViewModel", "closeLiveInterconnectReq [closeUid : " + r10 + ']');
        if (r14 == null) goto L30;
        r14.onDataNotAvailable(-1000, "closeUid 值异常");
        return;
    L30:
        return;
    L26:
        LpfLiveinterconnect.CloseLiveInterconnectReq r3 = new LpfLiveinterconnect.CloseLiveInterconnectReq();
        r3.sid = r2.longValue();
        r3.businessType = r12;
        r3.closeUid = r10;
        r3.extend = r13;
        tv.athena.live.utils.a.f("LinkMicViewModel", "closeLiveInterconnectReq [req : " + r3 + ']');
        this.b.b(r3, new C2861d(this, r14, r2));
        v();
        return;
    L7:
        r2 = null;
        goto L9
    }

    public final void l(int r2, int r3, @NotNull LpfLiveinterconnect.ConnectTuple[] r4, @Nullable IDataCallback<LpfLiveinterconnect.DirectLiveInterconnectResp> r5) {
        Intrinsics.g(r4, "connectTuple");
        LpfLiveinterconnect.DirectLiveInterconnectReq r0 = new LpfLiveinterconnect.DirectLiveInterconnectReq();
        r0.businessType = r2;
        r0.mediaType = r3;
        r0.connectTuples = r4;
        this.b.c(r0, new e(r5));
    }

    public final void m(long r8, int r10, long r11, @Nullable IDataCallback<LpfLiveinterconnect.GetApplyConnectListResp> r13) {
        LpfLiveinterconnect.GetApplyConnectListReq r0 = new LpfLiveinterconnect.GetApplyConnectListReq();
        if (r8 > 0) goto L9;
        tv.athena.live.utils.a.f("LinkMicViewModel", "getApplyConnectListReq [anchorUid : " + r8 + ']');
        if (r13 == null) goto L16;
        r13.onDataNotAvailable(-1000, "anchorUid 值异常");
        return;
    L16:
        return;
    L9:
        if (r11 > 0) goto L14;
        tv.athena.live.utils.a.f("LinkMicViewModel", "getApplyConnectListReq [sid : " + r11 + ']');
        if (r13 == null) goto L17;
        r13.onDataNotAvailable(-1000, "sid 值异常");
        return;
    L17:
        return;
    L14:
        r0.sid = r11;
        r0.anchorUid = r8;
        r0.businessType = r10;
        tv.athena.live.utils.a.f("LinkMicViewModel", "getApplyConnectListReq [req : " + r0 + ']');
        this.b.d(r0, new f(r13));
    }

    @NotNull
    public final LinkMicComponent n() {
        return this.i;
    }

    public final void o(@Nullable IDataCallback<LpfLiveinterconnect.GetInterconnectUserListResp> r10) {
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L7;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.d();
    L9:
        if (r2 != null) goto L15;
        tv.athena.live.utils.a.f("LinkMicViewModel", "getInterConnectUserList sid == null");
        if (r10 == null) goto L22;
        r10.onDataNotAvailable(-1000, "当前频道号未初始化");
        return;
    L22:
        return;
    L15:
        if (r2.longValue() > 0) goto L20;
        tv.athena.live.utils.a.f("LinkMicViewModel", "getInterConnectUserList [sid: " + r2 + ']');
        if (r10 == null) goto L23;
        r10.onDataNotAvailable(-1000, "当前频道号值异常");
        return;
    L23:
        return;
    L20:
        LpfLiveinterconnect.GetInterconnectUserListReq r3 = new LpfLiveinterconnect.GetInterconnectUserListReq();
        r3.sid = r2.longValue();
        r3.businessType = 1;
        tv.athena.live.utils.a.f("LinkMicViewModel", "getInterConnectUserList [req: " + r3 + ']');
        this.b.e(r3, new g(r10));
        return;
    L7:
        r2 = null;
        goto L9
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicService.LinkMicUnicastListener
    public void onApplyConnectListUpdated(@NotNull LpfLiveinterconnect.ApplyConnectUpdateUnicast r2) {
        Intrinsics.g(r2, "info");
        this.g.q(r2);
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicService.LinkMicUnicastListener
    public void onInviteLiveInterconnect(@NotNull LpfLiveinterconnect.InviteLiveInterconnectUnicast r3) {
        Intrinsics.g(r3, "info");
        tv.athena.live.utils.a.f("LinkMicViewModel", "handleInviteLiveInterconnectUnicast[isCancelInvite : " + r3.isCancelInvite + ']');
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicService.LinkMicUnicastListener
    public void onInviteLiveInterconnectResult(@NotNull LpfLiveinterconnect.InviteLiveInterconnectResultUnicast r7) {
        Intrinsics.g(r7, "info");
        boolean r0 = r7.isAccept;
        tv.athena.live.utils.a.f("LinkMicViewModel", "handInviteLiveInterconnectResultUnicast [isAccept : " + r0 + ']');
        if (r0 == false) goto L23;
        LpfLiveinterconnect.LiveInterconnectInfo r8 = r7.inviteUserInfo;
        Long r1 = null;
        if (r8 == null) goto L7;
        Long r9 = Long.valueOf(r8.sid);
    L8:
        tv.athena.live.base.manager.d r2 = this.a;
        if (r2 == null) goto L13;
        tv.athena.live.base.manager.a r3 = r2.b();
        if (r3 == null) goto L13;
        r1 = r3.d();
    L13:
        if (r1 != null) goto L15;
    L18:
        if (r9 == null) goto L24;
        long r4 = r9.longValue();
        RoomInfoApi r10 = (RoomInfoApi) this.i.d().b(RoomInfoApi.class);
        if (r10 == null) goto L25;
        r10.getLiveRoomInfo(r4);
        return;
    L25:
        return;
    L24:
        return;
    L15:
        if ((!Intrinsics.c(r1, r9)) == false) goto L18;
        tv.athena.live.utils.a.f("LinkMicViewModel", "handInviteLiveInterconnectResultUnicast [sid : " + r9 + " ] != [currentId : " + r1 + ']');
        return;
    L7:
        r9 = null;
        goto L8
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicService.LinkMicUnicastListener
    public void onLiveInterconnectEnd(@NotNull LpfLiveinterconnect.LiveInterconnectEndUnicast r3) {
        Intrinsics.g(r3, "info");
        tv.athena.live.utils.a.f("LinkMicViewModel", "handleLiveInterconnectEndUnicast 处理连麦断开单播 businessType = " + r3.businessType + " 连麦个数：" + this.f.size());
    }

    public final void p(@NotNull n r2, @NotNull u<LpfLiveinterconnect.ApplyConnectUpdateUnicast> r3) {
        Intrinsics.g(r2, "owner");
        Intrinsics.g(r3, "observer");
        this.g.j(r2, r3);
    }

    public final void q(@NotNull LinkMicComponent r3) {
        Intrinsics.g(r3, "component");
        tv.athena.live.base.manager.d r0 = r3.c();
        this.a = r0;
        if (r0 == null) goto L5;
        tv.athena.live.basesdk.thunderblotwrapper.d r1 = r0.e();
    L6:
        this.c = r1;
        this.d = (VideoAreaComponentApi) r3.d().b(VideoAreaComponentApi.class);
        this.e = (IBroadcastComponentApi) r3.d().b(IBroadcastComponentApi.class);
        ILinkMicService r4 = (ILinkMicService) tv.athena.core.axis.a.a.a(ILinkMicService.class);
        if (r4 == null) goto L10;
        r4.addLinkMicUnicastListener(this);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void r() {
        this.h.cancel();
        tv.athena.core.axis.a.C2840a r1 = tv.athena.core.axis.a.a;
        ILinkMicService r2 = (ILinkMicService) r1.a(ILinkMicService.class);
        if (r2 == null) goto L5;
        r2.removeLinkMicUnicastListener(this);
    L5:
        ILinkMicService r0 = (ILinkMicService) r1.a(ILinkMicService.class);
        if (r0 == null) goto L9;
        r0.removeLinkMicUnicastListener(this);
        return;
    }

    public final void s(long r15, int r17, int r18, int r19, @Nullable IDataCallback<LpfLiveinterconnect.OpLivePositionResp> r20) {
        LpfLiveinterconnect.OpLivePositionReq r4 = new LpfLiveinterconnect.OpLivePositionReq();
        tv.athena.live.base.manager.d r5 = this.a;
        if (r5 == null) goto L7;
        tv.athena.live.base.manager.a r6 = r5.b();
        if (r6 == null) goto L7;
        Long r7 = r6.d();
    L9:
        if (r15 > 0) goto L14;
        tv.athena.live.utils.a.f("LinkMicViewModel", "opLivePositionReq [opUid : " + r15 + ']');
        if (r20 == null) goto L27;
        r20.onDataNotAvailable(-1000, "opUid 值异常");
        return;
    L27:
        return;
    L14:
        if (r7 != null) goto L20;
        tv.athena.live.utils.a.f("LinkMicViewModel", "opLivePositionReq sid == null");
        if (r20 == null) goto L28;
        r20.onDataNotAvailable(-1000, "sid 当前值未初始化");
        return;
    L28:
        return;
    L20:
        if (r7.longValue() > 0) goto L25;
        tv.athena.live.utils.a.f("LinkMicViewModel", "opLivePositionReq [sid: " + r7 + ']');
        if (r20 == null) goto L29;
        r20.onDataNotAvailable(-1000, "sid 值异常");
        return;
    L29:
        return;
    L25:
        r4.sid = r7.longValue();
        r4.opUid = r15;
        r4.opPosition = r17;
        r4.opObject = r18;
        r4.opType = r19;
        tv.athena.live.utils.a.f("LinkMicViewModel", "opLivePositionReq [req: " + r4 + ']');
        this.b.i(r4, new h(r20));
        return;
    L7:
        r7 = null;
        goto L9
    }

    public final void t(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r11, int r12, int r13, boolean r14, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r15) {
        Intrinsics.g(r11, "replyInviteUserInfo");
        tv.athena.live.base.manager.d r0 = this.a;
        if (r0 == null) goto L7;
        tv.athena.live.base.manager.a r1 = r0.b();
        if (r1 == null) goto L7;
        Long r2 = r1.d();
    L8:
        if (r2 != null) goto L13;
        tv.athena.live.utils.a.f("LinkMicViewModel", "refuseInviteLiveInterconnectReq sid == null");
        if (r15 == null) goto L17;
        r15.onDataNotAvailable(-1000, "当前频道号为初始化");
        return;
    L17:
        return;
    L13:
        ILinkMicService r3 = (ILinkMicService) tv.athena.core.axis.a.a.a(ILinkMicService.class);
        if (r3 == null) goto L18;
        r3.refuseInviteLiveInterconnectReq(r2.longValue(), r11, r12, r13, r14, r15);
        return;
    L18:
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Deprecated
    public final void u(@NotNull String r3, @NotNull String r4, int r5) {
        Intrinsics.g(r3, "sid");
        Intrinsics.g(r4, "remoteUid");
        tv.athena.live.utils.a.f("LinkMicViewModel", "removeVideo 停止调用播放模块,[sid: " + r3 + "] - [remoteUid: " + r4 + "] - [businessType: " + r5 + ']');
        this.f.remove(r4);
        VideoAreaComponentApi r6 = (VideoAreaComponentApi) this.i.d().b(VideoAreaComponentApi.class);
        if (r6 == null) goto L6;
        r6.removeVideo(r3, r4);
        return;
    }

    public final void x(@NotNull long[] r15, long r16, int r18, @Nullable String r19, @NotNull int r20, @Nullable IDataCallback<LpfLiveinterconnect.BatchInviteLiveInterconnectResp> r21) {
        Intrinsics.g(r15, "inviteUidArray");
        tv.athena.live.base.manager.d r5 = this.a;
        if (r5 == null) goto L7;
        tv.athena.live.base.manager.a r6 = r5.b();
        if (r6 == null) goto L7;
        Long r7 = r6.d();
    L9:
        if (r7 != null) goto L15;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendBatchInviteReq sid == null");
        if (r21 == null) goto L37;
        r21.onDataNotAvailable(-1000, "当前频道号没有初始化");
        return;
    L37:
        return;
    L15:
        if (r7.longValue() > 0) goto L21;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendBatchInviteReq [sid : " + r7 + ']');
        if (r21 == null) goto L38;
        r21.onDataNotAvailable(-1000, "当前频道号值异常");
        return;
    L38:
        return;
    L21:
        if (r15.length != 0) goto L23;
        boolean r8 = true;
    L24:
        if (r8 == false) goto L30;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendBatchInviteReq [inviteUidArray : " + r15 + ']');
        if (r21 == null) goto L39;
        r21.onDataNotAvailable(-1000, "inviteUid 值异常");
        return;
    L39:
        return;
    L30:
        if (r16 > 0) goto L35;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendBatchInviteReq [inviteSid : " + r16 + ']');
        if (r21 == null) goto L40;
        r21.onDataNotAvailable(-1000, "inviteSid 值异常");
        return;
    L40:
        return;
    L35:
        LpfLiveinterconnect.BatchInviteLiveInterconnectReq r2 = new LpfLiveinterconnect.BatchInviteLiveInterconnectReq();
        r2.sid = r7.longValue();
        r2.inviteUids = r15;
        r2.position = r18;
        r2.extend = r19;
        r2.businessType = r20;
        tv.athena.live.utils.a.f("LinkMicViewModel", "sendBatchInviteReq [req : " + r2 + ']');
        this.b.a(r2, new j(r21));
        return;
    L23:
        r8 = false;
    L7:
        r7 = null;
        goto L9
    }

    public final void y(long r12, long r14, int r16, @NotNull int r17, int r18, @Nullable String r19, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r20) {
        z(r12, r14, r16, r19, r17, 1, r18, r20);
    }
}
