package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i {

    @NotNull
    public static final i a = null;

    @JvmField
    @NotNull
    public static final char[] b = null;

    @JvmField
    @NotNull
    public static final byte[] c = null;

    static {
        i r0 = new i();
        a = r0;
        b = new char[117];
        c = new byte[126];
        r0.f();
        r0.e();
    }

    private i() {
    }

    private final void a(char r1, char r2) {
        b(r1, r2);
    }

    private final void b(int r2, char r3) {
        if (r3 == 'u') goto L6;
        b[r3] = (char) r2;
        return;
    }

    private final void c(char r1, byte r2) {
        d(r1, r2);
    }

    private final void d(int r2, byte r3) {
        c[r2] = r3;
    }

    private final void e() {
        int r0 = 0;
    L4:
        if (r0 >= 33) goto L6;
        d(r0, (byte) 127);
        r0 = r0 + 1;
        goto L4
    L6:
        d(9, (byte) 3);
        d(10, (byte) 3);
        d(13, (byte) 3);
        d(32, (byte) 3);
        c(',', (byte) 4);
        c(':', (byte) 5);
        c('{', (byte) 6);
        c('}', (byte) 7);
        c('[', (byte) 8);
        c(']', (byte) 9);
        c('\"', (byte) 1);
        c('\\', (byte) 2);
    }

    private final void f() {
        int r0 = 0;
    L4:
        if (r0 >= 32) goto L6;
        b(r0, 'u');
        r0 = r0 + 1;
        goto L4
    L6:
        b(8, 'b');
        b(9, 't');
        b(10, 'n');
        b(12, 'f');
        b(13, 'r');
        a('/', '/');
        a('\"', '\"');
        a('\\', '\\');
    }
}
