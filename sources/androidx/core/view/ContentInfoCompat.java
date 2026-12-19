package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ContentInfoCompat {

    @NonNull
    private final f a;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Flags {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Source {
    }

    public static final class a {

        @NonNull
        private final c a;

        public a(@NonNull ClipData r3, int r4) {
            if (Build.VERSION.SDK_INT < 31) goto L5;
            c r0 = new b(r3, r4);
        L6:
            this.a = r0;
            return;
        L5:
            r0 = new d(r3, r4);
            goto L6
        }

        @NonNull
        public ContentInfoCompat a() {
            return this.a.build();
        }

        @NonNull
        public a b(@Nullable Bundle r2) {
            this.a.setExtras(r2);
            return this;
        }

        @NonNull
        public a c(int r2) {
            this.a.b(r2);
            return this;
        }

        @NonNull
        public a d(@Nullable Uri r2) {
            this.a.a(r2);
            return this;
        }
    }

    @RequiresApi
    private static final class b implements c {

        @NonNull
        private final ContentInfo.Builder a;

        b(@NonNull ClipData r2, int r3) {
            this.a = new ContentInfo.Builder(r2, r3);
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        public void a(@Nullable Uri r2) {
            androidx.core.view.f.a(this.a, r2);
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        public void b(int r2) {
            androidx.core.view.c.a(this.a, r2);
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        @NonNull
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new e(androidx.core.view.d.a(this.a)));
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        public void setExtras(@Nullable Bundle r2) {
            androidx.core.view.e.a(this.a, r2);
        }
    }

    private interface c {
        void a(@Nullable Uri r1);

        void b(int r1);

        @NonNull
        ContentInfoCompat build();

        void setExtras(@Nullable Bundle r1);
    }

    private static final class d implements c {

        @NonNull
        ClipData a;
        int b;
        int c;

        @Nullable
        Uri d;

        @Nullable
        Bundle e;

        d(@NonNull ClipData r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        public void a(@Nullable Uri r1) {
            this.d = r1;
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        public void b(int r1) {
            this.c = r1;
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        @NonNull
        public ContentInfoCompat build() {
            return new ContentInfoCompat(new g(this));
        }

        @Override // androidx.core.view.ContentInfoCompat.c
        public void setExtras(@Nullable Bundle r1) {
            this.e = r1;
        }
    }

    @RequiresApi
    private static final class e implements f {

        @NonNull
        private final ContentInfo a;

        e(@NonNull ContentInfo r1) {
            this.a = (ContentInfo) androidx.core.util.h.g(r1);
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        @NonNull
        public ContentInfo a() {
            return this.a;
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        @NonNull
        public ClipData b() {
            return androidx.core.view.g.a(this.a);
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        public int c() {
            return h.a(this.a);
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        public int getSource() {
            return i.a(this.a);
        }

        @NonNull
        public String toString() {
            return "ContentInfoCompat{" + this.a + "}";
        }
    }

    private interface f {
        @Nullable
        ContentInfo a();

        @NonNull
        ClipData b();

        int c();

        int getSource();
    }

    private static final class g implements f {

        @NonNull
        private final ClipData a;
        private final int b;
        private final int c;

        @Nullable
        private final Uri d;

        @Nullable
        private final Bundle e;

        g(d r5) {
            this.a = (ClipData) androidx.core.util.h.g(r5.a);
            this.b = androidx.core.util.h.c(r5.b, 0, 5, "source");
            this.c = androidx.core.util.h.f(r5.c, 1);
            this.d = r5.d;
            this.e = r5.e;
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        @Nullable
        public ContentInfo a() {
            return null;
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        @NonNull
        public ClipData b() {
            return this.a;
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        public int c() {
            return this.c;
        }

        @Override // androidx.core.view.ContentInfoCompat.f
        public int getSource() {
            return this.b;
        }

        @NonNull
        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append("ContentInfoCompat{clip=");
            r0.append(this.a.getDescription());
            r0.append(", source=");
            r0.append(ContentInfoCompat.e(this.b));
            r0.append(", flags=");
            r0.append(ContentInfoCompat.a(this.c));
            String r2 = "";
            if (this.d != null) goto L5;
            String r1 = "";
        L6:
            r0.append(r1);
            if (this.e == null) goto L10;
            r2 = ", hasExtras";
        L10:
            r0.append(r2);
            r0.append("}");
            return r0.toString();
        L5:
            r1 = ", hasLinkUri(" + this.d.toString().length() + ")";
            goto L6
        }
    }

    ContentInfoCompat(@NonNull f r1) {
        this.a = r1;
    }

    @NonNull
    @RestrictTo
    static String a(int r1) {
        if ((r1 & 1) == 0) goto L7;
        return "FLAG_CONVERT_TO_PLAIN_TEXT";
    L7:
        return String.valueOf(r1);
    }

    @NonNull
    @RestrictTo
    static String e(int r1) {
        if (r1 != 0) goto L4;
        return "SOURCE_APP";
    L4:
        if (r1 != 1) goto L6;
        return "SOURCE_CLIPBOARD";
    L6:
        if (r1 != 2) goto L8;
        return "SOURCE_INPUT_METHOD";
    L8:
        if (r1 != 3) goto L10;
        return "SOURCE_DRAG_AND_DROP";
    L10:
        if (r1 != 4) goto L12;
        return "SOURCE_AUTOFILL";
    L12:
        if (r1 != 5) goto L14;
        return "SOURCE_PROCESS_TEXT";
    L14:
        return String.valueOf(r1);
    }

    @NonNull
    @RequiresApi
    public static ContentInfoCompat g(@NonNull ContentInfo r2) {
        return new ContentInfoCompat(new e(r2));
    }

    @NonNull
    public ClipData b() {
        return this.a.b();
    }

    public int c() {
        return this.a.c();
    }

    public int d() {
        return this.a.getSource();
    }

    @NonNull
    @RequiresApi
    public ContentInfo f() {
        ContentInfo r0 = this.a.a();
        Objects.requireNonNull(r0);
        return r0;
    }

    @NonNull
    public String toString() {
        return this.a.toString();
    }
}
