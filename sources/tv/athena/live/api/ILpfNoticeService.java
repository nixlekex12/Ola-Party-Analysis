package tv.athena.live.api;

import com.yy.liveplatform.proto.nano.LpfNotice;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface ILpfNoticeService {

    @Metadata
    public static final class DefaultImpls {
        public static /* synthetic */ void feedLogReportReq$default(ILpfNoticeService r9, long r10, int r12, String r13, String r14, String r15, IDataCallback r16, int r17, Object r18) {
            if (r18 != null) goto L22;
            if ((r17 & 2) == 0) goto L6;
            int r4 = 3;
        L8:
            if ((r17 & 4) == 0) goto L10;
            String r5 = "";
        L12:
            if ((r17 & 8) == 0) goto L14;
            String r6 = "";
        L16:
            if ((r17 & 16) == 0) goto L18;
            String r7 = "";
        L19:
            r9.feedLogReportReq(r10, r4, r5, r6, r7, r16);
            return;
        L18:
            r7 = r15;
            goto L19
        L14:
            r6 = r14;
            goto L16
        L10:
            r5 = r13;
            goto L12
        L6:
            r4 = r12;
            goto L8
        L22:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: feedLogReportReq");
        }
    }

    @Metadata
    public interface FeedLogUnicastInfoListener {
        void onFeedLogUnicastInfo(@NotNull LpfNotice.FeedLogUnicastInfo r1);
    }

    void addFeedLogUnicastInfoListener(@NotNull FeedLogUnicastInfoListener r1);

    void feedLogReportReq(long r1, int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @NotNull IDataCallback<LpfNotice.FeedLogReportResp> r7);
}
