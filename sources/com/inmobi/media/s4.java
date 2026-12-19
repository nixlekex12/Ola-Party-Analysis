package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class s4 {

    @NotNull
    public static final s4 a = null;

    @Nullable
    public static JSONObject b;

    @Nullable
    public static JSONObject c;

    @Nullable
    public static JSONObject d;

    @Nullable
    public static RootConfig e;

    static {
        a = new s4();
    }

    public s4() {
    }

    public static /* synthetic */ boolean a(s4 r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return r0.a(r1);
    }

    public static final void b(@Nullable JSONObject r0) {
        if (r0 == null) goto L6;
        b = r0;
        return;
    }

    @WorkerThread
    @Nullable
    public static final JSONObject c() {
        Context r2 = vc.d();
        if (r2 != null) goto L5;
        String r4 = null;
    L6:
        String r5 = Intrinsics.o(r4, "_preferences");
        if (r2 != null) goto L9;
        SharedPreferences r3 = null;
    L10:
        if (r3 != null) goto L88;
    L11:
        JSONObject r9 = null;
    L42:
        if (r9 != null) goto L81;
        JSONObject r10 = c;
        if (r10 != null) goto L47;
        return b;
    L47:
        if (b == null) goto L109;
        JSONObject r11 = new JSONObject();
        JSONObject r0 = c;
        if (r0 != null) goto L52;
        Iterator<String> r1 = null;
    L53:
        if (r1 != null) goto L56;
    L65:
        JSONObject r6 = b;
        if (r6 != null) goto L68;
        Iterator<String> r7 = null;
    L69:
        if (r7 != null) goto L72;
        return r11;
    L72:
        if (r7.hasNext() == false) goto L111;
        String r8 = r7.next();
        JSONObject r12 = a.g();     // Catch: JSONException -> L80
        if (r12 != null) goto L77;
        Object r13 = null;
    L78:
        r11.put(r8, r13);     // Catch: JSONException -> L80
        goto L72
    L77:
        r13 = r12.opt(r8);     // Catch: JSONException -> L80
        goto L78
    L111:
        return r11;
    L68:
        r7 = r6.keys();
    L56:
        if (r1.hasNext() == false) goto L65;
        String r14 = r1.next();
        JSONObject r15 = c;     // Catch: JSONException -> L64
        if (r15 != null) goto L61;
        Object r16 = null;
    L62:
        r11.put(r14, r16);     // Catch: JSONException -> L64
        goto L56
    L61:
        r16 = r15.opt(r14);     // Catch: JSONException -> L64
        goto L62
    L52:
        r1 = r0.keys();
        goto L53
    L109:
        return r10;
    L81:
        return r9;
    L88:
        Intrinsics.checkNotNullExpressionValue("s4", "TAG");     // Catch: Exception -> L17
        String r17 = r3.getString("IABTCF_TCString", null);     // Catch: Exception -> L17
        int r18 = r3.getInt("IABTCF_gdprApplies", -1);     // Catch: Exception -> L16
    L20:
        if (r17 != null) goto L82;
    L27:
        r9 = null;
    L28:
        if (r9 != null) goto L42;
        Intrinsics.checkNotNullExpressionValue("s4", "TAG");     // Catch: Exception -> L33
        String r19 = r3.getString("IABConsent_ConsentString", null);     // Catch: Exception -> L33
        String r20 = r3.getString("IABConsent_SubjectToGDPR", null);     // Catch: Exception -> L32
    L35:
        if (r19 == null) goto L11;
        JSONObject r21 = new JSONObject();     // Catch: JSONException -> L41
        r21.put("gdpr_consent", r19);     // Catch: JSONException -> L41
        if (r20 == null) goto L40;
        r21.put("gdpr", r20);     // Catch: JSONException -> L41
    L40:
        r9 = r21;
    L34:
        r20 = null;
    L33:
        r19 = null;
        goto L34
    L82:
        r9 = new JSONObject();     // Catch: JSONException -> L26
        r9.put("gdpr_consent", r17);     // Catch: JSONException -> L26
        if (r18 == (-1)) goto L28;
        r9.put("gdpr", String.valueOf(r18));     // Catch: JSONException -> L26
    L18:
        r18 = -1;
    L17:
        r17 = null;
        goto L18
    L9:
        r3 = r2.getSharedPreferences(r5, 0);
        goto L10
    L5:
        r4 = r2.getPackageName();
        goto L6
    }

    @JvmStatic
    public static final void c(@Nullable JSONObject r0) {
        if (r0 == null) goto L6;
        c = r0;
        return;
    }

    @JvmStatic
    public static /* synthetic */ void d() {
    }

    @VisibleForTesting
    @WorkerThread
    public static final byte e() {
        JSONObject r0 = c();
        if (r0 != null) goto L6;
        return -1;
    L6:
        if (r0.has("gdpr_consent") == false) goto L8;
        return 1;
    L8:
        if (r0.has("gdpr_consent_available") == true) goto L15;
        return -1;
    L15:
        return r0.getBoolean("gdpr_consent_available") ? 1 : 0;
    L18:
        return -1;
    }

    @JvmStatic
    public static /* synthetic */ void f() {
    }

    @JvmStatic
    @VisibleForTesting
    public static final void h() {
        e = (RootConfig) r3.a.a(vc.b(), "root");
    }

    @JvmStatic
    public static final void i() {
        b = null;
        c = null;
        d = null;
        e = null;
    }

    public final void a(@Nullable JSONObject r1) {
        d = r1;
    }

    public final boolean a() {
        return a(this, false, 1, null);
    }

    public final boolean a(boolean r4) {
        if (e != null) goto L5;
        j();
    L5:
        byte r0 = e();
        RootConfig r1 = e;
        if (r1 != null) goto L8;
        Boolean r2 = null;
    L10:
        if (r0 != 1) goto L12;
        return true;
    L12:
        if (Intrinsics.c(r2, Boolean.TRUE) == true) goto L18;
        if (r4 == true) goto L19;
        return false;
    L19:
        return true;
    L18:
        return true;
    L8:
        r2 = Boolean.valueOf(r1.shouldTransmitRequest());
        goto L10
    }

    @Nullable
    public final JSONObject b() {
        return d;
    }

    @Nullable
    public final JSONObject g() {
        return b;
    }

    public final void j() {
        e = (RootConfig) u2.a.a("root", vc.b(), null);
    }
}
