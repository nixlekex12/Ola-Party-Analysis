package com.huawei.hms.api;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.core.aidl.CodecLookup;
import com.huawei.hms.core.aidl.DataBuffer;
import com.huawei.hms.core.aidl.IAIDLCallback;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.MessageCodec;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class IPCCallback extends IAIDLCallback.Stub {
    private static final String TAG = "IPCCallback";
    private final DatagramTransport.a mCallback;
    private final Class<? extends IMessageEntity> mResponseClass;

    public IPCCallback(Class<? extends IMessageEntity> r1, DatagramTransport.a r2) {
        this.mResponseClass = r1;
        this.mCallback = r2;
    }

    @Override // com.huawei.hms.core.aidl.IAIDLCallback
    public void call(DataBuffer r4) throws RemoteException {
        if (r4 != null) goto L4;
    L16:
        HMSLog.e(TAG, "In call, URI cannot be empty.");
        throw new RemoteException();
    L4:
        if (TextUtils.isEmpty(r4.URI) == true) goto L16;
        MessageCodec r0 = CodecLookup.find(r4.getProtocol());
        IMessageEntity r1 = null;
        if (r4.getBodySize() <= 0) goto L11;
        r1 = newResponseInstance();
        if (r1 == null) goto L11;
        r0.decode(r4.getBody(), r1);
    L11:
        if (r4.header == null) goto L13;
        ResponseHeader r2 = new ResponseHeader();
        r0.decode(r4.header, r2);
        DatagramTransport.a r5 = this.mCallback;
        int r3 = r2.getStatusCode();
    L14:
        r5.a(r3, r1);
        return;
    L13:
        r5 = this.mCallback;
        r3 = 0;
        goto L14
    }

    protected IMessageEntity newResponseInstance() {
        Class<? extends IMessageEntity> r0 = this.mResponseClass;
        if (r0 == null) goto L14;
        return r0.newInstance();
    L8:
        e = move-exception;
        HMSLog.e(TAG, "In newResponseInstance, instancing exception." + e.getMessage());
        return null;
    L14:
        return null;
    }
}
