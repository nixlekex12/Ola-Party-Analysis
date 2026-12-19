package com.facebook.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class d {

    @NotNull
    public static final a b = null;

    @NotNull
    private Uri a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public Uri a(@NotNull String r4, @Nullable Bundle r5) {
            Intrinsics.checkNotNullParameter(r4, "action");
            z0 r0 = z0.a;
            return z0.g(t0.b(), com.facebook.w.x() + "/dialog/" + r4, r5);
        }
    }

    static {
        b = new a(null);
    }

    public d(@NotNull String r6, @Nullable Bundle r7) {
        Intrinsics.checkNotNullParameter(r6, "action");
        if (r7 != null) goto L5;
        r7 = new Bundle();
    L5:
        GamingAction[] r0 = GamingAction.values();
        ArrayList r1 = new ArrayList(r0.length);
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L9;
        r1.add(r0[r3].getRawValue());
        r3 = r3 + 1;
        goto L6
    L9:
        if (r1.contains(r6) == false) goto L11;
        z0 r4 = z0.a;
        Uri r8 = z0.g(t0.g(), Intrinsics.o("/dialog/", r6), r7);
    L12:
        this.a = r8;
        return;
    L11:
        r8 = b.a(r6, r7);
        goto L12
    }

    public final boolean a(@NotNull Activity r4, @Nullable String r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L15;
        return false;
    L15:
        Intrinsics.checkNotNullParameter(r4, "activity");     // Catch: Throwable -> L10
        CustomTabsIntent r0 = new CustomTabsIntent.b(com.facebook.login.b.c.b()).a();     // Catch: Throwable -> L10
        r0.a.setPackage(r5);     // Catch: Throwable -> L10
        r0.a(r4, this.a);     // Catch: ActivityNotFoundException -> L9 Throwable -> L10
        return true;
    L9:
        return false;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    protected final void b(@NotNull Uri r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "<set-?>");     // Catch: Throwable -> L7
        this.a = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
