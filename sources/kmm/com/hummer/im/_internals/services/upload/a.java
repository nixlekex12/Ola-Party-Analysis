package kmm.com.hummer.im._internals.services.upload;

import java.util.LinkedHashMap;
import java.util.Map;
import kmm.com.hummer.im._internals.shared.h;
import kmm.com.hummer.im.model.completion.f;
import kmm.com.hummer.im.service.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.reflect.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements e, h {

    @NotNull
    public static final C2778a b = null;

    @NotNull
    private final Map<String, Object> a;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.services.upload.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2778a {
        private C2778a() {
        }

        public /* synthetic */ C2778a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2778a(null);
    }

    public a() {
        this.a = new LinkedHashMap();
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public c<? extends Object>[] d() {
        return null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public c<? extends Object>[] g() {
        return new c[]{z.b(kmm.com.hummer.im._internals.services.user.a.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "completion");
        kmm.com.hummer.im.model.completion.a.d(r2);
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @Nullable
    public c<? extends Object>[] v() {
        return null;
    }
}
