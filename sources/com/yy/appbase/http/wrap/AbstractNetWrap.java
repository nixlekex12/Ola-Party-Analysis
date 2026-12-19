package com.yy.appbase.http.wrap;

import com.yy.appbase.http.wrap.get.AbstractGetBuilder;
import com.yy.appbase.http.wrap.post.AbstractPost;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractNetWrap extends AbstractPost {
    public AbstractNetWrap() {
    }

    public abstract AbstractGetBuilder get();
}
