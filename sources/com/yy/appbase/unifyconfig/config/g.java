package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final String a;
    private h b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final j a(int r5) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
            Object r2 = null;
            if ((r0 instanceof g) == false) goto L25;
            h r1 = g.a((g) r0);
            if (r1 != null) goto L7;
            Intrinsics.x("adConfigData");
            r1 = null;
        L7:
            List<j> r3 = r1.f();
            if (r3 == null) goto L26;
            Iterator<T> r4 = r3.iterator();
        L11:
            if (r4.hasNext() == false) goto L19;
            Object r6 = r4.next();
            if (((j) r6).b() != r5) goto L15;
            boolean r7 = true;
        L16:
            if (r7 == false) goto L11;
            r2 = r6;
            goto L19
        L15:
            r7 = false;
        L19:
            return (j) r2;
        L26:
            return null;
        L25:
            return null;
        }

        @Nullable
        public final List<Integer> b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
            h r2 = null;
            if ((r0 instanceof g) == false) goto L10;
            h r1 = g.a((g) r0);
            if (r1 != null) goto L7;
            Intrinsics.x("adConfigData");
        L9:
            return r2.a();
        L7:
            r2 = r1;
            goto L9
        L10:
            return null;
        }

        public final int c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
            if ((r0 instanceof g) == false) goto L8;
            h r1 = g.a((g) r0);
            if (r1 != null) goto L10;
            Intrinsics.x("adConfigData");
            r1 = null;
        L10:
            return r1.b();
        L8:
            return 2;
        }

        @Nullable
        public final LcAdConfig d(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
            if ((r0 instanceof g) == false) goto L18;
            h r1 = g.a((g) r0);
            if (r1 != null) goto L7;
            Intrinsics.x("adConfigData");
            r1 = null;
        L7:
            LcAdConfig r2 = r1.c();
            if (r2 == null) goto L19;
            List<String> r3 = r2.getGids();
            boolean r4 = true;
            if (r3 != null) goto L12;
        L14:
            r4 = false;
        L15:
            if (r4 == true) goto L17;
            return null;
        L17:
            return r2;
        L12:
            if (r3.contains(r6) != true) goto L14;
        L19:
            return null;
        L18:
            return null;
        }

        public final boolean e() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AD_CONFIG);
            if ((r0 instanceof g) == false) goto L9;
            h r1 = g.a((g) r0);
            if (r1 != null) goto L8;
            Intrinsics.x("adConfigData");
            r1 = null;
        L8:
            return r1.g();
        L9:
            return true;
        }
    }

    static {
        c = new a(null);
    }

    public g() {
        this.a = "AdConfigData";
    }

    public static final /* synthetic */ h a(g r0) {
        return r0.b;
    }

    @Nullable
    public final h b() {
        h r0 = this.b;
        if (r0 == null) goto L7;
        if (r0 != null) goto L8;
        Intrinsics.x("adConfigData");
        goto L7
    L8:
        return r0;
    L7:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.AD_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(this.a, "configs %s", new Object[]{r5});
        Object r6 = com.yy.base.utils.json.a.j(r5, h.class);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs, AdConfigData::class.java)");     // Catch: Exception -> L5
        this.b = (h) r6;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
