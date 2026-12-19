package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private p5 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HOME_CHANNEL_COVER_CONFIG);
            if ((r0 instanceof o5) == false) goto L8;
            p5 r1 = ((o5) r0).a();
            if (r1 != null) goto L7;
            return 6;
        L7:
            return r1.a();
        L8:
            return 6;
        }

        public final boolean b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "pluginId");
            if (TextUtils.isEmpty(r4) == false) goto L5;
            return false;
        L5:
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HOME_CHANNEL_COVER_CONFIG);
            if ((r0 instanceof o5) == false) goto L13;
            p5 r1 = ((o5) r0).a();
            if (r1 == null) goto L14;
            List<String> r2 = r1.b();
            if (r2 != null) goto L12;
            return false;
        L12:
            return r2.contains(r4);
        L14:
            return false;
        L13:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public o5() {
    }

    @Nullable
    public final p5 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HOME_CHANNEL_COVER_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (p5) com.yy.base.utils.json.a.j(r5, p5.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("HomeChannelCoverConfig", "HomeChannelCoverConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("HomeChannelCoverConfig", "HomeChannelCoverConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("HomeChannelCoverConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
