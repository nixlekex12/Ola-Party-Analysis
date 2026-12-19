package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.weight.YYPlaceHolderView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public class l implements com.yy.hiyo.channel.component.seat.b {

    @Nullable
    private com.yy.hiyo.channel.component.seat.k.a a;

    @Nullable
    private k b;

    @Nullable
    private List<? extends SeatItem> c;
    private int d;

    @Nullable
    private com.yy.hiyo.channel.component.seat.i f;

    @Nullable
    private m g;

    public l(@Nullable com.yy.hiyo.channel.component.seat.k.a r1) {
        this.a = r1;
        this.d = 99;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r10) {
        HashMap r0 = new HashMap();
        int[] r1 = new int[2];
        List<? extends SeatItem> r2 = this.c;
        if (r2 == null) goto L20;
        Iterator<T> r3 = r2.iterator();
        int r4 = 0;
    L6:
        if (r3.hasNext() == false) goto L20;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L10;
        r.v();
    L10:
        SeatItem r7 = (SeatItem) r5;
        if (r7.hasUser() == false) goto L19;
        if (g(r4) == false) goto L19;
        k r8 = this.b;
        if (r8 == null) goto L19;
        AudioPkSeatItemView r9 = r8.r3(r4);
        if (r9 == null) goto L19;
        com.yy.weight.f.a.a(r9.getAvatar(), r10, r1);
        Point r11 = (Point) r0.put(Long.valueOf(r7.uid), new Point(r1[0], r1[1]));
    L19:
        r4 = r6;
    L20:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void P5(int r2, int r3, @Nullable String r4) {
        k r0 = this.b;
        if (r0 == null) goto L5;
        AudioPkSeatItemView r5 = r0.r3(r2);
    L6:
        if (r5 == null) goto L11;
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        r5.R3(r3, r4);
        return;
    L11:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r4) {
        List<? extends SeatItem> r0 = this.c;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L24;
        List<? extends SeatItem> r2 = this.c;
        if (r2 == null) goto L13;
        int r3 = r2.size();
    L14:
        if (r3 <= r4) goto L28;
        List<? extends SeatItem> r5 = this.c;
        if (r5 == null) goto L25;
        r5.get(r4).isSpeaking = true;
        k r6 = this.b;
        if (r6 == null) goto L26;
        AudioPkSeatItemView r7 = r6.r3(r4);
        if (r7 == null) goto L27;
        r7.a4(r5.get(r4));
        return;
    L27:
        return;
    L26:
        return;
    L25:
        return;
    L28:
        return;
    L13:
        r3 = -1;
        goto L14
    L24:
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r2, @Nullable SeatItem r3) {
        if (r3 == null) goto L7;
        k r0 = this.b;
        if (r0 == null) goto L8;
        r0.W7(r2, r3);
        return;
    L8:
        return;
    }

    protected void a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.b = new k(r2, this);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r1) {
    }

    @Nullable
    protected final k b() {
        return this.b;
    }

    protected final void c(@Nullable k r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r3, @Nullable ViewGroup r4) {
        if (r3 == null) goto L21;
        if (r4 == null) goto L23;
        k r0 = this.b;
        if (r0 != null) goto L8;
        a(r3);
    L11:
        com.yy.hiyo.channel.component.seat.k.a r5 = this.a;
        if (r5 == null) goto L14;
        k r1 = this.b;
        Intrinsics.e(r1);
        r1.setOnSeatItemListener(r5);
    L14:
        r4.addView(this.b, -1, -2);
        k r6 = this.b;
        if (r6 == null) goto L17;
        r6.setPkState(this.d);
    L17:
        m r7 = this.g;
        if (r7 == null) goto L22;
        r7.a();
        return;
    L22:
        return;
    L8:
        Intrinsics.e(r0);
        if (r0.getParent() == null) goto L11;
        k r8 = this.b;
        Intrinsics.e(r8);
        ViewParent r9 = r8.getParent();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r9).removeView(this.b);
        goto L11
    L23:
        return;
    }

    public final void d(@Nullable m r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        k r0 = this.b;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    public final void e(int r2) {
        this.d = r2;
        k r0 = this.b;
        if (r0 == null) goto L6;
        r0.setPkState(r2);
        return;
    }

    public void f(@NotNull com.yy.hiyo.channel.component.seat.i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.f = r2;
    }

    protected boolean g(int r2) {
        if (r2 >= 4) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public com.yy.hiyo.channel.base.service.j getChannel() {
        m r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getChannel();
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        k r0 = this.b;
        if (r0 != null) goto L7;
        return 8;
    L7:
        return r0.getVisibility();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@Nullable List<SeatItem> r2) {
        k r0 = this.b;
        if (r0 == null) goto L5;
        r0.la(r2);
    L5:
        this.c = r2;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public com.yy.hiyo.channel.cbase.tools.c m3(@Nullable YYPlaceHolderView r4) {
        if (r4 == null) goto L13;
        com.yy.hiyo.channel.component.seat.i r1 = this.f;
        if (r1 == null) goto L14;
        IRevenueToolsModulePresenter r2 = (IRevenueToolsModulePresenter) r1.getPresenter(IRevenueToolsModulePresenter.class);
        if (r2 == null) goto L15;
        com.yy.hiyo.channel.cbase.tools.c r5 = r2.Ff(r4);
        if (r5 != null) goto L12;
        return null;
    L12:
        return r5;
    L15:
        return null;
    L14:
        return null;
    L13:
        return null;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r2) {
        k r0 = this.b;
        if (r0 == null) goto L6;
        r0.addOnLayoutChangeListener(r2);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        f((com.yy.hiyo.channel.component.seat.i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r3) {
        if (r3 >= 0) goto L5;
        return null;
    L5:
        if (r3 > 3) goto L13;
        k r1 = this.b;
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.r3(r3);
    L13:
        return null;
    }
}
