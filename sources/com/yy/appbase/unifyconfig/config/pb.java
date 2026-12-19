package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class pb extends com.yy.appbase.unifyconfig.config.a {
    private static ArrayList<String> b;
    private ConcurrentHashMap<String, a> a;

    public static class a {
        String a;
        String b;
        boolean c;
        boolean d;
        String e;
        String f;
        String g;
        String h;
        String i;
        String j;
        String k;
        String l;
        boolean m;

        public a() {
            this.a = "";
            this.b = "";
            this.c = true;
            this.e = "";
            this.f = "";
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = "";
            this.k = "";
            this.m = true;
        }

        public String a() {
            return this.f;
        }

        public String b() {
            return this.g;
        }

        public boolean c() {
            return this.d;
        }

        public boolean d() {
            return this.c;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.l;
        }

        public String g() {
            return this.i;
        }

        public String h() {
            return this.k;
        }

        public String i() {
            return this.j;
        }

        public String j() {
            return this.h;
        }

        public boolean k() {
            return this.m;
        }
    }

    static {
        ArrayList<String> r0 = new ArrayList();
        b = r0;
        r0.add("wolfgame");
    }

    public pb() {
        this.a = new ConcurrentHashMap();
    }

    private void parseItem(JSONObject r18) {
        if (r18 != null) goto L64;
        return;
    L64:
        a r14 = new a();     // Catch: Throwable -> L60
        if (r18.has("gamename") == false) goto L10;
        r14.b = r18.getString("gamename");     // Catch: Throwable -> L60
    L10:
        if (r18.has("gameid") == false) goto L13;
        r14.a = r18.getString("gameid");     // Catch: Throwable -> L60
    L13:
        if (r18.has("bgurl") == false) goto L16;
        r14.f = r18.getString("bgurl");     // Catch: Throwable -> L60
    L16:
        if (r18.has("bgurlLandscape") == false) goto L19;
        r14.g = r18.getString("bgurlLandscape");     // Catch: Throwable -> L60
    L19:
        if (r18.has("bgurlninepatch") == false) goto L26;
        if (r18.getInt("bgurlninepatch") != 1) goto L23;
        boolean r9 = true;
    L24:
        r14.d = r9;     // Catch: Throwable -> L60
        goto L26
    L23:
        r9 = false;
    L26:
        if (r18.has("guideswitch") == false) goto L33;
        if (r18.getInt("guideswitch") != 1) goto L30;
        boolean r8 = true;
    L31:
        r14.c = r8;     // Catch: Throwable -> L60
        goto L33
    L30:
        r8 = false;
    L33:
        if (r18.has("guideurl") == false) goto L36;
        r14.e = r18.getString("guideurl");     // Catch: Throwable -> L60
    L36:
        if (r18.has("shareurl") == false) goto L39;
        r14.h = r18.getString("shareurl");     // Catch: Throwable -> L60
    L39:
        if (r18.has("sharecontent") == false) goto L42;
        r14.l = r18.getString("sharecontent");     // Catch: Throwable -> L60
    L42:
        if (r18.has("shareimage") == false) goto L45;
        r14.i = r18.getString("shareimage");     // Catch: Throwable -> L60
    L45:
        if (r18.has("sharetitle") == false) goto L48;
        r14.j = r18.getString("sharetitle");     // Catch: Throwable -> L60
    L48:
        if (r18.has("sharesubtitle") == false) goto L51;
        r14.k = r18.getString("sharesubtitle");     // Catch: Throwable -> L60
    L51:
        if (r18.has("gamebackbtnshow") == false) goto L66;
        if (r18.getInt("gamebackbtnshow") != 1) goto L55;
        boolean r1 = true;
    L56:
        r14.m = r1;     // Catch: Throwable -> L60
    L55:
        r1 = false;
    L66:
        this.a.put(r14.a, r14);     // Catch: Throwable -> L63
        return;
    L61:
        com.yy.base.logger.m.l("TeamGameConfigData", "parseItem value %s", new Object[]{r18});
    }

    public a a(String r2) {
        return this.a.get(r2);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.TEAM_GAME_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("TeamGameConfigData", "configs %s", new Object[]{r7});
    L5:
        this.mConfigContent = r7;
        JSONObject r1 = com.yy.base.utils.json.a.f(r7);     // Catch: Throwable -> L17
        this.a.clear();     // Catch: Throwable -> L17
        if (r1.has("gamelist") == true) goto L9;
        return;
    L9:
        JSONArray r0 = r1.getJSONArray("gamelist");     // Catch: Throwable -> L17
        int r2 = 0;
    L11:
        if (r2 >= r0.length()) goto L24;
        JSONObject r5 = r0.optJSONObject(r2);     // Catch: Throwable -> L17
        if (r5 == null) goto L16;
        parseItem(r5);     // Catch: Throwable -> L17
    L16:
        r2 = r2 + 1;
        goto L11
    L24:
        return;
    L17:
        com.yy.base.logger.m.l("TeamGameConfigData", "parseConfig %s", new Object[]{r7});
    }
}
