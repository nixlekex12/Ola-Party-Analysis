package com.yy.abtest.configmanager;

import android.content.Context;
import com.live.party.R;
import com.yy.abtest.utils.d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c extends a {
    public c(com.yy.abtest.core.a r2) {
        super(r2, "ABTEST_LAYER_CONFIG");
    }

    @Override // com.yy.abtest.b
    public void b() {
        d.c("ExptLayerConfigManager, getExperimentConfig");
        if (this.a.u().equals("") == true) goto L5;
        String r0 = this.a.u();
    L20:
        String r1 = e(r0, this.a.t());
        d.c("ExptLayerConfigManager httpUrl " + r1);
        d(r1);
        return;
    L5:
        if (this.a.H() == false) goto L7;
        String r2 = "http://";
    L9:
        if (this.a.w() == false) goto L14;
        StringBuilder r3 = new StringBuilder();
        r3.append(r2);
        if (this.a.v() == false) goto L13;
        Context r4 = this.a.o();
        int r5 = R.string.International_Layer_Url_Test;
    L18:
        r3.append(r4.getString(r5));
        r0 = r3.toString() + "olaparty.com/api/experiment";
        goto L20
    L13:
        r4 = this.a.o();
        r5 = R.string.International_Layer_Url;
        goto L18
    L14:
        r3 = new StringBuilder();
        r3.append(r2);
        if (this.a.v() == false) goto L17;
        r4 = this.a.o();
        r5 = R.string.EXP_LAYER_DATA_URL_TEST;
        goto L18
    L17:
        r4 = this.a.o();
        r5 = R.string.EXP_LAYER_DATA_URL;
        goto L18
    L7:
        r2 = "https://";
        goto L9
    }

    @Override // com.yy.abtest.configmanager.a
    protected void g(String r3) {
        d.c("ExptLayerConfigManager, onGetConfigRes, data=" + r3);
        HashMap r0 = new HashMap();
        com.yy.abtest.utils.a.b(r3, r0);
        d.c(", onGetConfigRes configs size=" + r0.size());
        this.c = r0;
        f("ABTEST_LAYER_CONFIG");
        h(r0);
    }
}
