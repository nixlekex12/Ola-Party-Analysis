package com.yy.hiyo.cp.base.bean.cpmicprivilege;

import biz.UserInfo;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @Nullable
    private UserInfo a;

    @Nullable
    private UserInfo b;
    private int c;
    private long d;

    public b() {
    }

    public final long a() {
        return this.d;
    }

    public final int b() {
        return this.c;
    }

    @Nullable
    public final UserInfo c() {
        return this.b;
    }

    @Nullable
    public final UserInfo d() {
        return this.a;
    }

    public final void e(long r1) {
        this.d = r1;
    }

    public final void f(int r1) {
        this.c = r1;
    }

    public final void g(@Nullable UserInfo r1) {
        this.b = r1;
    }

    public final void h(@Nullable UserInfo r1) {
        this.a = r1;
    }
}
