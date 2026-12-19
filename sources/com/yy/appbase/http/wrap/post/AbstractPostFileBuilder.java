package com.yy.appbase.http.wrap.post;

import com.hiyo.grace.Grace;
import com.hiyo.grace.d;
import com.hiyo.grace.h;
import com.hiyo.grace.k0;
import com.hiyo.grace.l0;
import com.yy.appbase.http.HttpUtil;
import com.yy.base.utils.p1;
import com.yy.framework.core.e0;
import java.io.File;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class AbstractPostFileBuilder {
    private long mConnectTimeout;
    private Grace mGrace;
    private final Map<String, String> mHeader;
    private final List<l0.c> mPartList;
    private long mReadTimeout;
    protected String mUrl;
    private long mWriteTimeout;

    public AbstractPostFileBuilder() {
        this.mHeader = new HashMap();
        this.mPartList = new ArrayList();
    }

    public AbstractPostFileBuilder connectTimeout(long r1) {
        this.mConnectTimeout = r1;
        return this;
    }

    public AbstractPostFileBuilder execute(h<String> r13) {
        if (p1.E(this.mUrl) == false) goto L5;
        e0.a("请求的Url不能为空！！！");
    L5:
        HttpUtil.uploadFile(this.mGrace, this.mUrl, this.mConnectTimeout, this.mReadTimeout, this.mWriteTimeout, this.mHeader, this.mPartList, r13);
        return this;
    }

    public AbstractPostFileBuilder file(File r7, String r8) {
        if (r7 == null) goto L4;
        String r0 = r7.getName();
        String r1 = URLConnection.getFileNameMap().getContentTypeFor(r0);
        this.mPartList.add(l0.c.c.c(r8, r0, d.a.b(k0.e.b(r1), r7)));
    L4:
        return this;
    }

    public AbstractPostFileBuilder file(File r5, String r6, String r7, String r8) {
        if (r5 == null) goto L4;
        this.mPartList.add(l0.c.c.c(r6, r7, d.a.b(k0.e.b(r8), r5)));
    L4:
        return this;
    }

    public AbstractPostFileBuilder header(Map<String, String> r2) {
        if (r2 == null) goto L4;
        this.mHeader.putAll(r2);
    L4:
        return this;
    }

    public AbstractPostFileBuilder newGrace(Grace r1) {
        this.mGrace = r1;
        return this;
    }

    public AbstractPostFileBuilder parts(String r3, String r4) {
        this.mPartList.add(l0.c.c.b(r3, r4));
        return this;
    }

    public AbstractPostFileBuilder parts(Map<String, String> r3) {
        if (r3 == null) goto L7;
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();
    L5:
        if (r4.hasNext() == false) goto L7;
        Map.Entry<String, String> r0 = r4.next();
        parts(r0.getKey(), r0.getValue());
    L7:
        return this;
    }

    public AbstractPostFileBuilder readTimeout(long r1) {
        this.mReadTimeout = r1;
        return this;
    }

    public AbstractPostFileBuilder url(String r1) {
        this.mUrl = r1;
        return this;
    }

    public AbstractPostFileBuilder writeTimeout(long r1) {
        this.mWriteTimeout = r1;
        return this;
    }
}
