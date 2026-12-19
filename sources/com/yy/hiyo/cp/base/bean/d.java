package com.yy.hiyo.cp.base.bean;

import biz.UserInfo;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @Nullable
    private UserInfo a;

    @Nullable
    private UserInfo b;
    private long c;

    public d() {
    }

    public final long a() {
        return this.c;
    }

    @Nullable
    public final UserInfo b() {
        return this.b;
    }

    @Nullable
    public final UserInfo c() {
        return this.a;
    }

    public final void d(long r1) {
        this.c = r1;
    }

    public final void e(@Nullable UserInfo r1) {
        this.b = r1;
    }

    public final void f(@Nullable UserInfo r1) {
        this.a = r1;
    }
}
