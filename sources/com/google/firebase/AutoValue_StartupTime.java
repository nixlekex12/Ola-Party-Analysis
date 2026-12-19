package com.google.firebase;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_StartupTime extends StartupTime {
    private final long elapsedRealtime;
    private final long epochMillis;
    private final long uptimeMillis;

    AutoValue_StartupTime(long r1, long r3, long r5) {
        this.epochMillis = r1;
        this.elapsedRealtime = r3;
        this.uptimeMillis = r5;
    }

    public boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof StartupTime) == false) goto L16;
        StartupTime r9 = (StartupTime) r8;
        if (this.epochMillis == r9.getEpochMillis()) goto L10;
    L14:
        return false;
    L10:
        if (this.elapsedRealtime != r9.getElapsedRealtime()) goto L14;
        if (this.uptimeMillis != r9.getUptimeMillis()) goto L14;
        return true;
    L16:
        return false;
    }

    @Override // com.google.firebase.StartupTime
    public long getElapsedRealtime() {
        return this.elapsedRealtime;
    }

    @Override // com.google.firebase.StartupTime
    public long getEpochMillis() {
        return this.epochMillis;
    }

    @Override // com.google.firebase.StartupTime
    public long getUptimeMillis() {
        return this.uptimeMillis;
    }

    public int hashCode() {
        long r0 = this.epochMillis;
        int r1 = (((int) (r0 ^ (r0 >>> 32))) ^ 1000003) * 1000003;
        long r3 = this.elapsedRealtime;
        int r2 = (r1 ^ ((int) (r3 ^ (r3 >>> 32)))) * 1000003;
        long r4 = this.uptimeMillis;
        return ((int) ((r4 >>> 32) ^ r4)) ^ r2;
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.epochMillis + ", elapsedRealtime=" + this.elapsedRealtime + ", uptimeMillis=" + this.uptimeMillis + "}";
    }
}
