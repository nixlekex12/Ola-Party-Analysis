package com.tradplus.ads.pushcenter.event;

import android.content.Context;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.pushcenter.event.request.EventApkConfirmRequest;
import com.tradplus.ads.pushcenter.event.request.EventClickRequest;
import com.tradplus.ads.pushcenter.event.request.EventLoadStartRequest;
import com.tradplus.ads.pushcenter.event.request.EventShowEndRequest;
import com.tradplus.ads.pushcenter.event.request.EventStartRequest;
import com.tradplus.ads.pushcenter.event.request.EventVideoCloseRequest;
import com.tradplus.ads.pushcenter.event.request.EventVideoStartRequest;
import com.tradplus.ads.pushcenter.event.utils.CPIds;
import com.tradplus.ads.pushcenter.event.utils.EventPushMessageUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EventSendMessageUtil {
    private static EventSendMessageUtil instance;

    public EventSendMessageUtil() {
    }

    public static EventSendMessageUtil getInstance() {
        if (instance != null) goto L6;
        instance = new EventSendMessageUtil();
    L6:
        return instance;
    }

    public void pushTrackToServer(Context r2, List<String> r3, EventShowEndRequest r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r3 == null) goto L9;
        Iterator<String> r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        String r6 = r5.next();
        r4.setUrl(r6);
        TPPushCenter.getInstance().pushTrackEvent(r6, r4);
        goto L7
    L11:
        return;
    }

    public void sendAdVideoClose(Context r3, String r4, String r5, String r6, String r7) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventVideoCloseRequest r0 = new EventVideoCloseRequest(r3, EventPushMessageUtils.EventPushStats.EV_VIDEO_CLOSE.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setIs_play_finish(r6);
        r0.setAsu_id(r7);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendAdVideoProgress25(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventVideoStartRequest r0 = new EventVideoStartRequest(r3, EventPushMessageUtils.EventPushStats.EV_VIDEO_PROGRESS25.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendAdVideoProgress50(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventVideoStartRequest r0 = new EventVideoStartRequest(r3, EventPushMessageUtils.EventPushStats.EV_VIDEO_PROGRESS50.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendAdVideoProgress75(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventVideoStartRequest r0 = new EventVideoStartRequest(r3, EventPushMessageUtils.EventPushStats.EV_VIDEO_PROGRESS75.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendAdVideoReward(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventVideoCloseRequest r0 = new EventVideoCloseRequest(r3, EventPushMessageUtils.EventPushStats.EV_VIDEO_REWARD.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        r0.setErrorCode("1");
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendAdVideoStart(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventVideoStartRequest r0 = new EventVideoStartRequest(r3, EventPushMessageUtils.EventPushStats.EV_VIDEO_START.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendClickAd(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventClickRequest r0 = new EventClickRequest(r3, EventPushMessageUtils.EventPushStats.EV_CLICK.getValue());
        CPIds r7 = TPDataManager.getInstance().getIds(r6);
        if (r7 == null) goto L7;
        r7.resetClickId();
    L7:
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendClickAdEnd(Context r3, String r4, String r5, String r6, String r7) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventClickRequest r0 = new EventClickRequest(r3, EventPushMessageUtils.EventPushStats.EV_CLICK_END.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setErrorCode(r6);
        r0.setAsu_id(r7);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendDeepLinkAd(Context r3, String r4, String r5, String r6, String r7) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventClickRequest r0 = new EventClickRequest(r3, EventPushMessageUtils.EventPushStats.EV_DEEPLINK_END.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setErrorCode(r6);
        r0.setAsu_id(r7);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendDownloadAdStart(Context r2, String r3, String r4, String r5, String r6, boolean r7) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (r7 == false) goto L7;
        EventPushMessageUtils.EventPushStats r8 = EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_VIDEO_START;
    L8:
        EventLoadStartRequest r0 = new EventLoadStartRequest(r2, r8.getValue());
        r0.setCampaign_id(r3);
        r0.setAsu_id(r5);
        r0.setAd_id(r4);
        r0.setUrl(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
        return;
    L7:
        r8 = EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_ENDCARD_START;
        goto L8
    }

    public void sendDownloadApkConfirm(Context r3, String r4, String r5, String r6, String r7) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventApkConfirmRequest r0 = new EventApkConfirmRequest(r3, EventPushMessageUtils.EventPushStats.EV_APK_DOWNLOAD_CONFIRM.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setIsConfirm(r6);
        r0.setAsu_id(r7);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendDownloadApkEnd(Context r3, String r4, String r5, String r6, String r7, String r8) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventShowEndRequest r0 = new EventShowEndRequest(r3, EventPushMessageUtils.EventPushStats.EV_APK_DOWNLOAD_END.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setError_code(r6);
        r0.setAsu_id(r7);
        r0.setLoad_time(r8);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendDownloadApkStart(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventShowEndRequest r0 = new EventShowEndRequest(r3, EventPushMessageUtils.EventPushStats.EV_APK_DOWNLOAD_START.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendDownloadNetworkStart(Context r3, String r4, String r5, String r6, String r7) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventLoadStartRequest r0 = new EventLoadStartRequest(r3, EventPushMessageUtils.EventPushStats.EV_NETWORK_AD_END.getValue());
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        r0.setAd_id(r5);
        r0.setUrl(r7);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendLoadAdNetworkStart(Context r3, String r4, String r5) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventStartRequest r0 = new EventStartRequest(r3, EventPushMessageUtils.EventPushStats.EV_LOAD_AD_START.getValue());
        r0.setCampaign_id(r4);
        r0.setAsu_id(r5);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendOpenAPIStart(Context r9, String r10, String r11, String r12) {
        if (r9 != null) goto L4;
        return;
    L4:
        TPPushCenter.getInstance().saveCrossEvent(new EventBaseRequest(r9, EventPushMessageUtils.EventPushStats.EV_INIT_CROSSPRO.getValue(), r10, r11, r12));
    }

    public void sendRetryTrack(Context r3, String r4, String r5, String r6, String r7, String r8) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventShowEndRequest r0 = new EventShowEndRequest(r3, EventPushMessageUtils.EventPushStats.EV_RETRY.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setAsu_id(r6);
        r0.setUrl(r7);
        r0.setImpression_id(r8);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendShowAdStart(Context r3, String r4, String r5, String r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventStartRequest r0 = new EventStartRequest(r3, EventPushMessageUtils.EventPushStats.EV_SHOW_START.getValue());
        r0.setCampaign_id(r4);
        r0.setAd_id(r5);
        r0.setAsu_id(r6);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendShowEndAd(Context r3, String r4, String r5, String r6, String r7) {
        if (r3 != null) goto L4;
        return;
    L4:
        EventShowEndRequest r0 = new EventShowEndRequest(r3, EventPushMessageUtils.EventPushStats.EV_SHOW_END.getValue());
        r0.setAd_id(r5);
        r0.setCampaign_id(r4);
        r0.setError_code(r6);
        r0.setAsu_id(r7);
        TPPushCenter.getInstance().saveCrossEvent(r0);
    }

    public void sendThirdCheckStart(Context r2, String r3, String r4, String r5, boolean r6, String r7) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (r6 == false) goto L7;
        EventPushMessageUtils.EventPushStats r8 = EventPushMessageUtils.EventPushStats.EV_CLICK_CHECK_START;
    L8:
        EventShowEndRequest r0 = new EventShowEndRequest(r2, r8.getValue());
        r0.setAd_id(r4);
        r0.setCampaign_id(r3);
        r0.setAsu_id(r5);
        r0.setUrl(r7);
        TPPushCenter.getInstance().saveCrossEvent(r0);
        return;
    L7:
        r8 = EventPushMessageUtils.EventPushStats.EV_SHOW_CHECK_START;
        goto L8
    }
}
