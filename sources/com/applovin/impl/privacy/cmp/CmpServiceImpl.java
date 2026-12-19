package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.applovin.impl.g4;
import com.applovin.impl.k3;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinCmpService;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class CmpServiceImpl implements AppLovinCmpService, com.applovin.impl.privacy.cmp.a.d {
    private final k a;
    private final k3 b;
    private com.applovin.impl.privacy.cmp.a c;
    private d d;
    private e e;

    class a implements d {
        final /* synthetic */ AppLovinCmpService.OnCompletedListener a;
        final /* synthetic */ Activity b;
        final /* synthetic */ CmpServiceImpl c;

        /* JADX INFO: renamed from: com.applovin.impl.privacy.cmp.CmpServiceImpl$a$a, reason: collision with other inner class name */
        class C0133a implements e {
            final /* synthetic */ a a;

            C0133a(a r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
            public void a(AppLovinCmpError r2) {
                this.a.a.onCompleted(r2);
            }
        }

        a(CmpServiceImpl r1, AppLovinCmpService.OnCompletedListener r2, Activity r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.d
        public void a(AppLovinCmpError r3) {
            if (r3 == null) goto L5;
            this.a.onCompleted(r3);
            return;
        L5:
            this.c.showCmp(this.b, new C0133a(this));
        }
    }

    class b implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ CmpServiceImpl b;

        b(CmpServiceImpl r1, Activity r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.b(this.b).a(this.a, CmpServiceImpl.a(this.b), this.b);
        }
    }

    class c implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ CmpServiceImpl b;

        c(CmpServiceImpl r1, Activity r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CmpServiceImpl.b(this.b).b(this.a, CmpServiceImpl.a(this.b), this.b);
        }
    }

    public interface d {
        void a(AppLovinCmpError r1);
    }

    public interface e {
        void a(AppLovinCmpError r1);
    }

    public CmpServiceImpl(k r2) {
        this.a = r2;
        this.c = b();
        this.b = new k3(r2.t().f());
    }

    static /* synthetic */ k3 a(CmpServiceImpl r0) {
        return r0.b;
    }

    private void a() {
        com.applovin.impl.privacy.cmp.a r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a();
    }

    private void a(AppLovinCmpError r2) {
        d r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a(r2);
        this.d = null;
    }

    private com.applovin.impl.privacy.cmp.a b() {
        if (zp.a("com.google.android.ump.ConsentForm") == false) goto L7;
        return new com.applovin.impl.privacy.cmp.a(this.a);
    L7:
        if (this.a.t().k() == true) goto L9;
        return null;
    L9:
        if (this.a.t().e() != g4.a.c) goto L14;
        t.h("AppLovinSdk", "Could not load Google UMP. Please add the Google User Messaging Platform SDK into your application. Instructions can be found here: https://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow#enabling-google-ump");
        return null;
    L14:
        return null;
    }

    static /* synthetic */ com.applovin.impl.privacy.cmp.a b(CmpServiceImpl r0) {
        return r0.c;
    }

    private void b(AppLovinCmpError r2) {
        e r0 = this.e;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.a(r2);
        this.e = null;
    }

    private void c() {
        if (hasSupportedCmp() == true) goto L5;
        return;
    L5:
        this.c.c();
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public boolean hasSupportedCmp() {
        if (this.c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public void loadCmp(Activity r3, d r4) {
        if (hasSupportedCmp() == true) goto L6;
        r4.a(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
        return;
    L6:
        this.d = r4;
        b r5 = new b(this, r3);
        if (this.c.d() == false) goto L9;
        AppLovinSdkUtils.runOnUiThread(r5);
        return;
    L9:
        r5.run();
    }

    @Override // com.applovin.impl.privacy.cmp.a.d
    public void onFlowHidden(Bundle r1) {
        b(null);
        a();
    }

    @Override // com.applovin.impl.privacy.cmp.a.d
    public void onFlowLoadFailed(CmpErrorImpl r1) {
        a(r1);
        a();
    }

    @Override // com.applovin.impl.privacy.cmp.a.d
    public void onFlowLoaded(Bundle r1) {
        a(null);
    }

    @Override // com.applovin.impl.privacy.cmp.a.d
    public void onFlowShowFailed(CmpErrorImpl r1) {
        b(r1);
        a();
    }

    public void showCmp(Activity r2, e r3) {
        c r0 = new c(this, r2);
        this.e = r3;
        if (this.c.e() == false) goto L5;
        AppLovinSdkUtils.runOnUiThread(r0);
        return;
    L5:
        r0.run();
    }

    @Override // com.applovin.sdk.AppLovinCmpService
    public void showCmpForExistingUser(@NonNull Activity r4, @NonNull AppLovinCmpService.OnCompletedListener r5) {
        this.a.L();
        if (t.a() == false) goto L6;
        this.a.L().a("AppLovinCmpService", "showCmpForExistingUser(activity=" + r4 + ", completedListener=" + r5 + ")");
    L6:
        if (hasSupportedCmp() == true) goto L9;
        r5.onCompleted(new CmpErrorImpl(AppLovinCmpError.Code.INTEGRATION_ERROR, "A supported CMP is not integrated"));
        return;
    L9:
        c();
        loadCmp(r4, new a(this, r5, r4));
    }

    @NonNull
    public String toString() {
        return "[CmpService]";
    }
}
