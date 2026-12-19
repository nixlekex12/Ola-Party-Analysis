package kshark.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kshark.HeapObject;
import kshark.c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i {

    @NotNull
    public static final a h = null;

    @NotNull
    private final c0.i a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @Nullable
    private final Long d;

    @Nullable
    private final Long e;
    private final boolean f;
    private final boolean g;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final i a(@NotNull HeapObject.HeapInstance r10, @Nullable Long r11) {
            Intrinsics.checkNotNullParameter(r10, "weakRef");
            String r0 = r10.r();
            Long r1 = null;
            if (r11 == null) goto L5;
            long r2 = r11.longValue();
            kshark.h r4 = r10.l(r0, "watchUptimeMillis");
            Intrinsics.e(r4);
            Long r5 = r4.c().c();
            Intrinsics.e(r5);
            Long r7 = Long.valueOf(r2 - r5.longValue());
        L6:
            if (r11 == null) goto L12;
            kshark.h r3 = r10.l(r0, "retainedUptimeMillis");
            Intrinsics.e(r3);
            Long r6 = r3.c().c();
            Intrinsics.e(r6);
            long r8 = r6.longValue();
            long r9 = -1;
            if (r8 == (-1)) goto L11;
            r9 = r11.longValue() - r8;
        L11:
            r1 = Long.valueOf(r9);
        L12:
            Long r12 = r1;
            kshark.h r13 = r10.l(r0, "key");
            Intrinsics.e(r13);
            String r14 = r13.c().i();
            Intrinsics.e(r14);
            kshark.h r15 = r10.l(r0, "description");
            if (r15 != null) goto L15;
            r15 = r10.l(r0, "name");
        L15:
            if (r15 == null) goto L21;
            kshark.j r16 = r15.c();
            if (r16 == null) goto L21;
            String r17 = r16.i();
            if (r17 == null) goto L21;
        L22:
            kshark.h r18 = r10.l("java.lang.ref.Reference", "referent");
            Intrinsics.e(r18);
            return new i((c0.i) r18.c().f(), r14, r17, r7, r12);
        L21:
            r17 = "Unknown (legacy)";
            goto L22
        L5:
            r7 = null;
            goto L6
        }
    }

    static {
        h = new a(null);
    }

    public i(@NotNull c0.i r4, @NotNull String r5, @NotNull String r6, @Nullable Long r7, @Nullable Long r8) {
        Intrinsics.checkNotNullParameter(r4, "referent");
        Intrinsics.checkNotNullParameter(r5, "key");
        Intrinsics.checkNotNullParameter(r6, "description");
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = r7;
        this.e = r8;
        boolean r9 = true;
        if (r4.a() == 0) goto L5;
        boolean r10 = true;
    L6:
        this.f = r10;
        if (r8 != null) goto L9;
    L15:
        this.g = r9;
        return;
    L9:
        if (r8 == null) goto L15;
        if (r8.longValue() != (-1)) goto L15;
        r9 = false;
        goto L15
    L5:
        r10 = false;
        goto L6
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final boolean b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    @NotNull
    public final c0.i d() {
        return this.a;
    }

    @Nullable
    public final Long e() {
        return this.e;
    }

    @Nullable
    public final Long f() {
        return this.d;
    }

    public final boolean g() {
        return this.g;
    }
}
