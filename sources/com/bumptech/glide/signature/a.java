package com.bumptech.glide.signature;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.util.m;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.bumptech.glide.load.c {
    private final int b;
    private final com.bumptech.glide.load.c c;

    private a(int r1, com.bumptech.glide.load.c r2) {
        this.b = r1;
        this.c = r2;
    }

    @NonNull
    public static com.bumptech.glide.load.c c(@NonNull Context r2) {
        com.bumptech.glide.load.c r0 = b.c(r2);
        return new a(r2.getResources().getConfiguration().uiMode & 48, r0);
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r3) {
        this.c.b(r3);
        r3.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r4) {
        if ((r4 instanceof a) == false) goto L10;
        a r5 = (a) r4;
        if (this.b == r5.b) goto L7;
        return false;
    L7:
        if (this.c.equals(r5.c) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return m.s(this.c, this.b);
    }
}
