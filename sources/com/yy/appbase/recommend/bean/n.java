package com.yy.appbase.recommend.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class n extends g {

    @NotNull
    private final String a;
    private int b;
    private int c;
    private int d;

    public n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(r2);
        this.a = r2;
        this.b = 2;
        this.d = -1;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.d;
    }

    public final void d(int r1) {
        this.c = r1;
    }

    public final void e(int r1) {
        this.b = r1;
    }

    public final void f(int r1) {
        this.d = r1;
    }

    @Override // com.yy.appbase.recommend.bean.g, com.yy.appbase.recommend.bean.c
    @NotNull
    public String getId() {
        return this.a;
    }

    @Override // com.yy.appbase.recommend.bean.g, com.yy.appbase.recommend.bean.c
    @NotNull
    public String toString() {
        return "Channel(id='" + getId() + "', ownerNick='" + getOwnerNick() + "', ownerAvatar=" + getOwnerAvatar() + ", ownerUid=" + getOwnerUid() + ", gid=" + getGid() + ", gender=" + this.b + ", age=" + this.c + ", distance=" + getDistance() + ", status=" + this.d + ')';
    }
}
