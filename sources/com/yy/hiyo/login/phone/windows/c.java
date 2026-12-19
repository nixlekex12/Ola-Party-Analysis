package com.yy.hiyo.login.phone.windows;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.bean.LoginSmallIconInfo;
import com.yy.hiyo.login.view.LoginSmallBtn;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c implements com.yy.framework.core.ui.dialog.frame.f, View.OnClickListener {
    private String a;
    private YYImageView b;
    private YYTextView c;
    private YYTextView d;
    private YYTextView f;
    private YYLinearLayout g;
    private d h;
    private boolean i;
    private String j;
    private String k;
    private int l;
    private Dialog m;
    private int n;
    private JLoginTypeInfo o;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ c b;

        a(c r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (c.a(this.a) == null) goto L6;
            c.a(this.a).xE();
        L6:
            if (c.b(this.a) == null) goto L9;
            c.b(this.a).dismiss();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.login.phone.windows.c$c, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC2061c implements DialogInterface.OnDismissListener {
        final /* synthetic */ c a;

        DialogInterfaceOnDismissListenerC2061c(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            if (c.a(this.a) == null) goto L5;
            c.a(this.a).onDismiss();
        L5:
            c.c(this.a);
        }
    }

    public interface d {
        void cN(LoginTypeData r1, int r2);

        void onDismiss();

        void xE();
    }

    public c(@NonNull JLoginTypeInfo r2, boolean r3, String r4, String r5, d r6) {
        this.a = "OtherLoginDialog";
        this.l = -1;
        this.o = r2;
        this.i = r3;
        this.j = r4;
        this.k = r5;
        this.h = r6;
    }

    static /* synthetic */ d a(c r0) {
        return r0.h;
    }

    static /* synthetic */ Dialog b(c r0) {
        return r0.m;
    }

    static /* synthetic */ void c(c r0) {
        r0.h();
    }

    private void d() {
        JLoginTypeInfo r0 = this.o;
        if (r0 == null) goto L6;
        com.yy.base.event.kvo.a.h(r0, this, "receiveLoginSecondUpdate");
        com.yy.base.event.kvo.a.a(this.o, this, "receiveLoginSecondUpdate");
        com.yy.base.event.kvo.a.h(this.o, this, "receiveLoginUpdateUpdate");
        com.yy.base.event.kvo.a.a(this.o, this, "receiveLoginUpdateUpdate");
        return;
    }

    private void e(Dialog r2, Window r3, String r4, String r5) {
        this.m = r2;
        this.b = (YYImageView) r3.findViewById(R.id.tv_login_dialog_close);
        this.c = (YYTextView) r3.findViewById(R.id.tv_login_return);
        this.d = (YYTextView) r3.findViewById(R.id.tv_login_dialog_content);
        this.f = (YYTextView) r3.findViewById(R.id.tv_login_dialog_title);
        this.g = (YYLinearLayout) r3.findViewById(R.id.ll_login_dialog_way);
        this.d.setText(r5);
        this.f.setText(r4);
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
        if (this.i == false) goto L5;
        r6.bottomMargin = x0.d(R.dimen.login_other_way_dialog_return_bottom);
        this.g.setLayoutParams(r6);
        YYTextView r7 = this.c;
        int r8 = 0;
    L6:
        r7.setVisibility(r8);
        this.b.setOnClickListener(new a(this, r2));
        this.c.setOnClickListener(new b(this));
        d();
        return;
    L5:
        r6.bottomMargin = x0.d(R.dimen.login_other_way_dialog_bottom);
        this.g.setLayoutParams(r6);
        r7 = this.c;
        r8 = 8;
        goto L6
    }

    private void g(List<LoginTypeData> r5) {
        if (r5 == null) goto L15;
        YYLinearLayout r0 = this.g;
        r0.removeAllViews();
        if (r5.size() <= 0) goto L25;
        Iterator<LoginTypeData> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L26;
        LoginTypeData r1 = r6.next();
        if (r1 == null) goto L7;
        if (r1.getType() == this.n) goto L7;
        if (r1 == LoginTypeData.GUEST) goto L7;
        LoginSmallBtn r2 = LoginSmallBtn.e(r0.getContext(), r1);
        r2.setLayoutParams(new LinearLayout.LayoutParams(LoginSmallBtn.f()));
        r2.setOnClickListener(this);
        r0.addView(r2);
        goto L7
    L26:
        return;
    L25:
        return;
    }

    private void h() {
        JLoginTypeInfo r0 = this.o;
        if (r0 == null) goto L6;
        com.yy.base.event.kvo.a.h(r0, this, "receiveLoginSecondUpdate");
        com.yy.base.event.kvo.a.h(this.o, this, "receiveLoginUpdateUpdate");
        return;
    }

    private void i(LoginTypeData r2) {
        com.yy.hiyo.login.utils.a.c(this.g, r2);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void f(int r1) {
        this.n = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return this.l;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        r4.setCancelable(true);
        r4.setCanceledOnTouchOutside(true);
        r4.setOnDismissListener(new DialogInterfaceOnDismissListenerC2061c(this));
        Window r0 = r4.getWindow();
        if (r0 == null) goto L6;
        r0.setContentView(R.layout.layout_login_dialog);
        e(r4, r0, this.j, this.k);
        this.l = com.yy.framework.core.ui.dialog.frame.g.l;
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if ((r3 instanceof LoginSmallBtn) == false) goto L9;
        LoginSmallIconInfo r4 = ((LoginSmallBtn) r3).getData();
        if (r4 == null) goto L9;
        d r0 = this.h;
        if (r0 == null) goto L9;
        r0.cN(r4.b, 2);
    L9:
        Dialog r5 = this.m;
        if (r5 == null) goto L13;
        r5.dismiss();
        return;
    }

    @KvoMethodAnnotation(name = "totalTypeList", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginSecondUpdate(com.yy.base.event.kvo.b r1) {
        g((List) r1.o());
    }

    @KvoMethodAnnotation(name = "updateTypeList", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginUpdateUpdate(com.yy.base.event.kvo.b r2) {
        List r3 = (List) r2.o();
        if (com.yy.base.utils.r.f(r3) == true) goto L8;
        Iterator r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        i((LoginTypeData) r4.next());
        goto L6
    L10:
        return;
    }
}
