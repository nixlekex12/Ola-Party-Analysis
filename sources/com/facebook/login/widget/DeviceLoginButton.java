package com.facebook.login.widget;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.login.DeviceLoginManager;
import com.facebook.login.LoginBehavior;
import com.facebook.login.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class DeviceLoginButton extends LoginButton {

    @Nullable
    private Uri C;

    @Metadata
    private final class a extends LoginButton.c {
        final /* synthetic */ DeviceLoginButton b;

        public a(DeviceLoginButton r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.b = r2;
            super(r2);
        }

        @Override // com.facebook.login.widget.LoginButton.c
        @NotNull
        protected s b() {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
            return null;
        L10:
            DeviceLoginManager r0 = DeviceLoginManager.o.a();     // Catch: Throwable -> L7
            r0.C(this.b.getDefaultAudience());     // Catch: Throwable -> L7
            r0.F(LoginBehavior.DEVICE_AUTH);     // Catch: Throwable -> L7
            r0.P(this.b.getDeviceRedirectUri());     // Catch: Throwable -> L7
            return r0;
        L7:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
            return null;
        }
    }

    public DeviceLoginButton(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
    }

    public DeviceLoginButton(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
    }

    @Nullable
    public final Uri getDeviceRedirectUri() {
        return this.C;
    }

    @Override // com.facebook.login.widget.LoginButton
    @NotNull
    protected LoginButton.c getNewLoginClickListener() {
        return new a(this);
    }

    public final void setDeviceRedirectUri(@Nullable Uri r1) {
        this.C = r1;
    }
}
