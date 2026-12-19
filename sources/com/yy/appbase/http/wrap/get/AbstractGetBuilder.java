package com.yy.appbase.http.wrap.get;

import com.yy.appbase.http.INetRespCallback;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractGetBuilder {
    protected Map<String, String> mHeader;
    protected Map<String, String> mParam;
    protected String mUrl;

    public AbstractGetBuilder() {
        this.mParam = new HashMap();
        this.mHeader = new HashMap();
    }

    public abstract <T> AbstractGetBuilder execute(INetRespCallback<T> r1);

    public abstract AbstractGetBuilder header(Map<String, String> r1);

    public abstract AbstractGetBuilder param(Map<String, String> r1);

    public abstract AbstractGetBuilder url(String r1);
}
