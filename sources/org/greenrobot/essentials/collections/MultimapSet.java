package org.greenrobot.essentials.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes12.dex */
public class MultimapSet<K, V> extends org.greenrobot.essentials.collections.a<K, V, Set<V>> {
    private final SetType b;

    public static final enum SetType extends Enum<SetType> {
        private static final /* synthetic */ SetType[] $VALUES = null;
        public static final SetType REGULAR = null;
        public static final SetType THREAD_SAFE = null;

        static {
            SetType r0 = new SetType("REGULAR", 0);
            REGULAR = r0;
            SetType r1 = new SetType("THREAD_SAFE", 1);
            THREAD_SAFE = r1;
            $VALUES = new SetType[]{r0, r1};
        }

        private SetType(String r1, int r2) {
            super(r1, r2);
        }

        public static SetType valueOf(String r1) {
            return (SetType) Enum.valueOf(SetType.class, r1);
        }

        public static SetType[] values() {
            return (SetType[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SetType.values().length];
            a = r0;
            r0[SetType.REGULAR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[SetType.THREAD_SAFE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    protected MultimapSet(Map<K, Set<V>> r1, SetType r2) {
        super(r1);
        this.b = r2;
    }

    public static <K, V> MultimapSet<K, V> i(SetType r2) {
        return new MultimapSet(new HashMap(), r2);
    }

    @Override // org.greenrobot.essentials.collections.a
    protected /* bridge */ /* synthetic */ Collection a() {
        return j();
    }

    protected Set<V> j() {
        int r0 = a.a[this.b.ordinal()];
        if (r0 == 1) goto L11;
        if (r0 != 2) goto L9;
        return new CopyOnWriteArraySet();
    L9:
        throw new IllegalStateException("Unknown set type: " + this.b);
    L11:
        return new HashSet();
    }
}
