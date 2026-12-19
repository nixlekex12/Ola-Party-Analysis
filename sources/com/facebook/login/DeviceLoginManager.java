package com.facebook.login;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class DeviceLoginManager extends s {

    @NotNull
    public static final a o = null;

    @NotNull
    private static final kotlin.j<DeviceLoginManager> p = null;

    @Nullable
    private Uri n;

    @Metadata
    public static final class a {
        static final /* synthetic */ kotlin.reflect.l<Object>[] a = null;

        static {
            a = new kotlin.reflect.l[]{z.i(new PropertyReference1Impl(z.b(a.class), "instance", "getInstance()Lcom/facebook/login/DeviceLoginManager;"))};
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final DeviceLoginManager a() {
            return (DeviceLoginManager) DeviceLoginManager.O().getValue();
        }
    }

    static {
        o = new a(null);
        p = kotlin.k.b(DeviceLoginManager$Companion$instance$2.INSTANCE);
    }

    public DeviceLoginManager() {
    }

    public static final /* synthetic */ kotlin.j O() {
        if (com.facebook.internal.instrument.crashshield.a.d(DeviceLoginManager.class) == false) goto L10;
        return null;
    L10:
        return p;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, DeviceLoginManager.class);
        return null;
    }

    public final void P(@Nullable Uri r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        this.n = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }
}
