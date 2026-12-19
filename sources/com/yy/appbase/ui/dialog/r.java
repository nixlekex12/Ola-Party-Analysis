package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class r implements com.yy.framework.core.ui.dialog.frame.f {
    private CharSequence a;
    private CharSequence b;
    private int c;
    private boolean d;
    private String f;
    private String g;
    private TextView h;

    class a implements View.OnClickListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ r b;

        a(r r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.dismiss();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            ((ClipboardManager) com.yy.base.g.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("game_error", r.a(this.a)));
            ToastUtils.q(com.yy.base.g.b, "copy success", 0);
        }
    }

    public r(String r1, CharSequence r2, CharSequence r3, int r4, boolean r5) {
        this.f = r1;
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    static /* synthetic */ CharSequence a(r r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.c;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(Dialog r6) {
        r6.setCancelable(this.d);
        r6.show();
        Window r0 = r6.getWindow();
        r0.setContentView(R.layout.layout_game_error_dialog);
        TextView r1 = (TextView) r0.findViewById(R.id.title);
        TextView r2 = (TextView) r0.findViewById(R.id.message);
        CharSequence r3 = this.a;
        if ((r3 instanceof String) == false) goto L8;
        if (TextUtils.isEmpty(r3) == true) goto L8;
        r2.setText(Html.fromHtml((String) this.a));
        r2.setMovementMethod(LinkMovementMethod.getInstance());
        com.yy.weight.span.e.a(r2);
    L10:
        TextView r4 = (TextView) r0.findViewById(R.id.btn_ok);
        int r5 = this.c;
        if (r5 == 0) goto L14;
        r4.setTextColor(r5);
    L14:
        if (p1.G(this.g) == false) goto L18;
        CharSequence r7 = this.g;
    L16:
        r4.setText(r7);
    L20:
        r4.setOnClickListener(new a(this, r6));
        TextView r8 = (TextView) r6.findViewById(R.id.btn_copy);
        this.h = r8;
        r8.setText("Copy");
        this.h.setOnClickListener(new b(this));
        if (p1.G(this.f) == false) goto L23;
        r1.setText(this.f);
        int r9 = 0;
    L24:
        r1.setVisibility(r9);
        return;
    L23:
        r1.setText("");
        r9 = 8;
        goto L24
    L18:
        if (TextUtils.isEmpty(this.b) == true) goto L20;
        r7 = this.b;
    L8:
        if (TextUtils.isEmpty(this.a) == true) goto L10;
        r2.setText(this.a);
        goto L10
    }
}
