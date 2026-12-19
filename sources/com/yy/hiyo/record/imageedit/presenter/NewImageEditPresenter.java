package com.yy.hiyo.record.imageedit.presenter;

import android.graphics.BitmapFactory;
import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.videorecord.v;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class NewImageEditPresenter extends BasePresenter<h> {

    @NotNull
    public static final a f = null;

    @Nullable
    private DefaultWindow a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<List<com.yy.hiyo.record.imageedit.model.b>> b;

    @NotNull
    private final Map<String, com.yy.hiyo.record.imageedit.component.a> c;

    @Nullable
    private ViewGroup d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public NewImageEditPresenter() {
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new LinkedHashMap();
    }

    public static /* synthetic */ void Xe(String r0, NewImageEditPresenter r1, int r2, double r3) {
        ef(r0, r1, r2, r3);
    }

    public static /* synthetic */ void Ye(List r0, NewImageEditPresenter r1, double r2) {
        df(r0, r1, r2);
    }

    private static final void df(List r12, NewImageEditPresenter r13, double r14) {
        Intrinsics.checkNotNullParameter(r12, "$list");
        Intrinsics.checkNotNullParameter(r13, "this$0");
        ArrayList r0 = new ArrayList();
        Iterator r15 = r12.iterator();
    L4:
        if (r15.hasNext() == false) goto L28;
        String r1 = (String) r15.next();
        com.yy.base.image.compress.a r2 = new com.yy.base.image.compress.a();
        r2.b = w1.V(r1);
        BitmapFactory.Options r3 = new BitmapFactory.Options();
        int r4 = 1;
        r3.inJustDecodeBounds = true;
        x1.e(r1, r3);
        if ((x1.i(r1) % 180) != 0) goto L8;
        r2.c = r3.outWidth;
        int r5 = r3.outHeight;
    L9:
        r2.d = r5;
        com.yy.hiyo.record.imageedit.model.b r6 = new com.yy.hiyo.record.imageedit.model.b();
        com.yy.base.image.compress.a r7 = new com.yy.base.image.compress.a();
        r7.b = r2.b;
        r7.c = r2.c;
        r7.d = r2.d;
        r6.n(r7);
        File r8 = v.a.c(r2.b);
        if (r8.isFile() == true) goto L12;
    L14:
        com.yy.hiyo.record.imageedit.model.b.C2270b r9 = new com.yy.hiyo.record.imageedit.model.b.C2270b();
        r9.c = com.yy.hiyo.record.imageedit.model.b.i.a();
        com.yy.base.image.compress.a r10 = r6.f();
        Intrinsics.e(r10);
        int r11 = r10.c;
        com.yy.base.image.compress.a r16 = r6.f();
        Intrinsics.e(r16);
        if (r11 <= r16.d) goto L17;
        r9.d = (int) ((r9.c * 3.0f) / 4);
        r4 = 3;
    L27:
        r9.d(r4);
        r6.o(r9);
        r0.add(r6);
        goto L4
    L17:
        com.yy.base.image.compress.a r17 = r6.f();
        Intrinsics.e(r17);
        int r18 = r17.c;
        com.yy.base.image.compress.a r19 = r6.f();
        Intrinsics.e(r19);
        if (r18 < r19.d) goto L20;
        r9.d = r9.c;
        r4 = 2;
        goto L27
    L20:
        if (r14 != 0.0d) goto L22;
        boolean r20 = true;
    L23:
        if (r20 == true) goto L25;
        r9.d = (int) (((double) r9.c) * l.e((((double) r2.d) * 1.0d) / ((double) r2.c), r14));
        r4 = 0;
        goto L27
    L25:
        r9.d = (int) ((r9.c * 5.0f) / 4);
        goto L27
    L22:
        r20 = false;
        goto L23
    L12:
        if (r8.exists() == false) goto L14;
        r6.q(r8.getAbsolutePath());
        goto L14
    L8:
        r2.c = r3.outHeight;
        r5 = r3.outWidth;
        goto L9
    L28:
        r13.b.n(r0);
    }

    private static final void ef(String r11, NewImageEditPresenter r12, int r13, double r14) {
        Intrinsics.checkNotNullParameter(r11, "$path");
        Intrinsics.checkNotNullParameter(r12, "this$0");
        ArrayList r0 = new ArrayList();
        com.yy.base.image.compress.a r1 = new com.yy.base.image.compress.a();
        r1.b = w1.V(r11);
        BitmapFactory.Options r2 = new BitmapFactory.Options();
        int r3 = 1;
        r2.inJustDecodeBounds = true;
        x1.e(r11, r2);
        if ((x1.i(r11) % 180) != 0) goto L5;
        r1.c = r2.outWidth;
        int r15 = r2.outHeight;
    L6:
        r1.d = r15;
        com.yy.hiyo.record.imageedit.model.b r16 = new com.yy.hiyo.record.imageedit.model.b();
        com.yy.base.image.compress.a r4 = new com.yy.base.image.compress.a();
        r4.b = r1.b;
        r4.c = r1.c;
        r4.d = r1.d;
        r16.n(r4);
        File r5 = v.a.c(r1.b);
        if (r5.isFile() == true) goto L9;
    L11:
        com.yy.hiyo.record.imageedit.model.b.C2270b r6 = new com.yy.hiyo.record.imageedit.model.b.C2270b();
        r6.c = com.yy.hiyo.record.imageedit.model.b.i.a();
        com.yy.base.image.compress.a r7 = r16.f();
        Intrinsics.e(r7);
        int r8 = r7.c;
        com.yy.base.image.compress.a r9 = r16.f();
        Intrinsics.e(r9);
        if (r8 <= r9.d) goto L14;
        r6.d = (int) ((r6.c * 3.0f) / 4);
        r3 = 3;
    L24:
        r6.d(r3);
        r16.o(r6);
        r16.k(r13);
        r0.add(r16);
        r12.b.n(r0);
        return;
    L14:
        com.yy.base.image.compress.a r10 = r16.f();
        Intrinsics.e(r10);
        int r17 = r10.c;
        com.yy.base.image.compress.a r18 = r16.f();
        Intrinsics.e(r18);
        if (r17 < r18.d) goto L17;
        r6.d = r6.c;
        r3 = 2;
        goto L24
    L17:
        if (r14 != 0.0d) goto L19;
        boolean r19 = true;
    L20:
        if (r19 == true) goto L22;
        r6.d = (int) (((double) r6.c) * l.e((((double) r1.d) * 1.0d) / ((double) r1.c), r14));
        r3 = 0;
        goto L24
    L22:
        r6.d = (int) ((r6.c * 5.0f) / 4);
        goto L24
    L19:
        r19 = false;
        goto L20
    L9:
        if (r5.exists() == false) goto L11;
        r16.q(r5.getAbsolutePath());
        goto L11
    L5:
        r1.c = r2.outHeight;
        r15 = r2.outWidth;
        goto L6
    }

    public final void Ze(@NotNull com.yy.hiyo.record.imageedit.component.a r3) {
        Intrinsics.checkNotNullParameter(r3, "component");
        this.c.put(r3.c(), r3);
        h r0 = getMvpContext();
        ViewGroup r1 = this.d;
        Intrinsics.e(r1);
        r3.i(r0, r1);
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<List<com.yy.hiyo.record.imageedit.model.b>> af() {
        return this.b;
    }

    public final void bf(final int r8, @NotNull final String r9, final double r10) {
        Intrinsics.checkNotNullParameter(r9, "path");
        u.q(new f(r9, this, r8, r10));
    }

    public final void cf(@NotNull final List<String> r2, final double r3) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (r.f(r2) == true) goto L6;
        u.q(new e(r2, this, r3));
        return;
    }

    public final void ff(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "rootView");
        this.d = r2;
    }

    @Nullable
    public final DefaultWindow getWindow() {
        return this.a;
    }

    public final void gf(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.a = r2;
    }

    public final void hf(int r4, @NotNull com.yy.hiyo.record.data.h r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "filterData");
        if (r4 >= 0) goto L5;
        return;
    L5:
        List<com.yy.hiyo.record.imageedit.model.b> r0 = this.b.f();
        if (r0 != null) goto L8;
        return;
    L8:
        if (r4 <= r0.size()) goto L10;
        return;
    L10:
        if (r6 == false) goto L16;
        Iterator<T> r8 = r0.iterator();
    L13:
        if (r8.hasNext() == false) goto L15;
        com.yy.hiyo.record.imageedit.model.b r9 = (com.yy.hiyo.record.imageedit.model.b) r8.next();
        r9.m(r5);
        r9.p(r7);
        goto L13
    L15:
        m.l("ImageEditPresenter", "SAVE applyAll", new Object[0]);
        return;
    L16:
        r0.get(r4).m(r5);
        r0.get(r4).p(r7);
        m.l("ImageEditPresenter", "SAVE currentImtem", new Object[0]);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L7;
        com.yy.framework.core.ui.dialog.frame.h r1 = r0.getDialogLinkManager();
        if (r1 == null) goto L7;
        r1.a();
    L7:
        Iterator<Map.Entry<String, com.yy.hiyo.record.imageedit.component.a>> r2 = this.c.entrySet().iterator();
    L9:
        if (r2.hasNext() == false) goto L13;
        com.yy.hiyo.record.imageedit.component.a r3 = r2.next().getValue();
        if (r3 == null) goto L9;
        r3.j();
        goto L9
    L13:
        this.c.clear();
        this.a = null;
        this.d = null;
    }
}
