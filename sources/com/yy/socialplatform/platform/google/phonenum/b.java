package com.yy.socialplatform.platform.google.phonenum;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import com.yy.base.utils.r;
import com.yy.socialplatformbase.callback.j;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private GoogleApiClient a;
    private j b;

    class a implements GoogleApiClient.ConnectionCallbacks {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnected(@Nullable Bundle r3) {
            m.l("FTLoginPhone PhoneHintHandler", "onConnected bundle %s", new Object[]{r3});
            if (b.b(this.a) == null) goto L6;
            b.b(this.a).c();
            return;
        }

        @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
        public void onConnectionSuspended(int r3) {
            m.d("FTLoginPhone PhoneHintHandler", "onConnectionSuspended %s", new Object[]{Integer.valueOf(r3)});
            if (b.b(this.a) == null) goto L6;
            b.b(this.a).e();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.google.phonenum.b$b, reason: collision with other inner class name */
    class C2700b implements com.yy.socialplatform.utils.a.b {
        final /* synthetic */ PendingIntent a;
        final /* synthetic */ b b;

        C2700b(b r1, PendingIntent r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.socialplatform.utils.a.b
        public void a(Fragment r1, int r2, int r3, Intent r4) {
            b.c(this.b, r2, r3, r4);
        }

        @Override // com.yy.socialplatform.utils.a.b
        public void b(Fragment r10) {
            r10.startIntentSenderForResult(this.a.getIntentSender(), c.b, null, 0, 0, 0, null);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            m.e("FTLoginPhone PhoneHintHandler", e);
        }

        @Override // com.yy.socialplatform.utils.a.b
        public /* synthetic */ void c(Fragment r1) {
            com.yy.socialplatform.utils.b.a(this, r1);
        }
    }

    public b() {
    }

    public static /* synthetic */ void a(b r0, ConnectionResult r1) {
        r0.g(r1);
    }

    static /* synthetic */ j b(b r0) {
        return r0.b;
    }

    static /* synthetic */ void c(b r0, int r1, int r2, Intent r3) {
        r0.h(r1, r2, r3);
    }

    private void d(FragmentActivity r7) {
        TelephonyManager r2 = q1.o(g.b);     // Catch: Exception -> L17
        if (r2 != null) goto L6;
    L8:
        boolean r3 = false;
    L9:
        boolean r4 = f();     // Catch: Exception -> L17
        if (r3 == false) goto L13;
        if (r4 == false) goto L13;
        GoogleApiClient r8 = new GoogleApiClient.Builder(r7).enableAutoManage(r7, new com.yy.socialplatform.platform.google.phonenum.a(this)).addApiIfAvailable(Auth.CREDENTIALS_API, new Scope[0]).build();     // Catch: Exception -> L17
        this.a = r8;     // Catch: Exception -> L17
        r8.registerConnectionCallbacks(new a(this));     // Catch: Exception -> L17
        this.a.connect();     // Catch: Exception -> L17
        return;
    L13:
        m.d("FTLoginPhone PhoneHintHandler", "init 没有sim卡, 或者 Google 服务不可用: hasSimCard %b, hasGoogleService %b", new Object[]{Boolean.valueOf(r3), Boolean.valueOf(r4)});     // Catch: Exception -> L17
        j r9 = this.b;     // Catch: Exception -> L17
        if (r9 == null) goto L24;
        r9.b();     // Catch: Exception -> L17
        return;
    L24:
        return;
    L6:
        if (r2.getSimState() != 5) goto L8;
        r3 = true;
    L17:
        e = move-exception;
        m.c("FTLoginPhone PhoneHintHandler", "init 谷歌服务异常", e, new Object[0]);
        j r10 = this.b;
        if (r10 == null) goto L25;
        r10.b();
        return;
    }

    private boolean f() {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(g.b) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void g(ConnectionResult r3) {
        m.d("FTLoginPhone PhoneHintHandler", "onConnectionFailed %s", new Object[]{r3});
        j r4 = this.b;
        if (r4 == null) goto L6;
        r4.d();
        return;
    }

    private void h(int r7, int r8, Intent r9) {
        int r1 = 2;
        m.l("FTLoginPhone PhoneHintHandler", "onActivityResult requestCode %d, resultCode %d, data %s", new Object[]{Integer.valueOf(r7), Integer.valueOf(r8), r9});
        if (r7 != c.b) goto L32;
        String r0 = "";
        if (r8 != (-1)) goto L18;
        Credential r10 = (Credential) r9.getParcelableExtra("com.google.android.gms.credentials.Credential");
        if (r10 == null) goto L9;
        r0 = p1.I(r10.getId());
    L9:
        m.l("FTLoginPhone PhoneHintHandler", "onActivityResult 选择号码结果: %s", new Object[]{r0});
        if (r.s(r0) > 2) goto L12;
    L14:
        j r11 = this.b;
        if (r11 == null) goto L33;
        r11.a(r0, 1);
        return;
    L33:
        return;
    L12:
        if (r0.startsWith("+") == false) goto L14;
        r0 = r0.substring(1);
        goto L14
    L18:
        if (r8 != 1002) goto L21;
        m.d("FTLoginPhone PhoneHintHandler", "onActivityResult 没有手机号可用", new Object[0]);
    L27:
        r1 = -1;
    L28:
        j r12 = this.b;
        if (r12 == null) goto L35;
        r12.a("", r1);
        return;
    L35:
        return;
    L21:
        if (r7 != 1001) goto L23;
        m.d("FTLoginPhone PhoneHintHandler", "onActivityResult 用户取消选择号码", new Object[0]);
        goto L28
    L23:
        Object[] r13 = new Object[0];
        if (r8 != 0) goto L26;
        m.d("FTLoginPhone PhoneHintHandler", "onActivityResult 用户点击弹窗外，取消操作", r13);
        goto L28
    L26:
        m.d("FTLoginPhone PhoneHintHandler", "onActivityResult 未知错误", r13);
        goto L27
    }

    public void e(j r1) {
        this.b = r1;
        d(r1.getActivity());
    }

    public void i() {
        j r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        FragmentActivity r1 = r0.getActivity();
        HintRequest r2 = new HintRequest.Builder().setPhoneNumberIdentifierSupported(true).build();
        PendingIntent r3 = Auth.CredentialsApi.getHintPickerIntent(this.a, r2);
        com.yy.socialplatform.utils.a.b(r1).a(new C2700b(this, r3)).c();
    }
}
