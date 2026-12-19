package com.facebook.devicerequests.internal;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.SmartLoginOption;
import com.facebook.internal.t;
import com.facebook.internal.z0;
import com.facebook.w;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;
    private static final String b = null;

    @NotNull
    private static final HashMap<String, NsdManager.RegistrationListener> c = null;

    /* JADX INFO: renamed from: com.facebook.devicerequests.internal.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0325a implements NsdManager.RegistrationListener {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        C0325a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(@NotNull NsdServiceInfo r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "serviceInfo");
            a r3 = a.a;
            a.a(this.b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(@NotNull NsdServiceInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "NsdServiceInfo");
            if (Intrinsics.c(this.a, r2.getServiceName()) == true) goto L6;
            a r3 = a.a;
            a.a(this.b);
            return;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(@NotNull NsdServiceInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "serviceInfo");
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(@NotNull NsdServiceInfo r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "serviceInfo");
        }
    }

    static {
        a = new a();
        b = a.class.getCanonicalName();
        c = new HashMap();
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@Nullable String r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L10;
        return;
    L10:
        a.b(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
    }

    @TargetApi(16)
    private final void b(String r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return;
    L23:
        NsdManager.RegistrationListener r0 = c.get(r4);     // Catch: Throwable -> L18
        if (r0 == null) goto L17;
        Object r1 = w.l().getSystemService("servicediscovery");     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        ((NsdManager) r1).unregisterService(r0);     // Catch: IllegalArgumentException -> L12 Throwable -> L18
    L14:
        c.remove(r4);     // Catch: Throwable -> L18
        return;
    L12:
        e = move-exception;
        z0 r2 = z0.a;     // Catch: Throwable -> L18
        z0.k0(b, e);     // Catch: Throwable -> L18
        goto L14
    L16:
        throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");     // Catch: Throwable -> L18
    L17:
        return;
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    @Nullable
    public static final Bitmap c(@Nullable String r12) {
        Bitmap r2 = null;
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L38;
        return null;
    L38:
        EnumMap r8 = new EnumMap(EncodeHintType.class);     // Catch: Throwable -> L30
        r8.put(EncodeHintType.MARGIN, 2);     // Catch: Throwable -> L30
        BitMatrix r13 = new MultiFormatWriter().encode(r12, BarcodeFormat.QR_CODE, CrashConfig.DEFAULT_MAX_NO_OF_LINES, CrashConfig.DEFAULT_MAX_NO_OF_LINES, r8);     // Catch: WriterException -> L33 Throwable -> L30
        int r10 = r13.getHeight();     // Catch: WriterException -> L33 Throwable -> L30
        int r9 = r13.getWidth();     // Catch: WriterException -> L33 Throwable -> L30
        int[] r4 = new int[r10 * r9];     // Catch: WriterException -> L33 Throwable -> L30
        if (r10 <= 0) goto L23;
        int r3 = 0;
    L9:
        int r5 = r3 + 1;     // Catch: WriterException -> L33 Throwable -> L30
        int r6 = r3 * r9;     // Catch: WriterException -> L33 Throwable -> L30
        if (r9 <= 0) goto L20;
        int r7 = 0;
    L12:
        int r11 = r7 + 1;     // Catch: WriterException -> L33 Throwable -> L30
        int r14 = r6 + r7;     // Catch: WriterException -> L33 Throwable -> L30
        if (r13.get(r7, r3) == false) goto L15;
        int r15 = -16777216;
    L16:
        r4[r14] = r15;     // Catch: WriterException -> L33 Throwable -> L30
        if (r11 >= r9) goto L20;
        r7 = r11;
        goto L12
    L15:
        r15 = -1;
    L20:
        if (r5 >= r10) goto L23;
        r3 = r5;
    L23:
        Bitmap r16 = Bitmap.createBitmap(r9, r10, Bitmap.Config.ARGB_8888);     // Catch: WriterException -> L33 Throwable -> L30
        r16.setPixels(r4, 0, r9, 0, 0, r9, r10);     // Catch: WriterException -> L27 Throwable -> L30
    L41:
        return r16;
    L27:
        r2 = r16;
    L29:
        return r2;
    L30:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return null;
    }

    @JvmStatic
    @NotNull
    public static final String d(@Nullable Map<String, String> r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L5;
        return null;
    L5:
        if (r5 == null) goto L13;
    L9:
        String r3 = Build.DEVICE;     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r3, "DEVICE");     // Catch: Throwable -> L7
        r5.put("device", r3);     // Catch: Throwable -> L7
        String r4 = Build.MODEL;     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r4, "MODEL");     // Catch: Throwable -> L7
        r5.put("model", r4);     // Catch: Throwable -> L7
        String r6 = new JSONObject(r5).toString();     // Catch: Throwable -> L7
        Intrinsics.checkNotNullExpressionValue(r6, "JSONObject(deviceInfo as Map<*, *>).toString()");     // Catch: Throwable -> L7
        return r6;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return null;
    L13:
        r5 = new HashMap();     // Catch: Throwable -> L7
        goto L9
    }

    @JvmStatic
    public static final boolean e() {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L14;
        return false;
    L14:
        FetchedAppSettingsManager r1 = FetchedAppSettingsManager.a;     // Catch: Throwable -> L11
        t r2 = FetchedAppSettingsManager.f(w.m());     // Catch: Throwable -> L11
        if (r2 == null) goto L16;
        if (r2.r().contains(SmartLoginOption.Enabled) == false) goto L17;
        return true;
    L17:
        return false;
    L16:
        return false;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return false;
    }

    @JvmStatic
    public static final boolean f(@Nullable String r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(a.class) == false) goto L12;
        return false;
    L12:
    L9:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, a.class);
        return false;
    L6:
        if (e() == false) goto L14;
        return a.g(r3);
    L14:
        return false;
    }

    @TargetApi(16)
    private final boolean g(String r11) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L17;
        return false;
    L17:
        HashMap<String, NsdManager.RegistrationListener> r0 = c;     // Catch: Throwable -> L14
        if (r0.containsKey(r11) == false) goto L8;
        return true;
    L8:
        String r2 = "fbsdk_" + Intrinsics.o("android-", h.I(w.C(), '.', '|', false, 4, null)) + '_' + r11;     // Catch: Throwable -> L14
        NsdServiceInfo r4 = new NsdServiceInfo();     // Catch: Throwable -> L14
        r4.setServiceType("_fb._tcp.");     // Catch: Throwable -> L14
        r4.setServiceName(r2);     // Catch: Throwable -> L14
        r4.setPort(80);     // Catch: Throwable -> L14
        Object r5 = w.l().getSystemService("servicediscovery");     // Catch: Throwable -> L14
        if (r5 == null) goto L13;
        C0325a r6 = new C0325a(r2, r11);     // Catch: Throwable -> L14
        r0.put(r11, r6);     // Catch: Throwable -> L14
        ((NsdManager) r5).registerService(r4, 1, r6);     // Catch: Throwable -> L14
        return true;
    L13:
        throw new NullPointerException("null cannot be cast to non-null type android.net.nsd.NsdManager");     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }
}
