package com.yy.hiyo.app.deeplink;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    @NotNull
    public static final b d = null;

    @NotNull
    private final Context a;

    @NotNull
    private final n b;

    @NotNull
    private final InstallReferrerClient c;

    public static final class a implements InstallReferrerStateListener {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(r r0, int r1) {
            b(r0, r1);
        }

        private static final void b(r r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            r.b(r2, r3);     // Catch: Exception -> L5
            return;
        L5:
            e = move-exception;
            com.yy.base.logger.m.d("PlayInstallReferrer", "InstallReferrerResponse, exception:" + e, new Object[0]);
            r.c(r2, new o());
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            com.yy.base.logger.m.l("PlayInstallReferrer", "onInstallReferrerServiceDisconnected", new Object[0]);
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(final int r3) {
            final r r0 = this.a;
            u.q(new q(r0, r3));
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new b(null);
    }

    public r(@NotNull Context r2, @NotNull n r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "installListener");
        this.a = r2;
        this.b = r3;
        InstallReferrerClient r4 = InstallReferrerClient.newBuilder(r2).build();
        Intrinsics.checkNotNullExpressionValue(r4, "newBuilder(context).build()");
        this.c = r4;
        com.yy.appbase.deeplink.f.i("4");     // Catch: Exception -> L5
        r4.startConnection(new a(this));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("PlayInstallReferrer", "startConnection, exception:" + e, new Object[0]);
        e(new o());
    }

    public static /* synthetic */ void a(r r0, o r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ void b(r r0, int r1) {
        r0.d(r1);
    }

    public static final /* synthetic */ void c(r r0, o r1) {
        r0.e(r1);
    }

    private final void d(int r11) {
        if (r11 != 0) goto L5;
        ReferrerDetails r12 = this.c.getInstallReferrer();
        Intrinsics.checkNotNullExpressionValue(r12, "referrerClient.installReferrer");
        String r2 = r12.getInstallReferrer();
        Intrinsics.checkNotNullExpressionValue(r2, "response.installReferrer");
        long r3 = r12.getReferrerClickTimestampSeconds();
        long r5 = r12.getInstallBeginTimestampSeconds();
        boolean r7 = r12.getGooglePlayInstantParam();
        com.yy.base.logger.m.l("PlayInstallReferrer", "referrerUrl=" + r2 + ", referrerClickTime=" + r3 + ", appInstallTime=" + r5 + ", instantExperienceLaunched=" + r7, new Object[0]);
        o r0 = new o();
        r0.k(r12);
        r0.l(r2);
        r0.h(r3);
        r0.i(r5);
        r0.j(r7);
        e(r0);
    L13:
        this.c.endConnection();
        return;
    L5:
        if (r11 != 1) goto L7;
        com.yy.base.logger.m.l("PlayInstallReferrer", "Connection couldn't be established.", new Object[0]);
        o r13 = new o();
    L11:
        e(r13);
        goto L13
    L7:
        if (r11 != 2) goto L13;
        com.yy.base.logger.m.l("PlayInstallReferrer", "API not available on the current Play Store app.", new Object[0]);
        r13 = new o();
        goto L11
    }

    private final void e(final o r2) {
        u.W(new p(this, r2));
    }

    private static final void f(r r1, o r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$installData");
        r1.b.Kc(r2);
    }
}
