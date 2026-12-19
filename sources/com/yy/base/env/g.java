package com.yy.base.env;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.manager.r;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class g extends com.bumptech.glide.i {
    public g(@NonNull com.bumptech.glide.c r1, @NonNull com.bumptech.glide.manager.l r2, @NonNull r r3, @NonNull Context r4) {
        super(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.i
    protected void D(@NonNull com.bumptech.glide.request.i r2) {
        if ((r2 instanceof e) == true) goto L6;
        r2 = new e().v0(r2);
    L6:
        super.D(r2);
    }

    @NonNull
    @CheckResult
    public <ResourceType> f<ResourceType> H(@NonNull Class<ResourceType> r4) {
        return new f(this.a, this, r4, this.b);
    }

    @NonNull
    @CheckResult
    public f<Bitmap> I() {
        return (f) super.f();
    }

    @NonNull
    @CheckResult
    public f<Drawable> J() {
        return (f) super.j();
    }

    @NonNull
    @CheckResult
    public f<File> K() {
        return (f) super.l();
    }

    @NonNull
    @CheckResult
    public f<com.bumptech.glide.load.resource.gif.c> L() {
        return (f) super.m();
    }

    @NonNull
    @CheckResult
    public f<File> M() {
        return (f) super.p();
    }

    @NonNull
    @CheckResult
    public f<Drawable> N(@Nullable Uri r1) {
        return (f) super.t(r1);
    }

    @NonNull
    @CheckResult
    public f<Drawable> O(@Nullable @DrawableRes @RawRes Integer r1) {
        return (f) super.u(r1);
    }

    @NonNull
    @CheckResult
    public f<Drawable> P(@Nullable Object r1) {
        return (f) super.v(r1);
    }

    @NonNull
    @CheckResult
    public f<Drawable> Q(@Nullable String r1) {
        return (f) super.w(r1);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h c(@NonNull Class r1) {
        return H(r1);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h f() {
        return I();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h j() {
        return J();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h l() {
        return K();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h m() {
        return L();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h p() {
        return M();
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h t(@Nullable Uri r1) {
        return N(r1);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h u(@Nullable @DrawableRes @RawRes Integer r1) {
        return O(r1);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h v(@Nullable Object r1) {
        return P(r1);
    }

    @Override // com.bumptech.glide.i
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h w(@Nullable String r1) {
        return Q(r1);
    }
}
