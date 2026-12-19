package com.tradplus.ads.base.common;

import android.text.TextUtils;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.network.TPOpenResponse;
import com.tradplus.ads.common.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
public class TPURLManager {
    private static TPURLManager instance;
    private boolean isCnServer;
    private TPOpenResponse tpOpenResponse;

    public TPURLManager() {
        this.isCnServer = false;
    }

    public static TPURLManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TPURLManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TPURLManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPURLManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public String getAdxEventUrl() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getAdxev()) == true) goto L9;
        String r1 = this.tpOpenResponse.getAdxev();
    L18:
        LogUtil.ownShow("url = " + r1);
        return r1;
    L9:
        if (this.isCnServer == true) goto L15;
        if (TPDataManager.getInstance().isTestMode() == false) goto L13;
        r1 = "https://test-adx-event.tradplusad.com/ev";
        goto L18
    L13:
        r1 = "https://adx-event.tradplusad.com/ev";
        goto L18
    L15:
        if (TPDataManager.getInstance().isTestMode() == false) goto L17;
        r1 = "https://test-cn-adx-event.tradplusad.com/ev";
        goto L18
    L17:
        r1 = "https://cn-adx-event.tradplusad.com/ev";
        goto L18
    }

    public String getBiddingPostUrl() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getBiddingserver()) == true) goto L9;
        String r1 = this.tpOpenResponse.getBiddingserver();
    L18:
        LogUtil.ownShow("url = " + r1);
        return r1;
    L9:
        if (this.isCnServer == true) goto L15;
        if (TPDataManager.getInstance().isTestMode() == false) goto L13;
        r1 = "https://test-bidder.tradplusad.com/api/v1/headbidding";
        goto L18
    L13:
        r1 = "https://bidder.tradplusad.com/api/v1/headbidding";
        goto L18
    L15:
        if (TPDataManager.getInstance().isTestMode() == false) goto L17;
        r1 = "https://test-cn-bidder.tradplusad.com/api/v1/headbidding";
        goto L18
    L17:
        r1 = "https://cn-bidder.tradplusad.com/api/v1/headbidding";
        goto L18
    }

    public String getConfigHost() {
        if (this.isCnServer == true) goto L9;
        if (TPDataManager.getInstance().isTestMode() == false) goto L7;
        String r0 = "test-api.tradplusad.com";
    L12:
        LogUtil.ownShow("url = " + r0);
        return r0;
    L7:
        r0 = "api.tradplusad.com";
        goto L12
    L9:
        if (TPDataManager.getInstance().isTestMode() == false) goto L11;
        r0 = "test-cn-api.tradplusad.com";
        goto L12
    L11:
        r0 = "cn-api.tradplusad.com";
        goto L12
    }

    public String getConfigURL() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getConfserver()) == true) goto L9;
        String r1 = this.tpOpenResponse.getConfserver();
    L18:
        LogUtil.ownShow("url = " + r1);
        return r1;
    L9:
        if (this.isCnServer == true) goto L15;
        if (TPDataManager.getInstance().isTestMode() == false) goto L13;
        r1 = "https://test-api.tradplusad.com/api/v1_2/adconf";
        goto L18
    L13:
        r1 = "https://api.tradplusad.com/api/v1_2/adconf";
        goto L18
    L15:
        if (TPDataManager.getInstance().isTestMode() == false) goto L17;
        r1 = "https://test-cn-api.tradplusad.com/api/v1_2/adconf";
        goto L18
    L17:
        r1 = "https://cn-api.tradplusad.com/api/v1_2/adconf";
        goto L18
    }

    public String getCrossProEventUrl() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getCpev()) == true) goto L9;
        String r1 = this.tpOpenResponse.getCpev();
    L18:
        LogUtil.ownShow("url = " + r1);
        return r1;
    L9:
        if (this.isCnServer == true) goto L15;
        if (TPDataManager.getInstance().isTestMode() == false) goto L13;
        r1 = "https://test-crosspro-track.tradplusad.com/ev";
        goto L18
    L13:
        r1 = "https://crosspro-track.tradplusad.com/ev";
        goto L18
    L15:
        if (TPDataManager.getInstance().isTestMode() == false) goto L17;
        r1 = "https://test-cn-crosspro-event.tradplusad.com/ev";
        goto L18
    L17:
        r1 = "https://cn-crosspro-event.tradplusad.com/ev";
        goto L18
    }

    public String getCrossProHost() {
        if (this.isCnServer == true) goto L9;
        if (TPDataManager.getInstance().isTestMode() == false) goto L7;
        String r0 = "test-crosspro-api.tradplusad.com";
    L12:
        LogUtil.ownShow("url = " + r0);
        return r0;
    L7:
        r0 = "crosspro-api.tradplusad.com";
        goto L12
    L9:
        if (TPDataManager.getInstance().isTestMode() == false) goto L11;
        r0 = "test-cn-crosspro-api.tradplusad.com";
        goto L12
    L11:
        r0 = "cn-crosspro-api.tradplusad.com";
        goto L12
    }

    public String getCrossProURL() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getCpserver()) == true) goto L9;
        String r1 = this.tpOpenResponse.getCpserver();
    L18:
        LogUtil.ownShow("url = " + r1);
        return r1;
    L9:
        if (this.isCnServer == true) goto L15;
        if (TPDataManager.getInstance().isTestMode() == false) goto L13;
        r1 = "https://test-crosspro-api.tradplusad.com/api/v1_2/crosspro";
        goto L18
    L13:
        r1 = "https://crosspro-api.tradplusad.com/api/v1_2/crosspro";
        goto L18
    L15:
        if (TPDataManager.getInstance().isTestMode() == false) goto L17;
        r1 = "https://test-cn-crosspro-api.tradplusad.com/api/v1_2/crosspro";
        goto L18
    L17:
        r1 = "https://cn-crosspro-api.tradplusad.com/api/v1_2/crosspro";
        goto L18
    }

    public String getImpCallbackHost() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L10;
        if (TextUtils.isEmpty(r0.getImpcallback()) == true) goto L10;
        return this.tpOpenResponse.getImpcallback();
    L10:
        if (TPDataManager.getInstance().isTestMode() == false) goto L12;
        return "https://test-callback.tradplusad.com/imp";
    L12:
        return "https://callback.tradplusad.com/imp";
    }

    public String getOpenHost() {
        if (this.isCnServer == true) goto L9;
        if (TPDataManager.getInstance().isTestMode() == false) goto L7;
        String r0 = "test-api.tradplusad.com";
    L12:
        LogUtil.ownShow("url = " + r0);
        return r0;
    L7:
        r0 = "api.tradplusad.com";
        goto L12
    L9:
        if (TPDataManager.getInstance().isTestMode() == false) goto L11;
        r0 = "test-cn-api.tradplusad.com";
        goto L12
    L11:
        r0 = "cn-api.tradplusad.com";
        goto L12
    }

    public String getOpenUrl() {
        if (this.isCnServer == true) goto L9;
        if (TPDataManager.getInstance().isTestMode() == false) goto L7;
        String r0 = "https://test-api.tradplusad.com/api/v1_2/open";
    L12:
        LogUtil.ownShow("url = " + r0);
        return r0;
    L7:
        r0 = "https://api.tradplusad.com/api/v1_2/open";
        goto L12
    L9:
        if (TPDataManager.getInstance().isTestMode() == false) goto L11;
        r0 = "https://test-cn-api.tradplusad.com/api/v1_2/open";
        goto L12
    L11:
        r0 = "https://cn-api.tradplusad.com/api/v1_2/open";
        goto L12
    }

    public String getPrivacyHost() {
        if (TPDataManager.getInstance().isTestMode() == false) goto L5;
        return "https://test-api.tradplusad.com/api/env";
    L5:
        return "https://api.tradplusad.com/api/env";
    }

    public String getRewardCallbackHost() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L10;
        if (TextUtils.isEmpty(r0.getRewardcallback()) == true) goto L10;
        return this.tpOpenResponse.getRewardcallback();
    L10:
        if (TPDataManager.getInstance().isTestMode() == false) goto L12;
        return "https://test-callback.tradplusad.com/reward";
    L12:
        return "https://callback.tradplusad.com/reward";
    }

    public String getTPEventUrl() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getEv()) == true) goto L9;
        String r1 = this.tpOpenResponse.getEv();
    L18:
        LogUtil.ownShow("url = " + r1);
        return r1;
    L9:
        if (this.isCnServer == true) goto L15;
        if (TPDataManager.getInstance().isTestMode() == false) goto L13;
        r1 = "https://test-event.tradplusad.com/api/v1_2/ev";
        goto L18
    L13:
        r1 = "https://event.tradplusad.com/api/v1_2/ev";
        goto L18
    L15:
        if (TPDataManager.getInstance().isTestMode() == false) goto L17;
        r1 = "https://test-cn-event.tradplusad.com/api/v1_2/ev";
        goto L18
    L17:
        r1 = "https://cn-event.tradplusad.com/api/v1_2/ev";
        goto L18
    }

    public String getTPSimplifyEventUrl() {
        TPOpenResponse r0 = this.tpOpenResponse;
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getEv2()) == true) goto L9;
        String r1 = this.tpOpenResponse.getEv2();
    L18:
        LogUtil.ownShow("url = " + r1);
        return r1;
    L9:
        if (this.isCnServer == true) goto L15;
        if (TPDataManager.getInstance().isTestMode() == false) goto L13;
        r1 = "https://test-event.tradplusad.com/api/v2/ev";
        goto L18
    L13:
        r1 = "https://event.tradplusad.com/api/v2/ev";
        goto L18
    L15:
        if (TPDataManager.getInstance().isTestMode() == false) goto L17;
        r1 = "https://test-cn-event.tradplusad.com/api/v2/ev";
        goto L18
    L17:
        r1 = "https://cn-event.tradplusad.com/api/v2/ev";
        goto L18
    }

    public String getTTDPostUrl() {
        TPOpenResponse r0 = StoreManager.getLocalTPOpenResponse(true);
        if (r0 == null) goto L9;
        if (TextUtils.isEmpty(r0.getTtd_token()) == true) goto L9;
        return r0.getTtd_token();
    L9:
        if (TPDataManager.getInstance().isTestMode() == false) goto L11;
        return "https://test-adx.tradplusad.com/ttd/token";
    L11:
        return "https://adx.tradplusad.com/ttd/token";
    }

    public boolean isCnServer() {
        return this.isCnServer;
    }

    public void setCnServer(boolean r1) {
        this.isCnServer = r1;
    }

    public void setTPOpenResponse(TPOpenResponse r1) {
        this.tpOpenResponse = r1;
    }
}
