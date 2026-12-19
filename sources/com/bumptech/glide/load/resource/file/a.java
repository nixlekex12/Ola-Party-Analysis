package com.bumptech.glide.load.resource.file;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class a implements g<File, File> {
    public a() {
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull File r1, @NonNull f r2) throws IOException {
        return d(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<File> b(@NonNull File r1, int r2, int r3, @NonNull f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<File> c(@NonNull File r1, int r2, int r3, @NonNull f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return new b(r1);
    }

    public boolean d(@NonNull File r1, @NonNull f r2) {
        return true;
    }
}
