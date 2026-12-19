package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class h6 extends com.yy.appbase.unifyconfig.config.a {
    private List<b> a;

    public static class a {
        public int a;
        public int b;
        public int[] c;

        public a() {
        }

        public String toString() {
            return "ImCommonPushCondition{registerDay=" + this.a + ", openAppCount=" + this.b + '}';
        }
    }

    public static class b {
        public String a;
        public String b;
        public String c;
        public String d;
        public boolean e;
        public String f;
        public String g;
        public int h;
        public List<a> i;
        public String j;
        public List<String> k;

        public b() {
            this.k = new ArrayList();
        }

        public String toString() {
            return "ImCommonPushContent{title='" + this.a + "', text='" + this.b + "', jumpUrl='" + this.c + "', imageUrl='" + this.d + "', notify=" + this.e + ", mABKey='" + this.f + "', mABValue='" + this.g + "', id=" + this.h + ", mConditionList=" + this.i + ", jumpUrlWithPlaceHolder = " + this.j + ", placeHolderSize=" + this.k.size() + '}';
        }
    }

    public h6() {
    }

    public List<b> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.IM_COMMON_PUSH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r12) {
        if (com.yy.base.utils.r.e(r12) == false) goto L5;
        return;
    L5:
        if (r12.equals("{}") == false) goto L41;
        return;
    L41:
        JSONArray r1 = new JSONArray(r12);     // Catch: Exception -> L38
        this.a = new ArrayList(r1.length());     // Catch: Exception -> L38
        int r13 = 0;
    L9:
        if (r13 >= r1.length()) goto L53;
        JSONObject r2 = r1.getJSONObject(r13);     // Catch: Exception -> L38
        b r3 = new b();     // Catch: Exception -> L38
        r3.a = r2.optString("title");     // Catch: Exception -> L38
        r3.b = r2.optString("text");     // Catch: Exception -> L38
        r3.c = r2.optString("jump_url");     // Catch: Exception -> L38
        r3.d = r2.optString("image_url");     // Catch: Exception -> L38
        r3.e = r2.optBoolean("notify");     // Catch: Exception -> L38
        r3.f = r2.optString("ABKey");     // Catch: Exception -> L38
        r3.g = r2.optString("ABValue");     // Catch: Exception -> L38
        r3.h = r2.optInt("id");     // Catch: Exception -> L38
        JSONArray r4 = r2.getJSONArray("show_condition");     // Catch: Exception -> L38
        if (r4.length() <= 0) goto L25;
        r3.i = new ArrayList(r4.length());     // Catch: Exception -> L38
        int r5 = 0;
    L15:
        if (r5 >= r4.length()) goto L25;
        JSONObject r6 = r4.getJSONObject(r5);     // Catch: Exception -> L38
        a r7 = new a();     // Catch: Exception -> L38
        r7.a = r6.optInt("registerDay", -1);     // Catch: Exception -> L38
        r7.b = r6.optInt("openAppCount", -1);     // Catch: Exception -> L38
        JSONArray r8 = r6.optJSONArray("ageRange");     // Catch: Exception -> L38
        if (r8 == null) goto L24;
        if (r8.length() <= 0) goto L24;
        r7.c = new int[r8.length()];     // Catch: Exception -> L38
        int r9 = 0;
    L22:
        if (r9 >= r8.length()) goto L24;
        r7.c[r9] = r8.getInt(r9);     // Catch: Exception -> L38
        r9 = r9 + 1;     // Catch: Exception -> L38
    L24:
        r3.i.add(r7);     // Catch: Exception -> L38
        r5 = r5 + 1;     // Catch: Exception -> L38
    L25:
        r3.j = r2.optString("jumpUrlWithPlaceHolder");     // Catch: Exception -> L38
        JSONArray r10 = r2.optJSONArray("placeHolders");     // Catch: Exception -> L38
        r3.k.clear();     // Catch: Exception -> L38
        if (r10 != null) goto L28;
    L36:
        this.a.add(r3);     // Catch: Exception -> L38
        r13 = r13 + 1;
        goto L9
    L28:
        if (r10.length() <= 0) goto L36;
        int r11 = 0;
    L31:
        if (r11 >= r10.length()) goto L36;
        String r14 = r10.optString(r11);     // Catch: Exception -> L38
        if (com.yy.base.utils.p1.G(r14) == false) goto L35;
        r3.k.add(r14);     // Catch: Exception -> L38
    L35:
        r11 = r11 + 1;     // Catch: Exception -> L38
        goto L31
    L53:
        return;
    L38:
        e = move-exception;
        com.yy.base.logger.m.c("ImCommonPushConfig", "parseConfig ex: %s", e, new Object[0]);
    }
}
