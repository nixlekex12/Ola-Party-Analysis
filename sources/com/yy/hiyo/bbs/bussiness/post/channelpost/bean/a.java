package com.yy.hiyo.bbs.bussiness.post.channelpost.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    @NotNull
    private String a;
    private boolean b;

    private a() {
        this.a = "";
    }

    public /* synthetic */ a(DefaultConstructorMarker r1) {
        this();
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void b(boolean r1) {
        this.b = r1;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
