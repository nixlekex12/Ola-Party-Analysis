package com.yy.hiyo.bbs.bussiness.post.postdetail.bean;

import com.yy.hiyo.bbs.base.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postdetail.base.a b;
    private long c;

    private c(String r1, com.yy.hiyo.bbs.bussiness.post.postdetail.base.a r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ c(String r1, com.yy.hiyo.bbs.bussiness.post.postdetail.base.a r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    @NotNull
    public String a() {
        if (this.c <= 0) goto L7;
        return this.a + ' ' + f.a.a(Long.valueOf(this.c));
    L7:
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.post.postdetail.base.a b() {
        return this.b;
    }

    public final void c(long r1) {
        this.c = r1;
    }
}
