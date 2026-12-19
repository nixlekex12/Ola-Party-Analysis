package com.yy.framework.core.ui.dialog.frame;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextPaint;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class h implements com.yy.base.bridge.c {
    private static int c = Integer.MIN_VALUE;
    public Dialog a;
    public WeakReference<Context> b;

    class a extends com.yy.framework.core.ui.dialog.frame.YYDialog.a {
        final /* synthetic */ h c;

        a(h r1, Context r2) {
            this.c = r1;
            super(r2);
        }

        @Override // android.app.Dialog
        public void setContentView(int r4) {
            YYFrameLayout r0 = new YYFrameLayout(getContext());
            View r5 = LayoutInflater.from(getContext()).inflate(r4, r0, true);
            if ((r5.getLayoutParams() instanceof FrameLayout.LayoutParams) == false) goto L5;
            FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r5.getLayoutParams();
            r6.gravity = h.c(this.c, r6.gravity);
        L5:
            setContentView(r0, new FrameLayout.LayoutParams(-1, -1));
        }

        @Override // android.app.Dialog
        public void setContentView(@NonNull View r2) {
            setContentView(r2, r2.getLayoutParams());
        }

        @Override // android.app.Dialog
        public void setContentView(@NonNull View r2, @Nullable ViewGroup.LayoutParams r3) {
            h.b(this.c, r2, r3);
            super.setContentView(r2, r2.getLayoutParams());
        }
    }

    class b implements AdapterView.OnItemClickListener {
        final /* synthetic */ PopupWindow a;
        final /* synthetic */ com.yy.framework.core.ui.dialog.popmenu.d b;
        final /* synthetic */ h c;

        b(h r1, PopupWindow r2, com.yy.framework.core.ui.dialog.popmenu.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
            this.a.dismiss();
            com.yy.framework.core.ui.dialog.popmenu.d r5 = this.b;
            if (r5 == null) goto L6;
            r5.a(this.a, r3);
            return;
        }
    }

    static {
    }

    public h(Context r2) {
        this.b = new WeakReference(r2);
    }

    static /* bridge */ /* synthetic */ void b(h r0, View r1, ViewGroup.LayoutParams r2) {
        r0.o(r1, r2);
    }

    static /* bridge */ /* synthetic */ int c(h r0, int r1) {
        return r0.p(r1);
    }

    private com.yy.framework.core.ui.dialog.frame.YYDialog.a e() {
        Context r0 = this.b.get();
        if (r0 != null) goto L5;
        r0 = com.yy.base.g.b;
    L5:
        a r1 = new a(this, r0);
        r1.setCancelable(true);
        r1.setCanceledOnTouchOutside(true);
        return r1;
    }

    private com.yy.framework.core.ui.dialog.frame.YYDialog.a f() {
        Context r0 = this.b.get();
        if (r0 != null) goto L5;
        r0 = com.yy.base.g.b;
    L5:
        com.yy.framework.core.ui.dialog.frame.YYDialog.c r1 = new com.yy.framework.core.ui.dialog.frame.YYDialog.c(r0);
        r1.setCancelable(true);
        r1.setCanceledOnTouchOutside(true);
        return r1;
    }

    private void h(Dialog r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.dismiss();
    }

    public static int i() {
        return c;
    }

    private boolean l(f r4, Boolean r5) {
        if (d() == true) goto L6;
        m.l("DialogLinkManager", "showTitleMessageClickableOkCancelDialog ActivityInvalid....", new Object[0]);
        return false;
    L6:
        Dialog r0 = this.a;
        if (r0 == null) goto L12;
        if (r0.isShowing() == false) goto L12;
        h(this.a);
    L12:
        if (r5.booleanValue() == false) goto L14;
        com.yy.framework.core.ui.dialog.frame.YYDialog.a r6 = f();
    L15:
        this.a = r6;
        Dialog r7 = this.a;
        if (r7 != null) goto L19;
        m.d("DialogLinkManager", "innerShowDialog mDialog is null", new Object[0]);
        return false;
    L19:
        r4.beforeShow(r7);
        w(r7);
        r4.init(r7);
        ViewGroup r8 = (ViewGroup) r7.getWindow().findViewById(R.id.content);     // Catch: Exception -> L22
        o(r8.getChildAt(0), r8.getChildAt(0).getLayoutParams());     // Catch: Exception -> L22
    L25:
        c = r4.getId();
        return true;
    L22:
        e = move-exception;
        m.e("DialogLinkManager", e);
        if (com.yy.base.g.f == false) goto L25;
        throw e;
    L14:
        r6 = e();
        goto L15
    }

    public static boolean n() {
        if (c == Integer.MIN_VALUE) goto L5;
        return true;
    L5:
        return false;
    }

    private void o(@NonNull View r3, @Nullable ViewGroup.LayoutParams r4) {
        if (r4 == null) goto L4;
    L6:
        r3.setLayoutParams(r4);
    L8:
        if ((r3.getLayoutParams() instanceof FrameLayout.LayoutParams) == false) goto L11;
        FrameLayout.LayoutParams r5 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        r5.gravity = p(r5.gravity);
    L11:
        if ((r3 instanceof ViewGroup) == false) goto L24;
        ViewGroup r6 = (ViewGroup) r3;
        if (r6.getChildCount() != 1) goto L25;
        View r7 = r6.getChildAt(0);
        ViewGroup.LayoutParams r0 = r7.getLayoutParams();
        if ((r0 instanceof FrameLayout.LayoutParams) == false) goto L18;
        FrameLayout.LayoutParams r8 = (FrameLayout.LayoutParams) r7.getLayoutParams();
        r8.gravity = p(((FrameLayout.LayoutParams) r0).gravity);
        return;
    L18:
        if ((r0 instanceof RelativeLayout.LayoutParams) == false) goto L21;
        ((RelativeLayout.LayoutParams) r7.getLayoutParams()).addRule(14);
        return;
    L21:
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L28;
        ((ConstraintLayout.LayoutParams) r7.getLayoutParams()).d = 0;
        ((ConstraintLayout.LayoutParams) r7.getLayoutParams()).g = 0;
        return;
    L28:
        return;
    L25:
        return;
    L24:
        return;
    L4:
        if (r3.getLayoutParams() != null) goto L8;
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(-1, -1);
        r9.gravity = 17;
        ViewGroup.LayoutParams r10 = r9;
        goto L6
    }

    private int p(int r3) {
        if (r3 != (-1)) goto L6;
        return 1;
    L6:
        return r3 | 1;
    }

    public static void q(boolean r3) {
        m.l("DialogLinkManager", "onMainActivityWindowFocusChanged hasFocus: %b, sShowingDialogId: %d", new Object[]{Boolean.valueOf(r3), Integer.valueOf(c)});
        if (r3 == false) goto L6;
        c = Integer.MIN_VALUE;
        return;
    }

    private void w(Dialog r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        com.yy.framework.core.ui.dialog.frame.YYDialog.b.addShowDialog(r1);
        r1.show();
    }

    public void A(f r4) {
        if (d() == true) goto L6;
        m.l("DialogLinkManager", "showTransparentDialog ActivityInvalid....", new Object[0]);
        return;
    L6:
        Dialog r0 = this.a;
        if (r0 != null) goto L9;
    L11:
        com.yy.framework.core.ui.dialog.frame.YYDialog.b r1 = new com.yy.framework.core.ui.dialog.frame.YYDialog.b(this.b.get(), com.live.party.R.style.CusTransparentDialog);
        this.a = r1;
        w(r1);
        r4.init(this.a);
        return;
    L9:
        if (r0.isShowing() == false) goto L11;
        h(this.a);
        goto L11
    }

    @Override // com.yy.base.bridge.c
    public void a() {
        WeakReference<Context> r0 = this.b;
        if (r0 != null) goto L5;
    L15:
        Dialog r1 = this.a;
        if (r1 == null) goto L19;
        m.l("DialogLinkManager", "release Dialog:%s!", new Object[]{r1});
        this.a = null;
        return;
    L19:
        return;
    L5:
        if (r0.get() == null) goto L15;
        Dialog r2 = this.a;
        if (r2 == null) goto L15;
        if (r2.getWindow() == null) goto L15;
        if ((this.b.get() instanceof Activity) == true) goto L13;
    L14:
        h(this.a);
        goto L15
    L13:
        if (((Activity) this.b.get()).isFinishing() == true) goto L15;
        goto L14
    }

    @TargetApi(17)
    public boolean d() {
        WeakReference<Context> r0 = this.b;
        if (r0 != null) goto L5;
    L27:
        m.w("DialogLinkManager", "Fragment " + this + " not attached to Activity", new Object[0]);
        return false;
    L5:
        if (r0.get() == null) goto L27;
        Dialog r1 = this.a;
        if (r1 == null) goto L14;
        if (r1.getWindow() != null) goto L14;
        m.w("DialogLinkManager", "window null", new Object[0]);
        return false;
    L14:
        if ((this.b.get() instanceof Activity) == false) goto L20;
        if (((Activity) this.b.get()).isFinishing() == false) goto L20;
        m.w("DialogLinkManager", "activity is finishing", new Object[0]);
        return false;
    L20:
        if ((this.b.get() instanceof Activity) == true) goto L22;
        return true;
    L22:
        if (((Activity) this.b.get()).isDestroyed() == false) goto L29;
        m.w("DialogLinkManager", "activity is isDestroyed", new Object[0]);
        return false;
    L29:
        return true;
    }

    public void g() {
        a();
        this.a = null;
    }

    public int j() {
        Dialog r0 = this.a;
        if (r0 != null) goto L5;
    L10:
        Dialog r1 = this.a;
        if (r1 != null) goto L13;
        return 0;
    L13:
        if (r1.isShowing() == false) goto L20;
        KeyEvent.Callback r2 = this.a;
        if ((r2 instanceof f) == true) goto L17;
        return 0;
    L17:
        return ((f) r2).getId();
    L20:
        return 0;
    L5:
        if (r0.isShowing() == false) goto L10;
        Dialog r3 = this.a;
        if ((r3 instanceof com.yy.framework.core.ui.dialog.popmenu.b) == false) goto L10;
        return ((com.yy.framework.core.ui.dialog.popmenu.b) r3).s();
    }

    public float k(Context r2, String r3, int r4) {
        TextPaint r0 = new TextPaint();
        r0.setTextSize(r2.getResources().getDisplayMetrics().scaledDensity * r4);
        return r0.measureText(r3);
    }

    public boolean m() {
        Dialog r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isShowing() == false) goto L7;
        return true;
    }

    public void r(DialogInterface.OnDismissListener r2) {
        Dialog r0 = this.a;
        if (r0 == null) goto L6;
        r0.setOnDismissListener(r2);
        return;
    }

    public void s(int r8, String r9, List<com.yy.framework.core.ui.dialog.popmenu.a> r10, String r11, boolean r12, boolean r13) {
        if (d() == true) goto L6;
        m.l("DialogLinkManager", "showCommonPopupDialog ActivityInvalid..", new Object[0]);
        return;
    L6:
        Dialog r0 = this.a;
        if (r0 != null) goto L9;
    L11:
        WeakReference<Context> r1 = this.b;
        if (r1 != null) goto L14;
        return;
    L14:
        if (r1.get() == null) goto L19;
        com.yy.framework.core.ui.dialog.popmenu.b r2 = new com.yy.framework.core.ui.dialog.popmenu.b(r8, this.b.get(), r9, r10, r11);
        this.a = r2;
        r2.setCancelable(r12);
        this.a.setCanceledOnTouchOutside(r13);
        w(this.a);
        return;
    L19:
        return;
    L9:
        if (r0.isShowing() == false) goto L11;
        this.a.hide();
        goto L11
    }

    public void t(int r8, List<com.yy.framework.core.ui.dialog.popmenu.a> r9, boolean r10, boolean r11) {
        s(r8, null, r9, "", r10, r11);
    }

    public void u(String r3, List<com.yy.framework.core.ui.dialog.popmenu.a> r4, String r5, boolean r6, boolean r7) {
        if (d() == true) goto L6;
        m.l("DialogLinkManager", "showCommonPopupDialog ActivityInvalid..", new Object[0]);
        return;
    L6:
        Dialog r0 = this.a;
        if (r0 != null) goto L9;
    L11:
        WeakReference<Context> r1 = this.b;
        if (r1 != null) goto L14;
        return;
    L14:
        if (r1.get() == null) goto L19;
        com.yy.framework.core.ui.dialog.popmenu.b r2 = new com.yy.framework.core.ui.dialog.popmenu.b(this.b.get(), r3, r4, r5);
        this.a = r2;
        r2.setCancelable(r6);
        this.a.setCanceledOnTouchOutside(r7);
        w(this.a);
        return;
    L19:
        return;
    L9:
        if (r0.isShowing() == false) goto L11;
        this.a.hide();
        goto L11
    }

    public void v(List<com.yy.framework.core.ui.dialog.popmenu.a> r7, boolean r8, boolean r9) {
        u(null, r7, "", r8, r9);
    }

    public boolean x(f r2) {
        if (i.a(r2) == false) goto L7;
        return false;
    L7:
        return l(r2, Boolean.FALSE);
    }

    public boolean y(f r2) {
        return l(r2, Boolean.TRUE);
    }

    public PopupWindow z(View r11, String[] r12, int[] r13, boolean r14, com.yy.framework.core.ui.dialog.popmenu.d r15) {
        if (d() == true) goto L6;
        m.l("DialogLinkManager", "showPopupMenuDialog ActivityInvalid....", new Object[0]);
        return null;
    L6:
        int r0 = w0.d(150.0f);
        int r3 = r12.length;
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L12;
        String r5 = r12[r4];
        if ((k(com.yy.base.g.b, r5, 13) + w0.d(60.0f)) <= r0) goto L11;
        r0 = (int) (k(com.yy.base.g.b, r5, 13) + w0.d(60.0f));
    L11:
        r4 = r4 + 1;
        goto L7
    L12:
        Context r6 = this.b.get();
        View r1 = LayoutInflater.from(r6).inflate(com.live.party.R.layout.layout_items_dialog, null, false);
        PopupWindow r7 = new PopupWindow(r6);
        r7.setBackgroundDrawable(new ColorDrawable(0));
        r7.setOutsideTouchable(true);
        r7.setTouchable(true);
        r7.setFocusable(true);
        r7.setContentView(r1);
        r7.setWidth(r0);
        r7.setHeight((x0.d(com.live.party.R.dimen.popup_menu_height) * r12.length) + 66);
        ListView r2 = (ListView) r1.findViewById(com.live.party.R.id.list_view);
        r2.setAdapter(new com.yy.framework.core.ui.dialog.popmenu.c(r6, r12, r13));
        r2.setOnItemClickListener(new b(this, r7, r15));
        if (r14 == false) goto L15;
        r7.showAsDropDown(r11);
    L15:
        return r7;
    }
}
