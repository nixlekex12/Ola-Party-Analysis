package com.yy.pushsvc.report.optimize;

import com.yy.pushsvc.util.PushLog;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class YYPushDeviceInfoHttpOptimize implements IReportThirdToken {
    private final ReportPushDeviceInfoTask reportPushDeviceInfoTask;

    public YYPushDeviceInfoHttpOptimize() {
        this.reportPushDeviceInfoTask = new ReportPushDeviceInfoTask();
    }

    private void uploadToken() {
        Iterator<Map.Entry<String, TokenInfo>> r0 = ReportTokenRequestManager.getInstance().getTokens().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Map.Entry<String, TokenInfo> r1 = r0.next();
        if (r1.getValue().isHasUploaded() == false) goto L7;
        PushLog.inst().log("ReportThirdTokenOptimize, uploadToken token has already uploaded, tokenType:" + r1.getKey());
        goto L4
    L7:
        PushLog.inst().log("ReportThirdTokenOptimize, uploadToken");
        ThreadQueueManager.getInstance().remove(this.reportPushDeviceInfoTask);
        ThreadQueueManager.getInstance().postDelayed(this.reportPushDeviceInfoTask, 3000);
        return;
    }

    @Override // com.yy.pushsvc.report.optimize.IReportThirdToken
    public void addToken(String r4, String r5) {
        PushLog.inst().log("ReportThirdTokenOptimize, [addToken] type : " + r4 + ",token:" + r5);
        ReportTokenRequestManager.getInstance().addToken(r4, r5);
        uploadToken();
    }

    @Override // com.yy.pushsvc.report.optimize.IReportThirdToken
    public void init() {
        ReportTokenRequestManager.getInstance().init();
        ReportTokenRequestManager.getInstance().checkTokenExpired();
        uploadToken();
    }

    @Override // com.yy.pushsvc.report.optimize.IReportThirdToken
    public void retryUpload() {
        PushLog.inst().log("ReportThirdTokenOptimize, retryUpload");
        uploadToken();
    }
}
