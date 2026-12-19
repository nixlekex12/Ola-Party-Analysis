package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class jc extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private kc a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.THUNDER_COMMON_CONFIG);
            if ((r0 instanceof jc) == false) goto L8;
            kc r1 = ((jc) r0).a();
            if (r1 != null) goto L7;
            return false;
        L7:
            return r1.b();
        L8:
            return false;
        }

        public final boolean b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.THUNDER_COMMON_CONFIG);
            if ((r0 instanceof jc) == false) goto L10;
            jc r1 = (jc) r0;
            if (r1.a() == null) goto L12;
            int r2 = Build.VERSION.SDK_INT;
            kc r3 = r1.a();
            Intrinsics.e(r3);
            if (r2 < r3.a().b()) goto L13;
            kc r4 = r1.a();
            Intrinsics.e(r4);
            return r4.a().a();
        L13:
            return false;
        L12:
            return false;
        L10:
            return false;
        }

        public final boolean c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.THUNDER_COMMON_CONFIG);
            if ((r0 instanceof jc) == false) goto L8;
            jc r1 = (jc) r0;
            if (r1.a() == null) goto L10;
            kc r2 = r1.a();
            Intrinsics.e(r2);
            return r2.c();
        L10:
            return false;
        L8:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public jc() {
    }

    @Nullable
    public final kc a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.THUNDER_COMMON_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (kc) com.yy.base.utils.json.a.j(r5, kc.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("ThunderCommonConfig", "ThunderCommonConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("ThunderCommonConfig", "ThunderCommonConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("ThunderCommonConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
