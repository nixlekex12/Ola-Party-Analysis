package com.yy.hiyo.wallet.prop.gift.ui.activitygift.greetingcard;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends com.yy.framework.core.ui.dialog.frame.YYDialog.b implements View.OnClickListener {
    private Context a;
    private View b;
    private YYEditText c;
    private YYButton d;
    private YYTextView f;
    private YYTextView g;
    private b h;
    private String i;
    private String j;
    private List<String> k;
    private int l;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.activitygift.greetingcard.a$a, reason: collision with other inner class name */
    class C2525a implements TextWatcher {
        String a;
        final /* synthetic */ a b;

        C2525a(a r1) {
            this.b = r1;
            this.a = "";
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r7) {
            if (r7 != null) goto L5;
            return;
        L5:
            if (p1.A(this.a) != 70) goto L11;
            if (p1.A(r7.toString()) <= 70) goto L11;
            a.p(this.b).setText(this.a);
            a.p(this.b).setSelection(a.p(this.b).getText().length());
            return;
        L11:
            if (r7.toString().trim().isEmpty() == false) goto L15;
        L12:
            a.r(this.b).setEnabled(false);
        L13:
            YYTextView r8 = a.s(this.b);
            int r0 = Color.parseColor("#999999");
        L14:
            r8.setTextColor(r0);
            a.s(this.b).setText(x0.l(R.string.tips_greeting_card_edit_count, new Object[]{Integer.valueOf(p1.A(a.p(this.b).getText().toString())), 70}));
            return;
        L15:
            StringBuilder r1 = new StringBuilder(r7.toString());
            if (p1.A(r1.toString()) < 70) goto L25;
            if (p1.A(r1.toString()) > 70) goto L20;
        L23:
            a.r(this.b).setEnabled(true);
            r8 = a.s(this.b);
            r0 = Color.parseColor("#FF001F");
        L20:
            if (p1.A(r1.toString()) <= 70) goto L22;
            r1 = r1.deleteCharAt(r1.length() - 1);
            goto L20
        L22:
            a.p(this.b).setText(r1.toString());
            a.p(this.b).setSelection(a.p(this.b).getText().length());
            goto L23
        L25:
            if (p1.A(r1.toString()) <= 0) goto L12;
            a.r(this.b).setEnabled(true);
            goto L13
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
            this.a = r1.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public interface b {
        void a(Dialog r1, String r2);
    }

    public a(@NonNull Context r2, GiftItemInfo r3, b r4) {
        super(r2, R.style.cTransparentDialog);
        this.k = new ArrayList();
        this.l = -1;
        this.i = c.j(r3);
        this.j = c.i(r3);
        this.a = r2;
        this.h = r4;
        v();
        z();
    }

    private void B() {
        if (this.k.isEmpty() == false) goto L7;
        this.c.setText("");
        return;
    L7:
        if (this.l >= (this.k.size() - 1)) goto L9;
        int r0 = this.l + 1;
    L10:
        this.l = r0;
        if (TextUtils.isEmpty(this.j) == true) goto L13;
        this.c.setText(this.j);
    L13:
        YYEditText r1 = this.c;
        r1.setSelection(r1.getText().length());
        return;
    L9:
        r0 = 0;
        goto L10
    }

    static /* synthetic */ YYEditText p(a r0) {
        return r0.c;
    }

    static /* synthetic */ YYButton r(a r0) {
        return r0.d;
    }

    static /* synthetic */ YYTextView s(a r0) {
        return r0.f;
    }

    private void v() {
        String[] r0 = x0.m(R.array.zhaiyueheka_default_1);
        if (r0.length <= 0) goto L6;
        this.k.addAll(Arrays.asList(r0));
        return;
    }

    private void z() {
        this.b = View.inflate(this.a, R.layout.layout_greeting_card_dialog, null);
        setContentView(this.b, new ViewGroup.LayoutParams(w0.j(this.a) - w0.d(50.0f), -2));
        getWindow().clearFlags(131072);
        getWindow().setSoftInputMode(4);
        this.g = (YYTextView) this.b.findViewById(R.id.tv_title);
        this.c = (YYEditText) this.b.findViewById(R.id.et_input);
        this.d = (YYButton) this.b.findViewById(R.id.btn_send);
        this.f = (YYTextView) this.b.findViewById(R.id.tv_max_tips);
        this.b.findViewById(R.id.iv_close).setOnClickListener(this);
        this.b.findViewById(R.id.btn_send).setOnClickListener(this);
        this.b.findViewById(R.id.iv_random).setOnClickListener(this);
        if (TextUtils.isEmpty(this.i) == true) goto L5;
        this.g.setText(this.i);
    L5:
        this.f.setText(x0.l(R.string.tips_greeting_card_edit_count, new Object[]{0, 70}));
        this.c.addTextChangedListener(new C2525a(this));
        B();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        View r0 = getCurrentFocus();
        if ((r0 instanceof TextView) == false) goto L5;
        a0.b(this.a, r0);
    L5:
        super.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        if (r3.getId() != R.id.iv_close) goto L6;
        dismiss();
        return;
    L6:
        if (r3.getId() != R.id.btn_send) goto L13;
        String r4 = this.c.getText().toString();
        if (p1.E(r4) == true) goto L17;
        b r0 = this.h;
        if (r0 == null) goto L18;
        r0.a(this, r4);
        return;
    L18:
        return;
    L17:
        return;
    L13:
        if (r3.getId() != R.id.iv_random) goto L20;
        B();
        return;
    }
}
