package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class u6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private v6 a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.KTV_VIDEO_CODERATE_CONFIG);
            if ((r0 instanceof u6) == false) goto L8;
            v6 r1 = ((u6) r0).a();
            if (r1 != null) goto L7;
            return -1;
        L7:
            return r1.b();
        L8:
            return -1;
        }

        public final int b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.KTV_VIDEO_CODERATE_CONFIG);
            if ((r0 instanceof u6) == false) goto L20;
            u6 r1 = (u6) r0;
            v6 r2 = r1.a();
            if (r2 == null) goto L21;
            List<String> r3 = r2.a();
            if (r3 == null) goto L22;
            Iterator<T> r4 = r3.iterator();
        L10:
            if (r4.hasNext() == false) goto L24;
            String r5 = (String) r4.next();
            Locale r6 = Locale.ROOT;
            String r7 = r5.toLowerCase(r6);
            Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String r8 = com.yy.base.utils.u.g();
            Intrinsics.checkNotNullExpressionValue(r8, "getCpuRealName()");
            String r9 = r8.toLowerCase(r6);
            Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (Intrinsics.c(r7, r9) == false) goto L10;
            v6 r10 = r1.a();
            if (r10 != null) goto L16;
            return -1;
        L16:
            return r10.c();
        L24:
            return -1;
        L22:
            return -1;
        L21:
            return -1;
        L20:
            return -1;
        }
    }

    static {
        b = new a(null);
    }

    public u6() {
    }

    @Nullable
    public final v6 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.KTV_VIDEO_CODERATE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (v6) com.yy.base.utils.json.a.j(r5, v6.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("KtvVideoCodeRateConfig", "KtvVideoCodeRateConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("KtvVideoCodeRateConfig", "KtvVideoCodeRateConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("KtvVideoCodeRateConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
