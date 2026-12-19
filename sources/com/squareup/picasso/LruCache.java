package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class LruCache implements Cache {
    final android.util.LruCache<String, BitmapAndSize> cache;

    static final class BitmapAndSize {
        final Bitmap bitmap;
        final int byteCount;

        BitmapAndSize(Bitmap r1, int r2) {
            this.bitmap = r1;
            this.byteCount = r2;
        }
    }

    public LruCache(final int r2) {
        this.cache = new AnonymousClass1(this, r2);
    }

    public LruCache(@NonNull Context r1) {
        this(Utils.calculateMemoryCacheSize(r1));
    }

    @Override // com.squareup.picasso.Cache
    public void clear() {
        this.cache.evictAll();
    }

    @Override // com.squareup.picasso.Cache
    public void clearKeyUri(String r5) {
        Iterator<String> r0 = this.cache.snapshot().keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        String r1 = r0.next();
        if (r1.startsWith(r5) == false) goto L4;
        if (r1.length() <= r5.length()) goto L4;
        if (r1.charAt(r5.length()) != '\n') goto L4;
        this.cache.remove(r1);
        goto L4
    }

    public int evictionCount() {
        return this.cache.evictionCount();
    }

    @Override // com.squareup.picasso.Cache
    @Nullable
    public Bitmap get(@NonNull String r2) {
        BitmapAndSize r3 = this.cache.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.bitmap;
    }

    public int hitCount() {
        return this.cache.hitCount();
    }

    @Override // com.squareup.picasso.Cache
    public int maxSize() {
        return this.cache.maxSize();
    }

    public int missCount() {
        return this.cache.missCount();
    }

    public int putCount() {
        return this.cache.putCount();
    }

    @Override // com.squareup.picasso.Cache
    public void set(@NonNull String r4, @NonNull Bitmap r5) {
        if (r4 == null) goto L11;
        if (r5 == null) goto L11;
        int r0 = Utils.getBitmapBytes(r5);
        if (r0 <= maxSize()) goto L8;
        this.cache.remove(r4);
        return;
    L8:
        this.cache.put(r4, new BitmapAndSize(r5, r0));
        return;
    L11:
        throw new NullPointerException("key == null || bitmap == null");
    }

    @Override // com.squareup.picasso.Cache
    public int size() {
        return this.cache.size();
    }
}
