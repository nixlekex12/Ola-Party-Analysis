package com.yy.hiyo.mixmodule.whatsappsticker;

import com.yy.appbase.service.ServiceManagerProxy;

/* JADX INFO: loaded from: classes8.dex */
public class t extends com.yy.appbase.core.b {
    public t() {
    }

    private void g() {
        ((com.yy.framework.service.d) ServiceManagerProxy.getService(com.yy.framework.service.d.class)).a0(new int[]{com.yy.hiyo.mixmodule.base.whatsappsticker.a.a, com.yy.hiyo.mixmodule.base.whatsappsticker.a.b, com.yy.hiyo.mixmodule.base.whatsappsticker.a.c, com.yy.hiyo.mixmodule.base.whatsappsticker.a.d, com.yy.hiyo.mixmodule.base.whatsappsticker.a.e}, null, r.class, new s());
    }

    @Override // com.yy.appbase.core.b
    public void afterStartupFiveSecond() {
        com.yy.base.logger.m.l("WhatsAppStickerModuleLoader", "afterStartupFiveSecond registerWhatsAppStickerController", new Object[0]);
        g();
    }
}
