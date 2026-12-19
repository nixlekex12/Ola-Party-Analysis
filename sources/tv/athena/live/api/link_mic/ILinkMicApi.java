package tv.athena.live.api.link_mic;

import android.view.ViewGroup;
import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.base.arch.b;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILinkMicApi extends b {

    @Metadata
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void acceptInviteLiveInterconnectReq$default(ILinkMicApi r7, LpfLiveinterconnect.LiveInterconnectInfo r8, int r9, int r10, int r11, String r12, IDataCallback r13, int r14, Object r15) {
            if (r15 != null) goto L12;
            if ((r14 & 16) == 0) goto L6;
            r12 = "";
        L6:
            String r5 = r12;
            if ((r14 & 32) == 0) goto L9;
            r13 = null;
        L9:
            r7.acceptInviteLiveInterconnectReq(r8, r9, r10, r11, r5, r13);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: acceptInviteLiveInterconnectReq");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void acceptInviteLiveInterconnectReq$default(ILinkMicApi r6, LpfLiveinterconnect.LiveInterconnectInfo r7, int r8, int r9, String r10, IDataCallback r11, int r12, Object r13) {
            if (r13 != null) goto L12;
            if ((r12 & 8) == 0) goto L6;
            r10 = "";
        L6:
            String r4 = r10;
            if ((r12 & 16) == 0) goto L9;
            r11 = null;
        L9:
            r6.acceptInviteLiveInterconnectReq(r7, r8, r9, r4, r11);
            return;
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: acceptInviteLiveInterconnectReq");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void closeLiveInterconnectReq$default(ILinkMicApi r7, long r8, int r10, String r11, IDataCallback r12, int r13, Object r14) {
            if (r14 != null) goto L14;
            if ((r13 & 4) == 0) goto L6;
            String r5 = null;
        L8:
            if ((r13 & 8) == 0) goto L10;
            IDataCallback r6 = null;
        L11:
            r7.closeLiveInterconnectReq(r8, r10, r5, r6);
            return;
        L10:
            r6 = r12;
            goto L11
        L6:
            r5 = r11;
            goto L8
        L14:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeLiveInterconnectReq");
        }

        public static /* synthetic */ void refuseInviteLiveInterconnectReq$default(ILinkMicApi r6, LpfLiveinterconnect.LiveInterconnectInfo r7, int r8, int r9, boolean r10, IDataCallback r11, int r12, Object r13) {
            if (r13 != null) goto L10;
            if ((r12 & 8) == 0) goto L6;
            boolean r4 = false;
        L7:
            r6.refuseInviteLiveInterconnectReq(r7, r8, r9, r4, r11);
            return;
        L6:
            r4 = r10;
            goto L7
        L10:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refuseInviteLiveInterconnectReq");
        }

        public static /* synthetic */ void sendBatchInviteReq$default(ILinkMicApi r9, long[] r10, long r11, int r13, String r14, int r15, IDataCallback r16, int r17, Object r18) {
            if (r18 != null) goto L14;
            if ((r17 & 4) == 0) goto L6;
            int r5 = 0;
        L8:
            if ((r17 & 8) == 0) goto L10;
            String r6 = "";
        L11:
            r9.sendBatchInviteReq(r10, r11, r5, r6, r15, r16);
            return;
        L10:
            r6 = r14;
            goto L11
        L6:
            r5 = r13;
            goto L8
        L14:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendBatchInviteReq");
        }
    }

    void acceptInviteLiveInterconnectReq(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r1, int r2, int r3, int r4, @Nullable String r5, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r6);

    void acceptInviteLiveInterconnectReq(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r1, int r2, int r3, @Nullable String r4, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r5);

    void addVideo(@NotNull String r1, @NotNull String r2, @NotNull ViewGroup r3, int r4);

    void applyConnectReq(long r1, int r3, long r4, @Nullable IDataCallback<LpfLiveinterconnect.ApplyConnectResp> r6);

    void cancelApplyConnectReq(long r1, int r3, long r4, @Nullable IDataCallback<LpfLiveinterconnect.ApplyConnectResp> r6);

    void cancelInviteReq(long r1, long r3, int r5, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r6);

    void closeLiveInterconnectReq(long r1, int r3, @Nullable String r4, @Nullable IDataCallback<LpfLiveinterconnect.CloseLiveInterconnectResp> r5);

    void closeLiveInterconnectReq(long r1, int r3, @Nullable IDataCallback<LpfLiveinterconnect.CloseLiveInterconnectResp> r4);

    void directLiveInterconnectReq(int r1, int r2, @NotNull LpfLiveinterconnect.ConnectTuple[] r3, @Nullable IDataCallback<LpfLiveinterconnect.DirectLiveInterconnectResp> r4);

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    void getApplyConnectListReq(long r1, int r3, long r4, @Nullable IDataCallback<LpfLiveinterconnect.GetApplyConnectListResp> r6);

    void getInterConnectUserList(@Nullable IDataCallback<LpfLiveinterconnect.GetInterconnectUserListResp> r1);

    void observeApplyListUpdateEvent(@NotNull n r1, @NotNull u<LpfLiveinterconnect.ApplyConnectUpdateUnicast> r2);

    void opLivePositionReq(long r1, int r3, int r4, int r5, @Nullable IDataCallback<LpfLiveinterconnect.OpLivePositionResp> r6);

    void refuseInviteLiveInterconnectReq(@NotNull LpfLiveinterconnect.LiveInterconnectInfo r1, int r2, int r3, boolean r4, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r5);

    void removeVideo(@NotNull String r1, @NotNull String r2, int r3);

    void sendBatchInviteReq(@NotNull long[] r1, long r2, int r4, @Nullable String r5, int r6, @Nullable IDataCallback<LpfLiveinterconnect.BatchInviteLiveInterconnectResp> r7);

    void sendInviteReq(long r1, long r3, int r5, int r6, int r7, @Nullable String r8, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r9);

    void sendInviteReq(long r1, long r3, int r5, int r6, @Nullable String r7, @Nullable IDataCallback<LpfLiveinterconnect.InviteLiveInterconnectResp> r8);

    void switchVideoContainer(@NotNull String r1, @NotNull String r2, @NotNull ViewGroup r3, int r4);

    void takeMic(@NotNull String r1, boolean r2, int r3, @Nullable IDataCallback<Integer> r4);
}
