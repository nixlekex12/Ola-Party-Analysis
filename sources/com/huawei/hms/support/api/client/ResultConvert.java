package com.huawei.hms.support.api.client;

import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.Result;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ResultConvert<R extends Result, S extends Result> {

    public class FailPendingResult extends EmptyPendingResult {
        final /* synthetic */ ResultConvert this$0;

        public FailPendingResult(ResultConvert r1, Status r2) {
            this.this$0 = r1;
            setResult(r2);
        }
    }

    public ResultConvert() {
    }

    public final PendingResult newFailedPendingResult(Status r3) {
        Preconditions.checkNotNull(r3, "The input status cannot be null");
        Preconditions.checkArgument(!r3.isSuccess(), "The input status must be call with success status");
        return new FailPendingResult(this, r3);
    }

    public Status onFailed(Status r2) {
        Preconditions.checkNotNull(r2, "The input status cannot be null");
        if (r2.getStatusCode() == 0) goto L6;
        return r2;
    L6:
        return Status.CoreException;
    }

    public abstract PendingResult onSuccess(Result r1);
}
