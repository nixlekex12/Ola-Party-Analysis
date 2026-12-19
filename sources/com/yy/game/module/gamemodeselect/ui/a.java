package com.yy.game.module.gamemodeselect.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.toast.e;
import com.yy.appbase.ui.toast.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.game.module.gamemodeselect.b;

/* JADX INFO: loaded from: classes5.dex */
public class a implements f, View.OnClickListener, DialogInterface.OnDismissListener {
    private com.yy.game.module.gamemodeselect.adapter.a a;
    private b b;
    private View c;
    private View d;
    private RecyclerView f;
    private RecycleImageView g;
    private e h;
    private FrameLayout i;
    private boolean j;

    /* JADX INFO: renamed from: com.yy.game.module.gamemodeselect.ui.a$a, reason: collision with other inner class name */
    class ViewOnSystemUiVisibilityChangeListenerC0978a implements View.OnSystemUiVisibilityChangeListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        ViewOnSystemUiVisibilityChangeListenerC0978a(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int r2) {
            View r0 = this.a.getWindow().getDecorView();
            r0.setSystemUiVisibility((1796 | 2) | 4096);
        }
    }

    public a(com.yy.game.module.gamemodeselect.adapter.a r1, b r2) {
        this.a = r1;
        this.b = r2;
    }

    private void a(Context r4) {
        View r0 = LayoutInflater.from(r4).inflate(R.layout.mode_select_window_layout, null);
        this.c = r0;
        this.g = (RecycleImageView) r0.findViewById(R.id.iv_bg);
        View r1 = this.c.findViewById(R.id.iv_cancel);
        this.d = r1;
        r1.setOnClickListener(this);
        RecyclerView r2 = (RecyclerView) this.c.findViewById(R.id.mode_list);
        this.f = r2;
        r2.setLayoutManager(new LinearLayoutManager(r4));
        this.f.setAdapter(this.a);
        this.i = (FrameLayout) this.c.findViewById(R.id.fl_toast);
    }

    public void b(boolean r1) {
        this.j = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public void c(String r4) {
        View r0 = this.c;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.h != null) goto L8;
        e r1 = new e(r0.getContext());
        this.h = r1;
        this.i.addView(r1.e());
        this.h.j(true);
    L8:
        g r2 = new g();
        r2.a = r4;
        r2.c = x0.b(R.color.error_toast_bg);
        r2.b = 4000;
        this.h.l(r2);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return 0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.getWindow() == null) goto L15;
        a(r5.getContext());
        r5.setCanceledOnTouchOutside(false);
        if (this.b == null) goto L9;
        WindowManager.LayoutParams r1 = r5.getWindow().getAttributes();
        r1.width = this.b.Yi();
        r1.height = -1;
        r5.getWindow().setAttributes(r1);
    L9:
        r5.getWindow().setDimAmount(0.9f);
        r5.getWindow().setWindowAnimations(0);
        if (this.j == false) goto L12;
        r5.getWindow().getDecorView().setSystemUiVisibility(2);
        r5.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC0978a(this, r5));
    L12:
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        r5.setContentView(this.c, r0);
        r5.setOnDismissListener(this);
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        if (r2.getId() != R.id.iv_cancel) goto L8;
        b r3 = this.b;
        if (r3 == null) goto L9;
        r3.Yb();
        return;
    L9:
        return;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r1) {
        b r2 = this.b;
        if (r2 == null) goto L6;
        r2.onCanceled();
        return;
    }
}
