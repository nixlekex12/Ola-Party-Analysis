package com.yy.hiidostatis.message.processor;

import com.yy.hiidostatis.inner.util.n;
import com.yy.hiidostatis.message.d;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b implements d {
    public b() {
    }

    private com.yy.hiidostatis.message.bean.a b(com.yy.hiidostatis.message.bean.a r8) {
        if (r8.f() == false) goto L5;
        Map<String, String> r0 = n.m(r8.e());
        String r1 = String.format(Locale.CHINA, "act=mbsdkdata&EC=%s&appkey=%s&item=%s&hiido_time=%.3f", new Object[]{r0.get("EC"), r0.get("appkey"), r0.get("item"), Double.valueOf(System.currentTimeMillis() / 1000.0d)});
    L6:
        r8.i(r1);
        return r8;
    L5:
        r1 = "cmp=1";
        goto L6
    }

    @Override // com.yy.hiidostatis.message.d
    public com.yy.hiidostatis.message.bean.a a(com.yy.hiidostatis.message.bean.a r3) {
        return b(r3);
    L4:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "updateUrlParam: %s", new Object[]{e.getMessage()});
        return null;
    }
}
