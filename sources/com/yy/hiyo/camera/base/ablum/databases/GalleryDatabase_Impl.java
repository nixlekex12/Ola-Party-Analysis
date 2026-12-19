package com.yy.hiyo.camera.base.ablum.databases;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import androidx.room.n;
import androidx.room.r0;
import androidx.room.util.g;
import androidx.room.v;
import androidx.sqlite.db.j;
import androidx.sqlite.db.k;
import com.yy.hiyo.camera.base.ablum.interfaces.b;
import com.yy.hiyo.camera.base.ablum.interfaces.c;
import com.yy.hiyo.camera.base.ablum.interfaces.d;
import com.yy.hiyo.camera.base.ablum.interfaces.e;
import com.yy.hiyo.camera.base.ablum.interfaces.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class GalleryDatabase_Impl extends GalleryDatabase {
    private volatile com.yy.hiyo.camera.base.ablum.interfaces.a s;
    private volatile c t;

    class a extends r0.a {
        final /* synthetic */ GalleryDatabase_Impl b;

        a(GalleryDatabase_Impl r1, int r2) {
            this.b = r1;
            super(r2);
        }

        @Override // androidx.room.r0.a
        public void a(j r2) {
            r2.J("CREATE TABLE IF NOT EXISTS `directories` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `path` TEXT NOT NULL, `thumbnail` TEXT NOT NULL, `filename` TEXT NOT NULL, `media_count` INTEGER NOT NULL, `last_modified` INTEGER NOT NULL, `date_taken` INTEGER NOT NULL, `size` INTEGER NOT NULL, `location` INTEGER NOT NULL, `media_types` INTEGER NOT NULL)");
            r2.J("CREATE UNIQUE INDEX IF NOT EXISTS `index_directories_path` ON `directories` (`path`)");
            r2.J("CREATE TABLE IF NOT EXISTS `media` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `filename` TEXT NOT NULL, `full_path` TEXT NOT NULL, `parent_path` TEXT NOT NULL, `last_modified` INTEGER NOT NULL, `date_taken` INTEGER NOT NULL, `size` INTEGER NOT NULL, `type` INTEGER NOT NULL, `video_duration` INTEGER NOT NULL, `is_favorite` INTEGER NOT NULL, `deleted_ts` INTEGER NOT NULL)");
            r2.J("CREATE UNIQUE INDEX IF NOT EXISTS `index_media_full_path` ON `media` (`full_path`)");
            r2.J("CREATE TABLE IF NOT EXISTS `widgets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `widget_id` INTEGER NOT NULL, `folder_path` TEXT NOT NULL)");
            r2.J("CREATE UNIQUE INDEX IF NOT EXISTS `index_widgets_widget_id` ON `widgets` (`widget_id`)");
            r2.J("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            r2.J("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '84b07b03709ba6f1460bc7421c0522d7')");
        }

        @Override // androidx.room.r0.a
        public void b(j r4) {
            r4.J("DROP TABLE IF EXISTS `directories`");
            r4.J("DROP TABLE IF EXISTS `media`");
            r4.J("DROP TABLE IF EXISTS `widgets`");
            if (GalleryDatabase_Impl.I(this.b) == null) goto L7;
            int r0 = 0;
            int r1 = GalleryDatabase_Impl.J(this.b).size();
        L5:
            if (r0 >= r1) goto L9;
            ((RoomDatabase.b) GalleryDatabase_Impl.L(this.b).get(r0)).b(r4);
            r0 = r0 + 1;
            goto L5
        L9:
            return;
        }

        @Override // androidx.room.r0.a
        protected void c(j r4) {
            if (GalleryDatabase_Impl.M(this.b) == null) goto L7;
            int r0 = 0;
            int r1 = GalleryDatabase_Impl.N(this.b).size();
        L5:
            if (r0 >= r1) goto L9;
            ((RoomDatabase.b) GalleryDatabase_Impl.O(this.b).get(r0)).a(r4);
            r0 = r0 + 1;
            goto L5
        L9:
            return;
        }

        @Override // androidx.room.r0.a
        public void d(j r4) {
            GalleryDatabase_Impl.P(this.b, r4);
            GalleryDatabase_Impl.Q(this.b, r4);
            if (GalleryDatabase_Impl.R(this.b) == null) goto L7;
            int r0 = 0;
            int r1 = GalleryDatabase_Impl.S(this.b).size();
        L5:
            if (r0 >= r1) goto L9;
            ((RoomDatabase.b) GalleryDatabase_Impl.K(this.b).get(r0)).c(r4);
            r0 = r0 + 1;
            goto L5
        L9:
            return;
        }

        @Override // androidx.room.r0.a
        public void e(j r1) {
        }

        @Override // androidx.room.r0.a
        public void f(j r1) {
            androidx.room.util.c.a(r1);
        }

        @Override // androidx.room.r0.a
        protected r0.b g(j r29) {
            HashMap r1 = new HashMap(10);
            r1.put("id", new g.a("id", "INTEGER", false, 1, null, 1));
            r1.put("path", new g.a("path", "TEXT", true, 0, null, 1));
            r1.put("thumbnail", new g.a("thumbnail", "TEXT", true, 0, null, 1));
            r1.put("filename", new g.a("filename", "TEXT", true, 0, null, 1));
            r1.put("media_count", new g.a("media_count", "INTEGER", true, 0, null, 1));
            r1.put("last_modified", new g.a("last_modified", "INTEGER", true, 0, null, 1));
            r1.put("date_taken", new g.a("date_taken", "INTEGER", true, 0, null, 1));
            r1.put("size", new g.a("size", "INTEGER", true, 0, null, 1));
            r1.put("location", new g.a("location", "INTEGER", true, 0, null, 1));
            r1.put("media_types", new g.a("media_types", "INTEGER", true, 0, null, 1));
            HashSet r2 = new HashSet(0);
            HashSet r10 = new HashSet(1);
            r10.add(new g.d("index_directories_path", true, Arrays.asList(new String[]{"path"}), Arrays.asList(new String[]{"ASC"})));
            g r4 = new g("directories", r1, r2, r10);
            g r3 = g.a(r29, "directories");
            if (r4.equals(r3) == false) goto L5;
            HashMap r5 = new HashMap(11);
            r5.put("id", new g.a("id", "INTEGER", false, 1, null, 1));
            r5.put("filename", new g.a("filename", "TEXT", true, 0, null, 1));
            r5.put("full_path", new g.a("full_path", "TEXT", true, 0, null, 1));
            r5.put("parent_path", new g.a("parent_path", "TEXT", true, 0, null, 1));
            r5.put("last_modified", new g.a("last_modified", "INTEGER", true, 0, null, 1));
            r5.put("date_taken", new g.a("date_taken", "INTEGER", true, 0, null, 1));
            r5.put("size", new g.a("size", "INTEGER", true, 0, null, 1));
            r5.put("type", new g.a("type", "INTEGER", true, 0, null, 1));
            r5.put("video_duration", new g.a("video_duration", "INTEGER", true, 0, null, 1));
            r5.put("is_favorite", new g.a("is_favorite", "INTEGER", true, 0, null, 1));
            r5.put("deleted_ts", new g.a("deleted_ts", "INTEGER", true, 0, null, 1));
            HashSet r6 = new HashSet(0);
            HashSet r7 = new HashSet(1);
            r7.add(new g.d("index_media_full_path", true, Arrays.asList(new String[]{"full_path"}), Arrays.asList(new String[]{"ASC"})));
            g r8 = new g("media", r5, r6, r7);
            g r9 = g.a(r29, "media");
            if (r8.equals(r9) == false) goto L9;
            HashMap r11 = new HashMap(3);
            r11.put("id", new g.a("id", "INTEGER", false, 1, null, 1));
            r11.put("widget_id", new g.a("widget_id", "INTEGER", true, 0, null, 1));
            r11.put("folder_path", new g.a("folder_path", "TEXT", true, 0, null, 1));
            HashSet r12 = new HashSet(0);
            HashSet r13 = new HashSet(1);
            r13.add(new g.d("index_widgets_widget_id", true, Arrays.asList(new String[]{"widget_id"}), Arrays.asList(new String[]{"ASC"})));
            g r14 = new g("widgets", r11, r12, r13);
            g r0 = g.a(r29, "widgets");
            if (r14.equals(r0) == true) goto L15;
            return new r0.b(false, "widgets(com.yy.hiyo.camera.base.ablum.models.Widget).\n Expected:\n" + r14 + "\n Found:\n" + r0);
        L15:
            return new r0.b(true, null);
        L9:
            return new r0.b(false, "media(com.yy.hiyo.camera.base.ablum.models.Medium).\n Expected:\n" + r8 + "\n Found:\n" + r9);
        L5:
            return new r0.b(false, "directories(com.yy.hiyo.camera.base.ablum.models.Directory).\n Expected:\n" + r4 + "\n Found:\n" + r3);
        }
    }

    public GalleryDatabase_Impl() {
    }

    static /* synthetic */ List I(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List J(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List K(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List L(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List M(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List N(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List O(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ j P(GalleryDatabase_Impl r0, j r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void Q(GalleryDatabase_Impl r0, j r1) {
        r0.t(r1);
    }

    static /* synthetic */ List R(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    static /* synthetic */ List S(GalleryDatabase_Impl r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.camera.base.ablum.databases.GalleryDatabase
    public com.yy.hiyo.camera.base.ablum.interfaces.a C() {
        if (this.s != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.s != null) goto L10;
        this.s = new b(this);     // Catch: Throwable -> L13
    L10:
        com.yy.hiyo.camera.base.ablum.interfaces.a r0 = this.s;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.s;
    }

    @Override // com.yy.hiyo.camera.base.ablum.databases.GalleryDatabase
    public c D() {
        if (this.t != null) goto L5;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L8:
        if (this.t != null) goto L10;
        this.t = new d(this);     // Catch: Throwable -> L13
    L10:
        c r0 = this.t;     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L5:
        return this.t;
    }

    @Override // androidx.room.RoomDatabase
    protected v g() {
        return new v(this, new HashMap(0), new HashMap(0), new String[]{"directories", "media", "widgets"});
    }

    @Override // androidx.room.RoomDatabase
    protected k h(n r5) {
        r0 r0 = new r0(r5, new a(this, 6), "84b07b03709ba6f1460bc7421c0522d7", "1bbe274c2b5931c87257b3414102c140");
        k.b r1 = k.b.a(r5.b).c(r5.c).b(r0).a();
        return r5.a.a(r1);
    }

    @Override // androidx.room.RoomDatabase
    public List<androidx.room.migration.b> j(@NonNull Map<Class<? extends androidx.room.migration.a>, androidx.room.migration.a> r1) {
        return Arrays.asList(new androidx.room.migration.b[0]);
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends androidx.room.migration.a>> n() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> o() {
        HashMap r0 = new HashMap();
        r0.put(com.yy.hiyo.camera.base.ablum.interfaces.a.class, b.c());
        r0.put(c.class, d.m());
        r0.put(e.class, f.a());
        return r0;
    }
}
