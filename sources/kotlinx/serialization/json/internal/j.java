package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class j {

    @JvmField
    @NotNull
    public final h0 a;
    private boolean b;

    public j(@NotNull h0 r2) {
        Intrinsics.checkNotNullParameter(r2, "writer");
        this.a = r2;
        this.b = true;
    }

    public final boolean a() {
        return this.b;
    }

    public void b() {
        this.b = true;
    }

    public void c() {
        this.b = false;
    }

    public void d(byte r4) {
        this.a.writeLong(r4);
    }

    public final void e(char r2) {
        this.a.a(r2);
    }

    public void f(double r2) {
        this.a.c(String.valueOf(r2));
    }

    public void g(float r2) {
        this.a.c(String.valueOf(r2));
    }

    public void h(int r4) {
        this.a.writeLong(r4);
    }

    public void i(long r2) {
        this.a.writeLong(r2);
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "v");
        this.a.c(r2);
    }

    public void k(short r4) {
        this.a.writeLong(r4);
    }

    public void l(boolean r2) {
        this.a.c(String.valueOf(r2));
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.a.b(r2);
    }

    protected final void n(boolean r1) {
        this.b = r1;
    }

    public void o() {
    }

    public void p() {
    }
}
