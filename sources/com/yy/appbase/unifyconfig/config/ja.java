package com.yy.appbase.unifyconfig.config;

import android.text.SpannableStringBuilder;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class ja extends com.yy.appbase.unifyconfig.config.a {
    private a a;
    private CharSequence b;

    class a {

        @SerializedName("switch")
        boolean a;

        @SerializedName("service_switch")
        boolean b;

        @SerializedName("txt")
        String c;

        @SerializedName("tips_times")
        int d;

        @SerializedName("txt_config")
        com.yy.appbase.unifyconfig.config.data.d e;
    }

    public ja() {
    }

    public CharSequence a() {
        CharSequence r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.data.d r1 = this.a.e;
        if (r1 != null) goto L8;
    L12:
        a r2 = this.a;
        if (r2 == null) goto L17;
        String r3 = r2.c;
        if (r3 == null) goto L17;
        return r3;
    L17:
        return "";
    L8:
        if (r1.b() == null) goto L12;
        SpannableStringBuilder r4 = new SpannableStringBuilder(this.a.e.b());
        CharSequence r5 = this.a.e.c(r4);
        this.b = r5;
        if (r5 == null) goto L12;
        return r5;
    }

    public int b() {
        a r0 = this.a;
        if (r0 != null) goto L7;
        return 1;
    L7:
        return r0.d;
    }

    public boolean c() {
        a r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.b == false) goto L7;
        return true;
    }

    public boolean d() {
        a r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.a == false) goto L7;
        return true;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.RISK_TIPS_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        com.yy.base.logger.m.o();
        this.a = (a) com.yy.base.utils.json.a.j(r7, a.class);     // Catch: Throwable -> L5
        com.yy.base.logger.m.l("RiskTipsConfig", "parseConfig，RiskTipsConfig:switch=%s, times = %s", new Object[]{Boolean.valueOf(d()), Integer.valueOf(b())});     // Catch: Throwable -> L5
        return;
    L5:
        com.yy.base.logger.m.l("RiskTipsConfig", "parseConfig %s error", new Object[]{r7});
    }
}
