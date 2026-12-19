package com.yy.hiyo.channel.plugins.audiopk.room.seat.bean;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.pk.base.audio.bean.j;
import com.yy.hiyo.pk.base.audio.bean.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final C1550a i = null;

    @NotNull
    private final String a;
    private final int b;
    private final int c;
    private final long d;
    private boolean e;
    private int f;
    private final boolean g;

    @NotNull
    private final m1 h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1550a {
        private C1550a() {
        }

        public /* synthetic */ C1550a(DefaultConstructorMarker r1) {
            this();
        }

        private final a a(j r11, m r12, boolean r13, boolean r14) {
            m1 r9 = new m1();
            if (r14 == false) goto L8;
            if (r13 == false) goto L6;
            Integer r15 = Integer.valueOf(r11.d().seat.intValue() + 10);
        L7:
            String r16 = "{\n                    /*…er.seat\n                }";
        L9:
            Intrinsics.checkNotNullExpressionValue(r15, r16);
            r9.a = r15.intValue();
            Long r17 = r11.d().uid;
            Intrinsics.checkNotNullExpressionValue(r17, "seat.user.uid");
            r9.b = r17.longValue();
            Long r18 = r11.d().status;
            Intrinsics.checkNotNullExpressionValue(r18, "seat.user.status");
            r9.c = r18.longValue();
            Long r19 = r11.d().ts;
            Intrinsics.checkNotNullExpressionValue(r19, "seat.user.ts");
            r9.d = r19.longValue();
            return new a(r12.b(), r12.d(), (int) r11.a(), r11.b(), r11.f(), r11.c(), r11.e(), r9);
        L6:
            r15 = r11.d().seat;
            goto L7
        L8:
            r15 = r11.d().seat;
            r16 = "{\n                    se…er.seat\n                }";
            goto L9
        }

        public static /* synthetic */ List c(C1550a r0, List r1, m r2, boolean r3, boolean r4, int r5, Object r6) {
            if ((r5 & 8) == 0) goto L6;
            r4 = true;
        L6:
            return r0.b(r1, r2, r3, r4);
        }

        @NotNull
        public final List<a> b(@NotNull List<j> r4, @NotNull m r5, boolean r6, boolean r7) {
            Intrinsics.checkNotNullParameter(r4, "seats");
            Intrinsics.checkNotNullParameter(r5, "team");
            ArrayList r0 = new ArrayList();
            Iterator<T> r8 = r4.iterator();
        L4:
            if (r8.hasNext() == false) goto L6;
            j r1 = (j) r8.next();
            r0.add(a.i.a(r1, r5, r6, r7));
            goto L4
        L6:
            return r0;
        }
    }

    static {
        i = new C1550a(null);
    }

    public a(@NotNull String r2, int r3, int r4, long r5, boolean r7, int r8, boolean r9, @NotNull m1 r10) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r10, "seatUser");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final boolean c() {
        return this.g;
    }

    public final long d() {
        return this.d;
    }

    @NotNull
    public final m1 e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L8;
        Class<?> r2 = r8.getClass();
    L10:
        if (Intrinsics.c(a.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.audiopk.room.seat.bean.AudioPKSeat");
        a r9 = (a) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L16;
        return false;
    L16:
        if (this.b == r9.b) goto L19;
        return false;
    L19:
        if (this.c == r9.c) goto L22;
        return false;
    L22:
        if (this.d == r9.d) goto L25;
        return false;
    L25:
        if (this.e == r9.e) goto L28;
        return false;
    L28:
        if (this.f == r9.f) goto L31;
        return false;
    L31:
        if (this.g == r9.g) goto L34;
        return false;
    L34:
        if (Intrinsics.c(this.h, r9.h) == true) goto L36;
        return false;
    L36:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public final int f() {
        return this.f;
    }

    public final int g() {
        return this.b;
    }

    public final boolean h() {
        return this.e;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.e)) * 31) + this.f) * 31) + androidx.privacysandbox.ads.adservices.adid.a.a(this.g)) * 31) + this.h.hashCode();
    }

    @NotNull
    public String toString() {
        return "AudioPKSeat(cid=" + this.a + ", theme=" + this.b + ", level=" + this.c + ", score=" + this.d + ", isWarning=" + this.e + ", surrenderState=" + this.f + ", lost=" + this.g + ", seatUser=" + this.h + ')';
    }
}
