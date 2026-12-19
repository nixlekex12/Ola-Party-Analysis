package com.huawei.hms.support.api.core;

import android.text.TextUtils;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.PendingResultImpl;
import com.huawei.hms.support.api.ResolvePendingResult;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.InnerPendingResult;
import com.huawei.hms.support.api.client.PendingResult;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.core.CheckConnectInfo;
import com.huawei.hms.support.api.entity.core.CheckConnectResp;
import com.huawei.hms.support.api.entity.core.ConnectInfo;
import com.huawei.hms.support.api.entity.core.ConnectResp;
import com.huawei.hms.support.api.entity.core.CoreNaming;
import com.huawei.hms.support.api.entity.core.DisconnectInfo;
import com.huawei.hms.support.api.entity.core.DisconnectResp;
import com.huawei.hms.support.api.entity.core.JosGetNoticeReq;
import com.huawei.hms.support.api.entity.core.JosGetNoticeResp;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public final class ConnectService {

    static class a extends PendingResultImpl<ResolveResult<ConnectResp>, ConnectResp> {
        a(ApiClient r1, String r2, IMessageEntity r3) {
            super(r1, r2, r3);
        }

        public ResolveResult<ConnectResp> a(ConnectResp r3) {
            ResolveResult<ConnectResp> r0 = new ResolveResult(r3);
            r0.setStatus(Status.SUCCESS);
            HMSLog.d("connectservice", "connect - onComplete: success");
            return r0;
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        protected boolean checkApiClient(ApiClient r1) {
            if (r1 == null) goto L4;
            return true;
        L4:
            return false;
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity r1) {
            return a((ConnectResp) r1);
        }
    }

    static class b extends PendingResultImpl<ResolveResult<ConnectResp>, ConnectResp> {
        b(ApiClient r1, String r2, IMessageEntity r3) {
            super(r1, r2, r3);
        }

        public ResolveResult<ConnectResp> a(ConnectResp r3) {
            ResolveResult<ConnectResp> r0 = new ResolveResult(r3);
            r0.setStatus(Status.SUCCESS);
            HMSLog.d("connectservice", "forceConnect - onComplete: success");
            return r0;
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        protected boolean checkApiClient(ApiClient r1) {
            if (r1 == null) goto L4;
            return true;
        L4:
            return false;
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity r1) {
            return a((ConnectResp) r1);
        }
    }

    static class c extends PendingResultImpl<ResolveResult<JosGetNoticeResp>, JosGetNoticeResp> {
        c(ApiClient r1, String r2, IMessageEntity r3) {
            super(r1, r2, r3);
        }

        public ResolveResult<JosGetNoticeResp> a(JosGetNoticeResp r4) {
            if (r4 != null) goto L6;
            HMSLog.e("connectservice", "JosNoticeResp is null");
            return null;
        L6:
            HMSLog.i("connectservice", "josNoticeResp status code :" + r4.getStatusCode());
            ResolveResult<JosGetNoticeResp> r0 = new ResolveResult(r4);
            r0.setStatus(Status.SUCCESS);
            return r0;
        }

        @Override // com.huawei.hms.support.api.PendingResultImpl
        public /* bridge */ /* synthetic */ Result onComplete(IMessageEntity r1) {
            return a((JosGetNoticeResp) r1);
        }
    }

    private ConnectService() {
    }

    public static InnerPendingResult<ResolveResult<CheckConnectResp>> checkconnect(ApiClient r2, CheckConnectInfo r3) {
        return ResolvePendingResult.build(r2, CoreNaming.CHECKCONNECT, r3, CheckConnectResp.class);
    }

    public static PendingResult<ResolveResult<ConnectResp>> connect(ApiClient r2, ConnectInfo r3) {
        return new a(r2, CoreNaming.CONNECT, r3);
    }

    public static ResolvePendingResult<DisconnectResp> disconnect(ApiClient r2, DisconnectInfo r3) {
        return ResolvePendingResult.build(r2, CoreNaming.DISCONNECT, r3, DisconnectResp.class);
    }

    public static PendingResult<ResolveResult<ConnectResp>> forceConnect(ApiClient r2, ConnectInfo r3) {
        return new b(r2, CoreNaming.FORECONNECT, r3);
    }

    public static PendingResult<ResolveResult<JosGetNoticeResp>> getNotice(ApiClient r1, int r2, String r3) {
        JosGetNoticeReq r0 = new JosGetNoticeReq();
        r0.setNoticeType(r2);
        r0.setHmsSdkVersionName(r3);
        if (TextUtils.isEmpty(r1.getCpID()) == true) goto L6;
        r0.setCpID(r1.getCpID());
    L6:
        return new c(r1, CoreNaming.GETNOTICE, r0);
    }
}
