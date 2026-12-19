package com.vk.sdk.dialogs;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.vk.sdk.VKServiceActivity;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b implements DialogInterface.OnDismissListener {

    @Nullable
    protected com.vk.sdk.api.c a;
    protected WebView b;
    protected View c;
    protected View d;
    protected Bundle f;
    protected Intent g;
    protected int h;
    protected int i;
    protected Dialog j;

    class a implements DialogInterface.OnCancelListener {
        final /* synthetic */ Dialog a;
        final /* synthetic */ b b;

        a(b r1, Dialog r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            this.a.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.vk.sdk.dialogs.b$b, reason: collision with other inner class name */
    private static class C0674b extends WebViewClient {
        boolean a;

        @NonNull
        final b b;

        /* JADX INFO: renamed from: com.vk.sdk.dialogs.b$b$a */
        class a implements DialogInterface.OnClickListener {
            final /* synthetic */ C0674b a;

            a(C0674b r1) {
                this.a = r1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface r1, int r2) {
                b.b(this.a.b);
            }
        }

        /* JADX INFO: renamed from: com.vk.sdk.dialogs.b$b$b, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0675b implements DialogInterface.OnClickListener {
            final /* synthetic */ C0674b a;

            DialogInterfaceOnClickListenerC0675b(C0674b r1) {
                this.a = r1;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface r1, int r2) {
                b.c(this.a.b);
            }
        }

        public C0674b(@NonNull b r2) {
            this.a = true;
            this.b = r2;
        }

        boolean a(String r7) {
            int r1 = 0;
            if (r7.startsWith("https://oauth.vk.com/blank.html") == false) goto L16;
            Intent r0 = new Intent("com.vk.auth-token");
            String r8 = r7.substring(r7.indexOf(35) + 1);
            r0.putExtra("extra-token-data", r8);
            Map<String, String> r9 = com.vk.sdk.util.c.a(r8);
            com.vk.sdk.api.c r2 = this.b.a;
            if (r2 == null) goto L7;
            r0.putExtra("extra-validation-request", r2.c.registerObject());
        L7:
            if (r9 != null) goto L9;
        L13:
            b r10 = this.b;
            r1 = -1;
        L14:
            b.a(r10, r1, r0);
            b.b(this.b);
            return true;
        L9:
            if (r9.containsKey("error") == false) goto L11;
        L12:
            r10 = this.b;
            goto L14
        L11:
            if (r9.containsKey("cancel") == false) goto L13;
        L16:
            return false;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView r2, String r3) {
            super.onPageFinished(r2, r3);
            if (this.a == false) goto L9;
            View r4 = this.b.c;
            if (r4 == null) goto L7;
            r4.setVisibility(8);
        L7:
            r2.setVisibility(0);
            return;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView r1, String r2, Bitmap r3) {
            super.onPageStarted(r1, r2, r3);
            a(r2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView r1, int r2, String r3, String r4) {
            super.onReceivedError(r1, r2, r3, r4);
            this.a = false;
            new AlertDialog.Builder(r1.getContext()).setMessage(r3).setPositiveButton(R.string.vk_retry, new DialogInterfaceOnClickListenerC0675b(this)).setNegativeButton(android.R.string.cancel, new a(this)).show();     // Catch: Exception -> L5
            return;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView r1, String r2) {
            if (a(r2) == false) goto L5;
            return true;
        L5:
            this.a = true;
            return false;
        }
    }

    public b() {
        this.h = -1;
    }

    static /* synthetic */ void a(b r0, int r1, Intent r2) {
        r0.g(r1, r2);
    }

    static /* synthetic */ void b(b r0) {
        r0.d();
    }

    static /* synthetic */ void c(b r0) {
        r0.e();
    }

    private void d() {
        Dialog r0 = this.j;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void e() {
        com.vk.sdk.api.c r1 = this.a;     // Catch: Exception -> L16
        if (r1 != null) goto L6;
        String r2 = null;
    L8:
        if (r2 != null) goto L14;
        int r3 = this.f.getInt("client_id", 0);     // Catch: Exception -> L16
        String r6 = this.f.getString("scope");     // Catch: Exception -> L16
        String r7 = this.f.getString("version");     // Catch: Exception -> L16
        boolean r8 = this.f.getBoolean("revoke", false);     // Catch: Exception -> L16
        Locale r9 = Locale.US;     // Catch: Exception -> L16
        Object[] r11 = new Object[5];     // Catch: Exception -> L16
        r11[0] = Integer.valueOf(r3);     // Catch: Exception -> L16
        r11[1] = r6;     // Catch: Exception -> L16
        r11[2] = "https://oauth.vk.com/blank.html";     // Catch: Exception -> L16
        r11[3] = r7;     // Catch: Exception -> L16
        if (r8 == false) goto L12;
        int r4 = 1;
    L13:
        r11[4] = Integer.valueOf(r4);     // Catch: Exception -> L16
        r2 = String.format(r9, "https://oauth.vk.com/authorize?client_id=%s&scope=%s&redirect_uri=%s&display=mobile&v=%s&response_type=token&revoke=%d", r11);     // Catch: Exception -> L16
        goto L14
    L12:
        r4 = 0;
    L14:
        this.b.setWebViewClient(new C0674b(this));     // Catch: Exception -> L16
        this.b.getSettings().setJavaScriptEnabled(true);     // Catch: Exception -> L16
        this.b.loadUrl(r2);     // Catch: Exception -> L16
        this.b.setBackgroundColor(0);     // Catch: Exception -> L16
        this.b.setLayerType(1, null);     // Catch: Exception -> L16
        this.b.setVerticalScrollBarEnabled(false);     // Catch: Exception -> L16
        this.b.setVisibility(4);     // Catch: Exception -> L16
        this.b.setOverScrollMode(2);     // Catch: Exception -> L16
        this.c.setVisibility(0);     // Catch: Exception -> L16
        return;
    L6:
        r2 = r1.k;     // Catch: Exception -> L16
    L16:
        f(0);
        d();
    }

    private void f(int r1) {
        this.h = r1;
    }

    private void g(int r1, Intent r2) {
        this.h = r1;
        this.g = r2;
    }

    public void h(@NonNull Activity r1, Bundle r2, int r3, @Nullable com.vk.sdk.api.c r4) {
        this.a = r4;
        this.f = r2;
        this.i = r3;
        View r5 = View.inflate(r1, R.layout.vk_open_auth_dialog, null);
        this.d = r5;
        this.c = r5.findViewById(R.id.progress);
        this.b = (WebView) this.d.findViewById(R.id.copyUrl);
        Dialog r6 = new Dialog(r1, R.style.VKAlertDialog);
        r6.setContentView(this.d);
        r6.setOnCancelListener(new a(this, r6));
        r6.setOnDismissListener(this);
        r6.getWindow().setStatusBarColor(0);
        this.j = r6;
        r6.show();
        e();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r4) {
        View r5 = this.d;
        if (r5 != null) goto L5;
        Activity r6 = null;
    L7:
        if ((r6 instanceof VKServiceActivity) == false) goto L10;
        ((VKServiceActivity) r6).g(this.i, this.h, this.g);
        return;
    L10:
        return;
    L5:
        r6 = (Activity) r5.getContext();
        goto L7
    }
}
