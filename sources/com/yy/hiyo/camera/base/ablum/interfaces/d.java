package com.yy.hiyo.camera.base.ablum.interfaces;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.p;
import androidx.room.q;
import androidx.room.s0;
import androidx.room.v0;
import androidx.sqlite.db.n;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements com.yy.hiyo.camera.base.ablum.interfaces.c {
    private final RoomDatabase a;
    private final q<Medium> b;
    private final p<Medium> c;
    private final v0 d;
    private final v0 e;
    private final v0 f;
    private final v0 g;
    private final v0 h;
    private final v0 i;
    private final v0 j;
    private final v0 k;

    class a extends v0 {
        final /* synthetic */ d d;

        a(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE media SET is_favorite = 0";
        }
    }

    class b extends q<Medium> {
        final /* synthetic */ d d;

        b(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR REPLACE INTO `media` (`id`,`filename`,`full_path`,`parent_path`,`last_modified`,`date_taken`,`size`,`type`,`video_duration`,`is_favorite`,`deleted_ts`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(n r1, Medium r2) {
            i(r1, r2);
        }

        public void i(n r5, Medium r6) {
            if (r6.getId() != null) goto L5;
            r5.t(1);
        L7:
            if (r6.getName() != null) goto L9;
            r5.t(2);
        L11:
            if (r6.getPath() != null) goto L13;
            r5.t(3);
        L15:
            if (r6.getParentPath() != null) goto L17;
            r5.t(4);
        L18:
            r5.o(5, r6.getModified());
            r5.o(6, r6.getTaken());
            r5.o(7, r6.getSize());
            r5.o(8, r6.getType());
            r5.o(9, r6.getVideoDuration());
            r5.o(10, r6.isFavorite() ? 1 : 0);
            r5.o(11, r6.getDeletedTS());
            return;
        L17:
            r5.l(4, r6.getParentPath());
            goto L18
        L13:
            r5.l(3, r6.getPath());
            goto L15
        L9:
            r5.l(2, r6.getName());
            goto L11
        L5:
            r5.o(1, r6.getId().longValue());
            goto L7
        }
    }

    class c extends p<Medium> {
        final /* synthetic */ d d;

        c(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM `media` WHERE `id` = ?";
        }

        @Override // androidx.room.p
        public /* bridge */ /* synthetic */ void g(n r1, Medium r2) {
            i(r1, r2);
        }

        public void i(n r5, Medium r6) {
            if (r6.getId() != null) goto L5;
            r5.t(1);
            return;
        L5:
            r5.o(1, r6.getId().longValue());
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.base.ablum.interfaces.d$d, reason: collision with other inner class name */
    class C1192d extends v0 {
        final /* synthetic */ d d;

        C1192d(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM media WHERE full_path = ? COLLATE NOCASE";
        }
    }

    class e extends v0 {
        final /* synthetic */ d d;

        e(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM media WHERE deleted_ts < ? AND deleted_ts != 0";
        }
    }

    class f extends v0 {
        final /* synthetic */ d d;

        f(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE OR REPLACE media SET filename = ?, full_path = ?, parent_path = ? WHERE full_path = ? COLLATE NOCASE";
        }
    }

    class g extends v0 {
        final /* synthetic */ d d;

        g(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE media SET is_favorite = ? WHERE full_path = ? COLLATE NOCASE";
        }
    }

    class h extends v0 {
        final /* synthetic */ d d;

        h(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE OR REPLACE media SET full_path = ?, deleted_ts = ? WHERE full_path = ? COLLATE NOCASE";
        }
    }

    class i extends v0 {
        final /* synthetic */ d d;

        i(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "UPDATE media SET date_taken = ? WHERE full_path = ? COLLATE NOCASE";
        }
    }

    class j extends v0 {
        final /* synthetic */ d d;

        j(d r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM media WHERE deleted_ts != 0";
        }
    }

    public d(RoomDatabase r2) {
        this.a = r2;
        this.b = new b(this, r2);
        this.c = new c(this, r2);
        this.d = new C1192d(this, r2);
        this.e = new e(this, r2);
        this.f = new f(this, r2);
        this.g = new g(this, r2);
        this.h = new h(this, r2);
        this.i = new i(this, r2);
        this.j = new j(this, r2);
        this.k = new a(this, r2);
    }

    public static List<Class<?>> m() {
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public void a(String r3) {
        this.a.d();
        n r0 = this.d.a();
        if (r3 != null) goto L5;
        r0.t(1);
    L6:
        this.a.e();
        r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.d.f(r0);
        return;
    L10:
        th = move-exception;
        this.a.i();
        this.d.f(r0);
        throw th;
    L5:
        r0.l(1, r3);
        goto L6
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public void b(String r3, String r4, String r5, String r6) {
        this.a.d();
        n r0 = this.f.a();
        if (r5 != null) goto L5;
        r0.t(1);
    L7:
        if (r6 != null) goto L9;
        r0.t(2);
    L11:
        if (r4 != null) goto L13;
        r0.t(3);
    L15:
        if (r3 != null) goto L17;
        r0.t(4);
    L18:
        this.a.e();
        r0.y();     // Catch: Throwable -> L22
        this.a.A();     // Catch: Throwable -> L22
        this.a.i();
        this.f.f(r0);
        return;
    L22:
        th = move-exception;
        this.a.i();
        this.f.f(r0);
        throw th;
    L17:
        r0.l(4, r3);
        goto L18
    L13:
        r0.l(3, r4);
        goto L15
    L9:
        r0.l(2, r6);
        goto L11
    L5:
        r0.l(1, r5);
        goto L7
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public List<Medium> c() {
        s0 r3 = s0.c("SELECT filename, full_path, parent_path, last_modified, date_taken, size, type, video_duration, is_favorite, deleted_ts FROM media WHERE deleted_ts = 0 AND is_favorite = 1", 0);
        this.a.d();
        Cursor r5 = androidx.room.util.c.b(this.a, r3, false, null);
        ArrayList r0 = new ArrayList(r5.getCount());     // Catch: Throwable -> L26
    L4:
        if (r5.moveToNext() == false) goto L24;
        if (r5.isNull(0) == false) goto L9;
        String r9 = null;
    L11:
        if (r5.isNull(1) == false) goto L13;
        String r10 = null;
    L15:
        if (r5.isNull(2) == false) goto L17;
        String r11 = null;
    L18:
        long r12 = r5.getLong(3);     // Catch: Throwable -> L26
        long r14 = r5.getLong(4);     // Catch: Throwable -> L26
        long r16 = r5.getLong(5);     // Catch: Throwable -> L26
        int r18 = r5.getInt(6);     // Catch: Throwable -> L26
        int r19 = r5.getInt(7);     // Catch: Throwable -> L26
        if (r5.getInt(8) == 0) goto L21;
        boolean r20 = true;
    L22:
        r0.add(new Medium(null, r9, r10, r11, r12, r14, r16, r18, r19, r20, r5.getLong(9)));     // Catch: Throwable -> L26
        goto L4
    L21:
        r20 = false;
        goto L22
    L17:
        r11 = r5.getString(2);     // Catch: Throwable -> L26
        goto L18
    L13:
        r10 = r5.getString(1);     // Catch: Throwable -> L26
        goto L15
    L9:
        r9 = r5.getString(0);     // Catch: Throwable -> L26
        goto L11
    L24:
        r5.close();
        r3.release();
        return r0;
    L26:
        th = move-exception;
        r5.close();
        r3.release();
        throw th;
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public boolean d(String r5) {
        boolean r1 = true;
        s0 r0 = s0.c("SELECT is_favorite FROM media WHERE full_path = ? COLLATE NOCASE", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        boolean r3 = false;
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
    L16:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L8:
        if (r6.moveToFirst() == false) goto L14;
        if (r6.getInt(0) != 0) goto L13;
        r1 = false;
    L13:
        r3 = r1;
    L14:
        r6.close();
        r0.release();
        return r3;
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public void e(Medium r2) {
        this.a.d();
        this.a.e();
        this.b.h(r2);     // Catch: Throwable -> L6
        this.a.A();     // Catch: Throwable -> L6
        this.a.i();
        return;
    L6:
        th = move-exception;
        this.a.i();
        throw th;
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public List<Medium> f(String r25) {
        s0 r2 = s0.c("SELECT filename, full_path, parent_path, last_modified, date_taken, size, type, video_duration, is_favorite, deleted_ts FROM media WHERE deleted_ts = 0 AND parent_path = ? COLLATE NOCASE", 1);
        if (r25 != null) goto L5;
        r2.t(1);
    L6:
        this.a.d();
        Cursor r6 = androidx.room.util.c.b(this.a, r2, false, null);
        ArrayList r0 = new ArrayList(r6.getCount());     // Catch: Throwable -> L30
    L8:
        if (r6.moveToNext() == false) goto L28;
        if (r6.isNull(0) == false) goto L13;
        String r10 = null;
    L15:
        if (r6.isNull(1) == false) goto L17;
        String r11 = null;
    L19:
        if (r6.isNull(2) == false) goto L21;
        String r12 = null;
    L22:
        long r13 = r6.getLong(3);     // Catch: Throwable -> L30
        long r15 = r6.getLong(4);     // Catch: Throwable -> L30
        long r17 = r6.getLong(5);     // Catch: Throwable -> L30
        int r19 = r6.getInt(6);     // Catch: Throwable -> L30
        int r20 = r6.getInt(7);     // Catch: Throwable -> L30
        if (r6.getInt(8) == 0) goto L25;
        boolean r21 = true;
    L26:
        r0.add(new Medium(null, r10, r11, r12, r13, r15, r17, r19, r20, r21, r6.getLong(9)));     // Catch: Throwable -> L30
        goto L8
    L25:
        r21 = false;
        goto L26
    L21:
        r12 = r6.getString(2);     // Catch: Throwable -> L30
        goto L22
    L17:
        r11 = r6.getString(1);     // Catch: Throwable -> L30
        goto L19
    L13:
        r10 = r6.getString(0);     // Catch: Throwable -> L30
        goto L15
    L28:
        r6.close();
        r2.release();
        return r0;
    L30:
        th = move-exception;
        r6.close();
        r2.release();
        throw th;
    L5:
        r2.l(1, r25);
        goto L6
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public void g(Medium... r2) {
        this.a.d();
        this.a.e();
        this.c.h(r2);     // Catch: Throwable -> L6
        this.a.A();     // Catch: Throwable -> L6
        this.a.i();
        return;
    L6:
        th = move-exception;
        this.a.i();
        throw th;
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public List<String> h() {
        s0 r0 = s0.c("SELECT full_path FROM media WHERE deleted_ts = 0 AND is_favorite = 1", 0);
        this.a.d();
        Cursor r2 = androidx.room.util.c.b(this.a, r0, false, null);
        ArrayList r4 = new ArrayList(r2.getCount());     // Catch: Throwable -> L14
    L4:
        if (r2.moveToNext() == false) goto L12;
        if (r2.isNull(0) == false) goto L9;
        String r5 = null;
    L10:
        r4.add(r5);     // Catch: Throwable -> L14
        goto L4
    L9:
        r5 = r2.getString(0);     // Catch: Throwable -> L14
        goto L10
    L12:
        r2.close();
        r0.release();
        return r4;
    L14:
        th = move-exception;
        r2.close();
        r0.release();
        throw th;
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public List<Medium> i() {
        s0 r3 = s0.c("SELECT filename, full_path, parent_path, last_modified, date_taken, size, type, video_duration, is_favorite, deleted_ts FROM media WHERE deleted_ts != 0", 0);
        this.a.d();
        Cursor r5 = androidx.room.util.c.b(this.a, r3, false, null);
        ArrayList r0 = new ArrayList(r5.getCount());     // Catch: Throwable -> L26
    L4:
        if (r5.moveToNext() == false) goto L24;
        if (r5.isNull(0) == false) goto L9;
        String r9 = null;
    L11:
        if (r5.isNull(1) == false) goto L13;
        String r10 = null;
    L15:
        if (r5.isNull(2) == false) goto L17;
        String r11 = null;
    L18:
        long r12 = r5.getLong(3);     // Catch: Throwable -> L26
        long r14 = r5.getLong(4);     // Catch: Throwable -> L26
        long r16 = r5.getLong(5);     // Catch: Throwable -> L26
        int r18 = r5.getInt(6);     // Catch: Throwable -> L26
        int r19 = r5.getInt(7);     // Catch: Throwable -> L26
        if (r5.getInt(8) == 0) goto L21;
        boolean r20 = true;
    L22:
        r0.add(new Medium(null, r9, r10, r11, r12, r14, r16, r18, r19, r20, r5.getLong(9)));     // Catch: Throwable -> L26
        goto L4
    L21:
        r20 = false;
        goto L22
    L17:
        r11 = r5.getString(2);     // Catch: Throwable -> L26
        goto L18
    L13:
        r10 = r5.getString(1);     // Catch: Throwable -> L26
        goto L15
    L9:
        r9 = r5.getString(0);     // Catch: Throwable -> L26
        goto L11
    L24:
        r5.close();
        r3.release();
        return r0;
    L26:
        th = move-exception;
        r5.close();
        r3.release();
        throw th;
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public void j(String r4, boolean r5) {
        this.a.d();
        n r0 = this.g.a();
        r0.o(1, r5 ? 1 : 0);
        if (r4 != null) goto L5;
        r0.t(2);
    L6:
        this.a.e();
        r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.g.f(r0);
        return;
    L10:
        th = move-exception;
        this.a.i();
        this.g.f(r0);
        throw th;
    L5:
        r0.l(2, r4);
        goto L6
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public void k(String r3, long r4, String r6) {
        this.a.d();
        n r0 = this.h.a();
        if (r3 != null) goto L5;
        r0.t(1);
    L6:
        r0.o(2, r4);
        if (r6 != null) goto L9;
        r0.t(3);
    L10:
        this.a.e();
        r0.y();     // Catch: Throwable -> L14
        this.a.A();     // Catch: Throwable -> L14
        this.a.i();
        this.h.f(r0);
        return;
    L14:
        th = move-exception;
        this.a.i();
        this.h.f(r0);
        throw th;
    L9:
        r0.l(3, r6);
        goto L10
    L5:
        r0.l(1, r3);
        goto L6
    }

    @Override // com.yy.hiyo.camera.base.ablum.interfaces.c
    public void l(String r3, long r4) {
        this.a.d();
        n r0 = this.i.a();
        r0.o(1, r4);
        if (r3 != null) goto L5;
        r0.t(2);
    L6:
        this.a.e();
        r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.i.f(r0);
        return;
    L10:
        th = move-exception;
        this.a.i();
        this.i.f(r0);
        throw th;
    L5:
        r0.l(2, r3);
        goto L6
    }
}
