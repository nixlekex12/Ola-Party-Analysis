package com.huawei.hms.common.internal;

/* JADX INFO: loaded from: classes4.dex */
public class ResolveClientBean {
    private final int clientKey;
    private final AnyClient mClient;
    private int minSdkVersion;

    public ResolveClientBean(AnyClient r3, int r4) {
        this.mClient = r3;
        this.clientKey = Objects.hashCode(new Object[]{r3});
        this.minSdkVersion = r4;
    }

    public void clientReconnect() {
        this.mClient.connect(this.minSdkVersion, true);
    }

    public boolean equals(Object r2) {
        if (this != r2) goto L5;
        return true;
    L5:
        if (r2 != null) goto L7;
        return false;
    L7:
        if ((r2 instanceof ResolveClientBean) == true) goto L10;
        return false;
    L10:
        return this.mClient.equals(((ResolveClientBean) r2).mClient);
    }

    public AnyClient getClient() {
        return this.mClient;
    }

    public int hashCode() {
        return this.clientKey;
    }
}
