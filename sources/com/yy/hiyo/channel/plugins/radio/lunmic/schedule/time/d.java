package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time;

import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.channel.plugins.radio.lunmic.service.AnchorScheduleUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.data.d a;

    @NotNull
    private final List<AnchorScheduleInfo> b;

    @Nullable
    private final AnchorScheduleInfo c;
    private final boolean d;
    private final boolean e;

    @NotNull
    private final List<ScheduleTimeItem> f;

    @NotNull
    private final List<ScheduleTimeItem> g;
    private final long h;

    public d(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.data.d r2, @NotNull List<AnchorScheduleInfo> r3, @Nullable AnchorScheduleInfo r4, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "scheduleDay");
        Intrinsics.checkNotNullParameter(r3, "todayAnchors");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = System.currentTimeMillis() / ((long) 1000);
    }

    private final ScheduleTimeItem b(int r12) {
        AnchorScheduleUtils r0 = AnchorScheduleUtils.a;
        com.yy.hiyo.channel.plugins.radio.lunmic.data.e r1 = r0.h(this.a.c(), r12);
        SelectState r2 = SelectState.NONE;
        AnchorScheduleInfo r3 = this.c;
        Object r4 = null;
        boolean r5 = false;
        if (r3 != null) goto L5;
        Boolean r6 = null;
    L14:
        if (Intrinsics.c(r6, Boolean.TRUE) == true) goto L27;
        Iterator<T> r7 = this.g.iterator();
    L17:
        if (r7.hasNext() == false) goto L21;
        Object r8 = r7.next();
        if (AnchorScheduleUtils.a.l(((ScheduleTimeItem) r8).getTimeSection(), r1) == false) goto L17;
    L22:
        if (r8 == null) goto L24;
        boolean r9 = true;
    L25:
        r6 = Boolean.valueOf(r9);
        goto L27
    L24:
        r9 = false;
        goto L25
    L21:
        r8 = null;
    L27:
        if (Intrinsics.c(r6, Boolean.TRUE) == false) goto L30;
        r2 = SelectState.SELECTED;
    L52:
        return new ScheduleTimeItem(r12, r1, r2);
    L30:
        if (r1.b() >= this.h) goto L32;
        boolean r10 = true;
    L33:
        if (r10 == true) goto L49;
        Iterator<T> r11 = this.b.iterator();
    L36:
        if (r11.hasNext() == false) goto L46;
        Object r13 = r11.next();
        AnchorScheduleInfo r14 = (AnchorScheduleInfo) r13;
        AnchorScheduleUtils r15 = AnchorScheduleUtils.a;
        if (r15.l(r14.getTimeSection(), r1) == false) goto L40;
    L43:
        boolean r16 = true;
    L44:
        if (r16 == false) goto L36;
        r4 = r13;
        goto L46
    L40:
        if (r15.k(r1, r14.getTimeSection()) == true) goto L43;
        r16 = false;
    L46:
        if (r4 == null) goto L48;
        r5 = true;
    L48:
        r10 = r5;
    L49:
        if (r10 == false) goto L52;
        r2 = SelectState.DISABLE;
        goto L52
    L32:
        r10 = false;
        goto L33
    L5:
        if (r0.l(r3.getTimeSection(), r1) == false) goto L7;
    L10:
        boolean r17 = true;
    L11:
        r6 = Boolean.valueOf(r17);
        goto L14
    L7:
        if (r0.k(r1, r3.getTimeSection()) == true) goto L10;
        r17 = false;
        goto L11
    }

    public final void a(@NotNull List<ScheduleTimeItem> r7) {
        Intrinsics.checkNotNullParameter(r7, "list");
        this.g.addAll(r7);
        if ((!this.f.isEmpty()) == false) goto L18;
        Iterator<T> r8 = this.g.iterator();
    L6:
        if (r8.hasNext() == false) goto L27;
        ScheduleTimeItem r0 = (ScheduleTimeItem) r8.next();
        Iterator<T> r1 = this.f.iterator();
    L9:
        if (r1.hasNext() == false) goto L13;
        Object r2 = r1.next();
        if (AnchorScheduleUtils.a.l(r0.getTimeSection(), ((ScheduleTimeItem) r2).getTimeSection()) == false) goto L9;
    L14:
        ScheduleTimeItem r3 = (ScheduleTimeItem) r2;
        if (r3 == null) goto L6;
        r3.setState(SelectState.SELECTED);
        goto L6
    L13:
        r2 = null;
        goto L14
    L27:
        return;
    }

    public final boolean c() {
        return this.e;
    }

    public final boolean d() {
        return this.d;
    }

    @Nullable
    public final AnchorScheduleInfo e() {
        return this.c;
    }

    @NotNull
    public final List<ScheduleTimeItem> f() {
        if (this.f.isEmpty() == false) goto L9;
        int r0 = 0;
    L6:
        if (r0 >= 48) goto L9;
        ScheduleTimeItem r1 = b(r0);
        this.f.add(r1);
        r0 = r0 + 1;
    L9:
        return this.f;
    }

    @NotNull
    public final String g() {
        return this.a.b();
    }
}
