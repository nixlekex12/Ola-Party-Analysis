package com.yy.base.env;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends com.bumptech.glide.request.i {
    public e() {
    }

    @NonNull
    @CheckResult
    public e A0(@NonNull com.bumptech.glide.load.engine.h r1) {
        return (e) super.h(r1);
    }

    @NonNull
    @CheckResult
    public e B0(@NonNull DownsampleStrategy r1) {
        return (e) super.i(r1);
    }

    @NonNull
    @CheckResult
    public e C0(@DrawableRes int r1) {
        return (e) super.j(r1);
    }

    @NonNull
    @CheckResult
    public e D0(@Nullable Drawable r1) {
        return (e) super.k(r1);
    }

    @NonNull
    @CheckResult
    public e E0() {
        return (e) super.l();
    }

    @NonNull
    @CheckResult
    public e F0(@NonNull DecodeFormat r1) {
        return (e) super.m(r1);
    }

    @NonNull
    public e G0() {
        return (e) super.S();
    }

    @NonNull
    @CheckResult
    public e H0() {
        return (e) super.T();
    }

    @NonNull
    @CheckResult
    public e I0() {
        return (e) super.U();
    }

    @NonNull
    @CheckResult
    public e J0() {
        return (e) super.V();
    }

    @NonNull
    @CheckResult
    public e K0(int r1, int r2) {
        return (e) super.Z(r1, r2);
    }

    @NonNull
    @CheckResult
    public e L0(@DrawableRes int r1) {
        return (e) super.a0(r1);
    }

    @NonNull
    @CheckResult
    public e M0(@Nullable Drawable r1) {
        return (e) super.b0(r1);
    }

    @NonNull
    @CheckResult
    public e N0(@NonNull Priority r1) {
        return (e) super.c0(r1);
    }

    @NonNull
    @CheckResult
    public <Y> e O0(@NonNull com.bumptech.glide.load.e<Y> r1, @NonNull Y r2) {
        return (e) super.h0(r1, r2);
    }

    @NonNull
    @CheckResult
    public e P0(@NonNull com.bumptech.glide.load.c r1) {
        return (e) super.i0(r1);
    }

    @NonNull
    @CheckResult
    public e Q0(@FloatRange float r1) {
        return (e) super.j0(r1);
    }

    @NonNull
    @CheckResult
    public e R0(boolean r1) {
        return (e) super.k0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a S() {
        return G0();
    }

    @NonNull
    @CheckResult
    public e S0(@NonNull com.bumptech.glide.load.i<Bitmap> r1) {
        return (e) super.l0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a T() {
        return H0();
    }

    @NonNull
    @CheckResult
    public e T0(boolean r1) {
        return (e) super.q0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a U() {
        return I0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a V() {
        return J0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a Z(int r1, int r2) {
        return K0(r1, r2);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a a0(@DrawableRes int r1) {
        return L0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a b(@NonNull com.bumptech.glide.request.a r1) {
        return v0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a b0(@Nullable Drawable r1) {
        return M0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a c() {
        return w0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a c0(@NonNull Priority r1) {
        return N0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return y0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a e() {
        return x0();
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a f() {
        return y0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a g(@NonNull Class r1) {
        return z0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a h(@NonNull com.bumptech.glide.load.engine.h r1) {
        return A0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a h0(@NonNull com.bumptech.glide.load.e r1, @NonNull Object r2) {
        return O0(r1, r2);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a i(@NonNull DownsampleStrategy r1) {
        return B0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a i0(@NonNull com.bumptech.glide.load.c r1) {
        return P0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a j(@DrawableRes int r1) {
        return C0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a j0(@FloatRange float r1) {
        return Q0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a k(@Nullable Drawable r1) {
        return D0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a k0(boolean r1) {
        return R0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a l() {
        return E0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a l0(@NonNull com.bumptech.glide.load.i r1) {
        return S0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a m(@NonNull DecodeFormat r1) {
        return F0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a q0(boolean r1) {
        return T0(r1);
    }

    @NonNull
    @CheckResult
    public e v0(@NonNull com.bumptech.glide.request.a<?> r1) {
        return (e) super.b(r1);
    }

    @NonNull
    public e w0() {
        return (e) super.c();
    }

    @NonNull
    @CheckResult
    public e x0() {
        return (e) super.e();
    }

    @CheckResult
    public e y0() {
        return (e) super.f();
    }

    @NonNull
    @CheckResult
    public e z0(@NonNull Class<?> r1) {
        return (e) super.g(r1);
    }
}
