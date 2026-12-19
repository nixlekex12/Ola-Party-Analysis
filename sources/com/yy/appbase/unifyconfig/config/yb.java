package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class yb extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private xb a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_GAME_ROOM_ELEMENT_CONFIG);
            if ((r0 instanceof yb) == false) goto L12;
            xb r1 = ((yb) r0).a();
            if (r1 == null) goto L13;
            Map<String, ka> r2 = r1.b();
            if (r2 == null) goto L14;
            ka r5 = r2.get(r4);
            if (r5 != null) goto L11;
            return 8;
        L11:
            return r5.b();
        L14:
            return 8;
        L13:
            return 8;
        L12:
            return 8;
        }

        @Nullable
        public final ka b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_GAME_ROOM_ELEMENT_CONFIG);
            if ((r0 instanceof yb) == false) goto L10;
            xb r1 = ((yb) r0).a();
            if (r1 == null) goto L11;
            Map<String, ka> r2 = r1.b();
            if (r2 != null) goto L9;
            return null;
        L9:
            return r2.get(r4);
        L11:
            return null;
        L10:
            return null;
        }

        public final boolean c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_GAME_ROOM_ELEMENT_CONFIG);
            if ((r0 instanceof yb) == false) goto L8;
            xb r1 = ((yb) r0).a();
            if (r1 != null) goto L7;
            return false;
        L7:
            return r1.a();
        L8:
            return false;
        }

        @NotNull
        public final String d(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_GAME_ROOM_ELEMENT_CONFIG);
            if ((r0 instanceof yb) == false) goto L15;
            xb r1 = ((yb) r0).a();
            if (r1 == null) goto L16;
            Map<String, ka> r2 = r1.b();
            if (r2 == null) goto L17;
            ka r5 = r2.get(r4);
            if (r5 == null) goto L18;
            String r6 = r5.f();
            if (r6 != null) goto L14;
            return "";
        L14:
            return r6;
        L18:
            return "";
        L17:
            return "";
        L16:
            return "";
        L15:
            return "";
        }
    }

    static {
        b = new a(null);
    }

    public yb() {
    }

    @Nullable
    public final xb a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_GAME_ROOM_ELEMENT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (xb) com.yy.base.utils.json.a.j(r5, xb.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("TeamUpGameRoomElementConfig", "TeamUpGameRoomElementConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("TeamUpGameRoomElementConfig", "TeamUpGameRoomElementConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("TeamUpGameRoomElementConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
