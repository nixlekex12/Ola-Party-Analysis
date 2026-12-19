package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class q3 extends com.yy.appbase.unifyconfig.config.a {
    private a a;

    private static class a {

        @SerializedName("show_gif")
        public Boolean a;

        private a() {
        }
    }

    public q3() {
    }

    private void b() {
        Boolean r0 = this.a.a;
        if (r0 == null) goto L6;
        com.yy.base.utils.d1.u("emoticongiftab", r0.booleanValue());
        return;
    }

    public boolean a() {
        return com.yy.base.utils.d1.g("emoticongiftab", false);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.EMOTICON_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        com.yy.base.logger.m.l("EmoticonConfig", r3, new Object[0]);
        a r4 = (a) com.yy.base.utils.json.a.j(r3, a.class);
        this.a = r4;
        if (r4 == null) goto L6;
        b();
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }
}
