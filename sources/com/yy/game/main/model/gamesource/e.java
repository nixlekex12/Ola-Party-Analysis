package com.yy.game.main.model.gamesource;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.yy.framework.core.ui.dialog.frame.f {
    private View a;
    private g b;
    private Dialog c;

    public e(g r1) {
        this.b = r1;
    }

    public static /* synthetic */ void a(e r0, View r1) {
        r0.g(r1);
    }

    public static /* synthetic */ void b(e r0, DialogInterface r1) {
        r0.i(r1);
    }

    public static /* synthetic */ void c(Dialog r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void d(e r0, View r1) {
        r0.h(r1);
    }

    private static /* synthetic */ void f(Dialog r0, View r1) {
        r0.dismiss();
    }

    private /* synthetic */ void g(View r1) {
        g r2 = this.b;
        if (r2 == null) goto L6;
        r2.onClick();
        return;
    }

    private /* synthetic */ void h(View r2) {
        View r3 = this.a;
        r3.setSelected(!r3.isSelected());
    }

    private /* synthetic */ void i(DialogInterface r2) {
        g r3 = this.b;
        if (r3 == null) goto L6;
        r3.c(this.a.isSelected());
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void e() {
        Dialog r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.c.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.z;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(final Dialog r3) {
        this.c = r3;
        r3.setContentView(R.layout.dialog_game_source);
        r3.setCancelable(true);
        r3.setCanceledOnTouchOutside(false);
        this.a = r3.findViewById(R.id.selector_icon);
        r3.findViewById(R.id.btn_close).setOnClickListener(new a(r3));
        r3.findViewById(R.id.btn_got_it).setOnClickListener(new b(this));
        r3.findViewById(R.id.selector).setOnClickListener(new c(this));
        r3.setOnDismissListener(new d(this));
    }
}
