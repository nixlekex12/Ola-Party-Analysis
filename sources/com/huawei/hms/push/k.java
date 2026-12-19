package com.huawei.hms.push;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public String A;
    public int B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public String r;
    public String s;
    public int t;
    public String u;
    public String v;
    public String w;
    public int x;
    public int y;
    public String z;

    public k(byte[] r3, byte[] r4) {
        this.a = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.q = "";
        this.t = n.a.ordinal();
        this.u = "";
        this.v = "";
        this.w = "";
        this.x = 0;
        this.y = 0;
        this.A = "";
        this.C = "";
        this.E = "";
        this.F = "";
        Charset r1 = x.a;
        this.r = new String(r3, r1);
        this.s = new String(r4, r1);
    }

    public String a() {
        return this.m;
    }

    public final JSONObject a(JSONObject r3) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put(RemoteMessageConst.MessageBody.MSG_CONTENT, r3);
        r0.put("group", this.a);
        r0.put(RemoteMessageConst.Notification.TAG, this.A);
        r0.put(RemoteMessageConst.Notification.AUTO_CANCEL, this.x);
        r0.put(RemoteMessageConst.Notification.VISIBILITY, this.y);
        r0.put(RemoteMessageConst.Notification.WHEN, this.z);
        return r0;
    }

    public final JSONObject a(JSONObject r4, JSONObject r5) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("dispPkgName", this.f);
        r0.put(RemoteMessageConst.MSGID, this.e);
        r0.put("ap", this.d);
        r0.put(RemoteMessageConst.Notification.NOTIFY_ID, this.B);
        r0.put(RemoteMessageConst.MessageBody.PS_CONTENT, r4);
        r0.put(RemoteMessageConst.MessageBody.NOTIFY_DETAIL, r5);
        r0.put(RemoteMessageConst.Notification.TICKER, this.D);
        r0.put(RemoteMessageConst.DATA, this.C);
        return r0;
    }

    public void a(int r1) {
        this.B = r1;
    }

    public String b() {
        return this.F;
    }

    public final JSONObject b(JSONObject r4) throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("cmd", this.g);
        r0.put(RemoteMessageConst.Notification.CONTENT, this.h);
        r0.put(RemoteMessageConst.Notification.NOTIFY_ICON, this.i);
        r0.put(RemoteMessageConst.Notification.NOTIFY_TITLE, this.j);
        r0.put("notifySummary", this.k);
        r0.put(RemoteMessageConst.MessageBody.PARAM, r4);
        return r0;
    }

    public String c() {
        return this.d;
    }

    public final void c(JSONObject r5) throws JSONException {
        if (r5.has("ap") == false) goto L16;
        String r6 = r5.getString("ap");
        StringBuilder r0 = new StringBuilder();
        int r2 = 0;
        if (TextUtils.isEmpty(r6) == false) goto L7;
    L12:
        String r7 = r6.substring(0, 48);
    L13:
        this.d = r7;
        return;
    L7:
        if (r6.length() >= 48) goto L12;
        int r3 = 48 - r6.length();
    L9:
        if (r2 >= r3) goto L11;
        r0.append("0");
        r2 = r2 + 1;
        goto L9
    L11:
        r0.append(r6);
        r7 = r0.toString();
        goto L13
    }

    public String d() {
        return this.l;
    }

    public final boolean d(JSONObject r4) throws JSONException {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.has(RemoteMessageConst.Notification.CLICK_ACTION) == false) goto L9;
        this.m = r4.getString(RemoteMessageConst.Notification.CLICK_ACTION);
    L9:
        if (r4.has(RemoteMessageConst.Notification.INTENT_URI) == false) goto L12;
        this.c = r4.getString(RemoteMessageConst.Notification.INTENT_URI);
    L12:
        if (r4.has("appPackageName") == false) goto L15;
        this.l = r4.getString("appPackageName");
        return true;
    L15:
        HMSLog.d("PushSelfShowLog", "appPackageName is null");
        return false;
    }

    public int e() {
        return this.x;
    }

    public final boolean e(JSONObject r3) throws JSONException {
        if (r3.has(RemoteMessageConst.MSGID) == false) goto L13;
        Object r4 = r3.get(RemoteMessageConst.MSGID);
        if ((r4 instanceof String) == false) goto L9;
        String r5 = (String) r4;
    L7:
        this.e = r5;
        return true;
    L9:
        if ((r4 instanceof Integer) == false) goto L15;
        r5 = String.valueOf(((Integer) r4).intValue());
        goto L7
    L15:
        return true;
    L13:
        HMSLog.i("PushSelfShowLog", "msgId == null");
        return false;
    }

    public int f() {
        return this.b;
    }

    public final boolean f(JSONObject r4) {
        HMSLog.d("PushSelfShowLog", "enter parseNotifyParam");
        JSONObject r5 = r4.getJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);     // Catch: JSONException -> L14
        if (r5.has("style") == false) goto L7;
        this.t = r5.getInt("style");     // Catch: JSONException -> L14
    L7:
        this.u = r5.optString("bigTitle");     // Catch: JSONException -> L14
        this.v = r5.optString("bigContent");     // Catch: JSONException -> L14
        this.E = r5.optString(RemoteMessageConst.Notification.ICON);     // Catch: JSONException -> L14
        return true;
    L14:
        e = move-exception;
        HMSLog.i("PushSelfShowLog", e.toString());
        return false;
    }

    public String g() {
        return this.v;
    }

    public final void g(JSONObject r4) {
        this.a = r4.optString("group");
        HMSLog.d("PushSelfShowLog", "NOTIFY_GROUP:" + this.a);
        this.x = r4.optInt(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        HMSLog.d("PushSelfShowLog", "autoCancel: " + this.x);
        this.y = r4.optInt(RemoteMessageConst.Notification.VISIBILITY, 0);
        this.z = r4.optString(RemoteMessageConst.Notification.WHEN);
        this.A = r4.optString(RemoteMessageConst.Notification.TAG);
    }

    public String h() {
        return this.u;
    }

    public final boolean h(JSONObject r4) {
        JSONObject r5 = r4.getJSONObject(RemoteMessageConst.MessageBody.PARAM);     // Catch: Exception -> L26
        if (r5.has("autoClear") == false) goto L6;
        this.b = r5.getInt("autoClear");     // Catch: Exception -> L26
    L9:
        if ("app".equals(this.g) == false) goto L12;
    L23:
        d(r5);     // Catch: Exception -> L26
        return true;
    L12:
        if ("cosa".equals(this.g) == true) goto L23;
        if (RemoteMessageConst.Notification.URL.equals(this.g) == false) goto L21;
        k(r5);     // Catch: Exception -> L26
        return true;
    L21:
        if ("rp".equals(this.g) == false) goto L30;
        j(r5);     // Catch: Exception -> L26
        return true;
    L30:
        return true;
    L6:
        this.b = 0;     // Catch: Exception -> L26
    L26:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "ParseParam error ", e);
        return false;
    }

    public String i() {
        return this.g;
    }

    public final boolean i(JSONObject r4) throws JSONException {
        if (r4.has(RemoteMessageConst.MessageBody.PS_CONTENT) == false) goto L13;
        JSONObject r5 = r4.getJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
        this.g = r5.getString("cmd");
        this.h = r5.optString(RemoteMessageConst.Notification.CONTENT);
        this.i = r5.optString(RemoteMessageConst.Notification.NOTIFY_ICON);
        this.j = r5.optString(RemoteMessageConst.Notification.NOTIFY_TITLE);
        this.k = r5.optString("notifySummary");
        this.D = r5.optString(RemoteMessageConst.Notification.TICKER);
        if (r5.has(RemoteMessageConst.MessageBody.NOTIFY_DETAIL) == false) goto L10;
        if (f(r5) == true) goto L10;
        return false;
    L10:
        if (r5.has(RemoteMessageConst.MessageBody.PARAM) == false) goto L13;
        return h(r5);
    L13:
        return false;
    }

    public String j() {
        return this.h;
    }

    public final boolean j(JSONObject r5) throws JSONException {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.has("appPackageName") == false) goto L9;
        this.l = r5.getString("appPackageName");
    L9:
        if (r5.has("rpt") == true) goto L11;
    L17:
        HMSLog.d("PushSelfShowLog", "rpl or rpt is null");
        return false;
    L11:
        if (r5.has("rpl") == false) goto L17;
        this.o = r5.getString("rpl");
        this.p = r5.getString("rpt");
        if (r5.has("rpct") == false) goto L19;
        this.q = r5.getString("rpct");
        return true;
    L19:
        return true;
    }

    public String k() {
        return this.f;
    }

    public final boolean k(JSONObject r4) throws JSONException {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (r4.has(RemoteMessageConst.Notification.URL) == false) goto L19;
        this.n = r4.getString(RemoteMessageConst.Notification.URL);
        if (r4.has("appPackageName") == false) goto L11;
        this.l = r4.getString("appPackageName");
    L11:
        if (r4.has("rpt") == true) goto L13;
        return true;
    L13:
        if (r4.has("rpl") == false) goto L22;
        this.o = r4.getString("rpl");
        this.p = r4.getString("rpt");
        if (r4.has("rpct") == false) goto L23;
        this.q = r4.getString("rpct");
        return true;
    L23:
        return true;
    L22:
        return true;
    L19:
        HMSLog.d("PushSelfShowLog", "url is null");
        return false;
    }

    public String l() {
        return this.a;
    }

    public String m() {
        return this.E;
    }

    public String n() {
        return this.c;
    }

    public byte[] o() {
        return a(a(b(v()), r())).toString().getBytes(x.a);
    L4:
        e = move-exception;
        HMSLog.e("PushSelfShowLog", "getMsgData failed JSONException:", e);
        return new byte[0];
    }

    public String p() {
        HMSLog.d("PushSelfShowLog", "msgId =" + this.e);
        return this.e;
    }

    public String q() {
        return this.A;
    }

    public final JSONObject r() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("style", this.t);
        r0.put("bigTitle", this.u);
        r0.put("bigContent", this.v);
        r0.put("bigPic", this.w);
        return r0;
    }

    public int s() {
        return this.B;
    }

    public String t() {
        return this.k;
    }

    public String u() {
        return this.j;
    }

    public final JSONObject v() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("autoClear", this.b);
        r0.put(RemoteMessageConst.Notification.URL, this.n);
        r0.put("rpl", this.o);
        r0.put("rpt", this.p);
        r0.put("rpct", this.q);
        r0.put("appPackageName", this.l);
        r0.put(RemoteMessageConst.Notification.CLICK_ACTION, this.m);
        r0.put(RemoteMessageConst.Notification.INTENT_URI, this.c);
        return r0;
    }

    public int w() {
        return this.t;
    }

    public String x() {
        return this.D;
    }

    public byte[] y() {
        return this.s.getBytes(x.a);
    }

    public boolean z() {
    L26:
        String r2 = "parse message exception.";
    L24:
        HMSLog.d("PushSelfShowLog", r2);
        return false;
    L22:
        e = move-exception;
        r2 = e.toString();
        goto L24
    L4:
        if (TextUtils.isEmpty(this.r) == true) goto L6;
        JSONObject r3 = new JSONObject(this.r);     // Catch: Exception -> L22 JSONException -> L26
        g(r3);     // Catch: Exception -> L22 JSONException -> L26
        JSONObject r4 = r3.getJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);     // Catch: Exception -> L22 JSONException -> L26
        if (e(r4) == true) goto L14;
        return false;
    L14:
        this.f = r4.optString("dispPkgName");     // Catch: Exception -> L22 JSONException -> L26
        c(r4);     // Catch: Exception -> L22 JSONException -> L26
        this.B = r4.optInt(RemoteMessageConst.Notification.NOTIFY_ID, -1);     // Catch: Exception -> L22 JSONException -> L26
        this.C = r4.optString(RemoteMessageConst.DATA);     // Catch: Exception -> L22 JSONException -> L26
        this.F = r4.optString(RemoteMessageConst.ANALYTIC_INFO);     // Catch: Exception -> L22 JSONException -> L26
        return i(r4);
    L6:
        HMSLog.d("PushSelfShowLog", "msg is null");     // Catch: Exception -> L22 JSONException -> L26
        return false;
    }
}
