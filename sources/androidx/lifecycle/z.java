package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.savedstate.SavedStateRegistry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class z {
    private static final Class[] e = null;
    final Map<String, Object> a;
    final Map<String, SavedStateRegistry.b> b;
    private final Map<String, Object> c;
    private final SavedStateRegistry.b d;

    class a implements SavedStateRegistry.b {
        final /* synthetic */ z a;

        a(z r1) {
            this.a = r1;
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        @NonNull
        public Bundle a() {
            Iterator r0 = new HashMap(this.a.b).entrySet().iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            Map.Entry r1 = (Map.Entry) r0.next();
            Bundle r2 = ((SavedStateRegistry.b) r1.getValue()).a();
            this.a.c((String) r1.getKey(), r2);
            goto L4
        L6:
            Set<String> r3 = this.a.a.keySet();
            ArrayList<? extends Parcelable> r4 = new ArrayList(r3.size());
            ArrayList<? extends Parcelable> r5 = new ArrayList(r4.size());
            Iterator<String> r6 = r3.iterator();
        L8:
            if (r6.hasNext() == false) goto L10;
            String r7 = r6.next();
            r4.add(r7);
            r5.add(this.a.a.get(r7));
            goto L8
        L10:
            Bundle r8 = new Bundle();
            r8.putParcelableArrayList("keys", r4);
            r8.putParcelableArrayList("values", r5);
            return r8;
        }
    }

    static {
        e = new Class[]{Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    }

    public z() {
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new a(this);
        this.a = new HashMap();
    }

    public z(@NonNull Map<String, Object> r2) {
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new a(this);
        this.a = new HashMap(r2);
    }

    static z a(@Nullable Bundle r4, @Nullable Bundle r5) {
        if (r4 != null) goto L6;
        if (r5 != null) goto L6;
        return new z();
    L6:
        HashMap r0 = new HashMap();
        if (r5 == null) goto L12;
        Iterator<String> r1 = r5.keySet().iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        String r2 = r1.next();
        r0.put(r2, r5.get(r2));
    L12:
        if (r4 == null) goto L14;
        ArrayList r6 = r4.getParcelableArrayList("keys");
        ArrayList r7 = r4.getParcelableArrayList("values");
        if (r6 == null) goto L27;
        if (r7 == null) goto L27;
        if (r6.size() != r7.size()) goto L27;
        int r3 = 0;
    L22:
        if (r3 >= r6.size()) goto L25;
        r0.put((String) r6.get(r3), r7.get(r3));
        r3 = r3 + 1;
        goto L22
    L25:
        return new z(r0);
    L27:
        throw new IllegalStateException("Invalid bundle passed as restored state");
    L14:
        return new z(r0);
    }

    private static void d(Object r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Class[] r0 = e;
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L11;
        if (r0[r2].isInstance(r4) == true) goto L8;
        r2 = r2 + 1;
        goto L5
    L8:
        return;
    L11:
        throw new IllegalArgumentException("Can't put value with type " + r4.getClass() + " into saved state");
    }

    @NonNull
    SavedStateRegistry.b b() {
        return this.d;
    }

    @MainThread
    public <T> void c(@NonNull String r2, @Nullable T r3) {
        d(r3);
        t r0 = (t) this.c.get(r2);
        if (r0 == null) goto L5;
        r0.q(r3);
        return;
    L5:
        this.a.put(r2, r3);
    }
}
