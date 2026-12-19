package com.yy.hiyo.game.framework.module.group.gamegroup.module;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.g1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class UrlEncodeModule {

    @NotNull
    public static final UrlEncodeModule a = null;

    @NotNull
    private static final SharedPreferences b = null;

    @NotNull
    private static final Map<String, String> c = null;

    @NotNull
    private static final Set<ColumnGameCodeInfo> d = null;

    static {
        a = new UrlEncodeModule();
        g1 r1 = g1.a;
        Context r2 = g.b;
        Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
        SharedPreferences r0 = g1.g(r1, r2, "GroupUrlEncode899", 0, 4, null);
        b = r0;
        c = new LinkedHashMap();
        d = new LinkedHashSet();
        if (r0.getInt("version", 0) == 1) goto L5;
        r0.edit().clear().apply();
    L5:
        Map<String, ?> r3 = r0.getAll();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        Iterator<Map.Entry<String, ?>> r4 = r3.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L15;
        Map.Entry<String, ?> r5 = r4.next();
        String r7 = r5.getKey();
        Object r6 = r5.getValue();
        if ((r6 instanceof String) == false) goto L7;
        Intrinsics.checkNotNullExpressionValue(r7, "key");
        if (h.U(r7, "__gv__", false, 2, null) == false) goto L7;
        a r8 = (a) com.yy.base.utils.json.a.j((String) r6, a.class);
        if (r8 == null) goto L7;
        c.put(r8.a(), r8.b());
        goto L7
    L15:
        Iterator<Map.Entry<String, ?>> r9 = r3.entrySet().iterator();
    L17:
        if (r9.hasNext() == false) goto L30;
        Map.Entry<String, ?> r10 = r9.next();
        String r11 = r10.getKey();
        Object r12 = r10.getValue();
        if ((r12 instanceof String) == false) goto L17;
        Intrinsics.checkNotNullExpressionValue(r11, "key");
        if (h.U(r11, "__gci__", false, 2, null) == false) goto L17;
        ColumnGameCodeInfo r13 = (ColumnGameCodeInfo) com.yy.base.utils.json.a.j((String) r12, ColumnGameCodeInfo.class);
        if (r13 == null) goto L17;
        m.l("UrlEncodeModule", "init enable uri encode gid:" + r13.getGameId() + " gv:" + r13.getGameVersion() + " uri:" + r13.getUri(), new Object[0]);
        if (r13.getEnable() == false) goto L29;
        if (Intrinsics.c(r13.getGameVersion(), c.get(r13.getGameId())) == false) goto L29;
        d.add(r13);
    L29:
        b.edit().remove(r11).apply();
        goto L17
    }

    private UrlEncodeModule() {
    }

    public static final /* synthetic */ String a(UrlEncodeModule r0, String r1, String r2, String r3) {
        return r0.f(r1, r2, r3);
    }

    private final String f(String r3, String r4, String r5) {
        return "__gci___" + r3 + '_' + r4 + '_' + r5;
    }

    private final String g(String r3) {
        return "__gv___" + r3;
    }

    @WorkerThread
    public final synchronized void b(@NotNull String r4, @NotNull String r5, @NotNull String r6, boolean r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "gameId");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r5, "version");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullParameter(r6, "uri");     // Catch: Throwable -> L9
        m.l("UrlEncodeModule", "enable uri encode gid:" + r4 + " gv:" + r5 + " uri:" + r6, new Object[0]);     // Catch: Throwable -> L9
        e(r4, r5);     // Catch: Throwable -> L9
        String r0 = f(r4, r5, r6);     // Catch: Throwable -> L9
        ColumnGameCodeInfo r1 = new ColumnGameCodeInfo(r4, r5, r6, true);     // Catch: Throwable -> L9
        if (r7 == false) goto L6;
        d.add(r1);     // Catch: Throwable -> L9
        SharedPreferences.Editor r2 = b.edit();     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "editor");     // Catch: Throwable -> L9
        r2.putString(r0, com.yy.base.utils.json.a.o(new ColumnGameCodeInfo(r4, r5, r6, r7)));     // Catch: Throwable -> L9
        r2.apply();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        d.remove(r1);     // Catch: Throwable -> L9
        SharedPreferences.Editor r8 = b.edit();     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r8, "editor");     // Catch: Throwable -> L9
        r8.remove(r0);     // Catch: Throwable -> L9
        r8.apply();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    public final synchronized boolean c(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "gameId");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r5, "version");     // Catch: Throwable -> L11
        Intrinsics.checkNotNullParameter(r6, "uri");     // Catch: Throwable -> L11
        if (Intrinsics.c(c.get(r4), r5) == false) goto L6;
        boolean r7 = d.contains(new ColumnGameCodeInfo(r4, r5, r6, true));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r7;
    L6:
        monitor-exit(this);
        return false;
    L11:
        th = move-exception;
        throw th;
    }

    public final void d() {
    }

    @WorkerThread
    public final synchronized void e(@NotNull final String r5, @NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "gameId");     // Catch: Throwable -> L10
        Intrinsics.checkNotNullParameter(r6, "version");     // Catch: Throwable -> L10
        Map<String, String> r0 = c;     // Catch: Throwable -> L10
        if (Intrinsics.c(r6, r0.get(r5)) == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        m.l("UrlEncodeModule", "updateGameVersion gameId:" + r5 + " version:" + r6, new Object[0]);     // Catch: Throwable -> L10
        final SharedPreferences.Editor r1 = b.edit();     // Catch: Throwable -> L10
        r0.put(r5, r6);     // Catch: Throwable -> L10
        r1.putString(g(r5), r6);     // Catch: Throwable -> L10
        r.F(d, new UrlEncodeModule$updateGameVersion$1(r5, r1));     // Catch: Throwable -> L10
        r1.apply();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
