package kmm.com.hummer.im._internals.bridge;

import android.content.SharedPreferences;
import kmm.com.hummer.im._internals.mq.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class j implements kmm.com.hummer.im._internals.shared.h {

    @NotNull
    public static final j a = null;

    @Metadata
    public static final class a implements kmm.com.hummer.im._internals.b.c<Long> {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.b.c
        public /* bridge */ /* synthetic */ Long a(SharedPreferences r1) {
            return b(r1);
        }

        @Nullable
        public Long b(@Nullable SharedPreferences r4) {
            if (r4 != null) goto L6;
            return null;
        L6:
            return Long.valueOf(r4.getLong(this.a, -1));
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im._internals.b.InterfaceC2747b {
        final /* synthetic */ String a;
        final /* synthetic */ long b;

        b(String r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.b.InterfaceC2747b
        public void a(@NotNull SharedPreferences.Editor r4) {
            Intrinsics.checkNotNullParameter(r4, "editor");
            r4.putLong(this.a, this.b);
        }
    }

    static {
        a = new j();
    }

    private j() {
    }

    private final String b(w.c r4) {
        String r2 = "local_sequence_id";
        if (r4.r() <= 0) goto L5;
        r2 = "local_sequence_id_" + r4.r();
    L5:
        String r0 = r4.s();
        if (r0 != null) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L14;
        return r2;
    L14:
        return r2 + '_' + r4.s();
    L8:
        if (r0.length() == 0) goto L11;
        r1 = false;
        goto L12
    }

    private final String k(w.d r6) {
        String r0 = r6.u();
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L12;
        StringBuilder r2 = new StringBuilder();
        r2.append(r6.s());
    L13:
        r2.append("_group_sys_seqid");
        String r3 = r2.toString();
        if (r6.t() > 0) goto L16;
        return r3;
    L16:
        return r6.t() + '_' + r3;
    L12:
        r2 = new StringBuilder();
        r2.append(r6.s());
        r2.append('_');
        r2.append(r6.u());
        goto L13
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L10
    }

    @Nullable
    public final Long a(@NotNull w.b r3) {
        Intrinsics.checkNotNullParameter(r3, "mode");
        if ((r3 instanceof w.c) == false) goto L6;
        String r4 = b((w.c) r3);
    L10:
        if (r4.length() != 0) goto L12;
        boolean r0 = true;
    L13:
        if (r0 == false) goto L17;
        return null;
    L17:
        return (Long) kmm.com.hummer.im._internals.b.c.a().k(new a(r4));
    L12:
        r0 = false;
        goto L13
    L6:
        if ((r3 instanceof w.d) == false) goto L8;
        r4 = k((w.d) r3);
        goto L10
    L8:
        r4 = "";
        goto L10
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] d() {
        return kmm.com.hummer.im._internals.b.c.a().d();
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
        kmm.com.hummer.im._internals.b.c.a().f();
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] g() {
        return kmm.com.hummer.im._internals.b.c.a().g();
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
        kmm.com.hummer.im._internals.b.c.a().h();
    }

    public final void m(@NotNull w.b r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "mode");
        if ((r3 instanceof w.c) == false) goto L6;
        String r5 = b((w.c) r3);
    L10:
        if (r5.length() != 0) goto L12;
        boolean r0 = true;
    L13:
        if (r0 == false) goto L15;
        return;
    L15:
        kmm.com.hummer.im._internals.b.c.a().m(new b(r5, r4));
        return;
    L12:
        r0 = false;
        goto L13
    L6:
        if ((r3 instanceof w.d) == false) goto L8;
        r5 = k((w.d) r3);
        goto L10
    L8:
        r5 = "";
        goto L10
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull kmm.com.hummer.im.model.completion.f r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        kmm.com.hummer.im._internals.b.c.a().s(r2);
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] v() {
        return kmm.com.hummer.im._internals.b.c.a().v();
    }
}
