package com.facebook.internal.instrument;

import androidx.annotation.RestrictTo;
import com.facebook.internal.FeatureManager;
import com.facebook.w;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class f {

    @NotNull
    public static final f a = null;

    static {
        a = new f();
    }

    private f() {
    }

    public static /* synthetic */ void a(boolean r0) {
        e(r0);
    }

    public static /* synthetic */ void b(boolean r0) {
        g(r0);
    }

    public static /* synthetic */ void c(boolean r0) {
        f(r0);
    }

    @JvmStatic
    public static final void d() {
        if (w.p() == true) goto L5;
        return;
    L5:
        FeatureManager r0 = FeatureManager.a;
        FeatureManager.a(FeatureManager.Feature.CrashReport, new c());
        FeatureManager.a(FeatureManager.Feature.ErrorReport, new d());
        FeatureManager.a(FeatureManager.Feature.AnrReport, new e());
    }

    private static final void e(boolean r0) {
        if (r0 == false) goto L10;
        com.facebook.internal.instrument.crashreport.c.b.c();
        FeatureManager r1 = FeatureManager.a;
        if (FeatureManager.g(FeatureManager.Feature.CrashShield) == false) goto L7;
        b.b();
        com.facebook.internal.instrument.crashshield.a.a();
    L7:
        if (FeatureManager.g(FeatureManager.Feature.ThreadCheck) == false) goto L11;
        com.facebook.internal.instrument.threadcheck.a.a();
        return;
    L11:
        return;
    }

    private static final void f(boolean r0) {
        if (r0 == false) goto L5;
        com.facebook.internal.instrument.errorreport.e.d();
        return;
    }

    private static final void g(boolean r0) {
        if (r0 == false) goto L5;
        com.facebook.internal.instrument.anrreport.e.c();
        return;
    }
}
