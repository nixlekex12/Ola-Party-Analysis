package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class db extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final ShareRoomPostConfigBean c = null;

    @NotNull
    private final Map<String, ShareRoomPostConfigBean> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final ShareRoomPostConfigBean a() {
            return db.a();
        }
    }

    static {
        b = new a(null);
        c = new ShareRoomPostConfigBean("base", "", kotlin.collections.r.p(new String[]{"#FFFFFF", "#FFFFFF", "#DEE9EC"}), null, new ShareRoomPostConfigBean.a("#5E8FA7", "#E6F1F4"));
    }

    public db() {
        this.a = new LinkedHashMap();
    }

    public static final /* synthetic */ ShareRoomPostConfigBean a() {
        return c;
    }

    @NotNull
    public final synchronized ShareRoomPostConfigBean b(@NotNull String r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "gid");     // Catch: Throwable -> L8
        ShareRoomPostConfigBean r3 = this.a.get(r2);     // Catch: Throwable -> L8
        if (r3 != null) goto L6;
        r3 = c;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return r3;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SHARE_ROOM_TO_POST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        monitor-enter(this);
        List r6 = com.yy.base.utils.json.a.i(r5, ShareRoomPostConfigBean.class);     // Catch: Throwable -> L19
        if (r6 != null) goto L9;
        monitor-exit(this);
        return;
    L9:
        Iterator r7 = r6.iterator();     // Catch: Throwable -> L19
    L11:
        if (r7.hasNext() == false) goto L13;
        ShareRoomPostConfigBean r0 = (ShareRoomPostConfigBean) r7.next();     // Catch: Throwable -> L19
        Map<String, ShareRoomPostConfigBean> r1 = this.a;     // Catch: Throwable -> L19
        String r2 = r0.getGid();     // Catch: Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r0, "config");     // Catch: Throwable -> L19
        r1.put(r2, r0);     // Catch: Throwable -> L19
        goto L11
    L13:
        Unit r8 = Unit.a;     // Catch: Throwable -> L19
        monitor-exit(this);
        if (com.yy.base.g.f == false) goto L25;
        com.yy.base.logger.m.l("ShareRoomPostConfig", com.yy.base.utils.json.a.o(this.a), new Object[0]);
        return;
    L25:
        return;
    L19:
        th = move-exception;
        throw th;
    }
}
