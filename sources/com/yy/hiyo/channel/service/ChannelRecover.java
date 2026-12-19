package com.yy.hiyo.channel.service;

import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.EnterParam;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelRecover {

    @NotNull
    public static final a e = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j.c a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private f c;

    @Nullable
    private f d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class b {

        @NotNull
        private String a;

        @NotNull
        private EnterParam b;

        public b(@NotNull String r2, @NotNull EnterParam r3) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            Intrinsics.checkNotNullParameter(r3, "enterParam");
            this.a = r2;
            this.b = r3;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "JoinData(gid=" + this.a + ", enterParam=" + this.b + ')';
        }
    }

    static {
        e = new a(null);
    }

    public ChannelRecover(@NotNull com.yy.hiyo.channel.base.service.j.c r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.b = kotlin.k.b(ChannelRecover$joinGroups$2.INSTANCE);
    }

    private final HashMap<String, b> a() {
        return (HashMap) this.b.getValue();
    }

    public final void b() {
        com.yy.base.logger.m.l("ChannelRecover", "onDestroy", new Object[0]);
        a().clear();
        f r0 = this.c;
        if (r0 == null) goto L7;
        if (r0 == null) goto L6;
        r0.p();
    L6:
        this.c = null;
    L7:
        f r1 = this.d;
        if (r1 == null) goto L13;
        if (r1 == null) goto L11;
        r1.p();
    L11:
        this.d = null;
        return;
    }

    public final void c(@NotNull String r4, @Nullable com.yy.hiyo.channel.base.bean.x r5, @NotNull EnterParam r6, @Nullable String r7, @Nullable EnterParam r8) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r6, "enterParam");
        com.yy.base.logger.m.l("ChannelRecover", "onJoinSuccess cid: %s", new Object[]{r4});
        if (p1.E(r4) == false) goto L5;
        return;
    L5:
        f r0 = this.c;
        if (r0 == null) goto L9;
        r0.p();
    L9:
        if (a().get(r4) == null) goto L12;
        a().remove(r4);
    L12:
        if (a().get(r7) == null) goto L14;
        kotlin.jvm.internal.e0.d(a()).remove(r7);
    L14:
        f r1 = this.d;
        if (r1 == null) goto L24;
        Intrinsics.e(r1);
        if (p1.k(r7, r1.i()) == false) goto L24;
        if (r8 == null) goto L31;
        f r9 = this.d;
        if (r9 == null) goto L31;
        r9.n(r8);
    L31:
        a().put(r4, new b(r4, r6));
        f r10 = new f(this.a, r4, r6);
        this.c = r10;
        if (this.d == null) goto L35;
        Intrinsics.e(r10);
        r10.o(true);
        return;
    L35:
        return;
    L24:
        f r2 = this.d;
        if (r2 == null) goto L27;
        r2.p();
    L27:
        this.d = null;
        if (p1.G(r7) == false) goto L31;
        if (r8 == null) goto L31;
        HashMap<String, b> r3 = a();
        Intrinsics.e(r7);
        r3.put(r7, new b(r7, r8));
        this.d = new f(this.a, r7, r8);
        goto L31
    }

    public final void d(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        Object[] r0 = new Object[3];
        r0[0] = r6;
        f r2 = this.c;
        if (r2 == null) goto L5;
        String r3 = r2.h();
    L6:
        r0[1] = r3;
        f r4 = this.d;
        if (r4 == null) goto L9;
        String r5 = r4.h();
    L10:
        r0[2] = r5;
        com.yy.base.logger.m.l("ChannelRecover", "onLeave gid: %s, lastJoinGroupId %s, lastSubJoinGroupId %s", r0);
        if (p1.E(r6) == false) goto L14;
        return;
    L14:
        if (p1.G(r6) == true) goto L16;
    L18:
        f r1 = this.c;
        if (r1 == null) goto L29;
        if (r1 == null) goto L22;
        String r7 = r1.i();
    L24:
        if (p1.k(r6, r7) == false) goto L29;
        f r8 = this.c;
        if (r8 == null) goto L28;
        r8.p();
    L28:
        this.c = null;
        goto L29
    L22:
        r7 = null;
    L29:
        f r9 = this.d;
        if (r9 == null) goto L44;
        if (r9 == null) goto L33;
        String r10 = r9.i();
    L35:
        if (p1.k(r6, r10) == false) goto L45;
        f r11 = this.d;
        if (r11 == null) goto L39;
        r11.p();
    L39:
        f r12 = this.c;
        if (r12 == null) goto L42;
        Intrinsics.e(r12);
        r12.o(false);
    L42:
        this.d = null;
        return;
    L45:
        return;
    L33:
        r10 = null;
        goto L35
    L44:
        return;
    L16:
        if (com.yy.base.utils.r.g(a()) == true) goto L18;
        a().remove(r6);
        goto L18
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    public final void e(boolean r9) {
        boolean r0 = true;
        com.yy.base.logger.m.l("ChannelRecover", "onWsConnect connected: %s", new Object[]{Boolean.valueOf(r9)});
        if (r9 == false) goto L49;
        f r10 = this.c;
        if (r10 == null) goto L26;
        if (r10 == null) goto L12;
        EnterParam r11 = r10.j();
        if (r11 == null) goto L12;
        if (r11.myUid != com.yy.appbase.account.b.n()) goto L12;
        boolean r12 = true;
    L13:
        if (r12 == false) goto L26;
        f r13 = this.c;
        if (r13 == null) goto L21;
        EnterParam r14 = r13.j();
        if (r14 == null) goto L21;
        if (r14.myUid != 0) goto L21;
        boolean r15 = true;
    L22:
        if (r15 == true) goto L26;
        f r16 = this.c;
        if (r16 == null) goto L26;
        r16.k(false);
    L21:
        r15 = false;
    L12:
        r12 = false;
    L26:
        f r17 = this.d;
        if (r17 == null) goto L50;
        if (r17 == null) goto L34;
        EnterParam r18 = r17.j();
        if (r18 == null) goto L34;
        if (r18.myUid != com.yy.appbase.account.b.n()) goto L34;
        boolean r19 = true;
    L35:
        if (r19 == false) goto L51;
        f r20 = this.d;
        if (r20 == null) goto L43;
        EnterParam r21 = r20.j();
        if (r21 == null) goto L43;
        if (r21.myUid != 0) goto L43;
    L44:
        if (r0 == true) goto L52;
        f r22 = this.d;
        if (r22 == null) goto L53;
        r22.k(false);
        return;
    L53:
        return;
    L52:
        return;
    L43:
        r0 = false;
        goto L44
    L51:
        return;
    L34:
        r19 = false;
        goto L35
    L50:
        return;
    }
}
