package com.facebook.appevents;

import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.FacebookException;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.internal.n0;
import com.facebook.internal.z0;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class AppEvent implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final int MAX_IDENTIFIER_LENGTH = 40;
    private static final long serialVersionUID = 1;

    @NotNull
    private static final HashSet<String> validatedIdentifiers = null;

    @Nullable
    private final String checksum;
    private final boolean inBackground;
    private final boolean isImplicit;

    @NotNull
    private final JSONObject jsonObject;

    @NotNull
    private final String name;

    @Metadata
    public static final class SerializationProxyV2 implements Serializable {

        @NotNull
        public static final a Companion = null;
        private static final long serialVersionUID = 20160803001L;

        @Nullable
        private final String checksum;
        private final boolean inBackground;
        private final boolean isImplicit;

        @NotNull
        private final String jsonString;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new a(null);
        }

        public SerializationProxyV2(@NotNull String r2, boolean r3, boolean r4, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "jsonString");
            this.jsonString = r2;
            this.isImplicit = r3;
            this.inBackground = r4;
            this.checksum = r5;
        }

        private final Object readResolve() throws JSONException, ObjectStreamException {
            return new AppEvent(this.jsonString, this.isImplicit, this.inBackground, this.checksum, null);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(a r0, String r1) {
            return r0.c(r1);
        }

        public static final /* synthetic */ void b(a r0, String r1) {
            r0.d(r1);
        }

        private final String c(String r5) {
            MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            Charset r2 = Charset.forName("UTF-8");     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            Intrinsics.checkNotNullExpressionValue(r2, "Charset.forName(charsetName)");     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            if (r5 == null) goto L8;
            byte[] r6 = r5.getBytes(r2);     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            Intrinsics.checkNotNullExpressionValue(r6, "(this as java.lang.String).getBytes(charset)");     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            r1.update(r6, 0, r6.length);     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            byte[] r7 = r1.digest();     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            Intrinsics.checkNotNullExpressionValue(r7, "digest.digest()");     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
            return com.facebook.appevents.internal.g.c(r7);
        L8:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: UnsupportedEncodingException -> L9 NoSuchAlgorithmException -> L12
        L9:
            e = move-exception;
            z0.k0("Failed to generate checksum: ", e);
            return "1";
        L12:
            e = move-exception;
            z0.k0("Failed to generate checksum: ", e);
            return "0";
        }

        private final void d(String r9) {
            if (r9 != null) goto L5;
        L33:
            if (r9 != null) goto L35;
            r9 = "<None Provided>";
        L35:
            kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
            String r10 = String.format(Locale.ROOT, "Identifier '%s' must be less than %d characters", Arrays.copyOf(new Object[]{r9, 40}, 2));
            Intrinsics.checkNotNullExpressionValue(r10, "java.lang.String.format(locale, format, *args)");
            throw new FacebookException(r10);
        L5:
            if (r9.length() != 0) goto L7;
            boolean r5 = true;
        L8:
            if (r5 == true) goto L33;
            if (r9.length() > 40) goto L33;
            HashSet r1 = AppEvent.access$getValidatedIdentifiers$cp();
            monitor-enter(r1);
            boolean r6 = AppEvent.access$getValidatedIdentifiers$cp().contains(r9);     // Catch: Throwable -> L30
            Unit r7 = Unit.a;     // Catch: Throwable -> L30
            monitor-exit(r1);
            if (r6 == false) goto L18;
            return;
        L18:
            if (new Regex("^[0-9a-zA-Z_]+[0-9a-zA-Z _-]*$").matches(r9) == false) goto L27;
            HashSet r0 = AppEvent.access$getValidatedIdentifiers$cp();
            monitor-enter(r0);
            AppEvent.access$getValidatedIdentifiers$cp().add(r9);     // Catch: Throwable -> L24
            monitor-exit(r0);
            return;
        L24:
            th = move-exception;
            throw th;
        L27:
            kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;
            String r11 = String.format("Skipping event named '%s' due to illegal name - must be under 40 chars and alphanumeric, _, - or space, and not start with a space or hyphen.", Arrays.copyOf(new Object[]{r9}, 1));
            Intrinsics.checkNotNullExpressionValue(r11, "java.lang.String.format(format, *args)");
            throw new FacebookException(r11);
        L30:
            th = move-exception;
            throw th;
        L7:
            r5 = false;
            goto L8
        }
    }

    static {
        Companion = new a(null);
        validatedIdentifiers = new HashSet();
    }

    public AppEvent(@NotNull String r7, @NotNull String r8, @Nullable Double r9, @Nullable Bundle r10, boolean r11, boolean r12, @Nullable UUID r13) throws JSONException, FacebookException {
        Intrinsics.checkNotNullParameter(r7, "contextName");
        Intrinsics.checkNotNullParameter(r8, "eventName");
        this.isImplicit = r11;
        this.inBackground = r12;
        this.name = r8;
        this.jsonObject = getJSONObjectForAppEvent(r7, r8, r9, r10, r13);
        this.checksum = calculateChecksum();
    }

    private AppEvent(String r2, boolean r3, boolean r4, String r5) {
        JSONObject r0 = new JSONObject(r2);
        this.jsonObject = r0;
        this.isImplicit = r3;
        String r6 = r0.optString("_eventName");
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.optString(Constants.EVENT_NAME_EVENT_KEY)");
        this.name = r6;
        this.checksum = r5;
        this.inBackground = r4;
    }

    public /* synthetic */ AppEvent(String r1, boolean r2, boolean r3, String r4, DefaultConstructorMarker r5) {
        this(r1, r2, r3, r4);
    }

    public static final /* synthetic */ HashSet access$getValidatedIdentifiers$cp() {
        return validatedIdentifiers;
    }

    private final String calculateChecksum() {
        a r0 = Companion;
        String r1 = this.jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.toString()");
        return a.a(r0, r1);
    }

    private final JSONObject getJSONObjectForAppEvent(String r7, String r8, Double r9, Bundle r10, UUID r11) {
        a r0 = Companion;
        a.b(r0, r8);
        JSONObject r1 = new JSONObject();
        String r2 = com.facebook.appevents.restrictivedatafilter.a.e(r8);
        if (Intrinsics.c(r2, r8) == false) goto L5;
        r2 = com.facebook.appevents.integrity.d.d(r8);
    L5:
        r1.put("_eventName", r2);
        r1.put("_eventName_md5", a.a(r0, r2));
        r1.put("_logTime", System.currentTimeMillis() / ((long) 1000));
        r1.put("_ui", r7);
        if (r11 == null) goto L8;
        r1.put("_session_id", r11);
    L8:
        if (r10 == null) goto L13;
        Map<String, String> r12 = validateParameters(r10);
        Iterator<String> r13 = r12.keySet().iterator();
    L11:
        if (r13.hasNext() == false) goto L13;
        String r14 = r13.next();
        r1.put(r14, r12.get(r14));
    L13:
        if (r9 == null) goto L16;
        r1.put("_valueToSum", r9.doubleValue());
    L16:
        if (this.inBackground == false) goto L19;
        r1.put("_inBackground", "1");
    L19:
        if (this.isImplicit == false) goto L21;
        r1.put("_implicitlyLogged", "1");
    L22:
        return r1;
    L21:
        n0.a r15 = n0.e;
        LoggingBehavior r16 = LoggingBehavior.APP_EVENTS;
        String r17 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r17, "eventObject.toString()");
        r15.c(r16, "AppEvents", "Created app event '%s'", new Object[]{r17});
        goto L22
    }

    private final Map<String, String> validateParameters(Bundle r6) {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r6.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L14;
        String r2 = r1.next();
        a r3 = Companion;
        Intrinsics.checkNotNullExpressionValue(r2, "key");
        a.b(r3, r2);
        Object r4 = r6.get(r2);
        if ((r4 instanceof String) == true) goto L12;
        if ((r4 instanceof Number) == true) goto L12;
        kotlin.jvm.internal.d0 r5 = kotlin.jvm.internal.d0.a;
        String r7 = String.format("Parameter value '%s' for key '%s' should be a string or a numeric type.", Arrays.copyOf(new Object[]{r4, r2}, 2));
        Intrinsics.checkNotNullExpressionValue(r7, "java.lang.String.format(format, *args)");
        throw new FacebookException(r7);
    L12:
        r0.put(r2, r4.toString());
        goto L4
    L14:
        if (ProtectedModeManager.a.f(r6) == true) goto L16;
        com.facebook.appevents.integrity.e r8 = com.facebook.appevents.integrity.e.a;
        com.facebook.appevents.integrity.e.c(r0, this.name);
    L16:
        com.facebook.appevents.integrity.b.c(r0);
        com.facebook.appevents.restrictivedatafilter.a r9 = com.facebook.appevents.restrictivedatafilter.a.a;
        com.facebook.appevents.restrictivedatafilter.a.f(r0, this.name);
        com.facebook.appevents.eventdeactivation.a r10 = com.facebook.appevents.eventdeactivation.a.a;
        com.facebook.appevents.eventdeactivation.a.c(r0, this.name);
        return r0;
    }

    private final Object writeReplace() throws ObjectStreamException {
        String r1 = this.jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.toString()");
        return new SerializationProxyV2(r1, this.isImplicit, this.inBackground, this.checksum);
    }

    public final boolean getIsImplicit() {
        return this.isImplicit;
    }

    @NotNull
    public final JSONObject getJSONObject() {
        return this.jsonObject;
    }

    @NotNull
    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean isChecksumValid() {
        if (this.checksum != null) goto L6;
        return true;
    L6:
        return Intrinsics.c(calculateChecksum(), this.checksum);
    }

    public final boolean isImplicit() {
        return this.isImplicit;
    }

    @NotNull
    public String toString() {
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = String.format("\"%s\", implicit: %b, json: %s", Arrays.copyOf(new Object[]{this.jsonObject.optString("_eventName"), Boolean.valueOf(this.isImplicit), this.jsonObject.toString()}, 3));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        return r1;
    }
}
