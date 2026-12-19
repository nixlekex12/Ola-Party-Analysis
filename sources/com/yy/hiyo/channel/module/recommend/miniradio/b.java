package com.yy.hiyo.channel.module.recommend.miniradio;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.room.api.rrec.User;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a d = null;

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private C1440b c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final C1440b a(@Nullable User r10) {
            if (r10 == null) goto L5;
            Long r1 = r10.uid;
        L6:
            if (r10 == null) goto L8;
            String r2 = r10.avatar;
        L9:
            if (r10 == null) goto L11;
            String r3 = r10.nick_name;
        L12:
            if (r10 == null) goto L14;
            Integer r4 = r10.age;
        L15:
            if (r10 == null) goto L17;
            Integer r5 = r10.sex;
        L18:
            if (r10 == null) goto L20;
            String r6 = r10.location;
        L21:
            if (r10 == null) goto L23;
            String r7 = r10.birthday;
        L25:
            return new C1440b(r1, r2, r3, r4, r5, r6, r7);
        L23:
            r7 = null;
            goto L25
        L20:
            r6 = null;
            goto L21
        L17:
            r5 = null;
            goto L18
        L14:
            r4 = null;
            goto L15
        L11:
            r3 = null;
            goto L12
        L8:
            r2 = null;
            goto L9
        L5:
            r1 = null;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.miniradio.b$b, reason: collision with other inner class name */
    public static final class C1440b {

        @Nullable
        private Long a;

        @Nullable
        private String b;

        @Nullable
        private String c;

        @Nullable
        private Integer d;

        @Nullable
        private Integer e;

        @Nullable
        private String f;

        @Nullable
        private String g;

        public C1440b(@Nullable Long r1, @Nullable String r2, @Nullable String r3, @Nullable Integer r4, @Nullable Integer r5, @Nullable String r6, @Nullable String r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        @Nullable
        public final String a() {
            return this.b;
        }

        @Nullable
        public final String b() {
            return this.g;
        }

        @Nullable
        public final String c() {
            return this.f;
        }

        @Nullable
        public final String d() {
            return this.c;
        }

        @Nullable
        public final Integer e() {
            return this.e;
        }

        @Nullable
        public final Long f() {
            return this.a;
        }
    }

    static {
        d = new a(null);
    }

    public b(@Nullable String r1, @Nullable String r2, @Nullable C1440b r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    @Nullable
    public final C1440b c() {
        return this.c;
    }
}
