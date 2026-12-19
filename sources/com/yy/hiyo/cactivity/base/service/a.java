package com.yy.hiyo.cactivity.base.service;

import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import net.ihago.channel.srv.callact.AwardRankType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private String a;

    @NotNull
    private Map<AwardRankType, String> b;

    @NotNull
    private AwardRankType c;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
        this.b = j0.h();
        this.c = AwardRankType.ART_NONE;
    }

    public /* synthetic */ a(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1);
    }

    public final void a() {
        this.b = j0.h();
        this.c = AwardRankType.ART_NONE;
    }

    @NotNull
    public final Map<AwardRankType, String> b() {
        return this.b;
    }

    @NotNull
    public final AwardRankType c() {
        return this.c;
    }

    public final void d(@NotNull AwardRankType r2) {
        Intrinsics.checkNotNullParameter(r2, "rankType");
        this.b = j0.l(this.b, r2);
    }

    public final void e(@NotNull Map<AwardRankType, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((a) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final void f(@NotNull AwardRankType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void g(@NotNull AwardRankType r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "rankType");
        Intrinsics.checkNotNullParameter(r4, "json");
        this.b = j0.o(this.b, j0.e(o.a(r3, r4)));
        y r5 = y.b(com.yy.appbase.notify.a.g1, new Pair(r3, r4));
        z.i().l(r5);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivityInfo(cid=" + this.a + ')';
    }
}
