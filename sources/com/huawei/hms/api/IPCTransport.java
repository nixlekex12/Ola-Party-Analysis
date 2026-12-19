package com.huawei.hms.api;

import android.os.Bundle;
import com.huawei.hms.core.aidl.CodecLookup;
import com.huawei.hms.core.aidl.DataBuffer;
import com.huawei.hms.core.aidl.IAIDLCallback;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.MessageCodec;
import com.huawei.hms.core.aidl.RequestHeader;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.client.InnerApiClient;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class IPCTransport implements DatagramTransport {
    private static final String TAG = "IPCTransport";
    private int apiLevel;
    private final IMessageEntity mEntity;
    private final Class<? extends IMessageEntity> mResponseClass;
    private final String mURI;

    public IPCTransport(String r1, IMessageEntity r2, Class<? extends IMessageEntity> r3) {
        this.mURI = r1;
        this.mEntity = r2;
        this.mResponseClass = r3;
    }

    public IPCTransport(String r1, IMessageEntity r2, Class<? extends IMessageEntity> r3, int r4) {
        this.mURI = r1;
        this.mEntity = r2;
        this.mResponseClass = r3;
        this.apiLevel = r4;
    }

    private int syncCall(ApiClient r9, IAIDLCallback r10) {
        if ((r9 instanceof InnerApiClient) == false) goto L16;
        DataBuffer r0 = new DataBuffer(this.mURI, ProtocolNegotiate.getInstance().getVersion());
        MessageCodec r5 = CodecLookup.find(r0.getProtocol());
        r0.addBody(r5.encode(this.mEntity, new Bundle()));
        RequestHeader r6 = new RequestHeader();
        r6.setAppID(r9.getAppID());
        r6.setPackageName(r9.getPackageName());
        r6.setSdkVersion(60500300);
        r6.setApiNameList(((AidlApiClient) r9).getApiNameList());
        r6.setSessionId(r9.getSessionId());
        r6.setApiLevel(this.apiLevel);
        r0.header = r5.encode(r6, new Bundle());
        AidlApiClient r11 = (AidlApiClient) r9;     // Catch: Exception -> L11
        if (r11.getService() != null) goto L9;
        HMSLog.e(TAG, "HuaweiApiClient is not binded to service yet.");     // Catch: Exception -> L11
        return CommonCode.ErrorCode.INTERNAL_ERROR;
    L9:
        r11.getService().asyncCall(r0, r10);     // Catch: Exception -> L11
        return 0;
    L11:
        e = e;
        StringBuilder r12 = new StringBuilder();
    L13:
        r12.append("sync call ex:");
        r12.append(e);
        HMSLog.e(TAG, r12.toString());
        return CommonCode.ErrorCode.INTERNAL_ERROR;
    L16:
        if ((r9 instanceof AidlApiClient) == false) goto L22;
        AidlApiClient r13 = (AidlApiClient) r9;
        int r1 = ProtocolNegotiate.getInstance().getVersion();
        DataBuffer r7 = new DataBuffer(this.mURI, r1);
        r7.addBody(CodecLookup.find(r7.getProtocol()).encode(this.mEntity, new Bundle()));
        r13.getService().asyncCall(r7, r10);     // Catch: Exception -> L20
        return 0;
    L20:
        e = e;
        r12 = new StringBuilder();
        goto L13
    L22:
        return CommonCode.ErrorCode.INTERNAL_ERROR;
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void post(ApiClient r1, DatagramTransport.a r2) {
        send(r1, r2);
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void send(ApiClient r3, DatagramTransport.a r4) {
        int r5 = syncCall(r3, new IPCCallback(this.mResponseClass, r4));
        if (r5 == 0) goto L6;
        r4.a(r5, null);
        return;
    }
}
