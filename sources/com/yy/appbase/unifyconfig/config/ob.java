package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class ob extends com.yy.appbase.unifyconfig.config.a {

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ ob b;

        a(ob r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.utils.filestorage.b.l().D(true, this.a, "sword_apm_config.json");
            com.yy.base.utils.d1.u("SwordConfigValid", true);
            com.yy.base.logger.m.l("SwordConfig", "save!", new Object[0]);
        }
    }

    public ob() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.SWORD_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        if (com.yy.base.utils.p1.G(r3) == false) goto L6;
        com.yy.base.logger.m.l("SwordConfig config:", r3, new Object[0]);
        com.yy.base.taskexecutor.u.A().execute(new a(this, r3));
        return;
    }
}
