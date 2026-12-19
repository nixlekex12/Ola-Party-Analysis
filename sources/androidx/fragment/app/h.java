package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class h<E> extends e {

    @Nullable
    private final Activity a;

    @NonNull
    private final Context b;

    @NonNull
    private final Handler c;
    private final int d;
    final FragmentManager f;

    h(@Nullable Activity r2, @NonNull Context r3, @NonNull Handler r4, int r5) {
        this.f = new k();
        this.a = r2;
        this.b = (Context) androidx.core.util.h.h(r3, "context == null");
        this.c = (Handler) androidx.core.util.h.h(r4, "handler == null");
        this.d = r5;
    }

    h(@NonNull FragmentActivity r3) {
        this(r3, r3, new Handler(), 0);
    }

    @Override // androidx.fragment.app.e
    @Nullable
    public View c(int r1) {
        return null;
    }

    @Override // androidx.fragment.app.e
    public boolean d() {
        return true;
    }

    @Nullable
    Activity e() {
        return this.a;
    }

    @NonNull
    Handler f() {
        return this.c;
    }

    public void g(@NonNull String r1, @Nullable FileDescriptor r2, @NonNull PrintWriter r3, @Nullable String[] r4) {
    }

    @NonNull
    Context getContext() {
        return this.b;
    }

    @Nullable
    public abstract E h();

    @NonNull
    public LayoutInflater i() {
        return LayoutInflater.from(this.b);
    }

    @Deprecated
    public void j(@NonNull Fragment r1, @NonNull String[] r2, int r3) {
    }

    public boolean k(@NonNull Fragment r1) {
        return true;
    }

    public boolean l(@NonNull String r1) {
        return false;
    }

    public void m(@NonNull Fragment r1, @SuppressLint({"UnknownNullness"}) Intent r2, int r3, @Nullable Bundle r4) {
        if (r3 != (-1)) goto L7;
        ContextCompat.startActivity(this.b, r2, r4);
        return;
    L7:
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    @Deprecated
    public void n(@NonNull Fragment r10, @SuppressLint({"UnknownNullness"}) IntentSender r11, int r12, @Nullable Intent r13, int r14, int r15, int r16, @Nullable Bundle r17) throws IntentSender.SendIntentException {
        if (r12 != (-1)) goto L7;
        androidx.core.app.b.l(this.a, r11, r12, r13, r14, r15, r16, r17);
        return;
    L7:
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    public void o() {
    }
}
