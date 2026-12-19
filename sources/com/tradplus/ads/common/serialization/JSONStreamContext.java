package com.tradplus.ads.common.serialization;

/* JADX INFO: loaded from: classes4.dex */
class JSONStreamContext {
    protected final JSONStreamContext parent;
    protected int state;

    public JSONStreamContext(JSONStreamContext r1, int r2) {
        this.parent = r1;
        this.state = r2;
    }
}
