package net.ihago.money.api.dressup;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiyo.proto.RealRpcCall;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class a implements l {
    public a() {
    }

    @NotNull
    public final j0<AddWishItemsReq, AddWishItemsRes> a(@NotNull AddWishItemsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "AddWishItems", r9, AddWishItemsRes.class, 21000);
    }

    @NotNull
    public final j0<BatchGetUserDressingReq, BatchGetUserDressingRes> b(@NotNull BatchGetUserDressingReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "BatchGetDressing", r9, BatchGetUserDressingRes.class, 21000);
    }

    @NotNull
    public final j0<BatchGetWishInfoReq, BatchGetWishInfoRes> c(@NotNull BatchGetWishInfoReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "BatchGetWishInfo", r9, BatchGetWishInfoRes.class, 21000);
    }

    @NotNull
    public final j0<BatchGiftReq, BatchGiftRes> d(@NotNull BatchGiftReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "BatchGift", r9, BatchGiftRes.class, 21000);
    }

    @NotNull
    public final j0<BatchPurchaseReq, BatchPurchaseRes> e(@NotNull BatchPurchaseReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "BatchPurchase", r9, BatchPurchaseRes.class, 21000);
    }

    @NotNull
    public final j0<CheckUserReq, CheckUserRes> f(@NotNull CheckUserReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "CheckUser", r9, CheckUserRes.class, 21000);
    }

    @NotNull
    public final j0<GetConfigReq, GetConfigRes> g(@NotNull GetConfigReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetConfig", r9, GetConfigRes.class, 21000);
    }

    @NotNull
    public final j0<GetCurProductReq, GetCurProductRes> h(@NotNull GetCurProductReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetCurProduct", r9, GetCurProductRes.class, 21000);
    }

    @NotNull
    public final j0<GetDeepLinkRecListReq, GetDeepLinkRecListRes> i(@NotNull GetDeepLinkRecListReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetDeepLinkRecList", r9, GetDeepLinkRecListRes.class, 21000);
    }

    @NotNull
    public final j0<GetLatestRecvReq, GetLatestRecvRes> j(@NotNull GetLatestRecvReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetLatestRecv", r9, GetLatestRecvRes.class, 21000);
    }

    @NotNull
    public final j0<GetMyCouponsReq, GetMyCouponsRes> k(@NotNull GetMyCouponsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetMyCoupons", r9, GetMyCouponsRes.class, 21000);
    }

    @NotNull
    public final j0<GetMyDressLogReq, GetMyDressLogRes> l(@NotNull GetMyDressLogReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetMyDressLog", r9, GetMyDressLogRes.class, 21000);
    }

    @NotNull
    public final j0<GetRecommendedDressupReq, GetRecommendedDressupRes> m(@NotNull GetRecommendedDressupReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetRecommendedDressup", r9, GetRecommendedDressupRes.class, 21000);
    }

    @NotNull
    public final j0<GetTabsReq, GetTabsRes> n(@NotNull GetTabsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "GetTabs", r9, GetTabsRes.class, 21000);
    }

    @NotNull
    public final j0<ListEditPartReq, ListEditPartRes> o(@NotNull ListEditPartReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "ListEditPart", r9, ListEditPartRes.class, 21000);
    }

    @NotNull
    public final j0<ListWishItemReq, ListWishItemRes> p(@NotNull ListWishItemReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "ListWishItem", r9, ListWishItemRes.class, 21000);
    }

    @NotNull
    public final j0<RecvCouponsReq, RecvCouponsRes> q(@NotNull RecvCouponsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "RecvCoupons", r9, RecvCouponsRes.class, 21000);
    }

    @NotNull
    public final j0<RemWishItemsReq, RemWishItemsRes> r(@NotNull RemWishItemsReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "RemWishItems", r9, RemWishItemsRes.class, 21000);
    }

    @NotNull
    public final j0<SetUserReq, SetUserRes> s(@NotNull SetUserReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "SetUser", r9, SetUserRes.class, 21000);
    }

    @NotNull
    public final j0<UpdateUserDressupReq, UpdateUserDressupRes> t(@NotNull UpdateUserDressupReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "UpdateUserDressup", r9, UpdateUserDressupRes.class, 21000);
    }

    @NotNull
    public final j0<UpdateUserGenderReq, UpdateUserGenderRes> u(@NotNull UpdateUserGenderReq r9) {
        Intrinsics.checkNotNullParameter(r9, HiAnalyticsConstant.Direction.REQUEST);
        return new RealRpcCall("net.ihago.money.api.dressup", "Dressup", "UpdateUserGender", r9, UpdateUserGenderRes.class, 21000);
    }
}
