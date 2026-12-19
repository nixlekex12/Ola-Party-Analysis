package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.hiyo.channel.cbase.publicscreen.callback.i;
import com.yy.hiyo.channel.cbase.publicscreen.callback.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements i {

    @NotNull
    public static final b n = null;

    @NotNull
    private final String a;
    private int b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    @Nullable
    private Map<String, ? extends Object> i;

    @NotNull
    private final String j;

    @NotNull
    private final String k;

    @Nullable
    private WeakReference<l<a>> l;

    @NotNull
    private final List<c> m;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.publicscreen.msg.a$a, reason: collision with other inner class name */
    public static final class C1236a {

        @NotNull
        private String a;
        private int b;
        private long c;

        @NotNull
        private String d;

        @NotNull
        private String e;

        @NotNull
        private String f;

        @NotNull
        private String g;

        @NotNull
        private String h;

        @Nullable
        private Map<String, Object> i;

        @Nullable
        private l<a> j;

        @NotNull
        private String k;

        @NotNull
        private String l;

        @NotNull
        private final List<c> m;

        public C1236a() {
            this.a = "";
            this.b = R.drawable.ico_hago;
            this.d = "";
            this.e = "";
            this.f = "";
            this.g = "";
            this.h = "";
            this.k = "";
            this.l = "";
            this.m = new ArrayList();
        }

        @NotNull
        public final C1236a a(@NotNull List<c> r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            this.m.addAll(r2);
            return this;
        }

        @NotNull
        public final C1236a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.k = r2;
            return this;
        }

        @NotNull
        public final C1236a c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "bgUrl");
            this.e = r2;
            return this;
        }

        @NotNull
        public final C1236a d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.l = r2;
            return this;
        }

        @NotNull
        public final C1236a e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "btnText");
            this.g = r2;
            return this;
        }

        @NotNull
        public final a f() {
            return new a(this, null);
        }

        @NotNull
        public final C1236a g(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.d = r2;
            return this;
        }

        @NotNull
        public final String h() {
            return this.k;
        }

        @NotNull
        public final String i() {
            return this.e;
        }

        @NotNull
        public final String j() {
            return this.l;
        }

        @NotNull
        public final String k() {
            return this.g;
        }

        @NotNull
        public final String l() {
            return this.d;
        }

        @Nullable
        public final Map<String, Object> m() {
            return this.i;
        }

        @NotNull
        public final String n() {
            return this.f;
        }

        @NotNull
        public final String o() {
            return this.h;
        }

        @Nullable
        public final l<a> p() {
            return this.j;
        }

        @NotNull
        public final List<c> q() {
            return this.m;
        }

        @NotNull
        public final String r() {
            return this.a;
        }

        public final int s() {
            return this.b;
        }

        public final long t() {
            return this.c;
        }

        @NotNull
        public final C1236a u(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "iconUrl");
            this.f = r2;
            return this;
        }

        @NotNull
        public final C1236a v(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.h = r2;
            return this;
        }

        @NotNull
        public final C1236a w(@NotNull l<a> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.j = r2;
            return this;
        }

        @NotNull
        public final C1236a x(@NotNull String r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r3, "value");
            if (this.i != null) goto L5;
            this.i = new LinkedHashMap();
        L5:
            Map<String, Object> r0 = this.i;
            Intrinsics.e(r0);
            r0.put(r2, r3);
            return this;
        }

        @NotNull
        public final C1236a y(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "senderAvatar");
            this.a = r2;
            return this;
        }

        @NotNull
        public final C1236a z(long r1) {
            this.c = r1;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final C1236a a() {
            return new C1236a();
        }
    }

    public static final class c {

        @NotNull
        public static final C1237a d = null;

        @NotNull
        private final String a;
        private final int b;

        @NotNull
        private final String c;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.cbase.publicscreen.msg.a$c$a, reason: collision with other inner class name */
        public static final class C1237a {
            private C1237a() {
            }

            public /* synthetic */ C1237a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            d = new C1237a(null);
        }

        public c(@NotNull String r2, int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r4, "resValue");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        @NotNull
        public final String c() {
            return this.c;
        }
    }

    static {
        n = new b(null);
    }

    private a(C1236a r4) {
        this.b = R.drawable.ico_hago;
        ArrayList r0 = new ArrayList();
        this.m = r0;
        this.a = r4.r();
        this.b = r4.s();
        this.c = r4.t();
        this.d = r4.l();
        this.e = r4.i();
        this.f = r4.n();
        this.g = r4.k();
        this.h = r4.o();
        this.i = r4.m();
        this.j = r4.h();
        this.k = r4.j();
        r0.addAll(r4.q());
        if (r4.p() == null) goto L5;
        this.l = new WeakReference(r4.p());
        return;
    L5:
        this.l = null;
    }

    public /* synthetic */ a(C1236a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @NotNull
    public final String a() {
        return this.j;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.k;
    }

    @NotNull
    public final String d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    @Nullable
    public final Map<String, Object> f() {
        return this.i;
    }

    @NotNull
    public final String g() {
        return this.f;
    }

    @NotNull
    public final String h() {
        return this.h;
    }

    @Nullable
    public final WeakReference<l<a>> i() {
        return this.l;
    }

    @NotNull
    public final List<c> j() {
        return this.m;
    }

    @NotNull
    public final String k() {
        return this.a;
    }

    public final int l() {
        return this.b;
    }

    public final long m() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "CommonBtnMsgItem(senderUid=" + this.c + ", jumpUri='" + this.h + "', ext=" + this.i + ')';
    }
}
