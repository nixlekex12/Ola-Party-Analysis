package com.vk.sdk.dialogs;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.vk.sdk.api.httpClient.VKAbstractOperation;
import com.vk.sdk.api.httpClient.VKHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private final com.vk.sdk.api.c a;
    private EditText b;
    private ImageView c;
    private ProgressBar d;
    private float e;

    /* JADX INFO: renamed from: com.vk.sdk.dialogs.a$a, reason: collision with other inner class name */
    class ViewOnFocusChangeListenerC0673a implements View.OnFocusChangeListener {
        final /* synthetic */ AlertDialog a;
        final /* synthetic */ a b;

        ViewOnFocusChangeListenerC0673a(a r1, AlertDialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View r1, boolean r2) {
            if (r2 == false) goto L5;
            this.a.getWindow().setSoftInputMode(5);
            return;
        }
    }

    class b implements TextView.OnEditorActionListener {
        final /* synthetic */ AlertDialog a;
        final /* synthetic */ a b;

        b(a r1, AlertDialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView r1, int r2, KeyEvent r3) {
            if (r2 != 4) goto L6;
            a.a(this.b);
            this.a.dismiss();
            return true;
        L6:
            return false;
        }
    }

    class c implements DialogInterface.OnClickListener {
        final /* synthetic */ a a;

        c(a r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface r1, int r2) {
            a.a(this.a);
            r1.dismiss();
        }
    }

    class d implements DialogInterface.OnCancelListener {
        final /* synthetic */ AlertDialog a;
        final /* synthetic */ a b;

        d(a r1, AlertDialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            this.a.dismiss();
            a.b(this.b).c.j();
        }
    }

    class e extends com.vk.sdk.api.httpClient.b.AbstractC0672b {
        final /* synthetic */ a a;

        e(a r1) {
            this.a = r1;
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
        public /* bridge */ /* synthetic */ void a(VKAbstractOperation r1, Bitmap r2) {
            c((com.vk.sdk.api.httpClient.b) r1, r2);
        }

        @Override // com.vk.sdk.api.httpClient.VKAbstractOperation.c
        public /* bridge */ /* synthetic */ void b(VKAbstractOperation r1, com.vk.sdk.api.c r2) {
            d((com.vk.sdk.api.httpClient.b) r1, r2);
        }

        public void c(com.vk.sdk.api.httpClient.b r1, Bitmap r2) {
            a.c(this.a).setImageBitmap(r2);
            a.c(this.a).setVisibility(0);
            a.d(this.a).setVisibility(8);
        }

        public void d(com.vk.sdk.api.httpClient.b r1, com.vk.sdk.api.c r2) {
            a.e(this.a);
        }
    }

    static {
    }

    public a(com.vk.sdk.api.c r1) {
        this.a = r1;
    }

    static /* synthetic */ void a(a r0) {
        r0.g();
    }

    static /* synthetic */ com.vk.sdk.api.c b(a r0) {
        return r0.a;
    }

    static /* synthetic */ ImageView c(a r0) {
        return r0.c;
    }

    static /* synthetic */ ProgressBar d(a r0) {
        return r0.d;
    }

    static /* synthetic */ void e(a r0) {
        r0.f();
    }

    private void f() {
        com.vk.sdk.api.httpClient.b r0 = new com.vk.sdk.api.httpClient.b(this.a.j);
        r0.i = this.e;
        r0.q(new e(this));
        VKHttpClient.c(r0);
    }

    private void g() {
        com.vk.sdk.api.c r0 = this.a;
        if (this.b.getText() == null) goto L5;
        String r1 = this.b.getText().toString();
    L6:
        r0.a(r1);
        return;
    L5:
        r1 = "";
        goto L6
    }

    public void h(@NonNull Context r4, @Nullable DialogInterface.OnDismissListener r5) {
        View r0 = View.inflate(r4, R.layout.vk_captcha_dialog, null);
        this.b = (EditText) r0.findViewById(R.id.captchaAnswer);
        this.c = (ImageView) r0.findViewById(R.id.imageView);
        this.d = (ProgressBar) r0.findViewById(R.id.progressBar);
        this.e = r4.getResources().getDisplayMetrics().density;
        AlertDialog r1 = new AlertDialog.Builder(r4).setView(r0).create();
        this.b.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0673a(this, r1));
        this.b.setOnEditorActionListener(new b(this, r1));
        r1.setButton(-2, r4.getString(android.R.string.ok), new c(this));
        r1.setOnCancelListener(new d(this, r1));
        if (r5 == null) goto L5;
        r1.setOnDismissListener(r5);
    L5:
        f();
        r1.show();
    }
}
