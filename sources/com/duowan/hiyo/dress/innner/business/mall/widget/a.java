package com.duowan.hiyo.dress.innner.business.mall.widget;

import com.live.party.R;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.pk.b;
import com.yy.hiyo.channel.pk.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements e {

    @NotNull
    private final Function1<String, Unit> a;

    @Nullable
    private b b;

    @Nullable
    private Long c;
    private int d;
    private int e;

    /* JADX WARN: Multi-variable type inference failed */
    public a(long r2, @NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        this.a = r4;
        this.d = R.string.dress_product_limit_time_day;
        this.e = R.string.dress_product_limit_time;
        b(r2);
    }

    private final void b(long r10) {
        long r0 = s1.k() / ((long) 1000);
        if (r10 >= r0) goto L6;
        this.a.invoke("");
        return;
    L6:
        long r2 = s1.f.a(r10 - r0);
        if (r2 <= 0) goto L9;
        Function1<String, Unit> r11 = this.a;
        String r12 = x0.l(this.d, new Object[]{Long.valueOf(r2)});
        Intrinsics.checkNotNullExpressionValue(r12, "getString(limitDay, days)");
        r11.invoke(r12);
        return;
    L9:
        Long r3 = Long.valueOf(r10);
        this.c = r3;
        Intrinsics.e(r3);
        String r1 = s1.d(r3.longValue() - r0);
        Function1<String, Unit> r4 = this.a;
        String r5 = x0.l(this.e, new Object[]{r1});
        Intrinsics.checkNotNullExpressionValue(r5, "getString(limitTime, timeString)");
        r4.invoke(r5);
        b r6 = new b(this);
        this.b = r6;
        Intrinsics.e(r6);
        r6.h(r10);
    }

    @Override // com.yy.hiyo.channel.pk.e
    public void a(long r5) {
        Long r6 = this.c;
        Intrinsics.e(r6);
        String r7 = s1.d(r6.longValue() - (s1.k() / ((long) 1000)));
        Function1<String, Unit> r8 = this.a;
        String r9 = x0.l(R.string.dress_product_limit_time, new Object[]{r7});
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.dress…t_limit_time, timeString)");
        r8.invoke(r9);
    }

    public final void c() {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.i();
        return;
    }
}
