package com.facebook.internal;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class j0 {

    @NotNull
    public static final j0 a = null;

    @Metadata
    public interface a {
        void a(@Nullable String r1);
    }

    @Metadata
    public static final class b implements InstallReferrerStateListener {
        final /* synthetic */ InstallReferrerClient a;
        final /* synthetic */ a b;

        b(InstallReferrerClient r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int r5) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L31;
            return;
        L31:
            if (r5 == 0) goto L34;
            if (r5 != 2) goto L33;
            j0 r6 = j0.a;     // Catch: Throwable -> L24
        L10:
            j0.a(r6);     // Catch: Throwable -> L24
        L33:
            this.a.endConnection();     // Catch: Throwable -> L24 Exception -> L29
            return;
        L36:
            return;
        L34:
            ReferrerDetails r7 = this.a.getInstallReferrer();     // Catch: Throwable -> L24 RemoteException -> L30
            Intrinsics.checkNotNullExpressionValue(r7, "{\n                      referrerClient.installReferrer\n                    }");     // Catch: Throwable -> L24 RemoteException -> L30
            String r8 = r7.getInstallReferrer();     // Catch: Throwable -> L24
            if (r8 != null) goto L16;
        L20:
            r6 = j0.a;     // Catch: Throwable -> L24
            goto L10
        L16:
            if (kotlin.text.h.U(r8, "fb", false, 2, null) == false) goto L18;
        L19:
            this.b.a(r8);     // Catch: Throwable -> L24
            goto L20
        L18:
            if (kotlin.text.h.U(r8, "facebook", false, 2, null) == false) goto L20;
        L37:
            return;
        L24:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
        }
    }

    static {
        a = new j0();
    }

    private j0() {
    }

    public static final /* synthetic */ void a(j0 r0) {
        r0.e();
    }

    private final boolean b() {
        return com.facebook.w.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    private final void c(a r3) {
        InstallReferrerClient r0 = InstallReferrerClient.newBuilder(com.facebook.w.l()).build();
        r0.startConnection(new b(r0, r3));     // Catch: Exception -> L5
        return;
    }

    @JvmStatic
    public static final void d(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        j0 r0 = a;
        if (r0.b() == true) goto L6;
        r0.c(r2);
        return;
    }

    private final void e() {
        com.facebook.w.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
