package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class f extends d {

    class a implements d.a {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;

        a(Context r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.bumptech.glide.load.engine.cache.d.a
        public File a() {
            File r0 = this.a.getCacheDir();
            if (r0 != null) goto L7;
            return null;
        L7:
            if (this.b != null) goto L9;
            return r0;
        L9:
            return new File(r0, this.b);
        }
    }

    public f(Context r4) {
        this(r4, "image_manager_disk_cache", 262144000);
    }

    public f(Context r2, String r3, long r4) {
        super(new a(r2, r3), r4);
    }
}
