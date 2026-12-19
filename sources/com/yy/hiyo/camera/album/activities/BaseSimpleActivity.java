package com.yy.hiyo.camera.album.activities;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.DocumentsContract;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.framework.core.d;
import com.yy.framework.core.v;
import com.yy.hiyo.aab.BaseSplitActivity;
import com.yy.hiyo.camera.album.dialog.g;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import com.yy.hiyo.camera.album.extensions.b0;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.z;
import com.yy.hiyo.camera.album.helpers.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class BaseSimpleActivity extends BaseSplitActivity {

    @NotNull
    public static final a p = null;

    @Nullable
    private static Function1<? super Boolean, Unit> q;

    @Nullable
    private Function1<? super String, Unit> j;

    @Nullable
    private Function1<? super Boolean, Unit> k;
    private boolean l;
    private boolean m;
    private final int n;

    @NotNull
    private final com.yy.hiyo.camera.album.interfaces.a o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable Function1<? super Boolean, Unit> r1) {
            BaseSimpleActivity.c(r1);
        }
    }

    public static final class b implements com.yy.hiyo.camera.album.interfaces.a {
        final /* synthetic */ BaseSimpleActivity a;

        b(BaseSimpleActivity r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.album.interfaces.a
        public void a(boolean r4, boolean r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "destinationPath");
            if (r4 == false) goto L8;
            BaseSimpleActivity r7 = this.a;
            if (r5 == false) goto L7;
            int r8 = R.string.copying_success;
        L12:
            ContextKt.i0(r7, r8, 0, 2, null);
            Function1<String, Unit> r9 = this.a.l();
            if (r9 == null) goto L15;
            r9.invoke(r6);
        L15:
            this.a.z(null);
            return;
        L7:
            r8 = R.string.copying_success_partial;
            goto L12
        L8:
            r7 = this.a;
            if (r5 == false) goto L11;
            r8 = R.string.moving_success;
            goto L12
        L11:
            r8 = R.string.moving_success_partial;
            goto L12
        }

        @Override // com.yy.hiyo.camera.album.interfaces.a
        public void b() {
            ContextKt.i0(this.a, R.string.copy_move_failed, 0, 2, null);
            this.a.z(null);
        }
    }

    static {
        p = new a(null);
    }

    public BaseSimpleActivity() {
        this.m = true;
        this.n = 100;
        this.o = new b(this);
    }

    private final void B(final ArrayList<com.yy.hiyo.camera.album.models.b> r13, final String r14, final boolean r15, final boolean r16, final boolean r17) {
        long r0 = c0.c(r14);
        ArrayList r2 = new ArrayList(r.w(r13, 10));
        Iterator<T> r3 = r13.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(Long.valueOf(((com.yy.hiyo.camera.album.models.b) r3.next()).s(r17)));
        goto L4
    L6:
        long r4 = r.M0(r2);
        if (r4 >= r0) goto L9;
        h(r13, r14, 0, new LinkedHashMap(), new BaseSimpleActivity$startCopyMove$1(this, r15, r13, r14, r16, r17));
        return;
    L9:
        d0 r5 = d0.a;
        String r6 = getString(R.string.no_space);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.no_space)");
        String r1 = String.format(r6, Arrays.copyOf(new Object[]{com.yy.hiyo.camera.base.ablum.extensions.a.b(r4), com.yy.hiyo.camera.base.ablum.extensions.a.b(r0)}, 2));
        Intrinsics.checkNotNullExpressionValue(r1, "format(format, *args)");
        ContextKt.h0(this, r1, 1);
    }

    public static /* synthetic */ void D(BaseSimpleActivity r0, int r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = ContextKt.l(r0).p();
    L6:
        r0.C(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateActionbarColor");
    }

    public static /* synthetic */ void F(BaseSimpleActivity r0, Menu r1, boolean r2, int r3, int r4, Object r5) {
        if (r5 != null) goto L12;
        if ((r4 & 2) == 0) goto L7;
        r2 = false;
    L7:
        if ((r4 & 4) == 0) goto L9;
        r3 = ContextKt.l(r0).p();
    L9:
        r0.E(r1, r2, r3);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMenuItemColors");
    }

    public static /* synthetic */ void H(BaseSimpleActivity r0, int r1, int r2, Object r3) {
        if (r3 != null) goto L9;
        if ((r2 & 1) == 0) goto L6;
        r1 = ContextKt.l(r0).k();
    L6:
        r0.G(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateNavigationBarColor");
    }

    public static /* synthetic */ void a(BaseSimpleActivity r0) {
        w(r0);
    }

    public static /* synthetic */ void b(BaseSimpleActivity r0) {
        x(r0);
    }

    public static final /* synthetic */ void c(Function1 r0) {
        q = r0;
    }

    public static final /* synthetic */ void g(BaseSimpleActivity r0, ArrayList r1, String r2, boolean r3, boolean r4, boolean r5) {
        r0.B(r1, r2, r3, r4, r5);
    }

    private final int n() {
        int r0 = ContextKt.l(this).a();
        Iterator<T> r1 = ContextKt.j(this).iterator();
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L12;
        Object r4 = r1.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L9;
        r.v();
    L9:
        if (((Number) r4).intValue() == r0) goto L10;
        r3 = r5;
        goto L4
    L10:
        return r3;
    L12:
        return 0;
    }

    private final boolean q(Uri r2) {
        return Intrinsics.c("com.android.externalstorage.documents", r2.getAuthority());
    }

    private final boolean r(Uri r5) {
        if (q(r5) == false) goto L8;
        String r6 = DocumentsContract.getTreeDocumentId(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "getTreeDocumentId(uri)");
        if (h.U(r6, "primary", false, 2, null) == false) goto L9;
        return true;
    L9:
        return false;
    L8:
        return false;
    }

    private final boolean s(Uri r2) {
        if (q(r2) == true) goto L5;
    L9:
        return false;
    L5:
        if (u(r2) == false) goto L9;
        if (r(r2) == true) goto L9;
        return true;
    }

    private final boolean t(Uri r2) {
        if (q(r2) == true) goto L5;
    L9:
        return false;
    L5:
        if (u(r2) == false) goto L9;
        if (r(r2) == true) goto L9;
        return true;
    }

    private final boolean u(Uri r5) {
        String r6 = DocumentsContract.getTreeDocumentId(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "getTreeDocumentId(uri)");
        return h.y(r6, ":", false, 2, null);
    }

    private final void v() {
        v.r().a(d.ROOT_MOVE_TASK_TO_BACK);     // Catch: Throwable -> L4
        return;
    }

    private static final void w(BaseSimpleActivity r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.finish();
    }

    private static final void x(BaseSimpleActivity r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.finish();
    }

    private final void y(Intent r3) {
        Uri r4 = r3.getData();
        ContextKt.l(this).I(String.valueOf(r4));
        if (r4 == null) goto L6;
        getApplicationContext().getContentResolver().takePersistableUriPermission(r4, 3);
        return;
    }

    public final void A() {
        getWindow().setFlags(134217728, 134217728);
    }

    public final void C(int r3) {
        ActionBar r0 = getSupportActionBar();
        if (r0 == null) goto L5;
        r0.s(new ColorDrawable(r3));
    L5:
        ActionBar r1 = getSupportActionBar();
        if (r1 == null) goto L8;
        CharSequence r2 = r1.k();
    L9:
        ActivityKt.l0(this, String.valueOf(r2), r3);
        J(r3);
        setTaskDescription(new ActivityManager.TaskDescription(null, null, r3));     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        m.e("BaseSimpleActivity", th);
        return;
    L8:
        r2 = null;
        goto L9
    }

    public final void E(@Nullable Menu r7, boolean r8, int r9) {
        if (r7 != null) goto L4;
        return;
    L4:
        int r2 = z.c(r9);
        int r10 = 0;
        int r0 = r7.size();
    L5:
        if (r10 >= r0) goto L12;
        MenuItem r1 = r7.getItem(r10);     // Catch: Exception -> L19
        if (r1 == null) goto L11;
        Drawable r3 = r1.getIcon();     // Catch: Exception -> L19
        if (r3 == null) goto L11;
        r3.setTint(r2);     // Catch: Exception -> L19
    L11:
        r10 = r10 + 1;
        goto L5
    L12:
        if (r8 == false) goto L14;
        int r4 = R.drawable.ic_cross_vector;
    L15:
        Resources r5 = getResources();
        Intrinsics.checkNotNullExpressionValue(r5, "resources");
        Drawable r11 = b0.b(r5, r4, r2, 0, 4, null);
        ActionBar r12 = getSupportActionBar();
        if (r12 == null) goto L26;
        r12.u(r11);
        return;
    L26:
        return;
    L14:
        r4 = R.drawable.ic_arrow_left_vector;
        goto L15
    }

    public final void G(int r3) {
        if (ContextKt.l(this).k() == (-1)) goto L9;
        getWindow().setNavigationBarColor(r3);     // Catch: Exception -> L6
        return;
    L10:
        return;
    }

    public final void I() {
        if (ContextKt.l(this).B() == false) goto L9;
        ArrayList<Integer> r0 = j();
        int r1 = n();
        if ((r0.size() - 1) >= r1) goto L7;
        return;
    L7:
        Resources r2 = getResources();
        Integer r3 = r0.get(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "appIconIDs[currentAppIconColorIndex]");
        setTaskDescription(new ActivityManager.TaskDescription(k(), com.yy.base.memoryrecycle.b.l(r2, r3.intValue()), ContextKt.l(this).p()));
        return;
    }

    public final void J(int r2) {
        getWindow().setStatusBarColor(z.a(r2));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("BaseSimpleActivity", e);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "newBase");
        if (ContextKt.l(r3).x() == false) goto L5;
        r3 = new i(r3).e(r3, "en");
    L5:
        super.attachBaseContext(r3);
    }

    public final void h(@NotNull final ArrayList<com.yy.hiyo.camera.album.models.b> r20, @NotNull final String r21, final int r22, @NotNull final LinkedHashMap<String, Integer> r23, @NotNull final Function1<? super LinkedHashMap<String, Integer>, Unit> r24) {
        Intrinsics.checkNotNullParameter(r20, "files");
        Intrinsics.checkNotNullParameter(r21, "destinationPath");
        Intrinsics.checkNotNullParameter(r23, "conflictResolutions");
        Intrinsics.checkNotNullParameter(r24, "callback");
        if (r22 != r20.size()) goto L6;
        r24.invoke(r23);
        return;
    L6:
        com.yy.hiyo.camera.album.models.b r0 = r20.get(r22);
        Intrinsics.checkNotNullExpressionValue(r0, "files[index]");
        com.yy.hiyo.camera.album.models.b r1 = r0;
        final com.yy.hiyo.camera.album.models.b r2 = new com.yy.hiyo.camera.album.models.b(r21 + '/' + r1.o(), r1.o(), r1.w(), 0, 0, 0, 56, null);
        if (new File(r2.q()).exists() == true) goto L9;
        h(r20, r21, r22 + 1, r23, r24);
        return;
    L9:
        if (r20.size() <= 1) goto L11;
        boolean r9 = true;
    L12:
        new g(this, r2, r9, new BaseSimpleActivity$checkConflicts$1(r23, this, r20, r21, r24, r2, r22));
        return;
    L11:
        r9 = false;
        goto L12
    }

    @NotNull
    public final File i(@NotNull File r7) {
        Intrinsics.checkNotNullParameter(r7, "file");
        int r1 = 1;
    L3:
        d0 r2 = d0.a;
        String r3 = String.format("%s(%d).%s", Arrays.copyOf(new Object[]{kotlin.io.g.y(r7), Integer.valueOf(r1), kotlin.io.g.x(r7)}, 3));
        Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
        File r4 = new File(r7.getParent(), r3);
        r1 = r1 + 1;
        if (new File(r4.getAbsolutePath()).exists() == true) goto L3;
        return r4;
    }

    @NotNull
    public abstract ArrayList<Integer> j();

    @NotNull
    public abstract String k();

    @Nullable
    public final Function1<String, Unit> l() {
        return this.j;
    }

    @NotNull
    public final com.yy.hiyo.camera.album.interfaces.a m() {
        return this.o;
    }

    public final void o(int r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.k = null;
        if (ContextKt.U(this, r2) == false) goto L5;
        r3.invoke(Boolean.TRUE);
        return;
    L5:
        this.l = true;
        this.k = r3;
        androidx.core.app.b.g(this, new String[]{ContextKt.H(this, r2)}, this.n);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int r8, int r9, @Nullable Intent r10) {
        super.onActivityResult(r8, r9, r10);
        if (r8 != 1000) goto L21;
        if (r9 != (-1)) goto L21;
        if (r10 == null) goto L21;
        if (r10.getData() == null) goto L18;
        Uri r11 = r10.getData();
        Intrinsics.e(r11);
        if (t(r11) == false) goto L18;
        if (Intrinsics.c(r10.getDataString(), ContextKt.l(this).n()) == false) goto L14;
        ContextKt.i0(this, R.string.sd_card_usb_same, 0, 2, null);
        return;
    L14:
        y(r10);
        Function1<? super Boolean, Unit> r12 = q;
        if (r12 == null) goto L17;
    L16:
        r12.invoke(Boolean.TRUE);
    L17:
        q = null;
        return;
    L18:
        ContextKt.i0(this, R.string.wrong_root_selected, 0, 2, null);
        Intent r13 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
    L19:
        startActivityForResult(r13, r8);
        return;
    L21:
        if (r8 != 1001) goto L47;
        if (r9 != (-1)) goto L48;
        if (r10 != null) goto L25;
        return;
    L25:
        if (r10.getData() == null) goto L44;
        Uri r14 = r10.getData();
        Intrinsics.e(r14);
        if (s(r14) == false) goto L44;
        if (Intrinsics.c(r10.getDataString(), ContextKt.l(this).w()) == false) goto L35;
        Function1<? super Boolean, Unit> r15 = q;
        if (r15 == null) goto L33;
        r15.invoke(Boolean.FALSE);
    L33:
        ContextKt.i0(this, R.string.sd_card_usb_same, 0, 2, null);
        return;
    L35:
        String r16 = r10.getDataString();
        if (r16 == null) goto L38;
        ContextKt.l(this).G(r16);
    L38:
        ContextKt.l(this).E(h.h1(h.W0(h.A0(ContextKt.l(this).n(), "%3A"), '/', null, 2, null), new char[]{'/'}));
        Context_storageKt.F(this);
        Uri r17 = r10.getData();
        if (r17 == null) goto L41;
        getApplicationContext().getContentResolver().takePersistableUriPermission(r17, 3);
    L41:
        r12 = q;
        if (r12 == null) goto L17;
    L44:
        ContextKt.i0(this, R.string.wrong_root_selected_usb, 0, 2, null);
        r13 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        goto L19
    L48:
        return;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isTaskRoot() == true) goto L5;
        v();
        new Handler().postDelayed(new com.yy.hiyo.camera.album.activities.b(this), 20);
        return;
    L5:
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r1) {
        super.onCreate(r1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        q = null;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem r4) {
        Intrinsics.checkNotNullParameter(r4, "item");
        if (r4.getItemId() != 16908332) goto L11;
        if (isTaskRoot() == true) goto L7;
        v();
        new Handler().postDelayed(new com.yy.hiyo.camera.album.activities.a(this), 20);
        return true;
    L7:
        finish();
        return true;
    L11:
        return super.onOptionsItemSelected(r4);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int r2, @NotNull String[] r3, @NotNull int[] r4) {
        Intrinsics.checkNotNullParameter(r3, "permissions");
        Intrinsics.checkNotNullParameter(r4, "grantResults");
        super.onRequestPermissionsResult(r2, r3, r4);
        boolean r5 = false;
        this.l = false;
        if (r2 == this.n) goto L5;
        return;
    L5:
        if (r4.length != 0) goto L7;
        boolean r6 = true;
    L9:
        if ((!r6) == false) goto L18;
        Function1<? super Boolean, Unit> r7 = this.k;
        if (r7 != null) goto L13;
        return;
    L13:
        if (r4[0] != 0) goto L15;
        r5 = true;
    L15:
        r7.invoke(Boolean.valueOf(r5));
        return;
    L18:
        return;
    L7:
        r6 = false;
        goto L9
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        D(this, 0, 1, null);
        I();
        H(this, 0, 1, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.k = null;
    }

    public final boolean p(@NotNull String r6, @NotNull Function1<? super Boolean, Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "path");
        Intrinsics.checkNotNullParameter(r7, "callback");
        String r0 = getPackageName();
        Intrinsics.checkNotNullExpressionValue(r0, "packageName");
        if (h.P(r0, "com.simplemobiletools", false, 2, null) == true) goto L6;
    L4:
        r7.invoke(Boolean.TRUE);
        return false;
    L6:
        if (ActivityKt.H(this, r6) == false) goto L8;
    L9:
        q = r7;
        return true;
    L8:
        if (ActivityKt.G(this, r6) == false) goto L4;
        goto L4
    }

    public final void z(@Nullable Function1<? super String, Unit> r1) {
        this.j = r1;
    }
}
