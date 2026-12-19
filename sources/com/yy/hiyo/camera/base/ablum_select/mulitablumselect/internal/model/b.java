package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.model;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.Album;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class b implements androidx.loader.app.a.InterfaceC0068a<Cursor> {
    private WeakReference<Context> a;
    private androidx.loader.app.a b;
    private a c;

    public interface a {
        void O5();

        void d4(Cursor r1);
    }

    public b() {
    }

    public void a(@Nullable Album r3, boolean r4) {
        Bundle r0 = new Bundle();
        r0.putParcelable("args_album", r3);
        r0.putBoolean("args_enable_capture", r4);
        this.b.d(2, r0, this);
    }

    public void b(@NonNull FragmentActivity r2, @NonNull a r3) {
        this.a = new WeakReference(r2);
        this.b = r2.getSupportLoaderManager();
        this.c = r3;
    }

    public void c() {
        androidx.loader.app.a r0 = this.b;
        if (r0 == null) goto L5;
        r0.a(2);
    L5:
        this.c = null;
    }

    public void d(androidx.loader.content.c<Cursor> r1, Cursor r2) {
        if (this.a.get() != null) goto L5;
        return;
    L5:
        this.c.d4(r2);
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public androidx.loader.content.c<Cursor> onCreateLoader(int r4, Bundle r5) {
        Context r6 = this.a.get();
        if (r6 != null) goto L5;
        return null;
    L5:
        Album r1 = (Album) r5.getParcelable("args_album");
        if (r1 != null) goto L8;
        return null;
    L8:
        boolean r2 = false;
        if (r1.isAll() == false) goto L14;
        if (r5.getBoolean("args_enable_capture", false) == false) goto L14;
        r2 = true;
    L14:
        return com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.loader.b.g(r6, r1, r2);
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public /* bridge */ /* synthetic */ void onLoadFinished(androidx.loader.content.c<Cursor> r1, Cursor r2) {
        d(r1, r2);
    }

    @Override // androidx.loader.app.a.InterfaceC0068a
    public void onLoaderReset(androidx.loader.content.c<Cursor> r1) {
        if (this.a.get() != null) goto L5;
        return;
    L5:
        this.c.O5();
    }
}
