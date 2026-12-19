package com.hiyo.grace.components.config;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public class b {

    @NotNull
    public static final C0484b Companion = null;

    @Metadata
    @Deprecated
    public static final class a implements g0<b> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            b = new PluginGeneratedSerialDescriptor("com.hiyo.grace.components.config.CommonNetLibConfig", r0, 0);
        }

        private a() {
        }

        @NotNull
        public b a(@NotNull kotlinx.serialization.encoding.e r5) {
            Intrinsics.checkNotNullParameter(r5, "decoder");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.c r6 = r5.b(r0);
            int r2 = 0;
            if (r6.m() == true) goto L11;
            boolean r1 = true;
        L5:
            if (r1 == false) goto L11;
            int r3 = r6.S(r0);
            if (r3 != (-1)) goto L10;
            r1 = false;
            goto L5
        L10:
            throw new UnknownFieldException(r3);
        L11:
            r6.c(r0);
            return new b(r2, null);
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            b.a(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            return new kotlinx.serialization.c[0];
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
            b(r1, (b) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    /* JADX INFO: renamed from: com.hiyo.grace.components.config.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0484b {
        private C0484b() {
        }

        public /* synthetic */ C0484b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<b> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new C0484b(null);
    }

    public b() {
    }

    @Deprecated
    public /* synthetic */ b(int r2, u1 r3) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    }

    @JvmStatic
    public static final void a(@NotNull b r1, @NotNull kotlinx.serialization.encoding.d r2, @NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r1, "self");
        Intrinsics.checkNotNullParameter(r2, "output");
        Intrinsics.checkNotNullParameter(r3, "serialDesc");
    }
}
