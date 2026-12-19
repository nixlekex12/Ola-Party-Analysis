package com.hiyo.grace.components.config;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.t0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class GlobalNetFlow {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final Map<String, Integer> a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    @Metadata
    @Deprecated
    public static final class a implements g0<GlobalNetFlow> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.components.config.GlobalNetFlow", r0, 1);
            r1.l("flow_map", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public GlobalNetFlow a(@NotNull kotlinx.serialization.encoding.e r10) {
            Intrinsics.checkNotNullParameter(r10, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r11 = r10.b(r0);
            u1 r2 = null;
            int r3 = 1;
            if (r11.m() == false) goto L5;
            Object r1 = r11.z(r0, 0, new t0(z1.a, p0.a), null);
        L15:
            r11.c(r0);
            return new GlobalNetFlow(r3, (Map) r1, r2);
        L5:
            r1 = null;
            int r5 = 0;
        L6:
            if (r3 == 0) goto L14;
            int r6 = r11.S(r0);
            if (r6 != (-1)) goto L9;
            r3 = 0;
            goto L6
        L9:
            if (r6 != 0) goto L12;
            r1 = r11.z(r0, 0, new t0(z1.a, p0.a), r1);
            r5 = r5 | 1;
            goto L6
        L12:
            throw new UnknownFieldException(r6);
        L14:
            r3 = r5;
            goto L15
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull GlobalNetFlow r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            GlobalNetFlow.f(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[]{new t0(z1.a, p0.a)};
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
            b(r1, (GlobalNetFlow) r2);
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
        public final kotlinx.serialization.c<GlobalNetFlow> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GlobalNetFlow() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Deprecated
    public /* synthetic */ GlobalNetFlow(int r2, @SerialName Map r3, u1 r4) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = j0.h();
    L9:
        this.b = k.b(new AnonymousClass1(this));
        this.c = k.b(new AnonymousClass2(this));
        return;
    L8:
        this.a = r3;
        goto L9
    }

    public GlobalNetFlow(@NotNull Map<String, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "flowMap");
        this.a = r2;
        this.b = k.b(new GlobalNetFlow$flowList$2(this));
        this.c = k.b(new GlobalNetFlow$totalFlow$2(this));
    }

    public /* synthetic */ GlobalNetFlow(Map r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = j0.h();
    L5:
        this(r1);
    }

    public static final /* synthetic */ List a(GlobalNetFlow r0) {
        return r0.b();
    }

    private final List<Map.Entry<String, Integer>> b() {
        return (List) this.b.getValue();
    }

    @JvmStatic
    public static final void f(@NotNull GlobalNetFlow r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        boolean r2 = true;
        if (r5.E(r6, 0) == false) goto L6;
    L9:
        if (r2 == false) goto L12;
        r5.h0(r6, 0, new t0(z1.a, p0.a), r4.a);
        return;
    L12:
        return;
    L6:
        if (Intrinsics.c(r4.a, j0.h()) == false) goto L9;
        r2 = false;
        goto L9
    }

    @NotNull
    public final Map<String, Integer> c() {
        return this.a;
    }

    public final int d() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final void e(@NotNull Function2<? super String, ? super Integer, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r4, "match");
        Iterator<Map.Entry<String, Integer>> r0 = b().iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        Map.Entry<String, Integer> r1 = r0.next();
        if (r4.invoke(r1.getKey(), Integer.valueOf(r1.getValue().intValue())).booleanValue() == false) goto L4;
        return;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof GlobalNetFlow) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((GlobalNetFlow) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "GlobalNetFlow(flowMap=" + this.a + ')';
    }
}
