package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class b extends a<Cursor> {
    final c<Cursor>.a a;
    Uri b;
    String[] c;
    String d;
    String[] e;
    String f;
    Cursor g;
    androidx.core.os.a h;

    public b(@NonNull Context r1, @NonNull Uri r2, @Nullable String[] r3, @Nullable String r4, @Nullable String[] r5, @Nullable String r6) {
        super(r1);
        this.a = new c.a(this);
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public void a(Cursor r3) {
        if (isReset() == false) goto L7;
        if (r3 == null) goto L16;
        r3.close();
        return;
    L16:
        return;
    L7:
        Cursor r0 = this.g;
        this.g = r3;
        if (isStarted() == false) goto L10;
        super.deliverResult(r3);
    L10:
        if (r0 == null) goto L17;
        if (r0 != r3) goto L13;
        return;
    L13:
        if (r0.isClosed() == true) goto L19;
        r0.close();
        return;
    L19:
        return;
    }

    public Cursor b() {
        monitor-enter(this);
    L32:
        th = move-exception;
        throw th;
    L4:
        if (isLoadInBackgroundCanceled() == true) goto L31;
        this.h = new androidx.core.os.a();     // Catch: Throwable -> L32
        monitor-exit(this);     // Catch: Throwable -> L32
        Cursor r1 = androidx.core.content.a.a(getContext().getContentResolver(), this.b, this.c, this.d, this.e, this.f, this.h);     // Catch: Throwable -> L22
        if (r1 != null) goto L38;
    L15:
        monitor-enter(this);
        this.h = null;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return r1;
    L19:
        th = move-exception;
        throw th;
    L38:
        r1.getCount();     // Catch: RuntimeException -> L12 Throwable -> L22
        r1.registerContentObserver(this.a);     // Catch: RuntimeException -> L12 Throwable -> L22
    L12:
        e = move-exception;
        r1.close();     // Catch: Throwable -> L22
        throw e;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        monitor-enter(this);
        this.h = null;     // Catch: Throwable -> L27
        throw th;
    L27:
        th = move-exception;
        throw th;
    L31:
        throw new OperationCanceledException();     // Catch: Throwable -> L32
    }

    public void c(Cursor r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isClosed() == true) goto L8;
        r2.close();
        return;
    }

    @Override // androidx.loader.content.a
    public void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        monitor-enter(this);
        androidx.core.os.a r0 = this.h;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.a();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // androidx.loader.content.c
    public /* bridge */ /* synthetic */ void deliverResult(Object r1) {
        a((Cursor) r1);
    }

    @Override // androidx.loader.content.a, androidx.loader.content.c
    @Deprecated
    public void dump(String r1, FileDescriptor r2, PrintWriter r3, String[] r4) {
        super.dump(r1, r2, r3, r4);
        r3.print(r1);
        r3.print("mUri=");
        r3.println(this.b);
        r3.print(r1);
        r3.print("mProjection=");
        r3.println(Arrays.toString(this.c));
        r3.print(r1);
        r3.print("mSelection=");
        r3.println(this.d);
        r3.print(r1);
        r3.print("mSelectionArgs=");
        r3.println(Arrays.toString(this.e));
        r3.print(r1);
        r3.print("mSortOrder=");
        r3.println(this.f);
        r3.print(r1);
        r3.print("mCursor=");
        r3.println(this.g);
        r3.print(r1);
        r3.print("mContentChanged=");
        r3.println(this.mContentChanged);
    }

    @Override // androidx.loader.content.a
    public /* bridge */ /* synthetic */ void onCanceled(Cursor r1) {
        c(r1);
    }

    @Override // androidx.loader.content.c
    protected void onReset() {
        super.onReset();
        onStopLoading();
        Cursor r0 = this.g;
        if (r0 != null) goto L5;
    L7:
        this.g = null;
        return;
    L5:
        if (r0.isClosed() == true) goto L7;
        this.g.close();
        goto L7
    }

    @Override // androidx.loader.content.c
    protected void onStartLoading() {
        Cursor r0 = this.g;
        if (r0 == null) goto L6;
        a(r0);
    L6:
        if (takeContentChanged() == false) goto L8;
    L9:
        forceLoad();
        return;
    L8:
        if (this.g == null) goto L9;
    }

    @Override // androidx.loader.content.c
    protected void onStopLoading() {
        cancelLoad();
    }
}
