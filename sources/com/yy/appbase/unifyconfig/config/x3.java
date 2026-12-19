package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class x3 extends com.yy.appbase.unifyconfig.config.a {
    private a a;

    public class a {

        @SerializedName("appEntryCountry")
        List<String> a;
    }

    public x3() {
    }

    public static boolean a(String r3) {
        return com.yy.base.utils.d1.g("feedback_entry_switch" + com.yy.appbase.account.b.n() + r3, false);
    }

    private void c() {
        String r0 = com.yy.appbase.account.b.v();
        com.yy.base.utils.d1.u("feedback_entry_switch" + String.valueOf(com.yy.appbase.account.b.n()) + r0, b(r0));
    }

    public synchronized boolean b(String r8) {
        monitor-enter(this);
        com.yy.base.logger.m.l("FeedbackEntryConfig", "isAppEntryOpen countryCode: %s", new Object[]{r8});     // Catch: Throwable -> L24
        if (com.yy.base.utils.r.e(r8) == false) goto L7;
        monitor-exit(this);
        return false;
    L7:
        a r0 = this.a;     // Catch: Throwable -> L24
        if (r0 != null) goto L10;
    L21:
        boolean r1 = a(r8);     // Catch: Throwable -> L24
        com.yy.base.logger.m.l("FeedbackEntryConfig", "isAppEntryOpen countryCode: %s, getDefault: %b", new Object[]{r8, Boolean.valueOf(r1)});     // Catch: Throwable -> L24
        monitor-exit(this);
        return r1;
    L10:
        if (com.yy.base.utils.r.f(r0.a) == true) goto L21;
        Iterator<String> r2 = this.a.a.iterator();     // Catch: Throwable -> L24
    L13:
        if (r2.hasNext() == false) goto L17;
        if (com.yy.base.utils.p1.n(r8, r2.next()) == false) goto L13;
        boolean r3 = true;
    L18:
        com.yy.base.logger.m.l("FeedbackEntryConfig", "isAppEntryOpen entryConfig: %s, getDefault: %b, appEntryCountry: %s", new Object[]{r8, Boolean.valueOf(r3), this.a.a});     // Catch: Throwable -> L24
        monitor-exit(this);
        return r3;
    L17:
        r3 = false;
    L24:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.FEEDBACK_ENTRY_SWITCH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        com.yy.base.logger.m.l("FeedbackEntryConfig", "parseConfig feedback_entry_switch configs: %s", new Object[]{r4});
        this.a = (a) com.yy.base.utils.json.a.j(r4, a.class);
        c();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }
}
