package com.yy.hiyo.channel.creator.lock;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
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

/* JADX INFO: loaded from: classes7.dex */
public class e extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {
    private View a;
    private Context b;
    private GridPasswordView c;
    private YYButton d;
    private YYTextView f;
    private YYTextView g;
    private YYLinearLayout h;
    private RecycleImageView i;
    private d j;
    private int k;

    class a implements GridPasswordView.f {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.lock.gridpasswordview.GridPasswordView.f
        public void a(String r2) {
            if (p1.E(r2) == false) goto L5;
        L8:
            YYButton r3 = e.p(this.a);
            boolean r0 = false;
        L9:
            r3.setActivated(r0);
            return;
        L5:
            if (r2.length() < 4) goto L8;
            r3 = e.p(this.a);
            r0 = true;
            goto L9
        }

        @Override // com.yy.hiyo.channel.creator.lock.gridpasswordview.GridPasswordView.f
        public void b(String r1) {
        }
    }

    class b implements Runnable {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.r(this.a) == null) goto L6;
            e.r(this.a).D();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (e.s(this.a) != 1) goto L5;
            e.z(this.a).setBackgroundResource(R.drawable.bbs_icon_tag_selected);
            e.v(this.a, 2);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.v();
            return;
        L5:
            e.z(this.a).setBackgroundResource(R.drawable.bg_channel_setting);
            e.v(this.a, 1);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.u();
        }
    }

    public interface d {
        void a(@NonNull String r1, int r2);

        void onClose();
    }

    public e(@NonNull Context r2) {
        super(r2, R.style.normal_yydialog);
        this.k = 1;
        this.b = r2;
        B();
    }

    private void B() {
        this.a = View.inflate(this.b, R.layout.dialog_lock_room_channel, null);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(w0.d(275.0f), -2);
        setContentView(this.a, r0);
        getWindow().clearFlags(131072);
        this.f = (YYTextView) this.a.findViewById(R.id.tv_title);
        this.g = (YYTextView) this.a.findViewById(R.id.tv_content);
        this.d = (YYButton) this.a.findViewById(R.id.btn_ok);
        this.c = (GridPasswordView) this.a.findViewById(R.id.gpv_pwd);
        this.h = (YYLinearLayout) this.a.findViewById(R.id.ll_password_select);
        this.i = (RecycleImageView) this.a.findViewById(R.id.rv_password_select);
        this.c.M();
        this.a.findViewById(R.id.iv_close).setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.c.setOnPasswordChangedListener(new a(this));
        u.X(new b(this), 150);
        this.i.setOnClickListener(new c(this));
    }

    static /* synthetic */ YYButton p(e r0) {
        return r0.d;
    }

    static /* synthetic */ GridPasswordView r(e r0) {
        return r0.c;
    }

    static /* synthetic */ int s(e r0) {
        return r0.k;
    }

    static /* synthetic */ int v(e r0, int r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ RecycleImageView z(e r0) {
        return r0.i;
    }

    public void C(int r3) {
        if (r3 != 1) goto L5;
        this.i.setBackgroundResource(R.drawable.bbs_icon_tag_selected);
        this.k = 2;
        return;
    L5:
        this.i.setBackgroundResource(R.drawable.bg_channel_setting);
        this.k = 1;
    }

    public void D(d r1) {
        this.j = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_close) goto L8;
        dismiss();
        d r4 = this.j;
        if (r4 == null) goto L21;
        r4.onClose();
        return;
    L21:
        return;
    L8:
        if (r3.getId() == R.id.btn_ok) goto L10;
        return;
    L10:
        if (this.c.getPassWord() == null) goto L14;
        if (this.c.getPassWord().length() != 4) goto L14;
    L18:
        if (this.j == null) goto L24;
        dismiss();
        this.j.a(this.c.getPassWord(), this.k);
        return;
    L24:
        return;
    L14:
        if (this.c.getVisibility() != 0) goto L18;
        ToastUtils.q(this.b, x0.k(R.string.tips_room_lock_invalid_pwd), 0);
    }
}
