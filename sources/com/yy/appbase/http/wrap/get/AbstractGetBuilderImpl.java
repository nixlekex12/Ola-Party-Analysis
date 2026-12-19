package com.yy.appbase.http.wrap.get;

import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.utils.p1;
import com.yy.framework.core.e0;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AbstractGetBuilderImpl extends AbstractGetBuilder {
    public AbstractGetBuilderImpl() {
    }

    @Override // com.yy.appbase.http.wrap.get.AbstractGetBuilder
    public <T> AbstractGetBuilder execute(INetRespCallback<T> r5) {
        if (p1.E(this.mUrl) == false) goto L5;
        e0.a("请求的Url不能为空！！！");
    L5:
        HttpUtil.httpReq(this.mUrl, this.mParam, 1, r5, this.mHeader);
        return this;
    }

    @Override // com.yy.appbase.http.wrap.get.AbstractGetBuilder
    public AbstractGetBuilder header(Map<String, String> r2) {
        if (r2 == null) goto L4;
        this.mHeader.putAll(r2);
    L4:
        return this;
    }

    @Override // com.yy.appbase.http.wrap.get.AbstractGetBuilder
    public AbstractGetBuilder param(Map<String, String> r2) {
        if (r2 == null) goto L4;
        this.mParam.putAll(r2);
    L4:
        return this;
    }

    @Override // com.yy.appbase.http.wrap.get.AbstractGetBuilder
    public AbstractGetBuilder url(String r1) {
        this.mUrl = r1;
        return this;
    }
}
