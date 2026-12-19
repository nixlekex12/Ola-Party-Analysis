package com.tencent.tcr.sdk.plugin.impl;

import androidx.annotation.NonNull;
import com.tencent.tcr.sdk.api.CustomDataChannel;
import com.tencent.tcr.sdk.plugin.bean.UdpTrans;
import java.nio.ByteBuffer;
import org.twebrtc.DataChannel;

/* JADX INFO: loaded from: classes4.dex */
public class b implements CustomDataChannel, DataChannel.Observer {
    public final int a;

    @NonNull
    public final String b;

    @NonNull
    public final CustomDataChannel.Observer c;

    @NonNull
    public final c d;

    @NonNull
    public DataChannel.State e;

    public b(int r3, @NonNull CustomDataChannel.Observer r4, @NonNull c r5) {
        this.e = DataChannel.State.CONNECTING;
        this.a = r3;
        this.b = "custom_trans_" + r3;
        this.c = r4;
        this.d = r5;
    }

    @Override // com.tencent.tcr.sdk.api.CustomDataChannel
    public void close() {
        com.tencent.component.utils.d.g("CustomDataChannelImpl", "close() mPort=" + this.a);
        com.tencent.tcr.sdk.plugin.webrtc.l r0 = this.d.c;
        String r1 = this.b;
        r0.getClass();
        com.tencent.tcr.sdk.plugin.webrtc.l.v.execute(new com.tencent.tcr.sdk.plugin.webrtc.n(r0, r1));
    }

    @Override // org.twebrtc.DataChannel.Observer
    public void onBufferedAmountChange(long r3) {
        com.tencent.component.utils.d.k("CustomDataChannelImpl", "onBufferedAmountChange() l=" + r3);
    }

    @Override // org.twebrtc.DataChannel.Observer
    public void onMessage(DataChannel.Buffer r3) {
        com.tencent.component.utils.d.a("CustomDataChannelImpl", "onMessage() mPort=" + this.a);
        this.c.onMessage(this.a, r3.data);
    }

    @Override // org.twebrtc.DataChannel.Observer
    public void onStateChange() {
        this.e = this.d.c.a(this.b);
        com.tencent.component.utils.d.g("CustomDataChannelImpl", "onStateChange() mLabel=" + this.b + " mState=" + this.e);
        DataChannel.State r0 = this.e;
        if (r0 != DataChannel.State.OPEN) goto L12;
        com.tencent.component.utils.d.g("CustomDataChannelImpl", "requestWebRTCToCloudAppConnection() mPort=" + this.a);
        a r1 = new a(this);
        c r2 = this.d;
        if (r2.f == true) goto L7;
        r2.a(new UdpTrans(this.a, this.b), r1);
        return;
    L7:
        byte[] r3 = this.b.getBytes(com.tencent.tcr.sdk.plugin.utils.f.a);
        int r4 = 11;
        int r5 = r3.length + 11;
        byte[] r6 = new byte[r5];
        r6[0] = (byte) 89;
        int r7 = this.a;
        r6[9] = (byte) (r7 & 255);
        r6[10] = (byte) ((r7 >> 8) & 255);
    L8:
        if (r4 >= r5) goto L10;
        r6[r4] = r3[r4 - 11];
        r4 = r4 + 1;
        goto L8
    L10:
        this.d.a(ByteBuffer.wrap(r6), r1);
        return;
    L12:
        if (r0 != DataChannel.State.CLOSED) goto L18;
        this.c.onError(this.a, 102002, "CustomDataChannel is closed.");
        return;
    }

    @Override // com.tencent.tcr.sdk.api.CustomDataChannel
    public boolean send(ByteBuffer r4) {
        if (r4.position() <= 1200) goto L6;
        com.tencent.component.utils.d.b("CustomDataChannelImpl", "send() out of limit. data.position=" + r4.position());
        return false;
    L6:
        com.tencent.component.utils.d.g("CustomDataChannelImpl", "send() mPort=" + this.a);
        this.d.c.a(this.b, r4);
        return true;
    }
}
