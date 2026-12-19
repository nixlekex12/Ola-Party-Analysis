package com.tradplus.ads.base.network;

import android.text.TextUtils;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.LogUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPHttpBuilder extends BaseHttpRequest {
    protected String body;
    protected Map<String, String> headerMap;
    protected boolean isEncrypt;
    protected Class parseClass;
    protected String url;
    protected String userUUId;

    public TPHttpBuilder(String r3, String r4) {
        this(r3, "", r4, false);
    }

    public TPHttpBuilder(String r2, String r3, String r4) {
        this(r2, r3, r4, false);
    }

    public TPHttpBuilder(String r4, String r5, String r6, boolean r7) {
        this.userUUId = TPDataManager.getInstance().getUuId().replace("-", "").substring(3);
        this.url = r4;
        this.isEncrypt = r7;
        this.connectTimeout = TPSettingManager.getInstance().getHttpSettingData(r6);
        HashMap r8 = new HashMap();
        this.headerMap = r8;
        r8.put("s", this.userUUId);
        this.headerMap.put("content-type", "text/plain");
        if (r7 == false) goto L5;
        this.body = new AESUtils(this.userUUId).encrypt(r5);
    L6:
        LogUtil.ownShow("TPHttp url = " + r4 + " isEncrypt = " + r7 + " body = " + r5 + "\n this body = \n" + this.body + " \nuserUUId = " + this.userUUId);
        return;
    L5:
        this.body = r5;
        goto L6
    }

    public TPHttpBuilder(String r2, String r3, boolean r4) {
        this(r2, "", r3, r4);
    }

    protected Object parse(String r3) {
        LogUtil.ownShow("response data: " + r3);     // Catch: Throwable -> L18
        if (this.parseClass == null) goto L13;
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (this.isEncrypt == false) goto L11;
        return JSON.parseObject(new AESUtils(this.userUUId).decrypt(r3), this.parseClass);
    L11:
        return JSON.parseObject(r3, this.parseClass);
    L13:
        if (TextUtils.isEmpty(r3) == false) goto L15;
        return r3;
    L15:
        if (this.isEncrypt == true) goto L17;
        return r3;
    L17:
        return new AESUtils(this.userUUId).decrypt(r3);
    L18:
        th = move-exception;
        th.printStackTrace();
        return r3;
    }

    public void setConnectTimeout(int r1) {
        this.connectTimeout = r1;
    }

    public void setParseClass(Class r1) {
        this.parseClass = r1;
    }
}
