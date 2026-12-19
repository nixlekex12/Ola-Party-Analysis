package com.huawei.hms.core.aidl;

/* JADX INFO: loaded from: classes4.dex */
public final class CodecLookup {
    private CodecLookup() {
    }

    public static MessageCodec find(int r1) {
        if (r1 != 2) goto L7;
        return new a();
    L7:
        return new MessageCodec();
    }
}
