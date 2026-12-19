package com.hiyo.sepservice.message;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final ConcurrentHashMap<String, c> b = null;

    @Nullable
    private static WeakReference<b> c;

    static {
        a = new a();
        b = new ConcurrentHashMap();
    }

    private a() {
    }

    @Nullable
    public final b a() {
        WeakReference<b> r0 = c;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public final void b(@NotNull String r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r2, "handleId");
        Intrinsics.checkNotNullParameter(r3, "handler");
        b.put(r2, r3);
    }

    public final void c(@NotNull String r5, @NotNull Message r6) {
        Intrinsics.checkNotNullParameter(r5, "handleId");
        Intrinsics.checkNotNullParameter(r6, "gameMsg");
        b r0 = a();
        StringBuilder r1 = new StringBuilder();
        r1.append("send msg:");
        r1.append(r5);
        r1.append(" and findDispatcher:");
        if (r0 != null) goto L5;
        String r2 = null;
    L6:
        r1.append(r2);
        com.hiyo.gamebase.log.a.a("GameMsgCenter", r1.toString(), new Object[0]);
        if (r0 == null) goto L11;
        r0.a(r5, r6);
        return;
    L11:
        return;
    L5:
        r2 = r0.getClass().getName();
        goto L6
    }

    @Nullable
    public final Object d(@NotNull String r6, @NotNull Message r7) {
        Intrinsics.checkNotNullParameter(r6, "handleId");
        Intrinsics.checkNotNullParameter(r7, "gameMsg");
        b r0 = a();
        StringBuilder r1 = new StringBuilder();
        r1.append("send msg:");
        r1.append(r6);
        r1.append(" and findDispatcher:");
        if (r0 != null) goto L5;
        String r3 = null;
    L6:
        r1.append(r3);
        com.hiyo.gamebase.log.a.a("GameMsgCenter", r1.toString(), new Object[0]);
        if (r0 != null) goto L10;
        return null;
    L10:
        return r0.b(r6, r7);
    L5:
        r3 = r0.getClass().getName();
        goto L6
    }
}
