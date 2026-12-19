package com.yy.hiyo.record.imagecrop;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.record.imagecrop.view.ScaleCropImageView;
import com.yy.hiyo.videorecord.databinding.j;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImageScaleCropWindow extends DefaultWindow implements com.yy.appbase.room.b, ScaleCropImageView.d {

    @NotNull
    public static final a j = null;

    @NotNull
    private final g0 a;
    private final int b;

    @NotNull
    private final com.yy.hiyo.mvp.base.h c;
    private ImgScaleCropPresenter d;

    @Nullable
    private com.yy.appbase.common.e<com.yy.hiyo.record.imageedit.model.a> f;

    @Nullable
    private com.yy.hiyo.record.imageedit.model.b.C2270b g;

    @Nullable
    private com.yy.base.image.compress.a h;

    @NotNull
    private final j i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ ImageScaleCropWindow a;

        b(ImageScaleCropWindow r1) {
            this.a = r1;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r1, int r2, boolean r3) {
            if (r3 == false) goto L5;
            ImageScaleCropWindow.Fc(this.a, r2);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    static {
        j = new a(null);
    }

    public ImageScaleCropWindow(@NotNull Context r4, @NotNull g0 r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callBacks");
        Intrinsics.checkNotNullParameter(r6, "name");
        super(r4, r5, r6);
        this.a = r5;
        this.b = r7;
        this.c = PageMvpContext.k.c(this);
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        j r11 = j.c(r10, r8, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…mageCropBinding::inflate)");
        this.i = r11;
        initView();
        Oc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = j.c(r12, r8, true);
        goto L7
    }

    public /* synthetic */ ImageScaleCropWindow(Context r1, g0 r2, String r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = 1;
    L5:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void Ac(ImageScaleCropWindow r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void Bc(ImageScaleCropWindow r0, com.yy.base.image.compress.a r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void Cc(ImageScaleCropWindow r0, Bitmap r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Ec(ImageScaleCropWindow r0, RadioGroup r1, int r2) {
        Nc(r0, r1, r2);
    }

    public static final /* synthetic */ void Fc(ImageScaleCropWindow r0, int r1) {
        r0.cd(r1);
    }

    private final void Ic(int r4) {
        m.l(com.yy.appbase.extensions.b.a(this), "changeCropType====  " + r4, new Object[0]);
        com.yy.hiyo.videorecord.utils.a.a.f("size_choose_click");
        ImgScaleCropPresenter r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L5:
        r0.Ze().n(Integer.valueOf(r4));
    }

    private final void Jc() {
        if (Build.VERSION.SDK_INT > 22) goto L5;
        ViewGroup.LayoutParams r0 = this.i.n.getLayoutParams();
        r0.height = -2;
        this.i.n.setLayoutParams(r0);
    L5:
        this.i.n.setOnSeekBarChangeListener(new b(this));
        this.i.n.setProgress(45);
        this.i.n.setMax(90);
    }

    private static final void Kc(ImageScaleCropWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.ad();
        r0.mCallBacks.onWindowExitEvent(false);
        com.yy.hiyo.videorecord.utils.a.a.f("size_pg_recover_click");
    }

    private static final void Mc(ImageScaleCropWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ScaleCropImageView r2 = r0.i.f;
        ImgScaleCropPresenter r3 = r0.d;
        if (r3 != null) goto L5;
        Intrinsics.x("imageEditPresenter");
        r3 = null;
    L5:
        r2.B(r3.Ye());
        com.yy.hiyo.videorecord.utils.a.a.f("size_pg_define_click");
    }

    private static final void Nc(ImageScaleCropWindow r0, RadioGroup r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r2 != R.id.radio_ratio_ori) goto L7;
        int r3 = 0;
    L5:
        r0.Ic(r3);
        return;
    L7:
        if (r2 != R.id.radio_ratio_45) goto L10;
        r3 = 1;
        goto L5
    L10:
        if (r2 != R.id.radio_ratio_11) goto L13;
        r3 = 2;
        goto L5
    L13:
        if (r2 != R.id.radio_ratio_43) goto L16;
        r3 = 3;
        goto L5
    L16:
        if (r2 != R.id.radio_ratio_16_9) goto L19;
        r3 = 4;
        goto L5
    L19:
        if (r2 != R.id.radio_ratio_2_1) goto L22;
        r3 = 5;
        goto L5
    }

    private final void Oc() {
        ImgScaleCropPresenter r0 = this.d;
        ImgScaleCropPresenter r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L5:
        r0.Ze().j(this.c, new com.yy.hiyo.record.imagecrop.b(this));
        ImgScaleCropPresenter r2 = this.d;
        if (r2 != null) goto L8;
        Intrinsics.x("imageEditPresenter");
    L9:
        r1.af().j(this.c, new c(this));
        return;
    L8:
        r1 = r2;
        goto L9
    }

    private static final void Sc(ImageScaleCropWindow r3, Integer r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r3.bd(r4.intValue());
        if (r4.intValue() != 1) goto L7;
        RadioButton r5 = r3.i.k;
    L5:
        r5.setChecked(true);
        return;
    L7:
        if (r4.intValue() != 2) goto L10;
        r5 = r3.i.g;
        goto L5
    L10:
        if (r4.intValue() != 3) goto L13;
        r5 = r3.i.j;
        goto L5
    L13:
        if (r4.intValue() != 4) goto L15;
        r5 = r3.i.h;
        goto L5
    L15:
        int r6 = r4.intValue();
        j r7 = r3.i;
        if (r6 != 5) goto L18;
        r5 = r7.i;
        goto L5
    L18:
        r5 = r7.l;
        goto L5
    }

    private static final void Tc(final ImageScaleCropWindow r1, final com.yy.base.image.compress.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.q(new g(r1, r2));
    }

    private static final void Uc(final ImageScaleCropWindow r2, com.yy.base.image.compress.a r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ImgScaleCropPresenter r0 = r2.d;
        if (r0 != null) goto L5;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L5:
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        final Bitmap r4 = r0.cf(r3);
        if (r4 == null) goto L9;
        u.W(new h(r2, r4));
        return;
    }

    private static final void Vc(ImageScaleCropWindow r1, Bitmap r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i.f.setImageBitmap(r2);
        com.yy.hiyo.record.imageedit.model.b.C2270b r3 = r1.g;
        if (r3 == null) goto L10;
        Matrix r4 = r3.c();
        if (r4 == null) goto L11;
        r1.i.f.s(r4);
        if (r4.isIdentity() == true) goto L12;
        float r5 = r1.i.f.u(r4);
        r1.i.n.d((int) r5);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void Yc() {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, this.i.m);
    }

    private final void bd(int r2) {
        if (r2 != 0) goto L4;
        ImgScaleCropPresenter r3 = this.d;
        if (r3 != null) goto L19;
        Intrinsics.x("imageEditPresenter");
        r3 = null;
    L19:
        float r4 = r3.Xe();
    L20:
        this.i.f.setCropRatio(r4);
        return;
    L4:
        if (r2 != 1) goto L6;
        r4 = 0.8f;
        goto L20
    L6:
        if (r2 != 3) goto L8;
        r4 = 1.3333334f;
        goto L20
    L8:
        if (r2 != 4) goto L10;
        r4 = 1.7777778f;
        goto L20
    L10:
        if (r2 == 5) goto L12;
        r4 = 1.0f;
        goto L20
    L12:
        r4 = 2.0f;
        goto L20
    }

    private final void cd(int r2) {
        j r3 = this.i;
        r3.f.setMatriRatotion(r3.n.getDoubleProgress());
    }

    private final void initView() {
        Yc();
        this.d = (ImgScaleCropPresenter) this.c.getPresenter(ImgScaleCropPresenter.class);
        this.i.f.setOnBitmapSaveCompleteListener(this);
        this.i.p.setOnClickListener(new d(this));
        this.i.q.setOnClickListener(new e(this));
        this.i.c.setOnCheckedChangeListener(new f(this));
        Jc();
    }

    public static /* synthetic */ void uc(ImageScaleCropWindow r0, com.yy.base.image.compress.a r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void wc(ImageScaleCropWindow r0, View r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void xc(ImageScaleCropWindow r0, Integer r1) {
        Sc(r0, r1);
    }

    @Override // com.yy.hiyo.record.imagecrop.view.ScaleCropImageView.d
    public void E4(@Nullable File r4) {
        m.l(com.yy.appbase.extensions.b.a(this), "savefile fail==", new Object[0]);
        ToastUtils.m(com.yy.base.g.b, R.string.tip_save_notice_failed, 0);
    }

    @Override // com.yy.hiyo.record.imagecrop.view.ScaleCropImageView.d
    public void X3(@Nullable File r8) {
        m.l(com.yy.appbase.extensions.b.a(this), "savefile success==", new Object[0]);
        if (this.f == null) goto L21;
        if (r8 == null) goto L22;
        ImgScaleCropPresenter r0 = this.d;
        ImgScaleCropPresenter r2 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("imageEditPresenter");
        r0 = null;
    L8:
        Point r1 = r0.Ye();
        Matrix r4 = this.i.f.getCurrentMatrix();
        if (r4 != null) goto L11;
        r4 = new Matrix();
    L11:
        ImgScaleCropPresenter r5 = this.d;
        if (r5 != null) goto L14;
        Intrinsics.x("imageEditPresenter");
    L15:
        Integer r3 = r2.Ze().f();
        if (r3 == null) goto L18;
        int r6 = r3.intValue();
    L19:
        m.l(com.yy.appbase.extensions.b.a(this), "saveSuccess " + r1 + ' ' + r6 + "  " + r4, new Object[0]);
        com.yy.hiyo.record.imageedit.model.b.C2270b r7 = new com.yy.hiyo.record.imageedit.model.b.C2270b();
        r7.b = r8.getAbsolutePath();
        r7.c = r1.x;
        r7.d = r1.y;
        r7.d(r6);
        r7.f(r4);
        com.yy.appbase.common.e<com.yy.hiyo.record.imageedit.model.a> r9 = this.f;
        Intrinsics.e(r9);
        r9.onResult(new com.yy.hiyo.record.imageedit.model.a(this.h, r7));
        this.mCallBacks.onWindowExitEvent(false);
        return;
    L18:
        r6 = 0;
        goto L19
    L14:
        r2 = r5;
        goto L15
    L22:
        return;
    }

    public final void ad() {
        com.yy.appbase.common.e<com.yy.hiyo.record.imageedit.model.a> r0 = this.f;
        if (r0 == null) goto L6;
        r0.onResult(new com.yy.hiyo.record.imageedit.model.a(this.h, null));
        return;
    }

    @Nullable
    public final com.yy.base.image.compress.a getBaseImageInfo() {
        return this.h;
    }

    @NotNull
    public final g0 getCallBacks() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.c;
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

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        ScaleCropImageView r0 = this.i.f;
        if (r0 == null) goto L6;
        r0.setOnBitmapSaveCompleteListener(null);
        return;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setBaseImageInfo(@Nullable com.yy.base.image.compress.a r1) {
        this.h = r1;
    }

    public final void setDataPath(@NotNull Map<?, ?> r6) {
        Intrinsics.checkNotNullParameter(r6, "bundle");
        Object r0 = r6.get("SOURCE");
        ImgScaleCropPresenter r2 = null;
        if ((r0 instanceof com.yy.base.image.compress.a) == false) goto L5;
        com.yy.base.image.compress.a r1 = (com.yy.base.image.compress.a) r0;
    L6:
        Object r3 = r6.get("CALLBACK");
        if ((r3 instanceof com.yy.appbase.common.e) == false) goto L9;
        com.yy.appbase.common.e<com.yy.hiyo.record.imageedit.model.a> r4 = (com.yy.appbase.common.e) r3;
    L10:
        this.h = r1;
        this.f = r4;
        Object r5 = r6.get("CLIPINFO");
        if ((r5 instanceof com.yy.hiyo.record.imageedit.model.b.C2270b) == false) goto L13;
        com.yy.hiyo.record.imageedit.model.b.C2270b r7 = (com.yy.hiyo.record.imageedit.model.b.C2270b) r5;
    L14:
        this.g = r7;
        Object r8 = r6.get("MAXRATIO");
        if ((r8 instanceof Double) == false) goto L17;
        Double r9 = (Double) r8;
    L18:
        if (r9 == null) goto L20;
        double r10 = r9.doubleValue();
    L21:
        ImgScaleCropPresenter r11 = this.d;
        if (r11 != null) goto L24;
        Intrinsics.x("imageEditPresenter");
    L25:
        Intrinsics.e(r1);
        r2.df(r1, this.g, (float) r10);
        return;
    L24:
        r2 = r11;
        goto L25
    L20:
        r10 = 1.25d;
        goto L21
    L17:
        r9 = null;
        goto L18
    L13:
        r7 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r1 = null;
        goto L6
    }
}
