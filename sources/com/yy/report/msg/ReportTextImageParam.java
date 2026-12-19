package com.yy.report.msg;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@DontProguardClass
public class ReportTextImageParam {
    public List<String> audioList;
    public List<String> imgList;
    public int pageSource;
    public long targetUid;
    public List<String> textList;
    public int type;
    public List<String> uuids;

    public ReportTextImageParam() {
        this.pageSource = -1;
    }

    public String toString() {
        return "ReportTextImageParam{targetUid=" + this.targetUid + ", textList=" + this.textList + ", imgList=" + this.imgList + ", audioList=" + this.audioList + '}';
    }
}
