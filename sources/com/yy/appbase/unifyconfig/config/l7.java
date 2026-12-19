package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l7 extends com.yy.appbase.unifyconfig.config.a {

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
    }

    public static final class b {

        @SerializedName("sweepFollowGuideDelayTime")
        private long a;

        @SerializedName("floatFollowGuideDelayTime")
        private long b;

        public b() {
            this.a = 10;
            this.b = 60;
        }

        public final long a() {
            return this.b;
        }

        public final long b() {
            return this.a;
        }
    }

    static {
        b = new a(null);
    }

    public l7() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.LOOP_MIC_FOLLOW_ROOM;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        com.yy.base.logger.m.l("LoopMicFollowConfig", "parseConfig " + r4, new Object[0]);
        if (r4 == null) goto L6;
        this.a = (b) com.yy.base.utils.json.a.j(r4, b.class);
        return;
    }
}
