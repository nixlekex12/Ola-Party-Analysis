package com.yy.hiyo.wallet.prop.common.flash;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.e0;
import com.yy.hiyo.channel.base.service.n0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.common.flash.combo.CrystalFlashComboView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d implements i {
    private final ViewGroup a;
    private g b;
    private g c;
    private g d;
    private h e;
    private boolean f;
    private boolean g;
    private boolean h;
    private SpannableStringBuilder i;
    private SpannableStringBuilder j;
    private SpannableStringBuilder k;
    private int l;
    private int m;
    private com.yy.hiyo.wallet.prop.common.flash.combo.d n;
    private boolean o;
    private Runnable p;

    class a implements Runnable {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.h(this.a) == null) goto L6;
            d.h(this.a).p();
            return;
        }
    }

    public d(ViewGroup r2, int r3, int r4, h r5, boolean r6, boolean r7) {
        this.p = new a(this);
        this.a = r2;
        this.e = r5;
        this.h = r6;
        this.m = r4;
        this.l = r3;
        this.o = r7;
        k();
    }

    static /* synthetic */ g h(d r0) {
        return r0.b;
    }

    private void j(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r7, com.yy.hiyo.wallet.base.revenue.prop.bean.a r8, GiftItemInfo r9) {
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r0 = r7.o();
        com.yy.hiyo.wallet.base.revenue.gift.bean.g r1 = r7.h();
        if (r0 != null) goto L5;
        return;
    L5:
        int r2 = r0.b();
        if (r7.A(4) == true) goto L8;
        if (r9 != null) goto L8;
        return;
    L8:
        this.j = null;
        this.i = null;
        this.k = null;
        if (r0.d() == false) goto L14;
        com.yy.base.logger.m.l("GiftAnimatorPresent", "onGiftComboInfoChanged isFinishCombo = true", new Object[0]);
        if (this.f == true) goto L32;
        this.e.e(this);
        return;
    L32:
        return;
    L14:
        if (r8 == null) goto L16;
        int r3 = r8.b;
    L18:
        if (r2 > 1) goto L20;
        if (r3 != 0) goto L26;
    L30:
        q(r7, r9, r8);
        return;
    L26:
        if (this.o == false) goto L28;
        SpannableStringBuilder r4 = com.yy.hiyo.wallet.prop.gift.utils.b.a.g(String.valueOf(r3), 15, "#ffffff");
    L29:
        this.j = r4;
        goto L30
    L28:
        r4 = com.yy.hiyo.wallet.prop.gift.utils.b.a.b(String.valueOf(r3), 2);
        goto L29
    L20:
        if (this.o == false) goto L22;
        com.yy.hiyo.wallet.prop.gift.utils.b r5 = com.yy.hiyo.wallet.prop.gift.utils.b.a;
        this.j = r5.f("combo");
        this.k = r5.g(String.valueOf(r2), 18, "#FFEF16");
        SpannableStringBuilder r6 = r5.g(String.valueOf(r3), 12, "#FFFFFF");
    L23:
        this.i = r6;
        goto L30
    L22:
        com.yy.hiyo.wallet.prop.gift.utils.b r10 = com.yy.hiyo.wallet.prop.gift.utils.b.a;
        this.j = r10.b(String.valueOf(r2), 1);
        this.k = r10.b(String.valueOf(r2), 4);
        r6 = r10.b(String.valueOf(r3), 3);
        goto L23
    L16:
        r3 = r1.c();
        goto L18
    }

    private void k() {
        this.d = new o(this, this.a.getContext(), this.l, this.m, this.o);
        this.c = new l(this, this.a.getContext(), this.l, this.m, this.o);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.i
    @NonNull
    public e a() {
        return this.e.a();
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.i
    public void b() {
        this.g = true;
        if (this.b == null) goto L8;
        h r0 = this.e;
        if (r0 == null) goto L9;
        r0.e(this);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.i
    public void c() {
        this.g = false;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.i
    public void d(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, com.yy.hiyo.wallet.base.revenue.prop.bean.a r3) {
        if (this.e == null) goto L10;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.A(8) == false) goto L8;
        this.e.b(r2);
        return;
    L8:
        this.e.d(r2, m());
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.i
    public e0 e(List<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r6, long r7) {
        n0 r0 = (n0) ServiceManagerProxy.getService(n0.class);
        if (r0 == null) goto L19;
        ArrayList r2 = new ArrayList();
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.bean.f> r8 = r6.iterator();
    L6:
        if (r8.hasNext() == false) goto L11;
        e0 r3 = r0.G5(r8.next().b(), r7);
        if (r3 == null) goto L6;
        r2.add(r3);
        goto L6
    L11:
        if (r2.size() > 0) goto L13;
        return null;
    L13:
        return (e0) r2.get(0);
    L19:
        return null;
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.i
    public void f(long r2) {
        u.Z(this.p);
        u.X(this.p, r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.flash.i
    public void g(boolean r5) {
        com.yy.base.logger.m.l("GiftAnimatorPresent", "removeGiftAnim", new Object[0]);
        u.Z(this.p);
        if (this.n != null) goto L5;
    L7:
        Object r1 = this.b;
        if (r1 == null) goto L15;
        ((View) r1).setVisibility(8);
        this.a.removeView((View) this.b);
        this.f = false;
        h r0 = this.e;
        if (r0 == null) goto L16;
        if (r5 == false) goto L13;
        r0.c(this);
        return;
    L13:
        r0.e(this);
        return;
    L16:
        return;
    L15:
        return;
    L5:
        if (this.o == true) goto L7;
        this.n = null;
        goto L7
    }

    public void i(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
        GiftItemInfo r1 = null;
        if (r3.e() != null) goto L5;
    L10:
        j(r3, null, null);
        return;
    L5:
        if (r3.d() == null) goto L10;
        com.yy.hiyo.wallet.base.revenue.prop.bean.a r0 = r3.d();
        if (r0 == null) goto L9;
        r1 = r0.e;
    L9:
        j(r3, r0, r1);
    }

    public void l() {
        this.a.removeAllViews();
        u.Z(this.p);
        this.d = null;
        this.c = null;
    }

    public int m() {
        return this.m;
    }

    public boolean n() {
        com.yy.base.logger.m.l("GiftAnimatorPresent", "isCombo =%s", new Object[]{Boolean.valueOf(this.g)});
        if (this.g == true) goto L5;
    L7:
        return false;
    L5:
        if ((this.b instanceof l) == false) goto L7;
        return true;
    }

    public boolean o() {
        return !this.f;
    }

    public void p(int r2, int r3) {
        this.l = r2;
        if (r3 <= 0) goto L11;
        this.m = r3;
        g r0 = this.d;
        if (r0 == null) goto L7;
        r0.c(r2, r3);
    L7:
        g r4 = this.c;
        if (r4 == null) goto L12;
        r4.c(r2, this.m);
        return;
    L12:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q(com.yy.hiyo.wallet.base.revenue.gift.bean.d r13, GiftItemInfo r14, com.yy.hiyo.wallet.base.revenue.prop.bean.a r15) {
        com.yy.base.logger.m.l("GiftAnimatorPresent", "playGiftAnim", new Object[0]);
        if (this.f == true) goto L5;
    L8:
        RecycleImageView r1 = new RecycleImageView(this.a.getContext());
        if (com.yy.base.utils.e0.i() == false) goto L11;
        r1.setRotationY(180.0f);
    L11:
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, com.yy.appbase.f.e);
        r3.setMarginStart(com.yy.appbase.f.o);
        r1.setLayoutParams(r3);
        com.yy.hiyo.wallet.prop.common.flash.combo.d r4 = this.n;
        if (r4 == null) goto L15;
        r4.e0();
    L15:
        if (this.o == true) goto L17;
        com.yy.hiyo.wallet.prop.common.flash.combo.d r5 = new com.yy.hiyo.wallet.prop.common.flash.combo.c(this.a.getContext(), a());
    L20:
        this.n = r5;
    L21:
        Object r6 = this.b;
        if ((r6 instanceof View) == false) goto L27;
        if ((((View) r6).getParent() instanceof ViewGroup) == false) goto L27;
        ((ViewGroup) ((View) this.b).getParent()).removeView((View) this.b);
    L27:
        if (r13.z() == false) goto L29;
        g r7 = this.c;
    L30:
        this.b = r7;
        if (r7 != 0) goto L34;
        com.yy.base.logger.m.d("GiftAnimatorPresent", "flashAnimatorShow mGiftFlashView is null ,return", new Object[0]);
        return;
    L34:
        this.f = true;
        this.a.addView((View) r7);
        this.b.i(this.i, this.j, this.k, r13, r14, r1, this.n, r15);
        this.b.n(r13, r14, r1, this.n);
        return;
    L29:
        r7 = this.d;
        goto L30
    L17:
        if (this.n != null) goto L21;
        r5 = new CrystalFlashComboView(this.a.getContext());
        goto L20
    L5:
        if (this.g == true) goto L8;
        com.yy.base.logger.m.d("GiftAnimatorPresent", "flashAnimatorShow is true ,return", new Object[0]);
    }

    public void r(boolean r2) {
        if (r2 == true) goto L4;
        int r0 = 4;
        if (this.a.getVisibility() != 4) goto L10;
        return;
    L10:
        ViewGroup r3 = this.a;
    L11:
        r3.setVisibility(r0);
        return;
    L4:
        if (this.a.getVisibility() != 0) goto L6;
        return;
    L6:
        r3 = this.a;
        r0 = 0;
        goto L11
    }
}
