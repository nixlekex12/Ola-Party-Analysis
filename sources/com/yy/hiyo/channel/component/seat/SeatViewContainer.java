package com.yy.hiyo.channel.component.seat;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SeatViewContainer extends YYLinearLayout implements k, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {
    private Handler a;
    private Object b;
    private i c;
    private int[] d;
    private Runnable f;
    private com.yy.hiyo.channel.component.seat.b g;

    class a implements View.OnLayoutChangeListener {
        final /* synthetic */ SeatViewContainer a;

        a(SeatViewContainer r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            this.a.L();
        }
    }

    class b implements u<List<SeatItem>> {
        final /* synthetic */ i a;
        final /* synthetic */ SeatViewContainer b;

        b(SeatViewContainer r1, i r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@Nullable List<SeatItem> r2) {
            if (com.yy.base.utils.r.f(this.a.U8().f()) == true) goto L6;
            this.b.la(this.a.U8().f());
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<SeatItem> r1) {
            a(r1);
        }
    }

    class c implements u<Integer> {
        final /* synthetic */ i a;
        final /* synthetic */ SeatViewContainer b;

        c(SeatViewContainer r1, i r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@Nullable Integer r4) {
            if (r4 == null) goto L11;
            List<SeatItem> r0 = this.a.U8().f();
            if (com.yy.base.utils.r.f(r0) == false) goto L6;
            return;
        L6:
            if (r4.intValue() >= 0) goto L8;
            return;
        L8:
            if (r4.intValue() >= r0.size()) goto L14;
            this.b.W7(r4.intValue(), r0.get(r4.intValue()));
            return;
        L14:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Integer r1) {
            a(r1);
        }
    }

    class d implements u<Boolean> {
        final /* synthetic */ SeatViewContainer a;

        d(SeatViewContainer r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r2) {
            if (Boolean.TRUE.equals(r2) == false) goto L5;
            SeatViewContainer r3 = this.a;
            boolean r0 = true;
        L6:
            SeatViewContainer.u(r3, r0);
            return;
        L5:
            r3 = this.a;
            r0 = false;
            goto L6
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Boolean r1) {
            a(r1);
        }
    }

    class e extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ SeatViewContainer a;

        e(SeatViewContainer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.L();
        }
    }

    class f implements Runnable {
        final /* synthetic */ SeatViewContainer a;

        f(SeatViewContainer r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.env.l.E() == false) goto L6;
            com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatView", "updateSeatViewLocation run, mSeatViewWrapper %s, mPresenter %s", new Object[]{SeatViewContainer.z(this.a), SeatViewContainer.A(this.a)});
        L6:
            if (SeatViewContainer.A(this.a) != null) goto L8;
        L24:
            com.yy.base.logger.m.e("FTVoiceRoomSeat_SeatView", new IllegalStateException("updateSeatViewLocation presenter is null, or isDestroy"));
            return;
        L8:
            if (SeatViewContainer.A(this.a).getMvpContext() == null) goto L24;
            if (SeatViewContainer.A(this.a).getMvpContext().isDestroy() == true) goto L24;
            if (SeatViewContainer.z(this.a) != null) goto L15;
            return;
        L15:
            if (SeatViewContainer.A(this.a).O3() == false) goto L27;
            int[] r0 = new int[2];
            this.a.getLocationInWindow(r0);
            SeatViewContainer r3 = this.a;
            if (SeatViewContainer.D(r3, SeatViewContainer.B(r3), r0) == true) goto L19;
            SeatViewContainer.C(this.a, r0);
            SeatViewContainer r1 = this.a;
            r1.postDelayed(SeatViewContainer.E(r1), 1000);
            return;
        L19:
            if (SeatViewContainer.A(this.a) == null) goto L21;
            SeatViewContainer.A(this.a).r3(this.a.F2(true), this.a.F2(false));
            return;
        L21:
            com.yy.base.logger.m.o();
            return;
        }
    }

    public SeatViewContainer(Context r2) {
        super(r2);
        this.a = new Handler(Looper.getMainLooper());
        this.b = new Object();
        this.d = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
        setClip(false);
        setClipToPadding(false);
    }

    public SeatViewContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = new Handler(Looper.getMainLooper());
        this.b = new Object();
        this.d = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
    }

    public SeatViewContainer(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new Handler(Looper.getMainLooper());
        this.b = new Object();
        this.d = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE};
    }

    static /* synthetic */ i A(SeatViewContainer r0) {
        return r0.c;
    }

    static /* synthetic */ int[] B(SeatViewContainer r0) {
        return r0.d;
    }

    static /* synthetic */ int[] C(SeatViewContainer r0, int[] r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ boolean D(SeatViewContainer r0, int[] r1, int[] r2) {
        return r0.H(r1, r2);
    }

    static /* synthetic */ Runnable E(SeatViewContainer r0) {
        return r0.f;
    }

    private void F(final i r4) {
        r4.D1().j(r4.getMvpContext().G2(), new r(this, r4));
        r4.U8().j(r4.getMvpContext().G2(), new b(this, r4));
        r4.d5().j(r4.getMvpContext().G2(), new c(this, r4));
        r4.f8().j(r4.mo770getLifeCycleOwner(), new d(this));
    }

    private boolean H(int[] r1, int[] r2) {
        if (r1 == null) goto L7;
        if (r2 == null) goto L7;
        if (Arrays.equals(r1, r2) == false) goto L7;
        return true;
    L7:
        return false;
    }

    private /* synthetic */ void J(i r2, Boolean r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (Boolean.TRUE.equals(r3) == false) goto L7;
        L();
        return;
    L7:
        r2.r3(null, null);
    }

    private /* synthetic */ void K(List r2) {
        com.yy.hiyo.channel.component.seat.b r0 = this.g;
        if (r0 == null) goto L5;
        r0.la(r2);
    L5:
        post(new e(this));
    }

    public static /* synthetic */ void r(SeatViewContainer r0, i r1, Boolean r2) {
        r0.J(r1, r2);
    }

    public static /* synthetic */ void s(SeatViewContainer r0, List r1) {
        r0.K(r1);
    }

    private void setClip(boolean r1) {
        setClipChildren(r1);
        setClipToPadding(r1);
    }

    static /* synthetic */ void u(SeatViewContainer r0, boolean r1) {
        r0.setClip(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.component.seat.b z(SeatViewContainer r0) {
        return r0.g;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public Map<Long, Point> F2(boolean r2) {
        com.yy.hiyo.channel.component.seat.b r0 = this.g;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.F2(r2);
    }

    public void L() {
        if (this.c == null) goto L5;
    L6:
        Object[] r0 = new Object[1];
        i r3 = this.c;
        if (r3 == null) goto L9;
        Object r4 = r3.D1().f();
    L10:
        r0[0] = r4;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatView", "can calculate seat location: %s", r0);
    L11:
        i r1 = this.c;
        if (r1 != null) goto L14;
    L17:
        com.yy.hiyo.channel.component.seat.b r2 = this.g;
        if (r2 != null) goto L20;
        return;
    L20:
        if (r2.getVisibility() == 0) goto L22;
        return;
    L22:
        if (this.f != null) goto L24;
        this.f = new f(this);
    L24:
        removeCallbacks(this.f);
        post(this.f);
        return;
    L14:
        if (Boolean.FALSE.equals(r1.D1().f()) == false) goto L17;
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatView", "seat is gone,can not calculate location.", new Object[0]);
        return;
    L9:
        r4 = "presenter is null";
        goto L10
    L5:
        if (com.yy.base.env.l.E() == false) goto L11;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r2, SeatItem r3) {
        com.yy.hiyo.channel.component.seat.b r0 = this.g;
        if (r0 == null) goto L5;
        r0.W7(r2, r3);
    L5:
        L();
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.c = null;
        this.g = null;
    }

    public View getInnerView() {
        com.yy.hiyo.channel.component.seat.b r0 = this.g;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.k6();
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        com.yy.hiyo.channel.component.seat.b r0 = this.g;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getSeatFaceSize();
    }

    public int[] getSeatViewPosition() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(final List<SeatItem> r5) {
        com.yy.base.logger.m.o();
        Runnable r0 = new s(this, r5);
        this.a.removeCallbacksAndMessages(this.b);     // Catch: Exception -> L5
        r0.run();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("FTVoiceRoomSeat_SeatView", "updateSeats: ", e, new Object[0]);
        this.a.postAtTime(r0, this.b, 0);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f);
    }

    public void setPresenter(i r4) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatView", "setPresenter presenter %s, SeatViewWrapper %s", new Object[]{r4, this.g});
        this.c = r4;
        com.yy.hiyo.channel.component.seat.b r0 = this.g;
        if (r0 == null) goto L5;
        r0.setPresenter(r4);
    L5:
        F(r4);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((i) r1);
    }

    public void setSeatView(com.yy.hiyo.channel.component.seat.b r4) {
        com.yy.base.logger.m.l("FTVoiceRoomSeat_SeatView", "setSeatViewsetSeatView mSeatViewWrapper %s, realSeatView %s, mPresenter %s", new Object[]{this.g, r4, this.c});
        if (this.g == r4) goto L9;
        if (r4 == null) goto L10;
        this.g = r4;
        removeAllViews();
        this.g.createView(getContext(), this);
        this.g.setOnLayoutChangeListener(new a(this));
        i r5 = this.c;
        if (r5 == null) goto L11;
        this.g.setPresenter(r5);
        return;
    L11:
        return;
    L10:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r2) {
        com.yy.hiyo.channel.component.seat.b r0 = this.g;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.y(r2);
    }
}
