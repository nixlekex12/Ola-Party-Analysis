package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public class AFc1mSDK {
    public final long AFInAppEventType;

    public AFc1mSDK(long r1) {
        this.AFInAppEventType = r1;
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L13:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L13;
        if (this.AFInAppEventType != ((AFc1mSDK) r7).AFInAppEventType) goto L13;
        return true;
    }

    public int hashCode() {
        long r0 = this.AFInAppEventType;
        return (int) (r0 ^ (r0 >>> 32));
    }
}
