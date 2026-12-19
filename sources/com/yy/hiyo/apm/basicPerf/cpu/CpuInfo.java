package com.yy.hiyo.apm.basicPerf.cpu;

import androidx.annotation.Keep;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CpuInfo implements Serializable {
    public static final CpuInfo INVALID = null;
    public double appCpuRatio;
    public double ioWaitRatio;
    public double sysCpuRatio;
    public double totalUseRatio;
    public double userCpuRatio;

    static {
        INVALID = new CpuInfo();
    }

    public CpuInfo() {
    }

    public CpuInfo(double r1, double r3, double r5, double r7, double r9) {
        this.totalUseRatio = r1;
        this.appCpuRatio = r3;
        this.userCpuRatio = r5;
        this.sysCpuRatio = r7;
        this.ioWaitRatio = r9;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("app:");
        Locale r1 = Locale.US;
        r0.append(String.format(r1, "%.1f", new Object[]{Double.valueOf(this.appCpuRatio * 100.0d)}));
        r0.append("% , total:");
        r0.append(String.format(r1, "%.1f", new Object[]{Double.valueOf(this.totalUseRatio * 100.0d)}));
        r0.append("% , user:");
        r0.append(String.format(r1, "%.1f", new Object[]{Double.valueOf(this.userCpuRatio * 100.0d)}));
        r0.append("% , system:");
        r0.append(String.format(r1, "%.1f", new Object[]{Double.valueOf(this.sysCpuRatio * 100.0d)}));
        r0.append("% , iowait:");
        r0.append(String.format(r1, "%.1f", new Object[]{Double.valueOf(this.ioWaitRatio * 100.0d)}));
        r0.append("%");
        return r0.toString();
    }
}
