package com.tradplus.ads.base.bean;

/* JADX INFO: loaded from: classes4.dex */
public class TPAdError {
    private final int errorCode;
    private String errorMsg;

    public TPAdError(int r1, String r2) {
        this.errorCode = r1;
        this.errorMsg = r2;
    }

    public TPAdError(String r3) {
        int r4 = Integer.parseInt(r3);
        this.errorCode = r4;
        if (r4 != 1) goto L6;
        String r5 = "success";
    L126:
        this.errorMsg = r5;
        return;
    L6:
        if (r4 != 2) goto L9;
        r5 = "internal error!";
        goto L126
    L9:
        if (r4 != 3) goto L12;
        r5 = "load timeout";
        goto L126
    L12:
        if (r4 != 4) goto L15;
        r5 = "frequency limit.广告位频次限制。";
        goto L126
    L15:
        if (r4 != 5) goto L18;
        r5 = "ad not ready";
        goto L126
    L18:
        if (r4 != 6) goto L20;
    L125:
        r5 = "network not connection";
        goto L126
    L20:
        if (r4 == 408) goto L125;
        if (r4 == 7) goto L125;
        if (r4 == 204) goto L125;
        if (r4 != 8) goto L31;
        r5 = "has cache,no need to load again";
        goto L126
    L31:
        if (r4 != 9) goto L34;
        r5 = "waterfall bean is null.WaterFall没有拉取到广告源配置。";
        goto L126
    L34:
        if (r4 != 10) goto L37;
        r5 = "wrong config";
        goto L126
    L37:
        if (r4 != 11) goto L40;
        r5 = "load all adSource failed,please check oneLayerFailed callback to found more network error message。广告加载失败，开发者可通过oneLayerFailed监听具体失败原因。";
        goto L126
    L40:
        if (r4 != 12) goto L43;
        r5 = "no config";
        goto L126
    L43:
        if (r4 != 13) goto L46;
        r5 = "adapter not found";
        goto L126
    L46:
        if (r4 != 14) goto L49;
        r5 = "show ad failed";
        goto L126
    L49:
        if (r4 != 15) goto L52;
        r5 = "load failed interval please try again later";
        goto L126
    L52:
        if (r4 != 16) goto L55;
        r5 = "is loading please try again later";
        goto L126
    L55:
        if (r4 != 17) goto L58;
        r5 = "adapter config error";
        goto L126
    L58:
        if (r4 != 18) goto L61;
        r5 = "adapter error";
        goto L126
    L61:
        if (r4 != 19) goto L64;
        r5 = "has valid cache but not show";
        goto L126
    L64:
        if (r4 != 20) goto L67;
        r5 = "Context is not Acvitiy context";
        goto L126
    L67:
        if (r4 != 101) goto L70;
        r5 = "adContainer is null";
        goto L126
    L70:
        if (r4 != 102) goto L73;
        r5 = "adLayout is null";
        goto L126
    L73:
        if (r4 != 103) goto L76;
        r5 = "Bidding Failed";
        goto L126
    L76:
        if (r4 != 104) goto L78;
        r5 = "Wrong a TPUnitID requested";
        goto L126
    L78:
        if (r4 != 0) goto L81;
        r5 = "Bidding Success";
        goto L126
    L81:
        if (r4 != 21) goto L84;
        r5 = "Bidding 请求参数错误";
        goto L126
    L84:
        if (r4 != 22) goto L87;
        r5 = "Bidding 未查询到广告源";
        goto L126
    L87:
        if (r4 != 23) goto L89;
        r5 = "Bidding 不可用的Buyeruid";
        goto L126
    L89:
        if (r4 != 204) goto L92;
        r5 = "Bidding 请求三方未填充";
        goto L126
    L92:
        if (r4 != 30) goto L95;
        r5 = "Bidding 请求三方失败";
        goto L126
    L95:
        if (r4 != 31) goto L98;
        r5 = "Bidding 请求三方超时";
        goto L126
    L98:
        if (r4 != 32) goto L101;
        r5 = "Bidding 请求成功，resp.SeatBid 为空";
        goto L126
    L101:
        if (r4 != 33) goto L104;
        r5 = "Bidding req.id 与 resp.id 不一致";
        goto L126
    L104:
        if (r4 != 34) goto L107;
        r5 = "Bidding 请求成功，resp 解析 json 失败";
        goto L126
    L107:
        if (r4 != 35) goto L110;
        r5 = "Bidding 被舍弃：本次出价低于上次出价";
        goto L126
    L110:
        if (r4 != 36) goto L113;
        r5 = "Bidding 请求成功但adm 或 price 错误";
        goto L126
    L113:
        if (r4 != 37) goto L116;
        r5 = "Bidding 三方线程 goRoutine 超时";
        goto L126
    L116:
        if (r4 != 38) goto L119;
        r5 = "Bidding 三方请求超时, notice发送失败";
        goto L126
    L119:
        if (r4 != 39) goto L122;
        r5 = "Bidding notice 价格解密失败";
        goto L126
    L122:
        if (r4 != 40) goto L124;
        r5 = "Bidding 被舍弃，价格低于底价或超出bidding广告源保留数";
        goto L126
    L124:
        r5 = "other error";
        goto L126
    }

    public TPAdError(String r1, String r2) {
        this(r1);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.length() <= 0) goto L9;
        this.errorMsg = r2;
        return;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }
}
