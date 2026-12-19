package com.yy.hiyo.channel.component.contribution.rolling.strategy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class c extends d {
    public c() {
    }

    private final <T> List<T> h(Iterable<? extends T> r6, int r7, int r8) {
        ArrayList r0 = new ArrayList();
        Iterator<? extends T> r9 = r6.iterator();
        int r2 = 0;
    L4:
        if (r9.hasNext() == false) goto L15;
        T r3 = r9.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        if (r7 > r2) goto L11;
        if (r2 > r8) goto L11;
        boolean r5 = true;
    L12:
        if (r5 == false) goto L14;
        r0.add(r3);
    L14:
        r2 = r4;
    L11:
        r5 = false;
        goto L12
    L15:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.d
    @NotNull
    public Pair<List<Character>, Direction> e(char r1, char r2, int r3, @Nullable Iterable<Character> r4) {
        if (r1 != r2) goto L6;
        List r5 = r.e(Character.valueOf(r2));
    L4:
        Direction r6 = Direction.SCROLL_DOWN;
    L12:
        return o.a(r5, r6);
    L6:
        if (r4 != null) goto L8;
        r5 = r.p(new Character[]{Character.valueOf(r1), Character.valueOf(r2)});
        goto L4
    L8:
        int r7 = r.l0(r4, Character.valueOf(r1));
        int r8 = r.l0(r4, Character.valueOf(r2));
        if (r7 >= r8) goto L11;
        r5 = h(r4, r7, r8);
        goto L4
    L11:
        r5 = r.P(h(r4, r8, r7));
        r6 = Direction.SCROLL_UP;
        goto L12
    }
}
