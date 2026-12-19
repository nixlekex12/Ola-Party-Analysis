package com.yy.hiyo.channel.component.roompush.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.broadcast.ReplaceKeyValue;
import net.ihago.money.api.broadcast.SvgaBroadCastWithPluginType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.yy.hiyo.channel.component.roompush.bean.a {

    @NotNull
    public static final a p = null;

    @Nullable
    private String c;

    @Nullable
    private Long d;

    @Nullable
    private Long f;

    @Nullable
    private String g;

    @Nullable
    private Integer h;

    @Nullable
    private String i;

    @Nullable
    private List<C1343c> j;

    @Nullable
    private List<Integer> k;

    @Nullable
    private b l;

    @Nullable
    private Long m;

    @Nullable
    private String n;

    @Nullable
    private Map<String, String> o;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a(@NotNull SvgaBroadCastWithPluginType r12) {
            Intrinsics.checkNotNullParameter(r12, "svgaBroadCast");
            c r0 = new c();
            r0.d(8);
            r0.y(r12.sname);
            r0.w(r12.seq_id);
            r0.A(r12.uid);
            r0.q(r12.broadcast_id);
            Integer r1 = r12.broadcast_value;
            Intrinsics.checkNotNullExpressionValue(r1, "svgaBroadCast.broadcast_value");
            r0.c(r1.intValue());
            r0.r(r12.broadcast_type);
            r0.z(r12.svga_url);
            r0.t(r12.broad_svga.svga_hight_percent);
            r0.p(r12.broad_svga.svga_url);
            List<ReplaceKeyValue> r2 = r12.key_values;
            if (r2 == null) goto L9;
            ArrayList r3 = new ArrayList();
            Iterator<T> r4 = r2.iterator();
        L6:
            if (r4.hasNext() == false) goto L8;
            ReplaceKeyValue r5 = (ReplaceKeyValue) r4.next();
            String r6 = r5.key;
            Intrinsics.checkNotNullExpressionValue(r6, "value.key");
            String r7 = r5.value;
            Intrinsics.checkNotNullExpressionValue(r7, "value.value");
            String r8 = r5.color;
            Intrinsics.checkNotNullExpressionValue(r8, "value.color");
            Integer r9 = r5.size;
            Intrinsics.checkNotNullExpressionValue(r9, "value.size");
            r3.add(new C1343c(r6, r7, r8, r9.intValue(), r5.getTypeValue()));
            goto L6
        L8:
            r0.v(r3);
        L9:
            r0.x(r12.show_plugin_types);
            int r10 = r12.broad_jump.jump_type.getValue();
            String r11 = r12.broad_jump.jump_data;
            Intrinsics.checkNotNullExpressionValue(r11, "svgaBroadCast.broad_jump.jump_data");
            r0.u(new b(r10, r11));
            r0.s(r12.expand);
            return r0;
        }
    }

    public static final class b {
        private final int a;

        @NotNull
        private final String b;

        public b(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "jumpUrl");
            this.a = r2;
            this.b = r3;
        }

        public final int a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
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
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "JumpData(jumpType=" + this.a + ", jumpUrl=" + this.b + ')';
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.roompush.bean.c$c, reason: collision with other inner class name */
    public static final class C1343c {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;
        private final int d;
        private final int e;

        public C1343c(@NotNull String r2, @NotNull String r3, @NotNull String r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r3, "value");
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.COLOR);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @NotNull
        public final String a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        public final int c() {
            return this.e;
        }

        public final int d() {
            return this.d;
        }

        @NotNull
        public final String e() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C1343c) == true) goto L8;
            return false;
        L8:
            C1343c r6 = (C1343c) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L21;
            return false;
        L21:
            if (this.e == r6.e) goto L23;
            return false;
        L23:
            return true;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e;
        }

        @NotNull
        public String toString() {
            return "ReplaceKeyValue(key=" + this.a + ", value=" + this.b + ", color=" + this.c + ", size=" + this.d + ", replaceType=" + this.e + ')';
        }
    }

    static {
        p = new a(null);
    }

    public c() {
        this.c = "";
        this.d = 0L;
        this.f = 0L;
        this.g = "";
        this.h = 0;
        this.i = "";
        this.m = -1L;
        this.n = "";
    }

    public final void A(@Nullable Long r1) {
        this.f = r1;
    }

    @Nullable
    public final String e() {
        return this.n;
    }

    @Nullable
    public final Long f() {
        return this.m;
    }

    @Nullable
    public final b g() {
        return this.l;
    }

    @Nullable
    public final List<C1343c> h() {
        return this.j;
    }

    @Nullable
    public final List<Integer> i() {
        return this.k;
    }

    @Nullable
    public final String o() {
        return this.i;
    }

    public final void p(@Nullable String r1) {
        this.n = r1;
    }

    public final void q(@Nullable String r1) {
        this.g = r1;
    }

    public final void r(@Nullable Integer r1) {
        this.h = r1;
    }

    public final void s(@Nullable Map<String, String> r1) {
        this.o = r1;
    }

    public final void t(@Nullable Long r1) {
        this.m = r1;
    }

    @NotNull
    public String toString() {
        return "{sname: " + this.c + ", seqId: " + this.d + ", uid: " + this.f + ", broadcastId: " + this.g + '}';
    }

    public final void u(@Nullable b r1) {
        this.l = r1;
    }

    public final void v(@Nullable List<C1343c> r1) {
        this.j = r1;
    }

    public final void w(@Nullable Long r1) {
        this.d = r1;
    }

    public final void x(@Nullable List<Integer> r1) {
        this.k = r1;
    }

    public final void y(@Nullable String r1) {
        this.c = r1;
    }

    public final void z(@Nullable String r1) {
        this.i = r1;
    }
}
