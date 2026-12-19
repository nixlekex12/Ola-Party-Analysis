package com.yy.game.module.gameroom.barrageview;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.appbase.ui.widget.FastInputView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a0;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.framework.core.ui.t;
import com.yy.weight.edit.FixEditTextView;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class c implements com.yy.framework.core.ui.dialog.frame.f {
    private FixEditTextView a;
    private YYImageView b;
    private FastInputView c;
    private com.yy.game.module.gameroom.barrageview.b d;
    private Dialog f;
    private Activity g;
    private List<String> h;
    private boolean i;
    private ViewTreeObserver.OnGlobalLayoutListener j;
    private boolean k;
    private String l;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View a;
        final /* synthetic */ c b;

        a(c r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (c.a(this.b) == null) goto L8;
            if ((c.a(this.b).getWindow().getDecorView().getHeight() - this.a.getHeight()) <= 100) goto L8;
            com.yy.game.gamemodule.pkgame.gameresult.b.a.a("open_keyboard", c.b(this.b).s());
        L8:
            if (c.c(this.b).isFocused() == true) goto L10;
            return;
        L10:
            if (a1.h() == 1) goto L12;
            return;
        L12:
            if (c.d(this.b) == true) goto L14;
            return;
        L14:
            if (c.e(this.b) == true) goto L22;
            c.f(this.b, true);
            if (c.a(this.b) == null) goto L23;
            t.B(c.a(this.b), c.c(this.b));
            return;
        L23:
            return;
        }
    }

    class b implements DialogInterface.OnDismissListener {
        final /* synthetic */ ViewTreeObserver a;
        final /* synthetic */ Window b;
        final /* synthetic */ c c;

        b(c r1, ViewTreeObserver r2, Window r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r2) {
            if (this.a.isAlive() == false) goto L7;
            c r3 = this.c;
            ViewTreeObserver r0 = this.a;
        L5:
            c.g(r3, r0);
        L21:
            if (c.b(this.c) == null) goto L23;
            c.b(this.c).ci();
        L23:
            c.h(this.c);
            return;
        L7:
            if (c.c(this.c).isShown() == false) goto L11;
            r3 = this.c;
            View r1 = c.c(r3);
        L9:
            r0 = r1.getViewTreeObserver();
            goto L5
        L11:
            if (this.b.getDecorView() == null) goto L14;
            c.g(this.c, this.b.getDecorView().getViewTreeObserver());
        L14:
            if (c.a(this.c) == null) goto L21;
            if (c.a(this.c).getWindow() == null) goto L21;
            if (c.a(this.c).getWindow().getDecorView() == null) goto L21;
            r3 = this.c;
            r1 = c.a(r3).getWindow().getDecorView();
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.game.module.gameroom.barrageview.c$c, reason: collision with other inner class name */
    class C0982c implements TextWatcher {
        final /* synthetic */ c a;

        C0982c(c r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            c.i(this.a).setEnabled(p1.G(r2.toString()));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class d implements com.yy.appbase.ui.widget.e {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.widget.e
        public void a() {
        }

        @Override // com.yy.appbase.ui.widget.e
        public void b(String r3) {
            if (c.b(this.a) == null) goto L5;
            c.b(this.a).S2(r3);
            com.yy.game.gamemodule.pkgame.gameresult.b.a.a("quick_msg", c.b(this.a).s());
        L5:
            a0.b(c.a(this.a), c.c(this.a));
            c.j(this.a).dismiss();
        }
    }

    class e implements View.OnClickListener {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (c.b(this.a) == null) goto L6;
            c.b(this.a).S2(c.c(this.a).getText().toString());
            c.c(this.a).setText("");
            a0.b(c.a(this.a), c.c(this.a));
            com.yy.game.gamemodule.pkgame.gameresult.b.a.a("enter_msg", c.b(this.a).s());
            c.j(this.a).dismiss();
            return;
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ c a;

        f(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.k();
        }
    }

    public c(Activity r2, com.yy.game.module.gameroom.barrageview.b r3, List<String> r4) {
        this.l = "";
        this.g = r2;
        this.d = r3;
        this.h = r4;
    }

    static /* synthetic */ Activity a(c r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.game.module.gameroom.barrageview.b b(c r0) {
        return r0.d;
    }

    static /* synthetic */ FixEditTextView c(c r0) {
        return r0.a;
    }

    static /* synthetic */ boolean d(c r0) {
        return r0.i;
    }

    static /* synthetic */ boolean e(c r0) {
        return r0.k;
    }

    static /* synthetic */ boolean f(c r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ void g(c r0, ViewTreeObserver r1) {
        r0.n(r1);
    }

    static /* synthetic */ void h(c r0) {
        r0.m();
    }

    static /* synthetic */ YYImageView i(c r0) {
        return r0.b;
    }

    static /* synthetic */ Dialog j(c r0) {
        return r0.f;
    }

    private void l(View r3) {
        this.a = (FixEditTextView) r3.findViewById(R.id.et_input);
        this.b = (YYImageView) r3.findViewById(R.id.iv_send);
        FastInputView r0 = (FastInputView) r3.findViewById(R.id.fiv);
        this.c = r0;
        r0.setText(this.h);
        this.a.addTextChangedListener(new C0982c(this));
        this.c.setFastInputCallBack(new d(this));
        this.b.setOnClickListener(new e(this));
        r3.setOnClickListener(new f(this));
        this.b.setEnabled(false);
    }

    private void m() {
    }

    private void n(ViewTreeObserver r2) {
        ViewTreeObserver.OnGlobalLayoutListener r0 = this.j;
        if (r0 == null) goto L7;
        if (r2 == null) goto L8;
        r2.removeOnGlobalLayoutListener(r0);
        return;
    L8:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.r;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r8) {
        this.f = r8;
        Window r0 = r8.getWindow();
        View r1 = LayoutInflater.from(r8.getContext()).inflate(R.layout.game_input_barrage_messgae_dialog, null);
        l(r1);
        r0.setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
        r8.setContentView(r1);
        r8.setCancelable(true);
        r8.setCanceledOnTouchOutside(true);
        WindowManager.LayoutParams r3 = r0.getAttributes();
        r3.gravity = 80;
        r3.height = -1;
        r3.width = -1;
        r0.setAttributes(r3);
        r0.setWindowAnimations(R.style.DialogAnimation);
        r0.clearFlags(131072);
        r0.setSoftInputMode(20);
        ViewTreeObserver r4 = this.a.getViewTreeObserver();
        a r5 = new a(this, r1);
        this.j = r5;
        r4.addOnGlobalLayoutListener(r5);
        InputFilter r2 = p1.i();
        this.a.setFilters(new InputFilter[]{r2, new InputFilter.LengthFilter(50)});
        r8.setOnDismissListener(new b(this, r4, r0));
        this.a.requestFocus();
    }

    public void k() {
        a0.b(this.g, this.a);
        this.f.dismiss();
    }

    public void o(String r1) {
        this.l = r1;
    }

    public void p(List<String> r2) {
        FastInputView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void q(boolean r1) {
        this.i = r1;
    }
}
