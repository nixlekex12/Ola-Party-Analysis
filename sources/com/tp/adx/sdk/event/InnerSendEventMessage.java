package com.tp.adx.sdk.event;

import android.content.Context;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class InnerSendEventMessage {
    private static InnerEventPushListener innerEventPushListener;
    private Context context;
    private long loadStartTime;
    private String pid;
    private String request;
    private TPPayloadInfo.Ext.Tp tp;
    private TPPayloadInfo tpPayloadInfo;

    public InnerSendEventMessage(Context r3, String r4, TPPayloadInfo r5) {
        this.loadStartTime = 0;
        if (r3 == null) goto L5;
        this.context = r3.getApplicationContext();
    L5:
        this.pid = r4;
        this.request = UUID.randomUUID().toString();
        this.tpPayloadInfo = r5;
        if (r5 != null) goto L8;
        return;
    L8:
        if (r5.getExt() == null) goto L12;
        this.tp = r5.getExt().getTp();
        return;
    }

    public InnerSendEventMessage(Context r3, String r4, String r5, TPPayloadInfo r6) {
        this.loadStartTime = 0;
        if (r3 == null) goto L5;
        this.context = r3.getApplicationContext();
    L5:
        this.pid = r4;
        this.request = r5;
        this.tpPayloadInfo = r6;
        if (r6 != null) goto L8;
        return;
    L8:
        if (r6.getExt() == null) goto L12;
        this.tp = r6.getExt().getTp();
        return;
    }

    public static void sendOpenAd(Context r8, String r9, String r10, int r11, TPPayloadInfo r12) {
        if (r8 != null) goto L4;
        return;
    L4:
        TPPayloadInfo.Ext.Tp r0 = null;
        if (r12 != null) goto L7;
    L9:
        InnerEventRequest r1 = new InnerEventRequest(r8, "6240", r9, r10, r0, r12);
        if (r11 < 0) goto L12;
        r1.setError_code(r11);
    L12:
        sendPushEventToListener(r1);
        return;
    L7:
        if (r12.getExt() == null) goto L9;
        r0 = r12.getExt().getTp();
        goto L9
    }

    private static void sendPushEventToListener(BaseInnerEventRequest r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        InnerEventPushListener r0 = innerEventPushListener;
        if (r0 != null) goto L12;
        return;
    L12:
        r0.onInnerEventPush((InnerEventRequest) r1);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        th.printStackTrace();
    }

    public static void setInnerEventPushListener(InnerEventPushListener r0) {
        innerEventPushListener = r0;
    }

    public String getPid() {
        return this.pid;
    }

    public String getRequestId() {
        return this.request;
    }

    public TPPayloadInfo getTpPayloadInfo() {
        return this.tpPayloadInfo;
    }

    public void sendAdNetworkIsReady(int r9, boolean r10) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "5900", this.request, this.pid, this.tp, this.tpPayloadInfo);
        if (r9 < 0) goto L8;
        r7.setError_code(r9);
    L8:
        r7.setIs_ad_ready(r10 ? 1 : 0);
        sendPushEventToListener(r7);
    }

    public void sendAutoJumpAction(String r9, int r10) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6300", this.request, this.pid, this.tp, this.tpPayloadInfo);
        r7.setEcpm(r9);
        r7.setIntercept_tag(r10);
        sendPushEventToListener(r7);
    }

    public void sendClickAdEnd(int r9) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6230", this.request, this.pid, this.tp, this.tpPayloadInfo);
        if (r9 < 0) goto L8;
        r7.setError_code(r9);
    L8:
        sendPushEventToListener(r7);
    }

    public void sendClickAdEnd(int r9, float r10, float r11, String r12, String r13) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6230", this.request, this.pid, this.tp, this.tpPayloadInfo);
        if (r9 < 0) goto L8;
        r7.setError_code(r9);
    L8:
        r7.setTouchx(r10);
        r7.setTouchy(r11);
        r7.setModid(r13);
        r7.setPageid(r12);
        sendPushEventToListener(r7);
    }

    public void sendClickAdStart() {
        sendClickAdStart(0.0f, 0.0f);
    }

    public void sendClickAdStart(float r9, float r10) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6200", this.request, this.pid, this.tp, this.tpPayloadInfo);
        r7.setTouchx(r9);
        r7.setTouchy(r10);
        sendPushEventToListener(r7);
    }

    public void sendClickAdStart(float r9, float r10, String r11, String r12) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6200", this.request, this.pid, this.tp, this.tpPayloadInfo);
        r7.setTouchx(r9);
        r7.setTouchy(r10);
        r7.setModid(r12);
        r7.setPageid(r11);
        sendPushEventToListener(r7);
    }

    public void sendCloseAd(float r9, float r10) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6400", this.request, this.pid, this.tp, this.tpPayloadInfo);
        r7.setTouchx(r9);
        r7.setTouchy(r10);
        sendPushEventToListener(r7);
    }

    public void sendDownloadAdEnd(String r9, int r10, long r11) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, r9, this.request, this.pid, this.tp, this.tpPayloadInfo);
        if (r10 < 0) goto L9;
        r7.setError_code(r10);
    L9:
        if (r11 < 0) goto L11;
        r7.setLoad_time(System.currentTimeMillis() - r11);
    L11:
        sendPushEventToListener(r7);
    }

    public void sendDownloadAdStart(String r9) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        sendPushEventToListener(new InnerEventRequest(r1, r9, this.request, this.pid, this.tp, this.tpPayloadInfo));
    }

    public void sendLoadAdNetworkEnd(int r9) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "5800", this.request, this.pid, this.tp, this.tpPayloadInfo);
        r7.setError_code(r9);
        r7.setLoad_time(System.currentTimeMillis() - this.loadStartTime);
        sendPushEventToListener(r7);
    }

    public void sendLoadAdNetworkStart() {
        if (this.context != null) goto L5;
        return;
    L5:
        this.loadStartTime = System.currentTimeMillis();
        sendPushEventToListener(new InnerEventRequest(this.context, "5700", this.request, this.pid, this.tp, this.tpPayloadInfo));
    }

    public void sendOpenAPIStart() {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        sendPushEventToListener(new BaseInnerEventRequest(r1, "5100", this.request, this.pid, null, this.tpPayloadInfo));
    }

    public void sendShowAdStart() {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        sendPushEventToListener(new InnerEventRequest(r1, "6000", this.request, this.pid, this.tp, this.tpPayloadInfo));
    }

    public void sendShowEndAd(int r9) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6100", this.request, this.pid, this.tp, this.tpPayloadInfo);
        if (r9 < 0) goto L8;
        r7.setError_code(r9);
    L8:
        sendPushEventToListener(r7);
    }

    public void sendThirdClickStart(String r9, int r10) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, r9, this.request, this.pid, this.tp, this.tpPayloadInfo);
        if (r10 < 0) goto L8;
        r7.setError_code(r10);
    L8:
        sendPushEventToListener(r7);
    }

    public void sendThirdShowStart(String r9, int r10) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, r9, this.request, this.pid, this.tp, this.tpPayloadInfo);
        if (r10 < 0) goto L8;
        r7.setError_code(r10);
    L8:
        sendPushEventToListener(r7);
    }

    public void sendUnClickable(float r9, float r10, String r11, String r12) {
        Context r1 = this.context;
        if (r1 != null) goto L5;
        return;
    L5:
        InnerEventRequest r7 = new InnerEventRequest(r1, "6255", this.request, this.pid, this.tp, this.tpPayloadInfo);
        r7.setTouchx(r9);
        r7.setTouchy(r10);
        r7.setModid(r12);
        r7.setPageid(r11);
        sendPushEventToListener(r7);
    }

    public void setTpPayloadInfo(TPPayloadInfo r1) {
        this.tpPayloadInfo = r1;
    }
}
