package com.alibaba.sdk.android.oss.model;

/* JADX INFO: loaded from: classes.dex */
public class Range {
    private long begin;
    private long end;

    public Range(long r1, long r3) {
        setBegin(r1);
        setEnd(r3);
    }

    public boolean checkIsValid() {
        long r0 = this.begin;
        if (r0 < (-1)) goto L16;
        long r5 = this.end;
        if (r5 < (-1)) goto L16;
        if (r0 >= 0) goto L10;
        return true;
    L10:
        if (r5 >= 0) goto L12;
        return true;
    L12:
        if (r0 <= r5) goto L18;
        return false;
    L18:
        return true;
    L16:
        return false;
    }

    public long getBegin() {
        return this.begin;
    }

    public long getEnd() {
        return this.end;
    }

    public void setBegin(long r1) {
        this.begin = r1;
    }

    public void setEnd(long r1) {
        this.end = r1;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("bytes=");
        long r1 = this.begin;
        String r3 = "";
        if (r1 != (-1)) goto L5;
        String r2 = "";
    L6:
        r0.append(r2);
        r0.append("-");
        long r4 = this.end;
        if (r4 == (-1)) goto L10;
        r3 = String.valueOf(r4);
    L10:
        r0.append(r3);
        return r0.toString();
    L5:
        r2 = String.valueOf(r1);
        goto L6
    }
}
