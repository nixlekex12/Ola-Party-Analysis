package com.hiyo.grace.components.dispatcher.config;

import com.hiyo.grace.components.config.c;
import com.hiyo.grace.components.config.d;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.encoding.e;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class a {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private d a;

    @Nullable
    private c b;

    @Nullable
    private com.hiyo.grace.dispatcher.backup.a c;

    @Nullable
    private com.hiyo.grace.dispatcher.backup.a d;

    @Nullable
    private com.hiyo.grace.dispatcher.host.a e;

    @Nullable
    private com.hiyo.grace.dispatcher.host.a f;

    /* JADX INFO: renamed from: com.hiyo.grace.components.dispatcher.config.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0487a implements g0<a> {

        @NotNull
        public static final C0487a a = null;
        public static final /* synthetic */ f b = null;

        static {
            C0487a r0 = new C0487a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.components.dispatcher.config.NetworkDispatcherConfig", r0, 6);
            r1.l("net_lib_v2", true);
            r1.l("cdn_lists", true);
            r1.l("backup_config", true);
            r1.l("websocket_backup_config", true);
            r1.l("detector_config", true);
            r1.l("websocket_detector_config", true);
            b = r1;
        }

        private C0487a() {
        }

        @NotNull
        public a a(@NotNull e r19) {
            Intrinsics.checkNotNullParameter(r19, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r19.b(r1);
            int r3 = 5;
            Object r9 = null;
            if (r0.m() == false) goto L5;
            Object r2 = r0.l(r1, 0, d.a.a, null);
            Object r7 = r0.l(r1, 1, c.a.a, null);
            com.hiyo.grace.dispatcher.backup.a.C0492a r8 = com.hiyo.grace.dispatcher.backup.a.C0492a.a;
            Object r6 = r0.l(r1, 2, r8, null);
            Object r4 = r0.l(r1, 3, r8, null);
            com.hiyo.grace.dispatcher.host.a.C0494a r10 = com.hiyo.grace.dispatcher.host.a.C0494a.a;
            Object r5 = r0.l(r1, 4, r10, null);
            Object r11 = r0.l(r1, 5, r10, null);
            int r12 = 63;
        L20:
            r0.c(r1);
            return new a(r12, (d) r2, (c) r7, (com.hiyo.grace.dispatcher.backup.a) r6, (com.hiyo.grace.dispatcher.backup.a) r4, (com.hiyo.grace.dispatcher.host.a) r5, (com.hiyo.grace.dispatcher.host.a) r11, null);
        L5:
            Object r13 = null;
            Object r14 = null;
            Object r15 = null;
            Object r16 = null;
            Object r17 = null;
            int r18 = 0;
            boolean r110 = true;
        L6:
            if (r110 == false) goto L19;
            int r20 = r0.S(r1);
            switch(r20) {
                case -1: goto L18;
                case 0: goto L16;
                case 1: goto L15;
                case 2: goto L14;
                case 3: goto L13;
                case 4: goto L12;
                case 5: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r20);
        L18:
            r3 = 5;
            r110 = false;
            goto L6
        L11:
            r17 = r0.l(r1, r3, com.hiyo.grace.dispatcher.host.a.C0494a.a, r17);
            r18 = r18 | 32;
            goto L6
        L12:
            r16 = r0.l(r1, 4, com.hiyo.grace.dispatcher.host.a.C0494a.a, r16);
            r18 = r18 | 16;
            goto L6
        L13:
            r15 = r0.l(r1, 3, com.hiyo.grace.dispatcher.backup.a.C0492a.a, r15);
            r18 = r18 | 8;
            goto L6
        L14:
            r14 = r0.l(r1, 2, com.hiyo.grace.dispatcher.backup.a.C0492a.a, r14);
            r18 = r18 | 4;
            goto L6
        L15:
            r13 = r0.l(r1, 1, c.a.a, r13);
            r18 = r18 | 2;
            goto L6
        L16:
            r9 = r0.l(r1, 0, d.a.a, r9);
            r18 = r18 | 1;
            r3 = 5;
            goto L6
        L19:
            r7 = r13;
            r6 = r14;
            r4 = r15;
            r5 = r16;
            r11 = r17;
            Object r111 = r9;
            r12 = r18;
            r2 = r111;
            goto L20
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            a.m(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            com.hiyo.grace.dispatcher.backup.a.C0492a r1 = com.hiyo.grace.dispatcher.backup.a.C0492a.a;
            com.hiyo.grace.dispatcher.host.a.C0494a r2 = com.hiyo.grace.dispatcher.host.a.C0494a.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(d.a.a), kotlinx.serialization.builtins.a.t(c.a.a), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2)};
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(e r1) {
            return a(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public f getDescriptor() {
            return b;
        }

        @Override // kotlinx.serialization.g
        public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
            b(r1, (a) r2);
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
        public final kotlinx.serialization.c<a> serializer() {
            return C0487a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public a() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Deprecated
    public /* synthetic */ a(int r2, @SerialName d r3, @SerialName c r4, @SerialName com.hiyo.grace.dispatcher.backup.a r5, @SerialName com.hiyo.grace.dispatcher.backup.a r6, @SerialName com.hiyo.grace.dispatcher.host.a r7, @SerialName com.hiyo.grace.dispatcher.host.a r8, u1 r9) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, C0487a.a.getDescriptor());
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
        return;
    L28:
        this.f = r8;
        return;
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

    public a(@Nullable d r1, @Nullable c r2, @Nullable com.hiyo.grace.dispatcher.backup.a r3, @Nullable com.hiyo.grace.dispatcher.backup.a r4, @Nullable com.hiyo.grace.dispatcher.host.a r5, @Nullable com.hiyo.grace.dispatcher.host.a r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public /* synthetic */ a(d r6, c r7, com.hiyo.grace.dispatcher.backup.a r8, com.hiyo.grace.dispatcher.backup.a r9, com.hiyo.grace.dispatcher.host.a r10, com.hiyo.grace.dispatcher.host.a r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        d r14 = null;
    L7:
        if ((r12 & 2) == 0) goto L9;
        c r1 = null;
    L11:
        if ((r12 & 4) == 0) goto L13;
        com.hiyo.grace.dispatcher.backup.a r2 = null;
    L15:
        if ((r12 & 8) == 0) goto L17;
        com.hiyo.grace.dispatcher.backup.a r3 = null;
    L19:
        if ((r12 & 16) == 0) goto L21;
        com.hiyo.grace.dispatcher.host.a r4 = null;
    L23:
        if ((r12 & 32) == 0) goto L25;
        com.hiyo.grace.dispatcher.host.a r15 = null;
    L26:
        this(r14, r1, r2, r3, r4, r15);
        return;
    L25:
        r15 = r11;
        goto L26
    L21:
        r4 = r10;
        goto L23
    L17:
        r3 = r9;
        goto L19
    L13:
        r2 = r8;
        goto L15
    L9:
        r1 = r7;
        goto L11
    L5:
        r14 = r6;
        goto L7
    }

    @JvmStatic
    public static final void m(@NotNull a r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, d.a.a, r5.a);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, c.a.a, r5.b);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, com.hiyo.grace.dispatcher.backup.a.C0492a.a, r5.c);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, com.hiyo.grace.dispatcher.backup.a.C0492a.a, r5.d);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r6.N(r7, 4, com.hiyo.grace.dispatcher.host.a.C0494a.a, r5.e);
    L48:
        if (r6.E(r7, 5) == false) goto L51;
    L49:
        r0 = true;
    L53:
        if (r0 == false) goto L56;
        r6.N(r7, 5, com.hiyo.grace.dispatcher.host.a.C0494a.a, r5.f);
        return;
    L56:
        return;
    L51:
        if (r5.f == null) goto L53;
    L42:
        if (r5.e != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (r5.d != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5.c != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5.b != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5.a != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final com.hiyo.grace.dispatcher.backup.a a() {
        return this.c;
    }

    @Nullable
    public final c b() {
        return this.b;
    }

    @Nullable
    public final com.hiyo.grace.dispatcher.host.a c() {
        return this.e;
    }

    @Nullable
    public final d d() {
        return this.a;
    }

    @Nullable
    public final com.hiyo.grace.dispatcher.backup.a e() {
        return this.d;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Nullable
    public final com.hiyo.grace.dispatcher.host.a f() {
        return this.f;
    }

    public final void g(@Nullable com.hiyo.grace.dispatcher.backup.a r1) {
        this.c = r1;
    }

    public final void h(@Nullable c r1) {
        this.b = r1;
    }

    public int hashCode() {
        d r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        c r4 = this.b;
        if (r4 != null) goto L9;
        int r5 = 0;
    L10:
        int r6 = (r3 + r5) * 31;
        com.hiyo.grace.dispatcher.backup.a r7 = this.c;
        if (r7 != null) goto L13;
        int r8 = 0;
    L14:
        int r9 = (r6 + r8) * 31;
        com.hiyo.grace.dispatcher.backup.a r10 = this.d;
        if (r10 != null) goto L17;
        int r11 = 0;
    L18:
        int r12 = (r9 + r11) * 31;
        com.hiyo.grace.dispatcher.host.a r13 = this.e;
        if (r13 != null) goto L21;
        int r14 = 0;
    L22:
        int r15 = (r12 + r14) * 31;
        com.hiyo.grace.dispatcher.host.a r16 = this.f;
        if (r16 == null) goto L27;
        r1 = r16.hashCode();
    L27:
        return r15 + r1;
    L21:
        r14 = r13.hashCode();
        goto L22
    L17:
        r11 = r10.hashCode();
        goto L18
    L13:
        r8 = r7.hashCode();
        goto L14
    L9:
        r5 = r4.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final void i(@Nullable com.hiyo.grace.dispatcher.host.a r1) {
        this.e = r1;
    }

    public final void j(@Nullable d r1) {
        this.a = r1;
    }

    public final void k(@Nullable com.hiyo.grace.dispatcher.backup.a r1) {
        this.d = r1;
    }

    public final void l(@Nullable com.hiyo.grace.dispatcher.host.a r1) {
        this.f = r1;
    }

    @NotNull
    public String toString() {
        return "NetworkDispatcherConfig(netLib=" + this.a + ", cdnLists=" + this.b + ", backupServiceConfig=" + this.c + ", websocketBackupConfig=" + this.d + ", detectorServiceConfig=" + this.e + ", websocketDetectorConfig=" + this.f + ')';
    }
}
