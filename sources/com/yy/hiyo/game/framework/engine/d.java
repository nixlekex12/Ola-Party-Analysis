package com.yy.hiyo.game.framework.engine;

import android.content.Context;
import com.hiyo.sepservice.service.GameServiceManager;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q4;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    @SourceDebugExtension
    public static final class a implements com.hiyo.sepservice.service.b {
        a() {
        }

        private final q4.e c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_PROCESS_CONFIG);
            if ((r0 instanceof q4) == false) goto L5;
            q4 r1 = (q4) r0;
        L6:
            if (r1 == null) goto L11;
            q4.b r2 = r1.a();
            if (r2 != null) goto L10;
            return null;
        L10:
            return r2.e();
        L11:
            return null;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.hiyo.sepservice.service.b
        public boolean a(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "gameId");
            q4.e r0 = c();
            if (r0 != null) goto L5;
        L14:
            return false;
        L5:
            if (r0.a() < r6) goto L13;
            List<String> r7 = r0.b();
            if (r7 != null) goto L9;
        L11:
            boolean r8 = false;
        L12:
            if (r8 == false) goto L14;
        L9:
            if (r7.contains(r5) != true) goto L11;
            r8 = true;
        L13:
            return true;
        }

        @Override // com.hiyo.sepservice.service.b
        public boolean b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gameId");
            q4.e r0 = c();
            if (r0 == null) goto L7;
            List<String> r1 = r0.c();
            if (r1 == null) goto L7;
            return r1.contains(r2);
        L7:
            return false;
        }
    }

    static {
        a = new d();
        GameServiceManager.a.p(new a());
    }

    private d() {
    }

    private final boolean c(int r2) {
        if (com.yy.base.g.a() < r2) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean d() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_PROCESS_CONFIG);
        if ((r0 instanceof q4) == false) goto L5;
        q4 r1 = (q4) r0;
    L6:
        if (r1 == null) goto L10;
        q4.b r2 = r1.a();
        if (r2 == null) goto L10;
        int r3 = r2.g();
    L12:
        if (com.yy.base.g.a() >= r3) goto L14;
    L16:
        return false;
    L14:
        if (b() == false) goto L16;
        return true;
    L10:
        r3 = 3;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    private final boolean e(String r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        return kotlin.text.h.U(r5, "unity", false, 2, null);
    }

    private final int f(q4.b r5, String r6, boolean r7) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        Map<String, q4.d> r8 = r5.c();
        if (r8 == null) goto L28;
        q4.d r9 = r8.get(String.valueOf(com.yy.base.g.a()));
        if (r9 == null) goto L28;
        List<q4.c> r0 = r9.c();
        q4.c r1 = null;
        Object r2 = null;
        if (r0 == null) goto L19;
        Iterator<T> r3 = r0.iterator();
    L14:
        if (r3.hasNext() == false) goto L18;
        Object r4 = r3.next();
        if (Intrinsics.c(((q4.c) r4).a(), r6) == false) goto L14;
        r2 = r4;
    L18:
        r1 = (q4.c) r2;
    L19:
        if (r1 != null) goto L21;
        if (r7 == false) goto L27;
        return r9.b();
    L27:
        return r9.a();
    L21:
        if (r1.b() == false) goto L23;
        return 1;
    L23:
        return 2;
    L28:
        return -1;
    }

    @JvmStatic
    public static final int h(@Nullable String r10) {
        int r1 = 1;
        if (com.yy.base.utils.g.d() == false) goto L6;
        return 1;
    L6:
        if (com.yy.base.utils.g.e() == false) goto L8;
    L11:
        int r0 = d1.l("debug_unity_mul_process", 0);
        if (r0 == 1) goto L16;
        if (r0 == 2) goto L15;
    L14:
        int r2 = -1;
    L17:
        if (r10 != null) goto L19;
    L22:
        boolean r5 = true;
    L23:
        if (r5 == false) goto L25;
        return 1;
    L25:
        if (r2 != (-1)) goto L73;
        d r3 = a;
        boolean r6 = r3.e(r10);
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_PROCESS_CONFIG);
        Integer r8 = null;
        if ((r7 instanceof q4) == false) goto L29;
        q4 r9 = (q4) r7;
    L30:
        if (r9 == null) goto L32;
        q4.b r11 = r9.a();
    L33:
        if (r11 == null) goto L35;
        boolean r12 = Intrinsics.c(r11.i(), Boolean.FALSE);
    L36:
        if (r12 == false) goto L39;
        if (r6 == true) goto L39;
        return 1;
    L39:
        int r13 = r3.f(r11, r10, r6);
        if (r13 != (-1)) goto L72;
        if (r11 == null) goto L43;
        int r4 = r11.d();
    L45:
        if (r3.c(r4) == true) goto L47;
        return 1;
    L47:
        if (r11 == null) goto L58;
        List<q4.c> r14 = r11.f();
        if (r14 == null) goto L58;
        Iterator<T> r15 = r14.iterator();
    L52:
        if (r15.hasNext() == false) goto L56;
        Object r16 = r15.next();
        if (Intrinsics.c(((q4.c) r16).a(), r10) == false) goto L52;
    L57:
        q4.c r17 = (q4.c) r16;
    L59:
        if (r17 != null) goto L61;
        if (r6 == false) goto L67;
        if (r11 == null) goto L69;
        r8 = Integer.valueOf(r11.b());
    L69:
        if (r8 == null) goto L71;
        r1 = r8.intValue();
    L71:
        r2 = r1;
        goto L73
    L67:
        if (r11 == null) goto L69;
        r8 = r11.a();
        goto L69
    L61:
        if (r17.b() == true) goto L71;
        r1 = 2;
        goto L71
    L56:
        r16 = null;
    L58:
        r17 = null;
        goto L59
    L43:
        r4 = 2;
        goto L45
    L72:
        r2 = r13;
        goto L73
    L35:
        r12 = false;
        goto L36
    L32:
        r11 = null;
        goto L33
    L29:
        r9 = null;
    L73:
        m.l("GameProcessSelector", "startGame: " + r10 + " and useMainProcess: " + r2, new Object[0]);
        return r2;
    L19:
        if (r10.length() == 0) goto L22;
        r5 = false;
        goto L23
    L15:
        r2 = 2;
        goto L17
    L16:
        r2 = 1;
        goto L17
    L8:
        if (com.yy.base.env.m.e == true) goto L11;
        if (com.yy.base.utils.g.d() == false) goto L14;
        goto L11
    }

    public final void a(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        int r1 = 1;
        if (com.yy.base.utils.g.e() == true) goto L9;
        if (com.yy.base.env.m.e == true) goto L9;
        if (com.yy.base.utils.g.d() == true) goto L9;
    L12:
        if (com.yy.base.g.t == true) goto L14;
        return;
    L14:
        if (d() == true) goto L16;
        return;
    L16:
        if (com.yy.base.g.a() != 3) goto L18;
        r1 = d1.l("game_server_keep_alive_count", 2);
    L18:
        GameServiceManager.a.i(r5, r1, d1.g("game_process_watch_dog_switch", false));
        return;
    L9:
        if (d1.l("debug_unity_mul_process", 0) != 1) goto L12;
    }

    public final boolean b() {
        if (com.yy.base.utils.g.e() == false) goto L5;
    L8:
        int r0 = d1.l("debug_unity_mul_process", 0);
        if (r0 == 1) goto L66;
        if (r0 == 2) goto L65;
    L11:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_PROCESS_CONFIG);
        Object r5 = null;
        if ((r1 instanceof q4) == false) goto L14;
        q4 r2 = (q4) r1;
    L15:
        if (r2 == null) goto L17;
        q4.b r3 = r2.a();
    L18:
        if (r3 == null) goto L41;
        Map<String, q4.d> r4 = r3.c();
        if (r4 == null) goto L41;
        q4.d r6 = r4.get(String.valueOf(com.yy.base.g.a()));
        if (r6 == null) goto L41;
        if (r6.b() != 2) goto L26;
        boolean r7 = true;
    L27:
        List<q4.c> r8 = r6.c();
        if (r8 == null) goto L37;
        Iterator<T> r9 = r8.iterator();
    L31:
        if (r9.hasNext() == false) goto L35;
        Object r10 = r9.next();
        if (((q4.c) r10).b() == false) goto L31;
    L36:
        q4.c r11 = (q4.c) r10;
    L38:
        if (r11 != null) goto L41;
        if (r7 == false) goto L41;
        return true;
    L35:
        r10 = null;
        goto L36
    L37:
        r11 = null;
        goto L38
    L26:
        r7 = false;
    L41:
        if (r3 == null) goto L43;
        int r12 = r3.d();
    L45:
        if (c(r12) == true) goto L47;
        return false;
    L47:
        if (r3 != null) goto L49;
    L64:
        return false;
    L49:
        if (r3.b() != 2) goto L51;
        boolean r13 = true;
    L52:
        List<q4.c> r14 = r3.f();
        if (r14 == null) goto L61;
        Iterator<T> r15 = r14.iterator();
    L56:
        if (r15.hasNext() == false) goto L60;
        Object r16 = r15.next();
        if (((q4.c) r16).b() == false) goto L56;
        r5 = r16;
    L60:
        r5 = (q4.c) r5;
    L61:
        if (r5 != null) goto L64;
        if (r13 == false) goto L64;
        return true;
    L51:
        r13 = false;
        goto L52
    L43:
        r12 = 2;
        goto L45
    L17:
        r3 = null;
        goto L18
    L14:
        r2 = null;
        goto L15
    L65:
        return true;
    L66:
        return false;
    L5:
        if (com.yy.base.env.m.e == true) goto L8;
        if (com.yy.base.utils.g.d() == false) goto L11;
        goto L8
    }

    public final void g() {
        GameServiceManager.a.o();
    }
}
