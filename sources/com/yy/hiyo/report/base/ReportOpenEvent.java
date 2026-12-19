package com.yy.hiyo.report.base;

import com.yy.appbase.kvo.UserInfoKS;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class ReportOpenEvent implements Serializable {
    private static final long serialVersionUID = 1;
    public List<String> album;
    public String captureImgPath;
    public boolean deleteCaptureImgAfterReport;
    public String myName;
    public Map<String, String> reportExtraMap;
    public UserInfoKS targetUserInfo;

    public ReportOpenEvent(String r1, List<String> r2, UserInfoKS r3) {
        this.myName = r1;
        this.album = r2;
        this.targetUserInfo = r3;
    }
}
