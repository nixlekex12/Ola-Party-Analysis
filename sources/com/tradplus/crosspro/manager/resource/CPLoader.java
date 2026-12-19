package com.tradplus.crosspro.manager.resource;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.EventBaseRequest;
import com.tradplus.ads.pushcenter.event.EventSendMessageUtil;
import com.tradplus.ads.pushcenter.event.request.EventLoadEndRequest;
import com.tradplus.ads.pushcenter.event.utils.EventPushMessageUtils;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.crosspro.network.base.CPError;
import com.tradplus.crosspro.network.base.CPErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class CPLoader implements CPUrlLoadManager.CPResourceLoadResult {
    private String adSourceId;
    private String adid;
    private EventLoadEndRequest eventLoadEndRequest;
    private List<EventLoadEndRequest> loadEndRequestList;
    private int mCPTimeout;
    private Context mContext;
    private AtomicBoolean mHasCallback;
    private CPLoaderListener mListener;
    private Handler mMainHandler;
    private String mPlacementId;
    private List<String> mUrlList;

    public interface CPLoaderListener {
        void onFailed(CPError r1);

        void onSuccess();
    }

    class a implements Runnable {
        final /* synthetic */ CPLoader a;

        a(CPLoader r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CPLoader.access$000(this.a).get() == true) goto L11;
            int r0 = 0;
        L6:
            if (r0 >= CPLoader.access$100(this.a).size()) goto L8;
            ((EventLoadEndRequest) CPLoader.access$100(this.a).get(r0)).setError_code("3");
            long r1 = RequestUtils.getInstance().countRuntime(((EventLoadEndRequest) CPLoader.access$100(this.a).get(r0)).getCreateTime());
            ((EventLoadEndRequest) CPLoader.access$100(this.a).get(r0)).setLoad_time(r1 + "");
            TPPushCenter.getInstance().saveCrossEvent((EventBaseRequest) CPLoader.access$100(this.a).get(r0));
            r0 = r0 + 1;
            goto L6
        L8:
            CPLoader.access$200(this.a, CPErrorCode.get("201", "Load timeout!"));
            return;
        }
    }

    public CPLoader(String r3, int r4, String r5) {
        this.mHasCallback = new AtomicBoolean(false);
        this.mPlacementId = r3;
        this.mCPTimeout = r4;
        this.adSourceId = r5;
    }

    static /* synthetic */ AtomicBoolean access$000(CPLoader r0) {
        return r0.mHasCallback;
    }

    static /* synthetic */ List access$100(CPLoader r0) {
        return r0.loadEndRequestList;
    }

    static /* synthetic */ void access$200(CPLoader r0, CPError r1) {
        r0.notifyFailed(r1);
    }

    private void notifyFailed(CPError r5) {
        this.mHasCallback.set(true);
        if (this.mListener == null) goto L9;
        LogUtil.ownShow("cp load failed, adid -> " + this.adid);
        this.eventLoadEndRequest.setCampaign_id(this.mPlacementId);
        this.eventLoadEndRequest.setAd_id(this.adid);
        this.eventLoadEndRequest.setAsu_id(this.adSourceId);
        if (r5.getCode().equals("201") == false) goto L7;
        EventLoadEndRequest r0 = this.eventLoadEndRequest;
        String r1 = "3";
    L8:
        r0.setError_code(r1);
        long r2 = RequestUtils.getInstance().countRuntime(this.eventLoadEndRequest.getCreateTime());
        this.eventLoadEndRequest.setLoad_time(r2 + "");
        TPPushCenter.getInstance().saveCrossEvent(this.eventLoadEndRequest);
        this.mListener.onFailed(r5);
        goto L9
    L7:
        r0 = this.eventLoadEndRequest;
        r1 = "2";
    L9:
        release();
    }

    private void notifySuccess() {
        this.mHasCallback.set(true);
        if (this.mListener == null) goto L5;
        LogUtil.ownShow("cp load success, adid -> " + this.adid);
        this.eventLoadEndRequest.setCampaign_id(this.mPlacementId);
        this.eventLoadEndRequest.setAd_id(this.adid);
        this.eventLoadEndRequest.setError_code("1");
        this.eventLoadEndRequest.setAsu_id(this.adSourceId);
        long r0 = RequestUtils.getInstance().countRuntime(this.eventLoadEndRequest.getCreateTime());
        this.eventLoadEndRequest.setLoad_time(r0 + "");
        TPPushCenter.getInstance().saveCrossEvent(this.eventLoadEndRequest);
        this.mListener.onSuccess();
    L5:
        release();
    }

    private void processEndEvent(String r6, String r7) {
        int r0 = 0;
    L4:
        if (r0 >= this.loadEndRequestList.size()) goto L9;
        if (TextUtils.equals(r6, this.loadEndRequestList.get(r0).getUrl()) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        this.loadEndRequestList.get(r0).setError_code(r7);
        long r8 = RequestUtils.getInstance().countRuntime(this.loadEndRequestList.get(r0).getCreateTime());
        this.loadEndRequestList.get(r0).setLoad_time(r8 + "");
        TPPushCenter.getInstance().saveCrossEvent(this.loadEndRequestList.get(r0));
    L10:
        if (r0 == (-1)) goto L15;
        this.loadEndRequestList.remove(r0);
        return;
    L15:
        return;
    L9:
        r0 = -1;
        goto L10
    }

    private void processLoadStartUrlStatus(EventLoadEndRequest r3, String r4) {
        r3.setError_code(r4);
        r3.setLoad_time(RequestUtils.getInstance().countRuntime(r3.getCreateTime()) + "");
        TPPushCenter.getInstance().saveCrossEvent(r3);
    }

    private void release() {
        CPUrlLoadManager.getInstance().unRegister(this);
        Handler r0 = this.mMainHandler;
        if (r0 == null) goto L6;
        r0.removeCallbacksAndMessages(null);
        this.mMainHandler = null;
        return;
    }

    private void startLoadTimer() {
        if (this.mMainHandler != null) goto L6;
        Handler r0 = new Handler(Looper.getMainLooper());
        this.mMainHandler = r0;
        r0.postDelayed(new a(this), this.mCPTimeout);
        return;
    }

    public void load(Context r18, CPAdResponse r19, CPLoaderListener r20) {
        this.adid = r19.getAd_id();
        this.mListener = r20;
        this.mContext = r18;
        ArrayList r3 = new ArrayList();
        this.loadEndRequestList = r3;
        r3.clear();
        this.eventLoadEndRequest = new EventLoadEndRequest(r18, EventPushMessageUtils.EventPushStats.EV_LOAD_AD_END.getValue());
        List<String> r4 = r19.getUrlList();
        int r5 = r4.size();
        if (r5 != 0) goto L6;
        notifySuccess();
        return;
    L6:
        this.mUrlList = new ArrayList(r5);
        int r6 = 0;
    L7:
        EventLoadEndRequest r7 = null;
        if (r6 >= r5) goto L29;
        String r9 = r4.get(r6);
        if (CPResourceStatus.isExist(r9) == true) goto L12;
        this.mUrlList.add(r9);
    L28:
        r6 = r6 + 1;
        goto L7
    L12:
        EventSendMessageUtil r10 = EventSendMessageUtil.getInstance();
        Context r11 = this.mContext;
        String r12 = this.mPlacementId;
        String r13 = this.adid;
        String r14 = this.adSourceId;
        if (r19.isEndCardUrl(r9) == false) goto L15;
    L17:
        boolean r16 = false;
    L18:
        r10.sendDownloadAdStart(r11, r12, r13, r14, r9, r16);
        if (r19.isEndCardUrl(r9) == false) goto L22;
        r7 = new EventLoadEndRequest(r18, EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_ENDCARD_END.getValue());
    L27:
        r7.setCampaign_id(this.mPlacementId);
        r7.setAd_id(this.adid);
        r7.setAsu_id(this.adSourceId);
        r7.setUrl(r9);
        r7.setError_code("2001");
        r7.setLoad_time(RequestUtils.getInstance().countRuntime(r7.getCreateTime()) + "");
        TPPushCenter.getInstance().saveCrossEvent(r7);
        goto L28
    L22:
        if (r19.isVideoUrl(r9) == false) goto L25;
        r7 = new EventLoadEndRequest(r18, EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_VIDEO_END.getValue());
        goto L27
    L25:
        if (r19.isIconUrl(r9) == false) goto L27;
        r7 = new EventLoadEndRequest(r18, EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_ENDCARD_END.getValue());
        goto L27
    L15:
        if (r19.isIconUrl(r9) == true) goto L17;
        r16 = true;
        goto L18
    L29:
        int r8 = this.mUrlList.size();
        if (r8 != 0) goto L33;
        LogUtil.ownShow("cp(" + this.adid + "), all files have already exist");
        notifySuccess();
        return;
    L33:
        CPUrlLoadManager.getInstance().register(this);
        startLoadTimer();
        monitor-enter(this);
        int r15 = 0;
    L36:
        if (r15 >= r8) goto L68;
        String r17 = this.mUrlList.get(r15);     // Catch: Throwable -> L70
        EventSendMessageUtil r21 = EventSendMessageUtil.getInstance();     // Catch: Throwable -> L70
        Context r110 = this.mContext;     // Catch: Throwable -> L70
        String r111 = this.mPlacementId;     // Catch: Throwable -> L70
        String r112 = this.adid;     // Catch: Throwable -> L70
        String r113 = this.adSourceId;     // Catch: Throwable -> L70
        if (r19.isEndCardUrl(r17) == false) goto L40;
    L42:
        boolean r114 = false;
    L43:
        r21.sendDownloadAdStart(r110, r111, r112, r113, r17, r114);     // Catch: Throwable -> L70
        if (r19.isEndCardUrl(r17) == false) goto L47;
        EventLoadEndRequest r22 = new EventLoadEndRequest(r18, EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_ENDCARD_END.getValue());     // Catch: Throwable -> L70
    L53:
        r22.setCampaign_id(this.mPlacementId);     // Catch: Throwable -> L70
        r22.setAd_id(this.adid);     // Catch: Throwable -> L70
        r22.setAsu_id(this.adSourceId);     // Catch: Throwable -> L70
        r22.setUrl(r17);     // Catch: Throwable -> L70
        if (DeviceUtils.isNetworkAvailable(r18) == true) goto L58;
        String r23 = "7";
    L56:
        processLoadStartUrlStatus(r22, r23);     // Catch: Throwable -> L70
    L67:
        r15 = r15 + 1;     // Catch: Throwable -> L70
        goto L36
    L58:
        if (TextUtils.isEmpty(r17) == false) goto L61;
        r23 = "2";
        goto L56
    L61:
        if (CPResourceStatus.isLoading(r17) == false) goto L64;
        LogUtil.ownShow("file is loading -> " + r17);     // Catch: Throwable -> L70
        r23 = "2101";
        goto L56
    L64:
        if (CPResourceStatus.isExist(r17) == false) goto L66;
        LogUtil.ownShow("file exist -> " + r17);     // Catch: Throwable -> L70
        CPResourceStatus.setState(r17, 0);     // Catch: Throwable -> L70
        CPUrlLoadManager.getInstance().notifyDownloadSuccess(r17);     // Catch: Throwable -> L70
        r23 = "2002";
        goto L56
    L66:
        CPResourceStatus.setState(r17, 1);     // Catch: Throwable -> L70
        LogUtil.ownShow("file not exist -> " + r17);     // Catch: Throwable -> L70
        CPUrlLoader r115 = new CPUrlLoader(this.mPlacementId, r17);     // Catch: Throwable -> L70
        this.loadEndRequestList.add(r22);     // Catch: Throwable -> L70
        r115.start();     // Catch: Throwable -> L70
        goto L67
    L47:
        if (r19.isVideoUrl(r17) == false) goto L50;
        r22 = new EventLoadEndRequest(r18, EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_VIDEO_END.getValue());     // Catch: Throwable -> L70
        goto L53
    L50:
        if (r19.isIconUrl(r17) == false) goto L52;
        r22 = new EventLoadEndRequest(r18, EventPushMessageUtils.EventPushStats.EV_DOWNLOAD_ENDCARD_END.getValue());     // Catch: Throwable -> L70
        goto L53
    L52:
        r22 = null;
        goto L53
    L40:
        if (r19.isIconUrl(r17) == true) goto L42;
        r114 = true;
    L70:
        th = move-exception;
        throw th;
    L68:
        monitor-exit(this);     // Catch: Throwable -> L70
    }

    @Override // com.tradplus.crosspro.manager.resource.CPUrlLoadManager.CPResourceLoadResult
    public void onResourceLoadFailed(String r2, CPError r3) {
        CPResourceStatus.setState(r2, 0);
        processEndEvent(r2, "2");
        notifyFailed(r3);
    }

    @Override // com.tradplus.crosspro.manager.resource.CPUrlLoadManager.CPResourceLoadResult
    public void onResourceLoadSuccess(String r2) {
        monitor-enter(this);
        CPResourceStatus.setState(r2, 0);     // Catch: Throwable -> L13
        processEndEvent(r2, "1");     // Catch: Throwable -> L13
        List<String> r0 = this.mUrlList;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        r0.remove(r2);     // Catch: Throwable -> L13
        LogUtil.ownShow("mUrlList.size() = " + this.mUrlList.size());     // Catch: Throwable -> L13
        if (this.mUrlList.size() != 0) goto L11;
        if (this.mHasCallback.get() == true) goto L11;
        notifySuccess();     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }
}
