package androidx.room;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class n0 {
    @NonNull
    public static <T extends RoomDatabase> RoomDatabase.a<T> a(@NonNull Context r1, @NonNull Class<T> r2, @NonNull String r3) {
        if (r3 == null) goto L8;
        if (r3.trim().length() == 0) goto L8;
        return new RoomDatabase.a(r1, r2, r3);
    L8:
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
    }

    @NonNull
    @RestrictTo
    public static <T, C> T b(@NonNull Class<C> r6, @NonNull String r7) {
        String r0 = r6.getPackage().getName();
        String r1 = r6.getCanonicalName();
        if (r0.isEmpty() == true) goto L6;
        r1 = r1.substring(r0.length() + 1);
    L6:
        String r8 = r1.replace('.', '_') + r7;
        if (r0.isEmpty() == false) goto L10;
        String r2 = r8;
    L11:
        return (T) Class.forName(r2, true, r6.getClassLoader()).newInstance();
    L10:
        r2 = r0 + "." + r8;     // Catch: InstantiationException -> L13 IllegalAccessException -> L15 ClassNotFoundException -> L17
    L18:
        throw new RuntimeException("cannot find implementation for " + r6.getCanonicalName() + ". " + r8 + " does not exist");
    L16:
        throw new RuntimeException("Cannot access the constructor" + r6.getCanonicalName());
    L14:
        throw new RuntimeException("Failed to create an instance of " + r6.getCanonicalName());
    }

    @NonNull
    public static <T extends RoomDatabase> RoomDatabase.a<T> c(@NonNull Context r2, @NonNull Class<T> r3) {
        return new RoomDatabase.a(r2, r3, null);
    }
}
