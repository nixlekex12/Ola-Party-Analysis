package com.yy.hiyo.channel.component.contribution.rolling.strategy;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class d implements b {
    public d() {
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    @NotNull
    public Pair<List<Character>, Direction> a(@NotNull CharSequence r4, @NotNull CharSequence r5, int r6, @NotNull List<? extends Collection<Character>> r7) {
        Intrinsics.checkNotNullParameter(r4, "sourceText");
        Intrinsics.checkNotNullParameter(r5, "targetText");
        Intrinsics.checkNotNullParameter(r7, "charPool");
        int r0 = Math.max(r4.length(), r5.length());
        int r1 = r0 - r4.length();
        int r2 = r0 - r5.length();
        char r3 = 0;
        if (r6 < r1) goto L5;
        char r8 = r4.charAt(r6 - r1);
    L6:
        if (r6 < r2) goto L9;
        r3 = r5.charAt(r6 - r2);
    L9:
        return f(r8, r3, r6, r7);
    L5:
        r8 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    public void b() {
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    public void c(@NotNull CharSequence r2, @NotNull CharSequence r3, @NotNull List<? extends Collection<Character>> r4) {
        Intrinsics.checkNotNullParameter(r2, "sourceText");
        Intrinsics.checkNotNullParameter(r3, "targetText");
        Intrinsics.checkNotNullParameter(r4, "charPool");
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    @NotNull
    public com.yy.hiyo.channel.component.contribution.rolling.b d(@NotNull com.yy.hiyo.channel.component.contribution.rolling.c r11, int r12, @NotNull List<? extends List<Character>> r13, int r14) {
        Intrinsics.checkNotNullParameter(r11, "previousProgress");
        Intrinsics.checkNotNullParameter(r13, "columns");
        int r15 = r13.size();
        List<Character> r16 = r13.get(r12);
        double r0 = g(r11, r12, r15, r16);
        double r17 = ((double) (r16.size() - 1)) * r11.c();
        int r3 = (int) r17;
        double r6 = 1.0d / r0;
        double r4 = 1.0d - r0;
        double r1 = r4 * r6;
        double r18 = r17 - ((double) r3);
        if (r18 < r4) goto L5;
        double r19 = (r18 * r6) - r1;
    L7:
        return new com.yy.hiyo.channel.component.contribution.rolling.b(r3, r19, r11.c());
    L5:
        r19 = 0.0d;
        goto L7
    }

    @NotNull
    public Pair<List<Character>, Direction> e(char r1, char r2, int r3, @Nullable Iterable<Character> r4) {
        return o.a(r.p(new Character[]{Character.valueOf(r1), Character.valueOf(r2)}), Direction.SCROLL_DOWN);
    }

    @NotNull
    public Pair<List<Character>, Direction> f(char r4, char r5, int r6, @NotNull List<? extends Collection<Character>> r7) {
        Intrinsics.checkNotNullParameter(r7, "charPool");
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L13;
        Object r0 = r8.next();
        Collection r1 = (Collection) r0;
        if (r1.contains(Character.valueOf(r4)) == true) goto L8;
    L10:
        boolean r2 = false;
    L11:
        if (r2 == false) goto L4;
    L15:
        return e(r4, r5, r6, (Collection) r0);
    L8:
        if (r1.contains(Character.valueOf(r5)) == false) goto L10;
        r2 = true;
        goto L11
    L13:
        r0 = null;
        goto L15
    }

    public double g(@NotNull com.yy.hiyo.channel.component.contribution.rolling.c r1, int r2, int r3, @NotNull List<Character> r4) {
        Intrinsics.checkNotNullParameter(r1, "previousProgress");
        Intrinsics.checkNotNullParameter(r4, "charList");
        return 1.0d;
    }
}
