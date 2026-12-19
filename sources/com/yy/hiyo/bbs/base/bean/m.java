package com.yy.hiyo.bbs.base.bean;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements o {

    @NotNull
    private final UserInfoKS a;

    @NotNull
    private final String b;
    private final long c;

    @NotNull
    private final String d;
    private final boolean e;
    private final boolean f;

    public m(@NotNull UserInfoKS r2, @NotNull String r3, long r4, @NotNull String r6, boolean r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r2, "user");
        Intrinsics.checkNotNullParameter(r3, "reason");
        Intrinsics.checkNotNullParameter(r6, "token");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
    }

    public /* synthetic */ m(UserInfoKS r11, String r12, long r13, String r15, boolean r16, boolean r17, int r18, DefaultConstructorMarker r19) {
        if ((r18 & 16) == 0) goto L5;
        boolean r8 = false;
    L7:
        if ((r18 & 32) == 0) goto L9;
        boolean r9 = false;
    L10:
        this(r11, r12, r13, r15, r8, r9);
        return;
    L9:
        r9 = r17;
        goto L10
    L5:
        r8 = r16;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public UserInfoKS a() {
        return this.a;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public boolean b() {
        return this.f;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public boolean c() {
        return this.e;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public String getReason() {
        return this.b;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    @NotNull
    public String getToken() {
        return this.d;
    }

    @Override // com.yy.hiyo.bbs.base.bean.o
    public long getType() {
        return this.c;
    }
}
