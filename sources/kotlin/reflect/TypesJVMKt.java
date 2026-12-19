package kotlin.reflect;

import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class TypesJVMKt {
    public static final /* synthetic */ String a(Type r0) {
        return b(r0);
    }

    private static final String b(Type r2) {
        if ((r2 instanceof Class) == false) goto L10;
        Class r0 = (Class) r2;
        if (r0.isArray() == false) goto L7;
        Sequence r3 = kotlin.sequences.k.h(r2, TypesJVMKt$typeToString$unwrap$1.INSTANCE);
        String r4 = ((Class) kotlin.sequences.k.w(r3)).getName() + kotlin.text.h.F("[]", kotlin.sequences.k.m(r3));
    L8:
        Intrinsics.checkNotNullExpressionValue(r4, "{\n        if (type.isArr…   } else type.name\n    }");
        return r4;
    L7:
        r4 = r0.getName();
        goto L8
    L10:
        return r2.toString();
    }
}
