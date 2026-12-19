package com.yy.hiyo.record.imageedit;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.record.imageedit.component.f;
import com.yy.hiyo.record.imageedit.component.r;
import com.yy.hiyo.record.imageedit.presenter.NewImageEditPresenter;
import com.yy.hiyo.videorecord.databinding.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImageEditWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    public static final a i = null;

    @NotNull
    private final g0 a;
    private final int b;
    private double c;

    @NotNull
    private final h d;
    private NewImageEditPresenter f;
    private r g;

    @NotNull
    private final k h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public ImageEditWindow(@NotNull Context r4, @NotNull g0 r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callBacks");
        Intrinsics.checkNotNullParameter(r6, "name");
        super(r4, r5, r6);
        this.a = r5;
        this.b = r7;
        this.c = 1.25d;
        this.d = PageMvpContext.k.c(this);
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        k r11 = k.c(r10, r8, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…mageEditBinding::inflate)");
        this.h = r11;
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = k.c(r12, r8, true);
        goto L7
    }

    private static final void Ac(List r3) {
        Intrinsics.checkNotNullParameter(r3, "$cropList");
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        w1.C(new File((String) r4.next()));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.w("ImageEditWindow", "delete crop file fail", new Object[]{e});
        goto L4
    }

    private static final void Bc(ImageEditWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.xc();
        r0.mCallBacks.onWindowExitEvent(true);
        com.yy.hiyo.videorecord.utils.a.a.f("back_click");
    }

    private final void Cc() {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, this.h.k);
    }

    private final void initView() {
        Cc();
        NewImageEditPresenter r0 = (NewImageEditPresenter) this.d.getPresenter(NewImageEditPresenter.class);
        this.f = r0;
        NewImageEditPresenter r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L5:
        r0.gf(this);
        NewImageEditPresenter r1 = this.f;
        if (r1 != null) goto L8;
        Intrinsics.x("imageEditPresenter");
        r1 = null;
    L8:
        r1.ff(this);
        this.g = new r();
        f r3 = new f();
        com.yy.hiyo.record.imageedit.component.k r4 = new com.yy.hiyo.record.imageedit.component.k();
        NewImageEditPresenter r5 = this.f;
        if (r5 != null) goto L11;
        Intrinsics.x("imageEditPresenter");
        r5 = null;
    L11:
        r r6 = this.g;
        if (r6 != null) goto L14;
        Intrinsics.x("viewPagerComponent");
        r6 = null;
    L14:
        r5.Ze(r6);
        NewImageEditPresenter r7 = this.f;
        if (r7 != null) goto L17;
        Intrinsics.x("imageEditPresenter");
        r7 = null;
    L17:
        r7.Ze(r3);
        NewImageEditPresenter r8 = this.f;
        if (r8 != null) goto L20;
        Intrinsics.x("imageEditPresenter");
    L21:
        r2.Ze(r4);
        YYImageView r9 = this.h.m;
        if (r9 == null) goto L24;
        r9.setOnClickListener(new c(this));
    L24:
        r3.o(this.b);
        return;
    L20:
        r2 = r8;
        goto L21
    }

    public static /* synthetic */ void uc(ImageEditWindow r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void wc(List r0) {
        Ac(r0);
    }

    public final void Ec(int r3, @NotNull String r4, double r5) {
        Intrinsics.checkNotNullParameter(r4, "path");
        this.c = r5;
        NewImageEditPresenter r0 = this.f;
        r r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L5:
        r0.bf(r3, r4, r5);
        r r6 = this.g;
        if (r6 != null) goto L8;
        Intrinsics.x("viewPagerComponent");
    L9:
        r1.r(this.b, this.c);
        return;
    L8:
        r1 = r6;
        goto L9
    }

    public final void Fc(@NotNull List<String> r3, double r4) {
        Intrinsics.checkNotNullParameter(r3, "path");
        this.c = r4;
        NewImageEditPresenter r0 = this.f;
        r r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L5:
        r0.cf(r3, r4);
        r r5 = this.g;
        if (r5 != null) goto L8;
        Intrinsics.x("viewPagerComponent");
    L9:
        r1.r(this.b, this.c);
        return;
    L8:
        r1 = r5;
        goto L9
    }

    @NotNull
    public final g0 getCallBacks() {
        return this.a;
    }

    @NotNull
    public final h getMvpContext() {
        return this.d;
    }

    public final int getPreSize() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return false;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void xc() {
        NewImageEditPresenter r0 = this.f;
        NewImageEditPresenter r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L6:
        if (r0.isDestroyed() == true) goto L33;
        NewImageEditPresenter r2 = this.f;
        if (r2 != null) goto L10;
        Intrinsics.x("imageEditPresenter");
    L11:
        List<com.yy.hiyo.record.imageedit.model.b> r3 = r1.af().f();
        final ArrayList r4 = new ArrayList();
        if (r3 == null) goto L22;
        Iterator<T> r5 = r3.iterator();
    L15:
        if (r5.hasNext() == false) goto L22;
        com.yy.hiyo.record.imageedit.model.b.C2270b r6 = ((com.yy.hiyo.record.imageedit.model.b) r5.next()).b();
        if (r6 == null) goto L15;
        String r7 = r6.b;
        if (r7 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r7, "path");
        r4.add(r7);
    L22:
        if ((!r4.isEmpty()) == false) goto L24;
        u.q(new b(r4));
    L24:
        m.l("ImageEditWindow", "begin to Delete no use crop image", new Object[0]);
        return;
    L10:
        r1 = r2;
        goto L11
    }
}
