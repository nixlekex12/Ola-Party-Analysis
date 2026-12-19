package com.yy.mobile.framework.revenuesdk.payapi.payservice;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.a;
import com.yy.mobile.framework.revenuesdk.payapi.bean.PurchaseInfo;
import com.yy.mobile.framework.revenuesdk.payapi.bean.l;
import com.yy.mobile.framework.revenuesdk.payapi.c;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface IPayMethod {

    public static final enum Status extends Enum<Status> {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final Status CALLBACK_TIMEOUT = null;
        public static final Status ERROR = null;
        public static final Status ILLEGAL_ARGUMENT = null;
        public static final Status NOT_SUPPORT = null;
        public static final Status OK = null;
        public static final Status UNKNOWN = null;
        final int code;
        final String message;

        static {
            Status r0 = new Status("OK", 0, 0, "支付成功");
            OK = r0;
            Status r1 = new Status("NOT_SUPPORT", 1, -101, "当前不支持该种支付方式");
            NOT_SUPPORT = r1;
            Status r3 = new Status("ERROR", 2, -102, "支付错误");
            ERROR = r3;
            Status r5 = new Status(GrsBaseInfo.CountryCodeSource.UNKNOWN, 3, -103, "未知错误");
            UNKNOWN = r5;
            Status r7 = new Status("CALLBACK_TIMEOUT", 4, -104, "回调超时");
            CALLBACK_TIMEOUT = r7;
            Status r9 = new Status("ILLEGAL_ARGUMENT", 5, -105, "无效参数");
            ILLEGAL_ARGUMENT = r9;
            $VALUES = new Status[]{r0, r1, r3, r5, r7, r9};
        }

        private Status(String r1, int r2, int r3, String r4) {
            super(r1, r2);
            this.code = r3;
            this.message = r4;
        }

        public static Status valueOf(int r1) {
            if (r1 == (-102)) goto L14;
            if (r1 == (-101)) goto L12;
            if (r1 == 0) goto L10;
            return UNKNOWN;
        L10:
            return OK;
        L12:
            return NOT_SUPPORT;
        L14:
            return ERROR;
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        public int getCode() {
            return this.code;
        }

        public String getMessage() {
            return this.message;
        }
    }

    void acknowledgePurchase(String r1, a r2);

    boolean doHangJob(Context r1, String r2, @NonNull PurchaseInfo r3, com.yy.mobile.framework.revenuesdk.baseapi.a<String> r4);

    void enablePaymentFailureRetries(boolean r1);

    boolean hasHangPayJobs(Context r1, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r2);

    boolean hasHangSubscribeJobs(Context r1, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r2);

    boolean isSupported(Context r1);

    boolean queryHistoryPurchaseBySkuType(@NonNull Context r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.a<List<PurchaseInfo>> r3);

    boolean querySkuDetails(Context r1, List<String> r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.a<List<l>> r4);

    void requestPay(Activity r1, long r2, String r4, String r5, boolean r6, c<PurchaseInfo> r7);

    void requestSubscription(Activity r1, long r2, String r4, String r5, boolean r6, c<PurchaseInfo> r7);
}
