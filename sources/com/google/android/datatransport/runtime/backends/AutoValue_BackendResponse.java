package com.google.android.datatransport.runtime.backends;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_BackendResponse extends BackendResponse {
    private final long nextRequestWaitMillis;
    private final BackendResponse.Status status;

    AutoValue_BackendResponse(BackendResponse.Status r1, long r2) {
        if (r1 == null) goto L7;
        this.status = r1;
        this.nextRequestWaitMillis = r2;
        return;
    L7:
        throw new NullPointerException("Null status");
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof BackendResponse) == false) goto L14;
        BackendResponse r9 = (BackendResponse) r8;
        if (this.status.equals(r9.getStatus()) == true) goto L10;
    L12:
        return false;
    L10:
        if (this.nextRequestWaitMillis != r9.getNextRequestWaitMillis()) goto L12;
        return true;
    L14:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public long getNextRequestWaitMillis() {
        return this.nextRequestWaitMillis;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    public BackendResponse.Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        int r0 = (this.status.hashCode() ^ 1000003) * 1000003;
        long r1 = this.nextRequestWaitMillis;
        return r0 ^ ((int) (r1 ^ (r1 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.status + ", nextRequestWaitMillis=" + this.nextRequestWaitMillis + "}";
    }
}
