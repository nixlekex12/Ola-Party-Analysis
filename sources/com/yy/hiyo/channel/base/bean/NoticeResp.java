package com.yy.hiyo.channel.base.bean;

import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class NoticeResp {
    public long limit;
    public List<?> notice;
    public long offset;
    public long snap;

    public NoticeResp() {
        this.notice = new ArrayList();
    }
}
