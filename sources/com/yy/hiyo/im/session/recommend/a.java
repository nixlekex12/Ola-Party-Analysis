package com.yy.hiyo.im.session.recommend;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.logger.m;
import com.yy.base.utils.g1;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final SharedPreferences b = null;
    private static boolean c;
    private static boolean d;

    static {
        a r0 = new a();
        a = r0;
        g1 r1 = g1.a;
        Context r2 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
        b = r1.e(r2, "im_room_recommend", 0);
        r0.a();
    }

    private a() {
    }

    private final void a() {
        Map<String, ?> r0 = b.getAll();
        Intrinsics.checkNotNullExpressionValue(r0, "sp.all");
        Iterator<Map.Entry<String, ?>> r1 = r0.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        Map.Entry<String, ?> r2 = r1.next();
        String r3 = r2.getKey();
        Intrinsics.checkNotNullExpressionValue(r3, "mutableEntry.key");
        Long r4 = kotlin.text.h.p(r3);
        if (r4 == null) goto L8;
        long r5 = r4.longValue();
    L10:
        if (r5 >= d()) goto L4;
        m.l("EnterRoomRecorder", "delete key = " + com.yy.base.utils.m.b(r5, "yyyy-MM-dd HH:mm:ss"), new Object[0]);
        b.edit().remove(r2.getKey()).apply();
        goto L4
    L8:
        r5 = 0;
        goto L10
    }

    private final long c() {
        Calendar r0 = Calendar.getInstance();
        r0.set(11, 0);
        r0.set(13, 0);
        r0.set(12, 0);
        r0.set(14, 0);
        return r0.getTimeInMillis();
    }

    private final long d() {
        Calendar r0 = Calendar.getInstance();
        r0.add(5, -1);
        r0.set(11, 0);
        r0.set(13, 0);
        r0.set(12, 0);
        r0.set(14, 0);
        return r0.getTimeInMillis();
    }

    public final void b(int r8, boolean r9) {
        if (com.yy.base.utils.g.e() == false) goto L5;
        m.l("EnterRoomRecorder", "todayString = " + com.yy.base.utils.m.b(c(), "yyyy-MM-dd HH:mm:ss"), new Object[0]);
        m.l("EnterRoomRecorder", "yesterdayString = " + com.yy.base.utils.m.b(d(), "yyyy-MM-dd HH:mm:ss"), new Object[0]);
    L5:
        String r0 = String.valueOf(c());
        SharedPreferences r1 = b;
        HashSet r2 = null;
        Set<String> r3 = r1.getStringSet(r0, null);
        HashSet r4 = new HashSet();
        if ((r3 instanceof HashSet) == false) goto L8;
        r2 = (HashSet) r3;
    L8:
        if (r2 == null) goto L10;
        r4.addAll(r2);
    L10:
        r4.add(String.valueOf(r8));
        r1.edit().putStringSet(r0, r4).apply();
        if (r9 == true) goto L13;
        return;
    L13:
        if (r8 != 19) goto L15;
        d = true;
        return;
    L15:
        if (r8 != 400) goto L22;
        c = true;
        return;
    }

    public final boolean e(int r4) {
        HashSet r2 = null;
        Set<String> r0 = b.getStringSet(String.valueOf(d()), null);
        if ((r0 instanceof HashSet) == false) goto L6;
        r2 = (HashSet) r0;
    L6:
        if (r2 == null) goto L8;
        boolean r5 = r2.contains(String.valueOf(r4));
    L9:
        m.l("EnterRoomRecorder", "yesterday has enter = " + r5, new Object[0]);
        return r5;
    L8:
        r5 = false;
        goto L9
    }

    public final boolean f() {
        return d;
    }

    public final boolean g() {
        return c;
    }
}
