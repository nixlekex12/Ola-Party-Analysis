package com.yy.hiyo.camera.base.ablum.interfaces;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.q;
import androidx.room.s0;
import androidx.room.v0;
import androidx.sqlite.db.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.yy.hiyo.camera.base.ablum.interfaces.a {
    private final RoomDatabase a;
    private final q<com.yy.hiyo.camera.base.ablum.models.a> b;
    private final v0 c;
    private final v0 d;
    private final v0 e;
    private final v0 f;

    class a extends q<com.yy.hiyo.camera.base.ablum.models.a> {
        final /* synthetic */ b d;

        a(b r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR REPLACE INTO `directories` (`id`,`path`,`thumbnail`,`filename`,`media_count`,`last_modified`,`date_taken`,`size`,`location`,`media_types`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(n r1, com.yy.hiyo.camera.base.ablum.models.a r2) {
            i(r1, r2);
        }

        public void i(n r5, com.yy.hiyo.camera.base.ablum.models.a r6) {
            if (r6.b() != null) goto L5;
            r5.t(1);
        L7:
            if (r6.g() != null) goto L9;
            r5.t(2);
        L11:
            if (r6.j() != null) goto L13;
            r5.t(3);
        L15:
            if (r6.f() != null) goto L17;
            r5.t(4);
        L18:
            r5.o(5, r6.d());
            r5.o(6, r6.e());
            r5.o(7, r6.i());
            r5.o(8, r6.h());
            r5.o(9, r6.c());
            r5.o(10, r6.k());
            return;
        L17:
            r5.l(4, r6.f());
            goto L18
        L13:
            r5.l(3, r6.j());
            goto L15
        L9:
            r5.l(2, r6.g());
            goto L11
        L5:
            r5.o(1, r6.b().longValue());
            goto L7
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.base.ablum.interfaces.b$b, reason: collision with other inner class name */
    class C1191b extends v0 {
        final /* synthetic */ b d;

        C1191b(b r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM directories WHERE path = ? COLLATE NOCASE";
        }
    }

    class c extends v0 {
        final /* synthetic */ b d;

        c(b r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE OR REPLACE directories SET thumbnail = ?, media_count = ?, last_modified = ?, date_taken = ?, size = ?, media_types = ? WHERE path = ? COLLATE NOCASE";
        }
    }

    class d extends v0 {
        final /* synthetic */ b d;

        d(b r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE directories SET thumbnail = ?, filename = ?, path = ? WHERE path = ? COLLATE NOCASE";
        }
    }

    class e extends v0 {
        final /* synthetic */ b d;

        e(b r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM directories WHERE path = 'recycle_bin' COLLATE NOCASE";
        }
    }

    public b(RoomDatabase r2) {
        this.a = r2;
        this.b = new a(this, r2);
        this.c = new C1191b(this, r2);
        this.d = new c(this, r2);
        this.e = new d(this, r2);
        this.f = new e(this, r2);
    }

    public static List<Class<?>> c() {
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.a
    public void a(String r3) {
        this.a.d();
        n r0 = this.c.a();
        if (r3 != null) goto L5;
        r0.t(1);
    L6:
        this.a.e();
        r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.c.f(r0);
        return;
    L10:
        th = move-exception;
        this.a.i();
        this.c.f(r0);
        throw th;
    L5:
        r0.l(1, r3);
        goto L6
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.a
    public void b(String r4, String r5, int r6, long r7, long r9, long r11, int r13) {
        this.a.d();
        n r0 = this.d.a();
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        r0.o(2, r6);
        r0.o(3, r7);
        r0.o(4, r9);
        r0.o(5, r11);
        r0.o(6, r13);
        if (r4 != null) goto L9;
        r0.t(7);
    L10:
        this.a.e();
        r0.y();     // Catch: Throwable -> L14
        this.a.A();     // Catch: Throwable -> L14
        this.a.i();
        this.d.f(r0);
        return;
    L14:
        th = move-exception;
        this.a.i();
        this.d.f(r0);
        throw th;
    L9:
        r0.l(7, r4);
        goto L10
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.a
    public List<com.yy.hiyo.camera.base.ablum.models.a> getAll() {
        s0 r0 = s0.c("SELECT path, thumbnail, filename, media_count, last_modified, date_taken, size, location, media_types FROM directories", 0);
        this.a.d();
        Cursor r2 = androidx.room.util.c.b(this.a, r0, false, null);
        ArrayList r4 = new ArrayList(r2.getCount());     // Catch: Throwable -> L22
    L4:
        if (r2.moveToNext() == false) goto L20;
        com.yy.hiyo.camera.base.ablum.models.a r5 = new com.yy.hiyo.camera.base.ablum.models.a();     // Catch: Throwable -> L22
        if (r2.isNull(0) == false) goto L9;
        String r6 = null;
    L10:
        r5.q(r6);     // Catch: Throwable -> L22
        if (r2.isNull(1) == false) goto L13;
        String r7 = null;
    L14:
        r5.t(r7);     // Catch: Throwable -> L22
        if (r2.isNull(2) == false) goto L17;
        String r8 = null;
    L18:
        r5.p(r8);     // Catch: Throwable -> L22
        r5.n(r2.getInt(3));     // Catch: Throwable -> L22
        r5.o(r2.getLong(4));     // Catch: Throwable -> L22
        r5.s(r2.getLong(5));     // Catch: Throwable -> L22
        r5.r(r2.getLong(6));     // Catch: Throwable -> L22
        r5.m(r2.getInt(7));     // Catch: Throwable -> L22
        r5.u(r2.getInt(8));     // Catch: Throwable -> L22
        r4.add(r5);     // Catch: Throwable -> L22
        goto L4
    L17:
        r8 = r2.getString(2);     // Catch: Throwable -> L22
        goto L18
    L13:
        r7 = r2.getString(1);     // Catch: Throwable -> L22
        goto L14
    L9:
        r6 = r2.getString(0);     // Catch: Throwable -> L22
        goto L10
    L20:
        r2.close();
        r0.release();
        return r4;
    L22:
        th = move-exception;
        r2.close();
        r0.release();
        throw th;
    }
}
