package com.yy.hiyo.camera.album.adapters;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.i;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.b0;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.views.MyRecyclerView;
import com.yy.hiyo.camera.databinding.p;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FilepickerItemsAdapter extends c<p> {

    @NotNull
    private final Drawable A;

    @NotNull
    private final List<com.yy.hiyo.camera.album.models.b> y;

    @NotNull
    private final Drawable z;

    /* JADX WARN: Multi-variable type inference failed */
    public FilepickerItemsAdapter(@NotNull BaseSimpleActivity r8, @NotNull List<? extends com.yy.hiyo.camera.album.models.b> r9, @NotNull MyRecyclerView r10, @NotNull Function1<Object, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "activity");
        Intrinsics.checkNotNullParameter(r9, "fileDirItems");
        Intrinsics.checkNotNullParameter(r10, "recyclerView");
        Intrinsics.checkNotNullParameter(r11, "itemClick");
        super(r8, r10, null, r11);
        this.y = r9;
        Resources r1 = r8.getResources();
        Intrinsics.checkNotNullExpressionValue(r1, "activity.resources");
        Drawable r12 = b0.b(r1, R.drawable.ic_folder_vector, N(), 0, 4, null);
        this.z = r12;
        Resources r0 = r8.getResources();
        Intrinsics.checkNotNullExpressionValue(r0, "activity.resources");
        Drawable r13 = b0.b(r0, R.drawable.ic_file_vector, N(), 0, 4, null);
        this.A = r13;
        r12.setAlpha(180);
        r13.setAlpha(180);
    }

    public static final /* synthetic */ void T(FilepickerItemsAdapter r0, p r1, com.yy.hiyo.camera.album.models.b r2) {
        r0.Y(r1, r2);
    }

    private final String U(com.yy.hiyo.camera.album.models.b r5) {
        int r6 = r5.e();
        String r7 = E().getResources().getQuantityString(R.plurals.items, r6, new Object[]{Integer.valueOf(r6)});
        Intrinsics.checkNotNullExpressionValue(r7, "activity.resources.getQu…tems, children, children)");
        return r7;
    }

    private final void Y(p r5, com.yy.hiyo.camera.album.models.b r6) {
        r5.d.setText(r6.o());
        r5.d.setTextColor(N());
        r5.b.setTextColor(N());
        if (r6.w() == false) goto L5;
        r5.c.setImageDrawable(this.z);
        r5.b.setText(U(r6));
        return;
    L5:
        r5.b.setText(com.yy.hiyo.camera.base.ablum.extensions.a.b(r6.u()));
        String r0 = r6.q();
        i r1 = new i().e().k(this.A);
        Intrinsics.checkNotNullExpressionValue(r1, "RequestOptions()\n       …     .error(fileDrawable)");
        i r2 = r1;
        Object r3 = r0;
        if (h.x(r6.o(), ".apk", true) == false) goto L11;
        PackageInfo r7 = r5.b().getContext().getPackageManager().getPackageArchiveInfo(r0, 1);
        r3 = r0;
        if (r7 == null) goto L11;
        ApplicationInfo r8 = r7.applicationInfo;
        r8.sourceDir = r0;
        r8.publicSourceDir = r0;
        r3 = r8.loadIcon(r5.b().getContext().getPackageManager());
    L11:
        if (E().isDestroyed() == false) goto L13;
        return;
    L13:
        if (E().isFinishing() == false) goto L15;
        return;
    L15:
        if (c0.x(r3.toString()) == false) goto L17;
        com.bumptech.glide.h<Drawable> r9 = com.bumptech.glide.c.z(E()).f().I0(r3);
    L18:
        r9.s0(r2).D0(r5.c);
        return;
    L17:
        r9 = com.bumptech.glide.c.z(E()).v(r3).S0(com.bumptech.glide.load.resource.drawable.c.j());
        goto L18
    }

    @Override // com.yy.hiyo.camera.album.adapters.c
    public int D() {
        return 0;
    }

    @Override // com.yy.hiyo.camera.album.adapters.c
    public boolean F(int r1) {
        return false;
    }

    @Override // com.yy.hiyo.camera.album.adapters.c
    public int H(int r5) {
        Iterator<com.yy.hiyo.camera.album.models.b> r0 = this.y.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        if (r0.next().q().hashCode() != r5) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L16;
        r2 = r2 + 1;
        goto L4
    L16:
        return r2;
    L8:
        r3 = false;
        goto L9
    L12:
        return -1;
    }

    @Override // com.yy.hiyo.camera.album.adapters.c
    @NotNull
    public Integer I(int r2) {
        return Integer.valueOf(this.y.get(r2).q().hashCode());
    }

    @Override // com.yy.hiyo.camera.album.adapters.c
    public int L() {
        return this.y.size();
    }

    @Override // com.yy.hiyo.camera.album.adapters.c
    public void P(@NotNull Menu r2) {
        Intrinsics.checkNotNullParameter(r2, "menu");
    }

    public void V(@NotNull final c<p>.b r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "holder");
        final com.yy.hiyo.camera.album.models.b r6 = this.y.get(r5);
        r4.u(r6, true, false, new AnonymousClass1(this, r4, r6));
        z(r4);
    }

    @NotNull
    public c<p>.b W(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "parent");
        Context r0 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r0);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        p r7 = p.c(r2, r5, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        return A(r7);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r0, e);
        LayoutInflater r1 = LayoutInflater.from(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");
        r7 = p.c(r1, r5, false);
        goto L7
    }

    public void X(@NotNull c<p>.b r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        super.onViewRecycled(r2);
        if (E().isDestroyed() == false) goto L5;
        return;
    L5:
        if (E().isFinishing() == true) goto L9;
        com.bumptech.glide.c.z(E()).n(((p) r2.x()).c);
        return;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.y.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
        V((c.b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
        return W(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.a0 r1) {
        X((c.b) r1);
    }

    @Override // com.yy.hiyo.camera.album.adapters.c
    public void x(int r1) {
    }
}
