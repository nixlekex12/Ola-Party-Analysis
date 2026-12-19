package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import com.yy.hiyo.channel.base.bean.LocalSeatPatternBean;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.base.service.z0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class j implements h1 {
    private final /* synthetic */ h1 a;

    @NotNull
    private final List<m1> b;

    @NotNull
    private final List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> c;

    @NotNull
    private final List<WeakReference<j1>> d;

    public j(@NotNull h1 r2) {
        Intrinsics.checkNotNullParameter(r2, "innerSeatService");
        this.a = r2;
        this.b = new ArrayList(8);
        this.c = new ArrayList(8);
        this.d = new CopyOnWriteArrayList();
    }

    private final m1 b(long r6) {
        Iterator<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a r1 = r0.next();
        if (r1.e().b != r6) goto L4;
        return r1.e();
    L9:
        return null;
    }

    private final void c() {
        Iterator<WeakReference<j1>> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        j1 r1 = r0.next().get();
        if (r1 == null) goto L4;
        r1.onSeatUpdate(this.b);
        goto L4
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<m1> Af() {
        return this.a.Af();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void B4(int r2, @Nullable com.yy.base.callback.a<Boolean> r3) {
        this.a.B4(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<m1> E() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public int Eb(long r2) {
        return this.a.Eb(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<Long> Ee() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.c.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a) r1.next()).e().c));
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void F2(boolean r2, int r3, @Nullable z0 r4) {
        this.a.F2(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void F7(@NotNull com.yy.hiyo.channel.base.service.d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean Fa(long r1) {
        if (b(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public long H(long r2) {
        return this.a.H(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean I2() {
        return this.a.I2();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean M4(long r2) {
        return this.a.M4(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void N2(int r2, @Nullable com.yy.base.callback.a<Boolean> r3) {
        this.a.N2(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Q6(@NotNull j1 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean Qe() {
        return this.a.Qe();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Sb(int r2) {
        this.a.Sb(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean T9() {
        return this.a.T9();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void U1(@NotNull List<? extends m1> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.a.U1(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean W8() {
        return this.a.W8();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean X1(long r2) {
        return this.a.X1(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Yb(@Nullable com.yy.base.callback.a<Boolean> r2) {
        this.a.Yb(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<LocalSeatPatternBean> Z0() {
        return this.a.Z0();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void Z1(int r2, long r3, @Nullable z0 r5) {
        this.a.Z1(r2, r3, r5);
    }

    @NotNull
    public final List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> a() {
        return this.c;
    }

    public final void d(@NotNull List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> r3, @NotNull List<com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a> r4) {
        Intrinsics.checkNotNullParameter(r3, "ownSideSeats");
        Intrinsics.checkNotNullParameter(r4, "otherSideSeats");
        this.c.clear();
        this.c.addAll(r3);
        this.c.addAll(r4);
        this.b.clear();
        Iterator<T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a r0 = (com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a) r5.next();
        this.b.add(r0.e());
        goto L4
    L6:
        Iterator<T> r6 = r4.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a r7 = (com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a) r6.next();
        this.b.add(r7.e());
        goto L8
    L10:
        c();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<Long> d6() {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.c.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(Long.valueOf(((com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a) r1.next()).e().b));
        goto L4
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean dc() {
        return this.a.dc();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean ea() {
        return this.a.ea();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean eg() {
        return this.a.eg();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void f2(long r2, @Nullable z0 r4) {
        this.a.f2(r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public SeatData g6() {
        return this.a.g6();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean mg(int r2) {
        return this.a.mg(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void o2(@Nullable j1 r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<WeakReference<j1>> r0 = this.d.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        if (r0.next().get() != r3) goto L6;
        return;
    L10:
        this.d.add(new WeakReference(r3));
        r3.onSeatUpdate(this.b);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void pg(boolean r2) {
        this.a.pg(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void q5(@NotNull String r2, boolean r3, @Nullable com.yy.base.callback.a<Integer> r4) {
        Intrinsics.checkNotNullParameter(r2, "plzId");
        this.a.q5(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public int qf() {
        return this.a.qf();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    @NotNull
    public List<m1> rb() {
        return this.a.rb();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void tc(int r2, @Nullable com.yy.base.callback.a<Boolean> r3) {
        this.a.tc(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void te() {
        this.a.te();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean u(int r2) {
        return this.a.u(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public boolean w5(long r2) {
        return this.a.w5(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void w6() {
        this.a.w6();
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void z(@Nullable List<? extends m1> r2, boolean r3) {
        this.a.z(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.h1
    public void zc(int r2, @Nullable com.yy.base.callback.a<w1> r3) {
        this.a.zc(r2, r3);
    }
}
