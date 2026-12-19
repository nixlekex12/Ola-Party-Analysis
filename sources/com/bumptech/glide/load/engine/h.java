package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final h a = null;
    public static final h b = null;
    public static final h c = null;
    public static final h d = null;
    public static final h e = null;

    class a extends h {
        a() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean c(DataSource r2) {
            if (r2 != DataSource.REMOTE) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean d(boolean r1, DataSource r2, EncodeStrategy r3) {
            if (r2 != DataSource.RESOURCE_DISK_CACHE) goto L5;
        L7:
            return false;
        L5:
            if (r2 == DataSource.MEMORY_CACHE) goto L7;
            return true;
        }
    }

    class b extends h {
        b() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean c(DataSource r1) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean d(boolean r1, DataSource r2, EncodeStrategy r3) {
            return false;
        }
    }

    class c extends h {
        c() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean b() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean c(DataSource r2) {
            if (r2 != DataSource.DATA_DISK_CACHE) goto L5;
        L7:
            return false;
        L5:
            if (r2 == DataSource.MEMORY_CACHE) goto L7;
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean d(boolean r1, DataSource r2, EncodeStrategy r3) {
            return false;
        }
    }

    class d extends h {
        d() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean a() {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean c(DataSource r1) {
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean d(boolean r1, DataSource r2, EncodeStrategy r3) {
            if (r2 != DataSource.RESOURCE_DISK_CACHE) goto L5;
        L7:
            return false;
        L5:
            if (r2 == DataSource.MEMORY_CACHE) goto L7;
            return true;
        }
    }

    class e extends h {
        e() {
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean a() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean b() {
            return true;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean c(DataSource r2) {
            if (r2 != DataSource.REMOTE) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.bumptech.glide.load.engine.h
        public boolean d(boolean r1, DataSource r2, EncodeStrategy r3) {
            if (r1 == false) goto L6;
            if (r2 != DataSource.DATA_DISK_CACHE) goto L6;
        L8:
            if (r3 != EncodeStrategy.TRANSFORMED) goto L10;
            return true;
        L10:
            return false;
        L6:
            if (r2 != DataSource.LOCAL) goto L10;
            goto L10
        }
    }

    static {
        a = new a();
        b = new b();
        c = new c();
        d = new d();
        e = new e();
    }

    public h() {
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource r1);

    public abstract boolean d(boolean r1, DataSource r2, EncodeStrategy r3);
}
