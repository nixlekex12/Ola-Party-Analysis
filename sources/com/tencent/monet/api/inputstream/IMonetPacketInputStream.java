package com.tencent.monet.api.inputstream;

import com.tencent.monet.api.data.MonetPacket;

/* JADX INFO: loaded from: classes4.dex */
public interface IMonetPacketInputStream extends IMonetInputStream {
    void pushPacketToStream(MonetPacket r1);
}
