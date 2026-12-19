package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s8 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private t8 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_3D_CONFIG);
            if ((r0 instanceof s8) == false) goto L5;
            s8 r1 = (s8) r0;
        L6:
            if (r1 == null) goto L10;
            t8 r2 = s8.a(r1);
            if (r2 == null) goto L10;
            return r2.a();
        L10:
            return false;
        L5:
            r1 = null;
            goto L6
        }

        public final boolean b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_3D_CONFIG);
            if ((r0 instanceof s8) == false) goto L5;
            s8 r1 = (s8) r0;
        L6:
            if (r1 == null) goto L10;
            t8 r2 = s8.a(r1);
            if (r2 == null) goto L10;
            return r2.b();
        L10:
            return false;
        L5:
            r1 = null;
            goto L6
        }

        public final boolean c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_3D_CONFIG);
            if ((r0 instanceof s8) == false) goto L5;
            s8 r1 = (s8) r0;
        L6:
            if (r1 == null) goto L10;
            t8 r2 = s8.a(r1);
            if (r2 == null) goto L10;
            return r2.c();
        L10:
            return false;
        L5:
            r1 = null;
            goto L6
        }

        @NotNull
        public final List<Integer[]> d() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_3D_CONFIG);
            List<Integer[]> r2 = null;
            if ((r0 instanceof s8) == false) goto L5;
            s8 r1 = (s8) r0;
        L6:
            if (r1 == null) goto L11;
            t8 r3 = s8.a(r1);
            if (r3 == null) goto L11;
            r2 = r3.d();
        L11:
            if (r2 == null) goto L22;
            if (r2.size() < 3) goto L22;
            if (r2.get(0).length <= 1) goto L22;
            if (r2.get(1).length <= 1) goto L22;
            if (r2.get(2).length <= 1) goto L22;
            return r2;
        L22:
            return kotlin.collections.r.p(new Integer[][]{new Integer[]{0, 10}, new Integer[]{11, 20}, new Integer[]{21, 30}});
        L5:
            r1 = null;
            goto L6
        }

        public final int e() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_3D_CONFIG);
            if ((r0 instanceof s8) == false) goto L5;
            s8 r1 = (s8) r0;
        L6:
            if (r1 == null) goto L10;
            t8 r2 = s8.a(r1);
            if (r2 == null) goto L10;
            return r2.e();
        L10:
            return 1000;
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        b = new a(null);
    }

    public s8() {
    }

    public static final /* synthetic */ t8 a(s8 r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PARTY_3D_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        this.a = (t8) com.yy.base.utils.json.a.j(r5, t8.class);     // Catch: Exception -> L12
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("Party3dConfig", "Party3dConfigData " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L6:
        Object[] r3 = new Object[1];     // Catch: Exception -> L12
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L12
    L10:
        r3[0] = r6;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("Party3dConfig", "Party3dConfigData:%d", r3);     // Catch: Exception -> L12
        return;
    L9:
        r6 = null;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("Party3dConfig", "parseConfig error, " + e, new Object[0]);
    }
}
