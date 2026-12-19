package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelTabConfig extends a {

    @NotNull
    private final String a;
    private ChannelTabBean b;

    @DontProguardClass
    public static final class ChannelTabBean {

        @SerializedName("tabMap")
        @NotNull
        private final Map<String, Integer> tabMap;

        /* JADX WARN: Multi-variable type inference failed */
        public ChannelTabBean() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public ChannelTabBean(@NotNull Map<String, Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "tabMap");
            this.tabMap = r2;
        }

        public /* synthetic */ ChannelTabBean(Map r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = com.yy.appbase.recommend.bean.p.r.b();
        L5:
            this(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ChannelTabBean copy$default(ChannelTabBean r0, Map r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.tabMap;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final Map<String, Integer> component1() {
            return this.tabMap;
        }

        @NotNull
        public final ChannelTabBean copy(@NotNull Map<String, Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "tabMap");
            return new ChannelTabBean(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof ChannelTabBean) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.tabMap, ((ChannelTabBean) r4).tabMap) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final Map<String, Integer> getTabMap() {
            return this.tabMap;
        }

        public int hashCode() {
            return this.tabMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChannelTabBean(tabMap=" + this.tabMap + ')';
        }
    }

    public ChannelTabConfig() {
        this.a = "ChannelTabConfig";
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_TAB_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        Object r5 = com.yy.base.utils.json.a.j(r4, ChannelTabBean.class);     // Catch: Exception -> L4
        Intrinsics.checkNotNullExpressionValue(r5, "parseJsonObject(configs,…annelTabBean::class.java)");     // Catch: Exception -> L4
        this.b = (ChannelTabBean) r5;     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
