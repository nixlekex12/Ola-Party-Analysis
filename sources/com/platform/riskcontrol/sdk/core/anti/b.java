package com.platform.riskcontrol.sdk.core.anti;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final AtomicBoolean b = null;

    @NotNull
    private static final AtomicBoolean c = null;

    static {
        a = new b();
        b = new AtomicBoolean(false);
        c = new AtomicBoolean(false);
    }

    private b() {
    }

    @JvmStatic
    @NotNull
    public static final String a() {
        if (c.get() == false) goto L6;
        return "getSceneScript";
    L6:
        return "AntiGetSdkCodeSceneReqHw";
    }

    @JvmStatic
    @NotNull
    public static final String b(boolean r1) {
        if (c.get() == false) goto L6;
        return "risk/sdk";
    L6:
        if (r1 == false) goto L9;
        return "joyyrisk_gateway_service_hw_test";
    L9:
        return "joyyrisk_gateway_service_hw";
    }

    @JvmStatic
    @NotNull
    public static final String c() {
        if (c.get() == false) goto L6;
        return "verifyPcid";
    L6:
        return "AntiVerifySdkResultReqHw";
    }

    @JvmStatic
    public static final void d(boolean r3) {
        if (b.compareAndSet(false, true) == false) goto L6;
        c.set(r3);
        com.platform.riskcontrol.sdk.core.utils.d.d("AntiUriSwitcher", Intrinsics.o("initialization: isNewUri = ", Boolean.valueOf(r3)));
        return;
    }

    @JvmStatic
    @NotNull
    public static final String e() {
        if (c.get() == false) goto L6;
        return "getScript";
    L6:
        return "AntiGetSdkCodeReqHw";
    }

    @JvmStatic
    @NotNull
    public static final String f(boolean r1) {
        if (c.get() == false) goto L6;
        return "risk/sdk";
    L6:
        if (r1 == false) goto L9;
        return "joyyrisk_gateway_pcid_hw_test";
    L9:
        return "svc_anti_codegetverify_service_hw";
    }

    @JvmStatic
    @NotNull
    public static final String g() {
        if (c.get() == false) goto L6;
        return "getPcid";
    L6:
        return "AntiGetPcidReqHw";
    }

    @JvmStatic
    @NotNull
    public static final String h(boolean r1) {
        if (c.get() == false) goto L6;
        return "risk/sdk";
    L6:
        if (r1 == false) goto L9;
        return "joyyrisk_gateway_pcid_hw_test";
    L9:
        return "svc_anti_pcid_service_hw";
    }
}
