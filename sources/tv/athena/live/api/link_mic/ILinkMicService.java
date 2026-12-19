package tv.athena.live.api.link_mic;

import com.yy.liveplatform.proto.nano.LpfLiveinterconnect;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.IDataCallback;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILinkMicService {

    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void refuseInviteLiveInterconnectReq$default(ILinkMicService r9, long r10, LpfLiveinterconnect.LiveInterconnectInfo r12, int r13, int r14, boolean r15, IDataCallback r16, int r17, Object r18) {
            if (r18 != null) goto L10;
            if ((r17 & 16) == 0) goto L6;
            boolean r7 = false;
        L7:
            r9.refuseInviteLiveInterconnectReq(r10, r12, r13, r14, r7, r16);
            return;
        L6:
            r7 = r15;
            goto L7
        L10:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refuseInviteLiveInterconnectReq");
        }
    }

    @Metadata
    public interface LinkMicUnicastListener {
        void onApplyConnectListUpdated(@NotNull LpfLiveinterconnect.ApplyConnectUpdateUnicast r1);

        void onInviteLiveInterconnect(@NotNull LpfLiveinterconnect.InviteLiveInterconnectUnicast r1);

        void onInviteLiveInterconnectResult(@NotNull LpfLiveinterconnect.InviteLiveInterconnectResultUnicast r1);

        void onLiveInterconnectEnd(@NotNull LpfLiveinterconnect.LiveInterconnectEndUnicast r1);
    }

    void addLinkMicUnicastListener(@NotNull LinkMicUnicastListener r1);

    void refuseInviteLiveInterconnectReq(long r1, @NotNull LpfLiveinterconnect.LiveInterconnectInfo r3, int r4, int r5, boolean r6, @Nullable IDataCallback<LpfLiveinterconnect.ReplyInviteLiveInterconnectResp> r7);

    void removeLinkMicUnicastListener(@NotNull LinkMicUnicastListener r1);
}
