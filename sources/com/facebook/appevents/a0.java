package com.facebook.appevents;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class a0 {

    @NotNull
    public static final a0 a = null;

    @Metadata
    public static final class a implements FetchedAppSettingsManager.a {
        a() {
        }

        public static /* synthetic */ void b(boolean r0) {
            p(r0);
        }

        public static /* synthetic */ void c(boolean r0) {
            s(r0);
        }

        public static /* synthetic */ void d(boolean r0) {
            o(r0);
        }

        public static /* synthetic */ void e(boolean r0) {
            t(r0);
        }

        public static /* synthetic */ void f(boolean r0) {
            w(r0);
        }

        public static /* synthetic */ void g(boolean r0) {
            m(r0);
        }

        public static /* synthetic */ void h(boolean r0) {
            r(r0);
        }

        public static /* synthetic */ void i(boolean r0) {
            q(r0);
        }

        public static /* synthetic */ void j(boolean r0) {
            u(r0);
        }

        public static /* synthetic */ void k(boolean r0) {
            v(r0);
        }

        public static /* synthetic */ void l(boolean r0) {
            n(r0);
        }

        private static final void m(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.aam.b.b();
            return;
        }

        private static final void n(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.restrictivedatafilter.a.a();
            return;
        }

        private static final void o(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.cloudbridge.b.b();
            return;
        }

        private static final void p(boolean r0) {
            if (r0 == false) goto L5;
            ModelManager.f();
            return;
        }

        private static final void q(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.eventdeactivation.a.a();
            return;
        }

        private static final void r(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.iap.k.a();
            return;
        }

        private static final void s(boolean r0) {
            if (r0 == false) goto L5;
            ProtectedModeManager.b();
            return;
        }

        private static final void t(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.integrity.c.a();
            return;
        }

        private static final void u(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.integrity.a.a();
            return;
        }

        private static final void v(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.integrity.d.a();
            return;
        }

        private static final void w(boolean r0) {
            if (r0 == false) goto L5;
            com.facebook.appevents.integrity.e.a();
            return;
        }

        @Override // com.facebook.internal.FetchedAppSettingsManager.a
        public void a(@Nullable com.facebook.internal.t r2) {
            FeatureManager r3 = FeatureManager.a;
            FeatureManager.a(FeatureManager.Feature.AAM, new p());
            FeatureManager.a(FeatureManager.Feature.RestrictiveDataFiltering, new s());
            FeatureManager.a(FeatureManager.Feature.PrivacyProtection, new t());
            FeatureManager.a(FeatureManager.Feature.EventDeactivation, new u());
            FeatureManager.a(FeatureManager.Feature.IapLogging, new v());
            FeatureManager.a(FeatureManager.Feature.ProtectedMode, new w());
            FeatureManager.a(FeatureManager.Feature.MACARuleMatching, new x());
            FeatureManager.a(FeatureManager.Feature.BlocklistEvents, new y());
            FeatureManager.a(FeatureManager.Feature.FilterRedactedEvents, new z());
            FeatureManager.a(FeatureManager.Feature.FilterSensitiveParams, new q());
            FeatureManager.a(FeatureManager.Feature.CloudBridge, new r());
        }

        @Override // com.facebook.internal.FetchedAppSettingsManager.a
        public void onError() {
        }
    }

    static {
        a = new a0();
    }

    private a0() {
    }

    @JvmStatic
    public static final void a() {
        if (com.facebook.internal.instrument.crashshield.a.d(a0.class) == false) goto L10;
        return;
    L10:
        FetchedAppSettingsManager r1 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L7
        FetchedAppSettingsManager.d(new a());     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a0.class);
    }
}
