package com.yy.appbase.http.wrap.post;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractPost {
    public AbstractPost() {
    }

    public abstract AbstractPostBuilder post();

    public abstract AbstractPostFileBuilder postFile();

    public abstract AbstractPostJsonBuilder postJson();

    public abstract AbstractPostStringBuilder postString();
}
