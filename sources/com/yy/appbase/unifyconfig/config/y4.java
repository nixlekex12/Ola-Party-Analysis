package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y4 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private z4 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            z4 r0 = c();
            if (r0 != null) goto L5;
            return true;
        L5:
            return r0.b();
        }

        public final boolean b() {
            z4 r0 = c();
            if (r0 != null) goto L5;
            return true;
        L5:
            return r0.a();
        }

        @Nullable
        public final z4 c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_Ad_CONFIG);
            if ((r0 instanceof y4) == true) goto L5;
            return null;
        L5:
            return ((y4) r0).a();
        }

        @Nullable
        public final List<Integer> d() {
            z4 r0 = c();
            if (r0 != null) goto L5;
            return null;
        L5:
            return r0.c();
        }
    }

    static {
        b = new a(null);
    }

    public y4() {
    }

    @Nullable
    public final z4 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GIFT_Ad_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l("GiftAdConfig", "configs %s", new Object[]{r5});
        this.a = (z4) com.yy.base.utils.json.a.j(r5, z4.class);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("GiftAdConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
