package com.yy.hiyo.channel.plugins.pickme.ui;

import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.plugins.pickme.bean.FuncBtnStatus;
import com.yy.hiyo.channel.plugins.pickme.ui.view.FunctionMenuView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public class a implements com.yy.hiyo.channel.plugins.pickme.ui.base.b {
    private YYPlaceHolderView a;
    private FunctionMenuView b;
    private com.yy.hiyo.channel.plugins.pickme.ui.callback.b c;
    private FuncBtnStatus d;
    private int e;
    private boolean f;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.pickme.ui.a$a, reason: collision with other inner class name */
    class C1623a implements com.yy.hiyo.channel.plugins.pickme.ui.callback.c {
        final /* synthetic */ a a;

        C1623a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.c
        public void a() {
            if (a.f(this.a) == null) goto L6;
            a.f(this.a).a();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.c
        public void b() {
            if (a.f(this.a) == null) goto L6;
            a.f(this.a).f();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.c
        public void c(boolean r2) {
            if (a.f(this.a) == null) goto L6;
            a.f(this.a).c(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.c
        public void d() {
            if (a.f(this.a) == null) goto L6;
            a.f(this.a).d();
            return;
        }

        @Override // com.yy.hiyo.channel.plugins.pickme.ui.callback.c
        public void e() {
            if (a.f(this.a) != null) goto L6;
            return;
        L6:
            if (a.g(this.a) != null) goto L9;
            return;
        L9:
            if (a.g(this.a).a() != 0) goto L14;
            if (a.g(this.a).b() == false) goto L30;
            a.f(this.a).g();
            return;
        L30:
            return;
        L14:
            if (a.g(this.a).a() != 1) goto L20;
            if (a.g(this.a).b() == false) goto L18;
            a.f(this.a).h();
            return;
        L18:
            ToastUtils.m(a.h(this.a).getContext(), R.string.short_tips_pick_me_no_people_choose, 0);
            return;
        L20:
            if (a.g(this.a).a() != 3) goto L25;
            if (a.g(this.a).b() == false) goto L34;
            a.f(this.a).e();
            return;
        L34:
            return;
        L25:
            if (a.g(this.a).a() == 4) goto L27;
            return;
        L27:
            if (a.g(this.a).b() == false) goto L37;
            a.f(this.a).i();
            return;
        }
    }

    public a(YYPlaceHolderView r1) {
        this.a = r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.callback.b f(a r0) {
        return r0.c;
    }

    static /* synthetic */ FuncBtnStatus g(a r0) {
        return r0.d;
    }

    static /* synthetic */ FunctionMenuView h(a r0) {
        return r0.b;
    }

    private FunctionMenuView i() {
        FunctionMenuView r0 = new FunctionMenuView(this.a.getContext());
        r0.setListener(new C1623a(this));
        return r0;
    }

    private void j(FuncBtnStatus r2) {
        this.b.h0(r2);
        this.d = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.b
    public void a(int r2) {
        this.e = r2;
        FunctionMenuView r0 = this.b;
        if (r0 == null) goto L6;
        r0.i0(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.b
    public void b() {
        FunctionMenuView r0 = this.b;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        this.d = null;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.b
    public void c(FuncBtnStatus r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        FuncBtnStatus r0 = this.d;
        if (r0 != null) goto L7;
    L9:
        com.yy.base.logger.m.l("FTPickMe#FunctionMenuManager", "showFunctionMenu, " + r5, new Object[0]);
        FunctionMenuView r1 = this.b;
        if (r1 != null) goto L16;
        this.b = i();
        this.b.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        if (this.a.f() == true) goto L14;
        this.a.c(this.b);
    L15:
        this.b.i0(this.e);
        this.b.d0(this.f);
    L17:
        j(r5);
        return;
    L14:
        com.yy.base.logger.m.d("FTPickMe#FunctionMenuManager", "ViewContainer.inflate error!", new Object[0]);
        goto L15
    L16:
        r1.setVisibility(0);
        goto L17
    L7:
        if (r0.equals(r5) == false) goto L9;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.b
    public void d(boolean r2) {
        this.f = r2;
        FunctionMenuView r0 = this.b;
        if (r0 == null) goto L6;
        r0.d0(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.pickme.ui.base.b
    public void e(com.yy.hiyo.channel.plugins.pickme.ui.callback.b r1) {
        this.c = r1;
    }
}
