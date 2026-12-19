package com.yy.hiyo.bbs.base.bean.postinfo;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @Nullable
    private List<? extends BasePostInfo> a;

    @Nullable
    private String b;

    @Nullable
    private String c;
    private int d;
    private int e;

    public a(@Nullable List<? extends BasePostInfo> r1, @Nullable String r2, @Nullable String r3, int r4, int r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public /* synthetic */ a(List r7, String r8, String r9, int r10, int r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 8) == 0) goto L5;
        int r4 = 1;
    L7:
        if ((r12 & 16) == 0) goto L9;
        int r5 = 0;
    L10:
        this(r7, r8, r9, r4, r5);
        return;
    L9:
        r5 = r11;
        goto L10
    L5:
        r4 = r10;
        goto L7
    }

    public final int a() {
        return this.e;
    }

    @Nullable
    public final List<BasePostInfo> b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    @Nullable
    public final String d() {
        return this.b;
    }

    @Nullable
    public final String e() {
        return this.c;
    }
}
