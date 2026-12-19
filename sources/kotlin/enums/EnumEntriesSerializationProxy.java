package kotlin.enums;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class EnumEntriesSerializationProxy<E extends Enum<E>> implements Serializable {

    @NotNull
    private static final a Companion = null;
    private static final long serialVersionUID = 0;

    @NotNull
    private final Class<E> c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public EnumEntriesSerializationProxy(@NotNull E[] r2) {
        Intrinsics.checkNotNullParameter(r2, "entries");
        Class<E> r3 = (Class<E>) r2.getClass().getComponentType();
        Intrinsics.e(r3);
        this.c = r3;
    }

    private final Object readResolve() {
        E[] r0 = this.c.getEnumConstants();
        Intrinsics.checkNotNullExpressionValue(r0, "c.enumConstants");
        return EnumEntriesKt.a(r0);
    }
}
