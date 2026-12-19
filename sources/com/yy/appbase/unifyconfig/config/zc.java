package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class zc extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final String a;

    @Nullable
    private xc b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            xc r0 = d();
            if (r0 == null) goto L7;
            yc r1 = r0.a();
            if (r1 == null) goto L7;
            return (int) r1.a();
        L7:
            return 1025;
        }

        public final int b() {
            xc r0 = d();
            if (r0 == null) goto L7;
            yc r1 = r0.b();
            if (r1 == null) goto L7;
            return (int) r1.a();
        L7:
            return 1026;
        }

        public final int c() {
            xc r0 = d();
            if (r0 == null) goto L7;
            yc r1 = r0.c();
            if (r1 == null) goto L7;
            return (int) r1.a();
        L7:
            return 1017;
        }

        @Nullable
        public final xc d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.V3_LOCAL_AD_CONFIG);
            if ((r0 instanceof zc) == true) goto L7;
            return null;
        L7:
            return ((zc) r0).a();
        }

        @Nullable
        public final Set<Long> e() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.V3_LOCAL_AD_CONFIG);
            if ((r0 instanceof zc) == false) goto L29;
            String r1 = ((zc) r0).mConfigContent;
            if (r1 != null) goto L7;
        L10:
            boolean r2 = true;
        L11:
            if (r2 == false) goto L13;
            return null;
        L13:
            HashSet r3 = new HashSet();
            Map r4 = (Map) com.yy.base.utils.json.a.k(r1, Map.class);
            if (r4 == null) goto L28;
            Iterator r5 = r4.entrySet().iterator();
        L17:
            if (r5.hasNext() == false) goto L28;
            Object r6 = ((Map) ((Map.Entry) r5.next()).getValue()).get("location_id");
            if (r6 == null) goto L25;
            String r7 = r6.toString();
            if (r7 == null) goto L25;
            Double r8 = kotlin.text.h.l(r7);
            if (r8 == null) goto L25;
            Long r9 = Long.valueOf((long) r8.doubleValue());
        L26:
            if (r9 == null) goto L17;
            r3.add(r9);
        L25:
            r9 = null;
        L28:
            return r3;
        L7:
            if (r1.length() == 0) goto L10;
            r2 = false;
            goto L11
        L29:
            return null;
        }

        @Nullable
        public final Integer f() {
            xc r0 = d();
            if (r0 == null) goto L7;
            yc r1 = r0.d();
            if (r1 == null) goto L7;
            return Integer.valueOf((int) r1.a());
        L7:
            return null;
        }

        @Nullable
        public final Integer g() {
            xc r0 = d();
            if (r0 == null) goto L7;
            yc r1 = r0.e();
            if (r1 == null) goto L7;
            return Integer.valueOf((int) r1.a());
        L7:
            return null;
        }

        public final int h() {
            xc r0 = d();
            if (r0 == null) goto L7;
            yc r1 = r0.f();
            if (r1 == null) goto L7;
            return (int) r1.a();
        L7:
            return 1027;
        }

        @Nullable
        public final Integer i() {
            xc r0 = d();
            if (r0 == null) goto L7;
            yc r1 = r0.g();
            if (r1 == null) goto L7;
            return Integer.valueOf((int) r1.a());
        L7:
            return null;
        }
    }

    static {
        c = new a(null);
    }

    public zc() {
        this.a = "V3LocalAdConfig";
    }

    @Nullable
    public final xc a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.V3_LOCAL_AD_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(this.a, "configs %s", new Object[]{r5});
        this.b = (xc) com.yy.base.utils.json.a.j(r5, xc.class);     // Catch: Exception -> L5
        this.mConfigContent = r5;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
