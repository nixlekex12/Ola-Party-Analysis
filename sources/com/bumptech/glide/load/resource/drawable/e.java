package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.load.g;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e implements g<Uri, Drawable> {
    private final Context a;

    public e(Context r1) {
        this.a = r1.getApplicationContext();
    }

    @NonNull
    private Context d(Uri r4, String r5) {
        if (r5.equals(this.a.getPackageName()) == true) goto L5;
        return this.a.createPackageContext(r5, 0);
    L8:
        e = move-exception;
        if (r5.contains(this.a.getPackageName()) == false) goto L14;
        return this.a;
    L14:
        throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + r4, e);
    L5:
        return this.a;
    }

    @DrawableRes
    private int e(Uri r5) {
        return Integer.parseInt(r5.getPathSegments().get(0));
    L5:
        e = move-exception;
        throw new IllegalArgumentException("Unrecognized Uri format: " + r5, e);
    }

    @DrawableRes
    private int f(Context r5, Uri r6) {
        List<String> r0 = r6.getPathSegments();
        String r1 = r6.getAuthority();
        String r2 = r0.get(0);
        String r3 = r0.get(1);
        int r7 = r5.getResources().getIdentifier(r3, r2, r1);
        if (r7 != 0) goto L5;
        r7 = Resources.getSystem().getIdentifier(r3, r2, "android");
    L5:
        if (r7 == 0) goto L8;
        return r7;
    L8:
        throw new IllegalArgumentException("Failed to find resource id for: " + r6);
    }

    @DrawableRes
    private int g(Context r4, Uri r5) {
        List<String> r0 = r5.getPathSegments();
        if (r0.size() != 2) goto L7;
        return f(r4, r5);
    L7:
        if (r0.size() != 1) goto L11;
        return e(r5);
    L11:
        throw new IllegalArgumentException("Unrecognized Uri format: " + r5);
    }

    @Override // com.bumptech.glide.load.g
    public /* bridge */ /* synthetic */ boolean a(@NonNull Uri r1, @NonNull com.bumptech.glide.load.f r2) throws IOException {
        return h(r1, r2);
    }

    @Override // com.bumptech.glide.load.g
    @Nullable
    public /* bridge */ /* synthetic */ t<Drawable> b(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, com.bumptech.glide.load.engine.g.b r5) throws IOException {
        return c(r1, r2, r3, r4, r5);
    }

    @Nullable
    public t<Drawable> c(@NonNull Uri r1, int r2, int r3, @NonNull com.bumptech.glide.load.f r4, com.bumptech.glide.load.engine.g.b r5) {
        Context r6 = d(r1, r1.getAuthority());
        int r7 = g(r6, r1);
        return d.d(a.b(this.a, r6, r7));
    }

    public boolean h(@NonNull Uri r1, @NonNull com.bumptech.glide.load.f r2) {
        return r1.getScheme().equals("android.resource");
    }
}
