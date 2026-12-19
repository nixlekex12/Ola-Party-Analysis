package com.facebook.internal;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class t {

    @NotNull
    public static final a z = null;
    private final boolean a;

    @NotNull
    private final String b;
    private final boolean c;
    private final int d;

    @NotNull
    private final EnumSet<SmartLoginOption> e;

    @NotNull
    private final Map<String, Map<String, b>> f;
    private final boolean g;

    @NotNull
    private final m h;

    @NotNull
    private final String i;

    @NotNull
    private final String j;
    private final boolean k;
    private final boolean l;

    @Nullable
    private final JSONArray m;

    @NotNull
    private final String n;
    private final boolean o;
    private final boolean p;

    @Nullable
    private final String q;

    @Nullable
    private final String r;

    @Nullable
    private final String s;

    @Nullable
    private final JSONArray t;

    @Nullable
    private final JSONArray u;

    @Nullable
    private final Map<String, Boolean> v;

    @Nullable
    private final JSONArray w;

    @Nullable
    private final JSONArray x;

    @Nullable
    private final JSONArray y;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final b a(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r5, "applicationId");
            Intrinsics.checkNotNullParameter(r6, "actionName");
            Intrinsics.checkNotNullParameter(r7, "featureName");
            boolean r1 = true;
            if (r6.length() != 0) goto L5;
            boolean r0 = true;
        L7:
            if (r0 == false) goto L9;
        L21:
            return null;
        L9:
            if (r7.length() == 0) goto L12;
            r1 = false;
        L12:
            if (r1 == true) goto L21;
            t r8 = FetchedAppSettingsManager.f(r5);
            if (r8 != null) goto L17;
            Map<String, b> r9 = null;
        L18:
            if (r9 == null) goto L21;
            return r9.get(r7);
        L17:
            r9 = r8.d().get(r6);
            goto L18
        L5:
            r0 = false;
            goto L7
        }
    }

    @Metadata
    public static final class b {

        @NotNull
        public static final a e = null;

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @Nullable
        private final Uri c;

        @Nullable
        private final int[] d;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            private final int[] b(JSONArray r9) {
                if (r9 == null) goto L18;
                int r0 = r9.length();
                int[] r1 = new int[r0];
                int r2 = 0;
                if (r0 <= 0) goto L23;
            L5:
                int r3 = r2 + 1;
                int r4 = -1;
                int r5 = r9.optInt(r2, -1);
                if (r5 != (-1)) goto L14;
                String r6 = r9.optString(r2);
                if (z0.e0(r6) == true) goto L14;
                Intrinsics.checkNotNullExpressionValue(r6, "versionString");     // Catch: NumberFormatException -> L11
                r4 = Integer.parseInt(r6);     // Catch: NumberFormatException -> L11
            L13:
                r5 = r4;
            L11:
                e = move-exception;
                z0.k0("FacebookSDK", e);
            L14:
                r1[r2] = r5;
                if (r3 >= r0) goto L24;
                r2 = r3;
                goto L5
            L24:
                return r1;
            L23:
                return r1;
            L18:
                return null;
            }

            @Nullable
            public final b a(@NotNull JSONObject r15) {
                Intrinsics.checkNotNullParameter(r15, "dialogConfigJSON");
                String r1 = r15.optString("name");
                Uri r7 = null;
                if (z0.e0(r1) == false) goto L5;
                return null;
            L5:
                Intrinsics.checkNotNullExpressionValue(r1, "dialogNameWithFeature");
                List r0 = kotlin.text.h.J0(r1, new String[]{HiAnalyticsConstant.REPORT_VAL_SEPARATOR}, false, 0, 6, null);
                if (r0.size() == 2) goto L8;
                return null;
            L8:
                String r9 = (String) kotlin.collections.r.h0(r0);
                String r10 = (String) kotlin.collections.r.t0(r0);
                if (z0.e0(r9) == false) goto L11;
            L18:
                return null;
            L11:
                if (z0.e0(r10) == true) goto L18;
                String r2 = r15.optString(RemoteMessageConst.Notification.URL);
                if (z0.e0(r2) == true) goto L17;
                r7 = Uri.parse(r2);
            L17:
                return new b(r9, r10, r7, b(r15.optJSONArray("versions")), null);
            }
        }

        static {
            e = new a(null);
        }

        private b(String r1, String r2, Uri r3, int[] r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public /* synthetic */ b(String r1, String r2, Uri r3, int[] r4, DefaultConstructorMarker r5) {
            this(r1, r2, r3, r4);
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @Nullable
        public final int[] c() {
            return this.d;
        }
    }

    static {
        z = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(boolean r10, @NotNull String r11, boolean r12, int r13, @NotNull EnumSet<SmartLoginOption> r14, @NotNull Map<String, ? extends Map<String, b>> r15, boolean r16, @NotNull m r17, @NotNull String r18, @NotNull String r19, boolean r20, boolean r21, @Nullable JSONArray r22, @NotNull String r23, boolean r24, boolean r25, @Nullable String r26, @Nullable String r27, @Nullable String r28, @Nullable JSONArray r29, @Nullable JSONArray r30, @Nullable Map<String, Boolean> r31, @Nullable JSONArray r32, @Nullable JSONArray r33, @Nullable JSONArray r34) {
        Intrinsics.checkNotNullParameter(r11, "nuxContent");
        Intrinsics.checkNotNullParameter(r14, "smartLoginOptions");
        Intrinsics.checkNotNullParameter(r15, "dialogConfigurations");
        Intrinsics.checkNotNullParameter(r17, "errorClassification");
        Intrinsics.checkNotNullParameter(r18, "smartLoginBookmarkIconURL");
        Intrinsics.checkNotNullParameter(r19, "smartLoginMenuIconURL");
        Intrinsics.checkNotNullParameter(r23, "sdkUpdateMessage");
        this.a = r10;
        this.b = r11;
        this.c = r12;
        this.d = r13;
        this.e = r14;
        this.f = r15;
        this.g = r16;
        this.h = r17;
        this.i = r18;
        this.j = r19;
        this.k = r20;
        this.l = r21;
        this.m = r22;
        this.n = r23;
        this.o = r24;
        this.p = r25;
        this.q = r26;
        this.r = r27;
        this.s = r28;
        this.t = r29;
        this.u = r30;
        this.v = r31;
        this.w = r32;
        this.x = r33;
        this.y = r34;
    }

    public final boolean a() {
        return this.g;
    }

    @Nullable
    public final JSONArray b() {
        return this.w;
    }

    public final boolean c() {
        return this.l;
    }

    @NotNull
    public final Map<String, Map<String, b>> d() {
        return this.f;
    }

    @NotNull
    public final m e() {
        return this.h;
    }

    @Nullable
    public final JSONArray f() {
        return this.m;
    }

    public final boolean g() {
        return this.k;
    }

    @Nullable
    public final JSONArray h() {
        return this.u;
    }

    @NotNull
    public final String i() {
        return this.b;
    }

    public final boolean j() {
        return this.c;
    }

    @Nullable
    public final JSONArray k() {
        return this.t;
    }

    @Nullable
    public final String l() {
        return this.q;
    }

    @Nullable
    public final JSONArray m() {
        return this.x;
    }

    @Nullable
    public final String n() {
        return this.s;
    }

    @NotNull
    public final String o() {
        return this.n;
    }

    @Nullable
    public final JSONArray p() {
        return this.y;
    }

    public final int q() {
        return this.d;
    }

    @NotNull
    public final EnumSet<SmartLoginOption> r() {
        return this.e;
    }

    @Nullable
    public final String s() {
        return this.r;
    }

    public final boolean t() {
        return this.a;
    }
}
