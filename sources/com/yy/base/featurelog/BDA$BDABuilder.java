package com.yy.base.featurelog;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public class BDA$BDABuilder {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private int h;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ScenesStatus {
    }

    public BDA$BDABuilder() {
        this.h = -1;
    }

    public static BDA$BDABuilder b() {
        return new BDA$BDABuilder();
    }

    public void a() {
        if (g.f == true) goto L5;
    L15:
        b r0 = new b(null);
        b.a(r0, this.a);
        b.b(r0, this.b);
        b.c(r0, this.c);
        b.d(r0, this.d);
        b.e(r0, this.e);
        b.f(r0, this.f);
        b.g(r0, this.g);
        b.h(r0, this.h);
        String r1 = r0.toString();
        m.l(this.a, r1, new Object[0]);
        return;
    L5:
        if (p1.E(this.a) == true) goto L14;
        if (p1.E(this.f) == true) goto L12;
        if (p1.E(this.g) == false) goto L15;
    L12:
        throw new RuntimeException("大数据日志场景名称 和 结果 不能为空！！！！");
    L14:
        throw new RuntimeException("please invoke tag()");
    }

    public BDA$BDABuilder c(String r1, String r2) {
        this.f = r1;
        this.g = r2;
        return this;
    }

    public BDA$BDABuilder d(int r1) {
        this.h = r1;
        return this;
    }

    public BDA$BDABuilder e(String r1) {
        this.a = r1;
        return this;
    }
}
