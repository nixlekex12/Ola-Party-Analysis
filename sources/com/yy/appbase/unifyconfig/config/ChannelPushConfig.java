package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelPushConfig extends a {

    @NotNull
    private final String a;

    @Nullable
    private ChannelPushConfigBean b;

    @DontProguardClass
    public static final class ChannelPushConfigBean {

        @SerializedName("autoEnableDnd")
        private final boolean autoEnableDnd;
        private final int clickPushThreshold;
        private final int recPushThreshold;

        public ChannelPushConfigBean() {
            this(false, 0, 0, 7, null);
        }

        public ChannelPushConfigBean(boolean r1, int r2, int r3) {
            this.autoEnableDnd = r1;
            this.recPushThreshold = r2;
            this.clickPushThreshold = r3;
        }

        public /* synthetic */ ChannelPushConfigBean(boolean r1, int r2, int r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = false;
        L6:
            if ((r4 & 2) == 0) goto L9;
            r2 = Integer.MAX_VALUE;
        L9:
            if ((r4 & 4) == 0) goto L11;
            r3 = Integer.MIN_VALUE;
        L11:
            this(r1, r2, r3);
        }

        public static /* synthetic */ ChannelPushConfigBean copy$default(ChannelPushConfigBean r0, boolean r1, int r2, int r3, int r4, Object r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = r0.autoEnableDnd;
        L6:
            if ((r4 & 2) == 0) goto L9;
            r2 = r0.recPushThreshold;
        L9:
            if ((r4 & 4) == 0) goto L12;
            r3 = r0.clickPushThreshold;
        L12:
            return r0.copy(r1, r2, r3);
        }

        public final boolean component1() {
            return this.autoEnableDnd;
        }

        public final int component2() {
            return this.recPushThreshold;
        }

        public final int component3() {
            return this.clickPushThreshold;
        }

        @NotNull
        public final ChannelPushConfigBean copy(boolean r2, int r3, int r4) {
            return new ChannelPushConfigBean(r2, r3, r4);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof ChannelPushConfigBean) == true) goto L8;
            return false;
        L8:
            ChannelPushConfigBean r6 = (ChannelPushConfigBean) r5;
            if (this.autoEnableDnd == r6.autoEnableDnd) goto L12;
            return false;
        L12:
            if (this.recPushThreshold == r6.recPushThreshold) goto L15;
            return false;
        L15:
            if (this.clickPushThreshold == r6.clickPushThreshold) goto L17;
            return false;
        L17:
            return true;
        }

        public final boolean getAutoEnableDnd() {
            return this.autoEnableDnd;
        }

        public final int getClickPushThreshold() {
            return this.clickPushThreshold;
        }

        public final int getRecPushThreshold() {
            return this.recPushThreshold;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean r0 = this.autoEnableDnd;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (((r1 * 31) + this.recPushThreshold) * 31) + this.clickPushThreshold;
        }

        @NotNull
        public String toString() {
            return "ChannelPushConfigBean(autoEnableDnd=" + this.autoEnableDnd + ", recPushThreshold=" + this.recPushThreshold + ", clickPushThreshold=" + this.clickPushThreshold + ')';
        }
    }

    public ChannelPushConfig() {
        this.a = "ChannelPushConfig";
    }

    @Nullable
    public final ChannelPushConfigBean a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_PUSH_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        this.b = (ChannelPushConfigBean) com.yy.base.utils.json.a.j(r4, ChannelPushConfigBean.class);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
