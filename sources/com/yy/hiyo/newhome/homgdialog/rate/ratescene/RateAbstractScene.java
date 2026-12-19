package com.yy.hiyo.newhome.homgdialog.rate.ratescene;

import com.yy.base.utils.s1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class RateAbstractScene {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    public RateAbstractScene() {
        this.a = kotlin.k.b(RateAbstractScene$ONE_DAY$2.INSTANCE);
        this.b = kotlin.k.b(RateAbstractScene$uid$2.INSTANCE);
    }

    public final long a() {
        return System.currentTimeMillis();
    }

    public final long b() {
        return a() - s1.m();
    }

    public final long c() {
        return ((Number) this.b.getValue()).longValue();
    }
}
