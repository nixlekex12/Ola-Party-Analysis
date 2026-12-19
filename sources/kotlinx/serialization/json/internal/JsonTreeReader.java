package kotlinx.serialization.json.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class JsonTreeReader {

    @NotNull
    private final a a;
    private final boolean b;
    private int c;

    public JsonTreeReader(@NotNull kotlinx.serialization.json.e r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "configuration");
        Intrinsics.checkNotNullParameter(r3, "lexer");
        this.a = r3;
        this.b = r2.l();
    }

    public static final /* synthetic */ a a(JsonTreeReader r0) {
        return r0.a;
    }

    public static final /* synthetic */ kotlinx.serialization.json.g b(JsonTreeReader r0) {
        return r0.f();
    }

    public static final /* synthetic */ Object c(JsonTreeReader r0, kotlin.c r1, kotlin.coroutines.c r2) {
        return r0.h(r1, r2);
    }

    public static final /* synthetic */ kotlinx.serialization.json.s d(JsonTreeReader r0, boolean r1) {
        return r0.j(r1);
    }

    private final kotlinx.serialization.json.g f() {
        byte r0 = this.a.m();
        if (this.a.E() == 4) goto L26;
        ArrayList r1 = new ArrayList();
    L6:
        if (this.a.f() == false) goto L19;
        r1.add(e());
        r0 = this.a.m();
        if (r0 == 4) goto L6;
        a r5 = this.a;
        if (r0 != 9) goto L12;
        boolean r3 = true;
    L13:
        int r7 = a.a(r5);
        if (r3 == true) goto L6;
        a.y(r5, "Expected end of the array or comma", r7, null, 4, null);
        throw new KotlinNothingValueException();
    L12:
        r3 = false;
        goto L13
    L19:
        if (r0 != 8) goto L21;
        this.a.n((byte) 9);
    L23:
        return new kotlinx.serialization.json.b(r1);
    L21:
        if (r0 != 4) goto L23;
        a.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L26:
        a.y(this.a, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final kotlinx.serialization.json.g g() {
        return (kotlinx.serialization.json.g) kotlin.b.b(new kotlin.a(new JsonTreeReader$readDeepRecursive$1(this, null)), Unit.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009c -> B:27:0x00a6). Please report as a decompilation issue!!! */
    private final Object h(kotlin.c<Unit, kotlinx.serialization.json.g> r21, kotlin.coroutines.c<? super kotlinx.serialization.json.g> r22) {
        if ((r22 instanceof JsonTreeReader$readObject$2) == false) goto L7;
        JsonTreeReader$readObject$2 r2 = (JsonTreeReader$readObject$2) r22;
        int r3 = r2.label;
        if ((r3 & Integer.MIN_VALUE) == 0) goto L7;
        r2.label = r3 - Integer.MIN_VALUE;
    L8:
        Object r1 = r2.result;
        Object r4 = kotlin.coroutines.intrinsics.a.d();
        int r5 = r2.label;
        if (r5 == 0) goto L14;
        if (r5 != 1) goto L13;
        String r6 = (String) r2.L$3;
        LinkedHashMap r9 = (LinkedHashMap) r2.L$2;
        JsonTreeReader r10 = (JsonTreeReader) r2.L$1;
        kotlin.c r11 = (kotlin.c) r2.L$0;
        kotlin.n.b(r1);
        JsonTreeReader$readObject$2 r7 = r2;
        Object r8 = r4;
    L27:
        r9.put(r6, (kotlinx.serialization.json.g) r1);
        byte r12 = r10.a.m();
        if (r12 == 4) goto L33;
        if (r12 != 7) goto L31;
        byte r13 = r12;
    L34:
        if (r13 != 6) goto L36;
        r10.a.n((byte) 7);
    L38:
        return new JsonObject(r9);
    L36:
        if (r13 != 4) goto L38;
        a.y(r10.a, "Unexpected trailing comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L31:
        a.y(r10.a, "Expected end of the object or comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L33:
        Object r14 = r8;
        r13 = r12;
        kotlin.c r15 = r11;
    L18:
        if (r10.a.f() == false) goto L34;
        if (r10.b == false) goto L22;
        String r16 = r10.a.s();
    L23:
        r10.a.n((byte) 5);
        Unit r17 = Unit.a;
        r7.L$0 = r15;
        r7.L$1 = r10;
        r7.L$2 = r9;
        r7.L$3 = r16;
        r7.label = 1;
        Object r18 = r15.b(r17, r7);
        if (r18 != r14) goto L26;
        return r14;
    L26:
        r11 = r15;
        r1 = r18;
        Object r19 = r14;
        r6 = r16;
        r8 = r19;
        goto L27
    L22:
        r16 = r10.a.q();
        goto L23
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r1);
        byte r20 = this.a.n((byte) 6);
        if (this.a.E() == 4) goto L41;
        r10 = this;
        r9 = new LinkedHashMap();
        r14 = r4;
        r7 = r2;
        r13 = r20;
        r15 = r21;
        goto L18
    L41:
        a.y(this.a, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L7:
        r2 = new JsonTreeReader$readObject$2(this, r22);
        goto L8
    }

    private final kotlinx.serialization.json.g i() {
        byte r0 = this.a.n((byte) 6);
        if (this.a.E() == 4) goto L24;
        LinkedHashMap r2 = new LinkedHashMap();
    L6:
        if (this.a.f() == false) goto L17;
        if (this.b == false) goto L10;
        String r1 = this.a.s();
    L11:
        this.a.n((byte) 5);
        r2.put(r1, e());
        r0 = this.a.m();
        if (r0 == 4) goto L6;
        if (r0 == 7) goto L17;
        a.y(this.a, "Expected end of the object or comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L10:
        r1 = this.a.q();
    L17:
        if (r0 != 6) goto L19;
        this.a.n((byte) 7);
    L21:
        return new JsonObject(r2);
    L19:
        if (r0 != 4) goto L21;
        a.y(this.a, "Unexpected trailing comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L24:
        a.y(this.a, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final kotlinx.serialization.json.s j(boolean r3) {
        if (this.b == true) goto L7;
        if (r3 == false) goto L7;
        String r0 = this.a.q();
    L8:
        if (r3 == true) goto L14;
        if (Intrinsics.c(r0, "null") == false) goto L14;
        return JsonNull.INSTANCE;
    L14:
        return new kotlinx.serialization.json.n(r0, r3);
    L7:
        r0 = this.a.s();
        goto L8
    }

    @NotNull
    public final kotlinx.serialization.json.g e() {
        byte r0 = this.a.E();
        if (r0 == 1) goto L20;
        if (r0 != 0) goto L8;
        return j(false);
    L8:
        if (r0 != 6) goto L15;
        int r1 = this.c + 1;
        this.c = r1;
        if (r1 != 200) goto L12;
        kotlinx.serialization.json.g r2 = g();
    L13:
        this.c--;
        return r2;
    L12:
        r2 = i();
        goto L13
    L15:
        if (r0 == 8) goto L17;
        a.y(this.a, "Cannot begin reading element, unexpected token: " + r0, 0, null, 6, null);
        throw new KotlinNothingValueException();
    L17:
        return f();
    L20:
        return j(true);
    }
}
