package com.yy.hiyo.channel.component.announcement.ui;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.SelectStatus;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import net.ihago.inform.srv.mgr.PunishType;

/* JADX INFO: loaded from: classes6.dex */
public class i extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {
    private NoticeCountView a;
    private NoticeEditText b;
    private YYTextView c;
    private TextView d;
    private View f;
    private YYImageView g;
    private NoticePresenter h;
    private com.yy.appbase.inputfilter.a i;
    private boolean j;
    private String k;
    private final Context l;
    private NoticePushSelectView m;
    private final View.OnLongClickListener n;

    class a implements TextWatcher {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            String r3 = r2.toString();
            i.z(this.a, r3);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    class b implements View.OnLongClickListener {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r3) {
            if ((r3 instanceof TextView) == true) goto L5;
            return false;
        L5:
            if (i.B(this.a) == null) goto L10;
            i r0 = this.a;
            i.C(r0, i.B(r0), ((TextView) r3).getText().toString());
            return false;
        L10:
            return false;
        }
    }

    public i(Context r2, @NonNull NoticePresenter r3) {
        super(r2, R.style.cTransparentDialog);
        this.n = new b(this);
        this.l = r2;
        N(r3);
        D();
    }

    static /* synthetic */ Context B(i r0) {
        return r0.l;
    }

    static /* synthetic */ void C(i r0, Context r1, String r2) {
        r0.P(r1, r2);
    }

    private void D() {
        View r0 = LayoutInflater.from(this.l).inflate(R.layout.layout_notice_dialog_channel, null);
        setContentView(r0, new ViewGroup.LayoutParams(-1, -2));
        WindowManager.LayoutParams r1 = getWindow().getAttributes();
        r1.gravity = 53;
        getWindow().setAttributes(r1);
        if (this.j == false) goto L5;
        getWindow().clearFlags(131072);
        getWindow().setSoftInputMode(4);
    L5:
        NoticeCountView r2 = (NoticeCountView) r0.findViewById(R.id.tv_count);
        this.a = r2;
        r2.setMaxCount(500);
        this.c = (YYTextView) r0.findViewById(R.id.tv_notice);
        this.b = (NoticeEditText) r0.findViewById(R.id.ed_notice);
        this.d = (TextView) r0.findViewById(R.id.tv_ok);
        this.g = (YYImageView) r0.findViewById(R.id.iv_arrow);
        this.m = (NoticePushSelectView) r0.findViewById(R.id.view_notice_push_select);
        this.f = r0.findViewById(R.id.root_view);
        this.i = new com.yy.appbase.inputfilter.a();
        K();
        this.c.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        this.c.setTextIsSelectable(true);
        this.c.setAutoLinkMask(1);
        this.c.setLinkTextColor(x0.b(R.color.color_335aff));
        L(r1);
    }

