package com.yy.hiyo.wallet.pay.proto;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes9.dex */
public final enum PayStatus extends Enum<PayStatus> {
    private static final /* synthetic */ PayStatus[] $VALUES = null;
    public static final PayStatus APPLE_PAY_FAIL = null;
    public static final PayStatus CAN_NOT_USE = null;
    public static final PayStatus HAD_FINISH = null;
    public static final PayStatus OK = null;
    public static final PayStatus SEVER_ERROR = null;
    public static final PayStatus UNKNOWN = null;
    public static final PayStatus VALIDATE_FAIL = null;
    public static final PayStatus WRONG_ARGS = null;
    final int code;
    final String msg;

    static {
        PayStatus r0 = new PayStatus("OK", 0, 1, "请求成功");
        OK = r0;
        PayStatus r1 = new PayStatus("VALIDATE_FAIL", 1, -1, "账号验证失败");
        VALIDATE_FAIL = r1;
        PayStatus r4 = new PayStatus("CAN_NOT_USE", 2, -5, "账户已冻结");
        CAN_NOT_USE = r4;
        PayStatus r5 = new PayStatus("APPLE_PAY_FAIL", 3, -14, "苹果支付凭证重复验证");
        APPLE_PAY_FAIL = r5;
        PayStatus r7 = new PayStatus("HAD_FINISH", 4, -20, "订单已经完成");
        HAD_FINISH = r7;
        PayStatus r9 = new PayStatus("WRONG_ARGS", 5, -400, "参数错误，特指参数缺失");
        WRONG_ARGS = r9;
        PayStatus r11 = new PayStatus("SEVER_ERROR", 6, -500, "服务端错误");
        SEVER_ERROR = r11;
        PayStatus r12 = new PayStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 7, 0, "未知状态");
        UNKNOWN = r12;
        $VALUES = new PayStatus[]{r0, r1, r4, r5, r7, r9, r11, r12};
    }

    private PayStatus(String r1, int r2, int r3, String r4) {
        super(r1, r2);
        this.code = r3;
        this.msg = r4;
    }

    public static PayStatus valueOf(int r1) {
        if (r1 == (-500)) goto L27;
        if (r1 == (-400)) goto L25;
        if (r1 == (-14)) goto L23;
        if (r1 == (-5)) goto L21;
        if (r1 == (-1)) goto L19;
        if (r1 == 1) goto L17;
        return UNKNOWN;
    L17:
        return OK;
    L19:
        return VALIDATE_FAIL;
    L21:
        return CAN_NOT_USE;
    L23:
        return APPLE_PAY_FAIL;
    L25:
        return WRONG_ARGS;
    L27:
        return SEVER_ERROR;
    }

    public static PayStatus valueOf(String r1) {
        return (PayStatus) Enum.valueOf(PayStatus.class, r1);
    }

    public static PayStatus[] values() {
        return (PayStatus[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.code + " , " + this.msg;
    }
}
