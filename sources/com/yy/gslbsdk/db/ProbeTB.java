package com.yy.gslbsdk.db;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class ProbeTB implements Serializable {
    private static final long serialVersionUID = 6056101090291377949L;
    private String host;
    private int id;
    private int method;
    private int protocol;
    private String url;

    public ProbeTB() {
        this.id = -1;
        this.protocol = -1;
        this.method = -1;
    }

    public boolean equals(Object r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        if ((r4 instanceof ProbeTB) == false) goto L17;
        ProbeTB r5 = (ProbeTB) r4;
        if (r5.host.equals(this.host) == true) goto L9;
        return false;
    L9:
        if (r5.protocol == this.protocol) goto L11;
        return false;
    L11:
        if (r5.method == this.method) goto L13;
        return false;
    L13:
        if (r5.url.equals(this.url) == false) goto L21;
        return true;
    L21:
        return false;
    L17:
        return false;
    }

    public String getHost() {
        return this.host;
    }

    public int getId() {
        return this.id;
    }

    public int getMethod() {
        return this.method;
    }

    public int getProtocol() {
        return this.protocol;
    }

    public String getUrl() {
        return this.url;
    }

    public void setHost(String r1) {
        this.host = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setMethod(int r1) {
        this.method = r1;
    }

    public void setProtocol(int r1) {
        this.protocol = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }
}
