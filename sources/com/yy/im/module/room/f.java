package com.yy.im.module.room;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;
    private static boolean b;

    @NotNull
    private static String c;

    @NotNull
    private static String d;
    private static boolean e;
    private static boolean f;
    private static int g;
    private static int h;

    @NotNull
    private static List<String> i;

    @NotNull
    private static List<String> j;

    @NotNull
    private static List<String> k;

    @NotNull
    private static String l;

    @NotNull
    private static final a m = null;

    public static final class a extends com.yy.hiyo.game.service.protocol.a {
        a() {
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(@Nullable com.yy.hiyo.game.service.bean.j r7, int r8) {
            super.onGameExited(r7, r8);
            Boolean r0 = null;
            if (r7 == null) goto L7;
            GameInfo r1 = r7.getGameInfo();
            if (r1 == null) goto L7;
            String r2 = r1.gid;
        L8:
            f r3 = f.a;
            String r4 = "";
            if (r2 != null) goto L11;
            String r5 = "";
        L12:
            r3.n(r5);
            if (r7 == null) goto L17;
            GameInfo r6 = r7.getGameInfo();
            if (r6 == null) goto L17;
            String r9 = r6.getGname();
        L18:
            if (r9 == null) goto L21;
            r4 = r9;
        L21:
            r3.m(r4);
            StringBuilder r10 = new StringBuilder();
            r10.append("onGameExited,[reslut:");
            if (r7 == null) goto L24;
            String r11 = r7.getGameResult();
        L25:
            r10.append(r11);
            r10.append(", gameExitType:");
            r10.append(r8);
            r10.append(", curGid:");
            r10.append(r2);
            r10.append(']');
            String r12 = r10.toString();
            boolean r13 = false;
            com.yy.base.logger.m.l("GameStateManager", r12, new Object[0]);
            r3.p(true);
            r3.o(false);
            if (r7 == null) goto L37;
            String r14 = r7.getGameResult();
            if (r14 == null) goto L34;
            if (r14.length() <= 0) goto L32;
            r13 = true;
        L32:
            r0 = Boolean.valueOf(r13);
        L34:
            if (com.yy.appbase.extension.a.a(r0) == false) goto L37;
            String r15 = r7.getGameResult();
            Intrinsics.e(r15);
            f.a(r3, r7, r15);
            return;
        L37:
            if (r8 == 2) goto L40;
            r3.o(true);
        L40:
            r3.p(true);
            return;
        L24:
            r11 = null;
        L17:
            r9 = null;
            goto L18
        L11:
            r5 = r2;
        L7:
            r2 = null;
            goto L8
        }
    }

    static {
        a = new f();
        c = "";
        d = "";
        i = kotlin.collections.r.m();
        j = kotlin.collections.r.m();
        k = kotlin.collections.r.m();
        l = "";
        m = new a();
    }

    private f() {
    }

    public static final /* synthetic */ void a(f r0, com.yy.hiyo.game.service.bean.j r1, String r2) {
        r0.j(r1, r2);
    }

    private final boolean h() {
        return j.contains(String.valueOf(com.yy.appbase.account.b.n()));
    }

    private final boolean i() {
        return i.contains(String.valueOf(com.yy.appbase.account.b.n()));
    }

    private final void j(com.yy.hiyo.game.service.bean.j r8, String r9) {
    L55:
        e = move-exception;
        com.yy.base.logger.m.d("GameStateManager", "parseGameResult result:" + r9 + ", exception:" + e, new Object[0]);
        return;
    L4:
        if (r9.length() <= 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L62;
        String r3 = com.yy.base.utils.json.a.f(r9).optString("result", "");     // Catch: Exception -> L55
        if (r3 != null) goto L12;
        r3 = "";
    L12:
        if (r3.length() <= 0) goto L14;
        boolean r4 = true;
    L15:
        if (r4 == false) goto L63;
        JSONObject r5 = com.yy.base.utils.json.a.f(r3);     // Catch: Exception -> L55
        JSONArray r6 = r5.optJSONArray("winners");     // Catch: Exception -> L55
        JSONArray r7 = r5.optJSONArray("losers");     // Catch: Exception -> L55
        String r10 = r5.optString("resulttype");     // Catch: Exception -> L55
        if (r10 != null) goto L19;
        r10 = "";
    L19:
        l = r10;     // Catch: Exception -> L55
        if (r6 != null) goto L22;
    L48:
        e = true;     // Catch: Exception -> L55
        i = kotlin.collections.r.m();     // Catch: Exception -> L55
        j = kotlin.collections.r.m();     // Catch: Exception -> L55
        if (com.yy.base.utils.r.f(r8.getAllUsers()) == false) goto L51;
    L53:
        List<String> r11 = kotlin.collections.r.m();     // Catch: Exception -> L55
    L47:
        k = r11;     // Catch: Exception -> L55
        return;
    L51:
        if (r8.getAllUsers().size() <= 2) goto L53;
        r11 = kotlin.collections.r.p(new String[]{String.valueOf(com.yy.appbase.account.b.n()), String.valueOf(r8.getOtherUserInfo().uid)});     // Catch: Exception -> L55
        goto L47
    L22:
        if (r6.length() <= 0) goto L48;
        if (Intrinsics.c("notstart", l) == true) goto L48;
        IntRange r12 = kotlin.ranges.l.o(0, r6.length());     // Catch: Exception -> L55
        ArrayList r13 = new ArrayList(kotlin.collections.r.w(r12, 10));     // Catch: Exception -> L55
        Iterator<Integer> r14 = r12.iterator();     // Catch: Exception -> L55
    L28:
        if (r14.hasNext() == false) goto L30;
        r13.add(r6.optString(((g0) r14).nextInt(), ""));     // Catch: Exception -> L55
        goto L28
    L30:
        i = r13;     // Catch: Exception -> L55
        if (r7 != null) goto L33;
    L39:
        j = kotlin.collections.r.m();     // Catch: Exception -> L55
    L40:
        e = false;     // Catch: Exception -> L55
        if (i() == false) goto L44;
        r11 = i;     // Catch: Exception -> L55
        goto L47
    L44:
        if (h() == false) goto L46;
        r11 = j;     // Catch: Exception -> L55
        goto L47
    L46:
        r11 = kotlin.collections.r.m();     // Catch: Exception -> L55
        goto L47
    L33:
        if (r7.length() <= 0) goto L39;
        IntRange r15 = kotlin.ranges.l.o(0, r7.length());     // Catch: Exception -> L55
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r15, 10));     // Catch: Exception -> L55
        Iterator<Integer> r16 = r15.iterator();     // Catch: Exception -> L55
    L36:
        if (r16.hasNext() == false) goto L38;
        r0.add(r7.optString(((g0) r16).nextInt()));     // Catch: Exception -> L55
        goto L36
    L38:
        j = r0;     // Catch: Exception -> L55
        goto L40
    L63:
        return;
    L14:
        r4 = false;
        goto L15
    L62:
        return;
    L6:
        r2 = false;
        goto L7
    }

    @NotNull
    public final List<String> b() {
        return k;
    }

    @NotNull
    public final String c() {
        return d;
    }

    public final int d(long r3, long r5) {
        if (e == false) goto L6;
        return 5;
    L6:
        if (i.contains(String.valueOf(r3)) == false) goto L9;
        return 3;
    L9:
        if (i.contains(String.valueOf(r5)) == false) goto L12;
        return 4;
    L12:
        if (f == true) goto L19;
        return -1;
    L19:
        return 4;
    }

    @NotNull
    public final String e() {
        return c;
    }

    public final int f() {
        return h;
    }

    public final int g() {
        return g;
    }

    public final void k() {
        if (b == true) goto L11;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L9;
        com.yy.hiyo.game.service.f r1 = (com.yy.hiyo.game.service.f) r0.U(com.yy.hiyo.game.service.f.class);
        if (r1 == null) goto L9;
        r1.registerGameLifecycle(m);
    L9:
        b = true;
        return;
    }

    public final void l() {
        c = "";
        e = false;
        f = false;
        i = kotlin.collections.r.m();
        j = kotlin.collections.r.m();
        g = 0;
        h = 0;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        d = r2;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        c = r2;
    }

    public final void o(boolean r1) {
        e = r1;
    }

    public final void p(boolean r1) {
        f = r1;
    }

    public final void q(int r1, int r2) {
        g = r1;
        h = r2;
    }
}
