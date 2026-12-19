package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.metric.StatReporter;
import com.yy.hiidostatis.api.StatisContent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class StatisticsSampleConfig extends a {

    @NotNull
    private final String a;

    @NotNull
    private SampleSourceData b;

    @NotNull
    private final kotlin.j c;

    private static final class SampleSourceData {

        @SerializedName("default_act_percent")
        private final int a;

        @SerializedName("default_metric_percent")
        private final int b;

        @SerializedName("act_strategy")
        @NotNull
        private final List<a> c;

        @SerializedName("metric_strategy")
        @NotNull
        private final List<a> d;

        @SerializedName("enable_in_gray")
        private final boolean e;

        @SourceDebugExtension
        public static final class SampleComplex {

            @SerializedName("key")
            @Nullable
            private final String a;

            @SerializedName("and_strategy")
            @Nullable
            private final String b;

            @SerializedName("or_strategy")
            @Nullable
            private final String c;

            @NotNull
            private final kotlin.j d;

            @NotNull
            private final kotlin.j e;

            @NotNull
            private final kotlin.j f;

            @NotNull
            private final kotlin.j g;

            public SampleComplex() {
                this.d = kotlin.k.b(new StatisticsSampleConfig$SampleSourceData$SampleComplex$andEqualMap$2(this));
                this.e = kotlin.k.b(new StatisticsSampleConfig$SampleSourceData$SampleComplex$andContainMap$2(this));
                this.f = kotlin.k.b(new StatisticsSampleConfig$SampleSourceData$SampleComplex$orEqualMap$2(this));
                this.g = kotlin.k.b(new StatisticsSampleConfig$SampleSourceData$SampleComplex$orContainMap$2(this));
            }

            public static final /* synthetic */ Map a(SampleComplex r0, String r1, String r2) {
                return r0.b(r1, r2);
            }

            private final Map<String, String> b(String r11, String r12) {
                if (r11 != null) goto L28;
            L10:
                boolean r2 = true;
            L11:
                if (r2 == true) goto L27;
                LinkedHashMap r3 = new LinkedHashMap();     // Catch: Exception -> L8
                Iterator r13 = kotlin.text.h.J0(r11, new String[]{","}, false, 0, 6, null).iterator();     // Catch: Exception -> L8
            L13:
                if (r13.hasNext() == false) goto L24;
                String r4 = (String) r13.next();     // Catch: Exception -> L8
                if (r4.length() <= 0) goto L18;
                boolean r5 = true;
            L19:
                if (r5 == false) goto L13;
                List r6 = kotlin.text.h.J0(r4, new String[]{r12}, false, 0, 6, null);     // Catch: Exception -> L8
                if (r6.size() != 2) goto L13;
                r3.put(r6.get(0), r6.get(1));     // Catch: Exception -> L8
                goto L13
            L18:
                r5 = false;
                goto L19
            L24:
                return r3;
            L8:
                e = move-exception;
                e.printStackTrace();
            L27:
                return kotlin.collections.j0.h();
            L28:
                if (r11.length() == 0) goto L10;
                r2 = false;
                goto L11
            }

            @NotNull
            public final Map<String, String> c() {
                return (Map) this.e.getValue();
            }

            @NotNull
            public final Map<String, String> d() {
                return (Map) this.d.getValue();
            }

            @Nullable
            public final String e() {
                return this.b;
            }

            @Nullable
            public final String f() {
                return this.a;
            }

            @NotNull
            public final Map<String, String> g() {
                return (Map) this.g.getValue();
            }

            @NotNull
            public final Map<String, String> h() {
                return (Map) this.f.getValue();
            }

            @Nullable
            public final String i() {
                return this.c;
            }
        }

        public static final class a {

            @SerializedName("percent")
            private final int a;

            @SerializedName("simple")
            @NotNull
            private final List<String> b;

            @SerializedName("complex")
            @NotNull
            private final List<SampleComplex> c;

            public a() {
                this.a = 4;
                this.b = kotlin.collections.r.m();
                this.c = kotlin.collections.r.m();
            }

            @NotNull
            public final List<SampleComplex> a() {
                return this.c;
            }

            public final int b() {
                return this.a;
            }

            @NotNull
            public final List<String> c() {
                return this.b;
            }
        }

        public SampleSourceData() {
            this.a = 100;
            this.b = 4;
            this.c = kotlin.collections.r.m();
            this.d = kotlin.collections.r.m();
            this.e = true;
        }

        @NotNull
        public final List<a> a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.b;
        }

        public final boolean d() {
            return this.e;
        }

        @NotNull
        public final List<a> e() {
            return this.d;
        }
    }

    public StatisticsSampleConfig() {
        this.a = "StatisticsSampleConfig";
        this.b = new SampleSourceData();
        this.c = kotlin.k.b(StatisticsSampleConfig$mPercent$2.INSTANCE);
    }

    private final int a() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final boolean b(Object r6, String r7, String r8) {
        if ((r6 instanceof StatisContent) == false) goto L12;
        String r9 = ((StatisContent) r6).b(r7);
        if (r9 != null) goto L7;
    L9:
        return false;
    L7:
        if (kotlin.text.h.U(r9, r8, false, 2, null) != true) goto L9;
        return true;
    L12:
        if ((r6 instanceof Map) == false) goto L24;
        Object r10 = ((Map) r6).get(r7);
        if ((r10 instanceof String) == true) goto L26;
        if (r10 == null) goto L22;
        String r11 = r10.toString();
        if (r11 == null) goto L22;
        if (kotlin.text.h.U(r11, r8, false, 2, null) != true) goto L22;
        return true;
    L22:
        return false;
    L26:
        return kotlin.text.h.U((CharSequence) r10, r8, false, 2, null);
    L24:
        return false;
    }

    private final boolean c(Object r2, String r3, String r4) {
        if ((r2 instanceof StatisContent) == false) goto L8;
        Object r5 = ((StatisContent) r2).b(r3);
    L6:
        return Intrinsics.c(r5, r4);
    L8:
        if ((r2 instanceof Map) == false) goto L10;
        r5 = ((Map) r2).get(r3);
        goto L6
    L10:
        return false;
    }

    private final boolean d(int r4) {
        if (r4 > 0) goto L6;
    L4:
        return false;
    L6:
        if (this.b.d() == false) goto L11;
        if (com.yy.base.env.l.E() == false) goto L11;
        return true;
    L11:
        if (a() >= r4) goto L4;
        return true;
    }

    private final Boolean e(String r10, Object r11, List<SampleSourceData.a> r12) {
        if ((!r12.isEmpty()) == false) goto L75;
        Iterator<SampleSourceData.a> r0 = r12.iterator();
    L5:
        boolean r5 = false;
        if (r0.hasNext() == false) goto L59;
        SampleSourceData.a r3 = r0.next();
        if ((!r3.a().isEmpty()) == false) goto L5;
        Iterator<SampleSourceData.SampleComplex> r6 = r3.a().iterator();
    L11:
        if (r6.hasNext() == false) goto L5;
        SampleSourceData.SampleComplex r7 = r6.next();
        if (r7.f() == null) goto L11;
        if (r10 != null) goto L16;
    L18:
        boolean r8 = false;
    L19:
        if (r8 == false) goto L11;
        if ((!r7.d().isEmpty()) == false) goto L29;
        Iterator<Map.Entry<String, String>> r4 = r7.d().entrySet().iterator();
    L24:
        if (r4.hasNext() == false) goto L29;
        Map.Entry<String, String> r9 = r4.next();
        if (c(r11, r9.getKey(), r9.getValue()) == true) goto L24;
    L29:
        if ((!r7.c().isEmpty()) == false) goto L37;
        Iterator<Map.Entry<String, String>> r13 = r7.c().entrySet().iterator();
    L32:
        if (r13.hasNext() == false) goto L37;
        Map.Entry<String, String> r14 = r13.next();
        if (b(r11, r14.getKey(), r14.getValue()) == true) goto L32;
    L37:
        if ((!r7.h().isEmpty()) == false) goto L45;
        Iterator<Map.Entry<String, String>> r15 = r7.h().entrySet().iterator();
    L40:
        if (r15.hasNext() == false) goto L44;
        Map.Entry<String, String> r16 = r15.next();
        if (c(r11, r16.getKey(), r16.getValue()) == false) goto L40;
    L44:
        boolean r17 = false;
    L47:
        if ((!r7.g().isEmpty()) == false) goto L54;
        Iterator<Map.Entry<String, String>> r18 = r7.g().entrySet().iterator();
    L50:
        if (r18.hasNext() == false) goto L55;
        Map.Entry<String, String> r19 = r18.next();
        if (b(r11, r19.getKey(), r19.getValue()) == false) goto L50;
        r5 = true;
    L55:
        if (r5 == false) goto L5;
        int r110 = r3.b();
    L58:
        return Boolean.valueOf(d(r110));
    L54:
        r5 = r17;
    L45:
        r17 = true;
        goto L47
    L16:
        if (kotlin.text.h.P(r10, r7.f(), false, 2, null) != true) goto L18;
        r8 = true;
        goto L19
    L59:
        Iterator<SampleSourceData.a> r111 = r12.iterator();
    L61:
        if (r111.hasNext() == false) goto L75;
        SampleSourceData.a r112 = r111.next();
        if ((!r112.c().isEmpty()) == false) goto L61;
        Iterator<String> r1 = r112.c().iterator();
    L66:
        if (r1.hasNext() == false) goto L61;
        String r20 = r1.next();
        if (r10 != null) goto L70;
    L72:
        boolean r21 = false;
    L73:
        if (r21 == false) goto L66;
        r110 = r112.b();
        goto L58
    L70:
        if (kotlin.text.h.P(r10, r20, false, 2, null) != true) goto L72;
        r21 = true;
    L75:
        return null;
    }

    public final boolean f(@Nullable String r2, @NotNull StatisContent r3) {
        Intrinsics.checkNotNullParameter(r3, "actContent");
        Boolean r4 = e(r2, r3, this.b.a());
        if (r4 == null) goto L6;
        return r4.booleanValue();
    L6:
        return d(this.b.b());
    }

    public final boolean g(@Nullable String r2, @Nullable Map<String, String> r3) {
        Boolean r4 = e(r2, r3, this.b.e());
        if (r4 == null) goto L6;
        return r4.booleanValue();
    L6:
        return d(this.b.c());
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.STATISTICS_SAMPLE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L23;
    L10:
        boolean r1 = true;
    L11:
        if (r1 == false) goto L15;
        com.yy.base.logger.m.l(this.a, "config string is null or empty", new Object[0]);     // Catch: Exception -> L8 Throwable -> L20
        StatReporter.o();
        return;
    L15:
        Object r5 = com.yy.base.utils.json.a.j(r4, SampleSourceData.class);     // Catch: Exception -> L8 Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r5, "parseJsonObject(configs,…leSourceData::class.java)");     // Catch: Exception -> L8 Throwable -> L20
        this.b = (SampleSourceData) r5;     // Catch: Exception -> L8 Throwable -> L20
    L18:
        StatReporter.o();
        return;
    L23:
    L8:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "parseConfig error", e, new Object[0]);     // Catch: Throwable -> L20
        goto L18
    L5:
        if (r4.length() == 0) goto L10;
        r1 = false;
    L20:
        th = move-exception;
        StatReporter.o();
        throw th;
    }
}
