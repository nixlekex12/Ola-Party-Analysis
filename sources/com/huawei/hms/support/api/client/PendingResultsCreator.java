package com.huawei.hms.support.api.client;

import com.huawei.hms.common.api.OptionalPendingResult;
import com.huawei.hms.common.api.internal.OptionalPendingResultImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class PendingResultsCreator {

    public static class DiscardedPendingResult<R extends Result> extends EmptyPendingResult {
        public DiscardedPendingResult() {
        }

        public DiscardedPendingResult(R r1) {
            setResult(r1);
        }

        @Override // com.huawei.hms.support.api.client.EmptyPendingResult, com.huawei.hms.support.api.client.PendingResult
        public boolean isCanceled() {
            return true;
        }
    }

    public static class InstantPendingResult<R extends Result> extends EmptyPendingResult {
        public InstantPendingResult(R r1) {
            setResult(r1);
        }

        @Override // com.huawei.hms.support.api.client.EmptyPendingResult, com.huawei.hms.support.api.client.PendingResult
        public void cancel() {
            throw new IllegalStateException("cancel() is not available.");
        }

        @Override // com.huawei.hms.support.api.client.EmptyPendingResult, com.huawei.hms.support.api.client.PendingResult
        public void setResultCallback(ResultCallback r2) {
            r2.onResult(getResult());
        }
    }

    public PendingResultsCreator() {
    }

    public static PendingResult<Status> discardedPendingResult() {
        return new DiscardedPendingResult();
    }

    public static <R extends Result> PendingResult<R> discardedPendingResult(R r1) {
        return new DiscardedPendingResult(r1);
    }

    public static <R extends Result> OptionalPendingResult<R> instantPendingResult(R r1) {
        return new OptionalPendingResultImpl(new InstantPendingResult(r1));
    }

    public static PendingResult<Status> instantPendingResult(Status r1) {
        return new InstantPendingResult(r1);
    }
}
