package com.yy.mobile.framework.revenue.gppay;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum GPInAppBillingStatus extends Enum<GPInAppBillingStatus> {
    private static final /* synthetic */ GPInAppBillingStatus[] $VALUES = null;
    public static final GPInAppBillingStatus BILLING_SERVICE_TIMEOUT = null;
    public static final GPInAppBillingStatus BILLING_UNAVAILABLE = null;
    public static final GPInAppBillingStatus DEVELOPER_ERROR = null;
    public static final GPInAppBillingStatus ERROR = null;
    public static final GPInAppBillingStatus ERROR_PURCHASES_INFO_EMPTY = null;
    public static final GPInAppBillingStatus FEATURE_NOT_SUPPORTED = null;
    public static final GPInAppBillingStatus ITEM_ALREADY_OWNED = null;
    public static final GPInAppBillingStatus ITEM_NOT_OWNED = null;
    public static final GPInAppBillingStatus ITEM_UNAVAILABLE = null;
    public static final GPInAppBillingStatus OK = null;
    public static final GPInAppBillingStatus SERVICE_DISCONNECTED = null;
    public static final GPInAppBillingStatus SERVICE_TIMEOUT = null;
    public static final GPInAppBillingStatus SERVICE_UNAVAILABLE = null;
    public static final GPInAppBillingStatus UNKNOWN = null;
    public static final GPInAppBillingStatus USER_CANCELED = null;
    final int code;
    final String message;

    static {
        GPInAppBillingStatus r0 = new GPInAppBillingStatus("SERVICE_DISCONNECTED", 0, -1, "Google Store Service链接断开，连接失败");
        SERVICE_DISCONNECTED = r0;
        GPInAppBillingStatus r1 = new GPInAppBillingStatus("FEATURE_NOT_SUPPORTED", 1, -2, "设备当前的Google Store不支持此功能");
        FEATURE_NOT_SUPPORTED = r1;
        GPInAppBillingStatus r3 = new GPInAppBillingStatus("OK", 2, 0, "成功");
        OK = r3;
        GPInAppBillingStatus r5 = new GPInAppBillingStatus("USER_CANCELED", 3, 1, "用户按下了“返回”或者取消了对话");
        USER_CANCELED = r5;
        GPInAppBillingStatus r7 = new GPInAppBillingStatus("SERVICE_UNAVAILABLE", 4, 2, "网络连接丢失");
        SERVICE_UNAVAILABLE = r7;
        GPInAppBillingStatus r9 = new GPInAppBillingStatus("BILLING_UNAVAILABLE", 5, 3, "Billing API 版本不受所请求类型的支持(一般支付环境问题)");
        BILLING_UNAVAILABLE = r9;
        GPInAppBillingStatus r11 = new GPInAppBillingStatus("ITEM_UNAVAILABLE", 6, 4, "请求的商品不可以购买");
        ITEM_UNAVAILABLE = r11;
        GPInAppBillingStatus r13 = new GPInAppBillingStatus("DEVELOPER_ERROR", 7, 5, "向 API 提供的参数无效! 此错误也可能说明未在 Google Play 中针对应用内购买结算正确签署或设置应用，或者应用在其清单中不具备所需的权限。");
        DEVELOPER_ERROR = r13;
        GPInAppBillingStatus r8 = new GPInAppBillingStatus("ERROR", 8, 6, "API 操作期间发生致命错误");
        ERROR = r8;
        GPInAppBillingStatus r6 = new GPInAppBillingStatus("ITEM_ALREADY_OWNED", 9, 7, "由于已经拥有该商品，购买失败");
        ITEM_ALREADY_OWNED = r6;
        GPInAppBillingStatus r4 = new GPInAppBillingStatus("ITEM_NOT_OWNED", 10, 8, "由于未拥有该商品，消耗失败");
        ITEM_NOT_OWNED = r4;
        GPInAppBillingStatus r10 = new GPInAppBillingStatus("BILLING_SERVICE_TIMEOUT", 11, -3, "谷歌服务连接超时");
        BILLING_SERVICE_TIMEOUT = r10;
        GPInAppBillingStatus r12 = new GPInAppBillingStatus("SERVICE_TIMEOUT", 12, 101, "谷歌服务连接超时");
        SERVICE_TIMEOUT = r12;
        GPInAppBillingStatus r2 = new GPInAppBillingStatus("ERROR_PURCHASES_INFO_EMPTY", 13, 103, "查询不到对应商品信息");
        ERROR_PURCHASES_INFO_EMPTY = r2;
        GPInAppBillingStatus r14 = new GPInAppBillingStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 14, -100, "未知状态");
        UNKNOWN = r14;
        $VALUES = new GPInAppBillingStatus[]{r0, r1, r3, r5, r7, r9, r11, r13, r8, r6, r4, r10, r12, r2, r14};
    }

    private GPInAppBillingStatus(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.code = r3;
        this.message = r4;
    }

    public static GPInAppBillingStatus valueOf(int r0) {
        switch(r0) {
            case -3: goto L28;
            case -2: goto L26;
            case -1: goto L24;
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        return UNKNOWN;
    L6:
        return ITEM_NOT_OWNED;
    L8:
        return ITEM_ALREADY_OWNED;
    L10:
        return ERROR;
    L12:
        return DEVELOPER_ERROR;
    L14:
        return ITEM_UNAVAILABLE;
    L16:
        return BILLING_UNAVAILABLE;
    L18:
        return SERVICE_UNAVAILABLE;
    L20:
        return USER_CANCELED;
    L22:
        return OK;
    L24:
        return SERVICE_DISCONNECTED;
    L26:
        return FEATURE_NOT_SUPPORTED;
    L28:
        return BILLING_SERVICE_TIMEOUT;
    }

    public static GPInAppBillingStatus valueOf(String r1) {
        return (GPInAppBillingStatus) Enum.valueOf(GPInAppBillingStatus.class, r1);
    }

    public static GPInAppBillingStatus[] values() {
        return (GPInAppBillingStatus[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
}
