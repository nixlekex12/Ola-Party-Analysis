package com.huawei.hms.common.api;

import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.Status;

/* JADX INFO: loaded from: classes4.dex */
public class BooleanResult extends Result {
    private final Status myStatus;
    private final boolean resultValue;

    public BooleanResult(Status r2, boolean r3) {
        Preconditions.checkNotNull(r2, "status cannot be null");
        this.myStatus = r2;
        this.resultValue = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BooleanResult) == false) goto L14;
        BooleanResult r6 = (BooleanResult) r5;
        if (this.resultValue == r6.getValue()) goto L10;
    L12:
        return false;
    L10:
        if (this.myStatus.equals(r6.getStatus()) == false) goto L12;
        return true;
    L14:
        return false;
    }

    @Override // com.huawei.hms.support.api.client.Result
    public Status getStatus() {
        return this.myStatus;
    }

    public boolean getValue() {
        return this.resultValue;
    }

    public final int hashCode() {
        boolean r0 = this.resultValue;
        int r1 = (this.myStatus.hashCode() + 127) * 77;
        return (r0 ? 1 : 0) + r1;
    }
}
