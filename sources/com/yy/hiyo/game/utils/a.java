package com.yy.hiyo.game.utils;

import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final int a() {
        return l.l(new IntRange(16000, 21000), Random.Default);
    }
}
