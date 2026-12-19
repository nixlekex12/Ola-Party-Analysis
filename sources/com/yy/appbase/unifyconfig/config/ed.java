package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ed extends a {
    private List<String> a;
    private String b;
    private String c;
    private List<String> d;

    public ed() {
    }

    public List<String> a() {
        return this.a;
    }

    public List<String> b() {
        return this.d;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.VIETNAM_INVITE_FRIEND;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r9) {
        com.yy.base.logger.m.l("VietnamInviteFriendConfig", "parseConfig config: %s", new Object[]{r9});
        if (com.yy.base.utils.r.e(r9) == false) goto L24;
        return;
    L24:
        JSONObject r10 = com.yy.base.utils.json.a.f(r9);     // Catch: Throwable -> L21
        this.b = r10.optString("tipPlatform");     // Catch: Throwable -> L21
        this.c = r10.getString("shareBg");     // Catch: Throwable -> L21
        JSONArray r1 = r10.getJSONArray("hotPlatform");     // Catch: Throwable -> L21
        if (r1 != null) goto L8;
    L12:
        JSONArray r11 = r10.getJSONArray("platform");     // Catch: Throwable -> L21
        if (r11 != null) goto L15;
    L19:
        com.yy.base.logger.m.l("VietnamInviteFriendConfig", "parseConfig result: tipPlatform: %s  hotPlatform: %s  shareBg: %s", new Object[]{this.b, this.a, this.c});     // Catch: Throwable -> L21
        return;
    L15:
        if (r11.length() <= 0) goto L19;
        int r2 = r11.length();     // Catch: Throwable -> L21
        this.d = new ArrayList(r2);     // Catch: Throwable -> L21
        int r4 = 0;
    L17:
        if (r4 >= r2) goto L19;
        this.d.add(r11.getString(r4));     // Catch: Throwable -> L21
        r4 = r4 + 1;     // Catch: Throwable -> L21
        goto L17
    L8:
        if (r1.length() <= 0) goto L12;
        int r5 = r1.length();     // Catch: Throwable -> L21
        this.a = new ArrayList(r5);     // Catch: Throwable -> L21
        int r6 = 0;
    L10:
        if (r6 >= r5) goto L12;
        this.a.add(r1.getString(r6));     // Catch: Throwable -> L21
        r6 = r6 + 1;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        com.yy.base.logger.m.l("VietnamInviteFriendConfig", "parseConfig error: %s", new Object[]{th});
    }
}
