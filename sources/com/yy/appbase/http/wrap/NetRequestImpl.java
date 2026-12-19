package com.yy.appbase.http.wrap;

import com.yy.appbase.http.wrap.get.AbstractGetBuilder;
import com.yy.appbase.http.wrap.get.AbstractGetBuilderImpl;
import com.yy.appbase.http.wrap.post.AbstractPostBuilder;
import com.yy.appbase.http.wrap.post.AbstractPostFileBuilder;
import com.yy.appbase.http.wrap.post.AbstractPostJsonBuilder;
import com.yy.appbase.http.wrap.post.AbstractPostStringBuilder;

/* JADX INFO: loaded from: classes5.dex */
public class NetRequestImpl extends AbstractNetWrap {

    private static class SingleHolder {
        private static final NetRequestImpl INSTANCE = null;

        static {
            INSTANCE = new NetRequestImpl();
        }

        private SingleHolder() {
        }

        static /* synthetic */ NetRequestImpl access$000() {
            return INSTANCE;
        }
    }

    public NetRequestImpl() {
    }

    public static NetRequestImpl getInstance() {
        return SingleHolder.access$000();
    }

    @Override // com.yy.appbase.http.wrap.AbstractNetWrap
    public AbstractGetBuilder get() {
        return new AbstractGetBuilderImpl();
    }

    @Override // com.yy.appbase.http.wrap.post.AbstractPost
    public AbstractPostBuilder post() {
        return new AbstractPostBuilder();
    }

    @Override // com.yy.appbase.http.wrap.post.AbstractPost
    public AbstractPostFileBuilder postFile() {
        return new AbstractPostFileBuilder();
    }

    @Override // com.yy.appbase.http.wrap.post.AbstractPost
    public AbstractPostJsonBuilder postJson() {
        return new AbstractPostJsonBuilder();
    }

    @Override // com.yy.appbase.http.wrap.post.AbstractPost
    public AbstractPostStringBuilder postString() {
        return new AbstractPostStringBuilder();
    }
}
