package com.yy.base.env;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* JADX INFO: loaded from: classes5.dex */
public class f<TranscodeType> extends com.bumptech.glide.h<TranscodeType> {
    f(@NonNull com.bumptech.glide.c r1, @NonNull com.bumptech.glide.i r2, @NonNull Class<TranscodeType> r3, @NonNull Context r4) {
        super(r1, r2, r3, r4);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> A1(@NonNull com.bumptech.glide.j<?, ? super TranscodeType> r1) {
        return (f) super.S0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> B1(boolean r1) {
        return (f) super.q0(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h F0(@Nullable com.bumptech.glide.request.h r1) {
        return e1(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h G0(@Nullable Uri r1) {
        return f1(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h H0(@Nullable @DrawableRes @RawRes Integer r1) {
        return g1(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h I0(@Nullable Object r1) {
        return h1(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h J0(@Nullable String r1) {
        return i1(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h K0(@Nullable byte[] r1) {
        return j1(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h R0(@Nullable com.bumptech.glide.h r1) {
        return x1(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a S() {
        return k1();
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h S0(@NonNull com.bumptech.glide.j r1) {
        return A1(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a T() {
        return l1();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> T0(@Nullable com.bumptech.glide.request.h<TranscodeType> r1) {
        return (f) super.r0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a U() {
        return m1();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> U0(@NonNull com.bumptech.glide.request.a<?> r1) {
        return (f) super.s0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a V() {
        return n1();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> V0() {
        return (f) super.e();
    }

    @CheckResult
    public f<TranscodeType> W0() {
        return (f) super.w0();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> X0(@NonNull Class<?> r1) {
        return (f) super.g(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a Y(int r1) {
        return o1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> Y0(@NonNull com.bumptech.glide.load.engine.h r1) {
        return (f) super.h(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a Z(int r1, int r2) {
        return p1(r1, r2);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> Z0(@NonNull DownsampleStrategy r1) {
        return (f) super.i(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a a0(@DrawableRes int r1) {
        return q1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> a1(@DrawableRes int r1) {
        return (f) super.j(r1);
    }

    @Override // com.bumptech.glide.h, com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a b(@NonNull com.bumptech.glide.request.a r1) {
        return U0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a b0(@Nullable Drawable r1) {
        return r1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> b1(@Nullable Drawable r1) {
        return (f) super.k(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a c0(@NonNull Priority r1) {
        return s1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> c1() {
        return (f) super.l();
    }

    @Override // com.bumptech.glide.h, com.bumptech.glide.request.a
    @CheckResult
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return W0();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> d1(@NonNull DecodeFormat r1) {
        return (f) super.m(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a e() {
        return V0();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> e1(@Nullable com.bumptech.glide.request.h<TranscodeType> r1) {
        return (f) super.F0(r1);
    }

    @Override // com.bumptech.glide.h, com.bumptech.glide.request.a
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a f() {
        return W0();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> f1(@Nullable Uri r1) {
        return (f) super.G0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a g(@NonNull Class r1) {
        return X0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> g1(@Nullable @DrawableRes @RawRes Integer r1) {
        return (f) super.H0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a h(@NonNull com.bumptech.glide.load.engine.h r1) {
        return Y0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a h0(@NonNull com.bumptech.glide.load.e r1, @NonNull Object r2) {
        return t1(r1, r2);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> h1(@Nullable Object r1) {
        return (f) super.I0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a i(@NonNull DownsampleStrategy r1) {
        return Z0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a i0(@NonNull com.bumptech.glide.load.c r1) {
        return u1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> i1(@Nullable String r1) {
        return (f) super.J0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a j(@DrawableRes int r1) {
        return a1(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a j0(@FloatRange float r1) {
        return v1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> j1(@Nullable byte[] r1) {
        return (f) super.K0(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a k(@Nullable Drawable r1) {
        return b1(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a k0(boolean r1) {
        return w1(r1);
    }

    @NonNull
    public f<TranscodeType> k1() {
        return (f) super.S();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a l() {
        return c1();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a l0(@NonNull com.bumptech.glide.load.i r1) {
        return y1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> l1() {
        return (f) super.T();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a m(@NonNull DecodeFormat r1) {
        return d1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> m1() {
        return (f) super.U();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> n1() {
        return (f) super.V();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> o1(int r1) {
        return (f) super.Y(r1);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a p0(@NonNull com.bumptech.glide.load.i[] r1) {
        return z1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> p1(int r1, int r2) {
        return (f) super.Z(r1, r2);
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.request.a q0(boolean r1) {
        return B1(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> q1(@DrawableRes int r1) {
        return (f) super.a0(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h r0(@Nullable com.bumptech.glide.request.h r1) {
        return T0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> r1(@Nullable Drawable r1) {
        return (f) super.b0(r1);
    }

    @Override // com.bumptech.glide.h
    @NonNull
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h s0(@NonNull com.bumptech.glide.request.a r1) {
        return U0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> s1(@NonNull Priority r1) {
        return (f) super.c0(r1);
    }

    @NonNull
    @CheckResult
    public <Y> f<TranscodeType> t1(@NonNull com.bumptech.glide.load.e<Y> r1, @NonNull Y r2) {
        return (f) super.h0(r1, r2);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> u1(@NonNull com.bumptech.glide.load.c r1) {
        return (f) super.i0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> v1(@FloatRange float r1) {
        return (f) super.j0(r1);
    }

    @Override // com.bumptech.glide.h
    @CheckResult
    public /* bridge */ /* synthetic */ com.bumptech.glide.h w0() {
        return W0();
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> w1(boolean r1) {
        return (f) super.k0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> x1(@Nullable com.bumptech.glide.h<TranscodeType> r1) {
        return (f) super.R0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> y1(@NonNull com.bumptech.glide.load.i<Bitmap> r1) {
        return (f) super.l0(r1);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> z1(@NonNull com.bumptech.glide.load.i<Bitmap>... r1) {
        return (f) super.p0(r1);
    }
}
