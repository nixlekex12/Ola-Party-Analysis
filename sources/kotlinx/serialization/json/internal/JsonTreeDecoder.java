package kotlinx.serialization.json.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
class JsonTreeDecoder extends c {

    @NotNull
    private final JsonObject f;

    @Nullable
    private final String g;

    @Nullable
    private final kotlinx.serialization.descriptors.f h;
    private int i;
    private boolean j;

    public JsonTreeDecoder(@NotNull kotlinx.serialization.json.a r2, @NotNull JsonObject r3, @Nullable String r4, @Nullable kotlinx.serialization.descriptors.f r5) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "value");
        super(r2, r3, null);
        this.f = r3;
        this.g = r4;
        this.h = r5;
    }

    public /* synthetic */ JsonTreeDecoder(kotlinx.serialization.json.a r2, JsonObject r3, String r4, kotlinx.serialization.descriptors.f r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = null;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = null;
    L8:
        this(r2, r3, r4, r5);
    }

    private final boolean u0(kotlinx.serialization.descriptors.f r2, int r3) {
        if (d().g().f() == false) goto L5;
    L9:
        boolean r4 = false;
    L10:
        this.j = r4;
        return r4;
    L5:
        if (r2.j(r3) == true) goto L9;
        if (r2.d(r3).b() == false) goto L9;
        r4 = true;
        goto L10
    }

    private final boolean v0(kotlinx.serialization.descriptors.f r5, int r6, String r7) {
        kotlinx.serialization.json.a r0 = d();
        kotlinx.serialization.descriptors.f r8 = r5.d(r6);
        if (r8.b() == true) goto L8;
        if ((U(r7) instanceof JsonNull) == false) goto L8;
        return true;
    L8:
        if (Intrinsics.c(r8.e(), kotlinx.serialization.descriptors.h.b.a) == false) goto L20;
        kotlinx.serialization.json.g r9 = U(r7);
        String r3 = null;
        if ((r9 instanceof kotlinx.serialization.json.s) == false) goto L12;
        kotlinx.serialization.json.s r10 = (kotlinx.serialization.json.s) r9;
    L13:
        if (r10 == null) goto L15;
        r3 = kotlinx.serialization.json.i.f(r10);
    L15:
        if (r3 == null) goto L20;
        if (JsonNamesMapKt.d(r8, r0, r3) != (-3)) goto L20;
        return true;
    L12:
        r10 = null;
    L20:
        return false;
    }

    @Override // kotlinx.serialization.internal.c1
    @NotNull
    protected String K(@NotNull kotlinx.serialization.descriptors.f r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "desc");
        String r0 = r5.g(r6);
        if (this.e.j() == true) goto L6;
        return r0;
    L6:
        if (w0().keySet().contains(r0) == false) goto L8;
        return r0;
    L8:
        Map r7 = (Map) kotlinx.serialization.json.u.a(d()).b(r5, JsonNamesMapKt.c(), new JsonTreeDecoder$elementName$alternativeNamesMap$1(r5));
        Iterator<T> r1 = w0().keySet().iterator();
    L10:
        if (r1.hasNext() == false) goto L20;
        Object r2 = r1.next();
        Integer r3 = (Integer) r7.get((String) r2);
        if (r3 != null) goto L15;
    L17:
        boolean r4 = false;
    L18:
        if (r4 == false) goto L10;
    L21:
        String r8 = (String) r2;
        if (r8 != null) goto L25;
        return r0;
    L25:
        return r8;
    L15:
        if (r3.intValue() != r6) goto L17;
        r4 = true;
        goto L18
    L20:
        r2 = null;
        goto L21
    }

    @Override // kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "descriptor");
    L4:
        if (this.i >= r4.f()) goto L14;
        int r0 = this.i;
        this.i = r0 + 1;
        String r1 = L(r4, r0);
        int r2 = this.i - 1;
        this.j = false;
        if (w0().containsKey(r1) == true) goto L10;
        if (u0(r4, r2) == false) goto L4;
    L10:
        if (this.e.d() == false) goto L13;
        if (v0(r4, r2, r1) == true) goto L4;
    L13:
        return r2;
    L14:
        return -1;
    }

    @Override // kotlinx.serialization.json.internal.c
    @NotNull
    protected kotlinx.serialization.json.g U(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        return (kotlinx.serialization.json.g) kotlin.collections.j0.i(w0(), r2);
    }

    @Override // kotlinx.serialization.json.internal.c, kotlinx.serialization.encoding.e
    @NotNull
    public kotlinx.serialization.encoding.c b(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (r2 != this.h) goto L6;
        return this;
    L6:
        return super.b(r2);
    }

    @Override // kotlinx.serialization.json.internal.c, kotlinx.serialization.encoding.c
    public void c(@NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "descriptor");
        if (this.e.g() == false) goto L5;
        return;
    L5:
        if ((r4.e() instanceof kotlinx.serialization.descriptors.d) == false) goto L8;
        return;
    L8:
        if (this.e.j() == true) goto L10;
        Set<String> r5 = kotlinx.serialization.internal.q0.a(r4);
    L17:
        Iterator<String> r0 = w0().keySet().iterator();
    L19:
        if (r0.hasNext() == false) goto L35;
        String r1 = r0.next();
        if (r5.contains(r1) == true) goto L19;
        if (Intrinsics.c(r1, this.g) == true) goto L19;
        throw w.g(r1, w0().toString());
    L35:
        return;
    L10:
        Set<String> r2 = kotlinx.serialization.internal.q0.a(r4);
        Map r6 = (Map) kotlinx.serialization.json.u.a(d()).a(r4, JsonNamesMapKt.c());
        if (r6 == null) goto L13;
        Set r7 = r6.keySet();
    L14:
        if (r7 != null) goto L16;
        r7 = s0.d();
    L16:
        r5 = s0.j(r2, r7);
        goto L17
    L13:
        r7 = null;
        goto L14
    }

    @Override // kotlinx.serialization.json.internal.c, kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.e
    public boolean e0() {
        if (this.j == false) goto L5;
    L7:
        return false;
    L5:
        if (super.e0() == false) goto L7;
        return true;
    }

    @Override // kotlinx.serialization.json.internal.c
    public /* bridge */ /* synthetic */ kotlinx.serialization.json.g s0() {
        return w0();
    }

    @NotNull
    public JsonObject w0() {
        return this.f;
    }
}
