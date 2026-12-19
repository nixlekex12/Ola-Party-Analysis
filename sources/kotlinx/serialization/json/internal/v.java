package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class v extends kotlinx.serialization.encoding.a {

    @NotNull
    private final a a;

    @NotNull
    private final kotlinx.serialization.modules.d b;

    public v(@NotNull a r2, @NotNull kotlinx.serialization.json.a r3) {
        Intrinsics.checkNotNullParameter(r2, "lexer");
        Intrinsics.checkNotNullParameter(r3, "json");
        this.a = r2;
        this.b = r3.a();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public int P() {
        a r0 = this.a;
        String r1 = r0.s();
        return kotlin.text.x.d(r1);
    L5:
        a.y(r0, "Failed to parse type 'UInt' for input '" + r1 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // kotlinx.serialization.encoding.e, kotlinx.serialization.encoding.c
    @NotNull
    public kotlinx.serialization.modules.d a() {
        return this.b;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public long j() {
        a r0 = this.a;
        String r1 = r0.s();
        return kotlin.text.x.g(r1);
    L5:
        a.y(r0, "Failed to parse type 'ULong' for input '" + r1 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public byte k0() {
        a r0 = this.a;
        String r1 = r0.s();
        return kotlin.text.x.a(r1);
    L5:
        a.y(r0, "Failed to parse type 'UByte' for input '" + r1 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public short q() {
        a r0 = this.a;
        String r1 = r0.s();
        return kotlin.text.x.j(r1);
    L5:
        a.y(r0, "Failed to parse type 'UShort' for input '" + r1 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }
}
