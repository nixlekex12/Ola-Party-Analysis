package com.duowan.sword.dashboard;

import com.duowan.sword.plugin.KeepNotProguard;
import com.duowan.sword.plugin.PluginConfig;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
public class DashboardConfig extends PluginConfig {
    private boolean report;
    private String reportUrl;
    private boolean showNotification;

    public DashboardConfig() {
        this.showNotification = true;
        this.report = true;
        this.reportUrl = "https://hagomob.duowan.com/api/file/upload/perf/issue";
    }

    public String getReportUrl() {
        return this.reportUrl;
    }

    public boolean isReport() {
        return this.report;
    }

    public boolean isShowNotification() {
        return this.showNotification;
    }

    public void setReport(boolean r1) {
        this.report = r1;
    }

    public void setReportUrl(String r1) {
        this.reportUrl = r1;
    }

    public void setShowNotification(boolean r1) {
        this.showNotification = r1;
    }
}
