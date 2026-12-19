package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class p2 extends com.yy.appbase.unifyconfig.config.a {
    private final HashMap<String, a> a;

    public static class a {

        @SerializedName("gameid")
        public String a;

        @SerializedName("incomeStatement")
        public String b;

        @SerializedName("images")
        public List<String> c;

        @SerializedName("intro")
        public String d;

        public a() {
        }
    }

    public p2() {
        this.a = new HashMap();
    }

    @Nullable
    public a a(String r2) {
        return this.a.get(r2);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.CLOUD_GAME_INTRO_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("configs = ");
        if (r6 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", country: ");
        r0.append(SystemUtils.e());
        com.yy.base.logger.m.l("CloudGameIntroConfig", r0.toString(), new Object[0]);
        if (com.yy.base.utils.p1.E(r6) == false) goto L20;
        return;
    L20:
        List r7 = com.yy.base.utils.json.a.i(r6, a.class);     // Catch: Exception -> L17
        if (com.yy.base.utils.r.f(r7) == false) goto L12;
        return;
    L12:
        Iterator r8 = r7.iterator();     // Catch: Exception -> L17
    L14:
        if (r8.hasNext() == false) goto L24;
        a r2 = (a) r8.next();     // Catch: Exception -> L17
        this.a.put(r2.a, r2);     // Catch: Exception -> L17
        goto L14
    L24:
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("CloudGameIntroConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        r1 = r6;
        goto L6
    }
}
