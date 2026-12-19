package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d9 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private b a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.POTENTIAL_TAB_TIP);
            if ((r0 instanceof d9) == false) goto L8;
            b r1 = ((d9) r0).a();
            if (r1 != null) goto L7;
            return -1;
        L7:
            return r1.a();
        L8:
            return -1;
        }

        public final int b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.POTENTIAL_TAB_TIP);
            if ((r0 instanceof d9) == false) goto L8;
            b r1 = ((d9) r0).a();
            if (r1 != null) goto L7;
            return 3;
        L7:
            return r1.b();
        L8:
            return 3;
        }
    }

    public static final class b {

        @SerializedName("max_times")
        private int a;

        @SerializedName("delay_time")
        private int b;

        public b() {
            this.a = 3;
            this.b = 5;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    static {
        b = new a(null);
    }

    public d9() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.POTENTIAL_TAB_TIP;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        this.a = (b) com.yy.base.utils.json.a.j(r4, b.class);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("PotentialTabTipsConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
