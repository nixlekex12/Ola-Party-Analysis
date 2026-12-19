package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;

    @NotNull
    private String g;
    private boolean h;
    private boolean i;

    @NotNull
    private String j;
    private boolean k;
    private boolean l;

    @NotNull
    private kotlinx.serialization.modules.d m;

    public d(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "json");
        this.a = r2.g().e();
        this.b = r2.g().f();
        this.c = r2.g().g();
        this.d = r2.g().l();
        this.e = r2.g().b();
        this.f = r2.g().h();
        this.g = r2.g().i();
        this.h = r2.g().d();
        this.i = r2.g().k();
        this.j = r2.g().c();
        this.k = r2.g().a();
        this.l = r2.g().j();
        this.m = r2.a();
    }

    @NotNull
    public final e a() {
        if (this.i == false) goto L10;
        if (Intrinsics.c(this.j, "type") == true) goto L10;
        throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified".toString());
    L10:
        if (this.f == true) goto L17;
        if (Intrinsics.c(this.g, "    ") == true) goto L40;
        throw new IllegalArgumentException("Indent should not be specified when default printing mode is used".toString());
    L40:
        return new e(this.a, this.c, this.d, this.e, this.f, this.b, this.g, this.h, this.i, this.j, this.k, this.l);
    L17:
        if (Intrinsics.c(this.g, "    ") == true) goto L40;
        String r0 = this.g;
        boolean r1 = false;
        int r2 = 0;
    L19:
        boolean r4 = true;
        if (r2 >= r0.length()) goto L34;
        char r3 = r0.charAt(r2);
        if (r3 != ' ') goto L24;
    L31:
        if (r4 == false) goto L35;
        r2 = r2 + 1;
    L35:
        if (r1 == true) goto L40;
        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.g).toString());
    L24:
        if (r3 == '\t') goto L31;
        if (r3 == '\r') goto L31;
        if (r3 == '\n') goto L31;
        r4 = false;
        goto L31
    L34:
        r1 = true;
        goto L35
    }

    @NotNull
    public final kotlinx.serialization.modules.d b() {
        return this.m;
    }

    public final void c(boolean r1) {
        this.e = r1;
    }

    public final void d(boolean r1) {
        this.h = r1;
    }

    public final void e(boolean r1) {
        this.a = r1;
    }

    public final void f(boolean r1) {
        this.b = r1;
    }

    public final void g(boolean r1) {
        this.c = r1;
    }

    public final void h(boolean r1) {
        this.d = r1;
    }
}
