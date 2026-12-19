package com.yy.hiyo.channel.plugins.radio.lunmic.data;

import com.yy.hiyo.channel.plugins.radio.lunmic.service.AnchorScheduleUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final a d = null;
    private final long a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final d a(long r3) {
            return new d(AnchorScheduleUtils.a.a(r3));
        }
    }

    static {
        d = new a(null);
    }

    public d(long r1) {
        this.a = r1;
        this.b = "";
        this.c = "";
    }

    @NotNull
    public final String a() {
        if (Intrinsics.c(this.b, "") == false) goto L6;
        this.b = AnchorScheduleUtils.a.d(this.a);
    L6:
        return this.b;
    }

    @NotNull
    public final String b() {
        if (Intrinsics.c(this.c, "") == false) goto L6;
        this.c = AnchorScheduleUtils.a.i(this.a);
    L6:
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(d.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.lunmic.data.ScheduleDay");
        if (this.a == ((d) r8).a) goto L15;
        return false;
    L15:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.a);
    }
}
