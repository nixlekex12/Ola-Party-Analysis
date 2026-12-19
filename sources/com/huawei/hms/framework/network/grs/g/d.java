package com.huawei.hms.framework.network.grs.g;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final String o = "d";
    private Map<String, List<String>> a;
    private byte[] b;
    private int c;
    private long d;
    private long e;
    private long f;
    private String g;
    private int h;
    private int i;
    private String j;
    private long k;
    private String l;
    private Exception m;
    private String n;

    public d(int r4, Map<String, List<String>> r5, byte[] r6, long r7) {
        this.h = 2;
        this.i = 9001;
        this.j = "";
        this.k = 0;
        this.l = "";
        this.c = r4;
        this.a = r5;
        this.b = ByteBuffer.wrap(r6).array();
        this.d = r7;
        s();
    }

    public d(Exception r4, long r5) {
        this.c = 0;
        this.h = 2;
        this.i = 9001;
        this.j = "";
        this.k = 0;
        this.l = "";
        this.m = r4;
        this.d = r5;
    }

    private void a(Map<String, String> r3) {
        if (r3.containsKey("ETag") == false) goto L8;
        String r4 = r3.get("ETag");
        if (TextUtils.isEmpty(r4) == true) goto L7;
        Logger.i(o, "success get Etag from server");
        a(r4);
        return;
    L7:
        String r5 = o;
        String r0 = "The Response Heads Etag is Empty";
    L9:
        Logger.i(r5, r0);
        return;
    L8:
        r5 = o;
        r0 = "Response Heads has not Etag";
        goto L9
    }

    private void b(int r1) {
        this.i = r1;
    }

    private void b(Map<String, String> r12) {
        if (r12.containsKey("Cache-Control") == false) goto L19;
        String r13 = r12.get("Cache-Control");
        if (TextUtils.isEmpty(r13) == false) goto L7;
    L32:
        long r0 = 0;
    L34:
        if (r0 > 0) goto L36;
    L37:
        r0 = 86400;
    L38:
        long r1 = r0 * 1000;
        Logger.i(o, "convert expireTime{%s}", new Object[]{Long.valueOf(r1)});
        c(String.valueOf(r1 + System.currentTimeMillis()));
        return;
    L36:
        if (r0 <= 2592000) goto L38;
    L7:
        if (r13.contains("max-age=") == false) goto L32;
        r0 = Long.parseLong(r13.substring(r13.indexOf("max-age=") + 8));     // Catch: NumberFormatException -> L15
    L13:
        e = e;
    L17:
        Logger.w(o, "getExpireTime addHeadersToResult NumberFormatException", e);
        goto L34
    L11:
        Logger.v(o, "Cache-Control value{%s}", new Object[]{Long.valueOf(r0)});     // Catch: NumberFormatException -> L13
    L15:
        e = e;
        r0 = 0;
        goto L17
    L19:
        if (r12.containsKey("Expires") == false) goto L31;
        String r2 = r12.get("Expires");
        Logger.v(o, "expires is{%s}", new Object[]{r2});
        SimpleDateFormat r3 = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
        String r8 = null;
        if (r12.containsKey("Date") == false) goto L40;
        r8 = r12.get("Date");
    L40:
        Date r14 = r3.parse(r2);     // Catch: ParseException -> L29
        if (TextUtils.isEmpty(r8) == false) goto L26;
        Date r4 = new Date();     // Catch: ParseException -> L29
    L27:
        r0 = (r14.getTime() - r4.getTime()) / 1000;     // Catch: ParseException -> L29
        goto L34
    L26:
        r4 = r3.parse(r8);     // Catch: ParseException -> L29
    L29:
        e = move-exception;
        Logger.w(o, "getExpireTime ParseException.", e);
        goto L32
    L31:
        Logger.i(o, "response headers neither contains Cache-Control nor Expires.");
        goto L32
    }

    private void c(int r1) {
        this.h = r1;
    }

    private void c(long r1) {
        this.k = r1;
    }

    private void c(String r1) {
        this.j = r1;
    }

    private void c(Map<String, String> r6) {
        if (r6.containsKey("Retry-After") == false) goto L10;
        String r7 = r6.get("Retry-After");
        if (TextUtils.isEmpty(r7) == true) goto L10;
        long r0 = Long.parseLong(r7);     // Catch: NumberFormatException -> L8
    L11:
        long r1 = r0 * 1000;
        Logger.v(o, "convert retry-afterTime{%s}", new Object[]{Long.valueOf(r1)});
        c(r1);
        return;
    L8:
        e = move-exception;
        Logger.w(o, "getRetryAfter addHeadersToResult NumberFormatException", e);
    L10:
        r0 = 0;
        goto L11
    }

    private void d(String r1) {
    }

    private void e(String r1) {
    }

    private void f(String r1) {
        this.g = r1;
    }

    private void p() {
        if (m() == false) goto L7;
        Logger.i(o, "GRSSDK get httpcode{304} not any changed.");
        c(1);
        return;
    L7:
        if (o() == true) goto L53;
        Logger.i(o, "GRSSDK parse server body all failed.");
        c(2);
        return;
    L53:
        JSONObject r9 = new JSONObject(StringUtils.byte2Str(this.b));     // Catch: JSONException -> L50
        int r8 = -1;
        if (r9.has("isSuccess") == false) goto L17;
        if (r9.getInt("isSuccess") == 1) goto L20;
    L21:
        r8 = 2;
    L24:
        if (r8 != 1) goto L26;
    L28:
        c(r8);     // Catch: JSONException -> L50
        String r4 = "";
        if (r8 == 1) goto L42;
        if (r8 == 0) goto L42;
        if (r9.has("errorCode") == false) goto L36;
        int r1 = r9.getInt("errorCode");     // Catch: JSONException -> L50
    L37:
        b(r1);     // Catch: JSONException -> L50
        if (r9.has("errorDesc") == false) goto L40;
        r4 = r9.getString("errorDesc");     // Catch: JSONException -> L50
    L40:
        d(r4);     // Catch: JSONException -> L50
        return;
    L36:
        r1 = 9001;
    L42:
        if (r9.has("services") == false) goto L44;
        String r0 = r9.getJSONObject("services").toString();     // Catch: JSONException -> L50
    L45:
        f(r0);     // Catch: JSONException -> L50
        if (r9.has("errorList") == false) goto L48;
        r4 = r9.getJSONObject("errorList").toString();     // Catch: JSONException -> L50
    L48:
        e(r4);     // Catch: JSONException -> L50
        return;
    L44:
        r0 = "";
        goto L45
    L26:
        if (r9.has("services") == false) goto L28;
        r8 = 0;
    L20:
        r8 = 1;
        goto L24
    L17:
        if (r9.has("resultCode") == true) goto L19;
        Logger.e(o, "sth. wrong because server errorcode's key.");     // Catch: JSONException -> L50
        goto L24
    L19:
        if (r9.getInt("resultCode") != 0) goto L21;
    L50:
        e = move-exception;
        Logger.w(o, "GrsResponse GrsResponse(String result) JSONException: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        c(2);
    }

    private void q() {
        if (o() == false) goto L5;
    L9:
        Map<String, String> r0 = r();
        if (r0.size() > 0) goto L25;
        Logger.w(o, "parseHeader {headers.size() <= 0}");
        return;
    L25:
    L22:
        e = move-exception;
        Logger.w(o, "parseHeader catch JSONException: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return;
    L14:
        if (o() == false) goto L16;
    L17:
        b(r0);     // Catch: JSONException -> L22
        a(r0);     // Catch: JSONException -> L22
    L19:
        if (n() == false) goto L27;
        c(r0);     // Catch: JSONException -> L22
        return;
    L27:
        return;
    L16:
        if (m() == false) goto L19;
    L5:
        if (n() == true) goto L9;
        if (m() == true) goto L9;
    }

    private Map<String, String> r() {
        HashMap r0 = new HashMap(16);
        Map<String, List<String>> r1 = this.a;
        if (r1 != null) goto L5;
    L15:
        Logger.v(o, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
        return r0;
    L5:
        if (r1.size() <= 0) goto L15;
        Iterator<Map.Entry<String, List<String>>> r2 = this.a.entrySet().iterator();
    L9:
        if (r2.hasNext() == false) goto L14;
        Map.Entry<String, List<String>> r3 = r2.next();
        String r4 = r3.getKey();
        Iterator<String> r5 = r3.getValue().iterator();
    L12:
        if (r5.hasNext() == false) goto L9;
        r0.put(r4, r5.next());
        goto L12
    L14:
        return r0;
    }

    private void s() {
        q();
        p();
    }

    public String a() {
        return this.j;
    }

    public void a(int r1) {
    }

    public void a(long r1) {
        this.f = r1;
    }

    public void a(String r1) {
        this.l = r1;
    }

    public int b() {
        return this.c;
    }

    public void b(long r1) {
        this.e = r1;
    }

    public void b(String r1) {
        this.n = r1;
    }

    public int c() {
        return this.i;
    }

    public Exception d() {
        return this.m;
    }

    public String e() {
        return this.l;
    }

    public int f() {
        return this.h;
    }

    public long g() {
        return this.f;
    }

    public long h() {
        return this.e;
    }

    public long i() {
        return this.d;
    }

    public String j() {
        return this.g;
    }

    public long k() {
        return this.k;
    }

    public String l() {
        return this.n;
    }

    public boolean m() {
        if (this.c != 304) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean n() {
        if (this.c != 503) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean o() {
        if (this.c != 200) goto L5;
        return true;
    L5:
        return false;
    }
}
