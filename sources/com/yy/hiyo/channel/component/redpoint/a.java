package com.yy.hiyo.channel.component.redpoint;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.g;
import com.yy.base.utils.g1;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static SharedPreferences b;

    @NotNull
    private static SharedPreferences c;

    static {
        a = new a();
        g1 r0 = g1.a;
        Context r1 = g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        c = r0.f(r1, "last_game_red_dot_state", 0, true);
        Context r2 = g.b;
        Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
        b = r0.f(r2, "room_game_red_dot_read_state", 0, true);
    }

    private a() {
    }

    public final boolean a(@Nullable String r2, boolean r3) {
        SharedPreferences r0 = b;
        Intrinsics.e(r0);
        if (r0.contains(r2) == true) goto L5;
        return r3;
    L5:
        SharedPreferences r1 = b;
        Intrinsics.e(r1);
        return r1.getBoolean(r2, r3);
    }

    public final boolean b() {
        SharedPreferences r0 = b;
        Intrinsics.e(r0);
        Iterator<Map.Entry<String, ?>> r1 = r0.getAll().entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L11;
        Map.Entry<String, ?> r2 = r1.next();
        if ((r2.getValue() instanceof Boolean) == false) goto L4;
        Object r3 = r2.getValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r4 = ((Boolean) r3).booleanValue();
        boolean r5 = c.getBoolean(r2.getKey(), true);
        if (r4 == true) goto L4;
        if (r5 == false) goto L4;
        return true;
    L11:
        return false;
    }

    public final void c() {
        SharedPreferences r0 = b;
        Intrinsics.e(r0);
        Iterator<Map.Entry<String, ?>> r1 = r0.getAll().entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<String, ?> r2 = r1.next();
        if ((r2.getValue() instanceof Boolean) == false) goto L4;
        SharedPreferences.Editor r3 = c.edit();
        String r4 = r2.getKey();
        Object r5 = r2.getValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        r3.putBoolean(r4, ((Boolean) r5).booleanValue()).apply();
        goto L4
    }

    public final void d(@Nullable String r2) {
        SharedPreferences r0 = b;
        if (r0 == null) goto L10;
        SharedPreferences.Editor r1 = r0.edit();
        if (r1 == null) goto L11;
        SharedPreferences.Editor r3 = r1.remove(r2);
        if (r3 == null) goto L12;
        r3.apply();
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void e(@Nullable String r2, boolean r3) {
        SharedPreferences r0 = b;
        Intrinsics.e(r0);
        r0.edit().putBoolean(r2, r3).apply();
        if (r3 == false) goto L6;
        c.edit().putBoolean(r2, true).apply();
        return;
    }
}
