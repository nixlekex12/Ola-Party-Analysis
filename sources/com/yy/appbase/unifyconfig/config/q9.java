package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class q9 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private r9 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            if (Build.VERSION.SDK_INT == 31) goto L5;
            return false;
        L5:
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
            if ((r0 instanceof q9) == false) goto L8;
            q9 r1 = (q9) r0;
        L9:
            if (r1 == null) goto L14;
            r9 r2 = q9.a(r1);
            if (r2 != null) goto L13;
            return false;
        L13:
            return r2.h();
        L14:
            return false;
        L8:
            r1 = null;
            goto L9
        }

        public final long b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
            if ((r0 instanceof q9) == false) goto L5;
            q9 r1 = (q9) r0;
        L6:
            if (r1 == null) goto L10;
            r9 r2 = q9.a(r1);
            if (r2 == null) goto L10;
            return r2.l();
        L10:
            return 3000;
        L5:
            r1 = null;
            goto L6
        }

        public final boolean c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_LIVE_CONFIG);
            if ((r0 instanceof q9) == false) goto L5;
            q9 r1 = (q9) r0;
        L6:
            if (r1 == null) goto L10;
            r9 r2 = q9.a(r1);
            if (r2 == null) goto L10;
            return r2.k();
        L10:
            return true;
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        b = new a(null);
    }

    public q9() {
    }

    public static final /* synthetic */ r9 a(q9 r0) {
        return r0.a;
    }

    @Nullable
    public final r9 b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RADIO_LIVE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (CommonExtensionsKt.k(r5) == true) goto L10;
        com.yy.base.logger.m.d("RadioLiveConfig", "parseConfig error, configs is null or empty", new Object[0]);
        return;
    L10:
        this.a = (r9) com.yy.base.utils.json.a.j(r5, r9.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("RadioLiveConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
    }
}
