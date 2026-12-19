package com.facebook.login;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum LoginBehavior extends Enum<LoginBehavior> {
    private static final /* synthetic */ LoginBehavior[] $VALUES = null;
    public static final LoginBehavior DEVICE_AUTH = null;
    public static final LoginBehavior DIALOG_ONLY = null;
    public static final LoginBehavior KATANA_ONLY = null;
    public static final LoginBehavior NATIVE_ONLY = null;
    public static final LoginBehavior NATIVE_WITH_FALLBACK = null;
    public static final LoginBehavior WEB_ONLY = null;
    private final boolean allowsCustomTabAuth;
    private final boolean allowsDeviceAuth;
    private final boolean allowsFacebookLiteAuth;
    private final boolean allowsGetTokenAuth;
    private final boolean allowsInstagramAppAuth;
    private final boolean allowsKatanaAuth;
    private final boolean allowsWebViewAuth;

    private static final /* synthetic */ LoginBehavior[] $values() {
        return new LoginBehavior[]{NATIVE_WITH_FALLBACK, NATIVE_ONLY, KATANA_ONLY, WEB_ONLY, DIALOG_ONLY, DEVICE_AUTH};
    }

    static {
        NATIVE_WITH_FALLBACK = new LoginBehavior("NATIVE_WITH_FALLBACK", 0, true, true, true, false, true, true, true);
        NATIVE_ONLY = new LoginBehavior("NATIVE_ONLY", 1, true, true, false, false, false, true, true);
        KATANA_ONLY = new LoginBehavior("KATANA_ONLY", 2, false, true, false, false, false, false, false);
        WEB_ONLY = new LoginBehavior("WEB_ONLY", 3, false, false, true, false, true, false, false);
        DIALOG_ONLY = new LoginBehavior("DIALOG_ONLY", 4, false, true, true, false, true, true, true);
        DEVICE_AUTH = new LoginBehavior("DEVICE_AUTH", 5, false, false, false, true, false, false, false);
        $VALUES = $values();
    }

    private LoginBehavior(String r1, int r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9) {
        super(r1, r2);
        this.allowsGetTokenAuth = r3;
        this.allowsKatanaAuth = r4;
        this.allowsWebViewAuth = r5;
        this.allowsDeviceAuth = r6;
        this.allowsCustomTabAuth = r7;
        this.allowsFacebookLiteAuth = r8;
        this.allowsInstagramAppAuth = r9;
    }

    public static LoginBehavior valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (LoginBehavior) Enum.valueOf(LoginBehavior.class, r1);
    }

    public static LoginBehavior[] values() {
        LoginBehavior[] r0 = $VALUES;
        return (LoginBehavior[]) Arrays.copyOf(r0, r0.length);
    }

    public final boolean allowsCustomTabAuth() {
        return this.allowsCustomTabAuth;
    }

    public final boolean allowsDeviceAuth() {
        return this.allowsDeviceAuth;
    }

    public final boolean allowsFacebookLiteAuth() {
        return this.allowsFacebookLiteAuth;
    }

    public final boolean allowsGetTokenAuth() {
        return this.allowsGetTokenAuth;
    }

    public final boolean allowsInstagramAppAuth() {
        return this.allowsInstagramAppAuth;
    }

    public final boolean allowsKatanaAuth() {
        return this.allowsKatanaAuth;
    }

    public final boolean allowsWebViewAuth() {
        return this.allowsWebViewAuth;
    }
}
