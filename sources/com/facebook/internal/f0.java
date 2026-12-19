package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f0 {

    @NotNull
    public static final c f = null;

    @NotNull
    private final Context a;

    @NotNull
    private final Uri b;

    @Nullable
    private final b c;
    private final boolean d;

    @NotNull
    private final Object e;

    @Metadata
    public static final class a {

        @NotNull
        private final Context a;

        @NotNull
        private final Uri b;

        @Nullable
        private b c;
        private boolean d;

        @Nullable
        private Object e;

        public a(@NotNull Context r2, @NotNull Uri r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "imageUri");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final f0 a() {
            Context r1 = this.a;
            Uri r2 = this.b;
            b r3 = this.c;
            boolean r4 = this.d;
            Object r0 = this.e;
            if (r0 != null) goto L6;
            r0 = new Object();
        L9:
            return new f0(r1, r2, r3, r4, r0, null);
        L6:
            if (r0 != null) goto L9;
            throw new IllegalStateException("Required value was null.".toString());
        }

        @NotNull
        public final a b(boolean r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final a c(@Nullable b r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final a d(@Nullable Object r1) {
            this.e = r1;
            return this;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Builder(context=" + this.a + ", imageUri=" + this.b + ')';
        }
    }

    @Metadata
    public interface b {
        void a(@Nullable g0 r1);
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Uri a(@Nullable String r8, int r9, int r10, @Nullable String r11) {
            a1.n(r8, "userId");
            int r12 = Math.max(r9, 0);
            int r13 = Math.max(r10, 0);
            if (r12 != 0) goto L7;
            if (r13 != 0) goto L7;
            boolean r2 = false;
        L8:
            if (r2 == false) goto L25;
            Uri.Builder r3 = Uri.parse(t0.h()).buildUpon();
            kotlin.jvm.internal.d0 r4 = kotlin.jvm.internal.d0.a;
            String r14 = String.format(Locale.US, "%s/%s/picture", Arrays.copyOf(new Object[]{com.facebook.w.x(), r8}, 2));
            Intrinsics.checkNotNullExpressionValue(r14, "java.lang.String.format(locale, format, *args)");
            Uri.Builder r15 = r3.path(r14);
            if (r13 == 0) goto L12;
            r15.appendQueryParameter("height", String.valueOf(r13));
        L12:
            if (r12 == 0) goto L14;
            r15.appendQueryParameter("width", String.valueOf(r12));
        L14:
            r15.appendQueryParameter("migration_overrides", "{october_2012:true}");
            if (z0.e0(r11) == true) goto L18;
            r15.appendQueryParameter("access_token", r11);
        L22:
            Uri r16 = r15.build();
            Intrinsics.checkNotNullExpressionValue(r16, "builder.build()");
            return r16;
        L18:
            if (z0.e0(com.facebook.w.s()) == true) goto L22;
            if (z0.e0(com.facebook.w.m()) == true) goto L22;
            r15.appendQueryParameter("access_token", com.facebook.w.m() + '|' + com.facebook.w.s());
            goto L22
        L25:
            throw new IllegalArgumentException("Either width or height must be greater than 0".toString());
        L7:
            r2 = true;
            goto L8
        }
    }

    static {
        f = new c(null);
    }

    private f0(Context r1, Uri r2, b r3, boolean r4, Object r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public /* synthetic */ f0(Context r1, Uri r2, b r3, boolean r4, Object r5, DefaultConstructorMarker r6) {
        this(r1, r2, r3, r4, r5);
    }

    @Nullable
    public final b a() {
        return this.c;
    }

    @NotNull
    public final Object b() {
        return this.e;
    }

    @NotNull
    public final Uri c() {
        return this.b;
    }

    public final boolean d() {
        return this.d;
    }
}
