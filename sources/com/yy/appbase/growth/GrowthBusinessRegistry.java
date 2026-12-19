package com.yy.appbase.growth;

import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class GrowthBusinessRegistry {

    @NotNull
    public static final GrowthBusinessRegistry a = null;

    @NotNull
    private static final HashMap<String, Pair<int[], int[]>> b = null;

    @NotNull
    private static final HashMap<String, Boolean> c = null;

    static {
        GrowthBusinessRegistry r0 = new GrowthBusinessRegistry();
        a = r0;
        b = new HashMap();
        c = new HashMap();
        r0.f(new String[]{"com.yy.hiyo.login.growth.generated.GrowthExperimentHelper", "com.yy.hiyo.channel.growth.generated.GrowthExperimentHelper", "com.yy.hiyo.coins.growth.generated.GrowthExperimentHelper", "com.yy.game.growth.generated.GrowthExperimentHelper", "com.yy.hiyo.game.framework.growth.generated.GrowthExperimentHelper", "com.yy.hiyo.camera.growth.generated.GrowthExperimentHelper", "com.yy.hiyo.gamelist.growth.generated.GrowthExperimentHelper", "com.yy.hiyo.channel.module.recommend.growth.generated.GrowthExperimentHelper", "com.yy.hiyo.growth.generated.GrowthExperimentHelper"});
    }

    private GrowthBusinessRegistry() {
    }

    public static /* synthetic */ GrowthExperimentController a(com.yy.framework.core.m r0) {
        return e(r0);
    }

    private final void b(Set<Integer> r7, Set<Integer> r8) {
        Iterator<Map.Entry<String, Pair<int[], int[]>>> r0 = b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L18;
        Map.Entry<String, Pair<int[], int[]>> r1 = r0.next();
        String r2 = r1.getKey();
        Pair<int[], int[]> r3 = r1.getValue();
        boolean r4 = false;
        com.yy.base.logger.m.l("GrowthBusinessRegistry", "getTargetSubscribeIds name: " + r2 + ", msgIds: " + ((int[]) r3.first).length + ", notificationIds: " + ((int[]) r3.second).length, new Object[0]);
        Object r5 = r3.first;
        Intrinsics.checkNotNullExpressionValue(r5, "pair.first");
        if (((int[]) r5).length != 0) goto L8;
        boolean r6 = true;
    L10:
        if ((!r6) == false) goto L12;
        Object r9 = r3.first;
        Intrinsics.checkNotNullExpressionValue(r9, "pair.first");
        r.B(r7, kotlin.collections.j.u((int[]) r9));
    L12:
        Object r10 = r3.second;
        Intrinsics.checkNotNullExpressionValue(r10, "pair.second");
        if (((int[]) r10).length != 0) goto L16;
        r4 = true;
    L16:
        if ((!r4) == false) goto L4;
        Object r11 = r3.second;
        Intrinsics.checkNotNullExpressionValue(r11, "pair.second");
        r.B(r8, kotlin.collections.j.u((int[]) r11));
        goto L4
    L8:
        r6 = false;
        goto L10
    }

    private static final GrowthExperimentController e(com.yy.framework.core.m r3) {
        com.yy.base.logger.m.l("GrowthBusinessRegistry", "init GrowthExperimentController", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r3, "env");
        return new GrowthExperimentController(r3, b);
    }

    private final void f(String[] r8) {
        if (r8 != null) goto L5;
    L23:
        com.yy.base.logger.m.d("GrowthBusinessRegistry", "setGeneratedFile error, files is null or empty", new Object[0]);
        return;
    L5:
        if (r8.length != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == true) goto L23;
        Iterator r9 = kotlin.jvm.internal.h.a(r8);
    L12:
        if (r9.hasNext() == false) goto L22;
        String r3 = (String) r9.next();
        HashMap<String, Boolean> r4 = c;
        Boolean r5 = r4.get(r3);
        Boolean r6 = Boolean.TRUE;
        if (Intrinsics.c(r5, r6) == true) goto L12;
        Object r7 = Class.forName(r3).newInstance();     // Catch: Exception -> L20
        if ((r7 instanceof p) == false) goto L18;
        ((p) r7).a(b);     // Catch: Exception -> L20
    L18:
        r4.put(r3, r6);     // Catch: Exception -> L20
    L20:
        e = move-exception;
        com.yy.base.logger.m.c("GrowthBusinessRegistry", "init " + r3 + " error", e, new Object[0]);
        goto L12
    L22:
        return;
    L7:
        r2 = false;
        goto L8
    }

    public final void c() {
        com.yy.base.logger.m.l("GrowthBusinessRegistry", "prepare", new Object[0]);
    }

    public final void d(@NotNull com.yy.framework.core.r r5) {
        Intrinsics.checkNotNullParameter(r5, "register");
        com.yy.base.logger.m.l("GrowthBusinessRegistry", "registerGrowthExperimentController with register, map: " + b.size(), new Object[0]);
        LinkedHashSet r1 = new LinkedHashSet();
        LinkedHashSet r2 = new LinkedHashSet();
        r2.add(Integer.valueOf(com.yy.framework.core.e.g));
        r2.add(Integer.valueOf(com.yy.framework.core.e.r));
        b(r1, r2);
        int[] r3 = r.T0(r1);
        int[] r4 = r.T0(r2);
        r5.I(r.e(GrowthExperimentController.class));
        r5.a0(r3, r4, GrowthExperimentController.class, new g());
    }
}
