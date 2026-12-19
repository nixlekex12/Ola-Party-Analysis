package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class m8 extends a {
    private int a;

    public m8() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.ONLINE_FRIENDS_NUM;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return;
    L12:
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L9
        if (r4.has("onlineFriendsNum") == false) goto L14;
        this.a = r4.getInt("onlineFriendsNum");     // Catch: JSONException -> L9
        return;
    L14:
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.l("OnLineFriendsNumConfig", "JSONException : " + e, new Object[0]);
    }
}
