package androidx.room.util;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Index;
import androidx.sqlite.db.j;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class g {
    public final String a;
    public final Map<String, a> b;
    public final Set<b> c;

    @Nullable
    public final Set<d> d;

    public static final class a {
        public final String a;
        public final String b;

        @ColumnInfo.SQLiteTypeAffinity
        public final int c;
        public final boolean d;
        public final int e;
        public final String f;
        private final int g;

        public a(String r1, String r2, boolean r3, int r4, String r5, int r6) {
            this.a = r1;
            this.b = r2;
            this.d = r3;
            this.e = r4;
            this.c = c(r2);
            this.f = r5;
            this.g = r6;
        }

        private static boolean a(@NonNull String r6) {
            if (r6.length() != 0) goto L5;
            return false;
        L5:
            int r0 = 0;
            int r2 = 0;
        L7:
            if (r0 >= r6.length()) goto L22;
            char r3 = r6.charAt(r0);
            if (r0 != 0) goto L12;
            if (r3 == '(') goto L12;
            return false;
        L12:
            if (r3 != '(') goto L15;
            r2 = r2 + 1;
        L21:
            r0 = r0 + 1;
            goto L7
        L15:
            if (r3 != ')') goto L21;
            r2 = r2 - 1;
            if (r2 != 0) goto L21;
            if (r0 == (r6.length() - 1)) goto L21;
            return false;
        L22:
            if (r2 != 0) goto L32;
            return true;
        L32:
            return false;
        }

        public static boolean b(@NonNull String r3, @Nullable String r4) {
            if (r4 != null) goto L6;
            return false;
        L6:
            if (r3.equals(r4) == false) goto L9;
            return true;
        L9:
            if (a(r3) == true) goto L11;
            return false;
        L11:
            return r3.substring(1, r3.length() - 1).trim().equals(r4);
        }

        @ColumnInfo.SQLiteTypeAffinity
        private static int c(@Nullable String r2) {
            if (r2 != null) goto L5;
            return 5;
        L5:
            String r3 = r2.toUpperCase(Locale.US);
            if (r3.contains("INT") == false) goto L10;
            return 3;
        L10:
            if (r3.contains("CHAR") == false) goto L12;
            return 2;
        L12:
            if (r3.contains("CLOB") == false) goto L14;
            return 2;
        L14:
            if (r3.contains("TEXT") == false) goto L17;
            return 2;
        L17:
            if (r3.contains("BLOB") == false) goto L20;
            return 5;
        L20:
            if (r3.contains("REAL") == false) goto L22;
            return 4;
        L22:
            if (r3.contains("FLOA") == false) goto L24;
            return 4;
        L24:
            if (r3.contains("DOUB") == true) goto L33;
            return 1;
        L33:
            return 4;
        }

        public boolean equals(Object r6) {
            if (this != r6) goto L6;
            return true;
        L6:
            if ((r6 instanceof a) == true) goto L8;
            return false;
        L8:
            a r7 = (a) r6;
            if (this.e == r7.e) goto L12;
            return false;
        L12:
            if (this.a.equals(r7.a) == true) goto L15;
            return false;
        L15:
            if (this.d == r7.d) goto L18;
            return false;
        L18:
            if (this.g != 1) goto L27;
            if (r7.g != 2) goto L27;
            String r1 = this.f;
            if (r1 == null) goto L27;
            if (b(r1, r7.f) == true) goto L27;
            return false;
        L27:
            if (this.g == 2) goto L29;
        L35:
            int r2 = this.g;
            if (r2 == 0) goto L48;
            if (r2 != r7.g) goto L48;
            String r3 = this.f;
            if (r3 == null) goto L45;
            if (b(r3, r7.f) == true) goto L48;
        L46:
            return false;
        L45:
            if (r7.f != null) goto L46;
        L48:
            if (this.c == r7.c) goto L52;
            return false;
        L52:
            return true;
        L29:
            if (r7.g != 1) goto L35;
            String r4 = r7.f;
            if (r4 == null) goto L35;
            if (b(r4, this.f) == true) goto L35;
            return false;
        }

        public int hashCode() {
            int r0 = ((this.a.hashCode() * 31) + this.c) * 31;
            if (this.d == false) goto L5;
            int r1 = 1231;
        L7:
            return ((r0 + r1) * 31) + this.e;
        L5:
            r1 = 1237;
            goto L7
        }

        public String toString() {
            return "Column{name='" + this.a + "', type='" + this.b + "', affinity='" + this.c + "', notNull=" + this.d + ", primaryKeyPosition=" + this.e + ", defaultValue='" + this.f + "'}";
        }
    }

    @RestrictTo
    public static final class b {

        @NonNull
        public final String a;

        @NonNull
        public final String b;

        @NonNull
        public final String c;

        @NonNull
        public final List<String> d;

        @NonNull
        public final List<String> e;

        public b(@NonNull String r1, @NonNull String r2, @NonNull String r3, @NonNull List<String> r4, @NonNull List<String> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = Collections.unmodifiableList(r4);
            this.e = Collections.unmodifiableList(r5);
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof b) == true) goto L8;
            return false;
        L8:
            b r5 = (b) r4;
            if (this.a.equals(r5.a) == true) goto L12;
            return false;
        L12:
            if (this.b.equals(r5.b) == true) goto L15;
            return false;
        L15:
            if (this.c.equals(r5.c) == true) goto L18;
            return false;
        L18:
            if (this.d.equals(r5.d) == true) goto L21;
            return false;
        L21:
            return this.e.equals(r5.e);
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + "', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
        }
    }

    @RestrictTo
    static class c implements Comparable<c> {
        final int a;
        final int b;
        final String c;
        final String d;

        c(int r1, int r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public int a(@NonNull c r3) {
            int r0 = this.a - r3.a;
            if (r0 == 0) goto L5;
            return r0;
        L5:
            return this.b - r3.b;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@NonNull c r1) {
            return a(r1);
        }
    }

    @RestrictTo
    public static final class d {
        public final String a;
        public final boolean b;
        public final List<String> c;
        public final List<String> d;

        public d(String r2, boolean r3, List<String> r4) {
            this(r2, r3, r4, null);
        }

        public d(String r1, boolean r2, List<String> r3, List<String> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            if (r4 != null) goto L5;
        L6:
            r4 = Collections.nCopies(r3.size(), Index.Order.ASC.name());
        L7:
            this.d = r4;
            return;
        L5:
            if (r4.size() != 0) goto L7;
            goto L6
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof d) == true) goto L8;
            return false;
        L8:
            d r5 = (d) r4;
            if (this.b == r5.b) goto L12;
            return false;
        L12:
            if (this.c.equals(r5.c) == true) goto L15;
            return false;
        L15:
            if (this.d.equals(r5.d) == true) goto L18;
            return false;
        L18:
            if (this.a.startsWith("index_") == false) goto L22;
            return r5.a.startsWith("index_");
        L22:
            return this.a.equals(r5.a);
        }

        public int hashCode() {
            if (this.a.startsWith("index_") == false) goto L5;
            int r0 = -1184239155;
        L7:
            return (((((r0 * 31) + (this.b ? 1 : 0)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        L5:
            r0 = this.a.hashCode();
            goto L7
        }

        public String toString() {
            return "Index{name='" + this.a + "', unique=" + this.b + ", columns=" + this.c + ", orders=" + this.d + '}';
        }
    }

    public g(String r1, Map<String, a> r2, Set<b> r3, Set<d> r4) {
        this.a = r1;
        this.b = Collections.unmodifiableMap(r2);
        this.c = Collections.unmodifiableSet(r3);
        if (r4 != null) goto L5;
        Set<d> r5 = null;
    L6:
        this.d = r5;
        return;
    L5:
        r5 = Collections.unmodifiableSet(r4);
        goto L6
    }

    public static g a(j r3, String r4) {
        return new g(r4, b(r3, r4), d(r3, r4), f(r3, r4));
    }

    private static Map<String, a> b(j r14, String r15) {
        Cursor r16 = r14.X("PRAGMA table_info(`" + r15 + "`)");
        HashMap r17 = new HashMap();
    L16:
        th = move-exception;
        r16.close();
        throw th;
    L4:
        if (r16.getColumnCount() <= 0) goto L14;
        int r0 = r16.getColumnIndex("name");     // Catch: Throwable -> L16
        int r1 = r16.getColumnIndex("type");     // Catch: Throwable -> L16
        int r2 = r16.getColumnIndex("notnull");     // Catch: Throwable -> L16
        int r3 = r16.getColumnIndex("pk");     // Catch: Throwable -> L16
        int r4 = r16.getColumnIndex("dflt_value");     // Catch: Throwable -> L16
    L7:
        if (r16.moveToNext() == false) goto L14;
        String r5 = r16.getString(r0);     // Catch: Throwable -> L16
        String r8 = r16.getString(r1);     // Catch: Throwable -> L16
        if (r16.getInt(r2) == 0) goto L11;
        boolean r9 = true;
    L12:
        r17.put(r5, new a(r5, r8, r9, r16.getInt(r3), r16.getString(r4), 2));     // Catch: Throwable -> L16
        goto L7
    L11:
        r9 = false;
    L14:
        r16.close();
        return r17;
    }

    private static List<c> c(Cursor r12) {
        int r0 = r12.getColumnIndex("id");
        int r1 = r12.getColumnIndex("seq");
        int r2 = r12.getColumnIndex(RemoteMessageConst.FROM);
        int r3 = r12.getColumnIndex(RemoteMessageConst.TO);
        int r4 = r12.getCount();
        ArrayList r5 = new ArrayList();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r12.moveToPosition(r6);
        r5.add(new c(r12.getInt(r0), r12.getInt(r1), r12.getString(r2), r12.getString(r3)));
        r6 = r6 + 1;
        goto L3
    L5:
        Collections.sort(r5);
        return r5;
    }

    private static Set<b> d(j r18, String r19) {
        HashSet r0 = new HashSet();
        Cursor r1 = r18.X("PRAGMA foreign_key_list(`" + r19 + "`)");
        int r2 = r1.getColumnIndex("id");     // Catch: Throwable -> L18
        int r3 = r1.getColumnIndex("seq");     // Catch: Throwable -> L18
        int r4 = r1.getColumnIndex("table");     // Catch: Throwable -> L18
        int r5 = r1.getColumnIndex("on_delete");     // Catch: Throwable -> L18
        int r6 = r1.getColumnIndex("on_update");     // Catch: Throwable -> L18
        List<c> r7 = c(r1);     // Catch: Throwable -> L18
        int r8 = r1.getCount();     // Catch: Throwable -> L18
        int r9 = 0;
    L4:
        if (r9 >= r8) goto L16;
        r1.moveToPosition(r9);     // Catch: Throwable -> L18
        if (r1.getInt(r3) != 0) goto L15;
        int r10 = r1.getInt(r2);     // Catch: Throwable -> L18
        ArrayList r15 = new ArrayList();     // Catch: Throwable -> L18
        ArrayList r14 = new ArrayList();     // Catch: Throwable -> L18
        Iterator<c> r11 = r7.iterator();     // Catch: Throwable -> L18
    L10:
        if (r11.hasNext() == false) goto L14;
        c r12 = r11.next();     // Catch: Throwable -> L18
        if (r12.a != r10) goto L10;
        r15.add(r12.c);     // Catch: Throwable -> L18
        r14.add(r12.d);     // Catch: Throwable -> L18
        goto L10
    L14:
        r0.add(new b(r1.getString(r4), r1.getString(r5), r1.getString(r6), r15, r14));     // Catch: Throwable -> L18
    L15:
        r9 = r9 + 1;
        goto L4
    L16:
        r1.close();
        return r0;
    L18:
        th = move-exception;
        r1.close();
        throw th;
    }

    @Nullable
    private static d e(j r10, String r11, boolean r12) {
        Cursor r13 = r10.X("PRAGMA index_xinfo(`" + r11 + "`)");
        int r0 = r13.getColumnIndex("seqno");     // Catch: Throwable -> L25
        int r1 = r13.getColumnIndex("cid");     // Catch: Throwable -> L25
        int r2 = r13.getColumnIndex("name");     // Catch: Throwable -> L25
        int r3 = r13.getColumnIndex("desc");     // Catch: Throwable -> L25
        if (r0 == (-1)) goto L23;
        if (r1 == (-1)) goto L23;
        if (r2 == (-1)) goto L23;
        if (r3 == (-1)) goto L23;
        TreeMap r4 = new TreeMap();     // Catch: Throwable -> L25
        TreeMap r5 = new TreeMap();     // Catch: Throwable -> L25
    L11:
        if (r13.moveToNext() == false) goto L20;
        if (r13.getInt(r1) < 0) goto L11;
        int r6 = r13.getInt(r0);     // Catch: Throwable -> L25
        String r7 = r13.getString(r2);     // Catch: Throwable -> L25
        if (r13.getInt(r3) <= 0) goto L18;
        String r8 = "DESC";
    L19:
        r4.put(Integer.valueOf(r6), r7);     // Catch: Throwable -> L25
        r5.put(Integer.valueOf(r6), r8);     // Catch: Throwable -> L25
        goto L11
    L18:
        r8 = "ASC";
        goto L19
    L20:
        ArrayList r9 = new ArrayList(r4.size());     // Catch: Throwable -> L25
        r9.addAll(r4.values());     // Catch: Throwable -> L25
        ArrayList r14 = new ArrayList(r5.size());     // Catch: Throwable -> L25
        r14.addAll(r5.values());     // Catch: Throwable -> L25
        d r15 = new d(r11, r12, r9, r14);     // Catch: Throwable -> L25
        r13.close();
        return r15;
    L23:
        r13.close();
        return null;
    L25:
        th = move-exception;
        r13.close();
        throw th;
    }

    @Nullable
    private static Set<d> f(j r8, String r9) {
        Cursor r10 = r8.X("PRAGMA index_list(`" + r9 + "`)");
        int r0 = r10.getColumnIndex("name");     // Catch: Throwable -> L28
        int r1 = r10.getColumnIndex("origin");     // Catch: Throwable -> L28
        int r2 = r10.getColumnIndex("unique");     // Catch: Throwable -> L28
        if (r0 == (-1)) goto L26;
        if (r1 == (-1)) goto L26;
        if (r2 == (-1)) goto L26;
        HashSet r4 = new HashSet();     // Catch: Throwable -> L28
    L10:
        if (r10.moveToNext() == false) goto L24;
        if ("c".equals(r10.getString(r1)) == false) goto L10;
        String r5 = r10.getString(r0);     // Catch: Throwable -> L28
        boolean r7 = true;
        if (r10.getInt(r2) == 1) goto L18;
        r7 = false;
    L18:
        d r6 = e(r8, r5, r7);     // Catch: Throwable -> L28
        if (r6 == null) goto L20;
        r4.add(r6);     // Catch: Throwable -> L28
        goto L10
    L20:
        r10.close();
        return null;
    L24:
        r10.close();
        return r4;
    L26:
        r10.close();
        return null;
    L28:
        th = move-exception;
        r10.close();
        throw th;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof g) == true) goto L8;
        return false;
    L8:
        g r6 = (g) r5;
        String r1 = this.a;
        if (r1 == null) goto L14;
        if (r1.equals(r6.a) == false) goto L15;
    L16:
        Map<String, a> r2 = this.b;
        if (r2 == null) goto L22;
        if (r2.equals(r6.b) == false) goto L23;
    L24:
        Set<b> r3 = this.c;
        if (r3 == null) goto L30;
        if (r3.equals(r6.c) == false) goto L31;
    L32:
        Set<d> r4 = this.d;
        if (r4 == null) goto L39;
        Set<d> r7 = r6.d;
        if (r7 == null) goto L39;
        return r4.equals(r7);
    L39:
        return true;
    L31:
        return false;
    L30:
        if (r6.c == null) goto L32;
    L23:
        return false;
    L22:
        if (r6.b == null) goto L24;
    L15:
        return false;
    L14:
        if (r6.a == null) goto L16;
        goto L15
    }

    public int hashCode() {
        String r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        Map<String, a> r4 = this.b;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        Set<b> r7 = this.c;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return r6 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String toString() {
        return "TableInfo{name='" + this.a + "', columns=" + this.b + ", foreignKeys=" + this.c + ", indices=" + this.d + '}';
    }
}
