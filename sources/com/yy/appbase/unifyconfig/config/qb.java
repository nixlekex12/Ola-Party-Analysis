package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qb extends com.yy.appbase.unifyconfig.config.a {
    private Map<String, a> a;

    public static final class a {

        @SerializedName("gameId")
        private String a;

        @SerializedName("msgs")
        private List<String> b;

        public a() {
        }

        static /* synthetic */ String a(a r0) {
            return r0.a;
        }

        public List<String> b() {
            return this.b;
        }
    }

    public qb() {
        this.a = new HashMap();
    }

    public a a(String r3, boolean r4) {
        if (com.yy.base.utils.p1.E(r3) == false) goto L8;
        if (r4 == false) goto L8;
        return this.a.get("default");
    L8:
        if (com.yy.base.utils.p1.G(r3) == false) goto L13;
        a r5 = this.a.get(r3);
        if (r5 != null) goto L15;
        if (r4 == true) goto L17;
        return r5;
    L17:
        return this.a.get("default");
    L15:
        return r5;
    L13:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.TEAM_GAME_MATCH_MSGS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (com.yy.base.utils.p1.G(r4) == false) goto L25;
        List r5 = com.yy.base.utils.json.a.i(r4, a.class);     // Catch: Exception -> L15
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.isEmpty() == true) goto L27;
        Iterator r6 = r5.iterator();     // Catch: Exception -> L15
    L10:
        if (r6.hasNext() == false) goto L28;
        a r0 = (a) r6.next();     // Catch: Exception -> L15
        if (r0 == null) goto L10;
        this.a.put(a.a(r0), r0);     // Catch: Exception -> L15
        goto L10
    L28:
        return;
    L27:
        return;
    L15:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
