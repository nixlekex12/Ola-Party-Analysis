package com.yy.pushsvc.util;

/* JADX INFO: loaded from: classes10.dex */
public class ReportThirdTokenOption {
    private boolean isEnableOptimize;
    private int reportInterval;

    public ReportThirdTokenOption() {
        this.isEnableOptimize = true;
        this.reportInterval = 86400000;
    }

    public ReportThirdTokenOption(boolean r1, int r2) {
        this.isEnableOptimize = r1;
        this.reportInterval = r2;
    }

    public int getReportInterval() {
        return this.reportInterval;
    }

    public boolean isEnableOptimize() {
        return this.isEnableOptimize;
    }

    public void setEnableOptimize(boolean r1) {
        this.isEnableOptimize = r1;
    }

    public void setReportInterval(int r1) {
        if (r1 <= 0) goto L5;
        this.reportInterval = r1 * 1000;
        return;
    }

    public String toString() {
        return "ReportThirdTokenOption{isEnableOptimize=" + this.isEnableOptimize + ", reportInterval=" + this.reportInterval + '}';
    }
}
