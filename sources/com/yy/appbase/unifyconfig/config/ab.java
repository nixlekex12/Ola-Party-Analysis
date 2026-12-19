package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import java.util.ArrayList;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class ab extends a {
    private ArrayList<Long> a;

    public ab() {
    }

    public boolean a() {
        ArrayList<Long> r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.contains(Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L7;
        return true;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.SEX_MODIFY_WHITELIST_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("configs = ");
        if (r7 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", country: ");
        r0.append(SystemUtils.e());
        com.yy.base.logger.m.l("SexModifyWhiteListConfig", r0.toString(), new Object[0]);
        if (com.yy.base.utils.p1.E(r7) == false) goto L20;
        return;
    L20:
        JSONArray r8 = com.yy.base.utils.json.a.f(r7).optJSONArray("uids");     // Catch: Exception -> L17
        if (r8 == null) goto L23;
        ArrayList<Long> r2 = new ArrayList();     // Catch: Exception -> L17
        int r3 = 0;
    L13:
        if (r3 >= r8.length()) goto L15;
        r2.add(Long.valueOf(r8.getLong(r3)));     // Catch: Exception -> L17
        r3 = r3 + 1;     // Catch: Exception -> L17
        goto L13
    L15:
        this.a = r2;     // Catch: Exception -> L17
        return;
    L23:
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("SexModifyWhiteListConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        r1 = r7;
        goto L6
    }
}
