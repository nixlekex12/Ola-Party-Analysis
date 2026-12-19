package com.yy.hiyo.channel.component.contribution.rolling.strategy;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class NonZeroFirstStrategy implements b {

    @NotNull
    private final b a;
    private boolean b;
    private boolean c;

    public NonZeroFirstStrategy(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "strategy");
        this.a = r2;
        this.b = true;
        this.c = true;
    }

    private final int e(List<Character> r5) {
        Iterator<Character> r6 = r5.iterator();
        int r0 = 0;
    L4:
        if (r6.hasNext() == false) goto L11;
        int r1 = r0 + 1;
        char r2 = r6.next().charValue();
        if (r2 == '0') goto L7;
        if (r2 != 0) goto L16;
        r0 = r1;
        goto L4
    L16:
        return -1;
    L7:
        return r0;
    L11:
        return -1;
    }

    private final int f(List<Character> r5) {
        ListIterator<Character> r0 = r5.listIterator(r5.size());
        int r6 = r5.size();
    L4:
        if (r0.hasPrevious() == false) goto L9;
        char r1 = r0.previous().charValue();
        r6 = r6 - 1;
        if (r1 == '0') goto L7;
        if (r1 == 0) goto L4;
    L7:
        return r6;
    L9:
        return -1;
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    @NotNull
    public Pair<List<Character>, Direction> a(@NotNull CharSequence r24, @NotNull CharSequence r25, int r26, @NotNull List<? extends Collection<Character>> r27) {
        Intrinsics.checkNotNullParameter(r24, "sourceText");
        Intrinsics.checkNotNullParameter(r25, "targetText");
        Intrinsics.checkNotNullParameter(r27, "charPool");
        Pair<List<Character>, Direction> r4 = this.a.a(r24, r25, r26, r27);
        List<Character> r7 = r4.component1();
        Direction r5 = r4.component2();
        int r1 = Math.max(r24.length(), r25.length());
        final int r2 = e(r7);
        final int r6 = f(r7);
        if (this.b == false) goto L8;
        if (r2 == (-1)) goto L8;
        if (r26 == (r1 - 1)) goto L8;
        boolean r15 = true;
    L10:
        if (this.c == false) goto L15;
        if (r6 == (-1)) goto L15;
        if (r26 == (r1 - 1)) goto L15;
        boolean r3 = true;
    L16:
        if (r15 == false) goto L19;
        if (r3 == false) goto L19;
        List<Character> r8 = new com.yy.hiyo.channel.component.contribution.rolling.util.c(r7, (char) 0, (char) 0, new NonZeroFirstStrategy$findCharOrder$replaceList$1(r2), new NonZeroFirstStrategy$findCharOrder$replaceList$2(r6));
    L24:
        if (r15 == false) goto L27;
        if (r3 == false) goto L27;
        com.yy.hiyo.channel.component.contribution.rolling.util.a r9 = new com.yy.hiyo.channel.component.contribution.rolling.util.a(r8, (r6 - r2) + 1, r2);
    L29:
        r8 = r9;
    L33:
        return o.a(r8, r5);
    L27:
        if (r15 == false) goto L30;
        r9 = new com.yy.hiyo.channel.component.contribution.rolling.util.a(r8, r8.size() - r2, r2);
        goto L29
    L30:
        if (r3 == false) goto L33;
        r9 = new com.yy.hiyo.channel.component.contribution.rolling.util.a(r8, r6 + 1, 0, 4, null);
    L19:
        if (r15 == false) goto L21;
        r8 = new com.yy.hiyo.channel.component.contribution.rolling.util.c(r7, (char) 0, null, new NonZeroFirstStrategy$findCharOrder$replaceList$3(r2), new NonZeroFirstStrategy$findCharOrder$replaceList$4(r6), 4, null);
        goto L24
    L21:
        if (r3 == false) goto L23;
        r8 = new com.yy.hiyo.channel.component.contribution.rolling.util.c(r7, null, (char) 0, new NonZeroFirstStrategy$findCharOrder$replaceList$5(r2), new NonZeroFirstStrategy$findCharOrder$replaceList$6(r6), 2, null);
        goto L24
    L23:
        r8 = r7;
    L15:
        this.c = false;
        r3 = false;
    L8:
        this.b = false;
        r15 = false;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    public void b() {
        this.a.b();
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    public void c(@NotNull CharSequence r2, @NotNull CharSequence r3, @NotNull List<? extends Collection<Character>> r4) {
        Intrinsics.checkNotNullParameter(r2, "sourceText");
        Intrinsics.checkNotNullParameter(r3, "targetText");
        Intrinsics.checkNotNullParameter(r4, "charPool");
        this.a.c(r2, r3, r4);
        this.b = true;
        this.c = true;
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    @NotNull
    public com.yy.hiyo.channel.component.contribution.rolling.b d(@NotNull com.yy.hiyo.channel.component.contribution.rolling.c r2, int r3, @NotNull List<? extends List<Character>> r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "previousProgress");
        Intrinsics.checkNotNullParameter(r4, "columns");
        return this.a.d(r2, r3, r4, r5);
    }
}
