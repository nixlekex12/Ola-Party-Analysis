package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public interface Cache {
    public static final Cache NONE = null;

    static {
        NONE = new AnonymousClass1();
    }

    void clear();

    void clearKeyUri(String r1);

    Bitmap get(String r1);

    int maxSize();

    void set(String r1, Bitmap r2);

    int size();
}
