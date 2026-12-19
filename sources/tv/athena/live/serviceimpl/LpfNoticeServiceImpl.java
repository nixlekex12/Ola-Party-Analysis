package tv.athena.live.serviceimpl;

import com.google.protobuf.nano.h;
import com.yy.liveplatform.proto.nano.LpfNotice;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.annotation.MessageBinding;
import tv.athena.annotation.ServiceRegister;
import tv.athena.live.api.IDataCallback;
import tv.athena.live.api.ILpfNoticeService;
import tv.athena.live.utils.l;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;
import tv.athena.service.api.event.ServiceUnicastEvent;

/* JADX INFO: loaded from: classes12.dex */
@ServiceRegister(serviceInterface = ILpfNoticeService.class)
@Metadata
public final class LpfNoticeServiceImpl implements ILpfNoticeService {
    public static final a b = null;
    private ILpfNoticeService.FeedLogUnicastInfoListener a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b extends l.f<LpfNotice.FeedLogReportResp> {
        final /* synthetic */ IDataCallback b;

        b(IDataCallback r1) {
            this.b = r1;
        }

        @NotNull
        public LpfNotice.FeedLogReportResp a() {
            return new LpfNotice.FeedLogReportResp();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            StringBuilder r0 = new StringBuilder();
            r0.append("feedLogReportReq onMessageFail ");
            r0.append(r3);
            r0.append(" , ");
            if (r4 == null) goto L5;
            String r5 = r4.getMessage();
        L6:
            r0.append(r5);
            tv.athena.live.utils.a.f("LpfNoticeServiceImpl", r0.toString());
            this.b.onDataNotAvailable(r3.getResultCode(), r3.getDescription());
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfNotice.FeedLogReportResp> r3) {
            Intrinsics.g(r3, "response");
            tv.athena.live.utils.a.f("LpfNoticeServiceImpl", "feedLogReportReq " + ((LpfNotice.FeedLogReportResp) r3.getMessage()).code);
            if (((LpfNotice.FeedLogReportResp) r3.getMessage()).code != 0) goto L5;
            this.b.onDataLoaded(r3.getMessage());
            return;
        L5:
            this.b.onDataNotAvailable(((LpfNotice.FeedLogReportResp) r3.getMessage()).code, "get not report");
        }
    }

    static {
        b = new a(null);
    }

    public LpfNoticeServiceImpl() {
        tv.athena.core.sly.a.a.b(this);
        tv.athena.live.utils.a.f("LpfNoticeServiceImpl", "init");
    }

    @Override // tv.athena.live.api.ILpfNoticeService
    public void addFeedLogUnicastInfoListener(@NotNull ILpfNoticeService.FeedLogUnicastInfoListener r2) {
        Intrinsics.g(r2, "listener");
        this.a = r2;
    }

    @Override // tv.athena.live.api.ILpfNoticeService
    public void feedLogReportReq(long r2, int r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @NotNull IDataCallback<LpfNotice.FeedLogReportResp> r8) {
        Intrinsics.g(r8, "callback");
        LpfNotice.FeedLogReportReq r0 = new LpfNotice.FeedLogReportReq();
        r0.id = r2;
        r0.type = r4;
        r0.reportMessage = r5;
        r0.contacts = r6;
        r0.logUrl = r7;
        l.e r3 = new l.e();
        r3.c = "lpfNotice";
        r3.b = "feedLogReport";
        r3.d = r0;
        l.c(r3, new b(r8));
    }

    @MessageBinding
    public final void registerUnicast(@NotNull ServiceUnicastEvent r4) {
        Intrinsics.g(r4, "event");
        if (Intrinsics.c(r4.getServerName(), "lpfNotice") == true) goto L5;
        return;
    L5:
        if (Intrinsics.c(r4.getFuncName(), "feedLogUnicast") == false) goto L11;
        LpfNotice.FeedLogUnicastInfo r5 = LpfNotice.FeedLogUnicastInfo.parseFrom(r4.getMessage());
        tv.athena.live.utils.a.f("LpfNoticeServiceImpl", "onFeedLogUnicastInfo type = " + r5.type);
        ILpfNoticeService.FeedLogUnicastInfoListener r0 = this.a;
        if (r0 == null) goto L12;
        Intrinsics.d(r5, "feedLogUnicastInfo");
        r0.onFeedLogUnicastInfo(r5);
        return;
    L12:
        return;
    }
}
