package com.yy.hiyo.login;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;

/* JADX INFO: loaded from: classes8.dex */
public class l extends Dialog {
    private View.OnClickListener a;
    private View.OnClickListener b;
    private long c;

    public l(@NonNull Context r1, boolean r2, View.OnClickListener r3, View.OnClickListener r4, long r5) {
        super(r1);
        this.c = r5;
        this.a = r3;
        this.b = r4;
        d(r2);
    }

    public static /* synthetic */ void a(l r0, View r1) {
        r0.e(r1);
    }

    public static /* synthetic */ void b(l r0, View r1) {
        r0.f(r1);
    }

    private void c() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "authorization_cancel").p("uid", this.c + ""));
        dismiss();
        View.OnClickListener r0 = this.b;
        if (r0 == null) goto L6;
        r0.onClick(null);
        return;
    }

    private void d(boolean r3) {
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        Window r0 = getWindow();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setGravity(17);
        setContentView(R.layout.dialog_login_auth);
        TextView r1 = (TextView) findViewById(R.id.dla_content);
        if (r3 == true) goto L8;
        int r4 = R.string.text_login_auth_olduser;
    L9:
        r1.setText(r4);
        findViewById(R.id.dla_close).setOnClickListener(new j(this));
        View r5 = findViewById(R.id.dla_ok);
        com.yy.weight.press.c.d(r5, 0.5f, 0.9f);
        r5.setOnClickListener(new k(this));
        return;
    L8:
        r4 = R.string.text_login_auth_newuser;
        goto L9
    }

    private /* synthetic */ void e(View r1) {
        c();
    }

    private /* synthetic */ void f(View r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "authorization_agree").p("uid", this.c + ""));
        dismiss();
        View.OnClickListener r5 = this.a;
        if (r5 == null) goto L6;
        r5.onClick(null);
        return;
    }

    @Override // android.app.Dialog
    public void show() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "authorization_show").p("uid", this.c + ""));
        super.show();
    }
}
