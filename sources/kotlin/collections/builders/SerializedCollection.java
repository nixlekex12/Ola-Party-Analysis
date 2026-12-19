package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class SerializedCollection implements Externalizable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 0;

    @NotNull
    private Collection<?> collection;
    private final int tag;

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

    public SerializedCollection() {
        this(r.m(), 0);
    }

    public SerializedCollection(@NotNull Collection<?> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "collection");
        this.collection = r2;
        this.tag = r3;
    }

    private final Object readResolve() {
        return this.collection;
    }

    @Override // java.io.Externalizable
    public void readExternal(@NotNull ObjectInput r6) {
        Intrinsics.checkNotNullParameter(r6, "input");
        byte r0 = r6.readByte();
        int r1 = r0 & 1;
        if ((r0 & (-2)) != 0) goto L25;
        int r2 = r6.readInt();
        if (r2 < 0) goto L23;
        int r3 = 0;
        if (r1 != 0) goto L9;
        List r4 = r.d(r2);
    L17:
        if (r3 >= r2) goto L19;
        r4.add(r6.readObject());
        r3 = r3 + 1;
        goto L17
    L19:
        Collection<?> r7 = r.a(r4);
    L20:
        this.collection = r7;
        return;
    L9:
        if (r1 != 1) goto L15;
        Set r5 = s0.b(r2);
    L11:
        if (r3 >= r2) goto L13;
        r5.add(r6.readObject());
        r3 = r3 + 1;
        goto L11
    L13:
        r7 = s0.a(r5);
        goto L20
    L15:
        throw new InvalidObjectException("Unsupported collection type tag: " + r1 + '.');
    L23:
        throw new InvalidObjectException("Illegal size value: " + r2 + '.');
    L25:
        throw new InvalidObjectException("Unsupported flags value: " + r0 + '.');
    }

    @Override // java.io.Externalizable
    public void writeExternal(@NotNull ObjectOutput r3) {
        Intrinsics.checkNotNullParameter(r3, "output");
        r3.writeByte(this.tag);
        r3.writeInt(this.collection.size());
        Iterator<?> r0 = this.collection.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r3.writeObject(r0.next());
        goto L4
    }
}
