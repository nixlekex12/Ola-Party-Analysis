package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class i6 extends a {
    private List<String> a;

    public i6() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.IM_GAME_CONTENT_LIST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        com.yy.base.logger.m.l("ImGameMsgContentConfig", "parseConfig configs: %s", new Object[]{r7});
        if (com.yy.base.utils.r.e(r7) == false) goto L14;
        return;
    L14:
        JSONArray r1 = new JSONArray(r7);     // Catch: Exception -> L11
        this.a = new ArrayList(r1.length());     // Catch: Exception -> L11
        int r8 = 0;
    L7:
        if (r8 >= r1.length()) goto L9;
        this.a.add(r1.getJSONObject(r8).getString("title"));     // Catch: Exception -> L11
        r8 = r8 + 1;     // Catch: Exception -> L11
        goto L7
    L9:
        com.yy.base.logger.m.l("ImGameMsgContentConfig", "parseConfig content: %s", new Object[]{this.a});     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("ImGameMsgContentConfig", "parseConfig ex: %s", e, new Object[0]);
    }
}
