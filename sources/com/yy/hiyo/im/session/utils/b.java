package com.yy.hiyo.im.session.utils;

import android.text.format.DateUtils;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.g6;
import com.yy.base.utils.d1;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final int a() {
        String r0 = d1.p("key_chat_session_today_show_count", null);
        boolean r1 = true;
        if (r0 != null) goto L5;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L16;
        JSONObject r2 = com.yy.base.utils.json.a.f(r0);
        long r3 = r2.optLong("last_show_time");
        int r4 = r2.optInt("today_show_count");
        if (DateUtils.isToday(r3) == true) goto L15;
        return 0;
    L15:
        return r4;
    L16:
        return 0;
    L5:
        if (r0.length() <= 0) goto L7;
        boolean r5 = true;
    L8:
        if (r5 != true) goto L10;
    L7:
        r5 = false;
        goto L8
    }

    private final void d(int r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("last_show_time", System.currentTimeMillis());
        r0.put("today_show_count", r5);
        d1.y("key_chat_session_today_show_count", r0.toString());
    }

    public final boolean b() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_CHAT_SESSION_RECOMMEND_CONFIG);
        if ((r0 instanceof g6) == false) goto L9;
        int r1 = a();
        if (((g6) r0).b() < r1) goto L10;
        return false;
    L10:
        return true;
    L9:
        return true;
    }

    public final boolean c() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_CHAT_SESSION_RECOMMEND_CONFIG);
        if ((r0 instanceof g6) == false) goto L29;
        int r1 = a();
        g6 r2 = (g6) r0;
        if (r2.b() >= r1) goto L7;
        return false;
    L7:
        int r3 = ((ImModule) e.i(ImModule.class)).b0();
        String r4 = r2.a();
        if (r4 == null) goto L29;
        int r5 = r4.hashCode();
        if (r5 == (-840272977)) goto L25;
        if (r5 == 3029889) goto L22;
        if (r5 != 3387192) goto L29;
        if (r4.equals("none") == false) goto L29;
        if (r3 > 0) goto L29;
        return true;
    L22:
        if (r4.equals("both") == false) goto L29;
        return true;
    L25:
        if (r4.equals("unread") == false) goto L29;
        if (r3 <= 0) goto L29;
        return true;
    L29:
        return false;
    }

    public final void e() {
        d(a() + 1);
    }
}
