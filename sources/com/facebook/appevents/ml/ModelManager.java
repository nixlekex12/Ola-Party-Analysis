package com.facebook.appevents.ml;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.facebook.GraphRequest;
import com.facebook.appevents.internal.j;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.z0;
import com.facebook.w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.g0;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class ModelManager {

    @NotNull
    public static final ModelManager a = null;

    @NotNull
    private static final Map<String, a> b = null;

    @NotNull
    private static final List<String> c = null;

    @NotNull
    private static final List<String> d = null;

    @Metadata
    public static final enum Task extends Enum<Task> {
        private static final /* synthetic */ Task[] $VALUES = null;
        public static final Task MTML_APP_EVENT_PREDICTION = null;
        public static final Task MTML_INTEGRITY_DETECT = null;

        @Metadata
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Task.values().length];
                r0[Task.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                r0[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                a = r0;
            }
        }

        private static final /* synthetic */ Task[] $values() {
            return new Task[]{MTML_INTEGRITY_DETECT, MTML_APP_EVENT_PREDICTION};
        }

        static {
            MTML_INTEGRITY_DETECT = new Task("MTML_INTEGRITY_DETECT", 0);
            MTML_APP_EVENT_PREDICTION = new Task("MTML_APP_EVENT_PREDICTION", 1);
            $VALUES = $values();
        }

        private Task(String r1, int r2) {
            super(r1, r2);
        }

        public static Task valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Task) Enum.valueOf(Task.class, r1);
        }

        public static Task[] values() {
            Task[] r0 = $VALUES;
            return (Task[]) Arrays.copyOf(r0, r0.length);
        }

        @NotNull
        public final String toKey() {
            int r0 = a.a[ordinal()];
            if (r0 != 1) goto L5;
            return "integrity_detect";
        L5:
            if (r0 != 2) goto L8;
            return "app_event_pred";
        L8:
            throw new NoWhenBranchMatchedException();
        }

        @NotNull
        public final String toUseCase() {
            int r0 = a.a[ordinal()];
            if (r0 != 1) goto L5;
            return "MTML_INTEGRITY_DETECT";
        L5:
            if (r0 != 2) goto L8;
            return "MTML_APP_EVENT_PRED";
        L8:
            throw new NoWhenBranchMatchedException();
        }
    }

    @Metadata
    public static final class a {

        @NotNull
        public static final C0320a i = null;

        @NotNull
        private String a;

        @NotNull
        private String b;

        @Nullable
        private String c;
        private int d;

        @Nullable
        private float[] e;

        @Nullable
        private File f;

        @Nullable
        private com.facebook.appevents.ml.b g;

        @Nullable
        private Runnable h;

        /* JADX INFO: renamed from: com.facebook.appevents.ml.ModelManager$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0320a {
            private C0320a() {
            }

            public /* synthetic */ C0320a(DefaultConstructorMarker r1) {
                this();
            }

            public static /* synthetic */ void a(List r0, File r1) {
                g(r0, r1);
            }

            public static /* synthetic */ void b(a r0, com.facebook.appevents.ml.b r1, File r2) {
                h(r0, r1, r2);
            }

            private final void d(String r10, int r11) {
                File r0 = i.a();
                if (r0 != null) goto L5;
                return;
            L5:
                File[] r1 = r0.listFiles();
                if (r1 != null) goto L8;
                return;
            L8:
                if (r1.length != 0) goto L10;
                boolean r2 = true;
            L11:
                if (r2 == true) goto L28;
                String r12 = r10 + '_' + r11;
                int r3 = r1.length;
                int r4 = 0;
            L14:
                if (r4 >= r3) goto L29;
                File r5 = r1[r4];
                r4 = r4 + 1;
                String r6 = r5.getName();
                Intrinsics.checkNotNullExpressionValue(r6, "name");
                if (kotlin.text.h.P(r6, r10, false, 2, null) == false) goto L14;
                if (kotlin.text.h.P(r6, r12, false, 2, null) == true) goto L14;
                r5.delete();
                goto L14
            L29:
                return;
            L28:
                return;
            L10:
                r2 = false;
                goto L11
            }

            private final void e(String r3, String r4, j.a r5) {
                File r0 = new File(i.a(), r4);
                if (r3 != null) goto L5;
            L9:
                r5.a(r0);
                return;
            L5:
                if (r0.exists() == true) goto L9;
                new j(r3, r0, r5).execute(new String[0]);
            }

            private static final void g(List r5, File r6) {
                Intrinsics.checkNotNullParameter(r5, "$slaves");
                Intrinsics.checkNotNullParameter(r6, "file");
                final com.facebook.appevents.ml.b r7 = com.facebook.appevents.ml.b.m.a(r6);
                if (r7 == null) goto L8;
                Iterator r8 = r5.iterator();
            L6:
                if (r8.hasNext() == false) goto L10;
                final a r0 = (a) r8.next();
                a.i.e(r0.e(), r0.g() + '_' + r0.h() + "_rule", new g(r0, r7));
                goto L6
            L10:
                return;
            }

            private static final void h(a r1, com.facebook.appevents.ml.b r2, File r3) {
                Intrinsics.checkNotNullParameter(r1, "$slave");
                Intrinsics.checkNotNullParameter(r3, "file");
                r1.i(r2);
                r1.k(r3);
                Runnable r4 = a.a(r1);
                if (r4 == null) goto L7;
                r4.run();
                return;
            }

            @Nullable
            public final a c(@Nullable JSONObject r9) {
                if (r9 == null) goto L11;
                String r3 = r9.getString("use_case");     // Catch: Exception -> L8
                String r4 = r9.getString("asset_uri");     // Catch: Exception -> L8
                String r5 = r9.optString("rules_uri", null);     // Catch: Exception -> L8
                int r6 = r9.getInt("version_id");     // Catch: Exception -> L8
                float[] r7 = ModelManager.d(ModelManager.a, r9.getJSONArray("thresholds"));     // Catch: Exception -> L8
                Intrinsics.checkNotNullExpressionValue(r3, "useCase");     // Catch: Exception -> L8
                Intrinsics.checkNotNullExpressionValue(r4, "assetUri");     // Catch: Exception -> L8
                return new a(r3, r4, r5, r6, r7);
            L12:
                return null;
            L11:
                return null;
            }

            public final void f(@NotNull a r3, @NotNull final List<a> r4) {
                Intrinsics.checkNotNullParameter(r3, "master");
                Intrinsics.checkNotNullParameter(r4, "slaves");
                d(r3.g(), r3.h());
                e(r3.b(), r3.g() + '_' + r3.h(), new f(r4));
            }
        }

        static {
            i = new C0320a(null);
        }

        public a(@NotNull String r2, @NotNull String r3, @Nullable String r4, int r5, @Nullable float[] r6) {
            Intrinsics.checkNotNullParameter(r2, "useCase");
            Intrinsics.checkNotNullParameter(r3, "assetUri");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public static final /* synthetic */ Runnable a(a r0) {
            return r0.h;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @Nullable
        public final com.facebook.appevents.ml.b c() {
            return this.g;
        }

        @Nullable
        public final File d() {
            return this.f;
        }

        @Nullable
        public final String e() {
            return this.c;
        }

        @Nullable
        public final float[] f() {
            return this.e;
        }

        @NotNull
        public final String g() {
            return this.a;
        }

        public final int h() {
            return this.d;
        }

        public final void i(@Nullable com.facebook.appevents.ml.b r1) {
            this.g = r1;
        }

        @NotNull
        public final a j(@Nullable Runnable r1) {
            this.h = r1;
            return this;
        }

        public final void k(@Nullable File r1) {
            this.f = r1;
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Task.values().length];
            r0[Task.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            r0[Task.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            a = r0;
        }
    }

    static {
        a = new ModelManager();
        b = new ConcurrentHashMap();
        c = r.p(new String[]{"other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout"});
        d = r.p(new String[]{"none", "address", "health"});
    }

    private ModelManager() {
    }

    public static /* synthetic */ void a() {
        i();
    }

    public static /* synthetic */ void b() {
        j();
    }

    public static /* synthetic */ void c() {
        g();
    }

    public static final /* synthetic */ float[] d(ModelManager r3, JSONArray r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(ModelManager.class) == false) goto L10;
        return null;
    L10:
        return r3.o(r4);
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ModelManager.class);
        return null;
    }

    private final void e(JSONObject r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L20;
        return;
    L20:
        Iterator<String> r0 = r5.keys();     // Catch: Throwable -> L14
    L18:
        if (r0.hasNext() == false) goto L27;
        String r1 = r0.next();     // Catch: JSONException -> L17 Throwable -> L14
        a r2 = a.i.c(r5.getJSONObject(r1));     // Catch: JSONException -> L17 Throwable -> L14
        if (r2 == null) goto L18;
        b.put(r2.g(), r2);     // Catch: JSONException -> L17 Throwable -> L14
        goto L13
    L27:
        return;
    L13:
        return;
    L14:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    @JvmStatic
    public static final void f() {
        if (com.facebook.internal.instrument.crashshield.a.d(ModelManager.class) == false) goto L10;
        return;
    L10:
        z0 r1 = z0.a;     // Catch: Throwable -> L7
        z0.E0(new c());     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ModelManager.class);
    }

    private static final void g() {
        if (com.facebook.internal.instrument.crashshield.a.d(ModelManager.class) == false) goto L30;
        return;
    L30:
        boolean r5 = false;
        SharedPreferences r3 = w.l().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);     // Catch: Throwable -> L26 Exception -> L29
        String r4 = r3.getString("models", null);     // Catch: Throwable -> L26 Exception -> L29
        if (r4 != null) goto L8;
    L13:
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L26 Exception -> L29
    L14:
        long r7 = r3.getLong("model_request_timestamp", 0);     // Catch: Throwable -> L26 Exception -> L29
        FeatureManager r8 = FeatureManager.a;     // Catch: Throwable -> L26 Exception -> L29
        if (FeatureManager.g(FeatureManager.Feature.ModelRequest) == true) goto L17;
    L20:
        r6 = a.k();     // Catch: Throwable -> L26 Exception -> L29
        if (r6 != null) goto L23;
        return;
    L23:
        r3.edit().putString("models", r6.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();     // Catch: Throwable -> L26 Exception -> L29
    L24:
        ModelManager r0 = a;     // Catch: Throwable -> L26 Exception -> L29
        r0.e(r6);     // Catch: Throwable -> L26 Exception -> L29
        r0.h();     // Catch: Throwable -> L26 Exception -> L29
        goto L33
    L32:
        return;
    L17:
        if (r6.length() == 0) goto L20;
        if (a.n(r7) == true) goto L24;
    L8:
        if (r4.length() != 0) goto L10;
        r5 = true;
    L10:
        if (r5 == true) goto L13;
        r6 = new JSONObject(r4);     // Catch: Throwable -> L26 Exception -> L29
    L26:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ModelManager.class);
        return;
    }

    private final void h() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L30;
        return;
    L30:
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L27
        Iterator<Map.Entry<String, a>> r3 = b.entrySet().iterator();     // Catch: Throwable -> L27
        String r6 = null;
        int r8 = 0;
    L7:
        if (r3.hasNext() == false) goto L21;
        Map.Entry<String, a> r1 = r3.next();     // Catch: Throwable -> L27
        String r2 = r1.getKey();     // Catch: Throwable -> L27
        a r4 = r1.getValue();     // Catch: Throwable -> L27
        if (Intrinsics.c(r2, Task.MTML_APP_EVENT_PREDICTION.toUseCase()) == false) goto L17;
        String r5 = r4.b();     // Catch: Throwable -> L27
        int r7 = Math.max(r8, r4.h());     // Catch: Throwable -> L27
        FeatureManager r9 = FeatureManager.a;     // Catch: Throwable -> L27
        if (FeatureManager.g(FeatureManager.Feature.SuggestedEvents) == true) goto L13;
    L15:
        r6 = r5;
        r8 = r7;
        goto L17
    L13:
        if (m() == false) goto L15;
        r0.add(r4.j(new d()));     // Catch: Throwable -> L27
    L17:
        if (Intrinsics.c(r2, Task.MTML_INTEGRITY_DETECT.toUseCase()) == false) goto L7;
        r6 = r4.b();     // Catch: Throwable -> L27
        r8 = Math.max(r8, r4.h());     // Catch: Throwable -> L27
        FeatureManager r10 = FeatureManager.a;     // Catch: Throwable -> L27
        if (FeatureManager.g(FeatureManager.Feature.IntelligentIntegrity) == false) goto L7;
        r0.add(r4.j(new e()));     // Catch: Throwable -> L27
        goto L7
    L21:
        if (r6 == null) goto L39;
        if (r8 > 0) goto L24;
        return;
    L24:
        if (r0.isEmpty() == true) goto L41;
        a.i.f(new a("MTML", r6, null, r8, null), r0);     // Catch: Throwable -> L27
        return;
    L41:
        return;
    L39:
        return;
    L27:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void i() {
        if (com.facebook.internal.instrument.crashshield.a.d(ModelManager.class) == false) goto L10;
        return;
    L10:
        com.facebook.appevents.suggestedevents.e.b();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ModelManager.class);
    }

    private static final void j() {
        if (com.facebook.internal.instrument.crashshield.a.d(ModelManager.class) == false) goto L10;
        return;
    L10:
        com.facebook.appevents.integrity.b.a();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ModelManager.class);
    }

    private final JSONObject k() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return null;
    L13:
        Bundle r2 = new Bundle();     // Catch: Throwable -> L10
        r2.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));     // Catch: Throwable -> L10
        GraphRequest r0 = GraphRequest.n.x(null, "app/model_asset", null);     // Catch: Throwable -> L10
        r0.J(r2);     // Catch: Throwable -> L10
        JSONObject r1 = r0.k().c();     // Catch: Throwable -> L10
        if (r1 != null) goto L8;
        return null;
    L8:
        return p(r1);
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final File l(@NotNull Task r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(ModelManager.class) == false) goto L13;
        return null;
    L13:
        Intrinsics.checkNotNullParameter(r3, "task");     // Catch: Throwable -> L10
        a r4 = b.get(r3.toUseCase());     // Catch: Throwable -> L10
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.d();
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ModelManager.class);
        return null;
    }

    private final boolean m() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L14;
        return false;
    L14:
        Locale r0 = z0.O();     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        String r1 = r0.getLanguage();     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r1, "locale.language");     // Catch: Throwable -> L11
        if (kotlin.text.h.U(r1, "en", false, 2, null) == true) goto L9;
        return false;
    L9:
        return true;
    L11:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    }

    private final boolean n(long r5) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L6;
        return false;
    L6:
        if (r5 == 0) goto L19;
        if ((System.currentTimeMillis() - r5) >= 259200000) goto L18;
        return true;
    L18:
        return false;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return false;
    L19:
        return false;
    }

    private final float[] o(JSONArray r8) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L5;
        return null;
    L5:
        if (r8 != null) goto L20;
        return null;
    L20:
        float[] r0 = new float[r8.length()];     // Catch: Throwable -> L17
        int r2 = 0;
        int r3 = r8.length();     // Catch: Throwable -> L17
        if (r3 <= 0) goto L16;
    L9:
        int r4 = r2 + 1;
        String r5 = r8.getString(r2);     // Catch: JSONException -> L12 Throwable -> L17
        Intrinsics.checkNotNullExpressionValue(r5, "jsonArray.getString(i)");     // Catch: JSONException -> L12 Throwable -> L17
        r0[r2] = Float.parseFloat(r5);     // Catch: JSONException -> L12 Throwable -> L17
    L13:
        if (r4 >= r3) goto L16;
        r2 = r4;
    L16:
        return r0;
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final JSONObject p(JSONObject r13) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L22;
        return null;
    L22:
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L17
        JSONArray r14 = r13.getJSONArray(RemoteMessageConst.DATA);     // Catch: JSONException -> L15 Throwable -> L17
        int r7 = 0;
        int r8 = r14.length();     // Catch: JSONException -> L15 Throwable -> L17
        if (r8 <= 0) goto L25;
    L8:
        int r9 = r7 + 1;     // Catch: JSONException -> L15 Throwable -> L17
        JSONObject r10 = r14.getJSONObject(r7);     // Catch: JSONException -> L15 Throwable -> L17
        JSONObject r11 = new JSONObject();     // Catch: JSONException -> L15 Throwable -> L17
        r11.put("version_id", r10.getString("version_id"));     // Catch: JSONException -> L15 Throwable -> L17
        r11.put("use_case", r10.getString("use_case"));     // Catch: JSONException -> L15 Throwable -> L17
        r11.put("thresholds", r10.getJSONArray("thresholds"));     // Catch: JSONException -> L15 Throwable -> L17
        r11.put("asset_uri", r10.getString("asset_uri"));     // Catch: JSONException -> L15 Throwable -> L17
        if (r10.has("rules_uri") == false) goto L11;
        r11.put("rules_uri", r10.getString("rules_uri"));     // Catch: JSONException -> L15 Throwable -> L17
    L11:
        r5.put(r10.getString("use_case"), r11);     // Catch: JSONException -> L15 Throwable -> L17
        if (r9 >= r8) goto L26;
        r7 = r9;
        goto L8
    L26:
        return r5;
    L25:
        return r5;
    L15:
        return new JSONObject();
    L17:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @JvmStatic
    @Nullable
    public static final String[] q(@NotNull Task r16, @NotNull float[][] r17, @NotNull String[] r18) {
        if (com.facebook.internal.instrument.crashshield.a.d(ModelManager.class) == false) goto L44;
        return null;
    L44:
        Intrinsics.checkNotNullParameter(r16, "task");     // Catch: Throwable -> L41
        Intrinsics.checkNotNullParameter(r17, "denses");     // Catch: Throwable -> L41
        Intrinsics.checkNotNullParameter(r18, "texts");     // Catch: Throwable -> L41
        a r3 = b.get(r16.toUseCase());     // Catch: Throwable -> L41
        if (r3 != null) goto L8;
        com.facebook.appevents.ml.b r6 = null;
    L9:
        if (r6 != null) goto L11;
        return null;
    L11:
        float[] r4 = r3.f();     // Catch: Throwable -> L41
        int r7 = r18.length;     // Catch: Throwable -> L41
        boolean r8 = false;
        int r9 = r17[0].length;     // Catch: Throwable -> L41
        com.facebook.appevents.ml.a r10 = new com.facebook.appevents.ml.a(new int[]{r7, r9});     // Catch: Throwable -> L41
        if (r7 <= 0) goto L18;
        int r12 = 0;
    L14:
        int r14 = r12 + 1;     // Catch: Throwable -> L41
        System.arraycopy(r17[r12], 0, r10.a(), r12 * r9, r9);     // Catch: Throwable -> L41
        if (r14 >= r7) goto L18;
        r12 = r14;
    L18:
        com.facebook.appevents.ml.a r0 = r6.b(r10, r18, r16.toKey());     // Catch: Throwable -> L41
        if (r0 == null) goto L39;
        if (r4 == null) goto L39;
        if (r0.a().length != 0) goto L24;
        boolean r1 = true;
    L25:
        if (r1 == true) goto L39;
        if (r4.length != 0) goto L29;
        r8 = true;
    L29:
        if (r8 == true) goto L39;
        int r2 = b.a[r16.ordinal()];     // Catch: Throwable -> L41
        if (r2 == 1) goto L47;
        if (r2 != 2) goto L36;
        return a.r(r0, r4);
    L36:
        throw new NoWhenBranchMatchedException();     // Catch: Throwable -> L41
    L47:
        return a.s(r0, r4);
    L24:
        r1 = false;
    L39:
        return null;
    L8:
        r6 = r3.c();     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ModelManager.class);
        return null;
    }

    private final String[] r(com.facebook.appevents.ml.a r14, float[] r15) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L28;
        return null;
    L28:
        int r2 = r14.b(0);     // Catch: Throwable -> L25
        int r3 = r14.b(1);     // Catch: Throwable -> L25
        float[] r16 = r14.a();     // Catch: Throwable -> L25
        if (r3 == r15.length) goto L9;
        return null;
    L9:
        IntRange r4 = l.o(0, r2);     // Catch: Throwable -> L25
        ArrayList r5 = new ArrayList(r.w(r4, 10));     // Catch: Throwable -> L25
        Iterator<Integer> r6 = r4.iterator();     // Catch: Throwable -> L25
    L11:
        if (r6.hasNext() == false) goto L19;
        int r7 = ((g0) r6).nextInt();     // Catch: Throwable -> L25
        String r8 = "none";
        int r9 = r15.length;     // Catch: Throwable -> L25
        int r10 = 0;
        int r11 = 0;
    L13:
        if (r10 >= r9) goto L18;
        float r12 = r15[r10];     // Catch: Throwable -> L25
        int r13 = r11 + 1;     // Catch: Throwable -> L25
        if (r16[(r7 * r3) + r11] < r12) goto L17;
        r8 = d.get(r11);     // Catch: Throwable -> L25
    L17:
        r10 = r10 + 1;     // Catch: Throwable -> L25
        r11 = r13;
        goto L13
    L18:
        r5.add(r8);     // Catch: Throwable -> L25
        goto L11
    L19:
        Object[] r17 = r5.toArray(new String[0]);     // Catch: Throwable -> L25
        if (r17 == null) goto L24;
        return (String[]) r17;
    L24:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    private final String[] s(com.facebook.appevents.ml.a r14, float[] r15) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L28;
        return null;
    L28:
        int r2 = r14.b(0);     // Catch: Throwable -> L25
        int r3 = r14.b(1);     // Catch: Throwable -> L25
        float[] r16 = r14.a();     // Catch: Throwable -> L25
        if (r3 == r15.length) goto L9;
        return null;
    L9:
        IntRange r4 = l.o(0, r2);     // Catch: Throwable -> L25
        ArrayList r5 = new ArrayList(r.w(r4, 10));     // Catch: Throwable -> L25
        Iterator<Integer> r6 = r4.iterator();     // Catch: Throwable -> L25
    L11:
        if (r6.hasNext() == false) goto L19;
        int r7 = ((g0) r6).nextInt();     // Catch: Throwable -> L25
        String r8 = "other";
        int r9 = r15.length;     // Catch: Throwable -> L25
        int r10 = 0;
        int r11 = 0;
    L13:
        if (r10 >= r9) goto L18;
        float r12 = r15[r10];     // Catch: Throwable -> L25
        int r13 = r11 + 1;     // Catch: Throwable -> L25
        if (r16[(r7 * r3) + r11] < r12) goto L17;
        r8 = c.get(r11);     // Catch: Throwable -> L25
    L17:
        r10 = r10 + 1;     // Catch: Throwable -> L25
        r11 = r13;
        goto L13
    L18:
        r5.add(r8);     // Catch: Throwable -> L25
        goto L11
    L19:
        Object[] r17 = r5.toArray(new String[0]);     // Catch: Throwable -> L25
        if (r17 == null) goto L24;
        return (String[]) r17;
    L24:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }
}
