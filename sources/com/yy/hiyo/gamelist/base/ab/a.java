package com.yy.hiyo.gamelist.base.ab;

import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.abtest.i;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes8.dex */
public class a extends com.yy.appbase.safelivedata.a<Boolean> {
    private ABConfig<i> n;

    private int r(i r2) {
        if (com.yy.appbase.abtest.newab.a.d.equals(r2) == false) goto L5;
        return 1;
    L5:
        if (com.yy.appbase.abtest.oldab.a.d.equals(r2) == false) goto L8;
        return 1;
    L8:
        if (com.yy.appbase.abtest.newab.a.f.equals(r2) == false) goto L10;
        return 2;
    L10:
        if (com.yy.appbase.abtest.oldab.a.f.equals(r2) == true) goto L18;
        return -1;
    L18:
        return 2;
    }

    private void s(i r4) {
        m.l("LiveAbTest", "savePreference %s", new Object[]{r4});
        d1.w("main_ab_" + this.n.getTestId(), r(r4));
    }

    @KvoMethodAnnotation(name = "test", sourceClass = ABConfig.class)
    void onAbChanged(b r4) {
        m.l("LiveAbTest", "onAbChanged %s", new Object[]{r4.t()});
        i r5 = (i) r4.o();
        if (r5 == null) goto L6;
        s(r5);
        return;
    }
}
