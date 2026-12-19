package com.yy.hiyo.camera.camera;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a implements com.yy.framework.core.ui.dialog.frame.f {
    protected ViewGroup a;
    private TextView b;
    private List<com.yy.framework.core.ui.dialog.popmenu.a> c;
    private boolean d;
    private boolean f;
    private Context g;

    /* JADX INFO: renamed from: com.yy.hiyo.camera.camera.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC1198a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ a b;

        ViewOnClickListenerC1198a(a r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ com.yy.framework.core.ui.dialog.popmenu.a a;
        final /* synthetic */ Dialog b;
        final /* synthetic */ a c;

        b(a r1, com.yy.framework.core.ui.dialog.popmenu.a r2, Dialog r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a r2 = this.a.c;
            if (r2 == null) goto L5;
            r2.onClick();
        L5:
            this.b.dismiss();
        }
    }

    public a(Context r2, List<com.yy.framework.core.ui.dialog.popmenu.a> r3) {
        this.d = true;
        this.f = true;
        this.g = r2;
        this.c = r3;
    }

    public void a() {
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, 1);
        YYView r1 = new YYView(this.g);
        r1.setBackgroundColor(com.yy.base.utils.i.e("#E2E5Eb"));
        r1.setLayoutParams(r0);
        ViewGroup r2 = this.a;
        r2.addView(r1, r2.getChildCount());
    }

    public void b(com.yy.framework.core.ui.dialog.popmenu.a r5, Dialog r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        YYTextView r0 = new YYTextView(this.g);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(50.0f)));
        r0.setGravity(17);
        r0.setTextSize(1, 15.0f);
        r0.setTextColor(x0.b(R.color.black));
        r0.setText(r5.a);
        r0.setOnClickListener(new b(this, r5, r6));
        ViewGroup r7 = this.a;
        r7.addView(r0, r7.getChildCount());
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.h;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r4) {
        Window r0 = r4.getWindow();
        r4.setCancelable(this.f);
        r4.setCanceledOnTouchOutside(this.d);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_bottom_select_dialog);
        this.a = (ViewGroup) r0.findViewById(R.id.ll_more);
        TextView r1 = (TextView) r0.findViewById(R.id.btn_cancel);
        this.b = r1;
        r1.setOnClickListener(new ViewOnClickListenerC1198a(this, r4));
        WindowManager.LayoutParams r2 = r0.getAttributes();
        r2.height = -2;
        r2.width = -1;
        r0.setGravity(80);
        r0.setAttributes(r2);
        r0.setWindowAnimations(R.style.DialogAnimation);
        List<com.yy.framework.core.ui.dialog.popmenu.a> r3 = this.c;
        if (r3 != null) goto L8;
        return;
    L8:
        if (r3.size() <= 0) goto L19;
        int r5 = 0;
        this.a.setVisibility(0);
        int r6 = this.c.size();
    L10:
        if (r5 >= r6) goto L20;
        b(this.c.get(r5), r4);
        if (r5 >= (r6 - 1)) goto L14;
        a();
    L14:
        r5 = r5 + 1;
        goto L10
    L20:
        return;
    }
}
