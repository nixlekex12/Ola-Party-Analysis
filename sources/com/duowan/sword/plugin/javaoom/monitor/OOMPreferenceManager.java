package com.duowan.sword.plugin.javaoom.monitor;

import android.content.SharedPreferences;
import com.duowan.sword.plugin.t;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class OOMPreferenceManager {

    @NotNull
    public static final OOMPreferenceManager a = null;

    @NotNull
    private static final j b = null;
    private static Function1<? super String, ? extends SharedPreferences> c;
    private static String d;

    static {
        a = new OOMPreferenceManager();
        b = k.b(OOMPreferenceManager$mPreferences$2.INSTANCE);
    }

    private OOMPreferenceManager() {
    }

    public static final /* synthetic */ Function1 a() {
        return c;
    }

    private final void b(SharedPreferences r6, SharedPreferences.Editor r7) {
        Iterator<String> r8 = r6.getAll().keySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L11;
        String r0 = r8.next();
        Intrinsics.checkNotNullExpressionValue(r0, "key");
        String r1 = d;
        if (r1 != null) goto L9;
        Intrinsics.x("mPrefix");
        r1 = null;
    L9:
        if (h.P(r0, r1, false, 2, null) == true) goto L4;
        r7.remove(r0);
        goto L4
    }

    private final SharedPreferences d() {
        return (SharedPreferences) b.getValue();
    }

    public final int c() {
        SharedPreferences r0 = d();
        String r1 = d;
        if (r1 != null) goto L6;
        Intrinsics.x("mPrefix");
        r1 = null;
    L6:
        return r0.getInt(r1 + "times", 0);
    }

    public final void e() {
        SharedPreferences.Editor r0 = d().edit();
        OOMPreferenceManager r1 = a;
        SharedPreferences r2 = r1.d();
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        r1.b(r2, r0);
        String r3 = d;
        String r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("mPrefix");
        r3 = null;
    L5:
        String r5 = r3 + "times";
        SharedPreferences r6 = d();
        String r7 = d;
        if (r7 != null) goto L8;
        Intrinsics.x("mPrefix");
    L9:
        r0.putInt(r5, r6.getInt(r4 + "times", 0) + 1).apply();
        return;
    L8:
        r4 = r7;
        goto L9
    }

    public final void f(@NotNull Function1<? super String, ? extends SharedPreferences> r2) {
        Intrinsics.checkNotNullParameter(r2, "sharedPreferencesInvoker");
        c = r2;
        d = t.l + "_";
    }
}
