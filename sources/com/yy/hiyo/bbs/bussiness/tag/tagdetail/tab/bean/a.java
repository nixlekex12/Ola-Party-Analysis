package com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b a;

    @NotNull
    private final String b;

    @NotNull
    private final TagDetailTabId c;

    public a(@NotNull com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b r2, @NotNull String r3, @NotNull TagDetailTabId r4) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "title");
        Intrinsics.checkNotNullParameter(r4, "id");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final TagDetailTabId a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.tagdetail.tab.b c() {
        return this.a;
    }
}
