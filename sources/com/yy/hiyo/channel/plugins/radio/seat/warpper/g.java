package com.yy.hiyo.channel.plugins.radio.seat.warpper;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.google.android.gms.common.util.CollectionUtils;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.radio.fansclub.FansClubPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.RadioSeatPresenter;
import com.yy.hiyo.channel.plugins.radio.seat.view.RadioVideoSeatView;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter;
import com.yy.hiyo.channel.plugins.radio.w;
import com.yy.weight.YYPlaceHolderView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class g extends com.yy.hiyo.channel.plugins.radio.seat.warpper.a {
    protected RadioVideoSeatView c;
    protected RadioSeatPresenter.f d;
    protected RadioSeatPresenter f;
    Map<Long, Point> g;
    private boolean h;
    private u<Boolean> i;
    private com.yy.appbase.push.pushhiido.a<Boolean> j;

    class a implements com.yy.appbase.push.pushhiido.a<Boolean> {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        public void a(Boolean r2) {
            RadioVideoSeatView r0 = this.a.c;
            if (r0 == null) goto L6;
            r0.r2(r2.booleanValue());
            return;
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(Boolean r1) {
            a(r1);
        }
    }

    class b implements u<Boolean> {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        public void a(Boolean r5) {
            RadioSeatPresenter r0 = this.a.f;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isDestroyed() == true) goto L18;
            g r1 = this.a;
            if (r1.c == null) goto L19;
            long r2 = ((FansClubPresenter) r1.f.getPresenter(FansClubPresenter.class)).K();
            if (r5.booleanValue() == true) goto L12;
        L14:
            RadioVideoSeatView r6 = this.a.c;
            int r3 = 3;
        L15:
            r6.setRightButtonVisibleFromWrapper(r3);
            return;
        L12:
            if (r2 == com.yy.appbase.account.b.n()) goto L14;
            r6 = this.a.c;
            r3 = 2;
            goto L15
        L19:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Boolean r1) {
            a(r1);
        }
    }

    class c implements Runnable {
        final /* synthetic */ t a;
        final /* synthetic */ g b;

        c(g r1, t r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.f.isDestroyed() == true) goto L6;
            this.a.j(this.b.f.mo770getLifeCycleOwner(), g.q(this.b));
            return;
        }
    }

    public g(RadioSeatPresenter.f r1, e0 r2, RadioSeatPresenter r3, RadioSeatPresenter.e r4, boolean r5) {
        super(r4, r2);
        this.g = new HashMap();
        this.h = false;
        this.i = null;
        this.j = new a(this);
        this.f = r3;
        this.d = r1;
        RadioVideoSeatView r6 = this.c;
        if (r6 == null) goto L5;
        r6.d2(this, r1, this.b);
        w();
    L5:
        this.h = r5;
    }

    private com.yy.hiyo.channel.plugins.radio.seat.a A(SeatItem r5) {
        if (r5 == null) goto L9;
        UserInfoKS r0 = r5.userInfo;
        if (r0 == null) goto L6;
        String r1 = r0.nick;
    L8:
        return new com.yy.hiyo.channel.plugins.radio.seat.a(r5.uid, r1, r5.isMe());
    L6:
        r1 = "";
        goto L8
    L9:
        return null;
    }

    public static /* synthetic */ void o(g r0, String r1) {
        r0.x(r1);
    }

    public static /* synthetic */ void p(g r0) {
        r0.z();
    }

    static /* synthetic */ u q(g r0) {
        return r0.i;
    }

    private void w() {
        com.yy.base.taskexecutor.u.W(new e(this));
    }

    private /* synthetic */ void x(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L10;
        RadioVideoSeatView r0 = this.c;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.n1() == false) goto L12;
        this.c.setBgViewUi(r2);
        return;
    L12:
        return;
    }

    private /* synthetic */ void z() {
        RadioSeatPresenter r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isDestroyed() == true) goto L10;
        ((RadioTopBarPresenter) this.f.getPresenter(RadioTopBarPresenter.class)).Lg().j(this.f.mo770getLifeCycleOwner(), new f(this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public Map<Long, Point> F2(boolean r6) {
        if (((Boolean) this.b.x().G0("key_radio_screen_close", Boolean.FALSE)).booleanValue() == true) goto L5;
        int[] r0 = new int[2];
        RadioVideoSeatView r1 = this.c;
        if (r1 == null) goto L10;
        com.yy.weight.f.a.a(r1.getLogoView(), r6, r0);
        this.g.clear();
        this.g.put(Long.valueOf(c()), new Point(r0[0], r0[1]));
    L10:
        return this.g;
    L5:
        return this.g;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.k
    public void W7(int r2, SeatItem r3) {
        super.W7(r2, r3);
        if (r2 != 0) goto L8;
        RadioVideoSeatView r4 = this.c;
        if (r4 == null) goto L9;
        r4.x2(A(r3), true);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void createView(Context r1, ViewGroup r2) {
        r(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public void d() {
        RadioSeatPresenter r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isDestroyed() == true) goto L20;
        t<Boolean> r1 = ((FansClubPresenter) this.f.getPresenter(FansClubPresenter.class)).nf();
        u<Boolean> r2 = this.i;
        if (r2 != null) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == true) goto L13;
        r1.o(r2);
    L13:
        this.i = new b(this);
        if (r3 == false) goto L16;
        com.yy.base.taskexecutor.u.X(new c(this, r1), 600);
        return;
    L16:
        r1.j(this.f.mo770getLifeCycleOwner(), this.i);
        return;
    L10:
        r3 = false;
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        super.destroy();
        if (this.h == false) goto L7;
        RadioVideoSeatView r0 = this.c;
        if (r0 == null) goto L7;
        r0.ec();
    L7:
        this.c = null;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.plugins.radio.seat.warpper.b
    public void e() {
        RadioSeatPresenter r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isDestroyed() == true) goto L10;
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).yq(((FansClubPresenter) this.f.getPresenter(FansClubPresenter.class)).K());
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "top_icon_entry_click"));
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(28.0f);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a
    protected void j(UserInfoKS r5) {
        super.j(r5);
        RadioVideoSeatView r0 = this.c;
        if (r0 == null) goto L6;
        r0.H1(r5.avatar, r5.uid, r5.sex);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a
    protected void k(String r2) {
        super.k(r2);
        RadioVideoSeatView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setAvatarFrame(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public View k6() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.seat.warpper.a, com.yy.hiyo.channel.component.seat.k
    public void la(List<SeatItem> r4) {
        super.la(r4);
        if (CollectionUtils.isEmpty(r4) == true) goto L7;
        RadioVideoSeatView r0 = this.c;
        if (r0 == null) goto L11;
        r0.x2(A(r4.get(0)), true);
        return;
    L11:
        return;
    L7:
        RadioVideoSeatView r5 = this.c;
        if (r5 == null) goto L13;
        r5.x2(null, true);
        return;
    }

    public void r(Context r4) {
        View r1 = v();
        if ((r1 instanceof RadioVideoSeatView) == false) goto L9;
        if (this.c != null) goto L9;
        RadioVideoSeatView r2 = (RadioVideoSeatView) r1;
        this.c = r2;
        r2.d2(this, this.d, this.b);
        ((RadioTopBarPresenter) this.f.getPresenter(RadioTopBarPresenter.class)).Eg(this.j);
        w();
        this.c.setRootLayoutVisible(true);
        return;
    L9:
        if (this.c != null) goto L12;
        this.c = u(r4);
        w();
    L12:
        if ((r1 instanceof YYPlaceHolderView) == false) goto L21;
        YYPlaceHolderView r3 = (YYPlaceHolderView) r1;
        if (r3.f() == false) goto L16;
    L19:
        ((RadioTopBarPresenter) this.f.getPresenter(RadioTopBarPresenter.class)).Eg(this.j);
        return;
    L16:
        if (this.c.getParent() == null) goto L18;
        ((ViewGroup) this.c.getParent()).removeView(this.c);
    L18:
        r3.c(this.c);
        goto L19
    }

    @Nullable
    protected YYPlaceHolderView s() {
        if (this.h == true) goto L5;
        return null;
    L5:
        View r0 = ((RadioTopBarPresenter) this.f.getPresenter(RadioTopBarPresenter.class)).Kg();
        if ((r0 instanceof YYPlaceHolderView) == false) goto L8;
    L11:
        boolean r2 = true;
    L12:
        if (r0 == null) goto L16;
        if (r2 == true) goto L17;
        YYPlaceHolderView r1 = new YYPlaceHolderView(((com.yy.hiyo.channel.cbase.context.c) this.f.getMvpContext()).getContext());
        w.a.b(r0, r1);
        return r1;
    L17:
        return null;
    L16:
        return null;
    L8:
        if ((r0 instanceof RadioVideoSeatView) == true) goto L11;
        r2 = false;
        goto L12
    }

    protected RadioVideoSeatView u(Context r4) {
        return new RadioVideoSeatView(r4, this, this.d, this.b);
    }

    @Nullable
    public View v() {
        YYPlaceHolderView r0 = s();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return ((RadioTopBarPresenter) this.f.getPresenter(RadioTopBarPresenter.class)).Kg();
    }
}
