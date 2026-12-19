package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ad extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private bd a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VENUS_SDK_USED_CONFIG);
            if ((r0 instanceof ad) == false) goto L29;
            bd r1 = ((ad) r0).a();
            if (r1 == null) goto L29;
            Iterator<T> r2 = r1.a().iterator();
            boolean r4 = false;
        L8:
            if (r2.hasNext() == false) goto L12;
            int r5 = ((Number) r2.next()).intValue();
            int r7 = Build.VERSION.SDK_INT;
            if (r7 != r5) goto L8;
            com.yy.base.logger.m.l("VenusSdkUsedConfig", "命中sdk api :" + r7 + ",不使用美颜", new Object[0]);
            r4 = true;
            goto L8
        L12:
            Iterator<T> r3 = r1.b().b().iterator();
            boolean r6 = false;
        L14:
            if (r3.hasNext() == false) goto L18;
            int r8 = ((Number) r3.next()).intValue();
            int r9 = Build.VERSION.SDK_INT;
            if (r9 != r8) goto L14;
            com.yy.base.logger.m.l("VenusSdkUsedConfig", "命中other配置 sdk api :" + r9, new Object[0]);
            r6 = true;
            goto L14
        L18:
            Iterator<T> r10 = r1.b().a().iterator();
            boolean r11 = false;
        L20:
            if (r10.hasNext() == false) goto L24;
            String r12 = (String) r10.next();
            Locale r13 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(r13, "ENGLISH");
            String r14 = r12.toLowerCase(r13);
            Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String).toLowerCase(locale)");
            String r15 = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(r15, "MODEL");
            Intrinsics.checkNotNullExpressionValue(r13, "ENGLISH");
            String r16 = r15.toLowerCase(r13);
            Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String).toLowerCase(locale)");
            if (Intrinsics.c(r14, r16) == false) goto L20;
            com.yy.base.logger.m.l("VenusSdkUsedConfig", "命中other配置 机型 :" + r15, new Object[0]);
            r11 = true;
            goto L20
        L24:
            if (r11 == false) goto L26;
            if (r6 == false) goto L26;
        L27:
            com.yy.base.logger.m.l("VenusSdkUsedConfig", "命中配置 不使用美颜功能", new Object[0]);
            return false;
        L26:
            if (r4 == true) goto L27;
        L29:
            return true;
        }
    }

    static {
        b = new a(null);
    }

    public ad() {
    }

    @Nullable
    public final bd a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VENUS_SDK_USED_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (bd) com.yy.base.utils.json.a.j(r5, bd.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("VenusSdkUsedConfig", "VenusSdkUsedConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("VenusSdkUsedConfig", "VenusSdkUsedConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("VenusSdkUsedConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
