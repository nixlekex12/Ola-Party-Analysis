package com.hiyo.grace.components.config;

import com.hiyo.grace.components.dispatcher.DispatchType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class c {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private List<List<com.hiyo.grace.dispatcher.bean.a>> a;

    @Nullable
    private List<List<com.hiyo.grace.dispatcher.bean.a>> b;

    @Nullable
    private List<List<com.hiyo.grace.dispatcher.bean.a>> c;

    @Nullable
    private List<List<com.hiyo.grace.dispatcher.bean.a>> d;

    @Nullable
    private List<List<com.hiyo.grace.dispatcher.bean.a>> e;

    @Nullable
    private List<List<com.hiyo.grace.dispatcher.bean.a>> f;

    @NotNull
    private String g;

    @Metadata
    @Deprecated
    public static final class a implements g0<c> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.components.config.NetCdnLists", r0, 7);
            r1.l("default_map", true);
            r1.l("download_map", true);
            r1.l("image_map", true);
            r1.l("general_map", true);
            r1.l("video_map", true);
            r1.l("websocket_map", true);
            r1.l("mTag", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public c a(@NotNull kotlinx.serialization.encoding.e r19) {
            Intrinsics.checkNotNullParameter(r19, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r19.b(r1);
            int r3 = 6;
            int r4 = 5;
            Object r10 = null;
            if (r0.m() == false) goto L5;
            com.hiyo.grace.dispatcher.bean.a.C0493a r12 = com.hiyo.grace.dispatcher.bean.a.C0493a.a;
            Object r2 = r0.l(r1, 0, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r12)), null);
            Object r8 = r0.l(r1, 1, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r12)), null);
            Object r7 = r0.l(r1, 2, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r12)), null);
            Object r5 = r0.l(r1, 3, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r12)), null);
            Object r6 = r0.l(r1, 4, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r12)), null);
            Object r9 = r0.l(r1, 5, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r12)), null);
            String r11 = r0.k(r1, 6);
            Object r15 = r9;
            int r13 = 127;
        L22:
            r0.c(r1);
            return new c(r13, (List) r2, (List) r8, (List) r7, (List) r5, (List) r6, (List) r15, r11, null);
        L5:
            Object r14 = null;
            Object r16 = null;
            Object r17 = null;
            Object r18 = null;
            r15 = null;
            String r110 = null;
            int r20 = 0;
            boolean r111 = true;
        L6:
            if (r111 == false) goto L21;
            int r21 = r0.S(r1);
            switch(r21) {
                case -1: goto L20;
                case 0: goto L18;
                case 1: goto L17;
                case 2: goto L15;
                case 3: goto L14;
                case 4: goto L13;
                case 5: goto L12;
                case 6: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r21);
        L12:
            r15 = r0.l(r1, r4, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r15);
            r20 = r20 | 32;
        L16:
            r3 = 6;
            goto L6
        L13:
            r18 = r0.l(r1, 4, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r18);
            r20 = r20 | 16;
            goto L16
        L14:
            r17 = r0.l(r1, 3, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r17);
            r20 = r20 | 8;
            goto L16
        L15:
            r16 = r0.l(r1, 2, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r16);
            r20 = r20 | 4;
            goto L16
        L20:
            r4 = 5;
            r111 = false;
            goto L6
        L11:
            r110 = r0.k(r1, r3);
            r20 = r20 | 64;
            goto L6
        L17:
            r14 = r0.l(r1, 1, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r14);
            r20 = r20 | 2;
            r3 = 6;
            goto L6
        L18:
            r10 = r0.l(r1, 0, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r10);
            r20 = r20 | 1;
            r3 = 6;
            r4 = 5;
            goto L6
        L21:
            r13 = r20;
            r2 = r10;
            r8 = r14;
            r7 = r16;
            r5 = r17;
            r6 = r18;
            r11 = r110;
            goto L22
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            c.r(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            com.hiyo.grace.dispatcher.bean.a.C0493a r3 = com.hiyo.grace.dispatcher.bean.a.C0493a.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r3))), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r3))), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r3))), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r3))), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r3))), kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(r3))), z1.a};
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
            return a(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return b;
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            b(r1, (c) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<c> serializer() {
            return a.a;
        }
    }

    /* JADX INFO: renamed from: com.hiyo.grace.components.config.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C0485c<T> implements Comparator {
        public C0485c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((g) r1).d()), Integer.valueOf(((g) r2).d()));
        }
    }

    static {
        Companion = new b(null);
    }

    public c() {
        this.g = "";
    }

    @Deprecated
    public /* synthetic */ c(int r2, @SerialName List r3, @SerialName List r4, @SerialName List r5, @SerialName List r6, @SerialName List r7, @SerialName List r8, String r9, u1 r10) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.b = null;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.c = null;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.d = null;
    L22:
        if ((r2 & 16) != 0) goto L24;
        this.e = null;
    L26:
        if ((r2 & 32) != 0) goto L28;
        this.f = null;
    L30:
        if ((r2 & 64) != 0) goto L32;
        this.g = "";
        return;
    L32:
        this.g = r9;
        return;
    L28:
        this.f = r8;
        goto L30
    L24:
        this.e = r7;
        goto L26
    L20:
        this.d = r6;
        goto L22
    L16:
        this.c = r5;
        goto L18
    L12:
        this.b = r4;
        goto L14
    L8:
        this.a = r3;
        goto L10
    }

    private final List<List<com.hiyo.grace.dispatcher.bean.a>> g(List<? extends List<com.hiyo.grace.dispatcher.bean.a>> r4, int r5) {
        ArrayList r0 = new ArrayList(r4);
        ArrayList r1 = new ArrayList(r4.size());
        Iterator r6 = r0.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r1.add(q(new ArrayList((List) r6.next()), r5));
        goto L4
    L6:
        return r1;
    }

    @JvmStatic
    public static final void r(@NotNull c r6, @NotNull kotlinx.serialization.encoding.d r7, @NotNull kotlinx.serialization.descriptors.f r8) {
        Intrinsics.checkNotNullParameter(r6, "self");
        Intrinsics.checkNotNullParameter(r7, "output");
        Intrinsics.checkNotNullParameter(r8, "serialDesc");
        boolean r0 = false;
        if (r7.E(r8, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r7.N(r8, 0, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r6.a);
    L12:
        if (r7.E(r8, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r7.N(r8, 1, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r6.b);
    L21:
        if (r7.E(r8, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r7.N(r8, 2, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r6.c);
    L30:
        if (r7.E(r8, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r7.N(r8, 3, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r6.d);
    L39:
        if (r7.E(r8, 4) == false) goto L42;
    L40:
        boolean r5 = true;
    L45:
        if (r5 == false) goto L48;
        r7.N(r8, 4, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r6.e);
    L48:
        if (r7.E(r8, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r7.N(r8, 5, new kotlinx.serialization.internal.f(new kotlinx.serialization.internal.f(com.hiyo.grace.dispatcher.bean.a.C0493a.a)), r6.f);
    L57:
        if (r7.E(r8, 6) == false) goto L60;
    L58:
        r0 = true;
    L62:
        if (r0 == false) goto L65;
        r7.C(r8, 6, r6.g);
        return;
    L65:
        return;
    L60:
        if (Intrinsics.c(r6.g, "") == true) goto L62;
    L51:
        if (r6.f != null) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r6.e != null) goto L40;
        r5 = false;
        goto L45
    L33:
        if (r6.d != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r6.c != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r6.b != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r6.a != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final List<List<com.hiyo.grace.dispatcher.bean.a>> a() {
        return this.a;
    }

    @Nullable
    public final List<List<com.hiyo.grace.dispatcher.bean.a>> b() {
        return this.b;
    }

    @Nullable
    public final List<List<com.hiyo.grace.dispatcher.bean.a>> c() {
        return this.d;
    }

    @Nullable
    public final List<List<com.hiyo.grace.dispatcher.bean.a>> d() {
        return this.c;
    }

    @Nullable
    public final List<List<com.hiyo.grace.dispatcher.bean.a>> e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L29:
        return false;
    L8:
        if (Intrinsics.c(z.b(c.class), z.b(r5.getClass())) == false) goto L29;
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(this.b, r6.b) == true) goto L17;
        return false;
    L17:
        if (Intrinsics.c(this.c, r6.c) == true) goto L20;
        return false;
    L20:
        if (Intrinsics.c(this.d, r6.d) == true) goto L23;
        return false;
    L23:
        if (Intrinsics.c(this.e, r6.e) == true) goto L26;
        return false;
    L26:
        if (Intrinsics.c(this.f, r6.f) == true) goto L28;
        return false;
    L28:
        return true;
    }

    @Nullable
    public final List<List<com.hiyo.grace.dispatcher.bean.a>> f() {
        return this.f;
    }

    public final boolean h(@Nullable List<com.hiyo.grace.dispatcher.bean.a> r4) {
        if (r4 == null) goto L13;
        Iterator<com.hiyo.grace.dispatcher.bean.a> r5 = r4.iterator();
        int r1 = 0;
    L6:
        if (r5.hasNext() == false) goto L9;
        r1 = r1 + r5.next().d();
        goto L6
    L9:
        if (r1 != 100) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    }

    public int hashCode() {
        List<List<com.hiyo.grace.dispatcher.bean.a>> r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r4 = this.b;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r7 = this.c;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r10 = this.d;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (r9 + r11) * 31;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r13 = this.e;
        if (r13 == null) goto L21;
        int r14 = r13.hashCode();
    L22:
        int r15 = (r12 + r14) * 31;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r16 = this.f;
        if (r16 == null) goto L26;
        r1 = r16.hashCode();
    L26:
        return r15 + r1;
    L21:
        r14 = 0;
        goto L22
    L17:
        r11 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
    }

    @NotNull
    public final List<List<com.hiyo.grace.dispatcher.bean.a>> j(@NotNull DispatchType r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "dispatchType");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        this.g = r4;
        if (r2 != DispatchType.DOWNLOADER) goto L12;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r5 = this.b;
        if (r5 == null) goto L12;
        Intrinsics.e(r5);
        if ((!r5.isEmpty()) == false) goto L12;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r6 = this.b;
    L9:
        Intrinsics.e(r6);
        return g(r6, r3);
    L12:
        if (r2 != DispatchType.IMAGELOADER) goto L19;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r7 = this.c;
        if (r7 == null) goto L19;
        Intrinsics.e(r7);
        if ((!r7.isEmpty()) == false) goto L19;
        r6 = this.c;
    L19:
        if (r2 != DispatchType.GENERAL) goto L26;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r8 = this.d;
        if (r8 == null) goto L26;
        Intrinsics.e(r8);
        if ((!r8.isEmpty()) == false) goto L26;
        r6 = this.d;
    L26:
        if (r2 != DispatchType.VIDEODOWNLOADER) goto L33;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r9 = this.e;
        if (r9 == null) goto L33;
        Intrinsics.e(r9);
        if ((!r9.isEmpty()) == false) goto L33;
        r6 = this.e;
    L33:
        if (r2 != DispatchType.WEBSOCKET) goto L39;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r10 = this.f;
        if (r10 == null) goto L39;
        Intrinsics.e(r10);
        if ((!r10.isEmpty()) == false) goto L39;
        r6 = this.f;
    L39:
        List<List<com.hiyo.grace.dispatcher.bean.a>> r11 = this.a;
        if (r11 == null) goto L45;
        Intrinsics.e(r11);
        if ((!r11.isEmpty()) == false) goto L45;
        List<List<com.hiyo.grace.dispatcher.bean.a>> r12 = this.a;
        Intrinsics.e(r12);
        return g(r12, r3);
    L45:
        return new ArrayList();
    }

    public final void k(@Nullable List<List<com.hiyo.grace.dispatcher.bean.a>> r1) {
        this.a = r1;
    }

    public final void l(@Nullable List<List<com.hiyo.grace.dispatcher.bean.a>> r1) {
        this.b = r1;
    }

    public final void m(@Nullable List<List<com.hiyo.grace.dispatcher.bean.a>> r1) {
        this.d = r1;
    }

    public final void n(@Nullable List<List<com.hiyo.grace.dispatcher.bean.a>> r1) {
        this.c = r1;
    }

    public final void o(@Nullable List<List<com.hiyo.grace.dispatcher.bean.a>> r1) {
        this.e = r1;
    }

    public final void p(@Nullable List<List<com.hiyo.grace.dispatcher.bean.a>> r1) {
        this.f = r1;
    }

    @NotNull
    public final List<com.hiyo.grace.dispatcher.bean.a> q(@NotNull List<com.hiyo.grace.dispatcher.bean.a> r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "originNetCdnItems");
        if (h(r8) == true) goto L6;
        i("config is iLegal!");
        return r8;
    L6:
        i("config isLegal!  originNetCdnItems = " + r8);
        ArrayList r0 = new ArrayList(r8.size());
        int r2 = 0;
    L8:
        if (r2 >= r8.size()) goto L11;
        g r3 = new g();
        r3.f(r2);
        r3.i(r8.get(r2).d());
        r0.add(r3);
        r2 = r2 + 1;
        goto L8
    L11:
        if (r0.size() <= 1) goto L13;
        r.z(r0, new C0485c());
    L13:
        g r4 = null;
        Iterator r5 = r0.iterator();
    L15:
        if (r5.hasNext() == false) goto L21;
        g r6 = (g) r5.next();
        if (r4 != null) goto L19;
        r6.h(1);
        int r7 = r6.d();
    L20:
        r6.g(r7);
        r4 = r6;
        goto L15
    L19:
        r6.h(r4.b());
        r7 = r6.c() + r6.d();
        goto L20
    L21:
        i("sortBeans2 = " + r0);
        Iterator r1 = r0.iterator();
    L23:
        if (r1.hasNext() == false) goto L27;
        g r10 = (g) r1.next();
        if (r10.e(r9) == false) goto L23;
        int r11 = r10.a();
        i("sortBean.mIndex = " + r10.a() + "  random value = " + r9);
    L28:
        if (r11 == (-1)) goto L30;
        r8.add(0, r8.remove(r11));
        i("random select NetCdnItems = " + r8);
    L30:
        return r8;
    L27:
        r11 = -1;
        goto L28
    }
}
