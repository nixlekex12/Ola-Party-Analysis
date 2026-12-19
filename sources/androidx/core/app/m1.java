package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements Iterable<Intent> {
    private final ArrayList<Intent> a;
    private final Context b;

    public interface a {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    private m1(Context r2) {
        this.a = new ArrayList();
        this.b = r2;
    }

    @NonNull
    public static m1 d(@NonNull Context r1) {
        return new m1(r1);
    }

    @NonNull
    public m1 a(@NonNull Intent r2) {
        this.a.add(r2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public m1 b(@NonNull Activity r2) {
        if ((r2 instanceof a) == false) goto L5;
        Intent r0 = ((a) r2).getSupportParentActivityIntent();
    L6:
        if (r0 != null) goto L8;
        r0 = q.a(r2);
    L8:
        if (r0 == null) goto L13;
        ComponentName r3 = r0.getComponent();
        if (r3 != null) goto L12;
        r3 = r0.resolveActivity(this.b.getPackageManager());
    L12:
        c(r3);
        a(r0);
    L13:
        return this;
    L5:
        r0 = null;
        goto L6
    }

    @NonNull
    public m1 c(@NonNull ComponentName r3) {
        int r0 = this.a.size();
        Context r1 = this.b;     // Catch: PackageManager.NameNotFoundException -> L9
    L4:
        Intent r4 = q.b(r1, r3);     // Catch: PackageManager.NameNotFoundException -> L9
        if (r4 == null) goto L8;
        this.a.add(r0, r4);     // Catch: PackageManager.NameNotFoundException -> L9
        r1 = this.b;     // Catch: PackageManager.NameNotFoundException -> L9
        r3 = r4.getComponent();     // Catch: PackageManager.NameNotFoundException -> L9
        goto L4
    L8:
        return this;
    L9:
        e = move-exception;
        Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
        throw new IllegalArgumentException(e);
    }

    public void e() {
        f(null);
    }

    public void f(@Nullable Bundle r5) {
        if (this.a.isEmpty() == true) goto L9;
        Intent[] r0 = (Intent[]) this.a.toArray(new Intent[0]);
        r0[0] = new Intent(r0[0]).addFlags(268484608);
        if (ContextCompat.startActivities(this.b, r0, r5) == true) goto L10;
        Intent r6 = new Intent(r0[r0.length - 1]);
        r6.addFlags(268435456);
        this.b.startActivity(r6);
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Override // java.lang.Iterable
    @NonNull
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.a.iterator();
    }
}
