package androidx.loader.app;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.i0;
import androidx.lifecycle.n;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    public interface InterfaceC0068a<D> {
        @NonNull
        @MainThread
        c<D> onCreateLoader(int r1, @Nullable Bundle r2);

        @MainThread
        void onLoadFinished(@NonNull c<D> r1, D r2);

        @MainThread
        void onLoaderReset(@NonNull c<D> r1);
    }

    public a() {
    }

    @NonNull
    public static <T extends n & i0> a c(@NonNull T r2) {
        return new b(r2, r2.getViewModelStore());
    }

    @MainThread
    public abstract void a(int r1);

    @Deprecated
    public abstract void b(String r1, FileDescriptor r2, PrintWriter r3, String[] r4);

    @NonNull
    @MainThread
    public abstract <D> c<D> d(int r1, @Nullable Bundle r2, @NonNull InterfaceC0068a<D> r3);

    public abstract void e();
}
