package com.yy.hiyo.gamelist.home.roogamematch.model;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AccountSharedPreferenceDelegate {

    @NotNull
    private final SharedPreferences a;
    private long b;

    @NotNull
    private a c;

    public AccountSharedPreferenceDelegate(@NotNull final String r2, @NotNull final Context r3, final int r4) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "context");
        this(new AnonymousClass1(r3, r2, r4));
    }

    public /* synthetic */ AccountSharedPreferenceDelegate(String r1, Context r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = g.b;
        Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public AccountSharedPreferenceDelegate(@NotNull Function0<? extends SharedPreferences> r4) {
        Intrinsics.checkNotNullParameter(r4, "spCreator");
        SharedPreferences r5 = r4.invoke();
        this.a = r5;
        long r0 = com.yy.appbase.account.b.n();
        this.b = r0;
        this.c = new a(r0, r5);
    }

    @NotNull
    public SharedPreferences a(@Nullable Object r4, @NotNull l<?> r5) {
        Intrinsics.checkNotNullParameter(r5, "property");
        if (com.yy.appbase.account.b.n() == this.b) goto L15;
        monitor-enter(this);
        long r6 = com.yy.appbase.account.b.n();     // Catch: Throwable -> L11
        if (r6 == this.b) goto L8;
        this.b = r6;     // Catch: Throwable -> L11
        this.c = new a(r6, this.a);     // Catch: Throwable -> L11
    L8:
        Unit r7 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
    L11:
        th = move-exception;
        throw th;
    L15:
        return this.c;
    }
}
