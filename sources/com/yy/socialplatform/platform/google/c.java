package com.yy.socialplatform.platform.google;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.billingclient.api.i1;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.socialplatformbase.callback.n;
import com.yy.socialplatformbase.data.e;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements e {
    private C2698c a;
    private n b;

    class a implements OnSuccessListener<Void> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        public void a(Void r3) {
            m.l("FTLogin HagoSmsRetriever", "start onSuccess", new Object[0]);
            if (c.b(this.a) == null) goto L6;
            c.b(this.a).onStartSuccess();
            return;
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public /* bridge */ /* synthetic */ void onSuccess(Void r1) {
            a(r1);
        }
    }

    class b implements OnFailureListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(@NonNull Exception r4) {
            m.c("FTLogin HagoSmsRetriever", "start onFailure", r4, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: com.yy.socialplatform.platform.google.c$c, reason: collision with other inner class name */
    private class C2698c extends BroadcastReceiver {
        private Pattern a;
        final /* synthetic */ c b;

        private C2698c(c r1) {
            this.b = r1;
            this.a = Pattern.compile("\\d{4,8}");
        }

        /* synthetic */ C2698c(c r1, a r2) {
            this(r1);
        }

        @Nullable
        private String a(@Nullable String r3) {
            if (r.e(r3) == false) goto L5;
            return null;
        L5:
            Matcher r4 = this.a.matcher(r3);
            if (r4.find() == true) goto L8;
            return null;
        L8:
            return r4.group();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r5, Intent r6) {
            if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(r6.getAction()) == false) goto L20;
            Bundle r7 = r6.getExtras();
            m.l("FTLogin HagoSmsRetriever", "onReceive %s", new Object[]{r7});
            Status r0 = null;
            if (r7 == null) goto L7;
            r0 = (Status) r7.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
        L7:
            if (r0 == null) goto L21;
            int r1 = r0.getStatusCode();
            if (r1 != 0) goto L11;
            String r8 = (String) r7.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
            m.l("FTLogin HagoSmsRetriever", "onReceive SUCCESS %s", new Object[]{r8});
            String r9 = a(r8);
            if (r.s(r9) >= 4) goto L17;
            return;
        L17:
            if (c.b(this.b) == null) goto L25;
            c.b(this.b).a(r9);
            return;
        L25:
            return;
        L11:
            if (r1 == 15) goto L13;
            m.w("FTLogin HagoSmsRetriever", "onReceive unknown result", new Object[0]);
            return;
        L13:
            m.w("FTLogin HagoSmsRetriever", "onReceive TIMEOUT", new Object[0]);
            return;
        L21:
            return;
        }
    }

    public c() {
    }

    static /* synthetic */ n b(c r0) {
        return r0.b;
    }

    private void d(Context r4) {
        if (this.a != null) goto L9;
        this.a = new C2698c(this, null);
        IntentFilter r0 = new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        if (Build.VERSION.SDK_INT < 33) goto L7;
        i1.a(r4, this.a, r0, 2);
        return;
    L7:
        r4.registerReceiver(this.a, r0);
        return;
    }

    @Override // com.yy.socialplatformbase.data.e
    public void a(n r1) {
        e(r1);
        f();
    }

    public void c() {
        m.l("FTLogin HagoSmsRetriever", "onDestroy mSmsCodeListener %s", new Object[]{this.b});
        this.b = null;
        if (this.a == null) goto L6;
        g.b.unregisterReceiver(this.a);
        return;
    }

    public void e(@NonNull n r1) {
        this.b = r1;
    }

    public void f() {
        m.l("FTLogin HagoSmsRetriever", "start", new Object[0]);
        Task<Void> r0 = SmsRetriever.getClient(g.b).startSmsRetriever();
        r0.addOnSuccessListener(new a(this));
        r0.addOnFailureListener(new b(this));
        d(g.b);
    }

    @Override // com.yy.socialplatformbase.data.e
    public void stop() {
        c();
    }
}
