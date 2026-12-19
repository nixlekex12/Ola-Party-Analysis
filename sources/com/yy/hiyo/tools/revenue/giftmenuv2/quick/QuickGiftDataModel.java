package com.yy.hiyo.tools.revenue.giftmenuv2.quick;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.room.srv.celebration.GetRoomEasyAtmosphereGiftReq;
import net.ihago.room.srv.celebration.GetRoomEasyAtmosphereGiftRes;
import net.ihago.room.srv.celebration.GetUserEasySwitchFaceGiftAndStatusReq;
import net.ihago.room.srv.celebration.GetUserEasySwitchFaceGiftAndStatusRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class QuickGiftDataModel {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public QuickGiftDataModel() {
        this.a = k.b(QuickGiftDataModel$rpcService$2.INSTANCE);
    }

    private final net.ihago.room.srv.celebration.a b() {
        return (net.ihago.room.srv.celebration.a) this.a.getValue();
    }

    public final void a(@NotNull String r3, int r4, @NotNull final com.yy.appbase.callback.b<GetUserEasySwitchFaceGiftAndStatusRes> r5) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        GetUserEasySwitchFaceGiftAndStatusReq r6 = new GetUserEasySwitchFaceGiftAndStatusReq.Builder().build();
        net.ihago.room.srv.celebration.a r0 = b();
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        r0.f(r6).d(r3).a().a(new QuickGiftDataModel$getLongClickGiftList$1(r5)).a(QuickGiftDataModel$getLongClickGiftList$2.INSTANCE);
    }

    public final void c(@NotNull String r3, int r4, @NotNull final com.yy.appbase.callback.b<GetRoomEasyAtmosphereGiftRes> r5) {
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r5, "callback");
        GetRoomEasyAtmosphereGiftReq r6 = new GetRoomEasyAtmosphereGiftReq.Builder().plugin_type(Integer.valueOf(r4)).build();
        net.ihago.room.srv.celebration.a r0 = b();
        Intrinsics.checkNotNullExpressionValue(r6, HiAnalyticsConstant.Direction.REQUEST);
        r0.d(r6).d(r3).a().a(new QuickGiftDataModel$getUserQuickGiftList$1(r5)).a(QuickGiftDataModel$getUserQuickGiftList$2.INSTANCE);
    }
}
