package com.yy.hiyo.mixmodule.country;

import android.os.Message;
import com.yy.appbase.ui.country.CountryHelper;
import com.yy.appbase.ui.country.CountrySelectWindow;
import com.yy.appbase.ui.country.b;
import com.yy.appbase.ui.country.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k implements b {
    private CountrySelectWindow a;
    private d b;

    public a(m r1) {
        super(r1);
    }

    private void tO() {
        if (this.a == null) goto L5;
        return;
    L5:
        CountrySelectWindow r0 = new CountrySelectWindow(this.mContext, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
    }

    @Override // com.yy.appbase.ui.country.b
    public void c1(CountryHelper.CountryInfo r5) {
        com.yy.base.logger.m.l("CountrySelectController", "onCountrySelected info: %s", new Object[]{r5});
        if (r5 != null) goto L5;
        return;
    L5:
        CountrySelectWindow r1 = this.a;
        if (r1 == null) goto L8;
        this.mWindowMgr.p(true, r1);
    L8:
        d r0 = this.b;
        if (r0 == null) goto L12;
        r0.c1(r5);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != com.yy.appbase.a.k) goto L9;
        Object r4 = r3.obj;
        if ((r4 instanceof d) == false) goto L7;
        this.b = (d) r4;
    L7:
        tO();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        if (this.a != r3) goto L5;
        this.a = null;
    L5:
        this.b = null;
    }

    @Override // com.yy.appbase.ui.country.b
    public void pL(AbstractWindow r4) {
        com.yy.base.logger.m.l("CountrySelectController", "onBackIconClicked", new Object[0]);
        CountrySelectWindow r0 = this.a;
        if (r4 != r0) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        d r5 = this.b;
        if (r5 == null) goto L9;
        r5.m1();
        return;
    }
}
