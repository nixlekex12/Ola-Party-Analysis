package tv.athena.live.utils;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.liveplatform.proto.nano.LpfLiveroomtemplateV2;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.service.api.MessageResponse;
import tv.athena.service.api.ServiceFailResult;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class j {

    @NotNull
    private static final HashMap<String, LpfLiveroomtemplateV2.LiveRoomInfoV2> a = null;
    private static long b;
    public static final j c = null;

    @Metadata
    public static final class a extends l.f<LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2> {
        final /* synthetic */ l.f b;

        a(l.f r1) {
            this.b = r1;
        }

        @NotNull
        public LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2 a() {
            return new LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public /* bridge */ /* synthetic */ com.google.protobuf.nano.h get() {
            return a();
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageFail(@NotNull ServiceFailResult r3, @Nullable Exception r4) {
            Intrinsics.g(r3, "errorCode");
            tv.athena.live.utils.a.f("RoomInfoV2Repository", "batchGetLiveRoomInfoReqV2 onMessageFail " + r3 + ", " + r4);
            this.b.onMessageFail(r3, r4);
        }

        @Override // tv.athena.service.api.IMessageCallback
        public void onMessageSuccess(@NotNull MessageResponse<LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2> r10) {
            Intrinsics.g(r10, "response");
            this.b.onMessageSuccess(r10);
            tv.athena.live.utils.a.f("RoomInfoV2Repository", "batchGetLiveRoomInfoReqV2 onMessageSuccess " + ((LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2) r10.getMessage()).code);
            if (((LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2) r10.getMessage()).code != 0) goto L9;
            StringBuilder r0 = new StringBuilder();
            r0.append("batchGetLiveRoomInfoReqV2 ");
            r0.append("onMessageSuccess ");
            r0.append(((LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2) r10.getMessage()).timestamp);
            r0.append(' ');
            r0.append("- ");
            j r1 = j.c;
            r0.append(r1.e());
            tv.athena.live.utils.a.f("RoomInfoV2Repository", r0.toString());
            if (((LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2) r10.getMessage()).timestamp <= r1.e()) goto L11;
            r1.d().clear();
            LpfLiveroomtemplateV2.LiveRoomInfoV2[] r2 = ((LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2) r10.getMessage()).liveRoomInfos;
            Intrinsics.d(r2, "response.message.liveRoomInfos");
            int r3 = r2.length;
            int r4 = 0;
        L7:
            if (r4 >= r3) goto L12;
            LpfLiveroomtemplateV2.LiveRoomInfoV2 r5 = r2[r4];
            String r6 = r5.channelInfo.streamRoomId;
            tv.athena.live.utils.a.f("RoomInfoV2Repository", "batchGetLiveRoomInfoReqV2 onMessageSuccess key " + r6);
            j r7 = j.c;
            HashMap<String, LpfLiveroomtemplateV2.LiveRoomInfoV2> r8 = r7.d();
            Intrinsics.d(r6, "key");
            Intrinsics.d(r5, "it");
            r8.put(r6, r5);
            r7.f(((LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2) r10.getMessage()).timestamp);
            r4 = r4 + 1;
            goto L7
        L12:
            return;
        L11:
            return;
        }
    }

    static {
        c = new j();
        a = new HashMap();
    }

    private j() {
    }

    public final void a(@NotNull String[] r2, @NotNull l.f<LpfLiveroomtemplateV2.BatchGetLiveRoomInfoRespV2> r3) {
        Intrinsics.g(r2, "streamRoomIds");
        Intrinsics.g(r3, "callback");
        LpfLiveroomtemplateV2.BatchGetLiveRoomInfoReqV2 r0 = new LpfLiveroomtemplateV2.BatchGetLiveRoomInfoReqV2();
        r0.streamRoomIds = r2;
        l.e r4 = new l.e();
        r4.d = r0;
        r4.b = "batchGetLiveRoomInfoV2";
        r4.c = "lpfLiveRoomTemplateV2";
        l.b(r4, new a(r3));
    }

    public final void b() {
        tv.athena.live.utils.a.f("RoomInfoV2Repository", "clearCache");
        a.clear();
    }

    public final void c(@NotNull LpfLiveroomtemplateV2.GetLiveRoomInfoReqV2 r3, @NotNull l.f<LpfLiveroomtemplateV2.GetLiveRoomInfoRespV2> r4) {
        Intrinsics.g(r3, HiAnalyticsConstant.Direction.REQUEST);
        Intrinsics.g(r4, "callBack");
        l.e r0 = new l.e();
        r0.b = "getLiveRoomInfoV2";
        r0.c = "lpfLiveRoomTemplateV2";
        r0.d = r3;
        l.b(r0, r4);
    }

    @NotNull
    public final HashMap<String, LpfLiveroomtemplateV2.LiveRoomInfoV2> d() {
        return a;
    }

    public final long e() {
        return b;
    }

    public final void f(long r1) {
        b = r1;
    }
}
