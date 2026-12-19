package com.yy.hiyo.login.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.phone.windows.u;
import com.yy.hiyo.login.phone.windows.w;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public class LoginBigButton extends YYConstraintLayout implements com.yy.hiyo.login.view.a<com.yy.hiyo.login.bean.d> {
    private RecycleImageView d;
    private YYTextView f;
    private YYView g;
    private com.yy.hiyo.login.bean.d h;
    private w i;
    private u j;
    private boolean k;
    private boolean l;

    class a implements Runnable {
        final /* synthetic */ LoginBigButton a;

        a(LoginBigButton r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            LoginBigButton r0 = this.a;
            LoginBigButton.w3(r0, w.a(LoginBigButton.y3(r0), this.a.getMeasuredWidth(), 0));
            LoginBigButton.v3(this.a).b(1000);
            LoginBigButton r1 = this.a;
            LoginBigButton.z3(r1, u.h(r1, 0).i(5).j(new float[]{1.0f, 1.1f, 0.95f, 1.0f}));
            LoginBigButton r2 = this.a;
            LoginBigButton.B3(r2, r2.isEnabled());
        }
    }

    public LoginBigButton(Context r1) {
        super(r1);
        K3(null);
    }

    public LoginBigButton(Context r1, AttributeSet r2) {
        super(r1, r2);
        K3(r2);
    }

    public LoginBigButton(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        K3(r2);
    }

    static /* synthetic */ void B3(LoginBigButton r0, boolean r1) {
        r0.H3(r1);
    }

    static /* synthetic */ void C3(LoginBigButton r0, Canvas r1) {
        super.dispatchDraw(r1);
    }

    static /* synthetic */ void D3(LoginBigButton r0, Canvas r1) {
        super.draw(r1);
    }

    private void H3(boolean r3) {
        w r0 = this.i;
        if (r0 != null) goto L5;
    L9:
        u r1 = this.j;
        if (r1 != null) goto L12;
        return;
    L12:
        if (this.l == false) goto L18;
        if (r3 == false) goto L15;
        r1.l();
        return;
    L15:
        r1.n(true);
        return;
    L18:
        return;
    L5:
        if (this.k == false) goto L9;
        if (r3 == false) goto L8;
        r0.c();
        goto L9
    L8:
        r0.e();
        goto L9
    }

    public static LoginBigButton J3(LoginTypeData r2) {
        LoginBigButton r0 = new LoginBigButton(g.b);
        r0.setData(f.a(r2));
        if (r2.isVisible() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        if (r2 != LoginTypeData.PHONE) goto L9;
        r0.setContentDescription("login with phone");
    L9:
        return r0;
    L5:
        r1 = 8;
        goto L6
    }

    private /* synthetic */ void L3(Canvas r1) {
        C3(this, r1);
    }

    private /* synthetic */ void M3(Canvas r1) {
        D3(this, r1);
    }

    private /* synthetic */ void N3() {
        H3(isEnabled());
    }

    private /* synthetic */ void O3() {
        H3(isEnabled());
    }

    public static /* synthetic */ void r3(LoginBigButton r0) {
        r0.N3();
    }

    public static /* synthetic */ void s3(LoginBigButton r0, Canvas r1) {
        r0.L3(r1);
    }

    public static /* synthetic */ void t3(LoginBigButton r0) {
        r0.O3();
    }

    public static /* synthetic */ void u3(LoginBigButton r0, Canvas r1) {
        r0.M3(r1);
    }

    static /* synthetic */ w v3(LoginBigButton r0) {
        return r0.i;
    }

    static /* synthetic */ w w3(LoginBigButton r0, w r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ YYView y3(LoginBigButton r0) {
        return r0.g;
    }

    static /* synthetic */ u z3(LoginBigButton r0, u r1) {
        r0.j = r1;
        return r1;
    }

    public void K3(@Nullable AttributeSet r2) {
        View.inflate(getContext(), R.layout.login_big_button, this);
        com.yy.weight.press.c.d(this, 0.5f, 0.9f);
        this.d = (RecycleImageView) findViewById(R.id.type_icon);
        this.f = (YYTextView) findViewById(R.id.type_name);
        this.g = (YYView) findViewById(R.id.type_light);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(final Canvas r2) {
        com.yy.base.crash.b.e(this, "com.yy.hiyo.login.view.LoginBigButton#dispatchDraw", new e(this, r2));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.View
    public void draw(final Canvas r2) {
        com.yy.base.crash.b.e(this, "com.yy.hiyo.login.view.LoginBigButton#draw", new b(this, r2));
    }

    @Override // com.yy.hiyo.login.view.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.login.bean.a getData() {
        return getData();
    }

    @Override // com.yy.hiyo.login.view.a
    public com.yy.hiyo.login.bean.d getData() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new a(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w r0 = this.i;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        u r1 = this.j;
        if (r1 == null) goto L9;
        r1.n(false);
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (r2 != 0) goto L6;
        H3(isEnabled());
        return;
    L6:
        if (this.k == false) goto L11;
        w r3 = this.i;
        if (r3 == null) goto L11;
        r3.e();
    L11:
        if (this.l == false) goto L17;
        u r4 = this.j;
        if (r4 == null) goto L18;
        r4.n(true);
        return;
    L18:
        return;
    }

    public /* bridge */ /* synthetic */ void setData(@Nonnull com.yy.hiyo.login.bean.a r1) {
        setData((com.yy.hiyo.login.bean.d) r1);
    }

    public void setData(@Nonnull com.yy.hiyo.login.bean.d r3) {
        this.h = r3;
        if (r3.d == 0) goto L5;
        this.d.setVisibility(0);
        this.d.setImageResource(r3.d);
    L6:
        int r0 = r3.c;
        if (r0 == 0) goto L9;
        this.f.setText(r0);
    L9:
        int r1 = r3.e;
        if (r1 == 0) goto L12;
        this.f.setTextColor(x0.b(r1));
    L12:
        setBackgroundResource(r3.a);
        return;
    L5:
        this.d.setVisibility(8);
        goto L6
    }

    @Override // android.view.View
    public void setEnabled(boolean r1) {
        super.setEnabled(r1);
        H3(r1);
    }

    public void setShakeEnable(boolean r1) {
        this.l = r1;
        post(new d(this));
    }

    public void setSplashEnable(boolean r1) {
        this.k = r1;
        post(new c(this));
    }
}
