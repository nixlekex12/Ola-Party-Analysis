package com.yy.hiyo.channel.plugins.general.seat;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IndexedValue;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class c {

    @NotNull
    private com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @Nullable
    private com.yy.hiyo.channel.component.seat.i b;

    @NotNull
    private final List<SeatItem> c;

    public c(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "pageContext");
        this.a = r2;
        this.c = new ArrayList();
    }

    public static /* synthetic */ int a(SeatItem r0, SeatItem r1) {
        return h(r0, r1);
    }

    public static /* synthetic */ int b(SeatItem r0, SeatItem r1) {
        return j(r0, r1);
    }

    private static final int h(SeatItem r3, SeatItem r4) {
        if ((r3.ts() - r4.ts()) < 0) goto L6;
        return 1;
    L6:
        return -1;
    }

    private static final int j(SeatItem r5, SeatItem r6) {
        long r0 = r5.ts() - r6.ts();
        int r7 = r5.roleType - r6.roleType;
        if (r7 <= 0) goto L6;
        return -1;
    L6:
        if (r7 >= 0) goto L9;
        return 1;
    L9:
        if (r0 < 0) goto L11;
        return 1;
    L11:
        return -1;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> c() {
        return this.a;
    }

    public final int d(int r9) {
        com.yy.hiyo.channel.component.seat.i r0 = this.b;
        SeatItem r1 = null;
        if (r0 == null) goto L5;
        LiveData<List<SeatItem>> r2 = r0.U8();
    L6:
        if (r2 == null) goto L10;
        List<SeatItem> r3 = r2.f();
        if (r3 == null) goto L10;
        Integer r4 = Integer.valueOf(r3.size());
    L11:
        Intrinsics.e(r4);
        if (r4.intValue() <= r9) goto L27;
        List<SeatItem> r5 = r2.f();
        if (r5 == null) goto L16;
        r1 = r5.get(r9);
    L16:
        Iterator r10 = r.a1(this.c).iterator();
    L18:
        if (r10.hasNext() == false) goto L35;
        IndexedValue r6 = (IndexedValue) r10.next();
        boolean r7 = false;
        if (r1 == null) goto L24;
        if (((SeatItem) r6.b()).uid != r1.uid) goto L24;
        r7 = true;
    L24:
        if (r7 == false) goto L18;
        return r6.a();
    L35:
        return -1;
    L27:
        return -1;
    L10:
        r4 = null;
        goto L11
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public final List<SeatItem> e() {
        return this.c;
    }

    public final void f(@Nullable com.yy.hiyo.channel.component.seat.i r1) {
        this.b = r1;
    }

    @NotNull
    public final List<SeatItem> g(@NotNull List<SeatItem> r9) {
        Intrinsics.checkNotNullParameter(r9, "seatItems");
        if (com.yy.base.utils.r.f(r9) == true) goto L15;
        this.c.clear();
        List<SeatItem> r0 = this.c;
        ArrayList r1 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L6:
        if (r10.hasNext() == false) goto L13;
        Object r2 = r10.next();
        if (((SeatItem) r2).uid <= 0) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L6;
        r1.add(r2);
        goto L6
    L10:
        r3 = false;
        goto L11
    L13:
        r0.addAll(r1);
        r.z(this.c, new b());
    L15:
        return this.c;
    }

    @NotNull
    public final List<SeatItem> i(@NotNull List<SeatItem> r9) {
        Intrinsics.checkNotNullParameter(r9, "seatItems");
        if (com.yy.base.utils.r.f(r9) == true) goto L15;
        this.c.clear();
        List<SeatItem> r0 = this.c;
        ArrayList r1 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L6:
        if (r10.hasNext() == false) goto L13;
        Object r2 = r10.next();
        if (((SeatItem) r2).uid <= 0) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L6;
        r1.add(r2);
        goto L6
    L10:
        r3 = false;
        goto L11
    L13:
        r0.addAll(r1);
        r.z(this.c, new a());
    L15:
        return this.c;
    }
}
