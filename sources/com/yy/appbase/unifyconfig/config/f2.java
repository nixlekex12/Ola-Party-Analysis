package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class f2 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a d = null;
    private boolean a;

    @NotNull
    private final List<za> b;
    private boolean c;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            f2 r0 = (f2) UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_TOOLS_CONFIG);
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.b();
        }

        @Nullable
        public final List<za> b() {
            f2 r0 = (f2) UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_TOOLS_CONFIG);
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.c();
        }

        public final boolean c() {
            f2 r0 = (f2) UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_TOOLS_CONFIG);
            if (r0 != null) goto L7;
            return false;
        L7:
            return f2.a(r0);
        }
    }

    static {
        d = new a(null);
    }

    public f2() {
        this.b = new ArrayList();
    }

    public static final /* synthetic */ boolean a(f2 r0) {
        return r0.c;
    }

    public final boolean b() {
        return this.a;
    }

    @NotNull
    public final List<za> c() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_TOOLS_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r6) {
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        JSONObject r3 = com.yy.base.utils.json.a.f(r6);     // Catch: Exception -> L12
        this.a = r3.optBoolean("channel_activity_entrance_switch");     // Catch: Exception -> L12
        this.c = r3.optBoolean("show_family_share");     // Catch: Exception -> L12
        List r4 = com.yy.base.utils.json.a.i(r3.optString("seq_list"), za.class);     // Catch: Exception -> L12
        this.b.clear();     // Catch: Exception -> L12
        List<za> r5 = this.b;     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r4, "jsonList");     // Catch: Exception -> L12
        r5.addAll(r4);     // Catch: Exception -> L12
        com.yy.base.logger.m.l("ChannelToolsConfig", "config = " + r6, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelToolsConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r6) == true) goto L8;
        r2 = false;
        goto L9
    }
}
