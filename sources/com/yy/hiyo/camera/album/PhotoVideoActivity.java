package com.yy.hiyo.camera.album;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.app.ActionBar;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.camera.AssistActivityController;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.dialog.PropertiesDialog;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.e0;
import com.yy.hiyo.camera.album.fragments.PhotoFragment;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import com.yy.weight.YYPlaceHolderView;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class PhotoVideoActivity extends SimpleActivity implements com.yy.hiyo.camera.album.fragments.n.a {
    private com.yy.hiyo.camera.databinding.q s;

    @Nullable
    private Medium t;
    private boolean u;
    private boolean v;

    @Nullable
    private com.yy.hiyo.camera.album.fragments.n w;

    @Nullable
    private Uri x;
    private YYPlaceHolderView y;
    private boolean z;

    public static final class a implements com.yy.appbase.growth.m {
        final /* synthetic */ PhotoVideoActivity a;

        a(PhotoVideoActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(@Nullable Object r4) {
            if ((r4 instanceof Boolean) == false) goto L17;
            com.yy.hiyo.camera.databinding.q r0 = null;
            if (((Boolean) r4).booleanValue() == true) goto L11;
            com.yy.hiyo.camera.databinding.q r5 = PhotoVideoActivity.R(this.a);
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
            com.yy.hiyo.camera.databinding.q r7 = PhotoVideoActivity.R(this.a);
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

    public PhotoVideoActivity() {
    }

    public static /* synthetic */ void M(PhotoVideoActivity r0, int r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void N(PhotoVideoActivity r0, View r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void O(PhotoVideoActivity r0, View r1) {
        X(r0, r1);
    }

    public static /* synthetic */ void P(PhotoVideoActivity r0, View r1) {
        Z(r0, r1);
    }

    public static final /* synthetic */ void Q(PhotoVideoActivity r0, Bundle r1) {
        r0.U(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.q R(PhotoVideoActivity r0) {
        return r0.s;
    }

    public static final /* synthetic */ Uri S(PhotoVideoActivity r0) {
        return r0.x;
    }

    public static final /* synthetic */ void T(PhotoVideoActivity r0, String r1) {
        r0.f0(r1);
    }

    private final void U(Bundle r28) {
        Uri r1 = getIntent().getData();
        if (r1 != null) goto L5;
        return;
    L5:
        this.x = r1;
        String r2 = String.valueOf(r1);
        boolean r8 = false;
        com.yy.hiyo.camera.databinding.q r10 = null;
        if (kotlin.text.h.P(r2, "content:/", false, 2, null) == true) goto L8;
    L15:
        Uri r3 = this.x;
        Intrinsics.e(r3);
        String r4 = ContextKt.s(this, r3);
        boolean r5 = getIntent().getBooleanExtra("is_from_gallery", false);
        this.v = r5;
        if (r5 == true) goto L18;
    L23:
        Bundle r6 = getIntent().getExtras();
        if (r6 != null) goto L26;
    L28:
        boolean r7 = false;
    L30:
        if (r7 == false) goto L49;
        Bundle r9 = getIntent().getExtras();
        Intrinsics.e(r9);
        final String r11 = r9.getString("real_file_path_2");
        if (r11 == null) goto L49;
        if (new File(r11).exists() == false) goto L49;
        if (kotlin.text.h.T(c0.o(r11), '.', false, 2, null) == true) goto L42;
        if (kotlin.text.h.T(r4, '.', false, 2, null) == true) goto L42;
        r4 = c0.o(r11);
    L42:
        if (d0(r11) == false) goto L49;
        com.yy.hiyo.camera.databinding.q r12 = this.s;
        if (r12 != null) goto L46;
        Intrinsics.x("binding");
    L47:
        YYConstraintLayout r13 = r10.b.b();
        Intrinsics.checkNotNullExpressionValue(r13, "binding.bottomActions.root");
        e0.a(r13);
        ActivityKt.D(this, c0.s(r11), new PhotoVideoActivity$checkIntent$2(this, r11));
        return;
    L46:
        r10 = r12;
    L49:
        String r14 = r4;
        Uri r15 = this.x;
        Intrinsics.e(r15);
        if (Intrinsics.c(r15.getScheme(), "file") == true) goto L52;
        Context r16 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r16, "applicationContext");
        Uri r17 = this.x;
        Intrinsics.e(r17);
        final String r18 = ContextKt.J(r16, r17);
        if (r18 != null) goto L63;
        r18 = "";
    L63:
        if (Intrinsics.c(r18, String.valueOf(this.x)) == false) goto L65;
    L83:
        K();
        ActivityKt.e0(this, true);
        Bundle r19 = new Bundle();
        File r20 = new File(String.valueOf(this.x));
        if (c0.G(r14) == false) goto L87;
        int r21 = 2;
    L96:
        if (r21 != 2) goto L98;
        r8 = true;
    L98:
        this.z = r8;
        String r110 = String.valueOf(this.x);
        Uri r22 = this.x;
        Intrinsics.e(r22);
        String r23 = r22.getPath();
        Intrinsics.e(r23);
        this.t = new Medium(null, r14, r110, c0.s(r23), 0, 0, r20.length(), r21, 0, false, 0);
        ActionBar r24 = getSupportActionBar();
        if (r24 == null) goto L102;
        Medium r25 = this.t;
        Intrinsics.e(r25);
        r24.w(r25.getName());
    L102:
        r19.putSerializable("medium", this.t);
        if (r28 != null) goto L110;
        if (this.z == false) goto L107;
        com.yy.hiyo.camera.album.fragments.n r26 = new com.yy.hiyo.camera.album.fragments.m();
    L108:
        this.w = r26;
        Intrinsics.e(r26);
        r26.g(this);
        com.yy.hiyo.camera.album.fragments.n r27 = this.w;
        Intrinsics.e(r27);
        r27.setArguments(r19);
        androidx.fragment.app.s r29 = getSupportFragmentManager().beginTransaction();
        com.yy.hiyo.camera.album.fragments.n r30 = this.w;
        Intrinsics.e(r30);
        r29.p(R.id.fragment_placeholder, r30).h();
        goto L110
    L107:
        r26 = new PhotoFragment();
    L110:
        if (ContextKt.m(this).R() == false) goto L117;
        com.yy.hiyo.camera.databinding.q r31 = this.s;
        if (r31 != null) goto L114;
        Intrinsics.x("binding");
    L115:
        r10.c.setBackground(new ColorDrawable(-16777216));
        goto L117
    L114:
        r10 = r31;
    L117:
        if (ContextKt.m(this).i0() == false) goto L119;
        WindowManager.LayoutParams r32 = getWindow().getAttributes();
        r32.screenBrightness = 1.0f;
        getWindow().setAttributes(r32);
    L119:
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new com.yy.hiyo.camera.album.a(this));
        a0();
        return;
    L87:
        if (c0.x(r14) == false) goto L90;
        r21 = 4;
        goto L96
    L90:
        if (c0.C(r14) == false) goto L93;
        r21 = 8;
        goto L96
    L93:
        if (c0.D(r14) == false) goto L95;
        r21 = 16;
        goto L96
    L95:
        r21 = 1;
        goto L96
    L65:
        if (r18.length() <= 0) goto L67;
        boolean r33 = true;
    L68:
        if (r33 == false) goto L83;
        Uri r34 = this.x;
        Intrinsics.e(r34);
        if (Intrinsics.c(r34.getAuthority(), "mms") == true) goto L83;
        if (kotlin.text.h.T(r14, '.', false, 2, null) == false) goto L83;
        if (new File(r18).exists() == false) goto L83;
        if (d0(r18) == false) goto L83;
        com.yy.hiyo.camera.databinding.q r35 = this.s;
        if (r35 != null) goto L80;
        Intrinsics.x("binding");
    L81:
        YYConstraintLayout r36 = r10.b.b();
        Intrinsics.checkNotNullExpressionValue(r36, "binding.bottomActions.root");
        e0.a(r36);
        ActivityKt.D(this, c0.s(r18), new PhotoVideoActivity$checkIntent$4(this, r18));
        return;
    L80:
        r10 = r35;
        goto L81
    L67:
        r33 = false;
        goto L68
    L52:
        if (kotlin.text.h.T(r14, '.', false, 2, null) == false) goto L121;
        com.yy.hiyo.camera.databinding.q r37 = this.s;
        if (r37 != null) goto L56;
        Intrinsics.x("binding");
    L57:
        YYConstraintLayout r38 = r10.b.b();
        Intrinsics.checkNotNullExpressionValue(r38, "binding.bottomActions.root");
        e0.a(r38);
        Uri r39 = this.x;
        Intrinsics.e(r39);
        String r40 = r39.getPath();
        Intrinsics.e(r40);
        ActivityKt.D(this, c0.s(r40), new PhotoVideoActivity$checkIntent$3(this));
        return;
    L56:
        r10 = r37;
        goto L57
    L121:
        return;
    L26:
        if (r6.containsKey("real_file_path_2") != true) goto L28;
        r7 = true;
        goto L30
    L18:
        if (c0.G(r4) == false) goto L23;
        if (ContextKt.m(this).j0() == false) goto L23;
        e0();
        return;
    L8:
        if (kotlin.text.h.U(r2, "/storage/", false, 2, null) == false) goto L15;
        String r41 = r2.substring(kotlin.text.h.h0(r2, "/storage/", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(r41, "this as java.lang.String).substring(startIndex)");
        if (new File(r41).exists() == false) goto L15;
        Bundle r42 = getIntent().getExtras();
        if (r42 != null) goto L14;
        r42 = new Bundle();
    L14:
        r42.putString("real_file_path_2", r41);
        getIntent().putExtras(r42);
        goto L15
    }

    private static final void V(PhotoVideoActivity r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if ((r2 & 4) == 0) goto L5;
        boolean r3 = true;
    L6:
        com.yy.hiyo.camera.album.fragments.n r4 = r1.w;
        if (r4 == null) goto L10;
        r4.a(r3);
        return;
    L10:
        return;
    L5:
        r3 = false;
        goto L6
    }

    private final void W() {
        YYImageView[] r0 = new YYImageView[11];
        com.yy.hiyo.camera.databinding.q r1 = this.s;
        com.yy.hiyo.camera.databinding.q r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("binding");
        r1 = null;
    L5:
        boolean r4 = false;
        r0[0] = r1.b.h;
        com.yy.hiyo.camera.databinding.q r3 = this.s;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
        r3 = null;
    L8:
        r0[1] = r3.b.d;
        com.yy.hiyo.camera.databinding.q r6 = this.s;
        if (r6 != null) goto L11;
        Intrinsics.x("binding");
        r6 = null;
    L11:
        r0[2] = r6.b.l;
        com.yy.hiyo.camera.databinding.q r7 = this.s;
        if (r7 != null) goto L14;
        Intrinsics.x("binding");
        r7 = null;
    L14:
        r0[3] = r7.b.j;
        com.yy.hiyo.camera.databinding.q r5 = this.s;
        if (r5 != null) goto L17;
        Intrinsics.x("binding");
        r5 = null;
    L17:
        r0[4] = r5.b.b;
        com.yy.hiyo.camera.databinding.q r8 = this.s;
        if (r8 != null) goto L20;
        Intrinsics.x("binding");
        r8 = null;
    L20:
        r0[5] = r8.b.p;
        com.yy.hiyo.camera.databinding.q r9 = this.s;
        if (r9 != null) goto L23;
        Intrinsics.x("binding");
        r9 = null;
    L23:
        r0[6] = r9.b.o;
        com.yy.hiyo.camera.databinding.q r10 = this.s;
        if (r10 != null) goto L26;
        Intrinsics.x("binding");
        r10 = null;
    L26:
        r0[7] = r10.b.q;
        com.yy.hiyo.camera.databinding.q r11 = this.s;
        if (r11 != null) goto L29;
        Intrinsics.x("binding");
        r11 = null;
    L29:
        r0[8] = r11.b.k;
        com.yy.hiyo.camera.databinding.q r12 = this.s;
        if (r12 != null) goto L32;
        Intrinsics.x("binding");
        r12 = null;
    L32:
        r0[9] = r12.b.c;
        com.yy.hiyo.camera.databinding.q r13 = this.s;
        if (r13 != null) goto L35;
        Intrinsics.x("binding");
        r13 = null;
    L35:
        r0[10] = r13.b.i;
        Iterator r14 = kotlin.collections.r.g(r0).iterator();
    L37:
        if (r14.hasNext() == false) goto L40;
        YYImageView r15 = (YYImageView) r14.next();
        Intrinsics.checkNotNullExpressionValue(r15, "it");
        e0.a(r15);
        goto L37
    L40:
        if (ContextKt.m(this).S() == false) goto L42;
        int r16 = ContextKt.m(this).D0();
    L43:
        com.yy.hiyo.camera.databinding.q r17 = this.s;
        if (r17 != null) goto L46;
        Intrinsics.x("binding");
        r17 = null;
    L46:
        YYImageView r18 = r17.b.g;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.bottomActions.bottomEdit");
        e0.d(r18, false);
        com.yy.hiyo.camera.databinding.q r19 = this.s;
        if (r19 != null) goto L49;
        Intrinsics.x("binding");
        r19 = null;
    L49:
        YYImageView r20 = r19.b.n;
        Intrinsics.checkNotNullExpressionValue(r20, "binding.bottomActions.bottomShare");
        if ((r16 & 4) == 0) goto L52;
        boolean r21 = true;
    L53:
        e0.d(r20, r21);
        com.yy.hiyo.camera.databinding.q r22 = this.s;
        if (r22 != null) goto L56;
        Intrinsics.x("binding");
        r22 = null;
    L56:
        r22.b.n.setOnClickListener(new b(this));
        com.yy.hiyo.camera.databinding.q r23 = this.s;
        if (r23 != null) goto L59;
        Intrinsics.x("binding");
        r23 = null;
    L59:
        YYImageView r24 = r23.b.m;
        Intrinsics.checkNotNullExpressionValue(r24, "binding.bottomActions.bottomSetAs");
        if ((r16 & 2048) == 0) goto L69;
        Medium r25 = this.t;
        if (r25 != null) goto L64;
    L66:
        boolean r26 = false;
    L67:
        if (r26 == false) goto L69;
        boolean r27 = true;
    L70:
        e0.d(r24, r27);
        com.yy.hiyo.camera.databinding.q r28 = this.s;
        if (r28 != null) goto L73;
        Intrinsics.x("binding");
        r28 = null;
    L73:
        r28.b.m.setOnClickListener(new c(this));
        com.yy.hiyo.camera.databinding.q r29 = this.s;
        if (r29 != null) goto L76;
        Intrinsics.x("binding");
        r29 = null;
    L76:
        YYImageView r30 = r29.b.o;
        Intrinsics.checkNotNullExpressionValue(r30, "binding.bottomActions.bottomShowOnMap");
        if ((r16 & 256) == 0) goto L79;
        r4 = true;
    L79:
        e0.d(r30, r4);
        com.yy.hiyo.camera.databinding.q r31 = this.s;
        if (r31 != null) goto L82;
        Intrinsics.x("binding");
    L83:
        r2.b.o.setOnClickListener(new d(this));
        return;
    L82:
        r2 = r31;
        goto L83
    L64:
        if (r25.isImage() != true) goto L66;
        r26 = true;
    L69:
        r27 = false;
        goto L70
    L52:
        r21 = false;
        goto L53
    L42:
        r16 = 0;
        goto L43
    }

    private static final void X(PhotoVideoActivity r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.x == null) goto L14;
        com.yy.hiyo.camera.databinding.q r3 = r1.s;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
        r3 = null;
    L8:
        if (r3.b.b().getAlpha() != 1.0f) goto L10;
        boolean r4 = true;
    L11:
        if (r4 == false) goto L15;
        Uri r5 = r1.x;
        Intrinsics.e(r5);
        String r6 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "mUri!!.toString()");
        ActivityKt.X(r1, r6);
        return;
    L15:
        return;
    L10:
        r4 = false;
        goto L11
    }

    private static final void Y(PhotoVideoActivity r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Uri r3 = r1.x;
        Intrinsics.e(r3);
        String r4 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "mUri!!.toString()");
        ActivityKt.S(r1, r4);
    }

    private static final void Z(PhotoVideoActivity r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Uri r3 = r1.x;
        Intrinsics.e(r3);
        String r4 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "mUri!!.toString()");
        ActivityKt.a0(r1, r4);
    }

    private final void a0() {
        b0();
        W();
        c0();
    }

    private final void b0() {
        com.yy.hiyo.camera.databinding.q r1 = null;
        if (ContextKt.m(this).S() == false) goto L9;
        com.yy.hiyo.camera.databinding.q r0 = this.s;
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
        com.yy.hiyo.camera.databinding.q r3 = this.s;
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

    private final void c0() {
        int r0 = com.yy.appbase.growth.l.P;
        a r1 = new a(this);
        AssistActivityController r2 = AssistActivityController.a;
        com.yy.hiyo.camera.databinding.q r4 = this.s;
        if (r4 != null) goto L5;
        Intrinsics.x("binding");
        r4 = null;
    L5:
        r2.d(r0, new com.yy.appbase.growth.f(r4.b.s, r1));
    }

    private final boolean d0(String r3) {
        int r0 = ContextKt.m(this).b0();
        if (c0.y(r3) == false) goto L7;
        if ((r0 & 1) != 0) goto L7;
    L23:
        return false;
    L7:
        if (c0.G(r3) == false) goto L11;
        if ((r0 & 2) == 0) goto L23;
    L11:
        if (c0.x(r3) == false) goto L15;
        if ((r0 & 4) == 0) goto L23;
    L15:
        if (c0.C(r3) == false) goto L19;
        if ((r0 & 8) == 0) goto L23;
    L19:
        if (c0.D(r3) == true) goto L21;
    L24:
        return true;
    L21:
        if ((r0 & 16) == 0) goto L23;
        goto L23
    }

    private final void e0() {
        Uri r0 = ActivityKt.A(this, String.valueOf(this.x), "com.live.party");
        if (r0 != null) goto L6;
        ContextKt.i0(this, R.string.unknown_error_occurred, 0, 2, null);
        return;
    L6:
        String r1 = ContextKt.R(this, String.valueOf(this.x), r0);
        Intent r2 = new Intent(getApplicationContext(), VideoPlayerActivity.class);
        r2.setDataAndType(r0, r1);
        r2.addFlags(33554432);
        if (getIntent().getExtras() == null) goto L9;
        Bundle r3 = getIntent().getExtras();
        Intrinsics.e(r3);
        r2.putExtras(r3);
    L9:
        startActivity(r2);
        finish();
    }

    private final void f0(String r5) {
        Intent r0 = new Intent(this, ViewPagerActivity.class);
        r0.putExtra("show_favorites", getIntent().getBooleanExtra("show_favorites", false));
        r0.putExtra("is_view_intent", true);
        r0.putExtra("is_from_gallery", this.v);
        r0.putExtra("path", r5);
        startActivity(r0);
    }

    private final void h0() {
        Uri r0 = this.x;
        Intrinsics.e(r0);
        String r3 = r0.getPath();
        if (r3 == null) goto L6;
        new PropertiesDialog(this, r3, false, 4, null);
        return;
    }

    @Override // com.yy.hiyo.camera.album.fragments.n.a
    public void d() {
    }

    @Override // com.yy.hiyo.camera.album.fragments.n.a
    public void e() {
        boolean r0 = !this.u;
        this.u = r0;
        if (r0 == false) goto L5;
        ActivityKt.F(this, true);
    L7:
        if (this.u == false) goto L9;
        float r1 = 0.0f;
    L10:
        com.yy.hiyo.camera.databinding.q r2 = this.s;
        com.yy.hiyo.camera.databinding.q r3 = null;
        if (r2 != null) goto L13;
        Intrinsics.x("binding");
        r2 = null;
    L13:
        r2.f.animate().alpha(r1).start();
        com.yy.hiyo.camera.databinding.q r4 = this.s;
        if (r4 != null) goto L16;
        Intrinsics.x("binding");
        r4 = null;
    L16:
        YYConstraintLayout r5 = r4.b.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding.bottomActions.root");
        if (e0.e(r5) == true) goto L24;
        com.yy.hiyo.camera.databinding.q r6 = this.s;
        if (r6 != null) goto L21;
        Intrinsics.x("binding");
    L22:
        r3.b.b().animate().alpha(r1).start();
        return;
    L21:
        r3 = r6;
        goto L22
    L24:
        return;
    L9:
        r1 = 1.0f;
        goto L10
    L5:
        ActivityKt.e0(this, true);
        goto L7
    }

    @Override // com.yy.hiyo.camera.album.fragments.n.a
    public void f() {
    }

    public final void g0(boolean r1) {
        this.z = r1;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r2) {
        Intrinsics.checkNotNullParameter(r2, "newConfig");
        super.onConfigurationChanged(r2);
        b0();
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable final Bundle r4) {
        super.onCreate(r4);
        com.yy.hiyo.camera.databinding.q r0 = com.yy.hiyo.camera.databinding.q.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(layoutInflater)");
        this.s = r0;
        com.yy.hiyo.camera.databinding.q r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        setContentView(r0.b());
        com.yy.hiyo.camera.databinding.q r2 = this.s;
        if (r2 != null) goto L8;
        Intrinsics.x("binding");
    L9:
        YYPlaceHolderView r3 = r1.b.s;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.bottomActions.pvBottomOther");
        this.y = r3;
        o(2, new AnonymousClass1(this, r4));
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu r12) {
        Intrinsics.checkNotNullParameter(r12, "menu");
        getMenuInflater().inflate(R.menu.photo_video_menu, r12);
        boolean r1 = false;
        if (ContextKt.m(this).S() == false) goto L5;
        int r0 = ContextKt.m(this).D0();
    L6:
        MenuItem r2 = r12.findItem(R.id.menu_set_as);
        Medium r3 = this.t;
        if (r3 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        if (r4 == true) goto L14;
    L16:
        boolean r5 = false;
    L17:
        r2.setVisible(r5);
        MenuItem r6 = r12.findItem(R.id.menu_edit);
        Medium r7 = this.t;
        if (r7 != null) goto L20;
    L22:
        boolean r8 = false;
    L23:
        String r9 = null;
        if (r8 == false) goto L34;
        Uri r10 = this.x;
        if (r10 == null) goto L28;
        String r11 = r10.getScheme();
    L30:
        if (Intrinsics.c(r11, "file") == false) goto L34;
        if ((r0 & 2) != 0) goto L34;
        boolean r13 = true;
    L35:
        r6.setVisible(r13);
        MenuItem r14 = r12.findItem(R.id.menu_properties);
        Uri r15 = this.x;
        if (r15 == null) goto L39;
        r9 = r15.getScheme();
    L39:
        if (Intrinsics.c(r9, "file") == true) goto L41;
    L43:
        boolean r16 = false;
    L44:
        r14.setVisible(r16);
        MenuItem r17 = r12.findItem(R.id.menu_share);
        if ((r0 & 4) != 0) goto L47;
        boolean r18 = true;
    L48:
        r17.setVisible(r18);
        MenuItem r19 = r12.findItem(R.id.menu_show_on_map);
        if ((r0 & 256) != 0) goto L51;
        r1 = true;
    L51:
        r19.setVisible(r1);
        BaseSimpleActivity.F(this, r12, false, 0, 6, null);
        return true;
    L47:
        r18 = false;
        goto L48
    L41:
        if ((r0 & 32) != 0) goto L43;
        r16 = true;
        goto L44
    L28:
        r11 = null;
    L34:
        r13 = false;
        goto L35
    L20:
        if (r7.isImage() != true) goto L22;
        r8 = true;
        goto L23
    L14:
        if ((r0 & 2048) != 0) goto L16;
        r5 = true;
        goto L17
    L9:
        if (r3.isImage() != true) goto L11;
        r4 = true;
        goto L12
    L5:
        r0 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.camera.album.SimpleActivity, com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        AssistActivityController.f(AssistActivityController.a, com.yy.appbase.growth.l.Q, null, 2, null);
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        if (this.t != null) goto L5;
    L25:
        return true;
    L5:
        if (this.x == null) goto L25;
        int r0 = r5.getItemId();
        if (r0 != R.id.menu_set_as) goto L11;
        Uri r6 = this.x;
        Intrinsics.e(r6);
        String r7 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "mUri!!.toString()");
        ActivityKt.S(this, r7);
    L22:
        return true;
    L11:
        if (r0 != R.id.menu_share) goto L14;
        Uri r8 = this.x;
        Intrinsics.e(r8);
        String r9 = r8.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "mUri!!.toString()");
        ActivityKt.X(this, r9);
        goto L22
    L14:
        if (r0 != R.id.menu_edit) goto L17;
        Uri r10 = this.x;
        Intrinsics.e(r10);
        String r11 = r10.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "mUri!!.toString()");
        ActivityKt.M(this, r11, false, 2, null);
        goto L22
    L17:
        if (r0 != R.id.menu_properties) goto L20;
        h0();
        goto L22
    L20:
        if (r0 != R.id.menu_show_on_map) goto L24;
        Uri r12 = this.x;
        Intrinsics.e(r12);
        String r13 = r12.toString();
        Intrinsics.checkNotNullExpressionValue(r13, "mUri!!.toString()");
        ActivityKt.a0(this, r13);
        goto L22
    L24:
        return super.onOptionsItemSelected(r5);
    }

    @Override // com.yy.hiyo.camera.album.activities.BaseSimpleActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ActionBar r0 = getSupportActionBar();
        if (r0 == null) goto L5;
        r0.s(new ColorDrawable(0));
    L5:
        getWindow().setStatusBarColor(0);
        if (ContextKt.m(this).S() == false) goto L8;
        getWindow().setNavigationBarColor(0);
    L10:
        if (ContextKt.m(this).R() == false) goto L13;
        J(-16777216);
        return;
    L13:
        return;
    L8:
        A();
        goto L10
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        return super.onSupportNavigateUp();
    }
}
