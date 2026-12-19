package androidx.sqlite.db;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface k extends Closeable {

    public static abstract class a {
        public final int a;

        public a(int r1) {
            this.a = r1;
        }

        private void a(String r3) {
            if (r3.equalsIgnoreCase(":memory:") == false) goto L5;
            return;
        L5:
            if (r3.trim().length() == 0) goto L16;
            Log.w("SupportSQLite", "deleting the database file: " + r3);
            androidx.sqlite.db.b.a(new File(r3));     // Catch: Exception -> L10
            return;
        L10:
            e = move-exception;
            Log.w("SupportSQLite", "delete failed: ", e);
            return;
        }

        public void b(@NonNull j r1) {
        }

        public void c(@NonNull j r3) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + r3.D());
            if (r3.isOpen() == true) goto L6;
            a(r3.D());
            return;
        L6:
            List<Pair<String, String>> r0 = null;
            r0 = r3.F();     // Catch: Throwable -> L9 SQLiteException -> L28
        L9:
            th = move-exception;
            if (r0 == null) goto L18;
            Iterator<Pair<String, String>> r4 = r0.iterator();
        L16:
            if (r4.hasNext() == false) goto L19;
            a((String) r4.next().second);
        L19:
            throw th;
        L18:
            a(r3.D());
        L29:
            r3.close();     // Catch: Throwable -> L9 IOException -> L20
        L21:
            if (r0 == null) goto L26;
            Iterator<Pair<String, String>> r5 = r0.iterator();
        L24:
            if (r5.hasNext() == false) goto L35;
            a((String) r5.next().second);
            goto L24
        L35:
            return;
        L26:
            a(r3.D());
        }

        public abstract void d(@NonNull j r1);

        public abstract void e(@NonNull j r1, int r2, int r3);

        public void f(@NonNull j r1) {
        }

        public abstract void g(@NonNull j r1, int r2, int r3);
    }

    public static class b {

        @NonNull
        public final Context a;

        @Nullable
        public final String b;

        @NonNull
        public final a c;
        public final boolean d;

        public static class a {
            Context a;
            String b;
            a c;
            boolean d;

            a(@NonNull Context r1) {
                this.a = r1;
            }

            @NonNull
            public b a() {
                if (this.c == null) goto L18;
                if (this.a == null) goto L16;
                if (this.d == false) goto L14;
                if (TextUtils.isEmpty(this.b) == false) goto L14;
                throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
            L14:
                return new b(this.a, this.b, this.c, this.d);
            L16:
                throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
            L18:
                throw new IllegalArgumentException("Must set a callback to create the configuration.");
            }

            @NonNull
            public a b(@NonNull a r1) {
                this.c = r1;
                return this;
            }

            @NonNull
            public a c(@Nullable String r1) {
                this.b = r1;
                return this;
            }

            @NonNull
            public a d(boolean r1) {
                this.d = r1;
                return this;
            }
        }

        b(@NonNull Context r1, @Nullable String r2, @NonNull a r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @NonNull
        public static a a(@NonNull Context r1) {
            return new a(r1);
        }
    }

    public interface c {
        @NonNull
        k a(@NonNull b r1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @Nullable
    String getDatabaseName();

    @RequiresApi
    void setWriteAheadLoggingEnabled(boolean r1);

    j z();
}
