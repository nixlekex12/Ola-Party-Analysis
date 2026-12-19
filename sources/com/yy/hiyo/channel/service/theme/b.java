package com.yy.hiyo.channel.service.theme;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.callback.h;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.q1;

/* JADX INFO: loaded from: classes7.dex */
public class b implements q1 {
    private h a;

    public b() {
        this.a = new a();
    }

    public static /* synthetic */ void b(String r0, q r1) {
        c(r0, r1);
    }

    private static /* synthetic */ void c(String r2, q r3) {
        if (r3.b != q.b.t) goto L14;
        m.l("ThemeService", "new background", new Object[0]);
        if (d1.g("key_channel_setting_show_new_bg_point", false) == true) goto L8;
        d1.u("key_channel_setting_show_new_bg_point", true);
    L8:
        if (d1.g("key_channel_show_new_bg_point", false) == true) goto L11;
        d1.u("key_channel_show_new_bg_point", true);
    L11:
        if (d1.g("key_channel_new_background_guide", false) == true) goto L15;
        d1.u("key_channel_new_background_guide", true);
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.q1
    public void X3() {
        if (ServiceManagerProxy.d() == null) goto L6;
        ((l) ServiceManagerProxy.d().U(l.class)).Cb(this.a);
        return;
    }
}
