package com.facebook.login;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum LoginTargetApp extends Enum<LoginTargetApp> {
    private static final /* synthetic */ LoginTargetApp[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final LoginTargetApp FACEBOOK = null;
    public static final LoginTargetApp INSTAGRAM = null;

    @NotNull
    private final String targetApp;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LoginTargetApp a(@Nullable String r6) {
            LoginTargetApp[] r0 = LoginTargetApp.values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            LoginTargetApp r3 = r0[r2];
            r2 = r2 + 1;
            if (Intrinsics.c(r3.toString(), r6) == false) goto L3;
            return r3;
        L8:
            return LoginTargetApp.FACEBOOK;
        }
    }

    private static final /* synthetic */ LoginTargetApp[] $values() {
        return new LoginTargetApp[]{FACEBOOK, INSTAGRAM};
    }

    static {
        FACEBOOK = new LoginTargetApp("FACEBOOK", 0, "facebook");
        INSTAGRAM = new LoginTargetApp("INSTAGRAM", 1, "instagram");
        $VALUES = $values();
        Companion = new a(null);
    }

    private LoginTargetApp(String r1, int r2, String r3) {
        super(r1, r2);
        this.targetApp = r3;
    }

    @JvmStatic
    @NotNull
    public static final LoginTargetApp fromString(@Nullable String r1) {
        return Companion.a(r1);
    }

    public static LoginTargetApp valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (LoginTargetApp) Enum.valueOf(LoginTargetApp.class, r1);
    }

    public static LoginTargetApp[] values() {
        LoginTargetApp[] r0 = $VALUES;
        return (LoginTargetApp[]) Arrays.copyOf(r0, r0.length);
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.targetApp;
    }
}
