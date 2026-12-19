package tv.athena.live.component.business.link_mic;

import android.view.ViewGroup;
import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.link_mic.ILinkMicApi;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class b implements ILinkMicApi {
    private d a;
    private c b;
    private LinkMicComponent c;

    public b() {
    }

    public final void a(@NotNull LinkMicComponent r2) {
        Intrinsics.g(r2, "component");
        this.c = r2;
        this.b = r2.e();
        this.a = r2.f();
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void acceptInviteLiveInterconnectReq(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r9, int r10, int r11, int r12, @Nullable String r13, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r14) {
        Intrinsics.g(r9, "replyInviteUserInfo");
        d r1 = this.a;
        if (r1 == null) goto L6;
        r1.a(r9, r10, r11, r12, r13, r14);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void acceptInviteLiveInterconnectReq(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r9, int r10, int r11, @Nullable String r12, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r13) {
        Intrinsics.g(r9, "replyInviteUserInfo");
        d r1 = this.a;
        if (r1 == null) goto L6;
        r1.a(r9, r10, r11, 0, r12, r13);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void addVideo(@NotNull String r2, @NotNull String r3, @NotNull ViewGroup r4, int r5) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        Intrinsics.g(r4, "viewContainer");
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.e(r2, r3, r4, r5);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void applyConnectReq(long r8, int r10, long r11, @Nullable IDataCallback<LpfLiveinterconnect.ApplyConnectResp> r13) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.f(r8, r10, r11, r13);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void cancelApplyConnectReq(long r8, int r10, long r11, @Nullable IDataCallback<LpfLiveinterconnect.ApplyConnectResp> r13) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.g(r8, r10, r11, r13);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void cancelInviteReq(long r8, long r10, int r12, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r13) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.i(r8, r10, r12, r13);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void closeLiveInterconnectReq(long r7, int r9, @Nullable String r10, @Nullable IDataCallback<LpfLiveinterconnect.CloseLiveInterconnectResp> r11) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.j(r7, r9, r10, r11);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void closeLiveInterconnectReq(long r9, int r11, @Nullable IDataCallback<LpfLiveinterconnect.CloseLiveInterconnectResp> r12) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        d.k(r0, r9, r11, null, r12, 4, null);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void directLiveInterconnectReq(int r2, int r3, @NotNull LpfLiveinterconnect.ConnectTuple[] r4, @Nullable IDataCallback<LpfLiveinterconnect.DirectLiveInterconnectResp> r5) {
        Intrinsics.g(r4, "connectTuple");
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.l(r2, r3, r4, r5);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi, tv.athena.live.base.arch.b
    @NotNull
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return ILinkMicApi.class;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void getApplyConnectListReq(long r8, int r10, long r11, @Nullable IDataCallback<LpfLiveinterconnect.GetApplyConnectListResp> r13) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.m(r8, r10, r11, r13);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void getInterConnectUserList(@Nullable IDataCallback<LpfLiveinterconnect.GetInterconnectUserListResp> r2) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.o(r2);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void observeApplyListUpdateEvent(@NotNull n r2, @NotNull u<LpfLiveinterconnect.ApplyConnectUpdateUnicast> r3) {
        Intrinsics.g(r2, "owner");
        Intrinsics.g(r3, "observer");
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.p(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void opLivePositionReq(long r8, int r10, int r11, int r12, @Nullable IDataCallback<LpfLiveinterconnect.OpLivePositionResp> r13) {
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.s(r8, r10, r11, r12, r13);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void refuseInviteLiveInterconnectReq(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r8, int r9, int r10, boolean r11, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r12) {
        Intrinsics.g(r8, "replyInviteUserInfo");
        d r1 = this.a;
        if (r1 == null) goto L6;
        r1.t(r8, r9, r10, r11, r12);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void removeVideo(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.u(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void sendBatchInviteReq(@NotNull long[] r10, long r11, int r13, @Nullable String r14, int r15, @Nullable IDataCallback<LpfLiveinterconnect.BatchInviteLiveInterconnectResp> r16) {
        Intrinsics.g(r10, "inviteUidArray");
        d r1 = this.a;
        if (r1 == null) goto L6;
        r1.x(r10, r11, r13, r14, r15, r16);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void sendInviteReq(long r12, long r14, int r16, int r17, int r18, @Nullable String r19, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r20) {
        d r1 = this.a;
        if (r1 == null) goto L6;
        r1.y(r12, r14, r16, r17, r18, r19, r20);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void sendInviteReq(long r12, long r14, int r16, int r17, @Nullable String r18, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r19) {
        d r1 = this.a;
        if (r1 == null) goto L6;
        r1.y(r12, r14, r16, r17, 3, r18, r19);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void switchVideoContainer(@NotNull String r2, @NotNull String r3, @NotNull ViewGroup r4, int r5) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        Intrinsics.g(r4, "viewContainer");
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.A(r2, r3, r4, r5);
        return;
    }

    @Override // tv.athena.live.api.link_mic.ILinkMicApi
    public void takeMic(@NotNull String r2, boolean r3, int r4, @Nullable IDataCallback<Integer> r5) {
        Intrinsics.g(r2, "uid");
        d r0 = this.a;
        if (r0 == null) goto L6;
        r0.B(r2, r3, r4, r5);
        return;
    }
}
