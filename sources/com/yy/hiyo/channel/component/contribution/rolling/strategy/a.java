package com.yy.hiyo.channel.component.contribution.rolling.strategy;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.g0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class a extends d {

    @NotNull
    private final Direction a;

    @Nullable
    private int[] b;

    @Nullable
    private int[] c;

    @Nullable
    private int[] d;

    @Nullable
    private int[] e;

    @Nullable
    private List<? extends Collection<Character>> f;
    private boolean g;

    public a(@NotNull Direction r2) {
        Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION);
        this.a = r2;
        this.g = true;
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.d, com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    @NotNull
    public Pair<List<Character>, Direction> a(@NotNull CharSequence r15, @NotNull CharSequence r16, int r17, @NotNull List<? extends Collection<Character>> r18) {
        Intrinsics.checkNotNullParameter(r15, "sourceText");
        Intrinsics.checkNotNullParameter(r16, "targetText");
        Intrinsics.checkNotNullParameter(r18, "charPool");
        int[] r1 = this.b;
        int[] r2 = this.c;
        int[] r3 = this.d;
        int[] r4 = this.e;
        List<? extends Collection<Character>> r5 = this.f;
        if (r3 == null) goto L32;
        if (r4 == null) goto L32;
        if (r5 == null) goto L32;
        if (r1 == null) goto L32;
        if (r2 == null) goto L32;
        Collection<Character> r6 = r5.get(r17);
        ArrayList r7 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
        int r9 = 0;
    L9:
        boolean r11 = true;
        if (r8.hasNext() == false) goto L21;
        Object r10 = r8.next();
        int r12 = r9 + 1;
        if (r9 >= 0) goto L14;
        r.v();
    L14:
        ((Character) r10).charValue();
        if (r9 > 0) goto L18;
        r11 = false;
    L18:
        if (r11 == false) goto L20;
        r7.add(r10);
    L20:
        r9 = r12;
        goto L9
    L21:
        int r13 = Math.abs(r3[r17] - r4[r17]) + 1;
        if (r1[r17] != (-1)) goto L24;
        Character r14 = (char) 0;
    L26:
        if (r2[r17] != (-1)) goto L28;
        Character r19 = (char) 0;
    L29:
        Pair<List<Character>, Integer> r0 = i(r7, Math.max(r1[r17], 0));
        return o.a(h(r0.component1(), r13, r0.component2().intValue(), r14, r19), j());
    L28:
        r19 = null;
        goto L29
    L24:
        r14 = null;
    L32:
        throw new IllegalStateException("CarryBitStrategy is in a illegal state, check it's lifecycle");
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.d, com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    public void b() {
        this.d = null;
        this.e = null;
        this.f = null;
        this.b = null;
        this.c = null;
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.d, com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    public void c(@NotNull CharSequence r18, @NotNull CharSequence r19, @NotNull List<? extends Collection<Character>> r20) {
        Intrinsics.checkNotNullParameter(r18, "sourceText");
        Intrinsics.checkNotNullParameter(r19, "targetText");
        Intrinsics.checkNotNullParameter(r20, "charPool");
        if (r18.length() >= 10) goto L45;
        if (r19.length() >= 10) goto L45;
        int r3 = Math.max(r18.length(), r19.length());
        int[] r5 = new int[r3];
        int[] r6 = new int[r3];
        int[] r7 = new int[r3];
        ArrayList r8 = new ArrayList();
        Iterator<Integer> r10 = l.o(0, r3).iterator();
    L8:
        if (r10.hasNext() == false) goto L34;
        int r11 = ((g0) r10).nextInt();
        int r13 = r11 - r3;
        int r14 = r18.length() + r13;
        int r15 = r13 + r19.length();
        if (r14 < 0) goto L12;
        char r16 = r18.charAt(r14);
    L13:
        if (r15 < 0) goto L15;
        char r17 = r19.charAt(r15);
    L16:
        Iterator<T> r110 = r20.iterator();
    L18:
        if (r110.hasNext() == false) goto L28;
        Object r111 = r110.next();
        Collection r9 = (Collection) r111;
        if (r9.contains(Character.valueOf(r16)) == true) goto L22;
    L24:
        boolean r12 = false;
    L25:
        if (r12 == false) goto L18;
    L29:
        Collection r21 = (Collection) r111;
        if (r21 == null) goto L33;
        r8.add(r21);
        r5[r11] = Math.max(r.l0(r21, Character.valueOf(r16)) - 1, -1);
        r6[r11] = Math.max(r.l0(r21, Character.valueOf(r17)) - 1, -1);
        r7[r11] = r21.size() - 1;
        goto L8
    L33:
        throw new IllegalStateException("the char " + r16 + " or " + r17 + " cannot be found in the charPool,please addCharOrder() before use");
    L22:
        if (r9.contains(Character.valueOf(r17)) == false) goto L24;
        r12 = true;
        goto L25
    L28:
        r111 = null;
        goto L29
    L15:
        r17 = 0;
        goto L16
    L12:
        r16 = 0;
        goto L13
    L34:
        int[] r1 = new int[r3];
        int[] r2 = new int[r3];
        Iterator<Integer> r4 = l.o(0, r3).iterator();
        int r22 = 0;
        int r112 = 0;
        int r113 = 0;
    L36:
        if (r4.hasNext() == false) goto L38;
        int r114 = ((g0) r4).nextInt();
        r22 = (r22 * r113) + Math.max(r5[r114], 0);
        r112 = Math.max(r6[r114], 0) + (r113 * r112);
        r113 = r7[r114];
        r1[r114] = r22;
        r2[r114] = r112;
        goto L36
    L38:
        this.b = r5;
        this.c = r6;
        this.d = r1;
        this.e = r2;
        this.f = r8;
        if (r22 >= r112) goto L41;
        boolean r23 = true;
    L42:
        this.g = r23;
        return;
    L41:
        r23 = false;
    L45:
        throw new IllegalStateException("your text is too long, it may overflow the integer calculation. please use other animation strategy.");
    }

    @Override // com.yy.hiyo.channel.component.contribution.rolling.strategy.d, com.yy.hiyo.channel.component.contribution.rolling.strategy.b
    @NotNull
    public com.yy.hiyo.channel.component.contribution.rolling.b d(@NotNull com.yy.hiyo.channel.component.contribution.rolling.c r11, int r12, @NotNull List<? extends List<Character>> r13, int r14) {
        Intrinsics.checkNotNullParameter(r11, "previousProgress");
        Intrinsics.checkNotNullParameter(r13, "columns");
        boolean r1 = true;
        if (r12 == (r13.size() - 1)) goto L5;
        int[] r0 = this.b;
        List<? extends Collection<Character>> r2 = this.f;
        if (r0 == null) goto L28;
        if (r2 == null) goto L28;
        int r15 = r12 + 1;
        int r16 = Math.max(r0[r15], 0);
        int r17 = r2.get(r15).size() - 1;
        int r3 = r11.a();
        boolean r4 = this.g;
        if (r4 == false) goto L12;
        int r5 = r3 + r16;
    L13:
        int r6 = r5 / r17;
        if (r4 == false) goto L19;
        if ((((r3 + r16) + 1) % r17) == 0) goto L23;
    L21:
        r1 = false;
    L23:
        if (r1 == false) goto L25;
        com.yy.hiyo.channel.component.contribution.rolling.b r18 = new com.yy.hiyo.channel.component.contribution.rolling.b(r6, r11.b(), r11.c());
    L26:
        return r18;
    L25:
        r18 = new com.yy.hiyo.channel.component.contribution.rolling.b(r6, 0.0d, r11.c());
        goto L26
    L19:
        if (((r3 - r16) % r17) != 0) goto L21;
    L12:
        r5 = ((r3 - r16) - 1) + r17;
    L28:
        return super.d(r11, r12, r13, r14);
    L5:
        return super.d(r11, r12, r13, r14);
    }

    @NotNull
    public List<Character> h(@NotNull List<Character> r2, int r3, int r4, @Nullable Character r5, @Nullable Character r6) {
        Intrinsics.checkNotNullParameter(r2, "rawList");
        return new com.yy.hiyo.channel.component.contribution.rolling.util.b(new com.yy.hiyo.channel.component.contribution.rolling.util.a(r2, r3, r4), r5, r6);
    }

    @NotNull
    public Pair<List<Character>, Integer> i(@NotNull List<Character> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "orderList");
        if (this.g == false) goto L6;
        return o.a(r2, Integer.valueOf(r3));
    L6:
        return o.a(r.P(r2), Integer.valueOf((r2.size() - 1) - r3));
    }

    @NotNull
    public Direction j() {
        return this.a;
    }
}
