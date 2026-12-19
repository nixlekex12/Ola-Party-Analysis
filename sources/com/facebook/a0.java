package com.facebook;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.z0;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public class a0 extends AsyncTask<Void, Void, List<? extends GraphResponse>> {

    @NotNull
    public static final a d = null;
    private static final String e = null;

    @Nullable
    private final HttpURLConnection a;

    @NotNull
    private final b0 b;

    @Nullable
    private Exception c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
        e = a0.class.getCanonicalName();
    }

    public a0(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "requests");
        this(null, r2);
    }

    public a0(@Nullable HttpURLConnection r2, @NotNull b0 r3) {
        Intrinsics.checkNotNullParameter(r3, "requests");
        this.a = r2;
        this.b = r3;
    }

    @VisibleForTesting
    @Nullable
    public List<GraphResponse> a(@NotNull Void... r4) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L24;
        return null;
    L24:
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L26;
        return null;
    L26:
        Intrinsics.checkNotNullParameter(r4, "params");     // Catch: Throwable -> L18
        HttpURLConnection r5 = this.a;     // Catch: Exception -> L15 Throwable -> L18
        if (r5 != null) goto L13;
        List<GraphResponse> r6 = this.b.e();     // Catch: Exception -> L15 Throwable -> L18
    L27:
        return r6;
    L13:
        r6 = GraphRequest.n.o(r5, this.b);     // Catch: Exception -> L15 Throwable -> L18
    L15:
        e = move-exception;
        this.c = e;     // Catch: Throwable -> L18
        return null;
    L18:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L21
        return null;
    }

    protected void b(@NotNull List<GraphResponse> r6) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
    L15:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L19;
        return;
    L19:
        Intrinsics.checkNotNullParameter(r6, "result");     // Catch: Throwable -> L12
        super.onPostExecute(r6);     // Catch: Throwable -> L12
        Exception r7 = this.c;     // Catch: Throwable -> L12
        if (r7 == null) goto L21;
        z0 r0 = z0.a;     // Catch: Throwable -> L12
        String r1 = e;     // Catch: Throwable -> L12
        kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;     // Catch: Throwable -> L12
        String r8 = String.format("onPostExecute: exception encountered during request: %s", Arrays.copyOf(new Object[]{r7.getMessage()}, 1));     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r8, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L12
        z0.l0(r1, r8);     // Catch: Throwable -> L12
        return;
    L21:
        return;
    L12:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L15
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ List<? extends GraphResponse> doInBackground(Void[] r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return null;
    L18:
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return null;
    L16:
        return a(r3);
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
        return null;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(List<? extends GraphResponse> r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L18;
        return;
    L18:
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        b(r2);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L13
    }

    @Override // android.os.AsyncTask
    @VisibleForTesting
    public void onPreExecute() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L27;
        return;
    L27:
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L25;
        return;
    L25:
        super.onPreExecute();     // Catch: Throwable -> L19
        if (w.E() == false) goto L12;
        z0 r0 = z0.a;     // Catch: Throwable -> L19
        String r1 = e;     // Catch: Throwable -> L19
        kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;     // Catch: Throwable -> L19
        String r3 = String.format("execute async task: %s", Arrays.copyOf(new Object[]{this}, 1));     // Catch: Throwable -> L19
        Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(format, *args)");     // Catch: Throwable -> L19
        z0.l0(r1, r3);     // Catch: Throwable -> L19
    L12:
        if (this.b.k() == null) goto L14;
        return;
    L14:
        if ((Thread.currentThread() instanceof HandlerThread) == false) goto L16;
        Handler r4 = new Handler();     // Catch: Throwable -> L19
    L17:
        this.b.w(r4);     // Catch: Throwable -> L19
        return;
    L16:
        r4 = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);     // Catch: Throwable -> L22
    }

    @NotNull
    public String toString() {
        String r0 = "{RequestAsyncTask:  connection: " + this.a + ", requests: " + this.b + "}";
        Intrinsics.checkNotNullExpressionValue(r0, "StringBuilder()\n        .append(\"{RequestAsyncTask: \")\n        .append(\" connection: \")\n        .append(connection)\n        .append(\", requests: \")\n        .append(requests)\n        .append(\"}\")\n        .toString()");
        return r0;
    }
}
