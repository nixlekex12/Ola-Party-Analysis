package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class o2 extends a {
    private final HashMap<String, Integer> a;

    public o2() {
        this.a = new HashMap();
    }

    public int a(String r2) {
        Integer r3 = this.a.get(r2);
        if (r3 != null) goto L6;
        return -1;
    L6:
        return r3.intValue();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.CLOUD_GAME_DEFAULT_GIFT_CONFIG;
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
        com.yy.base.logger.m.l("CloudGameDefaultGiftConfig", r0.toString(), new Object[0]);
        if (com.yy.base.utils.p1.E(r7) == false) goto L20;
        return;
    L20:
        JSONObject r8 = com.yy.base.utils.json.a.f(r7);     // Catch: Exception -> L17
        Iterator<String> r2 = r8.keys();     // Catch: Exception -> L17
    L11:
        if (r2.hasNext() == false) goto L28;
        String r3 = r2.next();     // Catch: Exception -> L17
        if (TextUtils.isEmpty(r3) == true) goto L11;
        Integer r4 = Integer.valueOf(r8.optInt(r3, -1));     // Catch: Exception -> L17
        this.a.put(r3, r4);     // Catch: Exception -> L17
        goto L11
    L28:
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("CloudGameDefaultGiftConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        r1 = r7;
        goto L6
    }
}
