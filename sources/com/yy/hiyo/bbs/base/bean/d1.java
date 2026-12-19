package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d1 {

    @NotNull
    private final String a;

    private d1(String r1) {
        this.a = r1;
    }

    public /* synthetic */ d1(String r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
