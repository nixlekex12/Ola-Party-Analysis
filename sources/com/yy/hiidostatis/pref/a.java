package com.yy.hiidostatis.pref;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.hiidostatis.inner.a {
    private static Hashtable<String, com.yy.hiidostatis.inner.a> l;
    private String k;

    static {
        l = new Hashtable();
    }

    private a(String r3) {
        this.k = r3;
        this.a = true;
        this.d = "https://config.hiido.com/";
        this.e = "https://config.hiido.com/api/upload";
        this.f = "hdstatis_cache_" + r3;
        this.g = "3.7.9-duowan";
        k("StatisSDK");
        j("hd_default_pref");
        h("hdstatis");
        i(this.e);
    }

    public static com.yy.hiidostatis.inner.a l(String r2) {
        if (r2 != null) goto L4;
    L9:
        r2 = "def_appkey";
    L11:
        if (l.containsKey(r2) == true) goto L14;
        l.put(r2, new a(r2));
    L14:
        return l.get(r2);
    L4:
        if (l.size() > 100) goto L9;
        if (r2.length() <= 8) goto L11;
        r2 = r2.substring(0, 8);
        goto L11
    }

    @Override // com.yy.hiidostatis.inner.a
    protected String b() {
        return this.k;
    }
}
