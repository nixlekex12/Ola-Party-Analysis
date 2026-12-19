package com.yy.hiyo.login.guest;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import com.live.party.R;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.login.bean.JLoginTypeInfo;
import com.yy.hiyo.login.view.LoginBigButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class b implements f, View.OnClickListener {
    private d a;
    private View b;
    private LinearLayout c;
    private YYImageView d;
    private boolean f;
    private int g;
    private JLoginTypeInfo h;
    private boolean i;

    class a extends u.i {
        final /* synthetic */ Dialog a;
        final /* synthetic */ b b;

        a(b r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.isShowing() == false) goto L6;
            this.a.setCancelable(true);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.login.guest.b$b, reason: collision with other inner class name */
    class DialogInterfaceOnDismissListenerC2054b implements DialogInterface.OnDismissListener {
        final /* synthetic */ b a;

        DialogInterfaceOnDismissListenerC2054b(b r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            b.a(this.a);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (b.b(this.a) == null) goto L6;
            b.b(this.a).c();
            return;
        }
    }

    public interface d {
        void a(int r1);

        void c();
    }

    public b(Context r2, JLoginTypeInfo r3, int r4, boolean r5) {
        this.h = r3;
        this.g = r4;
        this.f = r5;
        View r6 = View.inflate(r2, e(), null);
        this.b = r6;
        g(r6);
        f();
        c();
        ArrayList r7 = new ArrayList(2);
        int r8 = this.g;
        LoginTypeData r9 = LoginTypeData.GUEST;
        if (r8 != r9.getType()) goto L5;
        this.i = true;
    L8:
        r7.add(r9);
        i(r7);
        return;
    L5:
        this.i = false;
        LoginTypeData r10 = LoginTypeData.of(r4);
        if (r10.checkValid() == false) goto L8;
        r7.add(r10);
        goto L8
    }

    static /* synthetic */ void a(b r0) {
        r0.j();
    }

    static /* synthetic */ d b(b r0) {
        return r0.a;
    }

    private void c() {
        JLoginTypeInfo r0 = this.h;
        if (r0 == null) goto L6;
        com.yy.base.event.kvo.a.h(r0, this, "receiveLoginUpdateUpdate");
        com.yy.base.event.kvo.a.a(this.h, this, "receiveLoginUpdateUpdate");
        return;
    }

    private static String d(String r5) {
        char[] r6 = r5.toLowerCase().toCharArray();
        int r2 = 0;
        boolean r3 = true;
    L4:
        if (r2 >= r6.length) goto L14;
        if (r3 == false) goto L10;
        if (Character.isLetter(r6[r2]) == false) goto L10;
        r6[r2] = Character.toUpperCase(r6[r2]);
        r3 = false;
    L12:
        r2 = r2 + 1;
    L10:
        if (Character.isWhitespace(r6[r2]) == false) goto L12;
        r3 = true;
        goto L12
    L14:
        return String.valueOf(r6);
    }

    @LayoutRes
    private int e() {
        return R.layout.guest_login_page;
    }

    private void f() {
        this.d.setOnClickListener(new c(this));
    }

    private void g(View r3) {
        this.d = (YYImageView) r3.findViewById(R.id.close_btn);
        TextView r0 = (TextView) r3.findViewById(R.id.dialog_title);
        this.c = (LinearLayout) r3.findViewById(R.id.dialog_other_ways);
        r0.setText(d(x0.k(R.string.login_try_other_ways_span)));
    }

    private void i(List<LoginTypeData> r6) {
        if (r6 == null) goto L17;
        LinearLayout r0 = this.c;
        r0.removeAllViews();
        if (r6.size() <= 0) goto L23;
        Iterator<LoginTypeData> r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L24;
        LoginTypeData r1 = r7.next();
        if (r1 == null) goto L7;
        LoginBigButton r2 = LoginBigButton.J3(r1);
        com.yy.hiyo.login.bean.d r3 = r2.getData();
        if (r1 == LoginTypeData.GUEST) goto L13;
    L16:
        r2.setLayoutParams(new LinearLayout.LayoutParams(w0.d(180.0f), w0.d(40.0f)));
        r2.setOnClickListener(this);
        r0.addView(r2);
        com.yy.weight.press.a.a(r2);
        goto L7
    L13:
        if (this.i == true) goto L16;
        if (r3 == null) goto L16;
        r3.e = R.color.login_guest_text;
        r3.d = 0;
        r3.a = 0;
        r2.setData(r3);
        goto L16
    L24:
        return;
    L23:
        return;
    }

    private void j() {
        JLoginTypeInfo r0 = this.h;
        if (r0 == null) goto L6;
        com.yy.base.event.kvo.a.h(r0, this, "receiveLoginUpdateUpdate");
        return;
    }

    private void k(LoginTypeData r6) {
        LinearLayout r0 = this.c;
        int r2 = 0;
    L4:
        if (r2 >= r0.getChildCount()) goto L12;
        if ((r0.getChildAt(r2) instanceof LoginBigButton) == false) goto L11;
        LoginBigButton r3 = (LoginBigButton) r0.getChildAt(r2);
        if (r6.isVisible() == false) goto L10;
        r3.setVisibility(0);
        goto L11
    L10:
        r3.setVisibility(8);
    L11:
        r2 = r2 + 1;
        goto L4
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.v;
    }

    public void h(d r1) {
        this.a = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        r4.getWindow().setLayout(-1, -1);
        r4.setContentView(this.b, new ViewGroup.LayoutParams(-1, -1));
        r4.setCanceledOnTouchOutside(false);
        if (this.f == false) goto L5;
        r4.setCancelable(true);
        u.X(new a(this, r4), 1200);
    L5:
        r4.setOnDismissListener(new DialogInterfaceOnDismissListenerC2054b(this));
        Animation r5 = AnimationUtils.loadAnimation(this.b.getContext(), R.anim.slide_in_from_top_overshoot);
        this.b.startAnimation(r5);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if ((r2 instanceof LoginBigButton) == false) goto L10;
        LoginBigButton r3 = (LoginBigButton) r2;
        if (this.a == null) goto L11;
        com.yy.hiyo.login.bean.d r4 = r3.getData();
        if (r4 == null) goto L12;
        this.a.a(r4.b.getType());
        return;
    L12:
        return;
    L11:
        return;
    }

    @KvoMethodAnnotation(name = "updateTypeList", sourceClass = JLoginTypeInfo.class)
    public void receiveLoginUpdateUpdate(com.yy.base.event.kvo.b r2) {
        List r3 = (List) r2.o();
        if (r.f(r3) == true) goto L8;
        Iterator r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        k((LoginTypeData) r4.next());
        goto L6
    L10:
        return;
    }
}
