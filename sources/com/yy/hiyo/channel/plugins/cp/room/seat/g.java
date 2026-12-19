package com.yy.hiyo.channel.plugins.cp.room.seat;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.k;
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
public final class g implements h {

    @Nullable
    private k.a a;

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> b;

    @NotNull
    private final String c;

    @Nullable
    private CpSeatViewContainer d;

    @Nullable
    private List<? extends SeatItem> f;

    public g(@Nullable k.a r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r2;
        this.b = r3;
        this.c = "CpSeatViewWrapper";
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public Map<Long, Point> F2(boolean r10) {
        HashMap r0 = new HashMap();
        int[] r1 = new int[2];
        List<? extends SeatItem> r2 = this.f;
        if (r2 == null) goto L18;
        Iterator<T> r3 = r2.iterator();
        int r4 = 0;
    L6:
        if (r3.hasNext() == false) goto L18;
        Object r5 = r3.next();
        int r6 = r4 + 1;
        if (r4 >= 0) goto L10;
        r.v();
    L10:
        SeatItem r7 = (SeatItem) r5;
        if (r7.hasUser() == false) goto L17;
        CpSeatViewContainer r8 = this.d;
        if (r8 == null) goto L17;
        CpSeatItemView r9 = r8.w3(r4);
        if (r9 == null) goto L17;
        com.yy.weight.f.a.a(r9.getMAvatar(), r10, r1);
        Point r11 = (Point) r0.put(Long.valueOf(r7.uid), new Point(r1[0], r1[1]));
    L17:
        r4 = r6;
    L18:
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void P5(int r2, int r3, @Nullable String r4) {
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L5;
        CpSeatItemView r5 = r0.w3(r2);
    L6:
        if (r5 == null) goto L11;
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        r5.T3(r3, r4);
        return;
    L11:
        return;
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        if (this.f == null) goto L10;
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L11;
        CpSeatItemView r3 = r0.w3(r2);
        if (r3 == null) goto L12;
        r3.a4();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.cp.room.seat.h
    public void R8() {
        if (this.b.isDestroy() == false) goto L5;
        return;
    L5:
        ((SeatPresenter) this.b.getPresenter(SeatPresenter.class)).r3(F2(false), F2(true));
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r2, @Nullable SeatItem r3) {
        if (r3 == null) goto L7;
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L8;
        r0.W7(r2, r3);
        return;
    L8:
        return;
    }

    public final void a() {
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L6;
        r0.C3();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        if (this.f == null) goto L10;
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L11;
        CpSeatItemView r3 = r0.w3(r2);
        if (r3 == null) goto L12;
        r3.d4();
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r4, @NotNull ViewGroup r5) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        if (r4 != null) goto L5;
        return;
    L5:
        CpSeatViewContainer r0 = this.d;
        if (r0 != null) goto L8;
        this.d = new CpSeatViewContainer(r4, this, this.b);
    L20:
        k.a r6 = this.a;
        if (r6 == null) goto L25;
        CpSeatViewContainer r1 = this.d;
        if (r1 == null) goto L25;
        r1.setOnSeatItemListener(r6);
    L25:
        r5.addView(this.d, new ViewGroup.LayoutParams(-1, -2));
        return;
    L8:
        if (r0 == null) goto L20;
        if (r0.getParent() == null) goto L20;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r7 = r0.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r7).removeView(r0);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L20;
        throw e;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @NotNull
    public j getChannel() {
        e0 r0 = this.b.getChannel();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.channel");
        return r0;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        CpSeatViewContainer r0 = this.d;
        if (r0 != null) goto L7;
        return 8;
    L7:
        return r0.getVisibility();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@Nullable List<? extends SeatItem> r2) {
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L5;
        r0.la(r2);
    L5:
        this.f = r2;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public YYPlaceHolderView n2(int r3) {
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L5;
        CpSeatItemView r4 = r0.w3(r3);
    L6:
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.getHeadPlaceHolder();
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r2) {
        CpSeatViewContainer r0 = this.d;
        if (r0 == null) goto L6;
        r0.addOnLayoutChangeListener(r2);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r2) {
        CpSeatViewContainer r0 = this.d;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.w3(r2);
    }
}
