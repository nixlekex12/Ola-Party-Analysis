package com.hiyo.grace.dns;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class d extends b {

    @NotNull
    public static final a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public d(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.hiyo.grace.dns.h.a
    @NotNull
    public i lookup(@NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "host");
        a().d("DefaultHostResolver", "begin lookup: " + r12);
        long r0 = com.hago.kmmbase.o.a.b();
        g r3 = a().config().d().get(r12);
        boolean r4 = true;
        if (r3 != null) goto L5;
    L7:
        boolean r6 = false;
    L8:
        List<String> r7 = null;
        if (r6 == false) goto L27;
        List<String> r2 = null;
        String r8 = null;
    L15:
        if (r2 != null) goto L17;
    L20:
        if (r4 == false) goto L24;
        if (r3 == null) goto L23;
        r7 = r3.a();
    L23:
        int r5 = 3;
    L25:
        i r9 = new i(r12, r5);
        r9.g(r7, com.hago.kmmbase.o.a.b() - r0, r8);
        return r9;
    L24:
        r7 = r2;
        r5 = 2;
        goto L25
    L17:
        if (r2.isEmpty() == true) goto L20;
        r4 = false;
        goto L20
    L27:
        r2 = com.hiyo.grace.bridge.d.h(r12);     // Catch: Exception -> L12
        r8 = null;
    L12:
        e = move-exception;
        a().e("DefaultHostResolver", "lookup host: " + r12 + " fail", e);
        StringBuilder r10 = new StringBuilder();
        r10.append("call system dns exception: ");
        r10.append(e);
        r8 = r10.toString();
        r2 = null;
        goto L15
    L5:
        if (r3.b() != true) goto L7;
        r6 = true;
        goto L8
    }
}
