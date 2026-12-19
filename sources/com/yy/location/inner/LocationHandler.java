package com.yy.location.inner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class LocationHandler {

    @NotNull
    public static final a o = null;

    @NotNull
    private final Context a;

    @NotNull
    private final com.yy.location.b b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final ConcurrentLinkedQueue<SoftReference<com.yy.location.a>> e;

    @Nullable
    private com.yy.location.e f;

    @Nullable
    private com.yy.location.e g;
    private boolean h;
    private long i;

    @Nullable
    private com.yy.location.c j;

    @NotNull
    private final Runnable k;

    @NotNull
    private final com.yy.location.inner.b l;

    @NotNull
    private final com.yy.location.inner.b m;

    @SuppressLint({"MissingPermission"})
    @NotNull
    private final Runnable n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.location.inner.b {
        final /* synthetic */ LocationHandler a;

        b(LocationHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.location.inner.b
        public void a(boolean r4) {
            com.yy.base.logger.m.l("LocationHandler", "onLocationAvailability: " + r4, new Object[0]);
            if (r4 == true) goto L11;
            LocationHandler r5 = this.a;     // Catch: Throwable -> L6
            LocationHandler.l(r5, LocationHandler.j(r5).a());     // Catch: Throwable -> L6
            return;
        L6:
            th = move-exception;
            com.yy.base.logger.m.e("LocationHandler", th);
            return;
        }

        @Override // com.yy.location.inner.b
        public void b(@Nullable Location r6) {
            if (r6 == null) goto L5;
            LocationHandler r2 = this.a;
            u.Z(LocationHandler.k(r2));
            com.yy.base.logger.m.l("LocationHandler", "location: " + r6, new Object[0]);
            LocationHandler.l(r2, r6);
            return;
        L5:
            com.yy.base.logger.m.l("LocationHandler", "no location!", new Object[0]);
            LocationHandler.l(this.a, null);
        }
    }

    public static final class c implements com.yy.location.inner.b {
        final /* synthetic */ LocationHandler a;

        c(LocationHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.location.inner.b
        public void a(boolean r4) {
            com.yy.base.logger.m.l("LocationHandler", "onLocationAvailability2: " + r4, new Object[0]);
            u.Z(LocationHandler.k(this.a));
            com.yy.base.logger.m.l("LocationHandler", "native location failed", new Object[0]);
        }

        @Override // com.yy.location.inner.b
        public void b(@Nullable Location r5) {
            u.Z(LocationHandler.k(this.a));
            if (r5 == null) goto L6;
            LocationHandler r0 = this.a;
            com.yy.base.logger.m.l("LocationHandler", "native location return", new Object[0]);
            LocationHandler.l(r0, r5);
            return;
        }
    }

    static {
        o = new a(null);
    }

    public LocationHandler(@NotNull Context r2, @NotNull com.yy.location.b r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "locationFactory");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.b(new LocationHandler$mLocationServiceAdapter$2(this));
        this.d = kotlin.k.b(new LocationHandler$mNativeLocationServiceAdapter$2(this));
        this.e = new ConcurrentLinkedQueue();
        this.k = new com.yy.location.inner.c(this);
        this.l = new c(this);
        this.m = new b(this);
        this.n = new d(this);
        L();
    }

    private static final void A(LocationHandler r1, Location r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y(r2);
    }

    private final void B(double r9, double r11, com.yy.location.e.a r13) {
        List<Address> r10 = new Geocoder(this.a, Locale.getDefault()).getFromLocation(r9, r11, 1);     // Catch: Throwable -> L9
        if (r10 == null) goto L13;
        Address r12 = (Address) r.j0(r10);     // Catch: Throwable -> L9
        if (r12 == null) goto L14;
        r13.f(r12.getLocality()).h(r12.getLocality());     // Catch: Throwable -> L9
        r13.l(r12.getAdminArea());     // Catch: Throwable -> L9
        r13.g(r12.getCountryName()).i(r12.getCountryName());     // Catch: Throwable -> L9
        r13.b(r12.getPostalCode());     // Catch: Throwable -> L9
        r13.c(r12.getFeatureName());     // Catch: Throwable -> L9
        com.yy.base.logger.m.l("LocationHandler", "getGeocoderCity " + r12.getLocality() + ' ' + r12.getCountryName(), new Object[0]);     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L13:
        return;
    L9:
        com.yy.base.logger.m.d("LocationHandler", "geocoder.getFromLocation() error", new Object[0]);
    }

    private static final void E(LocationHandler r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.f != null) goto L6;
        r1.C();
        return;
    }

    private final void G(final com.yy.location.e r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.yy.base.logger.m.o();
        u.W(new i(this, r2));
    }

    private static final void H(LocationHandler r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.G(r1.t(true));
    }

    private static final void I(LocationHandler r2, com.yy.location.e r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Iterator<SoftReference<com.yy.location.a>> r4 = r2.e.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        SoftReference<com.yy.location.a> r0 = r4.next();
        if (r0.get() == null) goto L4;
        com.yy.location.a r1 = r0.get();
        if (r1 == null) goto L4;
        r1.onLocationChanged(r3, true);
        goto L4
    }

    private final void J() {
        u.W(new j(this));
    }

    private static final void K(LocationHandler r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Iterator<SoftReference<com.yy.location.a>> r0 = r4.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        SoftReference<com.yy.location.a> r1 = r0.next();
        if (r1.get() == null) goto L4;
        com.yy.location.a r2 = r1.get();
        if (r2 == null) goto L4;
        r2.onLocationChanged(r4.f, false);
        goto L4
    }

    private final void L() {
        if (this.g == null) goto L5;
        return;
    L5:
        u.q(new f(this));
    }

    private static final void M(LocationHandler r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r0 = r2.v();
        if (new File(r0).exists() == false) goto L9;
        com.yy.location.e r1 = (com.yy.location.e) com.yy.base.utils.json.a.h(r0, com.yy.location.e.class);
        if (r2.q(r1) == false) goto L7;
        r2.g = r1;
        r2.G(r1);
        return;
    L7:
        com.yy.base.logger.m.d("LocationHandler", "read location from file failed.", new Object[0]);
        return;
    }

    @RequiresPermission
    private final void P() {
        u.Z(this.n);
        w().c(this.m);
        u.r(this.k, 15000);
    }

    private static final void Q(LocationHandler r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.x().c(r1.l);
    }

    private final void R(final com.yy.location.e r2) {
        u.q(new e(this, r2));
    }

    private static final void S(LocationHandler r1, com.yy.location.e r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.base.utils.json.a.q(r1.v(), r2, com.yy.location.e.class);
    }

    public static /* synthetic */ void a(LocationHandler r0, Location r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void b(LocationHandler r0, com.yy.location.e r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void c(LocationHandler r0) {
        K(r0);
    }

    public static /* synthetic */ void d(LocationHandler r0) {
        Q(r0);
    }

    public static /* synthetic */ void e(LocationHandler r0) {
        E(r0);
    }

    public static /* synthetic */ void f(LocationHandler r0) {
        M(r0);
    }

    public static /* synthetic */ void g(LocationHandler r0, com.yy.location.e r1) {
        S(r0, r1);
    }

    public static /* synthetic */ void h(LocationHandler r0) {
        H(r0);
    }

    public static final /* synthetic */ com.yy.location.b i(LocationHandler r0) {
        return r0.b;
    }

    public static final /* synthetic */ l j(LocationHandler r0) {
        return r0.w();
    }

    public static final /* synthetic */ Runnable k(LocationHandler r0) {
        return r0.k;
    }

    public static final /* synthetic */ void l(LocationHandler r0, Location r1) {
        r0.z(r1);
    }

    private final void n() {
        com.yy.location.e r0 = this.f;
        if (r0 == null) goto L12;
        com.yy.location.e r1 = this.g;
        if (r1 == null) goto L13;
        com.yy.location.c r2 = this.j;
        if (r2 == null) goto L15;
        if (r2 == null) goto L14;
        r2.a(r0, r1);
        return;
    L14:
        return;
    L15:
        return;
    L13:
        return;
    }

    private final SoftReference<com.yy.location.a> o(com.yy.location.a r4) {
        Iterator<SoftReference<com.yy.location.a>> r0 = this.e.iterator();
    L3:
        com.yy.location.a r2 = null;
        if (r0.hasNext() == false) goto L10;
        SoftReference<com.yy.location.a> r1 = r0.next();
        if (r1 == null) goto L8;
        r2 = r1.get();
    L8:
        if (r2 != r4) goto L3;
        return r1;
    L10:
        return null;
    }

    private final void p() {
        if (com.yy.location.d.d() == true) goto L5;
        return;
    L5:
        if (this.f != null) goto L12;
        u.Z(this.n);
        long r2 = ((long) 20000) - Math.abs(System.currentTimeMillis() - this.i);
        if (r2 >= 0) goto L9;
        r2 = 0;
    L9:
        u.r(this.n, r2);
        return;
    }

    private final boolean q(com.yy.location.e r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        long r1 = r6.h();
        long r3 = System.currentTimeMillis() - r1;
        if (1 <= r3) goto L8;
        return false;
    L8:
        if (r3 >= 172800000) goto L12;
        return true;
    L12:
        return false;
    }

    private final void s() {
        w().b(this.m);
    }

    private final String v() {
        return w1.I("location").getAbsolutePath() + File.separator + "location_info.txt";
    }

    private final l w() {
        return (l) this.c.getValue();
    }

    private final l x() {
        return (l) this.d.getValue();
    }

    private final void y(Location r19) {
        if (r19 != null) goto L5;
        boolean r0 = false;
    L22:
        if (r0 == true) goto L24;
        this.h = true;
        com.yy.base.logger.m.w("LocationHandler", "location failed, isLocationFailedWithoutPermission", new Object[0]);
        R(null);
    L25:
        s();
        return;
    L24:
        u.Z(this.n);
        R(this.f);
        J();
        goto L25
    L5:
        if (com.yy.base.g.f == true) goto L8;
        com.yy.base.logger.m.l("LocationHandler", "my location: lat:%s, lng:%s", new Object[]{Double.valueOf(r19.getLatitude()), Double.valueOf(r19.getLongitude())});
    L8:
        double r2 = r19.getLatitude();
        double r4 = r19.getLongitude();
        if (com.yy.base.g.f == false) goto L19;
        String r10 = d1.o("wemeet_lgd_lat");
        Intrinsics.checkNotNullExpressionValue(r10, "getStringValue(SettingFl…EMEET_LONGITUDE_LATITUDE)");
        if (TextUtils.isEmpty(r10) == true) goto L19;
        List r1 = kotlin.text.h.J0(r10, new String[]{","}, false, 0, 6, null);
        if (r1.size() != 2) goto L19;
        String r3 = (String) r1.get(0);
        String r5 = (String) r1.get(1);
        if (TextUtils.isEmpty(r5) == true) goto L19;
        if (TextUtils.isEmpty(r5) == true) goto L19;
        double r6 = p1.L(r3);
        double r7 = p1.L(r5);
        double r8 = r6;
    L20:
        com.yy.location.e.a r11 = new com.yy.location.e.a().j(r7).k(r8).m(r19.getSpeed()).d(r19.getAltitude()).e(r19.getBearing()).n(r19.getTime());
        Intrinsics.checkNotNullExpressionValue(r11, "locationBuilder");
        B(r7, r8, r11);
        this.h = false;
        this.f = r11.a();
        n();
        r0 = true;
    L19:
        r7 = r2;
        r8 = r4;
        goto L20
    }

    private final void z(final Location r2) {
        if (u.O() == false) goto L5;
        u.q(new g(this, r2));
        return;
    L5:
        y(r2);
    }

    @RequiresPermission
    public final void C() {
        P();
        this.i = System.currentTimeMillis();
    }

    public final boolean D() {
        return this.h;
    }

    public final void F() {
        u.q(new h(this));
    }

    public final void N(@Nullable com.yy.location.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        SoftReference<com.yy.location.a> r3 = o(r2);
        this.e.remove(r3);
    }

    public final void O(@NotNull com.yy.location.c r2) {
        Intrinsics.checkNotNullParameter(r2, "abnormalCallback");
        this.j = r2;
        n();
    }

    public final void m(@Nullable com.yy.location.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (o(r3) != null) goto L9;
        this.e.add(new SoftReference(r3));
        return;
    }

    public final void r() {
        this.f = null;
        if (this.g == null) goto L6;
        this.g = null;
        R(null);
        return;
    }

    @Nullable
    public final com.yy.location.e t(boolean r2) {
        if (this.f != null) goto L5;
        p();
    L5:
        com.yy.location.e r0 = this.f;
        if (r0 == null) goto L8;
        return r0;
    L8:
        if (r2 == true) goto L10;
        return null;
    L10:
        return this.g;
    }

    @Nullable
    public final com.yy.location.e u() {
        com.yy.location.e r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.g;
    }
}
