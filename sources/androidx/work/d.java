package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.room.TypeConverter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static final String b = null;
    public static final d c = null;
    Map<String, Object> a;

    public static final class a {
        private Map<String, Object> a;

        public a() {
            this.a = new HashMap();
        }

        @NonNull
        public d a() {
            d r0 = new d(this.a);
            d.k(r0);
            return r0;
        }

        @NonNull
        @RestrictTo
        public a b(@NonNull String r4, @Nullable Object r5) {
            if (r5 != null) goto L4;
            this.a.put(r4, null);
        L54:
            return this;
        L4:
            Class<?> r0 = r5.getClass();
            if (r0 != Boolean.class) goto L7;
        L53:
            this.a.put(r4, r5);
            goto L54
        L7:
            if (r0 == Byte.class) goto L53;
            if (r0 == Integer.class) goto L53;
            if (r0 == Long.class) goto L53;
            if (r0 == Float.class) goto L53;
            if (r0 == Double.class) goto L53;
            if (r0 == String.class) goto L53;
            if (r0 == Boolean[].class) goto L53;
            if (r0 == Byte[].class) goto L53;
            if (r0 == Integer[].class) goto L53;
            if (r0 == Long[].class) goto L53;
            if (r0 == Float[].class) goto L53;
            if (r0 == Double[].class) goto L53;
            if (r0 == String[].class) goto L53;
            if (r0 != boolean[].class) goto L37;
            this.a.put(r4, d.a((boolean[]) r5));
            goto L54
        L37:
            if (r0 != byte[].class) goto L40;
            this.a.put(r4, d.b((byte[]) r5));
            goto L54
        L40:
            if (r0 != int[].class) goto L43;
            this.a.put(r4, d.e((int[]) r5));
            goto L54
        L43:
            if (r0 != long[].class) goto L46;
            this.a.put(r4, d.f((long[]) r5));
            goto L54
        L46:
            if (r0 != float[].class) goto L49;
            this.a.put(r4, d.d((float[]) r5));
            goto L54
        L49:
            if (r0 != double[].class) goto L52;
            this.a.put(r4, d.c((double[]) r5));
            goto L54
        L52:
            throw new IllegalArgumentException(String.format("Key %s has invalid type %s", new Object[]{r4, r0}));
        }

        @NonNull
        public a c(@NonNull d r1) {
            d(r1.a);
            return this;
        }

        @NonNull
        public a d(@NonNull Map<String, Object> r3) {
            Iterator<Map.Entry<String, Object>> r4 = r3.entrySet().iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            Map.Entry<String, Object> r0 = r4.next();
            b(r0.getKey(), r0.getValue());
            goto L4
        L6:
            return this;
        }

        @NonNull
        public a e(@NonNull String r2, @Nullable String r3) {
            this.a.put(r2, r3);
            return this;
        }
    }

    static {
        b = j.f("Data");
        c = new a().a();
    }

    d() {
    }

    public d(@NonNull d r2) {
        this.a = new HashMap(r2.a);
    }

    @RestrictTo
    public d(@NonNull Map<String, ?> r2) {
        this.a = new HashMap(r2);
    }

    @NonNull
    @RestrictTo
    public static Boolean[] a(@NonNull boolean[] r3) {
        Boolean[] r0 = new Boolean[r3.length];
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L6;
        r0[r1] = Boolean.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NonNull
    @RestrictTo
    public static Byte[] b(@NonNull byte[] r3) {
        Byte[] r0 = new Byte[r3.length];
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L6;
        r0[r1] = Byte.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NonNull
    @RestrictTo
    public static Double[] c(@NonNull double[] r4) {
        Double[] r0 = new Double[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L6;
        r0[r1] = Double.valueOf(r4[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NonNull
    @RestrictTo
    public static Float[] d(@NonNull float[] r3) {
        Float[] r0 = new Float[r3.length];
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L6;
        r0[r1] = Float.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NonNull
    @RestrictTo
    public static Integer[] e(@NonNull int[] r3) {
        Integer[] r0 = new Integer[r3.length];
        int r1 = 0;
    L4:
        if (r1 >= r3.length) goto L6;
        r0[r1] = Integer.valueOf(r3[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NonNull
    @RestrictTo
    public static Long[] f(@NonNull long[] r4) {
        Long[] r0 = new Long[r4.length];
        int r1 = 0;
    L4:
        if (r1 >= r4.length) goto L6;
        r0[r1] = Long.valueOf(r4[r1]);
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    @NonNull
    @TypeConverter
    public static d g(@NonNull byte[] r7) {
        if (r7.length > 10240) goto L50;
        HashMap r1 = new HashMap();
        ByteArrayInputStream r2 = new ByteArrayInputStream(r7);
        ObjectInputStream r8 = null;
        ObjectInputStream r3 = new ObjectInputStream(r2);     // Catch: Throwable -> L20 ClassNotFoundException -> L22 IOException -> L24
        int r9 = r3.readInt();     // Catch: ClassNotFoundException -> L16 IOException -> L18 Throwable -> L38
    L7:
        if (r9 <= 0) goto L58;
        r1.put(r3.readUTF(), r3.readObject());     // Catch: ClassNotFoundException -> L16 IOException -> L18 Throwable -> L38
        r9 = r9 - 1;
        goto L7
    L58:
        r3.close();     // Catch: IOException -> L12
    L14:
        r2.close();     // Catch: IOException -> L34
    L60:
    L37:
        return new d(r1);
    L12:
        e = move-exception;
        Log.e(b, "Error in Data#fromByteArray: ", e);
    L18:
        Throwable e = e;
    L26:
        Log.e(b, "Error in Data#fromByteArray: ", e);     // Catch: Throwable -> L38
        if (r3 != null) goto L54;
    L32:
        r2.close();     // Catch: IOException -> L34
        goto L60
    L54:
        r3.close();     // Catch: IOException -> L30
    L30:
        e = move-exception;
        Log.e(b, "Error in Data#fromByteArray: ", e);
    L16:
        e = e;
        goto L26
    L38:
        Throwable th = th;
    L39:
        if (0 != 0) goto L56;
    L51:
        r2.close();     // Catch: IOException -> L46
        throw th;
    L46:
        e = move-exception;
        Log.e(b, "Error in Data#fromByteArray: ", e);
        throw th;
    L56:
        r8.close();     // Catch: IOException -> L42
    L42:
        e = move-exception;
        Log.e(b, "Error in Data#fromByteArray: ", e);
    L24:
        e = e;
    L25:
        Throwable r6 = e;
        r3 = null;
        e = r6;
    L22:
        e = e;
    L20:
        th = move-exception;
        th = th;
    L34:
        e = move-exception;
        Log.e(b, "Error in Data#fromByteArray: ", e);
        goto L37
    L50:
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    }

    @NonNull
    @TypeConverter
    @RestrictTo
    public static byte[] k(@NonNull d r5) {
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
        ObjectOutputStream r2 = null;
        ObjectOutputStream r3 = new ObjectOutputStream(r1);     // Catch: Throwable -> L27 IOException -> L29
        r3.writeInt(r5.j());     // Catch: Throwable -> L23 IOException -> L25
        Iterator<Map.Entry<String, Object>> r6 = r5.a.entrySet().iterator();     // Catch: Throwable -> L23 IOException -> L25
    L6:
        if (r6.hasNext() == false) goto L57;
        Map.Entry<String, Object> r4 = r6.next();     // Catch: Throwable -> L23 IOException -> L25
        r3.writeUTF(r4.getKey());     // Catch: Throwable -> L23 IOException -> L25
        r3.writeObject(r4.getValue());     // Catch: Throwable -> L23 IOException -> L25
    L57:
        r3.close();     // Catch: IOException -> L11
    L51:
        r1.close();     // Catch: IOException -> L15
    L18:
        if (r1.size() > 10240) goto L22;
        return r1.toByteArray();
    L22:
        throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
    L15:
        e = move-exception;
        Log.e(b, "Error in Data#toByteArray: ", e);
    L11:
        e = move-exception;
        Log.e(b, "Error in Data#toByteArray: ", e);
    L25:
        e = e;
        r2 = r3;
    L30:
        Log.e(b, "Error in Data#toByteArray: ", e);     // Catch: Throwable -> L27
        byte[] r7 = r1.toByteArray();     // Catch: Throwable -> L27
        if (r2 != null) goto L63;
    L53:
        r1.close();     // Catch: IOException -> L38
    L40:
        return r7;
    L38:
        e = move-exception;
        Log.e(b, "Error in Data#toByteArray: ", e);
        goto L40
    L63:
        r2.close();     // Catch: IOException -> L34
    L34:
        e = move-exception;
        Log.e(b, "Error in Data#toByteArray: ", e);
    L23:
        th = th;
        r2 = r3;
    L41:
        if (r2 == null) goto L61;
        r2.close();     // Catch: IOException -> L44
    L44:
        e = move-exception;
        Log.e(b, "Error in Data#toByteArray: ", e);
    L61:
        r1.close();     // Catch: IOException -> L48
        throw th;
    L48:
        e = move-exception;
        Log.e(b, "Error in Data#toByteArray: ", e);
        throw th;
    L27:
        th = th;
    L29:
        e = e;
        goto L30
    }

    public boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L32:
        return false;
    L8:
        if (d.class != r7.getClass()) goto L32;
        d r8 = (d) r7;
        Set<String> r2 = this.a.keySet();
        if (r2.equals(r8.a.keySet()) == true) goto L13;
        return false;
    L13:
        Iterator<String> r3 = r2.iterator();
    L15:
        if (r3.hasNext() == false) goto L31;
        String r4 = r3.next();
        Object r5 = this.a.get(r4);
        Object r6 = r8.a.get(r4);
        if (r5 == null) goto L26;
        if (r6 == null) goto L26;
        if ((r5 instanceof Object[]) == true) goto L23;
    L25:
        boolean r9 = r5.equals(r6);
    L29:
        if (r9 == true) goto L15;
        return false;
    L23:
        if ((r6 instanceof Object[]) == false) goto L25;
        r9 = Arrays.deepEquals((Object[]) r5, (Object[]) r6);
    L26:
        if (r5 != r6) goto L28;
        r9 = true;
        goto L29
    L28:
        r9 = false;
        goto L29
    L31:
        return true;
    }

    @NonNull
    public Map<String, Object> h() {
        return Collections.unmodifiableMap(this.a);
    }

    public int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Nullable
    public String i(@NonNull String r2) {
        Object r3 = this.a.get(r2);
        if ((r3 instanceof String) == true) goto L5;
        return null;
    L5:
        return (String) r3;
    }

    @RestrictTo
    @VisibleForTesting
    public int j() {
        return this.a.size();
    }

    @NonNull
    public String toString() {
        StringBuilder r0 = new StringBuilder("Data {");
        if (this.a.isEmpty() == true) goto L12;
        Iterator<String> r1 = this.a.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        String r2 = r1.next();
        r0.append(r2);
        r0.append(" : ");
        Object r3 = this.a.get(r2);
        if ((r3 instanceof Object[]) == false) goto L10;
        r0.append(Arrays.toString((Object[]) r3));
    L11:
        r0.append(", ");
        goto L6
    L10:
        r0.append(r3);
    L12:
        r0.append("}");
        return r0.toString();
    }
}
