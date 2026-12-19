package com.yy.hiyo.gamelist.home.statistics;

import android.text.format.DateUtils;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.rec.srv.home.RefreshRecParam;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ForYouModuleDataStatistic {

    @NotNull
    public static final ForYouModuleDataStatistic a = null;

    @NotNull
    private static final kotlin.j b = null;

    @NotNull
    private static final ArrayList<e> c = null;
    private static boolean d;

    @NotNull
    private static final Runnable e = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ File a;

        public a(File r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List r0 = (List) com.yy.base.utils.json.a.h(this.a.getAbsolutePath(), ForYouModuleDataStatistic.d(ForYouModuleDataStatistic.a));
            if (r0 == null) goto L5;
            ForYouModuleDataStatistic.c().clear();
            ForYouModuleDataStatistic.c().addAll(r0);
        L5:
            ForYouModuleDataStatistic.e(true);
        }
    }

    static {
        ForYouModuleDataStatistic r0 = new ForYouModuleDataStatistic();
        a = r0;
        b = k.b(ForYouModuleDataStatistic$mJsonType$2.INSTANCE);
        c = new ArrayList();
        File r1 = new File(r0.h("latest"));
        if (r1.exists() == false) goto L15;
        Calendar r2 = Calendar.getInstance();
        boolean r3 = true;
        if (DateUtils.isToday(r1.lastModified()) == false) goto L10;
        r2.setTime(new Date(r1.lastModified()));
        if (r2.get(11) > 3) goto L13;
    L12:
        r3 = false;
    L13:
        if (r3 == false) goto L15;
        com.yy.weight.extensions.a.C2724a r4 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r1), 0, r4.a());
        goto L15
    L10:
        if (r2.get(11) >= 3) goto L12;
    L15:
        e = new c();
    }

    private ForYouModuleDataStatistic() {
    }

    public static /* synthetic */ void a(String r0, List r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void b() {
        n();
    }

    public static final /* synthetic */ ArrayList c() {
        return c;
    }

    public static final /* synthetic */ Type d(ForYouModuleDataStatistic r0) {
        return r0.g();
    }

    public static final /* synthetic */ void e(boolean r0) {
        d = r0;
    }

    private final boolean f(TabTypeEnum r2) {
        if (r2 != TabTypeEnum.TabHot_3_19) goto L5;
    L8:
        return true;
    L5:
        if (r2 == TabTypeEnum.TabNewbieMustPlay_3_19) goto L8;
        return false;
    }

    private final Type g() {
        Object r0 = b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mJsonType>(...)");
        return (Type) r0;
    }

    private final String h(String r3) {
        return w1.H().getAbsolutePath() + "/home/ForYouStatistic_" + r3 + ".txt";
    }

    private final void l(final String r2, final List<e> r3) {
        if (r3 == null) goto L5;
        u.q(new d(r2, r3));
        return;
    }

    private static final void m(String r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "$type");
        ForYouModuleDataStatistic r0 = a;
        com.yy.base.utils.json.a.q(r0.h(r1), r2, r0.g());
    }

    private static final void n() {
        a.l("latest", c);
    }

    @NotNull
    public final RefreshRecParam i() {
        RefreshRecParam.Builder r0 = new RefreshRecParam.Builder();
        File r1 = new File(h("cooling"));
        if (r1.exists() == false) goto L10;
        if ((System.currentTimeMillis() - r1.lastModified()) >= 600000) goto L10;
        if ((System.currentTimeMillis() - r1.lastModified()) <= 0) goto L10;
        List<e> r2 = (List) com.yy.base.utils.json.a.h(r1.getAbsolutePath(), g());
    L13:
        HashMap r3 = new HashMap();
        HashMap r4 = new HashMap();
        if (r2 == null) goto L19;
        Iterator<T> r5 = r2.iterator();
    L17:
        if (r5.hasNext() == false) goto L19;
        e r6 = (e) r5.next();
        r3.put(r6.b(), Integer.valueOf(r6.c()));
        r4.put(r6.b(), Integer.valueOf(r6.a()));
    L19:
        r0.GameShowTimes = r3;
        r0.GameClickTimes = r4;
        RefreshRecParam r7 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r7, "builder.build()");
        return r7;
    L10:
        if (new File(h("latest")).exists() == false) goto L12;
        r2 = c;
        l("cooling", r2);
        goto L13
    L12:
        r2 = null;
        goto L13
    }

    public final void j(@Nullable AItemData r5) {
        if (d == true) goto L5;
        return;
    L5:
        Object r0 = null;
        if (r5 == null) goto L10;
        AModuleData r1 = r5.moduleData;
        if (r1 == null) goto L10;
        TabTypeEnum r2 = r1.typeEnum;
    L12:
        if (f(r2) == true) goto L14;
        return;
    L14:
        Intrinsics.e(r5);
        String r6 = r5.itemId;
        Iterator<T> r3 = c.iterator();
    L16:
        if (r3.hasNext() == false) goto L20;
        Object r4 = r3.next();
        if (Intrinsics.c(((e) r4).b(), r6) == false) goto L16;
        r0 = r4;
    L20:
        e r7 = (e) r0;
        if (r7 != null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r6, "gid");
        r7 = new e(r6);
        c.add(r7);
    L23:
        r7.d(r7.a() + 1);
        l("latest", c);
        return;
    L10:
        r2 = null;
        goto L12
    }

    public final void k(@Nullable AItemData r5) {
        if (d == true) goto L5;
        return;
    L5:
        Object r0 = null;
        if (r5 == null) goto L10;
        AModuleData r1 = r5.moduleData;
        if (r1 == null) goto L10;
        TabTypeEnum r2 = r1.typeEnum;
    L12:
        if (f(r2) == true) goto L14;
        return;
    L14:
        Intrinsics.e(r5);
        String r6 = r5.itemId;
        Iterator<T> r3 = c.iterator();
    L16:
        if (r3.hasNext() == false) goto L20;
        Object r4 = r3.next();
        if (Intrinsics.c(((e) r4).b(), r6) == false) goto L16;
        r0 = r4;
    L20:
        e r7 = (e) r0;
        if (r7 != null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r6, "gid");
        r7 = new e(r6);
        c.add(r7);
    L23:
        r7.e(r7.c() + 1);
        Runnable r8 = e;
        u.Z(r8);
        u.r(r8, 1000);
        return;
    L10:
        r2 = null;
        goto L12
    }
}
