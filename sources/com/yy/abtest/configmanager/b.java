package com.yy.abtest.configmanager;

import android.content.Context;
import com.live.party.R;
import com.yy.abtest.utils.d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b extends a {
    public b(com.yy.abtest.core.a r2) {
        super(r2, "ABTEST_CONFIG");
    }

    @Override // com.yy.abtest.b
    public void b() {
        d.c("ExptConfigManager, getExperimentConfig");
        if (this.a.H() == false) goto L5;
        String r0 = "http://";
    L7:
        if (this.a.w() == false) goto L12;
        StringBuilder r1 = new StringBuilder();
        r1.append(r0);
        if (this.a.v() == false) goto L11;
        Context r2 = this.a.o();
        int r3 = R.string.International_Url_Test;
    L16:
        r1.append(r2.getString(r3));
        String r4 = e(r1.toString() + "duowan.com/convert", this.a.t());
        d.c("ExptConfigManager httpUrl " + r4);
        d(r4);     // Catch: Exception -> L19
        return;
    L19:
        e = move-exception;
        d.c("x-traceid " + e.getMessage());
        return;
    L11:
        r2 = this.a.o();
        r3 = R.string.International_Url;
        goto L16
    L12:
        r1 = new StringBuilder();
        r1.append(r0);
        if (this.a.v() == false) goto L15;
        r2 = this.a.o();
        r3 = R.string.EXP_DATA_URL_TEST;
        goto L16
    L15:
        r2 = this.a.o();
        r3 = R.string.EXP_DATA_URL;
        goto L16
    L5:
        r0 = "https://";
        goto L7
    }

    @Override // com.yy.abtest.configmanager.a
    protected void g(String r3) {
        d.c("ExptConfigManager, onGetConfigRes, data=" + r3);
        HashMap r0 = new HashMap();
        com.yy.abtest.utils.a.a(r3, r0);
        d.c("ExptConfigManager, onGetConfigRes configs size=" + r0.size());
        this.c = r0;
        f("ABTEST_CONFIG");
        h(r0);
    }
}
