package com.yy.base.logger.data;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class TraceHttpBean extends TraceBaseBean {
    public String method;
    public int size;
    public long statusCode;
    public String uri;

    public TraceHttpBean() {
    }
}
