package com.yy.appbase.http.wrap.post;

import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.utils.p1;
import com.yy.framework.core.e0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AbstractPostStringBuilder {
    private String mContent;
    private Map<String, String> mHeader;
    protected String mUrl;

    public AbstractPostStringBuilder() {
        this.mHeader = new HashMap();
    }

    public AbstractPostStringBuilder content(String r1) {
        this.mContent = r1;
        return this;
    }

    public <T> AbstractPostStringBuilder execute(INetRespCallback<T> r4) {
        if (p1.E(this.mUrl) == false) goto L5;
        e0.a("请求的Url不能为空！！！");
    L5:
        HttpUtil.httpReqPostString(this.mUrl, this.mContent, this.mHeader, r4);
        return this;
    }

    public AbstractPostStringBuilder header(Map<String, String> r2) {
        if (r2 == null) goto L4;
        this.mHeader.putAll(r2);
    L4:
        return this;
    }

    public AbstractPostStringBuilder url(String r1) {
        this.mUrl = r1;
        return this;
    }
}
