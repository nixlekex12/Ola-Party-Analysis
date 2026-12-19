package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class SerializedMap implements Externalizable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 0;

    @NotNull
    private Map<?, ?> map;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public SerializedMap() {
        this(j0.h());
    }

    public SerializedMap(@NotNull Map<?, ?> r2) {
        Intrinsics.checkNotNullParameter(r2, "map");
        this.map = r2;
    }

    private final Object readResolve() {
        return this.map;
    }

    @Override // java.io.Externalizable
    public void readExternal(@NotNull ObjectInput r6) {
        Intrinsics.checkNotNullParameter(r6, "input");
        byte r0 = r6.readByte();
        if (r0 != 0) goto L14;
        int r1 = r6.readInt();
        if (r1 < 0) goto L12;
        Map r2 = j0.c(r1);
        int r3 = 0;
    L7:
        if (r3 >= r1) goto L9;
        r2.put(r6.readObject(), r6.readObject());
        r3 = r3 + 1;
        goto L7
    L9:
        this.map = j0.b(r2);
        return;
    L12:
        throw new InvalidObjectException("Illegal size value: " + r1 + '.');
    L14:
        throw new InvalidObjectException("Unsupported flags value: " + r0);
    }

    @Override // java.io.Externalizable
    public void writeExternal(@NotNull ObjectOutput r4) {
        Intrinsics.checkNotNullParameter(r4, "output");
        r4.writeByte(0);
        r4.writeInt(this.map.size());
        Iterator<Map.Entry<?, ?>> r0 = this.map.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<?, ?> r1 = r0.next();
        r4.writeObject(r1.getKey());
        r4.writeObject(r1.getValue());
        goto L4
    }
}
