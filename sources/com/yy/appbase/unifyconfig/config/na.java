package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class na extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private oa a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@Nullable String r3) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
            if ((r0 instanceof na) == true) goto L5;
            return "";
        L5:
            return ((na) r0).a(r3);
        }

        @NotNull
        public final String b(@Nullable String r3) {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ROOM_THEME_CONFIG);
            if ((r0 instanceof na) == true) goto L5;
            return "";
        L5:
            return ((na) r0).c(r3);
        }
    }

    static {
        b = new a(null);
    }

    public na() {
    }

    @NotNull
    public final String a(@Nullable String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return "";
    L5:
        oa r0 = this.a;
        if (r0 == null) goto L25;
        List<pa> r1 = r0.c();
        if (r1 == null) goto L26;
        Iterator<T> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L15;
        Object r3 = r2.next();
        if (com.yy.base.utils.p1.k(((pa) r3).a(), r5) == false) goto L11;
    L16:
        pa r4 = (pa) r3;
        if (r4 == null) goto L27;
        String r6 = r4.b();
        if (r6 != null) goto L21;
        return "";
    L21:
        return r6;
    L27:
        return "";
    L15:
        r3 = null;
        goto L16
    L26:
        return "";
    L25:
        return "";
    }

    @Nullable
    public final oa b() {
        return this.a;
    }

    @NotNull
    public final String c(@Nullable String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return "";
    L5:
        oa r0 = this.a;
        if (r0 == null) goto L25;
        List<pa> r1 = r0.a();
        if (r1 == null) goto L26;
        Iterator<T> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L15;
        Object r3 = r2.next();
        if (com.yy.base.utils.p1.k(((pa) r3).a(), r5) == false) goto L11;
    L16:
        pa r4 = (pa) r3;
        if (r4 == null) goto L27;
        String r6 = r4.b();
        if (r6 != null) goto L21;
        return "";
    L21:
        return r6;
    L27:
        return "";
    L15:
        r3 = null;
        goto L16
    L26:
        return "";
    L25:
        return "";
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ROOM_THEME_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (oa) com.yy.base.utils.json.a.j(r5, oa.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("RoomThemeConfig", "ResPersistConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("RoomThemeConfig", "ResPersistConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("RoomThemeConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
