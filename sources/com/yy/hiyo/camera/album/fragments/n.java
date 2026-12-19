package com.yy.hiyo.camera.album.fragments;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Point;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.a0;
import com.yy.hiyo.camera.album.extensions.t;
import com.yy.hiyo.camera.album.extensions.w;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class n extends Fragment {

    @Nullable
    private a h;
    private long i;
    private float j;
    private float k;
    private float l;
    private boolean m;

    public interface a {
        void d();

        void e();

        void f();
    }

    public n() {
        this.l = 100.0f;
    }

    private final String b(File r8) {
        Uri r2 = MediaStore.Files.getContentUri("external");
        String[] r5 = {r8.getAbsolutePath()};
        Context r1 = getContext();
        Intrinsics.e(r1);
        Cursor r3 = r1.getContentResolver().query(r2, new String[]{"date_modified"}, "_data = ?", r5, null);
        if (r3 != null) goto L20;
        return "";
    L20:
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        kotlin.io.b.a(r3, th);
        throw th;
    L6:
        if (r3.moveToFirst() == false) goto L9;
        long r4 = t.b(r3, "date_modified") * 1000;     // Catch: Throwable -> L13
        Context r9 = getContext();     // Catch: Throwable -> L13
        Intrinsics.e(r9);     // Catch: Throwable -> L13
    L8:
        String r10 = com.yy.hiyo.camera.base.ablum.extensions.a.a(r4, r9);     // Catch: Throwable -> L13
        kotlin.io.b.a(r3, null);
        return r10;
    L9:
        r4 = r8.lastModified();     // Catch: Throwable -> L13
        r9 = getContext();     // Catch: Throwable -> L13
        Intrinsics.e(r9);     // Catch: Throwable -> L13
        goto L8
    }

    private final String c(String r9) {
        ExifInterface r0 = new ExifInterface(r9);
        float[] r10 = new float[2];
        if (r0.getLatLong(r10) == false) goto L5;
        String r11 = r10[0] + ",  " + r10[1];
    L6:
        double r1 = r0.getAltitude(0.0d);
        if (r1 != 0.0d) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == true) goto L13;
        r11 = r11 + ",  " + r1 + 'm';
    L13:
        return kotlin.text.h.f1(kotlin.text.h.j1(r11, new char[]{','})).toString();
    L9:
        r5 = false;
        goto L10
    L5:
        r11 = "";
        goto L6
    }

    public abstract void a(boolean r1);

    @Nullable
    public final a d() {
        return this.h;
    }

    @NotNull
    public final String e(@NotNull Medium r12) {
        Intrinsics.checkNotNullParameter(r12, "medium");
        File r0 = new File(r12.getPath());
        if (r0.exists() == true) goto L6;
        return "";
    L6:
        StringBuilder r1 = new StringBuilder();
        String r2 = r0.getParent();
        Intrinsics.checkNotNullExpressionValue(r2, "file.parent");
        boolean r3 = true;
        r1.append(kotlin.text.h.h1(r2, new char[]{'/'}));
        r1.append('/');
        String r4 = r1.toString();
        ExifInterface r5 = new ExifInterface(r12.getPath());
        StringBuilder r6 = new StringBuilder();
        Context r7 = getContext();
        Intrinsics.e(r7);
        int r8 = ContextKt.m(r7).Y();
        if ((r8 & 1) == 0) goto L15;
        String r9 = r12.getName();
        if (r9.length() <= 0) goto L11;
        boolean r10 = true;
    L12:
        if (r10 == false) goto L15;
        r6.append(r9);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L15
    L11:
        r10 = false;
    L15:
        if ((r8 & 2) == 0) goto L23;
        if (r4.length() <= 0) goto L19;
        boolean r11 = true;
    L20:
        if (r11 == false) goto L23;
        r6.append(r4);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L23
    L19:
        r11 = false;
    L23:
        if ((r8 & 4) == 0) goto L31;
        String r13 = com.yy.hiyo.camera.base.ablum.extensions.a.b(r0.length());
        if (r13.length() <= 0) goto L27;
        boolean r14 = true;
    L28:
        if (r14 == false) goto L31;
        r6.append(r13);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L31
    L27:
        r14 = false;
    L31:
        if ((r8 & 8) == 0) goto L47;
        Context r15 = getContext();
        Intrinsics.e(r15);
        String r16 = r0.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r16, "file.absolutePath");
        Point r17 = ContextKt.M(r15, r16);
        if (r17 == null) goto L35;
        String r18 = a0.a(r17);
    L36:
        if (r18 != null) goto L38;
    L43:
        boolean r19 = false;
    L44:
        if (r19 == false) goto L47;
        r6.append(r18);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L47
    L38:
        if (r18.length() <= 0) goto L40;
        boolean r20 = true;
    L41:
        if (r20 != true) goto L43;
        r19 = true;
        goto L44
    L40:
        r20 = false;
        goto L41
    L35:
        r18 = null;
    L47:
        if ((r8 & 16) == 0) goto L55;
        String r21 = b(r0);
        if (r21.length() <= 0) goto L51;
        boolean r22 = true;
    L52:
        if (r22 == false) goto L55;
        r6.append(r21);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L55
    L51:
        r22 = false;
    L55:
        if ((r8 & 32) == 0) goto L63;
        Context r23 = getContext();
        Intrinsics.e(r23);
        String r24 = w.b(r5, r23);
        if (r24.length() <= 0) goto L59;
        boolean r25 = true;
    L60:
        if (r25 == false) goto L63;
        r6.append(r24);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L63
    L59:
        r25 = false;
    L63:
        if ((r8 & 64) == 0) goto L71;
        String r26 = w.a(r5);
        if (r26.length() <= 0) goto L67;
        boolean r27 = true;
    L68:
        if (r27 == false) goto L71;
        r6.append(r26);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L71
    L67:
        r27 = false;
    L71:
        if ((r8 & TJ.FLAG_FORCESSE3) == 0) goto L79;
        String r28 = w.c(r5);
        if (r28.length() <= 0) goto L75;
        boolean r29 = true;
    L76:
        if (r29 == false) goto L79;
        r6.append(r28);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
        goto L79
    L75:
        r29 = false;
    L79:
        if ((r8 & 2048) == 0) goto L86;
        String r110 = c(r12.getPath());
        if (r110.length() > 0) goto L84;
        r3 = false;
    L84:
        if (r3 == false) goto L86;
        r6.append(r110);
        Intrinsics.checkNotNullExpressionValue(r6, "append(value)");
        kotlin.text.h.i(r6);
    L86:
        String r111 = r6.toString();
        Intrinsics.checkNotNullExpressionValue(r111, "details.toString()");
        return kotlin.text.h.f1(r111).toString();
    }

    protected final void f(@NotNull MotionEvent r7) {
        Intrinsics.checkNotNullParameter(r7, "event");
        int r0 = r7.getActionMasked();
        if (r0 != 0) goto L5;
        this.i = System.currentTimeMillis();
        this.j = r7.getX();
        this.k = r7.getY();
        return;
    L5:
        if (r0 != 1) goto L7;
    L12:
        float r1 = this.j - r7.getX();
        float r2 = this.k - r7.getY();
        long r3 = System.currentTimeMillis() - this.i;
        if (this.m == false) goto L15;
    L23:
        this.m = false;
        return;
    L15:
        if (Math.abs(r2) <= Math.abs(r1)) goto L23;
        if (r2 >= (-this.l)) goto L23;
        if (r3 >= 300) goto L23;
        FragmentActivity r8 = getActivity();
        if (r8 == null) goto L23;
        r8.supportFinishAfterTransition();
        goto L23
    L7:
        if (r0 == 3) goto L12;
        if (r0 != 5) goto L28;
        this.m = true;
        return;
    }

    public final void g(@Nullable a r1) {
        this.h = r1;
    }
}
