package com.xiaomi.push;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class bo extends bi {
    public bo() {
        a("PING", null);
        a("0");
        a(0);
    }

    @Override // com.xiaomi.push.bi
    /* JADX INFO: renamed from: a */
    ByteBuffer mo372a(ByteBuffer r2) {
        if (m375a().length != 0) goto L6;
        return r2;
    L6:
        return super.mo372a(r2);
    }

    @Override // com.xiaomi.push.bi
    public int c() {
        if (m375a().length != 0) goto L7;
        return 0;
    L7:
        return super.c();
    }
}
