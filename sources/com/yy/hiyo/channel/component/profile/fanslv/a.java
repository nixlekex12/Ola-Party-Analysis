package com.yy.hiyo.channel.component.profile.fanslv;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private C1332a a;

    @NotNull
    private b b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.profile.fanslv.a$a, reason: collision with other inner class name */
    public static final class C1332a {
        private final int a;
        private final int b;

        @NotNull
        private final String c;

        public C1332a(int r2, int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final String a() {
            return this.c;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C1332a) == true) goto L8;
            return false;
        L8:
            C1332a r6 = (C1332a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            return "Lv(typeId=" + this.a + ", lv=" + this.b + ", icon=" + this.c + ')';
        }
    }

    public static final class b {
        private final int a;

        @NotNull
        private final String b;
        private final boolean c;

        public b(int r2, @NotNull String r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r3, "jumpUrl");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }

        public final boolean c() {
            return this.c;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int r0 = ((this.a * 31) + this.b.hashCode()) * 31;
            boolean r1 = this.c;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return r0 + r2;
        }

        @NotNull
        public String toString() {
            return "Type(typeId=" + this.a + ", jumpUrl=" + this.b + ", isOnlyShow=" + this.c + ')';
        }
    }

    public a(@NotNull C1332a r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "LvConfig");
        Intrinsics.checkNotNullParameter(r3, "typeConfigInfo");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final C1332a a() {
        return this.a;
    }

    @NotNull
    public final b b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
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
        return "FansGroupConfig(LvConfig=" + this.a + ", typeConfigInfo=" + this.b + ')';
    }
}
