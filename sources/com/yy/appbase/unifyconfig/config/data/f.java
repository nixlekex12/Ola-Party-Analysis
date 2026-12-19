package com.yy.appbase.unifyconfig.config.data;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private final long a;

    @NotNull
    private final Map<String, RoomTabItem> b;

    public f() {
        this(0, null, 3, null);
    }

    public f(long r2, @NotNull Map<String, RoomTabItem> r4) {
        Intrinsics.checkNotNullParameter(r4, "items");
        this.a = r2;
        this.b = r4;
    }

    public /* synthetic */ f(long r1, Map r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = new LinkedHashMap();
    L8:
        this(r1, r3);
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final Map<String, RoomTabItem> b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "RealTimeData(internal=" + this.a + ", items=" + this.b + ')';
    }
}
