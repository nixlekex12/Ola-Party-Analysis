package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @RestrictTo
    public static class a {
        private final b a;

        @RestrictTo
        public a(@Nullable b r1) {
            if (r1 != null) goto L6;
            r1 = e();
        L6:
            this.a = r1;
        }

        @Nullable
        private EmojiCompat.c a(@NonNull Context r2, @Nullable androidx.core.provider.e r3) {
            if (r3 != null) goto L6;
            return null;
        L6:
            return new g(r2, r3);
        }

        @NonNull
        private List<List<byte[]>> b(@NonNull Signature[] r5) {
            ArrayList r0 = new ArrayList();
            int r1 = r5.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L6;
            r0.add(r5[r2].toByteArray());
            r2 = r2 + 1;
            goto L3
        L6:
            return Collections.singletonList(r0);
        }

        @NonNull
        private androidx.core.provider.e d(@NonNull ProviderInfo r4, @NonNull PackageManager r5) throws PackageManager.NameNotFoundException {
            String r0 = r4.authority;
            String r6 = r4.packageName;
            return new androidx.core.provider.e(r0, r6, "emojicompat-emoji-font", b(this.a.b(r5, r6)));
        }

        @NonNull
        private static b e() {
            if (Build.VERSION.SDK_INT < 28) goto L7;
            return new d();
        L7:
            return new C0060c();
        }

        private boolean f(@Nullable ProviderInfo r2) {
            if (r2 == null) goto L9;
            ApplicationInfo r3 = r2.applicationInfo;
            if (r3 == null) goto L9;
            if ((r3.flags & 1) != 1) goto L9;
            return true;
        L9:
            return false;
        }

        @Nullable
        private ProviderInfo g(@NonNull PackageManager r4) {
            Iterator<ResolveInfo> r5 = this.a.c(r4, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            ResolveInfo r0 = r5.next();
            ProviderInfo r1 = this.a.a(r0);
            if (f(r1) == false) goto L4;
            return r1;
        L8:
            return null;
        }

        @Nullable
        @RestrictTo
        public EmojiCompat.c c(@NonNull Context r2) {
            return a(r2, h(r2));
        }

        @Nullable
        @RestrictTo
        @VisibleForTesting
        androidx.core.provider.e h(@NonNull Context r3) {
            PackageManager r4 = r3.getPackageManager();
            androidx.core.util.h.h(r4, "Package manager required to locate emoji font provider");
            ProviderInfo r0 = g(r4);
            if (r0 != null) goto L10;
            return null;
        L10:
            return d(r0, r4);
        L7:
            e = move-exception;
            Log.wtf("emoji2.text.DefaultEmojiConfig", e);
            return null;
        }
    }

    @RestrictTo
    public static class b {
        public b() {
        }

        @Nullable
        public ProviderInfo a(@NonNull ResolveInfo r1) {
            throw null;
        }

        @NonNull
        public Signature[] b(@NonNull PackageManager r2, @NonNull String r3) throws PackageManager.NameNotFoundException {
            return r2.getPackageInfo(r3, 64).signatures;
        }

        @NonNull
        public List<ResolveInfo> c(@NonNull PackageManager r1, @NonNull Intent r2, int r3) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c, reason: collision with other inner class name */
    @RequiresApi
    @RestrictTo
    public static class C0060c extends b {
        public C0060c() {
        }

        @Override // androidx.emoji2.text.c.b
        @Nullable
        public ProviderInfo a(@NonNull ResolveInfo r1) {
            return r1.providerInfo;
        }

        @Override // androidx.emoji2.text.c.b
        @NonNull
        public List<ResolveInfo> c(@NonNull PackageManager r1, @NonNull Intent r2, int r3) {
            return r1.queryIntentContentProviders(r2, r3);
        }
    }

    @RequiresApi
    @RestrictTo
    public static class d extends C0060c {
        public d() {
        }

        @Override // androidx.emoji2.text.c.b
        @NonNull
        public Signature[] b(@NonNull PackageManager r2, @NonNull String r3) throws PackageManager.NameNotFoundException {
            return r2.getPackageInfo(r3, 64).signatures;
        }
    }

    @Nullable
    public static g a(@NonNull Context r2) {
        return (g) new a(null).c(r2);
    }
}
