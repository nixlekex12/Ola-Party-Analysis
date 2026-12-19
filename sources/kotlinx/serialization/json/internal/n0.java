package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class n0 extends a {

    @NotNull
    private final String e;

    public n0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.e = r2;
    }

    @Override // kotlinx.serialization.json.internal.a
    public /* bridge */ /* synthetic */ CharSequence C() {
        return P();
    }

    @Override // kotlinx.serialization.json.internal.a
    public int G(int r2) {
        if (r2 < P().length()) goto L7;
        return -1;
    L7:
        return r2;
    }

    @Override // kotlinx.serialization.json.internal.a
    public int I() {
        int r0 = this.a;
        if (r0 != (-1)) goto L6;
        return r0;
    L6:
        if (r0 >= P().length()) goto L16;
        char r1 = P().charAt(r0);
        if (r1 == ' ') goto L15;
        if (r1 == '\n') goto L15;
        if (r1 == '\r') goto L15;
        if (r1 != '\t') goto L16;
    L15:
        r0 = r0 + 1;
    L16:
        this.a = r0;
        return r0;
    }

    @Override // kotlinx.serialization.json.internal.a
    public boolean L() {
        int r0 = I();
        if (r0 != P().length()) goto L5;
    L11:
        return false;
    L5:
        if (r0 == (-1)) goto L11;
        if (P().charAt(r0) != ',') goto L11;
        this.a++;
        return true;
    }

    @NotNull
    protected String P() {
        return this.e;
    }

    @Override // kotlinx.serialization.json.internal.a
    public boolean f() {
        int r0 = this.a;
        if (r0 != (-1)) goto L6;
        return false;
    L6:
        if (r0 >= P().length()) goto L19;
        char r2 = P().charAt(r0);
        if (r2 == ' ') goto L18;
        if (r2 == '\n') goto L18;
        if (r2 == '\r') goto L18;
        if (r2 == '\t') goto L18;
        this.a = r0;
        return D(r2);
    L18:
        r0 = r0 + 1;
        goto L6
    L19:
        this.a = r0;
        return false;
    }

    @Override // kotlinx.serialization.json.internal.a
    @NotNull
    public String k() {
        o('\"');
        int r0 = this.a;
        int r1 = kotlin.text.h.g0(P(), '\"', r0, false, 4, null);
        if (r1 == (-1)) goto L13;
        int r2 = r0;
    L5:
        if (r2 >= r1) goto L11;
        if (P().charAt(r2) == '\\') goto L9;
        r2 = r2 + 1;
        goto L5
    L9:
        return r(P(), this.a, r2);
    L11:
        this.a = r1 + 1;
        String r3 = P().substring(r0, r1);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String…ing(startIndex, endIndex)");
        return r3;
    L13:
        z((byte) 1);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.json.internal.a
    @Nullable
    public String l(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "keyToMatch");
        int r0 = this.a;
    L25:
        th = move-exception;
        this.a = r0;
        throw th;
    L5:
        if (m() == 6) goto L8;
        this.a = r0;
        return null;
    L8:
        if (r6 == false) goto L10;
        String r1 = k();     // Catch: Throwable -> L25
    L12:
        if (Intrinsics.c(r1, r5) == true) goto L15;
        this.a = r0;
        return null;
    L15:
        if (m() == 5) goto L18;
        this.a = r0;
        return null;
    L18:
        if (r6 == false) goto L20;
        String r7 = q();     // Catch: Throwable -> L25
    L21:
        this.a = r0;
        return r7;
    L20:
        r7 = t();     // Catch: Throwable -> L25
        goto L21
    L10:
        r1 = t();     // Catch: Throwable -> L25
        goto L12
    }

    @Override // kotlinx.serialization.json.internal.a
    public byte m() {
        String r0 = P();
    L3:
        int r1 = this.a;
        if (r1 == (-1)) goto L10;
        if (r1 >= r0.length()) goto L16;
        int r2 = this.a;
        this.a = r2 + 1;
        byte r3 = b.a(r0.charAt(r2));
        if (r3 == 3) goto L3;
        return r3;
    L16:
        return 10;
    L10:
        return 10;
    }

    @Override // kotlinx.serialization.json.internal.a
    public void o(char r4) {
        if (this.a != (-1)) goto L5;
        N(r4);
    L5:
        String r0 = P();
    L7:
        if (this.a >= r0.length()) goto L20;
        int r1 = this.a;
        this.a = r1 + 1;
        char r2 = r0.charAt(r1);
        if (r2 == ' ') goto L7;
        if (r2 == '\n') goto L7;
        if (r2 == '\r') goto L7;
        if (r2 == '\t') goto L7;
        if (r2 == r4) goto L18;
        N(r4);
        goto L7
    L18:
        return;
    L20:
        N(r4);
    }
}
