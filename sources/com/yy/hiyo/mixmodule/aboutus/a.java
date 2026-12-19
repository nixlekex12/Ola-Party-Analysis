package com.yy.hiyo.mixmodule.aboutus;

import android.os.Message;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.h0;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l implements g {
    private AboutUsWindow a;

    public a(m r1) {
        super(r1);
    }

    private void tO() {
        AboutUsWindow r0 = this.a;
        if (r0 == null) goto L10;
        f r1 = r0.getPager();
        if (com.yy.base.utils.g.e() == false) goto L7;
        String r2 = VersionUtils.f();
    L8:
        r1.setVersion(r2);
        r1.setVersionName(x0.k(R.string.hago_app_name));
        return;
    L7:
        r2 = VersionUtils.g();
        goto L8
    }

    @Override // com.yy.hiyo.mixmodule.aboutus.g
    public void d3() {
        ((h0) getServiceManager().U(h0.class)).sw(UriProvider.U1(), "");
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        int r4 = r3.what;
        if (r4 != com.yy.hiyo.mixmodule.base.b.l) goto L12;
        if (this.a != this.mWindowMgr.f()) goto L8;
        return;
    L8:
        if (this.a != null) goto L10;
        this.a = new AboutUsWindow(this.mContext, this);
    L10:
        tO();
        this.mWindowMgr.r(this.a, true);
        return;
    L12:
        if (r4 != com.yy.hiyo.mixmodule.base.b.m) goto L16;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.mixmodule.aboutus.g
    public void i3() {
        ((h0) getServiceManager().U(h0.class)).sw(UriProvider.T1(), "");
    }

    @Override // com.yy.hiyo.mixmodule.aboutus.g
    public void n2() {
        ((h0) getServiceManager().U(h0.class)).sw(UriProvider.R1(), "");
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        this.a = null;
    }

    @Override // com.yy.hiyo.mixmodule.aboutus.g
    public void v() {
        sendMessage(com.yy.hiyo.mixmodule.base.b.m);
    }
}
