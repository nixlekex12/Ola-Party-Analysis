package com.yy.hiyo.channel;

import androidx.lifecycle.LiveData;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelListLocalStatHelper {

    @NotNull
    public static final ChannelListLocalStatHelper a = null;

    @NotNull
    private static final ConcurrentHashMap<Integer, List<z2>> b = null;
    private static boolean c;

    @NotNull
    private static final kotlin.j d = null;

    @NotNull
    private static final kotlin.j e = null;

    @NotNull
    private static final kotlin.j f = null;

    @NotNull
    private static final kotlin.j g = null;

    static {
        ChannelListLocalStatHelper r0 = new ChannelListLocalStatHelper();
        a = r0;
        b = new ConcurrentHashMap();
        d = kotlin.k.b(ChannelListLocalStatHelper$mJsonType$2.INSTANCE);
        e = kotlin.k.b(ChannelListLocalStatHelper$loadingTask$2.INSTANCE);
        f = kotlin.k.b(ChannelListLocalStatHelper$writingTask$2.INSTANCE);
        g = kotlin.k.b(ChannelListLocalStatHelper$userFavTabTypeLiveData$2.INSTANCE);
        r0.j();
    }

    private ChannelListLocalStatHelper() {
    }

    public static final /* synthetic */ void a(ChannelListLocalStatHelper r0) {
        r0.k();
    }

    public static final /* synthetic */ void b(ChannelListLocalStatHelper r0) {
        r0.r();
    }

    private final Integer c() {
        com.yy.appbase.abtest.i r0 = com.yy.appbase.abtest.newab.d.D.getTest();
        boolean r2 = true;
        if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.f) == false) goto L41;
        ConcurrentHashMap<Integer, List<z2>> r1 = b;
        ArrayList r3 = new ArrayList(r1.size());
        Iterator<Map.Entry<Integer, List<z2>>> r4 = r1.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L16;
        Iterator<T> r6 = r4.next().getValue().iterator();
        if (r6.hasNext() == false) goto L15;
        Object r7 = r6.next();
    L11:
        if (r6.hasNext() == false) goto L13;
        z2 r8 = (z2) r6.next();
        z2 r9 = (z2) r7;
        r9.e(r9.b() + r8.b());
        r9.f(r9.c() + r8.c());
        r7 = r9;
        goto L11
    L13:
        r3.add((z2) r7);
        goto L6
    L15:
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    L16:
        Iterator r5 = r3.iterator();
        if (r5.hasNext() == true) goto L19;
        Object r10 = null;
    L28:
        z2 r11 = (z2) r10;
        if (r11 != null) goto L31;
        return null;
    L31:
        if (r11.b() >= 2) goto L34;
        r2 = false;
    L34:
        if (r2 == true) goto L37;
        r11 = null;
    L37:
        if (r11 == null) goto L88;
        int r12 = r11.d();
    L89:
        return Integer.valueOf(r12);
    L88:
        return null;
    L19:
        r10 = r5.next();
        if (r5.hasNext() == false) goto L28;
        int r13 = ((z2) r10).b();
    L23:
        Object r14 = r5.next();
        int r15 = ((z2) r14).b();
        if (r13 >= r15) goto L27;
        r10 = r14;
        r13 = r15;
    L27:
        if (r5.hasNext() == true) goto L23;
    L41:
        if (Intrinsics.c(r0, com.yy.appbase.abtest.newab.a.g) == false) goto L90;
        ConcurrentHashMap<Integer, List<z2>> r16 = b;
        ArrayList r17 = new ArrayList(r16.size());
        Iterator<Map.Entry<Integer, List<z2>>> r18 = r16.entrySet().iterator();
    L44:
        if (r18.hasNext() == false) goto L54;
        Iterator<T> r19 = r18.next().getValue().iterator();
        if (r19.hasNext() == false) goto L53;
        Object r20 = r19.next();
    L49:
        if (r19.hasNext() == false) goto L51;
        z2 r21 = (z2) r19.next();
        z2 r22 = (z2) r20;
        r22.e(r22.b() + r21.b());
        r22.f(r22.c() + r21.c());
        r20 = r22;
        goto L49
    L51:
        r17.add((z2) r20);
        goto L44
    L53:
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    L54:
        Iterator r23 = r17.iterator();
        if (r23.hasNext() == true) goto L57;
        Object r24 = null;
    L66:
        z2 r25 = (z2) r24;
        if (r25 != null) goto L69;
        return null;
    L69:
        if (r25.c() >= 3) goto L72;
        r2 = false;
    L72:
        if (r2 == true) goto L75;
        r25 = null;
    L75:
        if (r25 == null) goto L92;
        r12 = r25.d();
        goto L89
    L92:
        return null;
    L57:
        r24 = r23.next();
        if (r23.hasNext() == false) goto L66;
        int r26 = ((z2) r24).c();
    L61:
        Object r27 = r23.next();
        int r28 = ((z2) r27).c();
        if (r26 >= r28) goto L65;
        r24 = r27;
        r26 = r28;
    L65:
        if (r23.hasNext() == true) goto L61;
    L90:
        return null;
    }

    private final Runnable d() {
        return (Runnable) e.getValue();
    }

    private final Type e() {
        Object r0 = d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mJsonType>(...)");
        return (Type) r0;
    }

    private final String f() {
        return com.yy.base.utils.w1.H().getAbsolutePath() + "/channel/ChannelListLocalStat.txt";
    }

    private final androidx.lifecycle.t<Integer> h() {
        return (androidx.lifecycle.t) g.getValue();
    }

    private final Runnable i() {
        return (Runnable) f.getValue();
    }

    private final void j() {
        if (c == false) goto L5;
        return;
    L5:
        c = true;
        com.yy.base.taskexecutor.u.q(d());
    }

    private final void k() {
        File r0 = new File(f());
        if (r0.exists() == false) goto L24;
        List r1 = (List) com.yy.base.utils.json.a.h(r0.getAbsolutePath(), e());
        String r2 = com.yy.base.utils.m.b(System.currentTimeMillis() - (((long) 8) * com.yy.base.utils.m.a), "yyyyMMdd");
        if (r1 == null) goto L24;
        ArrayList r3 = new ArrayList();
        Iterator r4 = r1.iterator();
    L8:
        if (r4.hasNext() == false) goto L17;
        Object r5 = r4.next();
        z2 r6 = (z2) r5;
        if (r6.a() == null) goto L14;
        String r7 = r6.a();
        Intrinsics.checkNotNullExpressionValue(r2, "minDate");
        if (r7.compareTo(r2) <= 0) goto L14;
        boolean r8 = true;
    L15:
        if (r8 == false) goto L8;
        r3.add(r5);
    L14:
        r8 = false;
        goto L15
    L17:
        Iterator r9 = r3.iterator();
    L19:
        if (r9.hasNext() == false) goto L24;
        z2 r10 = (z2) r9.next();
        ConcurrentHashMap<Integer, List<z2>> r11 = b;
        List<z2> r12 = r11.get(Integer.valueOf(r10.d()));
        if (r12 != null) goto L23;
        r12 = new ArrayList();
    L23:
        r12.add(r10);
        r11.put(Integer.valueOf(r10.d()), r12);
    L24:
        h().n(c());
        com.yy.base.logger.m.l("ChannelListLocalStatHelper", "loadDataInner " + b, new Object[0]);
    }

    private final int p(int r2) {
        if (r2 != 11) goto L6;
        return 10;
    L6:
        if (r2 != 12) goto L8;
    L17:
        return 2;
    L8:
        if (r2 >= 100) goto L17;
        if (r2 != 13) goto L14;
        return 9;
    L14:
        if (r2 != 14) goto L16;
        return 5;
    L16:
        return 8;
    }

    private final void q() {
        com.yy.base.taskexecutor.u.A().b(i());
        com.yy.base.taskexecutor.u.A().execute(i(), 5000);
    }

    private final void r() {
        ConcurrentHashMap<Integer, List<z2>> r0 = b;
        ArrayList r1 = new ArrayList();
        Iterator<Map.Entry<Integer, List<z2>>> r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r.A(r1, r2.next().getValue());
        goto L4
    L6:
        com.yy.base.logger.m.l("ChannelListLocalStatHelper", "writeDataInner " + r1, new Object[0]);
        com.yy.base.utils.json.a.q(f(), r1, e());
    }

    @NotNull
    public final LiveData<Integer> g() {
        j();
        return h();
    }

    public final void l(int r7) {
        com.yy.base.logger.m.l("ChannelListLocalStatHelper", "onRoomEnter pluginType[" + r7 + "] ", new Object[0]);
        int r8 = p(r7);
        String r0 = com.yy.base.utils.m.b(System.currentTimeMillis(), "yyyyMMdd");
        List<z2> r2 = b.get(Integer.valueOf(r8));
        if (r2 != null) goto L5;
        r2 = new ArrayList();
    L5:
        Iterator<T> r3 = r2.iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        Object r4 = r3.next();
        if (Intrinsics.c(((z2) r4).a(), r0) == false) goto L7;
    L12:
        z2 r5 = (z2) r4;
        if (r5 != null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r0, "date");
        r5 = new z2(r8, r0, 0, 0);
        r2.add(r5);
    L15:
        r5.f(r5.c() + 1);
        b.put(Integer.valueOf(r8), r2);
        q();
        return;
    L11:
        r4 = null;
        goto L12
    }

    public final void m(int r2) {
        com.yy.base.utils.d1.w("key_last_tab_type_enter_room", r2);
    }

    public final void n(int r2) {
        com.yy.base.utils.d1.w("key_last_tab_type_stay_room", r2);
    }

    public final void o(int r8) {
        if (r8 != 1) goto L5;
        return;
    L5:
        if (r8 == 11) goto L25;
        com.yy.base.logger.m.l("ChannelListLocalStatHelper", "onTabClick tabType[" + r8 + "] ", new Object[0]);
        String r1 = com.yy.base.utils.m.b(System.currentTimeMillis(), "yyyyMMdd");
        List<z2> r3 = b.get(Integer.valueOf(r8));
        if (r3 != null) goto L9;
        r3 = new ArrayList();
    L9:
        Iterator<T> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L15;
        Object r5 = r4.next();
        if (Intrinsics.c(((z2) r5).a(), r1) == false) goto L11;
    L16:
        z2 r6 = (z2) r5;
        if (r6 != null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r1, "date");
        r6 = new z2(r8, r1, 0, 0);
        r3.add(r6);
    L19:
        r6.e(r6.b() + 1);
        b.put(Integer.valueOf(r8), r3);
        q();
        return;
    L15:
        r5 = null;
        goto L16
    }
}
