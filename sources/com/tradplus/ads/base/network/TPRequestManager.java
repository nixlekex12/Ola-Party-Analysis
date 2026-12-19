package com.tradplus.ads.base.network;

import android.content.Context;
import com.tradplus.ads.base.bean.TPPrivacyInfo;
import com.tradplus.ads.base.common.TPURLManager;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.serialization.JSON;

/* JADX INFO: loaded from: classes4.dex */
public class TPRequestManager {
    private static TPRequestManager instance;
    private static boolean isHttpEncrypt;
    private static boolean isUserSetting;

    static {
    }

    public TPRequestManager() {
    }

    public static TPRequestManager getInstance() {
        if (instance != null) goto L6;
        instance = new TPRequestManager();
    L6:
        return instance;
    }

    public static boolean isIsHttpEncrypt() {
        return isHttpEncrypt;
    }

    public static void setIsHttpEncrypt(boolean r1) {
        isUserSetting = true;
        isHttpEncrypt = r1;
    }

    public static void setServeHttpEncrypt(boolean r1) {
        if (isUserSetting == true) goto L6;
        isHttpEncrypt = r1;
        return;
    }

    public void requestBidding(String r5, int r6, BaseHttpRequest.OnHttpLoaderListener r7) {
        TPHttpPostRequest r0 = new TPHttpPostRequest(TPURLManager.getInstance().getBiddingPostUrl(), r5, "", isHttpEncrypt);
        r0.setConnectTimeout(r6);
        r0.setParseClass(BiddingResponse.class);
        r0.request(r7);
    }

    public void requestCallback(String r4, TPUrlGenerator r5, BaseHttpRequest.OnHttpLoaderListener r6) {
        if (isHttpEncrypt == false) goto L5;
        BaseHttpRequest r0 = new TPHttpPostRequest(r4, JSON.toJSONString(r5.getParamMap()), "http_timeout_event", isHttpEncrypt);
    L6:
        r0.request(r6);
        return;
    L5:
        r0 = new TPHttpGetRequest(r4, r5.getParamData(), "http_timeout_event", isHttpEncrypt);
        goto L6
    }

    public void requestConf(Context r2, String r3, long r4, String r6, BaseHttpRequest.OnHttpLoaderListener r7) {
        TPUrlGenerator r0 = new TPUrlGenerator(r2);
        r0.withAdUnitId(r3).withKeywords("").withRespTime(r4).withRespUid(r6);
        r0.generateConfig();
        if (isHttpEncrypt == false) goto L5;
        TPHttpBuilder r5 = new TPHttpPostRequest(TPURLManager.getInstance().getConfigURL(), JSON.toJSONString(r0.getParamMap()), "http_timeout_conf", isHttpEncrypt);
    L6:
        r5.setParseClass(ConfigResponse.class);
        r5.request(r7);
        return;
    L5:
        r5 = new TPHttpGetRequest(TPURLManager.getInstance().getConfigURL(), r0.getParamData(), "http_timeout_conf", isHttpEncrypt);
        goto L6
    }

    public void requestCrossConfig(Context r2, String r3, String r4, String r5, int r6, BaseHttpRequest.OnHttpLoaderListener r7) {
        TPUrlGenerator r0 = new TPUrlGenerator(r2);
        r0.withAdUnitId(r4).withAdCampaignIdId(r3).withAdOrientation(r6).withAdType(r5);
        r0.generateCrossConfig();
        if (isHttpEncrypt == false) goto L5;
        TPHttpBuilder r8 = new TPHttpPostRequest(TPURLManager.getInstance().getCrossProURL(), JSON.toJSONString(r0.getParamMap()), "http_timeout_crosspromotion", isHttpEncrypt);
    L6:
        r8.setParseClass(CPAdResponse.class);
        r8.request(r7);
        return;
    L5:
        r8 = new TPHttpGetRequest(TPURLManager.getInstance().getCrossProURL(), r0.getParamData(), "http_timeout_crosspromotion", isHttpEncrypt);
        goto L6
    }

    public void requestNormalGet(String r3, String r4, BaseHttpRequest.OnHttpLoaderListener r5, int r6) {
        new TPHttpGetRequest(r3, r4, false).request(r5, r6);
    }

    public void requestOpen(Context r5, BaseHttpRequest.OnHttpLoaderListener r6) {
        TPUrlGenerator r0 = new TPUrlGenerator(r5);
        r0.generateOpen();
        if (isHttpEncrypt == false) goto L5;
        TPHttpBuilder r7 = new TPHttpPostRequest(TPURLManager.getInstance().getOpenUrl(), JSON.toJSONString(r0.getParamMap()), "http_timeout_event", isHttpEncrypt);
    L6:
        r7.setParseClass(TPOpenResponse.class);
        r7.request(r6);
        return;
    L5:
        r7 = new TPHttpGetRequest(TPURLManager.getInstance().getOpenUrl(), r0.getParamData(), "http_timeout_event", isHttpEncrypt);
        goto L6
    }

    public void requestPrivacy(Context r6, BaseHttpRequest.OnHttpLoaderListener r7) {
        TPUrlGenerator r1 = new TPUrlGenerator(r6);
        r1.generatePrivacy();
        if (isHttpEncrypt == false) goto L5;
        TPHttpBuilder r8 = new TPHttpPostRequest(TPURLManager.getInstance().getPrivacyHost(), JSON.toJSONString(r1.getParamMap()), "http_timeout_event", isHttpEncrypt);
    L6:
        r8.setParseClass(TPPrivacyInfo.class);
        r8.request(r7);
        return;
    L5:
        r8 = new TPHttpGetRequest(TPURLManager.getInstance().getPrivacyHost(), r1.getParamData(), "http_timeout_event", isHttpEncrypt);
        goto L6
    }

    public void requestPushMessage(String r4, String r5, BaseHttpRequest.OnHttpLoaderListener r6) {
        new TPHttpPostRequest(r4, r5, "http_timeout_event", isIsHttpEncrypt()).request(r6, 3);
    }

    public void requestTTDToken(String r5, BaseHttpRequest.OnHttpLoaderListener r6) {
        TPHttpPostRequest r0 = new TPHttpPostRequest(TPURLManager.getInstance().getTTDPostUrl(), r5, "", isHttpEncrypt);
        r0.setParseClass(TTDResponse.class);
        r0.request(r6);
    }

    public void requestVisual(Context r3, String r4, String r5, BaseHttpRequest.OnHttpLoaderListener r6) {
        TPUrlGenerator r0 = new TPUrlGenerator(r3);
        r0.generateTools(r5);
        if (isHttpEncrypt == false) goto L5;
        BaseHttpRequest r7 = new TPHttpPostRequest(r4, JSON.toJSONString(r0.getParamMap()), "http_timeout_event", isHttpEncrypt);
    L6:
        r7.request(r6);
        return;
    L5:
        r7 = new TPHttpGetRequest(r4, r0.getParamData(), "http_timeout_event", isHttpEncrypt);
        goto L6
    }
}
