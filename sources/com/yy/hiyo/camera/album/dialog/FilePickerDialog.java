package com.yy.hiyo.camera.album.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.adapters.FilepickerItemsAdapter;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.Breadcrumbs;
import com.yy.hiyo.camera.album.views.FastScroller;
import com.yy.hiyo.camera.album.views.MyFloatingActionButton;
import com.yy.hiyo.camera.album.views.MyRecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FilePickerDialog implements Breadcrumbs.a {

    @NotNull
    private final BaseSimpleActivity a;

    @NotNull
    private String b;
    private final boolean c;
    private boolean d;
    private final boolean e;
    private final boolean f;

    @NotNull
    private final Function1<String, Unit> g;

    @NotNull
    private final com.yy.hiyo.camera.databinding.h h;
    private boolean i;

    @NotNull
    private String j;

    @NotNull
    private HashMap<String, Parcelable> k;
    private androidx.appcompat.app.b l;

    /* JADX WARN: Multi-variable type inference failed */
    public FilePickerDialog(@NotNull BaseSimpleActivity r9, @NotNull String r10, boolean r11, boolean r12, boolean r13, boolean r14, @NotNull Function1<? super String, Unit> r15) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "currPath");
        Intrinsics.checkNotNullParameter(r15, "callback");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        this.d = r12;
        this.e = r13;
        this.f = r14;
        this.g = r15;
        LayoutInflater r16 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.h r17 = com.yy.hiyo.camera.databinding.h.c(r16);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r17, "bindingInflate(activity,…lepickerBinding::inflate)");
        this.h = r17;
        boolean r18 = true;
        this.i = true;
        this.j = "";
        this.k = new HashMap();
        if (new File(this.b).exists() == true) goto L11;
        this.b = ContextKt.v(this.a);
    L11:
        if (new File(this.b).isDirectory() == true) goto L13;
        this.b = com.yy.hiyo.camera.album.extensions.c0.s(this.b);
    L13:
        String r19 = this.b;
        String r110 = this.a.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r110, "activity.filesDir.absolutePath");
        androidx.appcompat.app.b r111 = null;
        if (kotlin.text.h.P(r19, r110, false, 2, null) == false) goto L16;
        this.b = ContextKt.v(this.a);
    L16:
        r17.b.setListener(this);
        A();
        androidx.appcompat.app.b.a r112 = new androidx.appcompat.app.b.a(this.a).setNegativeButton(R.string.cancel, null).setOnKeyListener(new h(this));
        if (this.c == true) goto L20;
        r112.setPositiveButton(R.string.ok, null);
    L20:
        if (this.e == false) goto L22;
        MyFloatingActionButton r113 = r17.c;
        Intrinsics.checkNotNullExpressionValue(r113, "_init_$lambda$2");
        com.yy.hiyo.camera.album.extensions.e0.c(r113);
        r113.setOnClickListener(new i(this));
    L22:
        Resources r114 = this.a.getResources();
        if (this.e == false) goto L25;
        int r115 = R.dimen.secondary_fab_bottom_margin;
    L26:
        int r116 = (int) r114.getDimension(r115);
        final MyFloatingActionButton r117 = r17.d;
        Intrinsics.checkNotNullExpressionValue(r117, "_init_$lambda$4");
        if (this.d == false) goto L29;
    L31:
        r18 = false;
    L32:
        com.yy.hiyo.camera.album.extensions.e0.d(r117, r18);
        ViewGroup.LayoutParams r118 = r117.getLayoutParams();
        Intrinsics.f(r118, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.d) r118)).bottomMargin = r116;
        r117.setOnClickListener(new j(this, r117));
        androidx.appcompat.app.b r119 = r112.create();
        Intrinsics.checkNotNullExpressionValue(r119, "builder.create()");
        BaseSimpleActivity r0 = this.a;
        CoordinatorLayout r1 = r17.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        ActivityKt.V(r0, r1, r119, u(), null, null, 24, null);
        this.l = r119;
        if (this.c == true) goto L43;
        if (r119 != null) goto L36;
        Intrinsics.x("mDialog");
    L37:
        Button r20 = r111.a(-1);
        if (r20 == null) goto L44;
        r20.setOnClickListener(new k(this));
        return;
    L44:
        return;
    L36:
        r111 = r119;
        goto L37
    L43:
        return;
    L29:
        if (this.f == false) goto L31;
    L25:
        r115 = R.dimen.activity_margin;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r21 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r21, "from(context)");
        r17 = com.yy.hiyo.camera.databinding.h.c(r21);
        goto L7
    }

    private final void A() {
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new FilePickerDialog$tryUpdateItems$1(this));
    }

    private final void B(List<? extends com.yy.hiyo.camera.album.models.b> r18) {
        if (n(r18) == false) goto L5;
    L12:
        final List r1 = kotlin.collections.r.J0(r18, kotlin.comparisons.a.b(new Function1[]{FilePickerDialog$updateItems$sortedItems$1.INSTANCE, FilePickerDialog$updateItems$sortedItems$2.INSTANCE}));
        BaseSimpleActivity r5 = this.a;
        MyRecyclerView r6 = this.h.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.filepickerList");
        FilepickerItemsAdapter r2 = new FilepickerItemsAdapter(r5, r1, r6, new FilePickerDialog$updateItems$adapter$1(this));
        r2.y(true);
        RecyclerView.m r7 = this.h.g.getLayoutManager();
        Intrinsics.f(r7, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager r8 = (LinearLayoutManager) r7;
        HashMap<String, Parcelable> r9 = this.k;
        String r10 = kotlin.text.h.h1(this.j, new char[]{'/'});
        Parcelable r11 = r8.onSaveInstanceState();
        Intrinsics.e(r11);
        r9.put(r10, r11);
        this.h.g.setAdapter(r2);
        this.h.b.setBreadcrumb(this.b);
        com.yy.hiyo.camera.databinding.h r3 = this.h;
        FastScroller r12 = r3.f;
        Context r4 = r3.b().getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "binding.root.context");
        r12.setAllowBubbleDisplay(ContextKt.l(r4).s());
        FastScroller r13 = this.h.f;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.filepickerFastscroller");
        MyRecyclerView r14 = this.h.g;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.filepickerList");
        FastScroller.ed(r13, r14, null, new FilePickerDialog$updateItems$1(this, r1), 2, null);
        r8.onRestoreInstanceState(this.k.get(kotlin.text.h.h1(this.b, new char[]{'/'})));
        MyRecyclerView r15 = this.h.g;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.filepickerList");
        com.yy.hiyo.camera.album.extensions.e0.g(r15, new FilePickerDialog$updateItems$2(this));
        this.i = false;
        this.j = this.b;
        return;
    L5:
        if (this.i == true) goto L12;
        if (this.c == true) goto L12;
        if (this.e == true) goto L12;
        C();
    }

    private final void C() {
        File r0 = new File(this.b);
        if (this.c == false) goto L7;
        if (r0.isFile() == false) goto L7;
    L10:
        x();
        return;
    L7:
        if (this.c == false) goto L9;
        return;
    L9:
        if (r0.isDirectory() == true) goto L10;
    }

    public static /* synthetic */ void b(FilePickerDialog r0, MyFloatingActionButton r1, View r2) {
        w(r0, r1, r2);
    }

    public static /* synthetic */ boolean c(FilePickerDialog r0, DialogInterface r1, int r2, KeyEvent r3) {
        return f(r0, r1, r2, r3);
    }

    public static /* synthetic */ void d(FilePickerDialog r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void e(FilePickerDialog r0, View r1) {
        g(r0, r1);
    }

    private static final boolean f(FilePickerDialog r2, DialogInterface r3, int r4, KeyEvent r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r5.getAction() == 1) goto L5;
    L13:
        return true;
    L5:
        if (r4 != 4) goto L13;
        Breadcrumbs r6 = r2.h.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.filepickerBreadcrumbs");
        if (r6.getChildCount() <= 1) goto L9;
        r6.u();
        r2.b = kotlin.text.h.h1(r6.getLastItem().q(), new char[]{'/'});
        r2.A();
        goto L13
    L9:
        androidx.appcompat.app.b r7 = r2.l;
        if (r7 != null) goto L12;
        Intrinsics.x("mDialog");
        r7 = null;
    L12:
        r7.dismiss();
        goto L13
    }

    private static final void g(FilePickerDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.C();
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.h h(FilePickerDialog r0) {
        return r0.h;
    }

    public static final /* synthetic */ void i(FilePickerDialog r0, String r1, boolean r2, Function1 r3) {
        r0.s(r1, r2, r3);
    }

    public static final /* synthetic */ androidx.appcompat.app.b j(FilePickerDialog r0) {
        return r0.l;
    }

    public static final /* synthetic */ void k(FilePickerDialog r0) {
        r0.A();
    }

    public static final /* synthetic */ void l(FilePickerDialog r0, List r1) {
        r0.B(r1);
    }

    public static final /* synthetic */ void m(FilePickerDialog r0) {
        r0.C();
    }

    private final boolean n(List<? extends com.yy.hiyo.camera.album.models.b> r3) {
        if ((r3 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L18;
        if (((com.yy.hiyo.camera.album.models.b) r4.next()).w() == false) goto L9;
        return true;
    L18:
        return false;
    L5:
        if (r3.isEmpty() == false) goto L7;
        return false;
    }

    private final void o() {
        new CreateNewFolderDialog(this.a, this.b, new FilePickerDialog$createNewFolder$1(this));
    }

    private final void s(String r20, boolean r21, Function1<? super List<? extends com.yy.hiyo.camera.album.models.b>, Unit> r22) {
        ArrayList r2 = new ArrayList();
        File[] r3 = new File(r20).listFiles();
        if (r3 != null) goto L6;
        r22.invoke(r2);
        return;
    L6:
        int r4 = 0;
        int r5 = r3.length;
    L7:
        if (r4 >= r5) goto L19;
        File r6 = r3[r4];
        if (this.d == false) goto L11;
    L13:
        String r9 = r6.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r9, "curPath");
        String r10 = com.yy.hiyo.camera.album.extensions.c0.o(r9);
        if (r21 == false) goto L16;
        Intrinsics.checkNotNullExpressionValue(r6, "file");
        long r11 = com.yy.hiyo.camera.album.extensions.y.g(r6, this.d);
    L17:
        long r13 = r11;
        boolean r12 = r6.isDirectory();
        Intrinsics.checkNotNullExpressionValue(r6, "file");
        r2.add(new com.yy.hiyo.camera.album.models.b(r9, r10, r12, com.yy.hiyo.camera.album.extensions.y.c(r6, this.d), r13, 0, 32, null));
    L18:
        r4 = r4 + 1;
        goto L7
    L16:
        r11 = r6.length();
        goto L17
    L11:
        if (r6.isHidden() == false) goto L13;
    L19:
        r22.invoke(r2);
    }

    private final int u() {
        if (this.c == false) goto L5;
        return R.string.select_file;
    L5:
        return R.string.select_folder;
    }

    private static final void v(FilePickerDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o();
    }

    private static final void w(final FilePickerDialog r1, final MyFloatingActionButton r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$this_apply");
        ActivityKt.C(r1.a, new FilePickerDialog$2$1$1(r2, r1));
    }

    private final void x() {
        if (this.b.length() != 1) goto L5;
        String r0 = this.b;
    L6:
        this.b = r0;
        this.g.invoke(r0);
        androidx.appcompat.app.b r1 = this.l;
        if (r1 != null) goto L9;
        Intrinsics.x("mDialog");
        r1 = null;
    L9:
        r1.dismiss();
        return;
    L5:
        r0 = kotlin.text.h.h1(this.b, new char[]{'/'});
        goto L6
    }

    @Override // com.yy.hiyo.camera.album.views.Breadcrumbs.a
    public void a(int r6) {
        if (r6 != 0) goto L4;
        new l0(this.a, this.b, new FilePickerDialog$breadcrumbClicked$1(this));
        return;
    L4:
        Object r7 = this.h.b.getChildAt(r6).getTag();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.camera.album.models.FileDirItem");
        com.yy.hiyo.camera.album.models.b r8 = (com.yy.hiyo.camera.album.models.b) r7;
        if (Intrinsics.c(this.b, kotlin.text.h.h1(r8.q(), new char[]{'/'})) == true) goto L9;
        this.b = r8.q();
        A();
        return;
    }

    @NotNull
    public final BaseSimpleActivity p() {
        return this.a;
    }

    @NotNull
    public final Function1<String, Unit> q() {
        return this.g;
    }

    @NotNull
    public final String r() {
        return this.b;
    }

    public final boolean t() {
        return this.c;
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void z(boolean r1) {
        this.d = r1;
    }
}
