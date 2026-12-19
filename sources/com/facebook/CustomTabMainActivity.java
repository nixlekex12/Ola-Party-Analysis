package com.facebook;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.internal.q0;
import com.facebook.internal.z0;
import com.facebook.login.LoginTargetApp;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class CustomTabMainActivity extends Activity {

    @NotNull
    public static final a c = null;

    @JvmField
    @NotNull
    public static final String d = null;

    @JvmField
    @NotNull
    public static final String f = null;

    @JvmField
    @NotNull
    public static final String g = null;

    @JvmField
    @NotNull
    public static final String h = null;

    @JvmField
    @NotNull
    public static final String i = null;

    @JvmField
    @NotNull
    public static final String j = null;

    @JvmField
    @NotNull
    public static final String k = null;
    private boolean a;

    @Nullable
    private BroadcastReceiver b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Bundle a(a r0, String r1) {
            return r0.b(r1);
        }

        private final Bundle b(String r2) {
            Uri r3 = Uri.parse(r2);
            z0 r0 = z0.a;
            Bundle r1 = z0.q0(r3.getQuery());
            r1.putAll(z0.q0(r3.getFragment()));
            return r1;
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LoginTargetApp.values().length];
            r0[LoginTargetApp.INSTAGRAM.ordinal()] = 1;
            a = r0;
        }
    }

    static {
        c = new a(null);
        d = Intrinsics.o(CustomTabMainActivity.class.getSimpleName(), ".extra_action");
        f = Intrinsics.o(CustomTabMainActivity.class.getSimpleName(), ".extra_params");
        g = Intrinsics.o(CustomTabMainActivity.class.getSimpleName(), ".extra_chromePackage");
        h = Intrinsics.o(CustomTabMainActivity.class.getSimpleName(), ".extra_url");
        i = Intrinsics.o(CustomTabMainActivity.class.getSimpleName(), ".extra_targetApp");
        j = Intrinsics.o(CustomTabMainActivity.class.getSimpleName(), ".action_refresh");
        k = Intrinsics.o(CustomTabMainActivity.class.getSimpleName(), ".no_activity_exception");
    }

    public CustomTabMainActivity() {
        this.a = true;
    }

    private final void a(int r5, Intent r6) {
        BroadcastReceiver r0 = this.b;
        if (r0 == null) goto L7;
        androidx.localbroadcastmanager.content.a.b(this).e(r0);
    L7:
        if (r6 == null) goto L16;
        String r2 = r6.getStringExtra(h);
        if (r2 == null) goto L11;
        Bundle r3 = a.a(c, r2);
    L12:
        q0 r4 = q0.a;
        Intent r7 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r7, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Intent r1 = q0.n(r7, r3, null);
        if (r1 == null) goto L17;
        r6 = r1;
    L17:
        setResult(r5, r6);
        finish();
        return;
    L11:
        r3 = new Bundle();
        goto L12
    L16:
        q0 r8 = q0.a;
        Intent r9 = getIntent();
        Intrinsics.checkNotNullExpressionValue(r9, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        r6 = q0.n(r9, null, null);
        goto L17
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r8) {
        super.onCreate(r8);
        String r0 = CustomTabActivity.c;
        if (Intrinsics.c(r0, getIntent().getAction()) == false) goto L7;
        setResult(0);
    L5:
        finish();
        return;
    L7:
        if (r8 != null) goto L20;
        String r9 = getIntent().getStringExtra(d);
        if (r9 != null) goto L11;
        return;
    L11:
        Bundle r1 = getIntent().getBundleExtra(f);
        String r3 = getIntent().getStringExtra(g);
        LoginTargetApp r4 = LoginTargetApp.Companion.a(getIntent().getStringExtra(i));
        if (b.a[r4.ordinal()] != 1) goto L14;
        com.facebook.internal.d r5 = new com.facebook.internal.i0(r9, r1);
    L15:
        boolean r10 = r5.a(this, r3);
        this.a = false;
        if (r10 == true) goto L18;
        setResult(0, getIntent().putExtra(k, true));
        goto L5
    L18:
        BroadcastReceiver r11 = new CustomTabMainActivity$onCreate$redirectReceiver$1(this);
        this.b = r11;
        androidx.localbroadcastmanager.content.a.b(this).c(r11, new IntentFilter(r0));
        return;
    L14:
        r5 = new com.facebook.internal.d(r9, r1);
        goto L15
    }

    @Override // android.app.Activity
    protected void onNewIntent(@NotNull Intent r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        super.onNewIntent(r4);
        if (Intrinsics.c(j, r4.getAction()) == false) goto L7;
        Intent r0 = new Intent(CustomTabActivity.d);
        androidx.localbroadcastmanager.content.a.b(this).d(r0);
    L5:
        a(-1, r4);
        return;
    L7:
        if (Intrinsics.c(CustomTabActivity.c, r4.getAction()) == true) goto L5;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.a == false) goto L5;
        a(0, null);
    L5:
        this.a = true;
    }
}
