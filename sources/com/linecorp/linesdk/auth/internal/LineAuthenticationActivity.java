package com.linecorp.linesdk.auth.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineApiResponseCode;
import com.linecorp.linesdk.auth.LineAuthenticationConfig;
import com.linecorp.linesdk.auth.LineLoginResult;
import com.live.party.R;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class LineAuthenticationActivity extends Activity {
    private boolean a;

    @Nullable
    private d b;

    @NonNull
    private c c;

    public LineAuthenticationActivity() {
    }

    @NonNull
    public static Intent a(@NonNull Context r2, @NonNull LineAuthenticationConfig r3, @NonNull List<String> r4) {
        Intent r0 = new Intent(r2, LineAuthenticationActivity.class);
        r0.putExtra("authentication_config", r3);
        r0.putExtra("permissions", (String[]) r4.toArray(new String[r4.size()]));
        return r0;
    }

    @NonNull
    public static LineLoginResult b(@NonNull Intent r3) {
        LineLoginResult r4 = (LineLoginResult) r3.getParcelableExtra("authentication_result");
        if (r4 == null) goto L5;
        return r4;
    L5:
        return new LineLoginResult(LineApiResponseCode.INTERNAL_ERROR, new LineApiError("Authentication result is not found."));
    }

    @MainThread
    final void c(@NonNull LineLoginResult r3) {
        d r0 = this.b;
        if (r0 != null) goto L6;
        finish();
        return;
    L6:
        int r1 = r0.d;
        if (r1 != d.a.b) goto L11;
        if (this.a == true) goto L11;
    L12:
        Intent r2 = new Intent();
        r2.putExtra("authentication_result", r3);
        setResult(-1, r2);
        finish();
        return;
    L11:
        if (r1 == d.a.d) goto L12;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int r3, int r4, Intent r5) {
        super.onActivityResult(r3, r4, r5);
        if (this.b.d != d.a.b) goto L11;
        c r6 = this.c;
        if (r3 == 3) goto L7;
        return;
    L7:
        if (r6.h.d == d.a.c) goto L13;
        new Handler(Looper.getMainLooper()).postDelayed(new c.b(r6, 0), 1000);
        return;
    L13:
        return;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r5) {
        super.onCreate(r5);
        setContentView(R.layout.linesdk_activity_lineauthentication);
        Intent r0 = getIntent();
        LineAuthenticationConfig r1 = (LineAuthenticationConfig) r0.getParcelableExtra("authentication_config");
        if (r1 != null) goto L6;
        c(new LineLoginResult(LineApiResponseCode.INTERNAL_ERROR, new LineApiError("The requested parameter is illegal.")));
        return;
    L6:
        if (r5 != null) goto L8;
        d r6 = new d();
    L11:
        this.b = r6;
        this.c = new c(this, r1, r6, r0.getStringArrayExtra("permissions"));
        return;
    L8:
        r6 = (d) r5.getParcelable("authenticationStatus");
        if (r6 != null) goto L11;
        r6 = new d();
        goto L11
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent r5) {
        super.onNewIntent(r5);
        if (this.b.d != d.a.b) goto L31;
        c r0 = this.c;
        d r1 = r0.h;
        r1.d = d.a.c;
        a r2 = r0.e;
        Uri r6 = r5.getData();
        if (r6 != null) goto L8;
        String r7 = "Illegal redirection from external application.";
    L7:
        a.c r8 = a.c.a(r7);
    L19:
        if (r8.b() == true) goto L26;
        d r3 = r0.h;
        r3.d = d.a.d;
        LineAuthenticationActivity r4 = r0.a;
        if (r8.c() == false) goto L23;
        LineApiResponseCode r9 = LineApiResponseCode.AUTHENTICATION_AGENT_ERROR;
    L24:
        r4.c(new LineLoginResult(r9, r8.d()));
        return;
    L23:
        r9 = LineApiResponseCode.INTERNAL_ERROR;
        goto L24
    L26:
        c.a r10 = new c.a(r0, 0);
        String[] r11 = new String[1];
        if (TextUtils.isEmpty(r8.a) == true) goto L30;
        r11[0] = r8.a;
        r10.execute(r11);
        return;
    L30:
        throw new UnsupportedOperationException("requestToken is null. Please check result by isSuccess before.");
    L8:
        String r12 = r2.a.c;
        String r13 = r6.getQueryParameter("state");
        if (r12 != null) goto L11;
    L17:
        r7 = "Illegal parameter value of 'state'.";
        goto L7
    L11:
        if (r12.equals(r13) == false) goto L17;
        String r14 = r6.getQueryParameter("code");
        if (TextUtils.isEmpty(r14) == true) goto L16;
        r8 = new a.c(r14, null, null, null);
        goto L19
    L16:
        r8 = new a.c(null, r6.getQueryParameter("error"), r6.getQueryParameter("error_description"), null);
        goto L19
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        int r0 = this.b.d;
        byte r2 = 0;
        if (r0 != d.a.a) goto L6;
        c r1 = this.c;
        d r3 = r1.h;
        r3.d = d.a.b;
        new c.AsyncTaskC0595c(r1, r2).execute(new Void[0]);
    L8:
        this.a = false;
        return;
    L6:
        if (r0 == d.a.c) goto L8;
        c r4 = this.c;
        new Handler(Looper.getMainLooper()).postDelayed(new c.b(r4, r2), 1000);
        goto L8
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle r3) {
        super.onSaveInstanceState(r3);
        r3.putParcelable("authenticationStatus", this.b);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.a = true;
    }
}
