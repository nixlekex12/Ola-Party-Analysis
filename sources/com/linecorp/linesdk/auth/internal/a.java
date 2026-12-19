package com.linecorp.linesdk.auth.internal;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.linecorp.linesdk.LineApiError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class a {
    static final com.linecorp.linesdk.auth.internal.b b = null;

    @NonNull
    final d a;

    /* JADX INFO: renamed from: com.linecorp.linesdk.auth.internal.a$a, reason: collision with other inner class name */
    @VisibleForTesting
    static class C0594a {

        @NonNull
        final Intent a;

        @Nullable
        final Bundle b;
        final boolean c;

        C0594a(@NonNull Intent r1, @Nullable Bundle r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    static class b {

        @NonNull
        final Intent a;

        @Nullable
        final Bundle b;

        @NonNull
        final String c;
        final boolean d;

        @VisibleForTesting
        b(@NonNull Intent r1, @Nullable Bundle r2, @NonNull String r3, boolean r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }
    }

    static class c {

        @Nullable
        final String a;

        @Nullable
        private final String b;

        @Nullable
        private final String c;

        @Nullable
        private final String d;

        c(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @NonNull
        @VisibleForTesting
        static c a(@NonNull String r2) {
            return new c(null, null, null, r2);
        }

        final boolean b() {
            if (TextUtils.isEmpty(this.a) == true) goto L6;
            return true;
        L6:
            return false;
        }

        final boolean c() {
            if (TextUtils.isEmpty(this.d) == true) goto L5;
            return false;
        L5:
            if (b() == true) goto L10;
            return true;
        L10:
            return false;
        }

        @NonNull
        final LineApiError d() {
            if (c() == false) goto L10;
            return new LineApiError(new JSONObject().putOpt("error", this.b).putOpt("error_description", this.c).toString());
        L6:
            e = move-exception;
            return new LineApiError(e);
        L10:
            return new LineApiError(this.d);
        }
    }

    static {
        b = new com.linecorp.linesdk.auth.internal.b(6, 9, 0);
    }

    a(@NonNull d r1) {
        this.a = r1;
    }

    @NonNull
    static List<Intent> a(@NonNull Uri r4, @NonNull Collection<ResolveInfo> r5, @Nullable Bundle r6) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator<ResolveInfo> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        ResolveInfo r1 = r7.next();
        Intent r2 = new Intent("android.intent.action.VIEW");
        r2.setData(r4);
        r2.setPackage(r1.activityInfo.packageName);
        if (r6 == null) goto L8;
        r2.putExtras(r6);
    L8:
        r0.add(r2);
        goto L4
    L9:
        return r0;
    }
}
