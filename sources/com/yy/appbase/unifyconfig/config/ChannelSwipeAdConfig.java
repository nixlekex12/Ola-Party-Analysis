package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.annotation.KeepConstructor;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class ChannelSwipeAdConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private a data;

    @KeepConstructor
    public static final class a {

        @SerializedName("swipe_count")
        private final int a;

        public a() {
            this(0, 1, null);
        }

        public a(int r1) {
            this.a = r1;
        }

        public /* synthetic */ a(int r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = 10;
        L5:
            this(r1);
        }

        public final int a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof a) == true) goto L9;
            return false;
        L9:
            if (this.a == ((a) r4).a) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a;
        }

        @NotNull
        public String toString() {
            return "ChannelSwipeAdConfigData(swipeCount=" + this.a + ')';
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        private final a a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HAGO_SWIPE_CHANNEL_AD_CONFIG);
            if ((r0 instanceof ChannelSwipeAdConfig) == false) goto L5;
            ChannelSwipeAdConfig r1 = (ChannelSwipeAdConfig) r0;
        L6:
            if (r1 != null) goto L8;
            return null;
        L8:
            return ChannelSwipeAdConfig.access$getData$p(r1);
        L5:
            r1 = null;
            goto L6
        }

        public final int b() {
            a r0 = a();
            if (r0 != null) goto L7;
            return 10;
        L7:
            return r0.a();
        }
    }

    static {
        Companion = new b(null);
    }

    public ChannelSwipeAdConfig() {
    }

    public static final /* synthetic */ a access$getData$p(ChannelSwipeAdConfig r0) {
        return r0.data;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HAGO_SWIPE_CHANNEL_AD_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L16;
        return;
    L16:
        this.data = (a) com.yy.base.utils.json.a.j(r4, a.class);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelSwipeAdConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
