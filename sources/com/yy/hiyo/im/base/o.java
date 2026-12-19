package com.yy.hiyo.im.base;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class o {
    private String a;
    private long b;
    private long c;
    private long d;
    private long e;
    private String f;
    private JSONObject g;
    private volatile boolean h;
    private long i;
    private String j;
    private long k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private boolean q;
    private int r;
    private List<Integer> s;
    private Map<String, Integer> t;
    private String u;

    public o() {
    }

    public void A(String r1) {
        this.n = r1;
    }

    public void B(String r1) {
        this.o = r1;
    }

    public void C(String r1) {
        this.m = r1;
    }

    public void D(long r1) {
        this.k = r1;
    }

    public void E(int r1) {
        this.r = r1;
    }

    public void F(boolean r1) {
        this.q = r1;
    }

    public void G(long r1) {
        this.i = r1;
    }

    public void H(String r1) {
        this.j = r1;
    }

    public void I(String r1) {
        this.a = r1;
    }

    public void J(List<Integer> r1) {
        this.s = r1;
    }

    public void K(long r1) {
        this.c = r1;
    }

    public void L(String r1) {
        this.u = r1;
    }

    public void M(String r1) {
        this.p = r1;
    }

    public String a() {
        return this.l;
    }

    public long b() {
        return this.b;
    }

    public Map<String, Integer> c() {
        return this.t;
    }

    @Deprecated
    public String d() {
        return this.f;
    }

    public long e() {
        return this.e;
    }

    public long f() {
        return this.d;
    }

    public String g() {
        return this.n;
    }

    public String h() {
        return this.o;
    }

    public String i() {
        return this.m;
    }

    public long j() {
        return this.k;
    }

    public int k() {
        return this.r;
    }

    public long l() {
        return this.i;
    }

    public String m() {
        return this.j;
    }

    public String n() {
        return this.a;
    }

    @Nullable
    public List<Integer> o() {
        return this.s;
    }

    public long p() {
        return this.c;
    }

    public String q() {
        return this.u;
    }

    public String r() {
        return this.p;
    }

    public boolean s() {
        return this.q;
    }

    @Nullable
    @WorkerThread
    public JSONObject t() {
        if (this.h == false) goto L7;
        if (this.g == null) goto L7;
    L14:
        return this.g;
    L7:
        if (TextUtils.isEmpty(this.f) == false) goto L15;
        com.yy.base.logger.m.d("MsgData", "msg 是空字符串", new Object[0]);
        goto L14
    L15:
        this.g = com.yy.base.utils.json.a.f(this.f);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        this.h = true;
        com.yy.base.logger.m.c("MsgData", "解析msg出现问题 msg:%s", e, new Object[]{this.f});
        goto L14
    }

    public String toString() {
        return "MsgData{sessionId='" + this.a + "', fromUid=" + this.b + ", msgType=" + this.d + ", msgInnertype=" + this.e + ", msg='" + this.f + "', sendTime=" + this.i + ", seq='" + this.j + "', pushid=" + this.k + ", avatar='" + this.l + "', pushTitle='" + this.m + "', pushContent='" + this.n + "', pushPayload='" + this.o + "', uuid='" + this.p + "'}";
    }

    public void u(String r1) {
        this.l = r1;
    }

    public void v(long r1) {
        this.b = r1;
    }

    public void w(Map<String, Integer> r1) {
        this.t = r1;
    }

    public void x(String r2) {
        this.h = false;
        this.f = r2;
    }

    public void y(long r1) {
        this.e = r1;
    }

    public void z(long r1) {
        this.d = r1;
    }
}
