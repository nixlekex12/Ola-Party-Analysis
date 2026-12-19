package com.yy.hiyo.channel.creator.lock;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.env.m;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.creator.lock.gridpasswordview.GridPasswordView;
import com.yy.hiyo.mvp.base.f;
import com.yy.hiyo.mvp.base.g;

/* JADX INFO: loaded from: classes7.dex */
public class a extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements g, View.OnClickListener {
    private View a;
    private Context b;
    private LockPresenter c;
    private GridPasswordView d;
    private YYButton f;
    private YYButton g;
    private RecycleImageView h;
    private YYTextView i;
    private YYTextView j;
    private YYLinearLayout k;
    private com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a l;
    private int m;
    private int n;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.creator.lock.a$a, reason: collision with other inner class name */
    class C1380a implements GridPasswordView.f {
        final /* synthetic */ a a;

        C1380a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.lock.gridpasswordview.GridPasswordView.f
        public void a(String r2) {
            if (p1.E(r2) == false) goto L5;
        L8:
            YYButton r3 = a.p(this.a);
            boolean r0 = false;
        L9:
            r3.setActivated(r0);
            a.r(this.a, "");
            return;
        L5:
            if (r2.length() < 4) goto L8;
            r3 = a.p(this.a);
            r0 = true;
            goto L9
        }

        @Override // com.yy.hiyo.channel.creator.lock.gridpasswordview.GridPasswordView.f
        public void b(String r1) {
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (a.s(this.a) != 1) goto L5;
            a.z(this.a).setBackgroundResource(R.drawable.bbs_icon_tag_selected);
            a.v(this.a, 2);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.v();
            return;
        L5:
            a.z(this.a).setBackgroundResource(R.drawable.bg_channel_setting);
            a.v(this.a, 1);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.u();
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ a b;

        c(a r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == 3) goto L6;
            a.B(this.b).D();
            return;
        }
    }

    class d implements DialogInterface.OnDismissListener {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            if (a.C(this.a) == null) goto L6;
            a.C(this.a).onClick();
            return;
        }
    }

    public a(@NonNull Context r2) {
        super(r2, R.style.normal_yydialog);
        this.m = 2;
        this.b = r2;
        D();
    }

    static /* synthetic */ GridPasswordView B(a r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a C(a r0) {
        return r0.l;
    }

    private void D() {
        this.a = View.inflate(this.b, R.layout.dialog_lock_room_channel, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(w0.d(275.0f), -2);
        setContentView(this.a, r0);
        getWindow().clearFlags(131072);
        this.i = (YYTextView) this.a.findViewById(R.id.tv_title);
        this.j = (YYTextView) this.a.findViewById(R.id.tv_content);
        this.f = (YYButton) this.a.findViewById(R.id.btn_ok);
        GridPasswordView r1 = (GridPasswordView) this.a.findViewById(R.id.gpv_pwd);
        this.d = r1;
        r1.M();
        this.h = (RecycleImageView) this.a.findViewById(R.id.rv_password_select);
        this.k = (YYLinearLayout) this.a.findViewById(R.id.ll_password_select);
        this.a.findViewById(R.id.iv_close).setOnClickListener(this);
        this.f.setOnClickListener(this);
        if (m.d == false) goto L5;
        YYButton r2 = (YYButton) this.a.findViewById(R.id.btn_auto_test);
        this.g = r2;
        r2.setVisibility(0);
        this.g.setOnClickListener(this);
    L5:
        this.d.setOnPasswordChangedListener(new C1380a(this));
        this.h.setOnClickListener(new b(this));
    }

    private void E(String r4) {
        if (p1.E(r4) == false) goto L12;
        this.j.setTextColor(Color.parseColor("#0b0505"));
        int r5 = this.n;
        if (r5 != 2) goto L9;
    L6:
        this.j.setTextColor(Color.parseColor("#999999"));
        YYTextView r6 = this.j;
        String r0 = x0.k(R.string.tips_channel_set_password_new);
    L7:
        r6.setText(r0);
        return;
    L9:
        if (r5 == 4) goto L6;
        r6 = this.j;
        r0 = x0.k(R.string.tips_unlock_room_audience);
        goto L7
    L12:
        this.j.setTextColor(Color.parseColor("#ff4a6d"));
        this.j.setText(r4);
    }

    static /* synthetic */ YYButton p(a r0) {
        return r0.f;
    }

    static /* synthetic */ void r(a r0, String r1) {
        r0.E(r1);
    }

    static /* synthetic */ int s(a r0) {
        return r0.m;
    }

    static /* synthetic */ int v(a r0, int r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ RecycleImageView z(a r0) {
        return r0.h;
    }

    public void F(com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a r1) {
        this.l = r1;
    }

    public void H(com.yy.hiyo.channel.creator.lock.c r1) {
        this.c = (LockPresenter) r1;
    }

    public void I(int r7) {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "语音房锁弹窗 type: %s", new Object[]{Integer.valueOf(r7)});
        this.n = r7;
        show();
        this.f.setActivated(false);
        this.d.setVisibility(0);
        this.d.C();
        this.d.setInputShowable(true);
        this.d.setItemBackground(x0.e(R.drawable.shape_eeeeee_3dp));
        if (r7 != 2) goto L6;
        this.f.setText(x0.k(R.string.btn_lock_room_dialog_lowercase));
        this.i.setText(x0.k(R.string.title_lock_channel));
        this.k.setVisibility(0);
    L20:
        u.X(new c(this, r7), 150);
        E("");
        setOnDismissListener(new d(this));
        return;
    L6:
        if (r7 != 4) goto L9;
        this.f.setText(x0.k(R.string.btn_lock_room_dialog_lowercase));
        this.i.setText(x0.k(R.string.title_lock_channel));
        this.k.setVisibility(8);
        this.m = 1;
        goto L20
    L9:
        if (r7 != 3) goto L17;
        LockPresenter r1 = this.c;
        if (r1 != null) goto L13;
    L15:
        this.d.setVisibility(8);
    L16:
        this.f.setActivated(true);
        this.d.setInputShowable(false);
        this.f.setText(x0.k(R.string.btn_unlock_room_dialog_lowercase));
        this.i.setText(R.string.title_unlock_channel);
    L19:
        this.k.setVisibility(8);
        goto L20
    L13:
        if (r1.df().isEmpty() == true) goto L15;
        this.d.setPassword(this.c.df());
        goto L16
    L17:
        if (r7 != 1) goto L20;
        this.f.setText(x0.k(R.string.btn_unlock_enter_room_dialog_lowercase));
        this.i.setText(x0.k(R.string.title_unlock_channel_by_user));
        goto L19
    }

    public void K(String r4) {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "语音房解锁弹窗 showError", new Object[0]);
        E(r4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_close) goto L6;
        dismiss();
        return;
    L6:
        if (r3.getId() != R.id.btn_ok) goto L17;
        if (this.d.getPassWord() == null) goto L12;
        if (this.d.getPassWord().length() != 4) goto L12;
    L15:
        this.c.cf(this.d.getPassWord(), this.m);
        return;
    L12:
        if (this.d.getVisibility() != 0) goto L15;
        ToastUtils.q(this.b, x0.k(R.string.tips_room_lock_invalid_pwd), 0);
        return;
    L17:
        if (r3.getId() == R.id.btn_auto_test) goto L19;
        return;
    L19:
        if (m.d == false) goto L25;
        this.c.cf("9998", this.m);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
