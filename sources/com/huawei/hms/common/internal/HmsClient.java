package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import com.huawei.hms.adapter.BaseAdapter;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.log.HMSLog;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HmsClient extends BaseHmsClient implements AnyClient {
    private static final String TAG = "HmsClient";

    private static class BaseAdapterCallBack implements BaseAdapter.BaseCallBack {
        private final AnyClient.CallBack callback;
        private final WeakReference<HmsClient> hmsClient;

        BaseAdapterCallBack(HmsClient r1, AnyClient.CallBack r2) {
            this.callback = r2;
            this.hmsClient = new WeakReference(r1);
        }

        private void doCallback(String r4, String r5) {
            ResponseHeader r0 = new ResponseHeader();
            if (r0.fromJson(r4) == false) goto L5;
            HMSLog.i(HmsClient.TAG, "receive msg " + r0);
            updateSessionId(r0.getSessionId());
            this.callback.onCallback(r0, r5);
            return;
        L5:
            this.callback.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
        }

        private void doCallback(String r3, String r4, Parcelable r5) {
            ResponseHeader r0 = new ResponseHeader();
            if (r0.fromJson(r3) == false) goto L5;
            r0.setParcelable(r5);
            HMSLog.i(HmsClient.TAG, "receive msg " + r0);
            updateSessionId(r0.getSessionId());
            this.callback.onCallback(r0, r4);
            return;
        L5:
            this.callback.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
        }

        private void updateSessionId(String r2) {
            HmsClient r0 = this.hmsClient.get();
            if (r0 == null) goto L6;
            r0.updateSessionId(r2);
            return;
        }

        @Override // com.huawei.hms.adapter.BaseAdapter.BaseCallBack
        public void onComplete(String r1, String r2, Parcelable r3) {
            if (r3 != null) goto L4;
            doCallback(r1, r2);
            return;
        L4:
            doCallback(r1, r2, r3);
        }

        @Override // com.huawei.hms.adapter.BaseAdapter.BaseCallBack
        public void onError(String r5) {
            ResponseWrap r0 = new ResponseWrap(new ResponseHeader());
            if (r0.fromJson(r5) == false) goto L5;
            HMSLog.i(HmsClient.TAG, "receive msg " + r0);
            ResponseHeader r6 = r0.getResponseHeader();
            updateSessionId(r6.getSessionId());
            this.callback.onCallback(r6, r0.getBody());
            return;
        L5:
            this.callback.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "response header json error"), new JSONObject().toString());
        }
    }

    public HmsClient(Context r1, ClientSettings r2, BaseHmsClient.OnConnectionFailedListener r3, BaseHmsClient.ConnectionCallbacks r4) {
        super(r1, r2, r3, r4);
    }

    @Override // com.huawei.hms.common.internal.AnyClient
    public void post(IMessageEntity r6, String r7, AnyClient.CallBack r8) {
        if (r8 != null) goto L6;
        HMSLog.e(TAG, "callback is invalid, discard.");
        return;
    L6:
        boolean r2 = true;
        if ((r6 instanceof RequestHeader) == false) goto L29;
        if (r7 == null) goto L29;
        if (isConnected() == true) goto L17;
        HMSLog.i(TAG, "No connection now, the connection status:" + getConnectionStatus());
        if (getConnectionStatus() == 6) goto L16;
        HMSLog.e(TAG, "post failed for not connected.");
        r8.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.INTERNAL_ERROR, "Not Connected"), new JSONObject().toString());
        return;
    L16:
        HMSLog.i(TAG, "in timeout-disconnect status, need to bind again.");
        bindCoreService();
    L17:
        RequestHeader r9 = (RequestHeader) r6;
        HMSLog.i(TAG, "post msg " + r9);
        Activity r1 = getClientSettings().getCpActivity();
        if (r1 == null) goto L21;
        r2 = false;
    L21:
        if (r2 == false) goto L24;
        HMSLog.i(TAG, "Activity is null for " + getClientSettings().getAppID());
    L24:
        if (r2 == false) goto L26;
        BaseAdapter r0 = new BaseAdapter(this);
    L27:
        r0.baseRequest(r9.toJson(), r7, r9.getParcelable(), new BaseAdapterCallBack(this, r8));
        return;
    L26:
        r0 = new BaseAdapter(this, r1);
    L29:
        HMSLog.e(TAG, "arguments is invalid.");
        r8.onCallback(new ResponseHeader(1, CommonCode.ErrorCode.ARGUMENTS_INVALID, "Args is invalid"), new JSONObject().toString());
    }

    public void updateSessionId(String r2) {
        if (TextUtils.isEmpty(this.sessionId) == false) goto L6;
        this.sessionId = r2;
        return;
    }
}
