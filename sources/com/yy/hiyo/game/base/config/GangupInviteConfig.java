package com.yy.hiyo.game.base.config;

import androidx.annotation.Nullable;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class GangupInviteConfig extends a {
    private LinkedHashMap<String, GangupInviteConfigData> mMap;

    public GangupInviteConfig() {
        this.mMap = new LinkedHashMap();
    }

    private void parseItem(JSONObject r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        GangupInviteConfigData r0 = (GangupInviteConfigData) com.yy.base.utils.json.a.j(r4.toString(), GangupInviteConfigData.class);     // Catch: Throwable -> L6
        this.mMap.put(r0.getKeyword(), r0);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        m.e("GangupInviteConfig", th);
        m.l("GangupInviteConfig", "parseItem value %s", new Object[]{r4});
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.GANGUP_INVITE_INFO;
    }

    @Nullable
    public GangupInviteConfigData getInviteInfo(String r5) {
        if (r.e(r5) == false) goto L5;
        return null;
    L5:
        Iterator<Map.Entry<String, GangupInviteConfigData>> r0 = this.mMap.entrySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        Map.Entry<String, GangupInviteConfigData> r2 = r0.next();
        if (r5.contains(r2.getKey()) == false) goto L7;
        return r2.getValue();
    L12:
        return null;
    }

    public LinkedHashMap<String, GangupInviteConfigData> getmMap() {
        return this.mMap;
    }

    @Nullable
    public boolean packageInConfig(String r4) {
        if (r.e(r4) == false) goto L5;
        return false;
    L5:
        Iterator<Map.Entry<String, GangupInviteConfigData>> r0 = this.mMap.entrySet().iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        if (r4.equals(r0.next().getValue().getPackagename()) == false) goto L7;
        return true;
    L12:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r6) {
        m.o();
        if (r.e(r6) == false) goto L16;
        m.d("GangupInviteConfig", "configs empty", new Object[0]);
        return;
    L16:
        JSONArray r0 = new JSONArray(r6);     // Catch: Throwable -> L14
        this.mMap.clear();     // Catch: Throwable -> L14
        int r3 = 0;
    L8:
        if (r3 >= r0.length()) goto L21;
        JSONObject r4 = r0.optJSONObject(r3);     // Catch: Throwable -> L14
        if (r4 == null) goto L13;
        parseItem(r4);     // Catch: Throwable -> L14
    L13:
        r3 = r3 + 1;
        goto L8
    L21:
        return;
    L14:
        m.d("GangupInviteConfig", "parseConfig %s", new Object[]{r6});
    }
}
