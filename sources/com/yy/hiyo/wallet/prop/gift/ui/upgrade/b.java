package com.yy.hiyo.wallet.prop.gift.ui.upgrade;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.d;
import com.yy.hiyo.wallet.base.revenue.gift.bean.e;
import com.yy.hiyo.wallet.base.revenue.gift.bean.n;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends e implements Comparable<b> {
    private final long b;

    @NotNull
    private String c;

    public b(@NotNull d r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "result");
        super(r2);
        this.b = r3;
        GiftItemInfo r4 = r2.p();
        if (r4 == null) goto L8;
        com.yy.hiyo.wallet.base.revenue.gift.bean.b r5 = r4.getAmbienceInfo();
        if (r5 == null) goto L8;
        String r6 = r5.b();
        if (r6 == null) goto L8;
    L9:
        this.c = r6;
        return;
    L8:
        r6 = "";
        goto L9
    }

    public int b(@NotNull b r5) {
        Intrinsics.checkNotNullParameter(r5, "other");
        return Intrinsics.i(this.b, r5.b);
    }

    @NotNull
    public final String c() {
        StringBuilder r0 = new StringBuilder();
        r0.append(a().r());
        r0.append('-');
        return r0.toString();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(b r1) {
        return b(r1);
    }

    @NotNull
    public final Pair<Integer, String> d(int r12, int r13) {
        int r0 = r12 + r13;
        GiftItemInfo r1 = a().p();
        if (r1 == null) goto L7;
        com.yy.hiyo.wallet.base.revenue.gift.bean.b r2 = r1.getAmbienceInfo();
        if (r2 == null) goto L7;
        List<n> r3 = r2.c();
    L9:
        if (r3 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        String r5 = "";
        if (r4 == false) goto L28;
        GiftItemInfo r6 = a().p();
        if (r6 == null) goto L26;
        com.yy.hiyo.wallet.base.revenue.gift.bean.b r7 = r6.getAmbienceInfo();
        if (r7 == null) goto L26;
        String r8 = r7.e();
        if (r8 == null) goto L26;
        r5 = r8;
    L26:
        return new Pair(1, r5);
    L28:
        if (r13 >= ((n) r.t0(r3)).a()) goto L31;
        r12 = r0;
    L31:
        Iterator<T> r14 = r3.iterator();
        String r9 = "";
        int r10 = 1;
    L33:
        if (r14.hasNext() == false) goto L43;
        n r11 = (n) r14.next();
        long r15 = r11.a();
        if ((r10 + 1) <= r15) goto L37;
    L39:
        boolean r16 = false;
    L40:
        if (r16 == false) goto L33;
        r10 = (int) r11.a();
        r9 = r11.getSvga();
        goto L33
    L37:
        if (r15 > r12) goto L39;
        r16 = true;
        goto L40
    L43:
        if (CommonExtensionsKt.k(r9) == true) goto L45;
        Integer r17 = Integer.valueOf(r10);
        GiftItemInfo r18 = a().p();
        if (r18 == null) goto L55;
        com.yy.hiyo.wallet.base.revenue.gift.bean.b r19 = r18.getAmbienceInfo();
        if (r19 == null) goto L55;
        String r20 = r19.e();
        if (r20 == null) goto L55;
        r5 = r20;
    L55:
        return new Pair(r17, r5);
    L45:
        return new Pair(Integer.valueOf(r10), r9);
    L11:
        if (r3.isEmpty() == true) goto L14;
        r4 = false;
    L7:
        r3 = null;
        goto L9
    }

    @NotNull
    public final String e() {
        return this.c;
    }
}
