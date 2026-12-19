package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.internal.a1;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class f0 {

    @NotNull
    private final BroadcastReceiver a;

    @NotNull
    private final androidx.localbroadcastmanager.content.a b;
    private boolean c;

    @Metadata
    private final class a extends BroadcastReceiver {
        final /* synthetic */ f0 a;

        public a(f0 r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context r2, @NotNull Intent r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
            if (Intrinsics.c("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED", r3.getAction()) == false) goto L6;
            Profile r4 = (Profile) r3.getParcelableExtra("com.facebook.sdk.EXTRA_OLD_PROFILE");
            Profile r5 = (Profile) r3.getParcelableExtra("com.facebook.sdk.EXTRA_NEW_PROFILE");
            this.a.c(r4, r5);
            return;
        }
    }

    public f0() {
        a1.o();
        this.a = new a(this);
        androidx.localbroadcastmanager.content.a r0 = androidx.localbroadcastmanager.content.a.b(w.l());
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(FacebookSdk.getApplicationContext())");
        this.b = r0;
        d();
    }

    private final void a() {
        IntentFilter r0 = new IntentFilter();
        r0.addAction("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        this.b.c(this.a, r0);
    }

    public final boolean b() {
        return this.c;
    }

    protected abstract void c(@Nullable Profile r1, @Nullable Profile r2);

    public final void d() {
        if (this.c == false) goto L5;
        return;
    L5:
        a();
        this.c = true;
    }

    public final void e() {
        if (this.c == true) goto L5;
        return;
    L5:
        this.b.e(this.a);
        this.c = false;
    }
}
