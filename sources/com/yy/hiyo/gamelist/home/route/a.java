package com.yy.hiyo.gamelist.home.route;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    private com.yy.hiyo.gamelist.home.listener.c a;

    public a() {
    }

    public abstract boolean a(com.yy.hiyo.gamelist.base.bean.d r1);

    protected String b(String r4) {
        if (r4.contains("/a/hago-coin/index") == true) goto L5;
        return r4;
    L5:
        if (r4.endsWith("/") == false) goto L8;
        r4 = r4.substring(0, r4.length() - 1);
    L8:
        return p1.p("%s?appEntry=%s&%s", new Object[]{r4, "index", UriProvider.e()});
    }

    protected com.yy.hiyo.gamelist.home.listener.c c() {
        return this.a;
    }

    public abstract void d(com.yy.hiyo.gamelist.base.bean.d r1);

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends a> T e(com.yy.hiyo.gamelist.home.listener.c r1) {
        this.a = r1;
        return this;
    }
}
