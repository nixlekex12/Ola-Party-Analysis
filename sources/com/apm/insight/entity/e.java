package com.apm.insight.entity;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private String a;
    private JSONObject b;
    private String c;
    private boolean d;
    private String e;
    private String f;
    private String g;
    private List<String> h;

    public e() {
    }

    public String a() {
        return this.a;
    }

    public void a(String r1) {
        this.a = r1;
    }

    public void a(List<String> r1) {
        this.h = r1;
    }

    public void a(JSONObject r1) {
        this.b = r1;
    }

    public void a(boolean r1) {
        this.d = r1;
    }

    public JSONObject b() {
        return this.b;
    }

    public void b(String r1) {
        this.c = r1;
    }

    public String c() {
        return this.c;
    }

    public void c(String r1) {
        this.e = r1;
    }

    public String d() {
        return this.e;
    }

    public void d(String r1) {
        this.f = r1;
    }

    public String e() {
        return this.f;
    }

    public void e(String r1) {
        this.g = r1;
    }

    public String f() {
        return this.g;
    }

    public List<String> g() {
        return this.h;
    }
}
