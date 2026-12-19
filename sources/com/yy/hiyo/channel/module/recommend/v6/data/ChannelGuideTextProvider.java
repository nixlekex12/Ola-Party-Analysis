package com.yy.hiyo.channel.module.recommend.v6.data;

import android.util.SparseArray;
import kotlin.j;
import kotlin.k;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelGuideTextProvider {

    @NotNull
    public static final ChannelGuideTextProvider a = null;

    @NotNull
    private static final j b = null;

    static {
        a = new ChannelGuideTextProvider();
        b = k.b(ChannelGuideTextProvider$textMap$2.INSTANCE);
    }

    private ChannelGuideTextProvider() {
    }

    private final SparseArray<Integer[]> b() {
        return (SparseArray) b.getValue();
    }

    public final int a(int r3) {
        Integer[] r4 = b().get(r3);
        if (r4 != null) goto L6;
        r4 = b().get(8);
    L6:
        return r4[Random.Default.nextInt(r4.length)].intValue();
    }
}
