package com.yy.hiyo.wallet.prop.common.combo;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.util.a0;
import com.yy.appbase.util.b0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.h;
import com.yy.hiyo.wallet.base.revenue.gift.bean.i;
import com.yy.hiyo.wallet.base.revenue.prop.bean.e;
import com.yy.hiyo.wallet.base.s;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c {
    private static boolean e;
    private ViewGroup a;
    private ComboBtnView b;
    private e c;
    private final d d;

    static {
    }

    public a(ViewGroup r1, d r2) {
        this.a = r1;
        this.d = r2;
    }

    public static void d(boolean r0) {
        e = r0;
    }

    @Override // com.yy.hiyo.wallet.prop.common.combo.c
    @SuppressLint({"MissingPermission"})
    public void a(long r4, int r6) {
        Vibrator r0 = q1.p(g.b);     // Catch: Exception -> L11
        if (r0 != null) goto L5;
    L14:
        return;
    L5:
        if (Build.VERSION.SDK_INT < 26) goto L9;
        if (r6 >= 0) goto L8;
        r6 = -1;
    L8:
        b0.a(r0, a0.a(r4, r6));     // Catch: Exception -> L11
        goto L14
    L9:
        r0.vibrate(r4);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("ComboBtnPresenter", e);
    }

    public void b() {
        c();
        this.a = null;
    }

    public void c() {
        ComboBtnView r0 = this.b;
        this.b = null;
        this.c = null;
        boolean r1 = true;
        Object[] r2 = new Object[1];
        if (r0 == null) goto L6;
        r1 = false;
    L6:
        r2[0] = Boolean.valueOf(r1);
        m.l("ComboBtnPresenter", "finishCombo mComboBtn: %b", r2);
        if (r0 == null) goto L13;
        r0.destroy();
        if ((r0.getParent() instanceof ViewGroup) == false) goto L11;
        ((ViewGroup) r0.getParent()).removeView(r0);
    L11:
        this.d.q();
        ((s) ServiceManagerProxy.d().U(s.class)).Sp();
        return;
    }

    public boolean e(e r4, boolean r5) {
        if (this.b == null) goto L5;
    L12:
        return false;
    L5:
        if (this.a == null) goto L12;
        this.c = r4;
        ComboBtnView r0 = new ComboBtnView(this.a.getContext(), r4.e().isVibration(), r5);
        this.b = r0;
        r0.setCallback(this);
        ViewGroup.LayoutParams r6 = new ViewGroup.LayoutParams(-1, -1);
        if (e == false) goto L10;
        this.b.setPadding(0, 0, 0, (a1.f().m() * 16) / 24);
    L10:
        this.a.addView(this.b, r6);
        this.d.g();
        ((s) ServiceManagerProxy.d().U(s.class)).ne();
        return true;
    }

    public void f(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r7, boolean r8) {
        if (r8 == true) goto L4;
    L6:
        h r9 = r7.i();
        i r0 = r7.o();
        if (r9 != null) goto L9;
    L25:
        ComboBtnView r10 = this.b;
        if (r10 == null) goto L31;
        r10.Kc();
        return;
    L31:
        return;
    L9:
        if (r7.h().j() != com.yy.appbase.account.b.n()) goto L25;
        if (this.b == null) goto L25;
        m.l("ComboBtnPresenter", "showComboTips giftComboExpand = %s ,giftComboExpand.isComboProgressNotice", new Object[]{r9.toString(), Boolean.valueOf(r9.d())});
        if (r0 == null) goto L19;
        if (r9.d() == false) goto L19;
        int r11 = r9.a() + r0.b();
        this.b.Oc(r0.b() + " / " + r11, (r0.b() * 100) / r11);
        return;
    L19:
        if (r9.a() > 0) goto L21;
    L23:
        this.b.Kc();
        return;
    L21:
        if (TextUtils.isEmpty(r9.b()) == true) goto L23;
        this.b.Nc(p1.v(R.string.tips_gift_combo_tips, new Object[]{Integer.valueOf(r9.a()), r9.b()}));
        return;
    L4:
        if (r7.z() == false) goto L6;
        a(200, -1);
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.common.combo.c
    public void onClick() {
        com.yy.hiyo.wallet.prop.gift.statis.a.t0();
        if (com.yy.base.utils.network.g.N(g.b) == true) goto L6;
        ToastUtils.q(g.b, x0.k(R.string.check_network_and_retry), 0);
        return;
    L6:
        e r0 = this.c;
        if (r0 != null) goto L9;
    L13:
        m.d("ComboBtnPresenter", "combo send gift param is null, can not send gift", new Object[0]);
        c();
        return;
    L9:
        if (r0.l() == null) goto L13;
        if (this.c.e() == null) goto L13;
        this.d.F(this.c);
    }

    @Override // com.yy.hiyo.wallet.prop.common.combo.c
    public void onFinish() {
        m.l("ComboBtnPresenter", "finishCombo onFinish", new Object[0]);
        c();
    }
}
