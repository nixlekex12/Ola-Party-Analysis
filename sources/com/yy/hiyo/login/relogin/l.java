package com.yy.hiyo.login.relogin;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.LoginTypeConfigData;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.weight.image.CircleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class l implements com.yy.framework.core.ui.dialog.frame.f, r {
    private List<AccountInfo> a;
    private final r b;
    private final boolean c;
    private final boolean d;
    private YYRecyclerView f;
    private Dialog g;
    private int h;
    private RecyclerView.Adapter i;
    private PopupWindow j;

    class a extends RecyclerView.Adapter {
        final /* synthetic */ l i;

        a(l r1) {
            this.i = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (l.k(this.i) != null) goto L6;
            return 0;
        L6:
            return l.k(this.i).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.a0 r3, int r4) {
            if ((r3 instanceof d) == false) goto L6;
            ((d) r3).z(l.k(this.i), r4, l.l(this.i));
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r2, int r3) {
            return new d(r2, this.i);
        }
    }

    class b implements h0 {
        final /* synthetic */ Runnable a;
        final /* synthetic */ l b;

        b(l r1, Runnable r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.base.logger.m.l("AccountSelect", "cancel!", new Object[0]);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.logger.m.l("AccountSelect", "confirm!", new Object[0]);
            this.a.run();
        }
    }

    private static class c extends PopupWindow {
        private final AccountInfo a;
        private final l b;

        c(Context r1, AccountInfo r2, l r3) {
            super(r1);
            this.a = r2;
            this.b = r3;
            b(r1);
        }

        public static /* synthetic */ void a(c r0, View r1) {
            r0.c(r1);
        }

        private void b(Context r3) {
            View r4 = View.inflate(r3, R.layout.pop_login_account_delete_layout, null);
            r4.findViewById(R.id.popDeleteLl).setOnClickListener(new m(this));
            setContentView(r4);
            setWidth(-2);
            setHeight(-2);
            setOutsideTouchable(true);
            setBackgroundDrawable(new ColorDrawable(x0.b(R.color.transparent)));
        }

        private /* synthetic */ void c(View r2) {
            dismiss();
            l r3 = this.b;
            if (r3 == null) goto L6;
            r3.c(this.a);
            return;
        }
    }

    private static class d extends RecyclerView.a0 {
        private final CircleImageView b;
        private final CircleImageView c;
        private final YYTextView d;
        private final YYTextView f;
        private final YYImageView g;
        private final YYView h;
        private AccountInfo i;
        private final l j;

        d(ViewGroup r4, l r5) {
            super(LayoutInflater.from(r4.getContext()).inflate(R.layout.item_login_account_select_layout, r4, false));
            this.j = r5;
            this.b = (CircleImageView) this.itemView.findViewById(R.id.selectIconIv);
            this.c = (CircleImageView) this.itemView.findViewById(R.id.selectTypeIv);
            YYTextView r6 = (YYTextView) this.itemView.findViewById(R.id.selectNameTv);
            this.d = r6;
            this.f = (YYTextView) this.itemView.findViewById(R.id.selectTagTv);
            this.g = (YYImageView) this.itemView.findViewById(R.id.selectDeleteIv);
            this.h = (YYView) this.itemView.findViewById(R.id.selectLine);
            r6.setTypeface(FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
            v();
        }

        public static /* synthetic */ boolean s(d r0, View r1) {
            return r0.x(r1);
        }

        public static /* synthetic */ void t(d r0, View r1) {
            r0.w(r1);
        }

        public static /* synthetic */ void u(d r0, View r1) {
            r0.y(r1);
        }

        private /* synthetic */ void w(View r2) {
            l r3 = this.j;
            if (r3 == null) goto L6;
            r3.b(this.i);
            return;
        }

        private /* synthetic */ boolean x(View r3) {
            l r0 = this.j;
            if (r0 != null) goto L5;
            return false;
        L5:
            return r0.v(r3, this.i);
        }

        private /* synthetic */ void y(View r2) {
            l r3 = this.j;
            if (r3 == null) goto L6;
            r3.c(this.i);
            return;
        }

        public void v() {
            this.itemView.setOnClickListener(new n(this));
            this.itemView.setOnLongClickListener(new o(this));
            this.g.setOnClickListener(new p(this));
        }

        public void z(List<AccountInfo> r11, int r12, int r13) {
            if (r12 >= 0) goto L4;
        L6:
            AccountInfo r0 = null;
        L8:
            if (r0 == null) goto L49;
            this.i = r0;
            if (r0.loginType != 10) goto L14;
            CircleImageView r5 = this.c;
            int r6 = -1;
        L12:
            r5.setImageResource(r6);
        L35:
            if (com.yy.base.g.f == false) goto L37;
            com.yy.base.featurelog.d.b("FTLoginAccount", "type:%d name:%s icon:%s", new Object[]{Integer.valueOf(r0.loginType), r0.userName, r0.iconUrl});
        L37:
            CircleImageView r7 = this.b;
            String r8 = r0.iconUrl + x1.s(75);
            if (r0.sex != UserInfoKS.MALE) goto L40;
            int r9 = R.drawable.icon_avatar_default_male;
        L41:
            com.yy.base.imageloader.g.R(r7, r8, r9);
            if (com.yy.appbase.account.b.n() > 0) goto L44;
        L46:
            this.f.setVisibility(8);
        L47:
            this.d.setText(r0.userName);
            goto L49
        L44:
            if (com.yy.appbase.account.b.n() != r0.uuid) goto L46;
            this.f.setVisibility(0);
            goto L47
        L40:
            r9 = R.drawable.icon_avatar_default_female;
            goto L41
        L14:
            if (r0.loginType != 3) goto L17;
            this.c.setBorderWidth(w0.d(1.0f));
            this.c.setBorderColor(1892469964);
            r5 = this.c;
            r6 = R.drawable.login_google;
            goto L12
        L17:
            if (r0.loginType != 1) goto L20;
            r5 = this.c;
            r6 = R.drawable.login_facebook;
            goto L12
        L20:
            if (r0.loginType != 4) goto L23;
            r5 = this.c;
            r6 = R.drawable.login_line;
            goto L12
        L23:
            if (r0.loginType != 5) goto L26;
            r5 = this.c;
            r6 = R.drawable.login_vk;
            goto L12
        L26:
            if (r0.loginType != 2) goto L29;
            r5 = this.c;
            r6 = R.drawable.login_phone;
            goto L12
        L29:
            if (r0.loginType != 7) goto L32;
            r5 = this.c;
            r6 = R.drawable.login_zalo;
            goto L12
        L32:
            if (r0.loginType != 13) goto L35;
            r5 = this.c;
            r6 = R.drawable.login_tiktok;
        L49:
            if (r13 != 14) goto L54;
            this.g.setVisibility(4);
            if (r12 == (r11.size() - 1)) goto L55;
            this.h.setVisibility(0);
            return;
        L55:
            this.h.setVisibility(8);
            return;
        L54:
            this.g.setVisibility(0);
            goto L55
        L4:
            if (r12 >= r11.size()) goto L6;
            r0 = r11.get(r12);
            goto L8
        }
    }

    public l(int r1, List<AccountInfo> r2, boolean r3, boolean r4, r r5) {
        this.h = r1;
        this.c = r3;
        this.d = r4;
        this.b = r5;
        this.a = r2;
    }

    public static /* synthetic */ void d(l r0, View r1) {
        r0.n(r1);
    }

    public static /* synthetic */ void e(l r0, Dialog r1, View r2) {
        r0.p(r1, r2);
    }

    public static /* synthetic */ void f(l r0, DialogInterface r1) {
        r0.q(r1);
    }

    public static /* synthetic */ void g(l r0, View r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void h(l r0, AccountInfo r1) {
        r0.s(r1);
    }

    public static /* synthetic */ void i(DialogInterface r0) {
        t(r0);
    }

    public static /* synthetic */ void j(l r0, DialogInterface r1) {
        r0.r(r1);
    }

    static /* synthetic */ List k(l r0) {
        return r0.a;
    }

    static /* synthetic */ int l(l r0) {
        return r0.h;
    }

    private View m(Context r7) {
        View r8 = LayoutInflater.from(r7).inflate(R.layout.dialog_login_account_select_layout_new, null);
        YYImageView r0 = (YYImageView) r8.findViewById(R.id.selectCloseIv);
        YYTextView r1 = (YYTextView) r8.findViewById(R.id.selectBottomTv);
        ((YYTextView) r8.findViewById(R.id.selectTitleTv)).setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.f = (YYRecyclerView) r8.findViewById(R.id.selectListLv);
        if (this.h != 14) goto L5;
        r1.setVisibility(8);
        r0.setVisibility(0);
    L6:
        r0.setOnClickListener(new h(this));
        r1.setOnClickListener(new i(this));
        return r8;
    L5:
        r1.setVisibility(0);
        r0.setVisibility(8);
        goto L6
    }

    private /* synthetic */ void n(View r1) {
        onClose();
    }

    private /* synthetic */ void o(View r1) {
        a();
    }

    private /* synthetic */ void p(Dialog r1, View r2) {
        if (this.d == false) goto L6;
        r1.cancel();
        return;
    }

    private /* synthetic */ void q(DialogInterface r2) {
        r r0 = this.b;
        if (r0 == null) goto L6;
        r0.onDismiss(r2);
        return;
    }

    private /* synthetic */ void r(DialogInterface r1) {
        r r2 = this.b;
        if (r2 == null) goto L6;
        r2.onCancel();
        return;
    }

    private /* synthetic */ void s(AccountInfo r2) {
        r r0 = this.b;
        if (r0 == null) goto L5;
        r0.c(r2);
    L5:
        List<AccountInfo> r1 = this.a;
        if (r1 == null) goto L12;
        r1.remove(r2);
        if (this.a.size() <= 0) goto L10;
        w(this.a);
        return;
    L10:
        this.g.dismiss();
        return;
    }

    private static /* synthetic */ void t(DialogInterface r2) {
        com.yy.base.logger.m.l("AccountSelect", "cancel!", new Object[0]);
    }

    private void u() {
        StringBuilder r0 = new StringBuilder();
        r0.append("notifyAdapter adapter == null: ");
        if (this.i != null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        com.yy.base.logger.m.b("AccountSelectDialog", r0.toString(), new Object[0]);
        x();
        RecyclerView.Adapter r2 = this.i;
        if (r2 != null) goto L9;
        this.i = new a(this);
        YYRecyclerView r3 = this.f;
        r3.setLayoutManager(new LinearLayoutManager(r3.getContext()));
        this.f.setAdapter(this.i);
        return;
    L9:
        r2.notifyDataSetChanged();
        return;
    L5:
        r1 = false;
        goto L6
    }

    private void x() {
        if (this.a.size() >= 4) goto L5;
        int r0 = (this.a.size() * w0.d(72.0f)) + w0.d(65.0f);
    L6:
        this.f.getLayoutParams().height = r0;
        YYRecyclerView r1 = this.f;
        r1.setLayoutParams(r1.getLayoutParams());
        return;
    L5:
        r0 = ((w0.d(72.0f) * 4) + w0.d(65.0f)) - w0.d(24.0f);
        goto L6
    }

    @Override // com.yy.hiyo.login.relogin.r
    public void a() {
        r r0 = this.b;
        if (r0 == null) goto L5;
        r0.a();
    L5:
        this.g.dismiss();
    }

    @Override // com.yy.hiyo.login.relogin.r
    public void b(AccountInfo r2) {
        r r0 = this.b;
        if (r0 == null) goto L5;
        r0.b(r2);
    L5:
        this.g.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.hiyo.login.relogin.r
    public void c(final AccountInfo r11) {
        Runnable r0 = new j(this, r11);
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.LOGIN_TYPE_CONFIG);
        if ((r1 instanceof LoginTypeConfigData) == false) goto L5;
        LoginTypeConfigData r2 = (LoginTypeConfigData) r1;
    L6:
        boolean r3 = false;
        if (this.g == null) goto L15;
        if (r11 == null) goto L15;
        if (r2 == null) goto L15;
        if (r2.hasException(r11.loginType) == false) goto L15;
        String r4 = r2.clearExceptionDes;
        if (p1.E(r4) == true) goto L15;
        r3 = true;
        String r6 = x0.k(R.string.btn_cancel);
        com.yy.appbase.ui.dialog.f0 r12 = new com.yy.appbase.ui.dialog.f0(r4, x0.k(R.string.btn_confirm), r6, true, true, new b(this, r0));
        r12.c(new k());
        new com.yy.framework.core.ui.dialog.frame.h(this.g.getContext()).x(r12);
    L15:
        if (r3 == true) goto L18;
        r0.run();
        return;
    L18:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.M;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(final Dialog r5) {
        this.g = r5;
        Window r0 = r5.getWindow();
        if (r0 == null) goto L7;
        WindowManager.LayoutParams r2 = r0.getAttributes();
        if (r2 == null) goto L7;
        r2.dimAmount = 0.3f;
        r0.setAttributes(r2);
        r0.setLayout(-1, -1);
    L7:
        r5.setCancelable(this.c);
        r5.setCanceledOnTouchOutside(this.d);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -1);
        View r3 = m(r5.getContext());
        r3.setOnClickListener(new e(this, r5));
        r5.setContentView(r3, r1);
        u();
        r5.setOnDismissListener(new f(this));
        r5.setOnCancelListener(new g(this));
        this.g = r5;
    }

    @Override // com.yy.hiyo.login.relogin.r
    public void onCancel() {
        r r0 = this.b;
        if (r0 == null) goto L6;
        r0.onCancel();
        return;
    }

    @Override // com.yy.hiyo.login.relogin.r
    public void onClose() {
        r r0 = this.b;
        if (r0 == null) goto L5;
        r0.onClose();
    L5:
        this.g.dismiss();
    }

    @Override // com.yy.hiyo.login.relogin.r
    public void onDismiss(DialogInterface r2) {
        r r0 = this.b;
        if (r0 == null) goto L6;
        r0.onDismiss(r2);
        return;
    }

    boolean v(View r5, AccountInfo r6) {
        if (r5 == null) goto L13;
        if (r6 == null) goto L13;
        if (this.h != 14) goto L13;
        PopupWindow r1 = this.j;
        if (r1 == null) goto L11;
        r1.dismiss();
    L11:
        c r2 = new c(r5.getContext(), r6, this);
        this.j = r2;
        int r7 = r2.getContentView().getMeasuredWidth();
        int r3 = w0.f() / 2;
        int r4 = (r5.getLeft() + (r5.getWidth() / 2)) - (r7 / 2);
        int r8 = (r5.getTop() + (r5.getHeight() / 2)) + r3;
        this.j.showAtLocation(r5, 0, r4, r8);
        return true;
    L13:
        return false;
    }

    public void w(List<AccountInfo> r1) {
        this.a = r1;
        u();
    }
}
