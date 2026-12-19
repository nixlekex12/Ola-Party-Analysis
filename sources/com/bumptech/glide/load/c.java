package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    public static final Charset a = null;

    static {
        a = Charset.forName("UTF-8");
    }

    void b(@NonNull MessageDigest r1);

    boolean equals(Object r1);

    int hashCode();
}
