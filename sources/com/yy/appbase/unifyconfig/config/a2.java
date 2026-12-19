package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a2 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private b2 a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_TEAM_UP_GAME_AUTHORITY_METHOD);
            if ((r0 instanceof a2) == false) goto L15;
            b2 r1 = ((a2) r0).a();
            if (r1 == null) goto L20;
            List<String> r2 = r1.a();
            if (r2 == null) goto L21;
            Iterator<T> r4 = r2.iterator();
        L10:
            if (r4.hasNext() == false) goto L22;
            if (Intrinsics.c(r3, (String) r4.next()) == false) goto L10;
            return true;
        L22:
            return false;
        L21:
            return false;
        L20:
            return false;
        L15:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public a2() {
    }

    @Nullable
    public final b2 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_TEAM_UP_GAME_AUTHORITY_METHOD;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        this.a = (b2) com.yy.base.utils.json.a.j(r4, b2.class);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelTeamUpGameAuthorityConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
