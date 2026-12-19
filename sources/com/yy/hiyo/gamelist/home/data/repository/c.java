package com.yy.hiyo.gamelist.home.data.repository;

import com.yy.base.utils.d1;
import com.yy.base.utils.m;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.s;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.j;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlin.ranges.IntRange;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static final IntRange b = null;

    @NotNull
    private static final ArrayList<d> c = null;

    @NotNull
    private static final TabTypeEnum[] d = null;

    @NotNull
    private static final TabTypeEnum[] e = null;

    @NotNull
    private static final TabTypeEnum[] f = null;
    private static int g;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d((Integer) ((Triple) r1).getSecond(), (Integer) ((Triple) r2).getSecond());
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d((Integer) ((Pair) r2).getSecond(), (Integer) ((Pair) r1).getSecond());
        }
    }

    static {
        c r0 = new c();
        a = r0;
        b = new IntRange(0, 6);
        c = new ArrayList();
        d = new TabTypeEnum[]{TabTypeEnum.TabHot_3_19, TabTypeEnum.TabNewbieMustPlay_3_19, TabTypeEnum.TabNewbieMustPlay, TabTypeEnum.TabHot};
        e = new TabTypeEnum[]{TabTypeEnum.TabBBSInvitation, TabTypeEnum.TabTalkTopicTag};
        f = new TabTypeEnum[]{TabTypeEnum.TabRoomTab, TabTypeEnum.TabRoomList, TabTypeEnum.TabRoomGameSlider, TabTypeEnum.TabRoomGames};
        g = (int) (System.currentTimeMillis() / m.a);
        r0.g();
    }

    private c() {
    }

    private final d a() {
        ArrayList<d> r0 = c;
        if (r0.size() > 0) goto L5;
        return null;
    L5:
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        r1.add(a.f(g, (d) r2.next()));
        goto L7
    L9:
        ArrayList r3 = new ArrayList();
        Iterator r4 = r1.iterator();
    L11:
        if (r4.hasNext() == false) goto L15;
        Object r5 = r4.next();
        if (((Boolean) ((Triple) r5).getThird()).booleanValue() == false) goto L11;
        r3.add(r5);
        goto L11
    L15:
        ArrayList r6 = new ArrayList(r.w(r3, 10));
        Iterator r7 = r3.iterator();
    L17:
        if (r7.hasNext() == false) goto L19;
        Triple r8 = (Triple) r7.next();
        r6.add(((d) r8.getFirst()).b() + ", " + ((Number) r8.getSecond()).intValue());
        goto L17
    L19:
        Triple r9 = (Triple) r.j0(r.J0(r3, new a()));
        if (r9 != null) goto L22;
        return null;
    L22:
        return (d) r9.getFirst();
    }

    private final String b(int r3, d r4) {
        return "home_module_score_{" + r3 + "}_" + r4.a();
    }

    private final int c(int r5, d r6) {
        IntRange r0 = b;
        int r1 = r0.d();
        int r2 = r0.e();
        int r3 = 0;
        if (r1 > r2) goto L8;
    L4:
        r3 = r3 + l(r5 - r1, r6);
        if (r1 == r2) goto L8;
        r1 = r1 + 1;
    L8:
        if (r3 < 5) goto L14;
        if (f(r5, r6).getThird().booleanValue() == true) goto L16;
        n(r5, r6);
    L16:
        return r6.c() + 10;
    L14:
        return r6.c();
    }

    private final d e(int r4) {
        Iterator<T> r0 = c.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        d r1 = (d) r0.next();
        if (r1.a() != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    private final Triple<d, Integer, Boolean> f(int r5, d r6) {
        IntRange r0 = b;
        int r1 = r0.d();
        int r2 = r0.e();
        if (r1 > r2) goto L11;
    L4:
        int r3 = r5 - r1;
        if (j(r3, r6) == true) goto L7;
        if (r1 == r2) goto L11;
        r1 = r1 + 1;
        goto L4
    L7:
        return new Triple(r6, Integer.valueOf(r3), Boolean.TRUE);
    L11:
        return new Triple(r6, 0, Boolean.FALSE);
    }

    private final void g() {
        h(d1.p("home_module_sort_score", null));
    }

    private final void h(String r9) {
        if (r9 == null) goto L22;
        ArrayList<d> r4 = c;     // Catch: Exception -> L17
        r4.clear();     // Catch: Exception -> L17
        JSONObject r10 = com.yy.base.utils.json.a.f(r9);     // Catch: Exception -> L17
        if (r10.has("GAME") == false) goto L8;
        int r5 = r10.optInt("GAME");     // Catch: Exception -> L17
        r4.add(new d(TabTypeEnum.TabHot.getValue(), r5, "GAME"));     // Catch: Exception -> L17
    L8:
        if (r10.has("BBS") == false) goto L11;
        int r3 = r10.optInt("BBS");     // Catch: Exception -> L17
        r4.add(new d(TabTypeEnum.TabBBSInvitation.getValue(), r3, "BBS"));     // Catch: Exception -> L17
    L11:
        if (r10.has("COIN") == false) goto L14;
        int r2 = r10.optInt("COIN");     // Catch: Exception -> L17
        r4.add(new d(TabTypeEnum.TabGoldcoin.getValue(), r2, "COIN"));     // Catch: Exception -> L17
    L14:
        if (r10.has("CHANNEL") == false) goto L23;
        int r11 = r10.optInt("CHANNEL");     // Catch: Exception -> L17
        r4.add(new d(TabTypeEnum.TabRoomList.getValue(), r11, "CHANNEL"));     // Catch: Exception -> L17
        return;
    L23:
        return;
    L17:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private final boolean j(int r4, d r5) {
        return s.b.getBoolean("has_full_" + b(r4, r5), false);
    }

    private final int l(int r4, d r5) {
        return s.b.getInt("score_" + b(r4, r5), 0);
    }

    private final void m(int r4, d r5) {
        s.b.putInt("score_" + b(r4, r5), 1);
    }

    private final void n(int r3, d r4) {
        s.b.putBoolean("has_full_" + b(g, r4), true);
    }

    @NotNull
    public final Map<Integer, Integer> d() {
        ArrayList<d> r0 = c;
        if (r0.size() <= 0) goto L5;
        d r1 = a();
        ArrayList r2 = new ArrayList(r.w(r0, 10));
        Iterator<T> r3 = r0.iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        d r4 = (d) r3.next();
        r2.add(new Pair(r4, Integer.valueOf(a.c(g, r4))));
        goto L8
    L10:
        ArrayList r5 = new ArrayList();
        Iterator r6 = r2.iterator();
    L12:
        if (r6.hasNext() == false) goto L16;
        Object r7 = r6.next();
        if ((!Intrinsics.c(((Pair) r7).getFirst(), r1)) == false) goto L12;
        r5.add(r7);
        goto L12
    L16:
        List r8 = r.J0(r5, new b());
        ArrayList r9 = new ArrayList(r.w(r8, 10));
        int r10 = 0;
        Iterator r11 = r8.iterator();
    L18:
        if (r11.hasNext() == false) goto L23;
        Object r12 = r11.next();
        int r13 = r10 + 1;
        if (r10 >= 0) goto L22;
        r.v();
    L22:
        r9.add(o.a(Integer.valueOf(((d) ((Pair) r12).getFirst()).a()), Integer.valueOf((r8.size() - r10) + (4 - c.size()))));
        r10 = r13;
        goto L18
    L23:
        Map<Integer, Integer> r14 = j0.A(j0.t(r9));
        if (r1 == null) goto L26;
        r14.put(Integer.valueOf(r1.a()), 4);
    L26:
        return r14;
    L5:
        return new HashMap();
    }

    public final synchronized void i(@Nullable List<TabStatic> r6) {
        monitor-enter(this);
        ArrayList<d> r0 = c;     // Catch: Throwable -> L38
        int r2 = 4;
        if (r0.size() != 4) goto L8;
        monitor-exit(this);
        return;
    L8:
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L38
        if (r0.size() <= 0) goto L14;
        Iterator<T> r3 = r0.iterator();     // Catch: Throwable -> L38
    L12:
        if (r3.hasNext() == false) goto L14;
        d r4 = (d) r3.next();     // Catch: Throwable -> L38
        r2 = r2 - 1;     // Catch: Throwable -> L38
        r1.put(r4.b(), r4.c());     // Catch: Throwable -> L38
    L14:
        if (r6 == null) goto L35;
        Iterator<T> r7 = r6.iterator();     // Catch: Throwable -> L38
    L17:
        if (r7.hasNext() == false) goto L35;
        TabStatic r5 = (TabStatic) r7.next();     // Catch: Throwable -> L38
        if (j.B(e, r5.TabType) == false) goto L22;
        String r8 = "BBS";
    L31:
        if (r8 == null) goto L17;
        if (r1.has(r8) == true) goto L17;
        r1.put(r8, r2);     // Catch: Throwable -> L38
        r2 = r2 - 1;     // Catch: Throwable -> L38
        goto L17
    L22:
        if (j.B(f, r5.TabType) == false) goto L25;
        r8 = "CHANNEL";
        goto L31
    L25:
        if (j.B(d, r5.TabType) == false) goto L27;
        r8 = "GAME";
        goto L31
    L27:
        Boolean r9 = r5.IsGold;     // Catch: Throwable -> L38
        Intrinsics.checkNotNullExpressionValue(r9, "item.IsGold");     // Catch: Throwable -> L38
        if (r9.booleanValue() == false) goto L30;
        r8 = "COIN";
        goto L31
    L30:
        r8 = null;
    L35:
        d1.y("home_module_sort_score", r1.toString());     // Catch: Throwable -> L38
        g();     // Catch: Throwable -> L38
        monitor-exit(this);
        return;
    L38:
        th = move-exception;
        throw th;
    }

    public final void k(@NotNull AModuleData r5) {
        Intrinsics.checkNotNullParameter(r5, "module");
        if (j.B(e, r5.typeEnum) == false) goto L7;
        TabTypeEnum r6 = TabTypeEnum.TabBBSInvitation;
    L5:
        d r7 = e(r6.getValue());
        if (r7 == null) goto L19;
        int r1 = (int) (System.currentTimeMillis() / m.a);
        g = r1;
        a.m(r1, r7);
        return;
    L19:
        return;
    L7:
        if (r5.isGold == false) goto L10;
        r6 = TabTypeEnum.TabGoldcoin;
        goto L5
    L10:
        if (j.B(f, r5.typeEnum) == false) goto L13;
        r6 = TabTypeEnum.TabRoomList;
        goto L5
    L13:
        if (j.B(d, r5.typeEnum) == false) goto L18;
        r6 = TabTypeEnum.TabHot;
        goto L5
    }
}