    private /* synthetic */ void E() {
        int r0 = this.b.getSelectionStart();
        Editable r1 = this.b.getEditableText();
        ClipData r2 = q1.g(com.yy.base.g.b).getPrimaryClip();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.getItemAt(0) != null) goto L7;
        return;
    L7:
        if (r2.getItemAt(0).getText() == null) goto L24;
        String r3 = r2.getItemAt(0).getText().toString();
        if (p1.E(r3) == false) goto L12;
        return;
    L12:
        if (com.yy.appbase.inputfilter.b.a(r1) < 500) goto L14;
        return;
    L14:
        String r4 = com.yy.appbase.inputfilter.b.b(r1, r3).toString();
        if (r0 >= 0) goto L17;
    L20:
        r1.append(r4);
        return;
    L17:
        if (r0 >= r1.length()) goto L20;
        r1.insert(r0, r4);
        return;
    }

    private /* synthetic */ void F(View r3) {
        String r4 = this.b.getText().toString();
        if (this.m.getCurrSelectStatus() != SelectStatus.SELETED) goto L5;
        boolean r0 = true;
    L6:
        this.h.Af(r4, r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static /* synthetic */ void H(PopupWindow r0, Context r1, String r2, View r3) {
        if (r0 == null) goto L4;
        r0.dismiss();
    L4:
        SystemUtils.q(r1);
        SystemUtils.z(r2);
    }

    private /* synthetic */ void I(Boolean r1) {
        dismiss();
    }

    private void K() {
        this.b.setFilters(new InputFilter[]{this.i});
        this.b.addTextChangedListener(new a(this));
        this.b.setTextPasteCallback(new g(this));
        this.d.setOnClickListener(new h(this));
    }

    private void L(WindowManager.LayoutParams r7) {
        View r0 = this.h.tf();
        if (r0 != null) goto L5;
    L15:
        m.l("NoticeDialog", "setPosition failed!!!!!!!", new Object[0]);
        return;
    L5:
        if (r0.getVisibility() != 0) goto L15;
        int r1 = w0.d(10.0f);
        r7.x = r1;
        if (w0.j(this.l) <= 0) goto L10;
        r7.width = w0.j(this.l) - (r7.x * 2);
    L10:
        int[] r2 = new int[2];
        r0.getLocationOnScreen(r2);
        int r3 = r2[1] + r0.getHeight();
        StatusBarManager r4 = StatusBarManager.INSTANCE;
        if (r4.isSupportStatusBar() == false) goto L13;
        r3 = r3 - r4.getStatusBarHeight(getContext());
    L13:
        r7.y = r3;
        R(r2, r0.getWidth(), r1);
    }

    private void N(@NonNull NoticePresenter r1) {
        this.h = r1;
        this.j = r1.xf();
        this.k = this.h.sf();
    }

    private void P(final Context r7, final String r8) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r.e(r8) == true) goto L9;
        View r0 = LayoutInflater.from(r7).inflate(R.layout.layout_copy_item_channel, null, false);
        final PopupWindow r1 = new PopupWindow(r0, w0.d(100.0f), w0.d(30.0f), true);
        r0.setOnClickListener(new e(r1, r7, r8));
        r1.showAtLocation(this.f, 17, 0, 0);
        return;
    }

    private void R(int[] r8, int r9, int r10) {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
        if (r8.length <= 0) goto L10;
        if (r9 <= 0) goto L11;
        int r11 = r8[0];
        double r3 = ((double) r9) * 0.5d;
        int r1 = (int) (((((double) (a1.f().j() - r11)) - r3) - ((double) w0.d(7.0f))) - ((double) r10));
        if (e0.i() == false) goto L8;
        r1 = (int) ((((double) (r11 - r10)) + r3) - ((double) w0.d(7.0f)));
    L8:
        r0.setMarginEnd(r1);
        this.g.setLayoutParams(r0);
        return;
    L11:
        return;
    }

    private void S(String r2) {
        int r3 = com.yy.appbase.inputfilter.b.a(r2);
        this.a.setCurEditCount(r3);
    }

    private void T() {
        if (this.j == false) goto L5;
        this.b.setText(this.k);
        this.b.setSelection(this.k.length());
        this.c.setVisibility(8);
        this.b.setMaxHeight(w0.d(130.0f));
        S(this.k);
        this.m.setVisibility(0);
        this.m.y3();
        this.m.w3(this.h.e());
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_BULLETIN});
        return;
    L5:
        this.b.setVisibility(8);
        this.a.setVisibility(8);
        this.d.setVisibility(8);
        this.c.setMaxHeight(w0.d(200.0f));
        this.c.setText(this.k);
        com.yy.hiyo.channel.component.base.util.b.a.a(this.c, new f(this));
        this.m.setVisibility(8);
    }

    public static /* synthetic */ void p(PopupWindow r0, Context r1, String r2, View r3) {
        H(r0, r1, r2, r3);
    }

    public static /* synthetic */ void r(i r0, View r1) {
        r0.F(r1);
    }

    public static /* synthetic */ void s(i r0) {
        r0.E();
    }

    public static /* synthetic */ void v(i r0, Boolean r1) {
        r0.I(r1);
    }

    static /* synthetic */ void z(i r0, String r1) {
        r0.S(r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        this.j = this.h.xf();
        this.k = this.h.sf();
        T();
    }
}
