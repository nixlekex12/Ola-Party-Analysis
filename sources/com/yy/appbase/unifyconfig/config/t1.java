package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class t1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private u1 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final float a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_RADIO_CATON_CODE_RATE_CONFIG);
            if ((r0 instanceof t1) == false) goto L8;
            u1 r1 = ((t1) r0).a();
            if (r1 != null) goto L7;
            return 0.0f;
        L7:
            return r1.a();
        L8:
            return 0.0f;
        }

        public final int b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_RADIO_CATON_CODE_RATE_CONFIG);
            if ((r0 instanceof t1) == false) goto L8;
            u1 r1 = ((t1) r0).a();
            if (r1 != null) goto L7;
            return 4;
        L7:
            return r1.b();
        L8:
            return 4;
        }
    }

    static {
        b = new a(null);
    }

    public t1() {
    }

    @Nullable
    public final u1 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_RADIO_CATON_CODE_RATE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        this.a = (u1) com.yy.base.utils.json.a.j(r5, u1.class);     // Catch: Exception -> L12
        com.yy.base.logger.m.l("ChannelRadioCatonCodeRateConfig", "ChannelRadioCatonCodeRateConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelRadioCatonCodeRateConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
