package com.yy.hiyo.channel.component.roompush.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class a implements Comparable<a> {
    private int a;
    private int b;

    public a() {
    }

    public int a(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "other");
        return r2.a - this.a;
    }

    public final int b() {
        return this.b;
    }

    public final void c(int r1) {
        this.a = r1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a r1) {
        return a(r1);
    }

    public final void d(int r1) {
        this.b = r1;
    }
}
