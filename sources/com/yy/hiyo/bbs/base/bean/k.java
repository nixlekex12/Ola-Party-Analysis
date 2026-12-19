package com.yy.hiyo.bbs.base.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements o {

    @NotNull
    private final List<BasePostInfo> a;

    @NotNull
    private final UserInfoKS b;

    @NotNull
    private final String c;
    private final long d;

    @NotNull
    private final String e;
    private final boolean f;
    private final boolean g;

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull List<? extends BasePostInfo> r2, @NotNull UserInfoKS r3, @NotNull String r4, long r5, @NotNull String r7, boolean r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r2, "posts");
        Intrinsics.checkNotNullParameter(r3, "user");
        Intrinsics.checkNotNullParameter(r4, "reason");
        Intrinsics.checkNotNullParameter(r7, "token");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r9;
    }

    public /* synthetic */ k(List r12, UserInfoKS r13, String r14, long r15, String r17, boolean r18, boolean r19, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 32) == 0) goto L5;
        boolean r9 = false;
    L7:
        if ((r20 & 64) == 0) goto L9;
        boolean r10 = false;
    L10:
        this(r12, r13, r14, r15, r17, r9, r10);
        return;
    L9:
        r10 = r19;
        goto L10
    L5:
        r9 = r18;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public UserInfoKS a() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public boolean b() {
        return this.g;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public boolean c() {
        return this.f;
    }

    @NotNull
    public final List<BasePostInfo> d() {
        return this.a;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public String getReason() {
        return this.c;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public String getToken() {
        return this.e;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public long getType() {
        return this.d;
    }
}
