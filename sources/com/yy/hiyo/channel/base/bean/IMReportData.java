package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class IMReportData {
    private final int audioCount;
    private final int picCount;
    private final int txtCount;

    public IMReportData(int r1, int r2, int r3) {
        this.picCount = r1;
        this.txtCount = r2;
        this.audioCount = r3;
    }

    public static /* synthetic */ IMReportData copy$default(IMReportData r0, int r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.picCount;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.txtCount;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.audioCount;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.picCount;
    }

    public final int component2() {
        return this.txtCount;
    }

    public final int component3() {
        return this.audioCount;
    }

    @NotNull
    public final IMReportData copy(int r2, int r3, int r4) {
        return new IMReportData(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof IMReportData) == true) goto L8;
        return false;
    L8:
        IMReportData r6 = (IMReportData) r5;
        if (this.picCount == r6.picCount) goto L12;
        return false;
    L12:
        if (this.txtCount == r6.txtCount) goto L15;
        return false;
    L15:
        if (this.audioCount == r6.audioCount) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getAudioCount() {
        return this.audioCount;
    }

    public final int getPicCount() {
        return this.picCount;
    }

    public final int getTxtCount() {
        return this.txtCount;
    }

    public int hashCode() {
        return (((this.picCount * 31) + this.txtCount) * 31) + this.audioCount;
    }

    @NotNull
    public String toString() {
        return "IMReportData(picCount=" + this.picCount + ", txtCount=" + this.txtCount + ", audioCount=" + this.audioCount + ')';
    }
}
