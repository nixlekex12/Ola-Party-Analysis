package com.yy.mobile.framework.revenuesdk.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.mobile.framework.revenuesdk.gift.GiftListFrom;
import com.yy.mobile.framework.revenuesdk.gift.IGiftService;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.i;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.k;
import com.yy.mobile.framework.revenuesdk.gift.m;
import com.yy.mobile.framework.revenuesdk.gift.o;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.c;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.d;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.e;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.f;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.g;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.h;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.j;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.l;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.n;
import com.yy.mobile.framework.revenuesdk.gift.requestparam.p;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements IGiftService {

    @NotNull
    public static final C2673a a = null;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.service.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2673a {
        private C2673a() {
        }

        public /* synthetic */ C2673a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new C2673a(null);
    }

    public a() {
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void addGiftEventCallback(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "giftEventCallback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "queryUserCouponStore be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getClientChannelMapping(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.a r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "getClientChannelMapping be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getGiftBagInfo(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.b r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.b> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "getGiftBagInfo be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getPropsDynamicResource(@NotNull l r2, @NotNull o<i> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "getPropsDynamicResource be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getPropsParts(@NotNull c r2, @NotNull o<GetPropsPartsResult> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "getPropsParts be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getRankEntranceInfo(@NotNull n r2, @NotNull o<k> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "getRankEntranceInfo be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void getToInfo(@NotNull d r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.m> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "getToInfo be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadAllGift(@NotNull g r1, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "loadAllGift be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    @NotNull
    public com.yy.mobile.framework.revenuesdk.gift.callbackresult.d loadAllGiftFromCache(@NotNull e r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "loadAllGiftFromCache be invoked but nothing could be done in DefaultGiftService", new Object[0]);
        return new com.yy.mobile.framework.revenuesdk.gift.callbackresult.d(new com.yy.mobile.framework.revenuesdk.gift.protocol.g(null, false, 2, null), r.m(), GiftListFrom.NONE);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadAllGiftJsonData(@NotNull f r1, @NotNull o<String> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "loadAllGiftJsonData be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    @Nullable
    public com.yy.mobile.framework.revenuesdk.gift.callbackresult.e loadGiftFromCache(@NotNull h r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "loadGiftFromCache be invoked but nothing could be done in DefaultGiftService", new Object[0]);
        return null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadGiftFromIdList(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.i r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "loadGift be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadPackageGift(@NotNull j r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.g> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "loadPackageGift be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void loadReceiveGiftAmount(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.k r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.h> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "loadReceiveGiftAmount be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void queryUserCouponStore(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.m r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.j> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "queryUserCouponStore be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void removeGiftEventCallback(@NotNull m r3) {
        Intrinsics.checkNotNullParameter(r3, "giftEventCallback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "removeGiftEventCallback be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void sendGiftToMultiUser(@NotNull p r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.l> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "sendGiftToMultiUser be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void sendGiftToUser(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.o r2, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.l> r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "sendGiftToUser be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void setCountryCode(@Nullable String r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "setCountryCode be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.IGiftService
    public void setCurrentUsedChannel(int r3) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("DefaultGiftService", "setCurrentUsedChannel be invoked but nothing could be done in DefaultGiftService", new Object[0]);
    }
}
