package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.permission.helper.e;
import com.yy.appbase.permission.helper.j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class a implements androidx.loader.app.a.InterfaceC0068a<Cursor> {
    private WeakReference<Context> a;
    private androidx.loader.app.a b;
    private b c;
    private int d;
    private boolean e;

    /* JADX INFO: renamed from: com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model.a$a, reason: collision with other inner class name */
    class C1196a extends j {
        final /* synthetic */ a a;

        C1196a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NonNull String[] r4) {
            a.a(this.a).d(1, null, this.a);
        }
    }

    public interface b {
        void U9();

        void x2(Cursor r1);
    }

    public a() {
    }

    static /* synthetic */ androidx.loader.app.a a(a r0) {
        return r0.b;
    }

    public int b() {
        return this.d;
    }

    public void c() {
        e.f(com.yy.base.startup.a.g().c(), new C1196a(this));
    }

    public void d(FragmentActivity r2, b r3) {
        this.a = new WeakReference(r2);
        this.b = r2.getSupportLoaderManager();
        this.c = r3;
    }

    public void e() {
        androidx.loader.app.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.a(1);
    L5:
        this.c = null;
    }

    public void f(androidx.loader.content.c<Cursor> r1, Cursor r2) {
        if (this.a.get() != null) goto L6;
        return;
    L6:
        if (this.e == true) goto L11;
        this.e = true;
        b r3 = this.c;
        if (r3 == null) goto L12;
        r3.x2(r2);
        return;
    L12:
        return;
    }

    public void g(int r1) {
        this.d = r1;
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public androidx.loader.content.c<Cursor> onCreateLoader(int r1, Bundle r2) {
        Context r3 = this.a.get();
        if (r3 != null) goto L6;
        return null;
    L6:
        this.e = false;
        return com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.loader.a.h(r3);
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public /* bridge */ /* synthetic */ void onLoadFinished(androidx.loader.content.c<Cursor> r1, Cursor r2) {
        f(r1, r2);
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public void onLoaderReset(androidx.loader.content.c<Cursor> r1) {
        if (this.a.get() != null) goto L5;
        return;
    L5:
        b r2 = this.c;
        if (r2 == null) goto L9;
        r2.U9();
        return;
    }
}
