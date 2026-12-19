package com.yy.im.module.room;

import android.content.SharedPreferences;
import com.yy.base.utils.g1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class z {

    @NotNull
    public static final z a = null;

    static {
        a = new z();
    }

    private z() {
    }

    public final int a(long r5) {
        SharedPreferences r0 = g1.d();
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.getInt("who_has_seen_me " + r5, -1);
    }

    public final void b(long r4, @NotNull WhoHasSeenMeGuideStep r6) {
        Intrinsics.checkNotNullParameter(r6, "step");
        SharedPreferences r0 = g1.d();
        if (r0 == null) goto L10;
        SharedPreferences.Editor r1 = r0.edit();
        if (r1 == null) goto L11;
        SharedPreferences.Editor r5 = r1.putInt("who_has_seen_me " + r4, r6.getValue());
        if (r5 == null) goto L12;
        r5.apply();
        return;
    L12:
        return;
    L11:
        return;
    }
}
