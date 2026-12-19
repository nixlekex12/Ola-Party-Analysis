package com.yy.hiyo.channel.base.bean.fansgroup;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.fans_club.Badge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FansBadgeBean {

    @NotNull
    public static final a f = null;
    private final long a;
    private int b;

    @NotNull
    private final String c;

    @NotNull
    private Type d;
    private boolean e;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;

        @NotNull
        public static final a Companion = null;
        public static final Type OLD_BADGE = null;
        public static final Type STAR_BADGE = null;

        public static final class a {

            /* JADX INFO: renamed from: com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean$Type$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C1207a {
                public static final /* synthetic */ int[] a = null;

                static {
                    int[] r0 = new int[Type.values().length];
                    r0[Type.OLD_BADGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
                L9:
                    r0[Type.STAR_BADGE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
                L5:
                    a = r0;
                }
            }

            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final Type a(long r4) {
                if (r4 != 0) goto L6;
            L9:
                return Type.OLD_BADGE;
            L6:
                if (r4 != 1) goto L9;
                return Type.STAR_BADGE;
            }

            public final long b(@NotNull Type r3) {
                Intrinsics.checkNotNullParameter(r3, "value");
                int r4 = C1207a.a[r3.ordinal()];
                if (r4 != 1) goto L5;
                return 0;
            L5:
                if (r4 != 2) goto L8;
                return 1;
            L8:
                throw new NoWhenBranchMatchedException();
            }
        }

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{OLD_BADGE, STAR_BADGE};
        }

        static {
            OLD_BADGE = new Type("OLD_BADGE", 0);
            STAR_BADGE = new Type("STAR_BADGE", 1);
            $VALUES = $values();
            Companion = new a(null);
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final FansBadgeBean a(@NotNull Badge r9, boolean r10) {
            Intrinsics.checkNotNullParameter(r9, "badge");
            Long r1 = r9.anchor_uid;
            Intrinsics.checkNotNullExpressionValue(r1, "badge.anchor_uid");
            long r2 = r1.longValue();
            int r4 = r9.lv.intValue();
            String r5 = r9.name;
            Intrinsics.checkNotNullExpressionValue(r5, "badge.name");
            Type.a r3 = Type.Companion;
            Long r11 = r9.type;
            Intrinsics.checkNotNullExpressionValue(r11, "badge.type");
            return new FansBadgeBean(r2, r4, r5, r3.a(r11.longValue()), r10);
        }
    }

    static {
        f = new a(null);
    }

    public FansBadgeBean(long r2, int r4, @NotNull String r5, @NotNull Type r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "clubName");
        Intrinsics.checkNotNullParameter(r6, "type");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public final Type d() {
        return this.d;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof FansBadgeBean) == true) goto L8;
        return false;
    L8:
        FansBadgeBean r9 = (FansBadgeBean) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(int r1) {
        this.b = r1;
    }

    public final void g(boolean r1) {
        this.e = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        boolean r1 = this.e;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "FansBadgeBean(anchorUid=" + this.a + ", level=" + this.b + ", clubName=" + this.c + ", type=" + this.d + ", isWearing=" + this.e + ')';
    }
}
