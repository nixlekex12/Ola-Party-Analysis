package com.yy.hiyo.camera.album.dialog;

import android.app.Activity;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Point;
import android.media.ExifInterface;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.MyTextView;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PropertiesDialog {
    private com.yy.hiyo.camera.databinding.j a;
    private ViewGroup b;
    private Resources c;
    private Activity d;

    /* JADX INFO: renamed from: com.yy.hiyo.camera.album.dialog.PropertiesDialog$15, reason: invalid class name */
    @SourceDebugExtension
    final class AnonymousClass15 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ boolean $countHiddenItems;
        final /* synthetic */ ArrayList<com.yy.hiyo.camera.album.models.b> $fileDirItems;
        final /* synthetic */ PropertiesDialog this$0;

        AnonymousClass15(ArrayList<com.yy.hiyo.camera.album.models.b> r1, Activity r2, boolean r3, PropertiesDialog r4) {
            this.$fileDirItems = r1;
            this.$activity = r2;
            this.$countHiddenItems = r3;
            this.this$0 = r4;
            super(0);
        }

        public static /* synthetic */ void a(PropertiesDialog r0, String r1, int r2) {
            invoke$lambda$2(r0, r1, r2);
        }

        private static final void invoke$lambda$2(PropertiesDialog r4, String r5, int r6) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$size");
            com.yy.hiyo.camera.databinding.j r0 = PropertiesDialog.c(r4);
            com.yy.hiyo.camera.databinding.j r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("binding");
            r0 = null;
        L5:
            ((MyTextView) r0.b().findViewById(R.id.properties_size).findViewById(R.id.property_value)).setText(r5);
            com.yy.hiyo.camera.databinding.j r7 = PropertiesDialog.c(r4);
            if (r7 != null) goto L8;
            Intrinsics.x("binding");
        L9:
            ((MyTextView) r1.b().findViewById(R.id.properties_file_count).findViewById(R.id.property_value)).setText(String.valueOf(r6));
            return;
        L8:
            r1 = r7;
            goto L9
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ArrayList<com.yy.hiyo.camera.album.models.b> r0 = this.$fileDirItems;
            boolean r1 = this.$countHiddenItems;
            ArrayList r2 = new ArrayList(kotlin.collections.r.w(r0, 10));
            Iterator<T> r3 = r0.iterator();
        L4:
            if (r3.hasNext() == false) goto L6;
            r2.add(Integer.valueOf(((com.yy.hiyo.camera.album.models.b) r3.next()).r(r1)));
            goto L4
        L6:
            final int r4 = kotlin.collections.r.L0(r2);
            ArrayList<com.yy.hiyo.camera.album.models.b> r5 = this.$fileDirItems;
            boolean r6 = this.$countHiddenItems;
            ArrayList r7 = new ArrayList(kotlin.collections.r.w(r5, 10));
            Iterator<T> r8 = r5.iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            r7.add(Long.valueOf(((com.yy.hiyo.camera.album.models.b) r8.next()).s(r6)));
            goto L8
        L10:
            final String r9 = com.yy.hiyo.camera.base.ablum.extensions.a.b(kotlin.collections.r.M0(r7));
            Activity r10 = this.$activity;
            final PropertiesDialog r11 = this.this$0;
            r10.runOnUiThread(new o(r11, r9, r4));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.album.dialog.PropertiesDialog$2, reason: invalid class name */
    static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ boolean $countHiddenItems;
        final /* synthetic */ com.yy.hiyo.camera.album.models.b $fileDirItem;
        final /* synthetic */ String $path;
        final /* synthetic */ PropertiesDialog this$0;

        AnonymousClass2(com.yy.hiyo.camera.album.models.b r1, boolean r2, Activity r3, String r4, PropertiesDialog r5) {
            this.$fileDirItem = r1;
            this.$countHiddenItems = r2;
            this.$activity = r3;
            this.$path = r4;
            this.this$0 = r5;
            super(0);
        }

        public static /* synthetic */ void a(PropertiesDialog r0, String r1, com.yy.hiyo.camera.album.models.b r2, int r3) {
            invoke$lambda$0(r0, r1, r2, r3);
        }

        public static /* synthetic */ void b(PropertiesDialog r0, float[] r1) {
            invoke$lambda$2(r0, r1);
        }

        public static /* synthetic */ void c(PropertiesDialog r0, double r1) {
            invoke$lambda$3(r0, r1);
        }

        private static final void invoke$lambda$0(PropertiesDialog r4, String r5, com.yy.hiyo.camera.album.models.b r6, int r7) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$size");
            Intrinsics.checkNotNullParameter(r6, "$fileDirItem");
            com.yy.hiyo.camera.databinding.j r0 = PropertiesDialog.c(r4);
            com.yy.hiyo.camera.databinding.j r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("binding");
            r0 = null;
        L5:
            ((MyTextView) r0.b().findViewById(R.id.properties_size).findViewById(R.id.property_value)).setText(r5);
            if (r6.w() == false) goto L13;
            com.yy.hiyo.camera.databinding.j r8 = PropertiesDialog.c(r4);
            if (r8 != null) goto L10;
            Intrinsics.x("binding");
        L11:
            ((MyTextView) r1.b().findViewById(R.id.properties_file_count).findViewById(R.id.property_value)).setText(String.valueOf(r7));
            return;
        L10:
            r1 = r8;
            goto L11
        }

        private static final void invoke$lambda$2(PropertiesDialog r7, float[] r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            Intrinsics.checkNotNullParameter(r8, "$latLon");
            PropertiesDialog.g(r7, R.string.gps_coordinates, r8[0] + ", " + r8[1], 0, 4, null);
        }

        private static final void invoke$lambda$3(PropertiesDialog r7, double r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            StringBuilder r0 = new StringBuilder();
            r0.append(r8);
            r0.append('m');
            PropertiesDialog.g(r7, R.string.altitude, r0.toString(), 0, 4, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final int r0 = this.$fileDirItem.r(this.$countHiddenItems);
            final String r1 = com.yy.hiyo.camera.base.ablum.extensions.a.b(this.$fileDirItem.s(this.$countHiddenItems));
            Activity r2 = this.$activity;
            final PropertiesDialog r3 = this.this$0;
            final com.yy.hiyo.camera.album.models.b r4 = this.$fileDirItem;
            r2.runOnUiThread(new p(r3, r1, r4, r0));
            if (this.$fileDirItem.w() == true) goto L40;
            boolean r7 = true;
            Cursor r5 = this.$activity.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"date_modified"}, "_data = ?", new String[]{this.$path}, null);
            if (r5 == null) goto L26;
            PropertiesDialog r6 = this.this$0;
            Activity r8 = this.$activity;
            com.yy.hiyo.camera.album.models.b r9 = this.$fileDirItem;
        L21:
            th = move-exception;
            throw th;     // Catch: Throwable -> L23
        L23:
            th = move-exception;
            kotlin.io.b.a(r5, th);
            throw th;
        L9:
            if (r5.moveToFirst() == false) goto L15;
            long r10 = com.yy.hiyo.camera.album.extensions.t.b(r5, "date_modified") * 1000;     // Catch: Throwable -> L21
            com.yy.hiyo.camera.databinding.j r11 = PropertiesDialog.c(r6);     // Catch: Throwable -> L21
            if (r11 != null) goto L13;
            Intrinsics.x("binding");     // Catch: Throwable -> L21
            r11 = null;
        L13:
            YYScrollView r12 = r11.b();     // Catch: Throwable -> L21
            Intrinsics.checkNotNullExpressionValue(r12, "binding.root");     // Catch: Throwable -> L21
        L14:
            PropertiesDialog.d(r6, r8, r12, r10);     // Catch: Throwable -> L21
            Unit r13 = Unit.a;     // Catch: Throwable -> L21
            kotlin.io.b.a(r5, null);
            goto L26
        L15:
            com.yy.hiyo.camera.databinding.j r14 = PropertiesDialog.c(r6);     // Catch: Throwable -> L21
            if (r14 != null) goto L18;
            Intrinsics.x("binding");     // Catch: Throwable -> L21
            r14 = null;
        L18:
            r12 = r14.b();     // Catch: Throwable -> L21
            Intrinsics.checkNotNullExpressionValue(r12, "binding.root");     // Catch: Throwable -> L21
            r10 = r9.i();     // Catch: Throwable -> L21
        L26:
            ExifInterface r15 = new ExifInterface(this.$fileDirItem.q());
            final float[] r16 = new float[2];
            if (r15.getLatLong(r16) == false) goto L29;
            Activity r17 = this.$activity;
            final PropertiesDialog r18 = this.this$0;
            r17.runOnUiThread(new q(r18, r16));
        L29:
            final double r19 = r15.getAltitude(0.0d);
            if (r19 == 0.0d) goto L33;
            r7 = false;
        L33:
            if (r7 == true) goto L41;
            Activity r20 = this.$activity;
            final PropertiesDialog r21 = this.this$0;
            r20.runOnUiThread(new r(r21, r19));
            return;
        L41:
            return;
        }
    }

    public PropertiesDialog() {
    }

    public PropertiesDialog(@NotNull Activity r20, @NotNull String r21, boolean r22) {
        Intrinsics.checkNotNullParameter(r20, "activity");
        Intrinsics.checkNotNullParameter(r21, "path");
        this();
        if (new File(r21).exists() == true) goto L64;
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = r20.getString(R.string.source_file_doesnt_exist);
        Intrinsics.checkNotNullExpressionValue(r1, "activity.getString(R.str…source_file_doesnt_exist)");
        String r2 = String.format(r1, Arrays.copyOf(new Object[]{r21}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "format(format, *args)");
        ContextKt.j0(r20, r2, 0, 2, null);
        return;
    L64:
        LayoutInflater r3 = LayoutInflater.from(r20);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L8
        com.yy.hiyo.camera.databinding.j r4 = com.yy.hiyo.camera.databinding.j.c(r3);     // Catch: Exception -> L8
    L10:
        this.a = r4;
        this.d = r20;
        Resources r5 = r20.getResources();
        Intrinsics.checkNotNullExpressionValue(r5, "activity.resources");
        this.c = r5;
        com.yy.hiyo.camera.databinding.j r6 = this.a;
        if (r6 != null) goto L13;
        Intrinsics.x("binding");
        r6 = null;
    L13:
        YYLinearLayout r7 = r6.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.propertiesHolder");
        this.b = r7;
        com.yy.hiyo.camera.album.models.b r8 = new com.yy.hiyo.camera.album.models.b(r21, com.yy.hiyo.camera.album.extensions.c0.o(r21), new File(r21).isDirectory(), 0, 0, new File(r21).lastModified());
        g(this, R.string.name, r8.o(), 0, 4, null);
        g(this, R.string.path, r8.p(), 0, 4, null);
        f(R.string.size, "…", R.id.properties_size);
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new AnonymousClass2(r8, r22, r20, r21, this));
        if (r8.w() == false) goto L17;
        g(this, R.string.direct_children_count, String.valueOf(r8.f(r22)), 0, 4, null);
        f(R.string.files_count, "…", R.id.properties_file_count);
    L51:
        if (r8.w() == false) goto L53;
        g(this, R.string.last_modified, com.yy.hiyo.camera.base.ablum.extensions.a.a(r8.i(), r20), 0, 4, null);
    L55:
        androidx.appcompat.app.b r10 = new androidx.appcompat.app.b.a(r20).setPositiveButton(R.string.ok, null).create();
        com.yy.hiyo.camera.databinding.j r9 = this.a;
        if (r9 != null) goto L58;
        Intrinsics.x("binding");
        r9 = null;
    L58:
        YYScrollView r11 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r11, "binding.root");
        Intrinsics.checkNotNullExpressionValue(r10, "this");
        ActivityKt.V(r20, r11, r10, R.string.properties, null, null, 24, null);
        return;
    L53:
        f(R.string.last_modified, "…", R.id.properties_last_modified);
        e(r21, r20);     // Catch: FileNotFoundException -> L60
    L60:
        ContextKt.i0(r20, R.string.unknown_error_occurred, 0, 2, null);
        return;
    L17:
        if (com.yy.hiyo.camera.album.extensions.c0.z(r8.q()) == false) goto L23;
        Point r12 = r8.t(r20);
        if (r12 == null) goto L51;
        int r13 = R.string.resolution;
        String r14 = com.yy.hiyo.camera.album.extensions.a0.a(r12);
    L21:
        g(this, r13, r14, 0, 4, null);
        goto L51
    L23:
        if (com.yy.hiyo.camera.album.extensions.c0.w(r8.q()) == false) goto L37;
        String r15 = r8.g();
        if (r15 == null) goto L27;
        g(this, R.string.duration, r15, 0, 4, null);
    L27:
        String r16 = r8.v();
        if (r16 == null) goto L30;
        g(this, R.string.song_title, r16, 0, 4, null);
    L30:
        String r17 = r8.c();
        if (r17 == null) goto L33;
        g(this, R.string.artist, r17, 0, 4, null);
    L33:
        r14 = r8.b();
        if (r14 == null) goto L51;
    L35:
        r13 = R.string.album;
        goto L21
    L37:
        if (com.yy.hiyo.camera.album.extensions.c0.H(r8.q()) == false) goto L51;
        String r18 = r8.g();
        if (r18 == null) goto L41;
        g(this, R.string.duration, r18, 0, 4, null);
    L41:
        Point r19 = r8.t(r20);
        if (r19 == null) goto L44;
        g(this, R.string.resolution, com.yy.hiyo.camera.album.extensions.a0.a(r19), 0, 4, null);
    L44:
        String r23 = r8.c();
        if (r23 == null) goto L47;
        g(this, R.string.artist, r23, 0, 4, null);
    L47:
        r14 = r8.b();
        if (r14 == null) goto L51;
    L8:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r20, e);
        LayoutInflater r24 = LayoutInflater.from(r20);
        Intrinsics.checkNotNullExpressionValue(r24, "from(context)");
        r4 = com.yy.hiyo.camera.databinding.j.c(r24);
        goto L10
    }

    public /* synthetic */ PropertiesDialog(Activity r1, String r2, boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ boolean a(PropertiesDialog r0, com.yy.hiyo.camera.databinding.t r1, View r2) {
        return h(r0, r1, r2);
    }

    public static /* synthetic */ void b(View r0, long r1, Activity r3) {
        j(r0, r1, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.j c(PropertiesDialog r0) {
        return r0.a;
    }

    public static final /* synthetic */ void d(PropertiesDialog r0, Activity r1, View r2, long r3) {
        r0.i(r1, r2, r3);
    }

    private final void e(String r16, Activity r17) {
        ExifInterface r0 = new ExifInterface(r16);
        String r3 = com.yy.hiyo.camera.album.extensions.w.b(r0, r17);
        boolean r7 = true;
        if (r3.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        g(this, R.string.date_taken, r3, 0, 4, null);
    L8:
        String r11 = com.yy.hiyo.camera.album.extensions.w.a(r0);
        if (r11.length() <= 0) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L14;
        g(this, R.string.camera, r11, 0, 4, null);
    L14:
        String r4 = com.yy.hiyo.camera.album.extensions.w.c(r0);
        if (r4.length() > 0) goto L18;
        r7 = false;
    L18:
        if (r7 == false) goto L21;
        g(this, R.string.exif, r4, 0, 4, null);
        return;
    L21:
        return;
    L11:
        r2 = false;
        goto L12
    L5:
        r1 = false;
        goto L6
    }

    private final void f(int r6, String r7, int r8) {
        if (r7 != null) goto L5;
        return;
    L5:
        Activity r1 = this.d;
        com.yy.hiyo.camera.databinding.j r2 = null;
        if (r1 != null) goto L23;
        Intrinsics.x("mActivity");
        r1 = null;
    L23:
        LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L10
        final com.yy.hiyo.camera.databinding.t r0 = com.yy.hiyo.camera.databinding.t.c(r3);     // Catch: Exception -> L10
    L12:
        MyTextView r4 = r0.b;
        Resources r5 = this.c;
        if (r5 != null) goto L15;
        Intrinsics.x("mResources");
        r5 = null;
    L15:
        r4.setText(r5.getString(r6));
        r0.c.setText(r7);
        com.yy.hiyo.camera.databinding.j r9 = this.a;
        if (r9 != null) goto L18;
        Intrinsics.x("binding");
    L19:
        r2.b.addView(r0.b());
        r0.c.setOnLongClickListener(new m(this, r0));
        if (r8 == 0) goto L25;
        r0.b().setId(r8);
        return;
    L25:
        return;
    L18:
        r2 = r9;
    L10:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r10 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r0 = com.yy.hiyo.camera.databinding.t.c(r10);
        goto L12
    }

    static /* synthetic */ void g(PropertiesDialog r0, int r1, String r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        r0.f(r1, r2, r3);
    }

    private static final boolean h(PropertiesDialog r0, com.yy.hiyo.camera.databinding.t r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$this_apply");
        Activity r3 = r0.d;
        if (r3 != null) goto L5;
        Intrinsics.x("mActivity");
        r3 = null;
    L5:
        MyTextView r4 = r1.c;
        Intrinsics.checkNotNullExpressionValue(r4, "propertyValue");
        ActivityKt.h(r3, com.yy.hiyo.camera.album.extensions.d0.a(r4));
        return true;
    }

    private final void i(final Activity r2, final View r3, final long r4) {
        r2.runOnUiThread(new n(r3, r4, r2));
    }

    private static final void j(View r1, long r2, Activity r4) {
        Intrinsics.checkNotNullParameter(r1, "$view");
        Intrinsics.checkNotNullParameter(r4, "$activity");
        ((MyTextView) r1.findViewById(R.id.properties_last_modified).findViewById(R.id.property_value)).setText(com.yy.hiyo.camera.base.ablum.extensions.a.a(r2, r4));
    }
}
