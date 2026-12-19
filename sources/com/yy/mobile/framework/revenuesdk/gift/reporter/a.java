package com.yy.mobile.framework.revenuesdk.gift.reporter;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements b {

    @Nullable
    private final com.yy.mobile.framework.revenuesdk.baseapi.reporter.b a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public a(@Nullable com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "clientVer");
        Intrinsics.checkNotNullParameter(r4, "country");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    private final Map<String, String> e(com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r4) {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("uid", String.valueOf(r4.d));
        r0.put("code", r4.b.toString());
        r0.put(RemoteMessageConst.MessageBody.MSG, r4.c.toString());
        r0.put("retry", "0");
        String r1 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c.z;
        Intrinsics.checkNotNullExpressionValue(r1, "mCountry");
        r0.put("country", r1);
        r0.put("clientver", this.b);
        String r2 = r4.m;
        Intrinsics.checkNotNullExpressionValue(r2, "response.mOrderId");
        r0.put("orderid", r2);
        r0.put("area", this.c);
        r0.put("sdkver", "4.2.2");
        String r3 = r4.a;
        Intrinsics.checkNotNullExpressionValue(r3, "response.mEventId");
        r0.put("eventid", r3);
        String r5 = r4.i;
        Intrinsics.checkNotNullExpressionValue(r5, "response.mEventaliae");
        r0.put("eventaliae", r5);
        String r6 = r4.l;
        Intrinsics.checkNotNullExpressionValue(r6, "response.mDelay");
        r0.put("delay", r6);
        String r7 = r4.n;
        Intrinsics.checkNotNullExpressionValue(r7, "response.mGPOrderId");
        r0.put("gporderid", r7);
        String r8 = r4.o;
        Intrinsics.checkNotNullExpressionValue(r8, "response.mPurchaseTime");
        r0.put("purchasetime", r8);
        return r0;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.reporter.b
    public void a(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L9;
        Map<String, String> r0 = e(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onLoadPackageGiftResault", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"on…geGiftResault\", response)");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b.a.a(r1, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b, r3, 0, r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.reporter.b
    public void b(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L9;
        Map<String, String> r0 = e(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onSendGiftToMultiUserResault", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"on…tiUserResault\", response)");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b.a.a(r1, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b, r3, 0, r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.reporter.b
    public void c(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L9;
        Map<String, String> r0 = e(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().c("onSendGiftToUserResault", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getUri(\"on…ToUserResault\", response)");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b.a.a(r1, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.b, r3, 0, r11.b.toString(), null, 16, null);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.reporter.b
    public void d(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.c r11) {
        Intrinsics.checkNotNullParameter(r11, "response");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().d() == false) goto L9;
        Map<String, String> r0 = e(r11);
        String r2 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.a;
        Intrinsics.checkNotNullExpressionValue(r2, "ACT");
        r1.b(r2, r0);
        String r3 = com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.a().b("SendGiftSingleUser", r11);
        Intrinsics.checkNotNullExpressionValue(r3, "getInstance().getSummary…iftSingleUser\", response)");
        com.yy.mobile.framework.revenuesdk.baseapi.reporter.b.a.a(r1, com.yy.mobile.framework.revenuesdk.baseapi.reporter.a.b.c, r3, 0, r11.b.toString(), null, 16, null);
        return;
    }
}
