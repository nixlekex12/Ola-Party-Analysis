package com.yy.hiyo.camera.album;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.camera.AssistActivityController;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.dialog.PropertiesDialog;
import com.yy.hiyo.camera.album.dialog.RenameItemDialog;
import com.yy.hiyo.camera.album.dialog.SaveAsDialog;
import com.yy.hiyo.camera.album.dialog.SlideshowDialog;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.e0;
import com.yy.hiyo.camera.album.fragments.PhotoFragment;
import com.yy.hiyo.camera.album.views.MyViewPager;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import com.yy.weight.YYPlaceHolderView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ViewPagerActivity extends SimpleActivity implements ViewPager.OnPageChangeListener, com.yy.hiyo.camera.album.fragments.n.a {
    private int A;

    @NotNull
    private Handler B;
    private int C;
    private boolean D;

    @NotNull
    private List<Medium> E;
    private boolean F;
    private boolean G;

    @NotNull
    private ArrayList<Medium> H;

    @NotNull
    private ArrayList<String> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private ArrayList<String> f917J;
    private YYPlaceHolderView K;
    private final int s;
    private com.yy.hiyo.camera.databinding.b t;

    @NotNull
    private String u;

    @NotNull
    private String v;
    private boolean w;
    private int x;
    private boolean y;
    private boolean z;

    public static final class a implements Animator.AnimatorListener {
        final /* synthetic */ ViewPagerActivity a;
        final /* synthetic */ int b;
        final /* synthetic */ boolean c;

        a(ViewPagerActivity r1, int r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            com.yy.hiyo.camera.databinding.b r3 = ViewPagerActivity.h0(this.a);
            if (r3 != null) goto L5;
            Intrinsics.x("binding");
            r3 = null;
        L5:
            r3.f.endFakeDrag();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            com.yy.hiyo.camera.databinding.b r4 = ViewPagerActivity.h0(this.a);
            com.yy.hiyo.camera.databinding.b r0 = null;
            if (r4 != null) goto L6;
            Intrinsics.x("binding");
            r4 = null;
        L6:
            if (r4.f.isFakeDragging() == false) goto L23;
            com.yy.hiyo.camera.databinding.b r5 = ViewPagerActivity.h0(this.a);     // Catch: Exception -> L12
            if (r5 != null) goto L10;
            Intrinsics.x("binding");     // Catch: Exception -> L12
            r5 = null;
        L10:
            r5.f.endFakeDrag();     // Catch: Exception -> L12
        L13:
            com.yy.hiyo.camera.databinding.b r6 = ViewPagerActivity.h0(this.a);
            if (r6 != null) goto L16;
            Intrinsics.x("binding");
        L18:
            if (r0.f.getCurrentItem() != this.b) goto L24;
            ViewPagerActivity.B0(this.a, this.c);
            return;
        L24:
            return;
        L16:
            r0 = r6;
        L12:
            ViewPagerActivity.D0(this.a);
            goto L13
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        private int a;
        final /* synthetic */ ViewPagerActivity b;
        final /* synthetic */ boolean c;

        b(ViewPagerActivity r1, boolean r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NotNull ValueAnimator r6) {
            Intrinsics.checkNotNullParameter(r6, "animation");
            com.yy.hiyo.camera.databinding.b r0 = ViewPagerActivity.h0(this.b);
            com.yy.hiyo.camera.databinding.b r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("binding");
            r0 = null;
        L5:
            MyViewPager r2 = r0.f;
            boolean r3 = true;
            if (r2 != null) goto L8;
        L10:
            r3 = false;
        L11:
            if (r3 == false) goto L27;
            Object r7 = r6.getAnimatedValue();
            Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Int");
            int r8 = ((Integer) r7).intValue();
            int r4 = r8 - this.a;
            this.a = r8;
            com.yy.hiyo.camera.databinding.b r9 = ViewPagerActivity.h0(this.b);     // Catch: Exception -> L23
            if (r9 != null) goto L16;
            Intrinsics.x("binding");     // Catch: Exception -> L23
        L17:
            MyViewPager r10 = r1.f;     // Catch: Exception -> L23
            float r5 = r4;
            if (this.c == false) goto L20;
            float r11 = -1.0f;
        L21:
            r10.fakeDragBy(r5 * r11);     // Catch: Exception -> L23
            return;
        L20:
            r11 = 1.0f;
            goto L21
        L16:
            r1 = r9;
        L23:
            ViewPagerActivity.D0(this.b);
            return;
        L27:
            return;
        L8:
            if (r2.isFakeDragging() != true) goto L10;
            goto L10
        }
    }

    public static final class c implements com.yy.appbase.growth.m {
        final /* synthetic */ ViewPagerActivity a;

        c(ViewPagerActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(@Nullable Object r4) {
            if ((r4 instanceof Boolean) == false) goto L17;
            com.yy.hiyo.camera.databinding.b r0 = null;
            if (((Boolean) r4).booleanValue() == true) goto L11;
            com.yy.hiyo.camera.databinding.b r5 = ViewPagerActivity.h0(this.a);
            if (r5 != null) goto L9;
            Intrinsics.x("binding");
        L10:
            YYConstraintLayout r6 = r0.b.r;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.bottomActions.clBottomTool");
            com.yy.weight.extensions.k.Y(r6);
            return;
        L9:
            r0 = r5;
            goto L10
        L11:
            com.yy.hiyo.camera.databinding.b r7 = ViewPagerActivity.h0(this.a);
            if (r7 != null) goto L14;
            Intrinsics.x("binding");
        L15:
            YYConstraintLayout r8 = r0.b.r;
            Intrinsics.checkNotNullExpressionValue(r8, "binding.bottomActions.clBottomTool");
            com.yy.weight.extensions.k.E(r8);
            return;
        L14:
            r0 = r7;
            goto L15
        }
    }

    public static final class d implements com.bumptech.glide.request.h<Bitmap> {
        final /* synthetic */ ViewPagerActivity a;
        final /* synthetic */ androidx.print.c b;
        final /* synthetic */ String c;

        d(ViewPagerActivity r1, androidx.print.c r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public boolean a(@Nullable Bitmap r1, @Nullable Object r2, @Nullable com.bumptech.glide.request.target.k<Bitmap> r3, @Nullable DataSource r4, boolean r5, @Nullable com.bumptech.glide.load.engine.s r6) {
            if (r1 == null) goto L6;
            this.b.e(c0.o(this.c), r1);
            return false;
        L6:
            return false;
        }

        @Override // com.bumptech.glide.request.h
        public /* bridge */ /* synthetic */ boolean c(Bitmap r1, Object r2, com.bumptech.glide.request.target.k<Bitmap> r3, DataSource r4, boolean r5, com.bumptech.glide.load.engine.s r6) {
            return a(r1, r2, r3, r4, r5, r6);
        }

        @Override // com.bumptech.glide.request.h
        public boolean f(@Nullable GlideException r2, @Nullable Object r3, @Nullable com.bumptech.glide.request.target.k<Bitmap> r4, boolean r5) {
            ViewPagerActivity r6 = this.a;
            if (r2 == null) goto L5;
            String r7 = r2.getLocalizedMessage();
        L6:
            if (r7 != null) goto L8;
            r7 = "";
        L8:
            ContextKt.f0(r6, r7, 0, 2, null);
            return false;
        L5:
            r7 = null;
            goto L6
        }

        @Override // com.bumptech.glide.request.h
        public /* synthetic */ boolean j(Bitmap r1, Object r2, com.bumptech.glide.request.target.k<Bitmap> r3, DataSource r4, boolean r5) {
            return com.bumptech.glide.request.g.a(this, r1, r2, r3, r4, r5);
        }
    }

    public ViewPagerActivity() {
        this.s = 1;
        this.u = "";
        this.v = "";
        this.x = -1;
        this.B = new Handler();
        this.C = 5;
        this.E = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.f917J = new ArrayList();
    }

    public static final /* synthetic */ void A0(ViewPagerActivity r0, boolean r1) {
        r0.D = r1;
    }

    private final boolean A1() {
        File r0 = new File(this.u);
        if (r0.isHidden() == false) goto L5;
        return true;
    L5:
        File r1 = r0.getParentFile();
        if (r1 != null) goto L9;
        return false;
    L9:
        if (r1.isHidden() == true) goto L30;
        String[] r3 = r1.list();
        if (r3 == null) goto L21;
        int r4 = r3.length;
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L18;
        String r6 = r3[r5];
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        if (kotlin.text.h.P(r6, ".nomedia", false, 2, null) == true) goto L16;
        r5 = r5 + 1;
        goto L13
    L16:
        boolean r7 = true;
    L19:
        if (r7 != true) goto L21;
        boolean r8 = true;
    L22:
        if (r8 == true) goto L30;
        if (Intrinsics.c(r1.getAbsolutePath(), "/") == true) goto L26;
        r1 = r1.getParentFile();
        if (r1 != null) goto L9;
        return false;
    L26:
        return false;
    L18:
        r7 = false;
    L21:
        r8 = false;
    L30:
        return true;
    }

    public static final /* synthetic */ void B0(ViewPagerActivity r0, boolean r1) {
        r0.O1(r1);
    }

    private final void B1() {
        N0(false);
    }

    public static final /* synthetic */ void C0(ViewPagerActivity r0) {
        r0.P1();
    }

    private final void C1() {
        K1(W0());
    }

    public static final /* synthetic */ void D0(ViewPagerActivity r0) {
        r0.Q1();
    }

    private final void D1() {
        if ((ContextKt.m(this).a0(this.v) & 16384) != 0) goto L6;
        Context r2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r2, "applicationContext");
        new com.yy.hiyo.camera.album.asynctasks.c(r2, this.v, false, false, this.y, new ViewPagerActivity$refreshViewPager$1(this)).execute(new Void[0]);
        return;
    }

    private final void E1() {
        final String r0 = W0();
        new RenameItemDialog(this, r0, new ViewPagerActivity$renameFile$1(this, r0));
    }

    public static final /* synthetic */ void F0(ViewPagerActivity r0) {
        r0.V1();
    }

    private final void F1(int r2) {
        PhotoFragment r0 = X0();
        if (r0 == null) goto L5;
        r0.j0(r2);
    L5:
        supportInvalidateOptionsMenu();
    }

    public static final /* synthetic */ void G0(ViewPagerActivity r0, Medium r1) {
        r0.X1(r1);
    }

    private final void G1(final int r3) {
        String r0 = W0();
        if (Context_storageKt.s(this, r0) == false) goto L5;
        p(r0, new ViewPagerActivity$rotateImage$1(this, r3));
        return;
    L5:
        F1(r3);
    }

    private final void H0(boolean r7) {
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        com.yy.hiyo.camera.databinding.b r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        int r2 = r0.f.getCurrentItem();
        int[] r3 = new int[2];
        r3[0] = 0;
        com.yy.hiyo.camera.databinding.b r4 = this.t;
        if (r4 != null) goto L8;
        Intrinsics.x("binding");
        r4 = null;
    L8:
        r3[1] = r4.f.getWidth();
        ValueAnimator r5 = com.yy.base.ani.h.ofInt(r3);
        r5.addListener(new a(this, r2, r7));
        if (ContextKt.m(this).t0() != 1) goto L11;
        r5.setInterpolator(new DecelerateInterpolator());
        long r6 = 500;
    L12:
        r5.setDuration(r6);
        r5.addUpdateListener(new b(this, r7));
        com.yy.hiyo.camera.databinding.b r8 = this.t;
        if (r8 != null) goto L15;
        Intrinsics.x("binding");
        r8 = null;
    L15:
        com.yy.base.ani.a.c(r5, r8.f, "ViewPagerActivity");
        com.yy.hiyo.camera.databinding.b r9 = this.t;
        if (r9 != null) goto L18;
        Intrinsics.x("binding");
    L19:
        r1.f.beginFakeDrag();
        r5.start();
        return;
    L18:
        r1 = r9;
        goto L19
    L11:
        r6 = 1500;
        goto L12
    }

    private final void H1() {
        final String r0 = W0();
        new SaveAsDialog(this, r0, false, new ViewPagerActivity$saveImageAs$1(this, r0));
    }

    private final void I0() {
        String r0 = '\"' + c0.o(W0()) + '\"';
        if (ContextKt.m(this).C0() == false) goto L7;
        Medium r1 = V0();
        Intrinsics.e(r1);
        if (r1.getIsInRecycleBin() == true) goto L7;
        int r2 = R.string.move_to_recycle_bin_confirmation;
    L8:
        d0 r3 = d0.a;
        String r4 = getResources().getString(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "resources.getString(baseString)");
        String r5 = String.format(r4, Arrays.copyOf(new Object[]{r0}, 1));
        Intrinsics.checkNotNullExpressionValue(r5, "format(format, *args)");
        new com.yy.hiyo.camera.album.dialog.e(this, r5, new ViewPagerActivity$askConfirmDelete$1(this));
        return;
    L7:
        r2 = R.string.deletion_confirmation;
        goto L8
    }

    private final void I1() {
        com.yy.hiyo.camera.album.fragments.m r1 = null;
        this.B.removeCallbacksAndMessages(null);
        if (this.z == false) goto L15;
        Medium r0 = V0();
        Intrinsics.e(r0);
        if (r0.isImage() == true) goto L13;
        Medium r2 = V0();
        Intrinsics.e(r2);
        if (r2.isGIF() == true) goto L13;
        com.yy.hiyo.camera.album.fragments.n r3 = T0();
        if ((r3 instanceof com.yy.hiyo.camera.album.fragments.m) == false) goto L12;
        r1 = (com.yy.hiyo.camera.album.fragments.m) r3;
    L12:
        Intrinsics.e(r1);
        r1.l();
        return;
    L13:
        this.B.postDelayed(new s(this), ((long) this.C) * 1000);
        return;
    }

    private final void J0() {
        if (V0() != null) goto L6;
        return;
    L6:
        if (ContextKt.m(this).y() == false) goto L9;
    L7:
        P0();
        return;
    L9:
        if (ContextKt.m(this).A0() == true) goto L7;
        if (ContextKt.m(this).t() == true) goto L7;
        I0();
    }

    private static final void J1(ViewPagerActivity r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.z == true) goto L5;
        return;
    L5:
        if (r1.isDestroyed() == true) goto L9;
        r1.R1();
        return;
    }

    private final void K0() {
        if (this.G == false) goto L5;
        return;
    L5:
        if (ContextKt.m(this).k0() == 2) goto L29;
        return;
    L29:
        int r2 = new ExifInterface(W0()).getAttributeInt("Orientation", -1);     // Catch: Exception -> L13
        if (r2 != 6) goto L11;
    L12:
        boolean r3 = true;
    L15:
        Context r4 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r4, "applicationContext");
        Point r5 = ContextKt.M(r4, W0());
        if (r5 != null) goto L18;
        return;
    L18:
        if (r3 == false) goto L20;
        int r6 = r5.y;
    L21:
        if (r3 == false) goto L23;
        int r7 = r5.x;
    L24:
        if (r6 <= r7) goto L26;
        setRequestedOrientation(0);
        return;
    L26:
        if (r6 >= r7) goto L34;
        setRequestedOrientation(1);
        return;
    L34:
        return;
    L23:
        r7 = r5.y;
        goto L24
    L20:
        r6 = r5.x;
        goto L21
    L11:
        if (r2 == 8) goto L12;
    L14:
        r3 = false;
        goto L15
    }

    private final void K1(String r7) {
        androidx.print.c r0 = new androidx.print.c(this);
        r0.h(1);
        r0.g(1);
        Point r2 = c0.q(r7);     // Catch: Exception -> L14
        if (r2 != null) goto L7;
        ContextKt.i0(this, R.string.unknown_error_occurred, 0, 2, null);     // Catch: Exception -> L14
        return;
    L7:
        int r3 = r2.x;     // Catch: Exception -> L14
        int r4 = r2.y;     // Catch: Exception -> L14
        if (r3 < 4096) goto L10;
        r4 = (int) (r4 / (r3 / 4096.0f));     // Catch: Exception -> L14
        r3 = 4096;
    L12:
        com.bumptech.glide.request.i r1 = new com.bumptech.glide.request.i().k0(true).h(com.bumptech.glide.load.engine.h.b);     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r1, "RequestOptions()\n       …y(DiskCacheStrategy.NONE)");     // Catch: Exception -> L14
        com.bumptech.glide.c.z(this).f().J0(r7).s0(r1).F0(new d(this, r0, r7)).Q0(r3, r4);     // Catch: Exception -> L14
        return;
    L10:
        if (r4 < 4096) goto L12;
        r3 = (int) (r3 / (r4 / 4096.0f));     // Catch: Exception -> L14
        r4 = 4096;
        goto L12
    }

    private final void L0() {
        if (getIntent().getBooleanExtra("slideshow_start_on_enter", false) == false) goto L6;
        w1();
        return;
    }

    private final void L1() {
        if (this.G == false) goto L5;
        return;
    L5:
        if (ContextKt.m(this).k0() != 1) goto L9;
        int r0 = 4;
    L7:
        setRequestedOrientation(r0);
        return;
    L9:
        if (ContextKt.m(this).k0() != 0) goto L13;
        r0 = -1;
        goto L7
    }

    public static /* synthetic */ void M(ViewPagerActivity r0, View r1) {
        i1(r0, r1);
    }

    private final void M0() {
        if (this.w == false) goto L5;
        ActivityKt.F(this, true);
        return;
    L5:
        Q1();
        ActivityKt.e0(this, true);
    }

    private final void M1() {
        Intent r0 = getApplicationContext().getPackageManager().getLaunchIntentForPackage("com.live.party");
        if (r0 == null) goto L13;
        r0.setAction("android.intent.action.SEND");
        r0.setData(Uri.parse(W0()));
        Medium r1 = V0();
        boolean r2 = false;
        if (r1 != null) goto L7;
    L9:
        if (r2 == false) goto L11;
        r0.putExtra("send_from_viewer", true);
    L11:
        r0.removeCategory("android.intent.category.LAUNCHER");
        r0.addCategory("android.intent.category.DEFAULT");
        startActivity(r0);
        return;
    L7:
        if (r1.isImage() != true) goto L9;
        r2 = true;
        goto L9
    }

    public static /* synthetic */ void N(ViewPagerActivity r0, View r1) {
        j1(r0, r1);
    }

    private final void N0(final boolean r18) {
        final String r13 = W0();
        if (r18 == false) goto L5;
    L8:
        final ArrayList r2 = kotlin.collections.r.g(new com.yy.hiyo.camera.album.models.b[]{new com.yy.hiyo.camera.album.models.b(r13, c0.o(r13), false, 0, 0, 0, 60, null)});
        ActivityKt.g0(this, r2, r18, new ViewPagerActivity$copyMoveTo$1(this, r13, r18, r2));
        return;
    L5:
        if (kotlin.text.h.P(r13, ContextKt.L(this), false, 2, null) == false) goto L8;
        ContextKt.g0(this, R.string.moving_recycle_bin_items_disabled, 1);
    }

    private final void N1() {
        if (V0() == null) goto L6;
        new PropertiesDialog(this, W0(), false);
        return;
    }

    public static /* synthetic */ void O(ViewPagerActivity r0, View r1) {
        o1(r0, r1);
    }

    @SuppressLint({"NewApi"})
    private final void O0() {
        final ShortcutManager r6 = (ShortcutManager) getSystemService(ShortcutManager.class);
        if (androidx.core.content.pm.u.a(r6) == false) goto L9;
        final Medium r4 = V0();
        if (r4 != null) goto L7;
        return;
    L7:
        final String r0 = r4.getPath();
        final Drawable r7 = getResources().getDrawable(R.drawable.shortcut_image).mutate();
        Intrinsics.checkNotNullExpressionValue(r7, "resources.getDrawable(R.….shortcut_image).mutate()");
        ActivityKt.B(this, r0, r7, new ViewPagerActivity$createShortcut$1(this, r0, r4, r7, r6));
        return;
    }

    private final void O1(boolean r5) {
        com.yy.hiyo.camera.databinding.b r1 = null;
        if (ContextKt.m(this).h0() == true) goto L5;
        Q1();
        ContextKt.i0(this, R.string.slideshow_ended, 0, 2, null);
        return;
    L5:
        if (r5 == false) goto L11;
        com.yy.hiyo.camera.databinding.b r6 = this.t;
        if (r6 != null) goto L9;
        Intrinsics.x("binding");
    L10:
        r1.f.setCurrentItem(0, false);
        return;
    L9:
        r1 = r6;
        goto L10
    L11:
        com.yy.hiyo.camera.databinding.b r7 = this.t;
        if (r7 != null) goto L14;
        Intrinsics.x("binding");
        r7 = null;
    L14:
        MyViewPager r8 = r7.f;
        com.yy.hiyo.camera.databinding.b r3 = this.t;
        if (r3 != null) goto L17;
        Intrinsics.x("binding");
    L18:
        PagerAdapter r0 = r1.f.getAdapter();
        Intrinsics.e(r0);
        r8.setCurrentItem(r0.getCount() - 1, false);
        return;
    L17:
        r1 = r3;
        goto L18
    }

    public static /* synthetic */ void P(ViewPagerActivity r0, ArrayList r1) {
        d1(r0, r1);
    }

    private final void P0() {
        Medium r0 = (Medium) kotlin.collections.r.k0(U0(), this.x);
        if (r0 == null) goto L30;
        String r1 = r0.getPath();
        if (r1 != null) goto L8;
        return;
    L8:
        if (new File(r1).isDirectory() == false) goto L10;
        return;
    L10:
        if (c0.B(r1) == false) goto L34;
        final com.yy.hiyo.camera.album.models.b r12 = new com.yy.hiyo.camera.album.models.b(r1, c0.o(r1), false, 0, 0, 0, 60, null);
        if (ContextKt.m(this).C0() == false) goto L23;
        Medium r2 = V0();
        Intrinsics.e(r2);
        if (r2.getIsInRecycleBin() == true) goto L23;
        this.f917J.add(r12.q());
        ArrayList<Medium> r3 = this.H;
        final ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L18:
        if (r5.hasNext() == false) goto L22;
        Object r6 = r5.next();
        if ((true ^ this.f917J.contains(((Medium) r6).getPath())) == false) goto L18;
        r4.add(r6);
        goto L18
    L22:
        runOnUiThread(new r(this, r4));
        ActivityKt.K(this, kotlin.collections.r.g(new String[]{r1}), null, new ViewPagerActivity$deleteConfirmed$2(this, r12), 2, null);
        return;
    L23:
        c1(r12);
        return;
    L34:
        return;
    }

    private final void P1() {
        if (Y0() == false) goto L9;
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        if (r0 != null) goto L7;
        Intrinsics.x("binding");
        r0 = null;
    L7:
        MyViewPager r1 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.viewPager");
        e0.g(r1, new ViewPagerActivity$startSlideshow$1(this));
        return;
    }

    public static /* synthetic */ void Q(ViewPagerActivity r0, View r1) {
        p1(r0, r1);
    }

    private static final void Q0(ViewPagerActivity r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$media");
        r1.b1(r2);
    }

    private final void Q1() {
        if (this.z == false) goto L9;
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        if (r0 != null) goto L7;
        Intrinsics.x("binding");
        r0 = null;
    L7:
        r0.f.setPageTransformer(false, new com.yy.hiyo.camera.album.helpers.e());
        this.z = false;
        ActivityKt.e0(this, true);
        this.B.removeCallbacksAndMessages(null);
        getWindow().clearFlags(TJ.FLAG_FORCESSE3);
        return;
    }

    public static /* synthetic */ void R(ViewPagerActivity r0) {
        W1(r0);
    }

    private final void R0() {
        String r1 = this.v;
        com.yy.hiyo.camera.album.models.b r11 = new com.yy.hiyo.camera.album.models.b(r1, c0.o(r1), new File(this.v).isDirectory(), 0, 0, 0, 56, null);
        if (ContextKt.m(this).T() == true) goto L5;
        return;
    L5:
        if (com.yy.hiyo.camera.album.extensions.x.a(r11) == false) goto L7;
        return;
    L7:
        if (r11.w() == true) goto L9;
        return;
    L9:
        if (r11.r(true) != 0) goto L15;
        ActivityKt.i0(this, r11, true, true, null, 8, null);
        Context_storageKt.z(this, this.v, null, 2, null);
        return;
    }

    private final void R1() {
        if (ContextKt.m(this).t0() != 0) goto L5;
        a1(!this.D);
        return;
    L5:
        H0(!this.D);
    }

    public static /* synthetic */ void S(ViewPagerActivity r0, int r1) {
        y1(r0, r1);
    }

    private final int S0() {
        if (this.G == true) goto L5;
        return R.drawable.ic_orientation_auto_vector;
    L5:
        if (getRequestedOrientation() != 1) goto L7;
        return R.drawable.ic_orientation_portrait_vector;
    L7:
        return R.drawable.ic_orientation_landscape_vector;
    }

    private final void S1() {
        final Medium r0 = V0();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setFavorite(!r0.isFavorite());
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ViewPagerActivity$toggleFavorite$1(this, r0));
    }

    public static /* synthetic */ void T(ViewPagerActivity r0, Medium r1, View r2) {
        k1(r0, r1, r2);
    }

    private final com.yy.hiyo.camera.album.fragments.n T0() {
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        com.yy.hiyo.camera.databinding.b r2 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        PagerAdapter r1 = r0.f.getAdapter();
        if ((r1 instanceof com.yy.hiyo.camera.album.adapters.a) == false) goto L8;
        com.yy.hiyo.camera.album.adapters.a r3 = (com.yy.hiyo.camera.album.adapters.a) r1;
    L9:
        if (r3 == null) goto L16;
        com.yy.hiyo.camera.databinding.b r4 = this.t;
        if (r4 != null) goto L13;
        Intrinsics.x("binding");
    L15:
        return r3.c(r2.f.getCurrentItem());
    L13:
        r2 = r4;
        goto L15
    L16:
        return null;
    L8:
        r3 = null;
        goto L9
    }

    private final void T1(boolean r3, final Function0<Unit> r4) {
        ActivityKt.f0(this, W0(), r3, new ViewPagerActivity$toggleFileVisibility$1(this, r4));
    }

    public static /* synthetic */ void U(ViewPagerActivity r0, ArrayList r1) {
        Q0(r0, r1);
    }

    private final List<Medium> U0() {
        if (this.F == false) goto L6;
        return this.E;
    L6:
        return this.H;
    }

    private final void U1(int r2) {
        setRequestedOrientation(r2);
        if (r2 == (-1)) goto L5;
        boolean r3 = true;
    L6:
        this.G = r3;
        invalidateOptionsMenu();
        return;
    L5:
        r3 = false;
        goto L6
    }

    public static /* synthetic */ void V(ViewPagerActivity r0, View r1) {
        g1(r0, r1);
    }

    private final Medium V0() {
        if (U0().isEmpty() == false) goto L5;
    L8:
        return null;
    L5:
        if (this.x == (-1)) goto L8;
        return U0().get(Math.min(this.x, U0().size() - 1));
    }

    private final void V1() {
        runOnUiThread(new h(this));
    }

    public static /* synthetic */ void W(ViewPagerActivity r0, View r1) {
        l1(r0, r1);
    }

    private final String W0() {
        Medium r0 = V0();
        if (r0 == null) goto L6;
        String r1 = r0.getPath();
        if (r1 == null) goto L6;
        return r1;
    L6:
        return "";
    }

    private static final void W1(ViewPagerActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.x >= r2.U0().size()) goto L9;
        ActionBar r0 = r2.getSupportActionBar();
        if (r0 == null) goto L10;
        r0.w(c0.o(r2.U0().get(r2.x).getPath()));
        return;
    L10:
        return;
    }

    public static /* synthetic */ void X(ViewPagerActivity r0, View r1) {
        h1(r0, r1);
    }

    private final PhotoFragment X0() {
        com.yy.hiyo.camera.album.fragments.n r0 = T0();
        if ((r0 instanceof PhotoFragment) == true) goto L7;
        return null;
    L7:
        return (PhotoFragment) r0;
    }

    private final void X1(Medium r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        com.yy.hiyo.camera.databinding.b r1 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("binding");
        r0 = null;
    L7:
        r0.b.h.setVisibility(8);
        if (r6.isHidden() == false) goto L10;
        int r7 = R.drawable.ic_unhide_vector;
    L11:
        com.yy.hiyo.camera.databinding.b r2 = this.t;
        if (r2 != null) goto L14;
        Intrinsics.x("binding");
        r2 = null;
    L14:
        r2.b.q.setImageResource(r7);
        com.yy.hiyo.camera.databinding.b r8 = this.t;
        if (r8 != null) goto L17;
        Intrinsics.x("binding");
        r8 = null;
    L17:
        YYImageView r9 = r8.b.l;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.bottomActions.bottomRotate");
        boolean r3 = true;
        if ((ContextKt.m(this).D0() & 16) == 0) goto L27;
        Medium r4 = V0();
        if (r4 != null) goto L22;
    L24:
        boolean r5 = false;
    L25:
        if (r5 == false) goto L27;
    L28:
        e0.d(r9, r3);
        com.yy.hiyo.camera.databinding.b r10 = this.t;
        if (r10 != null) goto L31;
        Intrinsics.x("binding");
    L32:
        r1.b.b.setImageResource(S0());
        return;
    L31:
        r1 = r10;
        goto L32
    L22:
        if (r4.isImage() != true) goto L24;
        r5 = true;
    L27:
        r3 = false;
        goto L28
    L10:
        r7 = R.drawable.ic_hide;
        goto L11
    }

    public static /* synthetic */ void Y(ViewPagerActivity r0, View r1) {
        r1(r0, r1);
    }

    private final boolean Y0() {
        ArrayList<Medium> r0 = this.H;
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L3:
        boolean r3 = true;
        if (r2.hasNext() == false) goto L19;
        Object r4 = r2.next();
        Medium r5 = (Medium) r4;
        if (r5.isImage() == false) goto L8;
    L17:
        if (r3 == false) goto L3;
        r1.add(r4);
        goto L3
    L8:
        if (ContextKt.m(this).v0() == false) goto L12;
        if (r5.isVideo() == true) goto L17;
    L12:
        if (ContextKt.m(this).u0() == true) goto L14;
    L16:
        r3 = false;
        goto L17
    L14:
        if (r5.isGIF() == false) goto L16;
    L19:
        this.E = kotlin.collections.r.X0(r1);
        if (ContextKt.m(this).y0() == false) goto L22;
        Collections.shuffle(this.E);
        this.x = 0;
    L24:
        if (this.E.isEmpty() == false) goto L26;
        ContextKt.i0(this, R.string.no_media_for_slideshow, 0, 2, null);
        return false;
    L26:
        Y1(this.E);
        this.F = true;
        return true;
    L22:
        this.u = W0();
        this.x = Z0(this.E);
        goto L24
    }

    private final void Y1(List<Medium> r4) {
        FragmentManager r1 = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(r1, "supportFragmentManager");
        com.yy.hiyo.camera.album.adapters.a r0 = new com.yy.hiyo.camera.album.adapters.a(this, r1, r4);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (this.x >= 5) goto L7;
        boolean r5 = true;
    L8:
        r0.d(r5);
        com.yy.hiyo.camera.databinding.b r6 = this.t;
        if (r6 != null) goto L11;
        Intrinsics.x("binding");
        r6 = null;
    L11:
        MyViewPager r7 = r6.f;
        r7.setAdapter(r0);
        r0.d(true);
        r7.setCurrentItem(this.x);
        r7.removeOnPageChangeListener(this);
        r7.addOnPageChangeListener(this);
        return;
    L7:
        r5 = false;
        goto L8
    }

    public static /* synthetic */ void Z(ViewPagerActivity r0, View r1) {
        m1(r0, r1);
    }

    private final int Z0(List<Medium> r5) {
        int r0 = 0;
        this.x = 0;
        Iterator<Medium> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        int r1 = r0 + 1;
        if (Intrinsics.c(r6.next().getPath(), this.u) == true) goto L7;
        r0 = r1;
        goto L4
    L7:
        return r0;
    L10:
        return this.x;
    }

    public static /* synthetic */ void a0(ViewPagerActivity r0, View r1) {
        f1(r0, r1);
    }

    private final void a1(boolean r5) {
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        com.yy.hiyo.camera.databinding.b r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        int r2 = r0.f.getCurrentItem();
        if (r5 == false) goto L8;
        int r3 = r2 + 1;
    L10:
        if (r3 == (-1)) goto L22;
        com.yy.hiyo.camera.databinding.b r4 = this.t;
        if (r4 != null) goto L14;
        Intrinsics.x("binding");
        r4 = null;
    L14:
        PagerAdapter r6 = r4.f.getAdapter();
        Intrinsics.e(r6);
        if (r3 > (r6.getCount() - 1)) goto L22;
        com.yy.hiyo.camera.databinding.b r7 = this.t;
        if (r7 != null) goto L20;
        Intrinsics.x("binding");
    L21:
        r1.f.setCurrentItem(r3, false);
        return;
    L20:
        r1 = r7;
    L22:
        O1(r5);
        return;
    L8:
        r3 = r2 - 1;
        goto L10
    }

    public static /* synthetic */ void b0(ViewPagerActivity r0, View r1) {
        q1(r0, r1);
    }

    private final void b1(ArrayList<com.yy.hiyo.camera.base.ablum.models.b> r3) {
        List r4 = kotlin.sequences.k.D(kotlin.sequences.k.x(kotlin.sequences.k.o(kotlin.collections.r.W(r3), new ViewPagerActivity$gotMedia$media$1(this)), ViewPagerActivity$gotMedia$media$2.INSTANCE));
        Intrinsics.f(r4, "null cannot be cast to non-null type java.util.ArrayList<com.yy.hiyo.camera.base.ablum.models.Medium>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yy.hiyo.camera.base.ablum.models.Medium> }");
        ArrayList<Medium> r5 = (ArrayList) r4;
        if (z1(r5) == false) goto L5;
        return;
    L5:
        if (r5.hashCode() == this.A) goto L14;
        this.A = r5.hashCode();
        this.H = r5;
        int r0 = this.x;
        if (r0 != (-1)) goto L10;
        int r6 = Z0(r5);
    L11:
        this.x = r6;
        V1();
        Y1(kotlin.collections.r.X0(this.H));
        invalidateOptionsMenu();
        K0();
        s1();
        return;
    L10:
        r6 = Math.min(r0, r5.size() - 1);
        goto L11
    }

    public static /* synthetic */ void c0(Medium r0, ViewPagerActivity r1, View r2) {
        n1(r0, r1, r2);
    }

    private final void c1(final com.yy.hiyo.camera.album.models.b r7) {
        this.f917J.add(r7.q());
        ArrayList<Medium> r0 = this.H;
        final ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if ((true ^ this.f917J.contains(((Medium) r3).getPath())) == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        runOnUiThread(new p(this, r1));
        ActivityKt.h0(this, r7, false, true, new ViewPagerActivity$handleDeletion$2(this, r7));
    }

    public static /* synthetic */ void d0(ViewPagerActivity r0) {
        J1(r0);
    }

    private static final void d1(ViewPagerActivity r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$media");
        r1.b1(r2);
    }

    public static final /* synthetic */ void e0(ViewPagerActivity r0) {
        r0.L0();
    }

    private final void e1() {
        final Medium r0 = V0();
        boolean r2 = false;
        if (ContextKt.m(this).S() == false) goto L5;
        int r1 = ContextKt.m(this).D0();
    L6:
        com.yy.hiyo.camera.databinding.b r3 = this.t;
        com.yy.hiyo.camera.databinding.b r4 = null;
        if (r3 != null) goto L9;
        Intrinsics.x("binding");
        r3 = null;
    L9:
        YYImageView r5 = r3.b.h;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.bottomActions.bottomFavorite");
        if ((r1 & 1) == 0) goto L18;
        if (r0 != null) goto L13;
    L15:
        boolean r6 = false;
    L16:
        if (r6 == false) goto L18;
        boolean r7 = true;
    L19:
        e0.d(r5, r7);
        com.yy.hiyo.camera.databinding.b r8 = this.t;
        if (r8 != null) goto L22;
        Intrinsics.x("binding");
        r8 = null;
    L22:
        r8.b.h.setOnClickListener(new t(this));
        com.yy.hiyo.camera.databinding.b r9 = this.t;
        if (r9 != null) goto L25;
        Intrinsics.x("binding");
        r9 = null;
    L25:
        YYImageView r10 = r9.b.g;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.bottomActions.bottomEdit");
        e0.d(r10, false);
        com.yy.hiyo.camera.databinding.b r11 = this.t;
        if (r11 != null) goto L28;
        Intrinsics.x("binding");
        r11 = null;
    L28:
        YYImageView r12 = r11.b.n;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.bottomActions.bottomShare");
        if ((r1 & 4) == 0) goto L31;
        boolean r13 = true;
    L32:
        e0.d(r12, r13);
        com.yy.hiyo.camera.databinding.b r14 = this.t;
        if (r14 != null) goto L35;
        Intrinsics.x("binding");
        r14 = null;
    L35:
        r14.b.n.setOnClickListener(new x(this));
        com.yy.hiyo.camera.databinding.b r15 = this.t;
        if (r15 != null) goto L38;
        Intrinsics.x("binding");
        r15 = null;
    L38:
        YYImageView r16 = r15.b.d;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.bottomActions.bottomDelete");
        if ((r1 & 8) == 0) goto L41;
        boolean r17 = true;
    L42:
        e0.d(r16, r17);
        com.yy.hiyo.camera.databinding.b r18 = this.t;
        if (r18 != null) goto L45;
        Intrinsics.x("binding");
        r18 = null;
    L45:
        r18.b.d.setOnClickListener(new y(this));
        com.yy.hiyo.camera.databinding.b r19 = this.t;
        if (r19 != null) goto L48;
        Intrinsics.x("binding");
        r19 = null;
    L48:
        r19.b.l.setOnClickListener(new i(this));
        com.yy.hiyo.camera.databinding.b r20 = this.t;
        if (r20 != null) goto L51;
        Intrinsics.x("binding");
        r20 = null;
    L51:
        YYImageView r21 = r20.b.j;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.bottomActions.bottomProperties");
        if ((r1 & 32) == 0) goto L54;
        boolean r22 = true;
    L55:
        e0.d(r21, r22);
        com.yy.hiyo.camera.databinding.b r23 = this.t;
        if (r23 != null) goto L58;
        Intrinsics.x("binding");
        r23 = null;
    L58:
        r23.b.j.setOnClickListener(new j(this));
        com.yy.hiyo.camera.databinding.b r24 = this.t;
        if (r24 != null) goto L61;
        Intrinsics.x("binding");
        r24 = null;
    L61:
        YYImageView r25 = r24.b.b;
        Intrinsics.checkNotNullExpressionValue(r25, "binding.bottomActions.bottomChangeOrientation");
        if ((r1 & 64) == 0) goto L64;
        boolean r26 = true;
    L65:
        e0.d(r25, r26);
        com.yy.hiyo.camera.databinding.b r27 = this.t;
        if (r27 != null) goto L68;
        Intrinsics.x("binding");
        r27 = null;
    L68:
        r27.b.b.setOnClickListener(new k(this, r0));
        com.yy.hiyo.camera.databinding.b r28 = this.t;
        if (r28 != null) goto L71;
        Intrinsics.x("binding");
        r28 = null;
    L71:
        YYImageView r29 = r28.b.p;
        Intrinsics.checkNotNullExpressionValue(r29, "binding.bottomActions.bottomSlideshow");
        if ((r1 & TJ.FLAG_FORCESSE3) == 0) goto L74;
        boolean r30 = true;
    L75:
        e0.d(r29, r30);
        com.yy.hiyo.camera.databinding.b r31 = this.t;
        if (r31 != null) goto L78;
        Intrinsics.x("binding");
        r31 = null;
    L78:
        r31.b.p.setOnClickListener(new l(this));
        com.yy.hiyo.camera.databinding.b r32 = this.t;
        if (r32 != null) goto L81;
        Intrinsics.x("binding");
        r32 = null;
    L81:
        YYImageView r33 = r32.b.o;
        Intrinsics.checkNotNullExpressionValue(r33, "binding.bottomActions.bottomShowOnMap");
        if ((r1 & 256) == 0) goto L84;
        boolean r34 = true;
    L85:
        e0.d(r33, r34);
        com.yy.hiyo.camera.databinding.b r35 = this.t;
        if (r35 != null) goto L88;
        Intrinsics.x("binding");
        r35 = null;
    L88:
        r35.b.o.setOnClickListener(new m(this));
        com.yy.hiyo.camera.databinding.b r36 = this.t;
        if (r36 != null) goto L91;
        Intrinsics.x("binding");
        r36 = null;
    L91:
        YYImageView r37 = r36.b.q;
        Intrinsics.checkNotNullExpressionValue(r37, "binding.bottomActions.bottomToggleFileVisibility");
        if ((r1 & 512) == 0) goto L94;
        boolean r38 = true;
    L95:
        e0.d(r37, r38);
        com.yy.hiyo.camera.databinding.b r39 = this.t;
        if (r39 != null) goto L98;
        Intrinsics.x("binding");
        r39 = null;
    L98:
        r39.b.q.setOnClickListener(new n(r0, this));
        com.yy.hiyo.camera.databinding.b r40 = this.t;
        if (r40 != null) goto L101;
        Intrinsics.x("binding");
        r40 = null;
    L101:
        YYImageView r41 = r40.b.k;
        Intrinsics.checkNotNullExpressionValue(r41, "binding.bottomActions.bottomRename");
        if ((r1 & Segment.SHARE_MINIMUM) == 0) goto L110;
        if (r0 != null) goto L105;
    L107:
        boolean r42 = false;
    L108:
        if (r42 == false) goto L110;
        boolean r43 = true;
    L111:
        e0.d(r41, r43);
        com.yy.hiyo.camera.databinding.b r44 = this.t;
        if (r44 != null) goto L114;
        Intrinsics.x("binding");
        r44 = null;
    L114:
        r44.b.k.setOnClickListener(new o(this));
        com.yy.hiyo.camera.databinding.b r45 = this.t;
        if (r45 != null) goto L117;
        Intrinsics.x("binding");
        r45 = null;
    L117:
        YYImageView r46 = r45.b.m;
        Intrinsics.checkNotNullExpressionValue(r46, "binding.bottomActions.bottomSetAs");
        if ((r1 & 2048) == 0) goto L120;
        boolean r47 = true;
    L121:
        e0.d(r46, r47);
        com.yy.hiyo.camera.databinding.b r48 = this.t;
        if (r48 != null) goto L124;
        Intrinsics.x("binding");
        r48 = null;
    L124:
        r48.b.m.setOnClickListener(new u(this));
        com.yy.hiyo.camera.databinding.b r49 = this.t;
        if (r49 != null) goto L127;
        Intrinsics.x("binding");
        r49 = null;
    L127:
        YYImageView r50 = r49.b.c;
        Intrinsics.checkNotNullExpressionValue(r50, "binding.bottomActions.bottomCopy");
        if ((r1 & 4096) == 0) goto L130;
        boolean r51 = true;
    L131:
        e0.d(r50, r51);
        com.yy.hiyo.camera.databinding.b r52 = this.t;
        if (r52 != null) goto L134;
        Intrinsics.x("binding");
        r52 = null;
    L134:
        r52.b.c.setOnClickListener(new v(this));
        com.yy.hiyo.camera.databinding.b r53 = this.t;
        if (r53 != null) goto L137;
        Intrinsics.x("binding");
        r53 = null;
    L137:
        YYImageView r54 = r53.b.i;
        Intrinsics.checkNotNullExpressionValue(r54, "binding.bottomActions.bottomMove");
        if ((r1 & Segment.SIZE) == 0) goto L140;
        r2 = true;
    L140:
        e0.d(r54, r2);
        com.yy.hiyo.camera.databinding.b r55 = this.t;
        if (r55 != null) goto L143;
        Intrinsics.x("binding");
    L144:
        r4.b.i.setOnClickListener(new w(this));
        return;
    L143:
        r4 = r55;
        goto L144
    L130:
        r51 = false;
        goto L131
    L120:
        r47 = false;
        goto L121
    L105:
        if (r0.getIsInRecycleBin() == true) goto L107;
        r42 = true;
    L110:
        r43 = false;
        goto L111
    L94:
        r38 = false;
        goto L95
    L84:
        r34 = false;
        goto L85
    L74:
        r30 = false;
        goto L75
    L64:
        r26 = false;
        goto L65
    L54:
        r22 = false;
        goto L55
    L41:
        r17 = false;
        goto L42
    L31:
        r13 = false;
        goto L32
    L13:
        if (r0.getIsInRecycleBin() == true) goto L15;
        r6 = true;
    L18:
        r7 = false;
        goto L19
    L5:
        r1 = 0;
        goto L6
    }

    public static final /* synthetic */ void f0(ViewPagerActivity r0) {
        r0.P0();
    }

    private static final void f1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.S1();
    }

    public static final /* synthetic */ void g0(ViewPagerActivity r0) {
        r0.R0();
    }

    private static final void g1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ActivityKt.W(r0, r0.W0());
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.b h0(ViewPagerActivity r0) {
        return r0.t;
    }

    private static final void h1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.J0();
    }

    public static final /* synthetic */ List i0(ViewPagerActivity r0) {
        return r0.U0();
    }

    private static final void i1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.G1(90);
    }

    public static final /* synthetic */ Medium j0(ViewPagerActivity r0) {
        return r0.V0();
    }

    private static final void j1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N1();
    }

    public static final /* synthetic */ PhotoFragment k0(ViewPagerActivity r0) {
        return r0.X0();
    }

    private static final void k1(ViewPagerActivity r3, Medium r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        int r6 = r3.getRequestedOrientation();
        boolean r0 = false;
        if (r6 == 0) goto L7;
        if (r6 == 1) goto L6;
        int r7 = 1;
    L8:
        r3.setRequestedOrientation(r7);
        if (r3.getRequestedOrientation() == (-1)) goto L11;
        r0 = true;
    L11:
        r3.G = r0;
        r3.X1(r4);
        return;
    L6:
        r7 = 0;
        goto L8
    L7:
        r7 = -1;
        goto L8
    }

    public static final /* synthetic */ ArrayList l0(ViewPagerActivity r0) {
        return r0.I;
    }

    private static final void l1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.w1();
    }

    public static final /* synthetic */ ArrayList m0(ViewPagerActivity r0) {
        return r0.f917J;
    }

    private static final void m1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ActivityKt.a0(r0, r0.W0());
    }

    private static final void n1(final Medium r1, final ViewPagerActivity r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == null) goto L6;
        r2.T1(!r1.isHidden(), new ViewPagerActivity$initBottomActionButtons$9$1$1(r2, r1));
        return;
    }

    public static final /* synthetic */ ArrayList o0(ViewPagerActivity r0) {
        return r0.H;
    }

    private static final void o1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.E1();
    }

    public static final /* synthetic */ String p0(ViewPagerActivity r0) {
        return r0.u;
    }

    private static final void p1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ActivityKt.S(r0, r0.W0());
    }

    public static final /* synthetic */ int q0(ViewPagerActivity r0) {
        return r0.x;
    }

    private static final void q1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.N0(true);
    }

    public static final /* synthetic */ int r0(ViewPagerActivity r0) {
        return r0.s;
    }

    private static final void r1(ViewPagerActivity r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.B1();
    }

    public static final /* synthetic */ void s0(ViewPagerActivity r0, ArrayList r1) {
        r0.b1(r1);
    }

    private final void s1() {
        t1();
        e1();
        v1();
    }

    public static final /* synthetic */ void t0(ViewPagerActivity r0) {
        r0.x1();
    }

    private final void t1() {
        com.yy.hiyo.camera.databinding.b r1 = null;
        if (ContextKt.m(this).S() == false) goto L9;
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        if (r0 != null) goto L7;
        Intrinsics.x("binding");
    L8:
        YYConstraintLayout r2 = r1.b.r;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.bottomActions.clBottomTool");
        e0.c(r2);
        return;
    L7:
        r1 = r0;
        goto L8
    L9:
        com.yy.hiyo.camera.databinding.b r3 = this.t;
        if (r3 != null) goto L12;
        Intrinsics.x("binding");
    L13:
        YYConstraintLayout r4 = r1.b.r;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.bottomActions.clBottomTool");
        e0.a(r4);
        return;
    L12:
        r1 = r3;
        goto L13
    }

    public static final /* synthetic */ void u0(ViewPagerActivity r0) {
        r0.D1();
    }

    private final void u1() {
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ViewPagerActivity$initFavorites$1(this));
    }

    public static final /* synthetic */ void v0(ViewPagerActivity r0, int r1) {
        r0.F1(r1);
    }

    private final void v1() {
        int r0 = com.yy.appbase.growth.l.O;
        ArrayList<Medium> r1 = this.H;
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
    L13:
        c r3 = new c(this);
        AssistActivityController r4 = AssistActivityController.a;
        YYPlaceHolderView r5 = this.K;
        if (r5 != null) goto L16;
        Intrinsics.x("pvBottomOther");
        r5 = null;
    L16:
        r4.d(r0, new com.yy.appbase.growth.f(r5, r3));
        return;
    L11:
        if (((Medium) kotlin.collections.r.h0(this.H)).getType() != 2) goto L13;
        r0 = com.yy.appbase.growth.l.P;
        goto L13
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public static final /* synthetic */ void w0(ViewPagerActivity r0) {
        r0.I1();
    }

    private final void w1() {
        new SlideshowDialog(this, new ViewPagerActivity$initSlideshow$1(this));
    }

    public static final /* synthetic */ void x0(ViewPagerActivity r0, ArrayList r1) {
        r0.I = r1;
    }

    private final void x1() {
        Uri r3 = getIntent().getData();
        Cursor r8 = null;
        com.yy.hiyo.camera.databinding.b r9 = null;
        if (r3 != null) goto L95;
        this.u = String.valueOf(getIntent().getStringExtra("path"));     // Catch: Exception -> L91
        this.y = ContextKt.m(this).m0();     // Catch: Exception -> L91
    L21:
        Bundle r0 = getIntent().getExtras();
        if (r0 != null) goto L24;
    L26:
        boolean r1 = false;
    L27:
        if (r1 == false) goto L34;
        Bundle r2 = getIntent().getExtras();
        if (r2 == null) goto L34;
        String r4 = r2.getString("real_file_path_2");
        if (r4 == null) goto L34;
        this.u = r4;
    L34:
        if (this.u.length() != 0) goto L36;
        boolean r5 = true;
    L37:
        if (r5 == false) goto L42;
        ContextKt.i0(this, R.string.unknown_error_occurred, 0, 2, null);
    L39:
        finish();
        return;
    L42:
        if (new File(this.u).exists() == true) goto L45;
        finish();
        return;
    L45:
        Bundle r6 = getIntent().getExtras();
        if (r6 != null) goto L48;
    L50:
        boolean r7 = false;
    L51:
        if (r7 == true) goto L53;
    L58:
        ActivityKt.e0(this, true);
        boolean r10 = getIntent().getBooleanExtra("show_favorites", false);
        boolean r11 = getIntent().getBooleanExtra("show_recycle_bin", false);
        if (r10 == false) goto L61;
        String r12 = "favorites";
    L64:
        this.v = r12;
        ActionBar r13 = getSupportActionBar();
        if (r13 == null) goto L68;
        r13.w(c0.o(this.u));
    L68:
        com.yy.hiyo.camera.databinding.b r14 = this.t;
        if (r14 != null) goto L71;
        Intrinsics.x("binding");
        r14 = null;
    L71:
        MyViewPager r15 = r14.f;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.viewPager");
        e0.g(r15, new ViewPagerActivity$initViewPager$2(this));
        D1();
        com.yy.hiyo.camera.databinding.b r16 = this.t;
        if (r16 != null) goto L74;
        Intrinsics.x("binding");
        r16 = null;
    L74:
        r16.f.setOffscreenPageLimit(2);
        if (ContextKt.m(this).R() == false) goto L81;
        com.yy.hiyo.camera.databinding.b r17 = this.t;
        if (r17 != null) goto L79;
        Intrinsics.x("binding");
        r17 = null;
    L79:
        r17.f.setBackground(new ColorDrawable(-16777216));
    L81:
        if (ContextKt.m(this).f0() == false) goto L87;
        com.yy.hiyo.camera.databinding.b r18 = this.t;
        if (r18 != null) goto L85;
        Intrinsics.x("binding");
    L86:
        MyViewPager r19 = r9.f;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.viewPager");
        e0.g(r19, new ViewPagerActivity$initViewPager$3(this));
        goto L87
    L85:
        r9 = r18;
    L87:
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new q(this));
        if (Intrinsics.c(getIntent().getAction(), "com.android.camera.action.REVIEW") == false) goto L99;
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ViewPagerActivity$initViewPager$5(this));
        return;
    L99:
        return;
    L61:
        if (r11 == false) goto L63;
        r12 = "recycle_bin";
        goto L64
    L63:
        r12 = c0.s(this.u);
        goto L64
    L53:
        if (A1() == true) goto L55;
    L57:
        ContextKt.m(this).S0(true);
        goto L58
    L55:
        if (ContextKt.m(this).A() == true) goto L57;
        ContextKt.m(this).R0(true);
        goto L57
    L48:
        if (r6.containsKey("is_view_intent") != true) goto L50;
        r7 = true;
        goto L51
    L36:
        r5 = false;
        goto L37
    L24:
        if (r0.containsKey("real_file_path_2") != true) goto L26;
        r1 = true;
    L91:
        e = move-exception;
        ContextKt.e0(this, e, 0, 2, null);
        goto L39
    L95:
        Cursor r20 = getContentResolver().query(r3, new String[]{"_data"}, null, null, null);     // Catch: Throwable -> L16
        if (r20 != null) goto L97;
    L11:
        boolean r21 = false;
    L12:
        if (r21 == false) goto L14;
        String r22 = com.yy.hiyo.camera.album.extensions.t.c(r20, "_data");     // Catch: Throwable -> L9
        Intrinsics.checkNotNullExpressionValue(r22, "cursor.getStringValue(Me…aStore.Images.Media.DATA)");     // Catch: Throwable -> L9
        this.u = r22;     // Catch: Throwable -> L9
    L9:
        th = th;
        r8 = r20;
    L17:
        if (r8 == null) goto L19;
        r8.close();
    L19:
        throw th;
    L14:
        if (r20 == null) goto L21;
        r20.close();
        goto L21
    L97:
        if (r20.moveToFirst() != true) goto L11;
        r21 = true;
    L16:
        th = th;
        goto L17
    }

    public static final /* synthetic */ void y0(ViewPagerActivity r0, boolean r1) {
        r0.z = r1;
    }

    private static final void y1(ViewPagerActivity r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        int r2 = 0;
        if ((r9 & 1) != 0) goto L6;
    L4:
        boolean r10 = false;
    L8:
        r8.w = r10;
        com.yy.hiyo.camera.databinding.b r11 = r8.t;
        com.yy.hiyo.camera.databinding.b r0 = null;
        if (r11 != null) goto L11;
        Intrinsics.x("binding");
        r11 = null;
    L11:
        PagerAdapter r12 = r11.f.getAdapter();
        if (r12 == null) goto L65;
        ((com.yy.hiyo.camera.album.adapters.a) r12).e(r8.w);
        r8.M0();
        if (r8.w == false) goto L16;
        float r13 = 0.0f;
    L17:
        com.yy.hiyo.camera.databinding.b r5 = r8.t;
        if (r5 != null) goto L20;
        Intrinsics.x("binding");
        r5 = null;
    L20:
        r5.d.animate().alpha(r13).start();
        com.yy.hiyo.camera.databinding.b r6 = r8.t;
        if (r6 != null) goto L23;
        Intrinsics.x("binding");
        r6 = null;
    L23:
        YYConstraintLayout r7 = r6.b.b();
        Intrinsics.checkNotNullExpressionValue(r7, "binding.bottomActions.root");
        if (e0.f(r7) == false) goto L67;
        com.yy.hiyo.camera.databinding.b r14 = r8.t;
        if (r14 != null) goto L28;
        Intrinsics.x("binding");
        r14 = null;
    L28:
        r14.b.b().animate().alpha(r13).start();
        YYImageView[] r15 = new YYImageView[11];
        com.yy.hiyo.camera.databinding.b r16 = r8.t;
        if (r16 != null) goto L31;
        Intrinsics.x("binding");
        r16 = null;
    L31:
        r15[0] = r16.b.h;
        com.yy.hiyo.camera.databinding.b r17 = r8.t;
        if (r17 != null) goto L34;
        Intrinsics.x("binding");
        r17 = null;
    L34:
        r15[1] = r17.b.g;
        com.yy.hiyo.camera.databinding.b r18 = r8.t;
        if (r18 != null) goto L37;
        Intrinsics.x("binding");
        r18 = null;
    L37:
        r15[2] = r18.b.n;
        com.yy.hiyo.camera.databinding.b r19 = r8.t;
        if (r19 != null) goto L40;
        Intrinsics.x("binding");
        r19 = null;
    L40:
        r15[3] = r19.b.d;
        com.yy.hiyo.camera.databinding.b r20 = r8.t;
        if (r20 != null) goto L43;
        Intrinsics.x("binding");
        r20 = null;
    L43:
        r15[4] = r20.b.l;
        com.yy.hiyo.camera.databinding.b r21 = r8.t;
        if (r21 != null) goto L46;
        Intrinsics.x("binding");
        r21 = null;
    L46:
        r15[5] = r21.b.j;
        com.yy.hiyo.camera.databinding.b r22 = r8.t;
        if (r22 != null) goto L49;
        Intrinsics.x("binding");
        r22 = null;
    L49:
        r15[6] = r22.b.b;
        com.yy.hiyo.camera.databinding.b r23 = r8.t;
        if (r23 != null) goto L52;
        Intrinsics.x("binding");
        r23 = null;
    L52:
        r15[7] = r23.b.p;
        com.yy.hiyo.camera.databinding.b r24 = r8.t;
        if (r24 != null) goto L55;
        Intrinsics.x("binding");
        r24 = null;
    L55:
        r15[8] = r24.b.o;
        com.yy.hiyo.camera.databinding.b r25 = r8.t;
        if (r25 != null) goto L58;
        Intrinsics.x("binding");
        r25 = null;
    L58:
        r15[9] = r25.b.q;
        com.yy.hiyo.camera.databinding.b r26 = r8.t;
        if (r26 != null) goto L61;
        Intrinsics.x("binding");
    L62:
        r15[10] = r0.b.k;
    L63:
        if (r2 >= 11) goto L68;
        r15[r2].setClickable(!r8.w);
        r2 = r2 + 1;
        goto L63
    L68:
        return;
    L61:
        r0 = r26;
        goto L62
    L67:
        return;
    L16:
        r13 = 1.0f;
        goto L17
    L65:
        return;
    L6:
        if ((r9 & 4) == 0) goto L4;
        r10 = true;
        goto L8
    }

    public static final /* synthetic */ void z0(ViewPagerActivity r0, int r1) {
        r0.C = r1;
    }

    private final boolean z1(ArrayList<Medium> r1) {
        if (r1.isEmpty() == false) goto L5;
        R0();
        finish();
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.camera.album.fragments.n.a
    public void d() {
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        com.yy.hiyo.camera.databinding.b r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        MyViewPager r2 = r0.f;
        com.yy.hiyo.camera.databinding.b r3 = this.t;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
    L9:
        r2.setCurrentItem(r1.f.getCurrentItem() - 1, false);
        K0();
        return;
    L8:
        r1 = r3;
        goto L9
    }

    @Override // com.yy.hiyo.camera.album.fragments.n.a
    public void e() {
        this.w = !this.w;
        M0();
    }

    @Override // com.yy.hiyo.camera.album.fragments.n.a
    public void f() {
        com.yy.hiyo.camera.databinding.b r0 = this.t;
        com.yy.hiyo.camera.databinding.b r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        MyViewPager r2 = r0.f;
        com.yy.hiyo.camera.databinding.b r3 = this.t;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
    L9:
        r2.setCurrentItem(r1.f.getCurrentItem() + 1, false);
        K0();
        return;
    L8:
        r1 = r3;
        goto L9
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int r5, int r6, @Nullable Intent r7) {
        if (r5 != 1003) goto L8;
        if (r6 != (-1)) goto L8;
        if (r7 == null) goto L8;
        this.x = -1;
        this.A = 0;
        D1();
    L21:
        super.onActivityResult(r5, r6, r7);
        return;
    L8:
        if (r5 != 1002) goto L12;
        if (r6 != (-1)) goto L12;
        ContextKt.i0(this, R.string.wallpaper_set_successfully, 0, 2, null);
    L12:
        if (r5 != this.s) goto L21;
        if (r6 != (-1)) goto L21;
        if (r7 == null) goto L21;
        if (r7.getBooleanExtra("go_to_next_item", false) == false) goto L19;
        f();
        goto L21
    L19:
        if (r7.getBooleanExtra("go_to_prev_item", false) == false) goto L21;
        d();
        goto L21
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r2) {
        Intrinsics.checkNotNullParameter(r2, "newConfig");
        super.onConfigurationChanged(r2);
        t1();
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r4) {
        super.onCreate(r4);
        com.yy.hiyo.camera.databinding.b r5 = com.yy.hiyo.camera.databinding.b.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(layoutInflater)");
        this.t = r5;
        com.yy.hiyo.camera.databinding.b r0 = null;
        if (r5 != null) goto L5;
        Intrinsics.x("binding");
        r5 = null;
    L5:
        setContentView(r5.b());
        com.yy.hiyo.camera.databinding.b r6 = this.t;
        if (r6 != null) goto L8;
        Intrinsics.x("binding");
        r6 = null;
    L8:
        YYPlaceHolderView r7 = r6.b.s;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.bottomActions.pvBottomOther");
        this.K = r7;
        com.yy.hiyo.camera.databinding.b r8 = this.t;
        if (r8 != null) goto L11;
        Intrinsics.x("binding");
    L12:
        r0.d.getLayoutParams().height = ContextKt.P(this) + ContextKt.h(this);
        K();
        o(2, new AnonymousClass1(this));
        u1();
        return;
    L11:
        r0 = r8;
        goto L12
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu r12) {
        Intrinsics.checkNotNullParameter(r12, "menu");
        getMenuInflater().inflate(R.menu.menu_viewpager, r12);
        Medium r0 = V0();
        if (r0 != null) goto L5;
        return true;
    L5:
        r0.setFavorite(this.I.contains(r0.getPath()));
        boolean r3 = false;
        if (ContextKt.m(this).S() == false) goto L8;
        int r2 = ContextKt.m(this).D0();
    L9:
        PhotoFragment r4 = X0();
        if (r4 == null) goto L12;
        int r5 = r4.P();
    L13:
        MenuItem r6 = r12.findItem(R.id.menu_show_on_map);
        if ((r2 & 256) != 0) goto L16;
        boolean r7 = true;
    L17:
        r6.setVisible(r7);
        MenuItem r8 = r12.findItem(R.id.menu_slideshow);
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L20;
        boolean r9 = true;
    L21:
        r8.setVisible(r9);
        MenuItem r10 = r12.findItem(R.id.menu_properties);
        if ((r2 & 32) != 0) goto L24;
        boolean r11 = true;
    L25:
        r10.setVisible(r11);
        MenuItem r13 = r12.findItem(R.id.menu_delete);
        if ((r2 & 8) != 0) goto L28;
        boolean r14 = true;
    L29:
        r13.setVisible(r14);
        MenuItem r15 = r12.findItem(R.id.menu_share);
        if ((r2 & 4) != 0) goto L32;
        boolean r16 = true;
    L33:
        r15.setVisible(r16);
        MenuItem r17 = r12.findItem(R.id.menu_edit);
        if ((r2 & 2) == 0) goto L36;
    L38:
        boolean r18 = false;
    L39:
        r17.setVisible(r18);
        MenuItem r19 = r12.findItem(R.id.menu_rename);
        if ((r2 & Segment.SHARE_MINIMUM) == 0) goto L42;
    L44:
        boolean r20 = false;
    L45:
        r19.setVisible(r20);
        MenuItem r21 = r12.findItem(R.id.menu_rotate);
        if (r0.isImage() == true) goto L48;
    L50:
        boolean r22 = false;
    L51:
        r21.setVisible(r22);
        MenuItem r23 = r12.findItem(R.id.menu_set_as);
        if ((r2 & 2048) != 0) goto L54;
        boolean r24 = true;
    L55:
        r23.setVisible(r24);
        MenuItem r25 = r12.findItem(R.id.menu_save_as);
        if (r5 == 0) goto L58;
        boolean r26 = true;
    L59:
        r25.setVisible(r26);
        MenuItem r27 = r12.findItem(R.id.menu_print);
        if (r0.isImage() == false) goto L62;
    L65:
        boolean r28 = true;
    L66:
        r27.setVisible(r28);
        r12.findItem(R.id.menu_create_shortcut).setVisible(com.yy.hiyo.camera.base.ablum.helpers.b.l());
        MenuItem r29 = r12.findItem(R.id.menu_change_orientation);
        if (r5 == 0) goto L69;
    L71:
        r29.setVisible(r3);
        r12.findItem(R.id.menu_change_orientation).setIcon(getResources().getDrawable(S0()));
        MenuItem r30 = r12.findItem(R.id.menu_rotate);
        if (r5 == 0) goto L74;
        int r31 = 2;
    L75:
        r30.setShowAsAction(r31);
        if (r2 == 0) goto L78;
        X1(r0);
    L78:
        BaseSimpleActivity.F(this, r12, false, -16777216, 2, null);
        return true;
    L74:
        r31 = 1;
        goto L75
    L69:
        if ((r2 & 64) != 0) goto L71;
        r3 = true;
        goto L71
    L62:
        if (r0.isRaw() == true) goto L65;
        r28 = false;
        goto L66
    L58:
        r26 = false;
        goto L59
    L54:
        r24 = false;
        goto L55
    L48:
        if ((r2 & 16) != 0) goto L50;
        r22 = true;
        goto L51
    L42:
        if (r0.getIsInRecycleBin() == true) goto L44;
        r20 = true;
        goto L45
    L36:
        if (r0.isSVG() == true) goto L38;
        r18 = true;
        goto L39
    L32:
        r16 = false;
        goto L33
    L28:
        r14 = false;
        goto L29
    L24:
        r11 = false;
        goto L25
    L20:
        r9 = false;
        goto L21
    L16:
        r7 = false;
        goto L17
    L12:
        r5 = 0;
        goto L13
    L8:
        r2 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Bundle r0 = getIntent().getExtras();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L11;
        ContextKt.m(this).R0(false);
    L11:
        if (ContextKt.m(this).E0() == false) goto L17;
        ContextKt.m(this).S0(false);
        if (getIntent().getExtras() != null) goto L15;
    L16:
        this.H.clear();
        goto L17
    L15:
        if (getIntent().getBooleanExtra("is_from_gallery", false) == false) goto L16;
    L17:
        AssistActivityController.f(AssistActivityController.a, com.yy.appbase.growth.l.Q, null, 2, null);
        return;
    L5:
        if (r0.containsKey("is_view_intent") != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        if (V0() != null) goto L5;
        return true;
    L5:
        int r0 = r5.getItemId();
        if (r0 != R.id.menu_set_as) goto L9;
        ActivityKt.S(this, W0());
    L57:
        return true;
    L9:
        if (r0 != R.id.menu_slideshow) goto L12;
        w1();
        goto L57
    L12:
        if (r0 != R.id.menu_share) goto L15;
        M1();
        goto L57
    L15:
        if (r0 != R.id.menu_delete) goto L18;
        J0();
        goto L57
    L18:
        if (r0 != R.id.menu_rename) goto L21;
        E1();
        goto L57
    L21:
        if (r0 != R.id.menu_print) goto L24;
        C1();
        goto L57
    L24:
        if (r0 != R.id.menu_edit) goto L27;
        ActivityKt.M(this, W0(), false, 2, null);
        goto L57
    L27:
        if (r0 != R.id.menu_properties) goto L30;
        N1();
        goto L57
    L30:
        if (r0 != R.id.menu_show_on_map) goto L33;
        ActivityKt.a0(this, W0());
        goto L57
    L33:
        if (r0 != R.id.menu_rotate_right) goto L37;
        int r6 = 90;
    L35:
        G1(r6);
        goto L57
    L37:
        if (r0 != R.id.menu_rotate_left) goto L40;
        r6 = -90;
        goto L35
    L40:
        if (r0 != R.id.menu_rotate_one_eighty) goto L43;
        r6 = 180;
        goto L35
    L43:
        if (r0 != R.id.menu_force_portrait) goto L46;
        U1(1);
        goto L57
    L46:
        if (r0 != R.id.menu_force_landscape) goto L49;
        U1(0);
        goto L57
    L49:
        if (r0 != R.id.menu_default_orientation) goto L52;
        U1(-1);
        goto L57
    L52:
        if (r0 != R.id.menu_save_as) goto L55;
        H1();
        goto L57
    L55:
        if (r0 != R.id.menu_create_shortcut) goto L59;
        O0();
        goto L57
    L59:
        return super.onOptionsItemSelected(r5);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r1) {
        if (r1 == 0) goto L4;
        return;
    L4:
        if (V0() == null) goto L8;
        K0();
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r1, float r2, int r3) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r2) {
        if (this.x == r2) goto L6;
        this.x = r2;
        V1();
        invalidateOptionsMenu();
        I1();
        return;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Q1();
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (ContextKt.U(this, 2) == true) goto L7;
        finish();
        return;
    L7:
        if (ContextKt.m(this).S() == true) goto L28;
        A();
    L13:
        s1();
        if (ContextKt.m(this).i0() == false) goto L16;
        WindowManager.LayoutParams r0 = getWindow().getAttributes();
        r0.screenBrightness = 1.0f;
        getWindow().setAttributes(r0);
    L16:
        L1();
        invalidateOptionsMenu();
        ActionBar r1 = getSupportActionBar();
        if (r1 == null) goto L19;
        r1.s(new ColorDrawable(0));
    L19:
        ActionBar r2 = getSupportActionBar();
        if (r2 == null) goto L30;
        r2.w(Html.fromHtml("<font color=#FFFFFF'>" + c0.o(this.u) + "</font>"));
    L30:
        getWindow().setStatusBarColor(0);     // Catch: Exception -> L25
        return;
    L25:
        e = move-exception;
        com.yy.base.logger.m.e("ViewPagerActivity", e);
        return;
    L28:
        getWindow().setNavigationBarColor(0);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        Log.e("ViewPagerActivity", "", th);
        goto L13
    }
}
