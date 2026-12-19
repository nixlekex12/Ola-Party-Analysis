package com.yy.hiyo.apm.basicPerf.memory;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class PssInfo {
    private int dalvikPssKb;
    private int nativePssKb;
    private int otherPssKb;
    private int totalPssKb;

    public PssInfo() {
    }

    public final int getDalvikPssKb() {
        return this.dalvikPssKb;
    }

    public final int getNativePssKb() {
        return this.nativePssKb;
    }

    public final int getOtherPssKb() {
        return this.otherPssKb;
    }

    public final int getTotalPssKb() {
        return this.totalPssKb;
    }

    public final void setDalvikPssKb(int r1) {
        this.dalvikPssKb = r1;
    }

    public final void setNativePssKb(int r1) {
        this.nativePssKb = r1;
    }

    public final void setOtherPssKb(int r1) {
        this.otherPssKb = r1;
    }

    public final void setTotalPssKb(int r1) {
        this.totalPssKb = r1;
    }

    @NotNull
    public String toString() {
        return "PssInfo{totalPss=" + this.totalPssKb + ", dalvikPss=" + this.dalvikPssKb + ", nativePss=" + this.nativePssKb + ", otherPss=" + this.otherPssKb + '}';
    }
}
