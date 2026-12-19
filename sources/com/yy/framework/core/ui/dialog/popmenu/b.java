package com.yy.framework.core.ui.dialog.popmenu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.live.party.R;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {
    protected ViewGroup a;
    private int b;
    private ViewGroup c;
    private TextView d;
    private TextView f;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.framework.core.ui.dialog.popmenu.a a;
        final /* synthetic */ b b;

        a(b r1, com.yy.framework.core.ui.dialog.popmenu.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.framework.core.ui.dialog.popmenu.a r2 = this.a;
            if (r2 == null) goto L7;
            com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a r3 = r2.c;
            if (r3 == null) goto L7;
            r3.onClick();
        L7:
            this.b.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.yy.framework.core.ui.dialog.popmenu.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC0859b implements View.OnClickListener {
        final /* synthetic */ com.yy.framework.core.ui.dialog.popmenu.a a;
        final /* synthetic */ b b;

        ViewOnClickListenerC0859b(b r1, com.yy.framework.core.ui.dialog.popmenu.a r2) {
            this.b = r1;
            this.a = r2;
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

    public b(int r2, Context r3, String r4, List<com.yy.framework.core.ui.dialog.popmenu.a> r5, com.yy.framework.core.ui.dialog.popmenu.a r6) {
        super(r3, R.style.Dialog_Fullscreen);
        this.b = r2;
        ViewGroup r7 = (ViewGroup) View.inflate(getContext(), v(), null);
        this.c = r7;
        this.a = (ViewGroup) r7.findViewById(R.id.ll_more);
        this.d = (TextView) this.c.findViewById(R.id.tv_message);
        TextView r8 = (TextView) this.c.findViewById(R.id.btn_cancel);
        this.f = r8;
        r8.setOnClickListener(new a(this, r6));
        setContentView(this.c);
        Window r9 = getWindow();
        WindowManager.LayoutParams r10 = r9.getAttributes();
        r10.height = -2;
        r9.setGravity(80);
        r9.setAttributes(r10);
        r9.setWindowAnimations(R.style.DialogAnimation);
        if (r5 != null) goto L5;
    L19:
        if (r6 == null) goto L30;
        CharSequence r11 = r6.a;
        if (r11 != null) goto L23;
        return;
    L23:
        if (r11.length() == 0) goto L32;
        this.f.setVisibility(0);
        this.f.setText(r6.a);
        return;
    L32:
        return;
    L30:
        return;
    L5:
        if (r5.size() <= 0) goto L19;
        if (r4 != null) goto L8;
    L10:
        this.a.setVisibility(0);
        int r12 = 0;
    L12:
        if (r12 >= r5.size()) goto L19;
        if (r12 != 0) goto L17;
        if (r4 == null) goto L18;
        if (r4.isEmpty() == false) goto L17;
    L18:
        r(r5.get(r12));
        r12 = r12 + 1;
    L17:
        p();
        goto L18
    L8:
        if (r4.isEmpty() == true) goto L10;
        z(r4);
        goto L10
    }

    public b(int r7, Context r8, String r9, List<com.yy.framework.core.ui.dialog.popmenu.a> r10, String r11) {
        this(r7, r8, r9, r10, new com.yy.framework.core.ui.dialog.popmenu.a(r11, null));
    }

    public b(Context r7, String r8, List<com.yy.framework.core.ui.dialog.popmenu.a> r9, String r10) {
        this(0, r7, r8, r9, new com.yy.framework.core.ui.dialog.popmenu.a(r10, null));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r1) {
    }

    public void p() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_common_popup_dialog_divider, this.a, false);
        r0.setVisibility(0);
        ViewGroup r1 = this.a;
        r1.addView(r0, r1.getChildCount());
    }

    public void r(com.yy.framework.core.ui.dialog.popmenu.a r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        TextView r0 = (TextView) LayoutInflater.from(getContext()).inflate(r5.b, this.a, false);
        r0.setText(r5.a);
        r0.setOnClickListener(new ViewOnClickListenerC0859b(this, r5));
        r0.setId(this.a.getChildCount() + 135798642);
        ViewGroup r6 = this.a;
        r6.addView(r0, r6.getChildCount());
    }

    public int s() {
        return this.b;
    }

    public int v() {
        return R.layout.layout_common_popup_dialog;
    }

    public void z(String r3) {
        this.d.setVisibility(0);
        this.d.setText(r3);
    }
}
