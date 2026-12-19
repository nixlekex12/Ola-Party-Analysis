package com.yy.appbase.thirdreport;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class a {

    @NotNull
    private final ThirdTrackEvent.Platform a;

    @NotNull
    private final String b;

    @NotNull
    private final List<b> c;
    private final boolean d;

    public a(@NotNull ThirdTrackEvent.Platform r2, @NotNull String r3, @NotNull List<b> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "platform");
        Intrinsics.checkNotNullParameter(r3, "eventId");
        Intrinsics.checkNotNullParameter(r4, "functionIds");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ a(ThirdTrackEvent.Platform r1, String r2, List r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = false;
    L5:
        this(r1, r2, r3, r4);
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final List<b> b() {
        return this.c;
    }

    public final boolean c() {
        return this.d;
    }

    @NotNull
    public final ThirdTrackEvent.Platform d() {
        return this.a;
    }
}
