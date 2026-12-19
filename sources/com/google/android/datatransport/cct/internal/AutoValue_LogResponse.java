package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_LogResponse extends LogResponse {
    private final long nextRequestWaitMillis;

    AutoValue_LogResponse(long r1) {
        this.nextRequestWaitMillis = r1;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof LogResponse) == true) goto L8;
        return false;
    L8:
        if (this.nextRequestWaitMillis == ((LogResponse) r8).getNextRequestWaitMillis()) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // com.google.android.datatransport.cct.internal.LogResponse
    public long getNextRequestWaitMillis() {
        return this.nextRequestWaitMillis;
    }

    public int hashCode() {
        long r0 = this.nextRequestWaitMillis;
        return 1000003 ^ ((int) (r0 ^ (r0 >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.nextRequestWaitMillis + "}";
    }
}
