package com.yy.hiyo.login.guest;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.framework.core.v;
import com.yy.hiyo.login.s0;

/* JADX INFO: loaded from: classes8.dex */
public class c implements f, View.OnClickListener {
    private int a;
    private RecycleImageView b;
    private YYImageView c;
    private YYTextView d;
    private YYTextView f;
    private YYTextView g;
    private String h;
    private String i;
    private int j;
    private b k;

    class a implements DialogInterface.OnDismissListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            c.a(this.a);
        }
    }

    public interface b {
        void a();

        void b();

        void c(int r1);
    }

    public c(b r2) {
        this.a = -1;
        this.j = -1;
        this.k = r2;
    }

    static /* synthetic */ void a(c r0) {
        r0.b();
    }

    private void b() {
        this.a = -1;
        this.h = null;
        this.i = null;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public void c(int r1) {
        this.a = r1;
    }

    public void d(String r1, String r2) {
        this.h = r1;
        this.i = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.k;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r9) {
        Window r0 = r9.getWindow();
        r9.setCanceledOnTouchOutside(false);
        r9.setCancelable(true);
        r9.setOnDismissListener(new a(this));
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setContentView(R.layout.layout_dialog_login_tip);
        this.b = (RecycleImageView) r0.findViewById(R.id.iv_icon);
        YYImageView r10 = (YYImageView) r0.findViewById(R.id.iv_close);
        this.c = r10;
        r10.setOnClickListener(this);
        YYTextView r11 = (YYTextView) r0.findViewById(R.id.tv_login_with_type);
        this.d = r11;
        r11.setOnClickListener(this);
        YYTextView r12 = (YYTextView) r0.findViewById(R.id.tv_login_other_ways);
        this.f = r12;
        r12.setOnClickListener(this);
        YYTextView r13 = (YYTextView) r0.findViewById(R.id.tv_tip);
        this.g = r13;
        RecycleImageView r3 = this.b;
        if (r3 == null) goto L38;
        if (r13 == null) goto L38;
        int r14 = this.a;
        if (r14 != 0) goto L13;
        r3.setImageResource(R.drawable.login_guide_profile);
        YYTextView r15 = this.g;
        int r4 = R.string.login_guest_profile_tip;
    L11:
        r15.setText(r4);
        goto L38
    L13:
        if (r14 != 2) goto L16;
        r3.setImageResource(R.drawable.login_guide_other);
        r15 = this.g;
        r4 = R.string.login_guest_message_tip;
        goto L11
    L16:
        if (r14 != 3) goto L19;
        r3.setImageResource(R.drawable.login_guide_profile);
        r15 = this.g;
        r4 = R.string.tip_wemeet_login;
        goto L11
    L19:
        if (r14 != 4) goto L21;
    L37:
        r3.setImageResource(R.drawable.login_guide_purchase);
        r15 = this.g;
        r4 = R.string.tips_login_guide_recharge;
        goto L11
    L21:
        if (r14 == 5) goto L37;
        if (r14 != 6) goto L27;
        r3.setImageResource(R.drawable.login_guide_profile);
        r15 = this.g;
        r4 = R.string.title_login_with_chat_room;
        goto L11
    L27:
        if (r14 != 7) goto L29;
        r3.setImageResource(R.drawable.login_guide_profile);
        r15 = this.g;
        r4 = R.string.tip_login_customer_service;
        goto L11
    L29:
        if (r14 != 8) goto L32;
        r3.setImageResource(R.drawable.login_guide_profile);
        r15 = this.g;
        r4 = R.string.tips_send_gift_login;
        goto L11
    L32:
        if (TextUtils.isEmpty(this.h) == false) goto L34;
    L36:
        this.b.setImageResource(R.drawable.login_guide_other);
        r15 = this.g;
        r4 = R.string.login_guest_main_tip;
        goto L11
    L34:
        if (TextUtils.isEmpty(this.i) == true) goto L36;
        this.g.setText(this.h);
        com.yy.base.imageloader.g.R(this.b, this.i, R.drawable.login_guide_other);
    L38:
        r0.setWindowAnimations(R.style.DialogAnimationTopBottom);
        Object r16 = v.r().i(s0.s);
        if ((r16 instanceof Integer) == false) goto L41;
        this.j = ((Integer) r16).intValue();
    L43:
        if (this.j == (-1)) goto L45;
        this.d.setVisibility(0);
        this.d.setText(x0.l(R.string.login_guest_guide_main_button, new Object[]{com.yy.appbase.account.c.b(this.j)}));
        return;
    L45:
        this.d.setVisibility(8);
        return;
    L41:
        this.j = -1;
        goto L43
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        int r3 = r2.getId();
        if (r3 != R.id.iv_close) goto L8;
        b r4 = this.k;
        if (r4 == null) goto L18;
        r4.b();
        return;
    L18:
        return;
    L8:
        if (r3 != R.id.tv_login_with_type) goto L13;
        b r5 = this.k;
        if (r5 == null) goto L20;
        r5.c(this.j);
        return;
    L20:
        return;
    L13:
        if (r3 != R.id.tv_login_other_ways) goto L22;
        b r6 = this.k;
        if (r6 == null) goto L23;
        r6.a();
        return;
    L23:
        return;
    }
}
