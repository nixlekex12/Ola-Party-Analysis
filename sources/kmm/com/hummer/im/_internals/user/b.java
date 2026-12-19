package kmm.com.hummer.im._internals.user;

import java.util.Set;
import kmm.com.hummer.im._internals.bridge.k;
import kmm.com.hummer.im._internals.e;
import kmm.com.hummer.im._internals.shared.c;
import kmm.com.hummer.im._internals.shared.h;
import kmm.com.hummer.im.d;
import kmm.com.hummer.im.model.completion.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b implements kmm.com.hummer.im._internals.services.user.a, h {

    @NotNull
    public static final a b = null;

    @Nullable
    private Set<String> a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0) {
            r0.b();
        }

        private final void b() {
            d r0 = d.a;
            e r1 = r0.v();
            kmm.com.hummer.im.model.id.e r2 = r0.u();
            c r3 = c.a;
            String[][] r4 = new String[4][];
            String[] r5 = new String[2];
            r5[0] = "area";
            String r6 = "null";
            if (r1 == null) goto L6;
            String r8 = r1.b();
            if (r8 == null) goto L6;
        L7:
            r5[1] = r8;
            r4[0] = r5;
            String[] r7 = new String[2];
            r7[0] = "type";
            if (r1 == null) goto L11;
            String r9 = r1.d();
            if (r9 == null) goto L11;
        L12:
            r7[1] = r9;
            r4[1] = r7;
            String[] r10 = new String[2];
            r10[0] = "name";
            if (r1 == null) goto L16;
            String r11 = r1.c();
            if (r11 == null) goto L16;
        L17:
            r10[1] = r11;
            r4[2] = r10;
            String[] r12 = new String[2];
            r12[0] = "uid";
            if (r2 == null) goto L23;
            String r13 = Long.valueOf(r2.a()).toString();
            if (r13 == null) goto L23;
            r6 = r13;
        L23:
            r12[1] = r6;
            r4[3] = r12;
            r3.a(40, "Open", r4);
            return;
        L16:
            r11 = "null";
        L11:
            r9 = "null";
        L6:
            r8 = "null";
            goto L7
        }
    }

    static {
        b = new a(null);
    }

    public b() {
    }

    @Override // kmm.com.hummer.im._internals.services.user.a
    public void a(@NotNull Set<String> r3, @Nullable f r4) {
        Intrinsics.checkNotNullParameter(r3, "tags");
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L6;
        r0.r(new kmm.com.hummer.im._internals.user.a(r3, r4));
        return;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] d() {
        return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im.service.a.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
        this.a = null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] g() {
        return null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        a.a(b);
        kmm.com.hummer.im.model.completion.a.d(r2);
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public kotlin.reflect.c<? extends Object>[] v() {
        return null;
    }
}
