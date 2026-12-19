package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class nd extends a {
    private String a;
    private List<String> b;

    public nd() {
        this.a = "";
        this.b = new ArrayList();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.VOICE_ROOM_CALCULATOR_INSTRUCTION;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r9) {
        com.yy.base.logger.m.o();
        if (com.yy.base.utils.p1.E(r9) == false) goto L21;
        return;
    L21:
        JSONObject r6 = com.yy.base.utils.json.a.f(r9);     // Catch: Throwable -> L19
        if (r6.has("calculator") == false) goto L17;
        JSONObject r3 = r6.optJSONObject("calculator");     // Catch: Throwable -> L19
        if (r3.has("charm_value_calculator") == false) goto L12;
        this.a = r3.optString("charm_value_calculator");     // Catch: Throwable -> L19
    L12:
        if (r3.has("charm_value") == false) goto L17;
        JSONArray r0 = r3.optJSONArray("charm_value");     // Catch: Throwable -> L19
        int r1 = 0;
    L15:
        if (r1 >= r0.length()) goto L17;
        this.b.add(r0.getString(r1));     // Catch: Throwable -> L19
        r1 = r1 + 1;     // Catch: Throwable -> L19
    L17:
        com.yy.base.logger.m.l("VoiceRoomCalculatorConfig", "parseConfig:%s, %s", new Object[]{this.a, this.b.toString()});     // Catch: Throwable -> L19
        return;
    L19:
        com.yy.base.logger.m.l("VoiceRoomCalculatorConfig", "parseConfig %s", new Object[]{r9});
    }
}
