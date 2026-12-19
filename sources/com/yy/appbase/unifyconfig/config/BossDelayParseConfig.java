package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class BossDelayParseConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private Config a;

    @DontProguardClass
    public static final class Config {

        @NotNull
        private List<String> blacklist;
        private boolean enable;

        /* JADX WARN: Multi-variable type inference failed */
        public Config() {
            this(false, null, 3, 0 == true ? 1 : 0);
        }

        public Config(boolean r2, @NotNull List<String> r3) {
            Intrinsics.checkNotNullParameter(r3, "blacklist");
            this.enable = r2;
            this.blacklist = r3;
        }

        public /* synthetic */ Config(boolean r1, List r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = com.yy.base.utils.g.e();
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = kotlin.collections.r.m();
        L8:
            this(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Config copy$default(Config r0, boolean r1, List r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.enable;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.blacklist;
        L9:
            return r0.copy(r1, r2);
        }

        public final boolean component1() {
            return this.enable;
        }

        @NotNull
        public final List<String> component2() {
            return this.blacklist;
        }

        @NotNull
        public final Config copy(boolean r2, @NotNull List<String> r3) {
            Intrinsics.checkNotNullParameter(r3, "blacklist");
            return new Config(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Config) == true) goto L8;
            return false;
        L8:
            Config r6 = (Config) r5;
            if (this.enable == r6.enable) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.blacklist, r6.blacklist) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @NotNull
        public final List<String> getBlacklist() {
            return this.blacklist;
        }

        public final boolean getEnable() {
            return this.enable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean r0 = this.enable;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (r1 * 31) + this.blacklist.hashCode();
        }

        public final void setBlacklist(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.blacklist = r2;
        }

        public final void setEnable(boolean r1) {
            this.enable = r1;
        }

        @NotNull
        public String toString() {
            return "Config(enable=" + this.enable + ", blacklist=" + this.blacklist + ')';
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final boolean b(BssCode r5) {
            if (r5.isDelayParse() == true) goto L5;
            return false;
        L5:
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.BOOS_DELAY_PARSE);
            Config r3 = null;
            if ((r0 instanceof BossDelayParseConfig) == false) goto L8;
            BossDelayParseConfig r1 = (BossDelayParseConfig) r0;
        L9:
            if (r1 == null) goto L12;
            r3 = r1.a();
        L12:
            if (r3 != null) goto L14;
            return true;
        L14:
            if (r3.getEnable() == true) goto L16;
            return false;
        L16:
            if (r3.getBlacklist().contains(r5.code()) == true) goto L21;
            return true;
        L21:
            return false;
        L8:
            r1 = null;
            goto L9
        }

        public final long a(@NotNull BssCode r3) {
            Intrinsics.checkNotNullParameter(r3, "key");
            if (b(r3) == true) goto L7;
            return 0;
        L7:
            if (com.yy.base.g.e != 1) goto L10;
            return 3000;
        L10:
            return 2000;
        }
    }

    static {
        b = new a(null);
    }

    public BossDelayParseConfig() {
    }

    @Nullable
    public final Config a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.BOOS_DELAY_PARSE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "configs");
        int r1 = 3;
        boolean r2 = false;
        List r3 = null;
        Object[] r4 = 0;
        Object[] r6 = 0;
        Object[] r7 = 0;
        if (com.yy.base.utils.p1.G(r5) == false) goto L7;
        Config r8 = (Config) com.yy.base.utils.json.a.j(r5, Config.class);
        if (r8 != null) goto L8;
        r8 = new Config(r2, r3, r1, r7 == true ? 1 : 0);
    L8:
        this.a = r8;
        return;
    L7:
        r8 = new Config(r2, r6 == true ? 1 : 0, r1, r4 == true ? 1 : 0);
        goto L8
    }
}
