package com.facebook.internal.instrument;

import android.os.Build;
import androidx.annotation.RestrictTo;
import com.facebook.internal.z0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class InstrumentData {

    @NotNull
    public static final b h = null;

    @NotNull
    private String a;

    @Nullable
    private Type b;

    @Nullable
    private JSONArray c;

    @Nullable
    private String d;

    @Nullable
    private String e;

    @Nullable
    private String f;

    @Nullable
    private Long g;

    @Metadata
    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type Analysis = null;
        public static final Type AnrReport = null;
        public static final Type CrashReport = null;
        public static final Type CrashShield = null;
        public static final Type ThreadCheck = null;
        public static final Type Unknown = null;

        @Metadata
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Type.values().length];
                r0[Type.Analysis.ordinal()] = 1;
                r0[Type.AnrReport.ordinal()] = 2;
                r0[Type.CrashReport.ordinal()] = 3;
                r0[Type.CrashShield.ordinal()] = 4;
                r0[Type.ThreadCheck.ordinal()] = 5;
                a = r0;
            }
        }

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Unknown, Analysis, AnrReport, CrashReport, CrashShield, ThreadCheck};
        }

        static {
            Unknown = new Type(ChangedBindAccount.PayPlatform.UNKNOWN, 0);
            Analysis = new Type("Analysis", 1);
            AnrReport = new Type("AnrReport", 2);
            CrashReport = new Type("CrashReport", 3);
            CrashShield = new Type("CrashShield", 4);
            ThreadCheck = new Type("ThreadCheck", 5);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            Type[] r0 = $VALUES;
            return (Type[]) Arrays.copyOf(r0, r0.length);
        }

        @NotNull
        public final String getLogPrefix() {
            int r0 = a.a[ordinal()];
            if (r0 != 1) goto L5;
            return "analysis_log_";
        L5:
            if (r0 != 2) goto L7;
            return "anr_log_";
        L7:
            if (r0 != 3) goto L9;
            return "crash_log_";
        L9:
            if (r0 != 4) goto L11;
            return "shield_log_";
        L11:
            if (r0 == 5) goto L13;
            return ChangedBindAccount.PayPlatform.UNKNOWN;
        L13:
            return "thread_check_log_";
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            int r0 = a.a[ordinal()];
            if (r0 != 1) goto L5;
            return "Analysis";
        L5:
            if (r0 != 2) goto L7;
            return "AnrReport";
        L7:
            if (r0 != 3) goto L9;
            return "CrashReport";
        L9:
            if (r0 != 4) goto L11;
            return "CrashShield";
        L11:
            if (r0 == 5) goto L13;
            return ChangedBindAccount.PayPlatform.UNKNOWN;
        L13:
            return "ThreadCheck";
        }
    }

    @Metadata
    public static final class a {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData a(@Nullable String r2, @Nullable String r3) {
            return new InstrumentData(r2, r3, null);
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData b(@Nullable Throwable r2, @NotNull Type r3) {
            Intrinsics.checkNotNullParameter(r3, "t");
            return new InstrumentData(r2, r3, null);
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData c(@NotNull JSONArray r2) {
            Intrinsics.checkNotNullParameter(r2, "features");
            return new InstrumentData(r2, null);
        }

        @JvmStatic
        @NotNull
        public static final InstrumentData d(@NotNull File r2) {
            Intrinsics.checkNotNullParameter(r2, "file");
            return new InstrumentData(r2, null);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Type a(b r0, String r1) {
            return r0.b(r1);
        }

        private final Type b(String r5) {
            if (kotlin.text.h.P(r5, "crash_log_", false, 2, null) == false) goto L7;
            return Type.CrashReport;
        L7:
            if (kotlin.text.h.P(r5, "shield_log_", false, 2, null) == false) goto L11;
            return Type.CrashShield;
        L11:
            if (kotlin.text.h.P(r5, "thread_check_log_", false, 2, null) == false) goto L15;
            return Type.ThreadCheck;
        L15:
            if (kotlin.text.h.P(r5, "analysis_log_", false, 2, null) == false) goto L19;
            return Type.Analysis;
        L19:
            if (kotlin.text.h.P(r5, "anr_log_", false, 2, null) == false) goto L23;
            return Type.AnrReport;
        L23:
            return Type.Unknown;
        }
    }

    @Metadata
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Type.values().length];
            r0[Type.Analysis.ordinal()] = 1;
            r0[Type.AnrReport.ordinal()] = 2;
            r0[Type.CrashReport.ordinal()] = 3;
            r0[Type.CrashShield.ordinal()] = 4;
            r0[Type.ThreadCheck.ordinal()] = 5;
            a = r0;
        }
    }

    static {
        h = new b(null);
    }

    private InstrumentData(File r4) {
        String r5 = r4.getName();
        Intrinsics.checkNotNullExpressionValue(r5, "file.name");
        this.a = r5;
        this.b = b.a(h, r5);
        j r6 = j.a;
        JSONObject r7 = j.r(this.a, true);
        if (r7 == null) goto L6;
        this.g = Long.valueOf(r7.optLong("timestamp", 0));
        this.d = r7.optString("app_version", null);
        this.e = r7.optString("reason", null);
        this.f = r7.optString("callstack", null);
        this.c = r7.optJSONArray("feature_names");
        return;
    }

    public /* synthetic */ InstrumentData(File r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    private InstrumentData(String r3, String r4) {
        this.b = Type.AnrReport;
        this.d = z0.w();
        this.e = r3;
        this.f = r4;
        this.g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer r5 = new StringBuffer();
        r5.append("anr_log_");
        r5.append(String.valueOf(this.g));
        r5.append(".json");
        String r6 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "StringBuffer()\n            .append(InstrumentUtility.ANR_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        this.a = r6;
    }

    public /* synthetic */ InstrumentData(String r1, String r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    private InstrumentData(Throwable r5, Type r6) {
        this.b = r6;
        this.d = z0.w();
        this.e = j.e(r5);
        this.f = j.h(r5);
        this.g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        StringBuffer r7 = new StringBuffer();
        r7.append(r6.getLogPrefix());
        r7.append(String.valueOf(this.g));
        r7.append(".json");
        String r8 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "StringBuffer().append(t.logPrefix).append(timestamp.toString()).append(\".json\").toString()");
        this.a = r8;
    }

    public /* synthetic */ InstrumentData(Throwable r1, Type r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    private InstrumentData(JSONArray r5) {
        this.b = Type.Analysis;
        this.g = Long.valueOf(System.currentTimeMillis() / ((long) 1000));
        this.c = r5;
        StringBuffer r6 = new StringBuffer();
        r6.append("analysis_log_");
        r6.append(String.valueOf(this.g));
        r6.append(".json");
        String r7 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "StringBuffer()\n            .append(InstrumentUtility.ANALYSIS_REPORT_PREFIX)\n            .append(timestamp.toString())\n            .append(\".json\")\n            .toString()");
        this.a = r7;
    }

    public /* synthetic */ InstrumentData(JSONArray r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    private final JSONObject c() {
        JSONObject r0 = new JSONObject();
        JSONArray r1 = this.c;     // Catch: JSONException -> L10
        if (r1 == null) goto L6;
        r0.put("feature_names", r1);     // Catch: JSONException -> L10
    L6:
        Long r2 = this.g;     // Catch: JSONException -> L10
        if (r2 == null) goto L9;
        r0.put("timestamp", r2);     // Catch: JSONException -> L10
    L9:
        return r0;
    L10:
        return null;
    }

    private final JSONObject d() {
        JSONObject r0 = new JSONObject();
        r0.put("device_os_version", Build.VERSION.RELEASE);     // Catch: JSONException -> L19
        r0.put("device_model", Build.MODEL);     // Catch: JSONException -> L19
        String r1 = this.d;     // Catch: JSONException -> L19
        if (r1 == null) goto L6;
        r0.put("app_version", r1);     // Catch: JSONException -> L19
    L6:
        Long r2 = this.g;     // Catch: JSONException -> L19
        if (r2 == null) goto L9;
        r0.put("timestamp", r2);     // Catch: JSONException -> L19
    L9:
        String r3 = this.e;     // Catch: JSONException -> L19
        if (r3 == null) goto L12;
        r0.put("reason", r3);     // Catch: JSONException -> L19
    L12:
        String r4 = this.f;     // Catch: JSONException -> L19
        if (r4 == null) goto L15;
        r0.put("callstack", r4);     // Catch: JSONException -> L19
    L15:
        Type r5 = this.b;     // Catch: JSONException -> L19
        if (r5 == null) goto L18;
        r0.put("type", r5);     // Catch: JSONException -> L19
    L18:
        return r0;
    L19:
        return null;
    }

    private final JSONObject e() {
        Type r0 = this.b;
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 == 1) goto L19;
        if (r1 == 2) goto L21;
        if (r1 == 3) goto L21;
        if (r1 == 4) goto L21;
        if (r1 == 5) goto L21;
        return null;
    L21:
        return d();
    L19:
        return c();
    L5:
        r1 = c.a[r0.ordinal()];
        goto L7
    }

    public final void a() {
        j r0 = j.a;
        j.d(this.a);
    }

    public final int b(@NotNull InstrumentData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Long r0 = this.g;
        if (r0 != null) goto L6;
        return -1;
    L6:
        long r1 = r0.longValue();
        Long r6 = r5.g;
        if (r6 != null) goto L11;
        return 1;
    L11:
        return Intrinsics.i(r6.longValue(), r1);
    }

    public final boolean f() {
        Type r0 = this.b;
        if (r0 != null) goto L5;
        int r1 = -1;
    L7:
        if (r1 == 1) goto L30;
        if (r1 == 2) goto L23;
        if (r1 == 3) goto L18;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L18;
        return false;
    L18:
        if (this.f != null) goto L20;
        return false;
    L20:
        if (this.g == null) goto L36;
    L33:
        return true;
    L36:
        return false;
    L23:
        if (this.f != null) goto L25;
        return false;
    L25:
        if (this.e != null) goto L27;
        return false;
    L27:
        if (this.g != null) goto L33;
        return false;
    L30:
        if (this.c != null) goto L32;
        return false;
    L32:
        if (this.g != null) goto L33;
        return false;
    L5:
        r1 = c.a[r0.ordinal()];
        goto L7
    }

    public final void g() {
        if (f() == true) goto L5;
        return;
    L5:
        j r0 = j.a;
        j.t(this.a, toString());
    }

    @NotNull
    public String toString() {
        JSONObject r0 = e();
        if (r0 != null) goto L7;
        String r1 = new JSONObject().toString();
        String r2 = "JSONObject().toString()";
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, r2);
        return r1;
    L7:
        r1 = r0.toString();
        r2 = "params.toString()";
        goto L5
    }
}
