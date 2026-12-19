package com.yy.hiyo.camera.base.ablum.databases;

import android.content.Context;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.n0;
import androidx.sqlite.db.j;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Database
public abstract class GalleryDatabase extends RoomDatabase {

    @NotNull
    public static final c o = null;

    @Nullable
    private static GalleryDatabase p;

    @NotNull
    private static final a q = null;

    @NotNull
    private static final b r = null;

    public static final class a extends androidx.room.migration.b {
        a() {
            super(4, 5);
        }

        @Override // androidx.room.migration.b
        public void a(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "database");
            r2.J("ALTER TABLE media ADD COLUMN video_duration INTEGER default 0 NOT NULL");
        }
    }

    public static final class b extends androidx.room.migration.b {
        b() {
            super(5, 6);
        }

        @Override // androidx.room.migration.b
        public void a(@NotNull j r2) {
            Intrinsics.checkNotNullParameter(r2, "database");
            r2.J("CREATE TABLE IF NOT EXISTS `widgets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `widget_id` INTEGER NOT NULL, `folder_path` TEXT NOT NULL)");
            r2.J("CREATE UNIQUE INDEX `index_widgets_widget_id` ON `widgets` (`widget_id`)");
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final GalleryDatabase a(@NotNull Context r6) {
            Intrinsics.checkNotNullParameter(r6, "context");
            if (GalleryDatabase.E() != null) goto L15;
            kotlin.reflect.c r1 = z.b(GalleryDatabase.class);
            monitor-enter(r1);
        L12:
            th = move-exception;
            throw th;
        L7:
            if (GalleryDatabase.E() != null) goto L9;
            GalleryDatabase.H((GalleryDatabase) n0.a(r6.getApplicationContext(), GalleryDatabase.class, "gallery.db").e().b(new androidx.room.migration.b[]{GalleryDatabase.F()}).b(new androidx.room.migration.b[]{GalleryDatabase.G()}).d());     // Catch: Throwable -> L12
        L9:
            Unit r7 = Unit.a;     // Catch: Throwable -> L12
            monitor-exit(r1);
        L15:
            GalleryDatabase r8 = GalleryDatabase.E();
            Intrinsics.e(r8);
            return r8;
        }
    }

    static {
        o = new c(null);
        q = new a();
        r = new b();
    }

    public GalleryDatabase() {
    }

    public static final /* synthetic */ GalleryDatabase E() {
        return p;
    }

    public static final /* synthetic */ a F() {
        return q;
    }

    public static final /* synthetic */ b G() {
        return r;
    }

    public static final /* synthetic */ void H(GalleryDatabase r0) {
        p = r0;
    }

    @NotNull
    public abstract com.yy.hiyo.camera.base.ablum.interfaces.a C();

    @NotNull
    public abstract com.yy.hiyo.camera.base.ablum.interfaces.c D();
}
