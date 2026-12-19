package com.yy.hiyo.camera.album.asynctasks;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.provider.MediaStore;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.xiaomi.push.service.k0;
import com.xiaomi.push.service.m0;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.t;
import com.yy.hiyo.camera.album.extensions.y;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class CopyMoveTask extends AsyncTask<Pair<? extends ArrayList<com.yy.hiyo.camera.album.models.b>, ? extends String>, Void, Boolean> {

    @NotNull
    private final BaseSimpleActivity a;
    private final boolean b;
    private final boolean c;

    @NotNull
    private final LinkedHashMap<String, Integer> d;
    private final boolean e;
    private final long f;
    private final long g;

    @Nullable
    private WeakReference<com.yy.hiyo.camera.album.interfaces.a> h;

    @NotNull
    private ArrayList<com.yy.hiyo.camera.album.models.b> i;

    @NotNull
    private LinkedHashMap<String, androidx.documentfile.provider.a> j;

    @NotNull
    private ArrayList<com.yy.hiyo.camera.album.models.b> k;
    private int l;

    @NotNull
    private String m;

    @NotNull
    private NotificationManager n;

    @NotNull
    private NotificationCompat.d o;

    @NotNull
    private String p;
    private long q;
    private int r;
    private int s;
    private boolean t;

    @NotNull
    private Handler u;

    public CopyMoveTask(@NotNull BaseSimpleActivity r2, boolean r3, boolean r4, @NotNull LinkedHashMap<String, Integer> r5, @NotNull com.yy.hiyo.camera.album.interfaces.a r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r5, "conflictResolutions");
        Intrinsics.checkNotNullParameter(r6, "listener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = 3000;
        this.g = 500;
        this.i = new ArrayList();
        this.j = new LinkedHashMap();
        this.k = new ArrayList();
        this.m = "";
        this.p = "";
        this.u = new Handler();
        this.h = new WeakReference(r6);
        Object r8 = r2.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.f(r8, "null cannot be cast to non-null type android.app.NotificationManager");
        this.n = (NotificationManager) r8;
        this.o = new NotificationCompat.d(r2);
    }

    public static /* synthetic */ void a(CopyMoveTask r0) {
        h(r0);
    }

    public static /* synthetic */ void b(CopyMoveTask r0) {
        l(r0);
    }

    private final void c(com.yy.hiyo.camera.album.models.b r2, com.yy.hiyo.camera.album.models.b r3) {
        if (r2.w() == false) goto L5;
        d(r2, r3.q());
        return;
    L5:
        e(r2, r3);
    }

    private final void d(com.yy.hiyo.camera.album.models.b r20, String r21) {
        int r3 = 0;
        if (ActivityKt.i(this.a, r21) == true) goto L6;
        d0 r2 = d0.a;
        String r4 = this.a.getString(R.string.could_not_create_folder);
        Intrinsics.checkNotNullExpressionValue(r4, "activity.getString(R.str….could_not_create_folder)");
        String r1 = String.format(r4, Arrays.copyOf(new Object[]{r21}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(format, *args)");
        ContextKt.f0(this.a, r1, 0, 2, null);
        return;
    L6:
        String[] r5 = new File(r20.q()).list();
        Intrinsics.checkNotNullExpressionValue(r5, "children");
        int r6 = r5.length;
    L7:
        if (r3 >= r6) goto L13;
        String r7 = r5[r3];
        String r9 = r21 + '/' + r7;
        if (new File(r9).exists() == true) goto L12;
        File r8 = new File(r20.q(), r7);
        c(y.i(r8), new com.yy.hiyo.camera.album.models.b(r9, c0.o(r9), r8.isDirectory(), 0, 0, 0, 56, null));
    L12:
        r3 = r3 + 1;
        goto L7
    L13:
        this.i.add(r20);
    }

    private final void e(com.yy.hiyo.camera.album.models.b r13, com.yy.hiyo.camera.album.models.b r14) {
        if (this.c == true) goto L5;
    L8:
        String r0 = r14.p();
        FileInputStream r4 = null;
        if (ActivityKt.i(this.a, r0) == true) goto L11;
        d0 r15 = d0.a;
        String r16 = this.a.getString(R.string.could_not_create_folder);
        Intrinsics.checkNotNullExpressionValue(r16, "activity.getString(R.str….could_not_create_folder)");
        String r17 = String.format(r16, Arrays.copyOf(new Object[]{r0}, 1));
        Intrinsics.checkNotNullExpressionValue(r17, "format(format, *args)");
        ContextKt.f0(this.a, r17, 0, 2, null);
    L6:
        this.q += r13.u();
        return;
    L11:
        this.p = r13.o();
    L48:
        e = e;
        OutputStream r1 = null;
        FileInputStream r2 = null;
    L50:
        ContextKt.e0(this.a, e, 0, 2, null);     // Catch: Throwable -> L56
        if (r2 == null) goto L53;
        r2.close();
    L53:
        if (r1 == null) goto L72;
    L39:
        r1.close();
        return;
    L72:
        return;
    L56:
        th = th;
        r4 = r2;
    L58:
        if (r4 == null) goto L60;
        r4.close();
    L60:
        if (r1 == null) goto L62;
        r1.close();
    L62:
        throw th;
    L46:
        th = th;
        r1 = null;
        goto L58
    L13:
        if (this.j.containsKey(r0) == false) goto L15;
    L17:
        r1 = ActivityKt.y(this.a, r14.q(), c0.r(r13.q()), this.j.get(r0));     // Catch: Throwable -> L46 Exception -> L48
    L68:
        r2 = ActivityKt.v(this.a, r13.q());     // Catch: Throwable -> L42 Exception -> L44
        long r5 = 0;
        byte[] r7 = new byte[Segment.SIZE];     // Catch: Exception -> L40 Throwable -> L56
    L21:
        int r8 = r2.read(r7);     // Catch: Exception -> L40 Throwable -> L56
        if (r8 < 0) goto L24;
        Intrinsics.e(r1);     // Catch: Exception -> L40 Throwable -> L56
        r1.write(r7, 0, r8);     // Catch: Exception -> L40 Throwable -> L56
        long r9 = r8;
        r5 = r5 + r9;     // Catch: Exception -> L40 Throwable -> L56
        this.q += r9;     // Catch: Exception -> L40 Throwable -> L56
        goto L21
    L24:
        if (r1 == null) goto L27;
        r1.flush();     // Catch: Exception -> L40 Throwable -> L56
    L27:
        if (r13.u() == r5) goto L29;
    L36:
        if (r2 == null) goto L38;
        r2.close();
    L38:
        if (r1 != null) goto L39;
        return;
    L29:
        if (new File(r14.q()).exists() == false) goto L36;
        this.i.add(r13);     // Catch: Exception -> L40 Throwable -> L56
        if (ContextKt.l(this.a).h() == false) goto L33;
        f(r13.q(), r14.q());     // Catch: Exception -> L40 Throwable -> L56
        new File(r14.q()).setLastModified(new File(r13.q()).lastModified());     // Catch: Exception -> L40 Throwable -> L56
    L33:
        Context_storageKt.z(this.a, r14.q(), null, 2, null);     // Catch: Exception -> L40 Throwable -> L56
        if (this.b == true) goto L36;
        Context_storageKt.b(this.a, r13.q());     // Catch: Exception -> L40 Throwable -> L56
    L40:
        e = e;
        goto L50
    L44:
        e = e;
        r2 = null;
    L42:
        th = th;
        goto L58
    L15:
        if (Context_storageKt.s(this.a, r14.q()) == false) goto L17;
        this.j.put(r0, Context_storageKt.c(this.a, r0));     // Catch: Throwable -> L46 Exception -> L48
        goto L17
    L5:
        if (c0.B(r13.q()) == true) goto L8;
        goto L6
    }

    private final void f(String r12, String r13) {
        Uri r8 = MediaStore.Files.getContentUri("external");
        ContentResolver r2 = this.a.getApplicationContext().getContentResolver();
        Cursor r3 = r2.query(r8, new String[]{"datetaken", "date_modified"}, "_data = ?", new String[]{r12}, null);
        if (r3 != null) goto L16;
        return;
    L16:
    L10:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        kotlin.io.b.a(r3, th);
        throw th;
    L6:
        if (r3.moveToFirst() == false) goto L8;
        long r4 = t.b(r3, "datetaken");     // Catch: Throwable -> L10
        int r6 = t.a(r3, "date_modified");     // Catch: Throwable -> L10
        ContentValues r7 = new ContentValues();     // Catch: Throwable -> L10
        r7.put("datetaken", Long.valueOf(r4));     // Catch: Throwable -> L10
        r7.put("date_modified", Integer.valueOf(r6));     // Catch: Throwable -> L10
        this.a.getApplicationContext().getContentResolver().update(r8, r7, "_data = ?", new String[]{r13});     // Catch: Throwable -> L10
    L8:
        Unit r14 = Unit.a;     // Catch: Throwable -> L10
        kotlin.io.b.a(r3, null);
    }

    private static final void h(CopyMoveTask r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
        r1.k();
    }

    private final void i() {
        BaseSimpleActivity r0 = this.a;
        if (this.b == false) goto L5;
        int r1 = R.string.copying;
    L6:
        String r2 = r0.getString(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "activity.getString(if (c…ing else R.string.moving)");
        if (com.yy.hiyo.camera.base.ablum.helpers.b.l() == false) goto L9;
        NotificationChannel r3 = new NotificationChannel("Copy/Move", r2, 2);
        m0.a(r3, false);
        k0.a(r3, false);
        androidx.browser.trusted.c.a(this.n, r3);
    L9:
        this.o.r(r2).I(R.drawable.ic_copy).n("Copy/Move");
        return;
    L5:
        r1 = R.string.moving;
        goto L6
    }

    private final void k() {
        if (this.t == false) goto L6;
        this.n.cancel(this.s);
        cancel(true);
        return;
    L6:
        NotificationCompat.d r0 = this.o;
        r0.q(this.p);
        r0.G(this.r, (int) (this.q / ((long) 1000)), false);
        this.n.notify(this.s, r0.b());
        this.u.removeCallbacksAndMessages(null);
        this.u.postDelayed(new b(this), this.g);
    }

    private static final void l(CopyMoveTask r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        r5.k();
        if ((r5.q / ((long) 1000)) <= r5.r) goto L6;
        r5.t = true;
        return;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Boolean doInBackground(Pair<? extends ArrayList<com.yy.hiyo.camera.album.models.b>, ? extends String>[] r1) {
        return g(r1);
    }

    @Nullable
    protected Boolean g(@NotNull Pair<? extends ArrayList<com.yy.hiyo.camera.album.models.b>, String>... r21) {
        Intrinsics.checkNotNullParameter(r21, "params");
        if (r21.length != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L8;
        Pair<? extends ArrayList<com.yy.hiyo.camera.album.models.b>, String> r0 = r21[0];
        ArrayList<com.yy.hiyo.camera.album.models.b> r3 = r0.getFirst();
        Intrinsics.e(r3);
        this.k = r3;
        String r1 = r0.getSecond();
        Intrinsics.e(r1);
        this.m = r1;
        this.l = this.k.size();
        long r7 = 1000;
        this.s = (int) (System.currentTimeMillis() / r7);
        this.r = 0;
        Iterator<com.yy.hiyo.camera.album.models.b> r4 = this.k.iterator();
    L11:
        if (r4.hasNext() == false) goto L19;
        com.yy.hiyo.camera.album.models.b r5 = r4.next();
        if (r5.u() != 0) goto L15;
        r5.y(r5.s(this.e));
    L15:
        String r6 = this.m + '/' + r5.o();
        boolean r8 = new File(r6).exists();
        if (com.yy.hiyo.camera.base.ablum.helpers.b.e(this.d, r6) != 1) goto L18;
        if (r8 == true) goto L11;
    L18:
        this.r += (int) (r5.u() / r7);
        goto L11
    L19:
        this.u.postDelayed(new a(this), this.f);
        Iterator<com.yy.hiyo.camera.album.models.b> r9 = this.k.iterator();
    L21:
        if (r9.hasNext() == false) goto L46;
        com.yy.hiyo.camera.album.models.b r10 = r9.next();
        String r11 = this.m + '/' + r10.o();     // Catch: Exception -> L42
        com.yy.hiyo.camera.album.models.b r12 = new com.yy.hiyo.camera.album.models.b(r11, c0.o(r11), r10.w(), 0, 0, 0, 56, null);     // Catch: Exception -> L42
        if (new File(r11).exists() == false) goto L38;
        int r13 = com.yy.hiyo.camera.base.ablum.helpers.b.e(this.d, r11);     // Catch: Exception -> L42
        if (r13 != 1) goto L27;
        this.l--;     // Catch: Exception -> L42
        goto L21
    L27:
        if (r13 == 2) goto L33;
        if (r13 != 4) goto L38;
        File r14 = this.a.i(new File(r12.q()));     // Catch: Exception -> L42
        String r15 = r14.getPath();     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r15, "newFile.path");     // Catch: Exception -> L42
        String r16 = r14.getName();     // Catch: Exception -> L42
        Intrinsics.checkNotNullExpressionValue(r16, "newFile.name");     // Catch: Exception -> L42
        com.yy.hiyo.camera.album.models.b r17 = new com.yy.hiyo.camera.album.models.b(r15, r16, r14.isDirectory(), 0, 0, 0, 56, null);     // Catch: Exception -> L42
    L40:
        Intrinsics.checkNotNullExpressionValue(r10, "file");     // Catch: Exception -> L42
        c(r10, r17);     // Catch: Exception -> L42
        goto L21
    L33:
        if (new File(r11).exists() == false) goto L35;
        boolean r18 = new File(r11).isDirectory();     // Catch: Exception -> L42
    L36:
        r12.x(r18);     // Catch: Exception -> L42
        com.yy.hiyo.camera.album.models.b r19 = r12;
        ActivityKt.l(this.a, r19, true, null, 4, null);     // Catch: Exception -> L42
    L39:
        r17 = r19;
        goto L40
    L35:
        androidx.documentfile.provider.a r20 = Context_storageKt.k(this.a, r11);     // Catch: Exception -> L42
        Intrinsics.e(r20);     // Catch: Exception -> L42
        r18 = r20.i();     // Catch: Exception -> L42
    L38:
        r19 = r12;
    L42:
        e = move-exception;
        ContextKt.j0(this.a, e.toString(), 0, 2, null);
        return Boolean.FALSE;
    L46:
        if (this.b == true) goto L49;
        ActivityKt.o(this.a, this.i, false, AnonymousClass2.INSTANCE, 2, null);
    L49:
        return Boolean.TRUE;
    L8:
        return Boolean.FALSE;
    L5:
        r2 = false;
        goto L6
    }

    protected void j(boolean r4) {
        if (this.a.isFinishing() == false) goto L5;
        return;
    L5:
        if (this.a.isDestroyed() == true) goto L23;
        this.u.removeCallbacksAndMessages(null);
        this.n.cancel(this.s);
        WeakReference<com.yy.hiyo.camera.album.interfaces.a> r0 = this.h;
        if (r0 == null) goto L21;
        com.yy.hiyo.camera.album.interfaces.a r1 = r0.get();
        if (r1 == null) goto L24;
        if (r4 == false) goto L18;
        boolean r5 = this.b;
        if (this.i.size() < this.l) goto L16;
        boolean r2 = true;
    L17:
        r1.a(r5, r2, this.m);
        return;
    L16:
        r2 = false;
        goto L17
    L18:
        r1.b();
        return;
    L24:
        return;
    L21:
        return;
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Boolean r1) {
        j(r1.booleanValue());
    }
}
