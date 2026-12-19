package com.yy.hiyo.wallet.recharge.internal.sdk;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.mobile.framework.revenuesdk.baseapi.PurchaseStatus;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PurchaseStatus.values().length];
            r0[PurchaseStatus.ORDER_FAIL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[PurchaseStatus.PAY_CANCEL.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[PurchaseStatus.PAY_FAIL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[PurchaseStatus.REPORT_FAIL.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[PurchaseStatus.DELIVER_FAIL.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @NotNull
    public static final com.yy.billing.base.a a(@NotNull PurchaseInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        JSONObject r0 = com.yy.base.utils.json.a.f(r3.data);
        com.yy.billing.base.a r4 = com.yy.billing.base.a.h(r3.signature, r3.data).k(r0.optString("orderId")).m(r0.optString("productId")).n(r0.optLong("purchaseTime")).o(r0.optString("token", r0.optString("purchaseToken"))).j(r0.optBoolean("acknowledged", true)).l(r0.optString("developerPayload")).i();
        Intrinsics.checkNotNullExpressionValue(r4, "newBuilder(signature, da…yload\"))\n        .build()");
        return r4;
    }

    @NotNull
    public static final String b(@Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        String r0 = "";
        if (r2 != null) goto L6;
    L16:
        return r0;
    L6:
        if (CommonExtensionsKt.k(r2.c()) == false) goto L18;
        String r3 = r2.c();
        if (r3 == null) goto L15;
        r0 = r3;
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "{\n        if (chOrderid.…        }\n        }\n    }");
        goto L16
    L18:
        String r4 = r2.f();     // Catch: Exception -> L17
        if (r4 != null) goto L14;
        r4 = "";
    L14:
        r0 = com.yy.base.utils.json.a.f(r4).optString("chOrderId", "");     // Catch: Exception -> L17
        goto L15
    }

    public static final int c(@Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r4, int r5, @NotNull com.yy.hiyo.wallet.base.pay.bean.d r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        if (r4 == null) goto L5;
        PurchaseStatus r7 = r4.l();
        int r8 = a.a[r7.ordinal()];
        if (r8 != 1) goto L31;
        switch(r5) {
            case -714: goto L62;
            case -713: goto L62;
            case -712: goto L62;
            case -711: goto L62;
            default: goto L50;
        };
    L50:
        int r9 = 41000;
    L58:
        return r5 + r9;
    L62:
        return 40929;
    L31:
        if (r8 != 2) goto L33;
        return 20001;
    L33:
        if (r8 == 3) goto L43;
        if (r8 != 4) goto L37;
        r9 = 51000;
        goto L58
    L37:
        if (r8 == 5) goto L39;
        return 69000;
    L39:
        return 10004;
    L43:
        if (r6.n() != 1) goto L60;
        if (r5 != 7) goto L60;
        return 20701;
    L60:
        return r5 + 20000;
    L5:
        if (r5 != (-501)) goto L7;
    L27:
        return 40995;
    L7:
        if (r5 == (-104)) goto L39;
        if (r5 == (-5)) goto L27;
        if (r5 != 1) goto L12;
        return 0;
    L12:
        if (r5 != (-404)) goto L14;
    L25:
        return 10001;
    L14:
        if (r5 == (-403)) goto L27;
        if (r5 == (-401)) goto L27;
        if (r5 == (-400)) goto L25;
        if (r5 == (-12)) goto L27;
        if (r5 == (-11)) goto L27;
        switch(r5) {
            case -714: goto L51;
            case -713: goto L51;
            case -712: goto L51;
            case -711: goto L51;
            default: goto L24;
        };
    L24:
        return -1000;
    L51:
        return 40929;
    }
}
