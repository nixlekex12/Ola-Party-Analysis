package com.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.facebook.internal.q0;
import com.facebook.internal.z0;
import com.facebook.login.LoginFragment;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class FacebookActivity extends FragmentActivity {

    @NotNull
    public static final a k = null;
    private static final String l = null;

    @Nullable
    private Fragment j;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
        l = FacebookActivity.class.getName();
    }

    public FacebookActivity() {
    }

    private final void i() {
        Intent r0 = getIntent();
        q0 r1 = q0.a;
        Intrinsics.checkNotNullExpressionValue(r0, "requestIntent");
        FacebookException r2 = q0.t(q0.y(r0));
        Intent r3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        setResult(0, q0.n(r3, null, r2));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void dump(@NotNull String r3, @Nullable FileDescriptor r4, @NotNull PrintWriter r5, @Nullable String[] r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return;
    L17:
        Intrinsics.checkNotNullParameter(r3, "prefix");     // Catch: Throwable -> L14
        Intrinsics.checkNotNullParameter(r5, "writer");     // Catch: Throwable -> L14
        com.facebook.internal.logging.dumpsys.a r0 = com.facebook.internal.logging.dumpsys.a.a.a();     // Catch: Throwable -> L14
        if (r0 != null) goto L8;
        Boolean r1 = null;
    L10:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L12;
        return;
    L12:
        super.dump(r3, r4, r5, r6);     // Catch: Throwable -> L14
        return;
    L8:
        r1 = Boolean.valueOf(r0.a(r3, r5, r6));     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @Nullable
    public final Fragment g() {
        return this.j;
    }

    @NotNull
    protected Fragment h() {
        Intent r0 = getIntent();
        FragmentManager r1 = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(r1, "supportFragmentManager");
        Fragment r3 = r1.findFragmentByTag("SingleFragment");
        if (r3 == null) goto L5;
        return r3;
    L5:
        if (Intrinsics.c("FacebookDialogFragment", r0.getAction()) == false) goto L7;
        com.facebook.internal.l r2 = new com.facebook.internal.l();
        r2.setRetainInstance(true);
        r2.show(r1, "SingleFragment");
        Fragment r4 = r2;
    L9:
        return r4;
    L7:
        LoginFragment r5 = new LoginFragment();
        r5.setRetainInstance(true);
        r1.beginTransaction().c(R.id.com_facebook_fragment_container, r5, "SingleFragment").h();
        r4 = r5;
        goto L9
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r2) {
        Intrinsics.checkNotNullParameter(r2, "newConfig");
        super.onConfigurationChanged(r2);
        Fragment r0 = this.j;
        if (r0 == null) goto L7;
        r0.onConfigurationChanged(r2);
        return;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle r3) {
        w.O(getApplicationContext());
        super.onCreate(r3);
        Intent r4 = getIntent();
        if (w.H() == true) goto L5;
        z0 r0 = z0.a;
        z0.l0(l, "Facebook SDK not initialized. Make sure you call sdkInitialize inside your Application's onCreate method.");
        Context r1 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r1, "applicationContext");
        w.O(r1);
    L5:
        setContentView(R.layout.com_facebook_activity_layout);
        if (Intrinsics.c("PassThrough", r4.getAction()) == false) goto L9;
        i();
        return;
    L9:
        this.j = h();
    }
}
