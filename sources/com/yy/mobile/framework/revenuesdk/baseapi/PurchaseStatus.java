package com.yy.mobile.framework.revenuesdk.baseapi;

import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum PurchaseStatus extends Enum<PurchaseStatus> {
    private static final /* synthetic */ PurchaseStatus[] $VALUES = null;
    public static final PurchaseStatus DELIVER_FAIL = null;
    public static final PurchaseStatus DELIVER_SUCCESS = null;
    public static final PurchaseStatus ORDER_FAIL = null;
    public static final PurchaseStatus ORDER_START = null;
    public static final PurchaseStatus ORDER_SUCCESS = null;
    public static final PurchaseStatus PAY_CANCEL = null;
    public static final PurchaseStatus PAY_FAIL = null;
    public static final PurchaseStatus PAY_START = null;
    public static final PurchaseStatus PAY_SUCCESS = null;
    public static final PurchaseStatus REPORT_FAIL = null;
    public static final PurchaseStatus REPORT_START = null;
    public static final PurchaseStatus REPORT_SUCCESS = null;
    public static final PurchaseStatus UNKNOWN = null;
    final int code;
    final String msg;

    static {
        PurchaseStatus r0 = new PurchaseStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0, "未知状态");
        UNKNOWN = r0;
        PurchaseStatus r1 = new PurchaseStatus("ORDER_START", 1, 100, "开始下单请求");
        ORDER_START = r1;
        PurchaseStatus r3 = new PurchaseStatus("ORDER_SUCCESS", 2, 101, "下单请求成功");
        ORDER_SUCCESS = r3;
        PurchaseStatus r5 = new PurchaseStatus("ORDER_FAIL", 3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, "下单请求失败");
        ORDER_FAIL = r5;
        PurchaseStatus r7 = new PurchaseStatus("PAY_START", 4, 110, "开始支付，支付页面拉起");
        PAY_START = r7;
        PurchaseStatus r9 = new PurchaseStatus("PAY_CANCEL", 5, 111, "支付取消");
        PAY_CANCEL = r9;
        PurchaseStatus r11 = new PurchaseStatus("PAY_SUCCESS", 6, 112, "支付成功");
        PAY_SUCCESS = r11;
        PurchaseStatus r12 = new PurchaseStatus("PAY_FAIL", 7, 113, "支付失败");
        PAY_FAIL = r12;
        PurchaseStatus r10 = new PurchaseStatus("REPORT_START", 8, 120, "上报开始");
        REPORT_START = r10;
        PurchaseStatus r8 = new PurchaseStatus("REPORT_SUCCESS", 9, 121, "上报成功");
        REPORT_SUCCESS = r8;
        PurchaseStatus r6 = new PurchaseStatus("REPORT_FAIL", 10, 122, "上报失败");
        REPORT_FAIL = r6;
        PurchaseStatus r4 = new PurchaseStatus("DELIVER_SUCCESS", 11, 131, "发货成功");
        DELIVER_SUCCESS = r4;
        PurchaseStatus r2 = new PurchaseStatus("DELIVER_FAIL", 12, 132, "发货失败");
        DELIVER_FAIL = r2;
        $VALUES = new PurchaseStatus[]{r0, r1, r3, r5, r7, r9, r11, r12, r10, r8, r6, r4, r2};
    }

    private PurchaseStatus(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.code = r3;
        this.msg = r4;
    }

    public static PurchaseStatus valueOf(int r1) {
        if (r1 == 131) goto L34;
        if (r1 == 132) goto L32;
        switch(r1) {
            case 100: goto L30;
            case 101: goto L28;
            case 102: goto L26;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 110: goto L24;
            case 111: goto L22;
            case 112: goto L20;
            case 113: goto L18;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 120: goto L16;
            case 121: goto L14;
            case 122: goto L12;
            default: goto L10;
        };
    L10:
        return UNKNOWN;
    L12:
        return REPORT_FAIL;
    L14:
        return REPORT_SUCCESS;
    L16:
        return REPORT_START;
    L18:
        return PAY_FAIL;
    L20:
        return PAY_SUCCESS;
    L22:
        return PAY_CANCEL;
    L24:
        return PAY_START;
    L26:
        return ORDER_FAIL;
    L28:
        return ORDER_SUCCESS;
    L30:
        return ORDER_START;
    L32:
        return DELIVER_FAIL;
    L34:
        return DELIVER_SUCCESS;
    }

    public static PurchaseStatus valueOf(String r1) {
        return (PurchaseStatus) Enum.valueOf(PurchaseStatus.class, r1);
    }

    public static PurchaseStatus[] values() {
        return (PurchaseStatus[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.msg;
    }
}
