package com.yy.hiyo.camera.album.extensions;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Point;
import android.media.AudioManager;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.camera.album.views.MyAppCompatCheckbox;
import com.yy.hiyo.camera.album.views.MyCompatRadioButton;
import com.yy.hiyo.camera.album.views.MyTextView;
import com.yy.hiyo.camera.base.ablum.databases.GalleryDatabase;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import java.io.File;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.g0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ContextKt {
    public static final int A(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (z(r1) == true) goto L7;
        return 0;
    L7:
        return C(r1).y;
    }

    public static final boolean B(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (S(r1).x >= K(r1).x) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public static final Point C(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (B(r2) == false) goto L6;
        return new Point(E(r2), S(r2).y);
    L6:
        if (z(r2) == false) goto L9;
        return new Point(S(r2).x, E(r2));
    L9:
        return new Point();
    }

    public static final int D(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (B(r1) == true) goto L7;
        return 0;
    L7:
        return C(r1).x;
    }

    public static final int E(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        int r0 = r4.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (r0 > 0) goto L7;
        return 0;
    L7:
        return r4.getResources().getDimensionPixelSize(r0);
    }

    @NotNull
    public static final String F(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return l(r1).m();
    }

    public static final int G(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (Context_storageKt.r(r1, r2) == false) goto L6;
        return 2;
    L6:
        if (Context_storageKt.q(r1, r2) == false) goto L8;
        return 3;
    L8:
        return 1;
    }

    @NotNull
    public static final String H(@NotNull Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        switch(r2) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            case 10: goto L7;
            case 11: goto L6;
            case 12: goto L5;
            default: goto L4;
        };
    L4:
        return "";
    L5:
        return "android.permission.GET_ACCOUNTS";
    L6:
        return "android.permission.WRITE_CALL_LOG";
    L7:
        return "android.permission.READ_CALL_LOG";
    L8:
        return "android.permission.CALL_PHONE";
    L9:
        return "android.permission.WRITE_CALENDAR";
    L10:
        return "android.permission.READ_CALENDAR";
    L11:
        return "android.permission.WRITE_CONTACTS";
    L12:
        return "android.permission.READ_CONTACTS";
    L13:
        return "android.permission.RECORD_AUDIO";
    L14:
        return "android.permission.CAMERA";
    L15:
        return "android.permission.WRITE_EXTERNAL_STORAGE";
    L16:
        return "android.permission.READ_EXTERNAL_STORAGE";
    }

    public static final boolean I(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.getResources().getConfiguration().orientation == 1) goto L7;
        return false;
    L7:
        return true;
    }

    @RequiresApi
    @Nullable
    public static final String J(@NotNull Context r11, @NotNull Uri r12) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "uri");
        if (Intrinsics.c(r12.getScheme(), "file") == false) goto L7;
        return r12.getPath();
    L7:
        if (W(r12) == false) goto L14;
        String r0 = DocumentsContract.getDocumentId(r12);
        Intrinsics.checkNotNullExpressionValue(r0, "id");
        if (c0.a(r0) == false) goto L44;
        Uri r5 = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(r0));
        Intrinsics.checkNotNullExpressionValue(r5, "withAppendedId(\n        …oLong()\n                )");
        String r1 = o(r11, r5, null, null, 6, null);
        if (r1 == null) goto L44;
        return r1;
    L44:
        return o(r11, r12, null, null, 6, null);
    L14:
        if (X(r12) == false) goto L20;
        String r6 = DocumentsContract.getDocumentId(r12);
        Intrinsics.checkNotNullExpressionValue(r6, "documentId");
        List r2 = kotlin.text.h.J0(r6, new String[]{":"}, false, 0, 6, null);
        if (kotlin.text.h.z((String) r2.get(0), "primary", true) == false) goto L44;
        return Environment.getExternalStorageDirectory().getAbsolutePath() + '/' + ((String) r2.get(1));
    L20:
        if (Y(r12) == false) goto L44;
        String r7 = DocumentsContract.getDocumentId(r12);
        Intrinsics.checkNotNullExpressionValue(r7, "documentId");
        List r3 = kotlin.text.h.J0(r7, new String[]{":"}, false, 0, 6, null);
        if (r3.isEmpty() == true) goto L32;
        ListIterator r4 = r3.listIterator(r3.size());
    L25:
        if (r4.hasPrevious() == false) goto L32;
        if (((String) r4.previous()).length() != 0) goto L29;
        boolean r8 = true;
    L30:
        if (r8 == true) goto L25;
        List r9 = kotlin.collections.r.N0(r3, r4.nextIndex() + 1);
    L33:
        String[] r10 = (String[]) r9.toArray(new String[0]);
        String r13 = r10[0];
        if (Intrinsics.c(r13, "video") == false) goto L37;
        Uri r14 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
    L40:
        String[] r15 = {r10[1]};
        Intrinsics.checkNotNullExpressionValue(r14, "contentUri");
        String r16 = n(r11, r14, "_id=?", r15);
        if (r16 == null) goto L44;
        return r16;
    L37:
        if (Intrinsics.c(r13, "audio") == false) goto L39;
        r14 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        goto L40
    L39:
        r14 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        goto L40
    L29:
        r8 = false;
    L32:
        r9 = kotlin.collections.r.m();
        goto L33
    }

    @NotNull
    public static final Point K(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Point r0 = new Point();
        com.yy.base.utils.o.a.a(r2, r0);
        return r0;
    }

    @NotNull
    public static final String L(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        String r2 = r1.getFilesDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "filesDir.absolutePath");
        return r2;
    }

    @Nullable
    public static final Point M(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (c0.y(r2) == true) goto L15;
        if (c0.z(r2) == true) goto L15;
        if (c0.G(r2) == true) goto L17;
        if (c0.H(r2) == true) goto L17;
        return null;
    L17:
        return T(r1, r2);
    L15:
        return c0.q(r2);
    }

    @NotNull
    public static final String N(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return l(r1).r();
    }

    @NotNull
    public static final SharedPreferences O(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        SharedPreferences r3 = r2.getSharedPreferences("Prefs", 0);
        Intrinsics.checkNotNullExpressionValue(r3, "getSharedPreferences(PRE…EY, Context.MODE_PRIVATE)");
        return r3;
    }

    public static final int P(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return SystemUtils.m(r1);
    }

    @NotNull
    public static final ArrayList<Medium> Q(@NotNull Context r6, @NotNull com.yy.hiyo.camera.base.ablum.interfaces.c r7) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "mediumDao");
        List<Medium> r8 = r7.i();     // Catch: Exception -> L5
        Intrinsics.f(r8, "null cannot be cast to non-null type java.util.ArrayList<com.yy.hiyo.camera.base.ablum.models.Medium>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yy.hiyo.camera.base.ablum.models.Medium> }");     // Catch: Exception -> L5
        ArrayList<Medium> r9 = (ArrayList) r8;     // Catch: Exception -> L5
    L6:
        Iterator<T> r0 = r9.iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        Medium r1 = (Medium) r0.next();
        String r2 = new File(L(r6), kotlin.text.h.y0(r1.getPath(), "recycle_bin")).toString();
        Intrinsics.checkNotNullExpressionValue(r2, "File(recycleBinPath, it.…(RECYCLE_BIN)).toString()");
        r1.setPath(r2);
        goto L8
    L10:
        return r9;
    L5:
        r9 = new ArrayList();
        goto L6
    }

    @NotNull
    public static final String R(@NotNull Context r1, @NotNull String r2, @NotNull Uri r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "newUri");
        String r4 = c0.r(r2);
        if (r4.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return r4;
    L8:
        return y(r1, r3);
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static final Point S(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Point r0 = new Point();
        com.yy.base.utils.o.a.b(r2, r0);
        return r0;
    }

    @Nullable
    public static final Point T(@NotNull Context r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "path");
        Point r2 = null;
        MediaMetadataRetriever r3 = new MediaMetadataRetriever();     // Catch: Exception -> L16
        r3.setDataSource(r7);     // Catch: Exception -> L16
        String r4 = r3.extractMetadata(18);     // Catch: Exception -> L16
        if (r4 == null) goto L6;
        Integer r5 = Integer.valueOf(Integer.parseInt(r4));     // Catch: Exception -> L16
    L7:
        String r8 = r3.extractMetadata(19);     // Catch: Exception -> L16
        if (r8 == null) goto L10;
        Integer r9 = Integer.valueOf(Integer.parseInt(r8));     // Catch: Exception -> L16
    L11:
        if (r5 == null) goto L17;
        int r10 = r5.intValue();     // Catch: Exception -> L16
        if (r9 == null) goto L17;
        Point r11 = new Point(r10, r9.intValue());     // Catch: Exception -> L16
    L18:
        if (r11 == null) goto L20;
        return r11;
    L20:
        if (kotlin.text.h.N(r7, "content://", true) == false) goto L46;
        ParcelFileDescriptor r12 = r6.getContentResolver().openFileDescriptor(Uri.parse(r7), "r");     // Catch: Exception -> L40
        if (r12 == null) goto L24;
        FileDescriptor r13 = r12.getFileDescriptor();     // Catch: Exception -> L40
    L25:
        MediaMetadataRetriever r14 = new MediaMetadataRetriever();     // Catch: Exception -> L40
        r14.setDataSource(r13);     // Catch: Exception -> L40
        String r15 = r14.extractMetadata(18);     // Catch: Exception -> L40
        if (r15 == null) goto L28;
        Integer r16 = Integer.valueOf(Integer.parseInt(r15));     // Catch: Exception -> L40
    L29:
        String r17 = r14.extractMetadata(19);     // Catch: Exception -> L40
        if (r17 == null) goto L32;
        Integer r18 = Integer.valueOf(Integer.parseInt(r17));     // Catch: Exception -> L40
    L33:
        if (r16 == null) goto L39;
        int r19 = r16.intValue();     // Catch: Exception -> L40
        if (r18 == null) goto L39;
        r2 = new Point(r19, r18.intValue());     // Catch: Exception -> L40
    L39:
        return r2;
    L32:
        r18 = null;
        goto L33
    L28:
        r16 = null;
        goto L29
    L24:
        r13 = null;
    L47:
        return r11;
    L46:
        return r11;
    L10:
        r9 = null;
        goto L11
    L6:
        r5 = null;
    L17:
        r11 = null;
        goto L18
    }

    public static final boolean U(@NotNull Context r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (ContextCompat.checkSelfPermission(r1, H(r1, r2)) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean V(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if (l(r2).v() == (-1)) goto L5;
    L9:
        return false;
    L5:
        if (l(r2).p() != (-16777216)) goto L9;
        if (l(r2).b() != (-16777216)) goto L9;
        return true;
    }

    private static final boolean W(Uri r1) {
        return Intrinsics.c(r1.getAuthority(), "com.android.providers.downloads.documents");
    }

    private static final boolean X(Uri r1) {
        return Intrinsics.c(r1.getAuthority(), "com.android.externalstorage.documents");
    }

    private static final boolean Y(Uri r1) {
        return Intrinsics.c(r1.getAuthority(), "com.android.providers.media.documents");
    }

    public static final void Z(@NotNull Context r5, @Nullable ArrayList<com.yy.hiyo.camera.base.ablum.models.a> r6, @NotNull com.yy.hiyo.camera.base.ablum.interfaces.a r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r7, "directoryDao");
        List<com.yy.hiyo.camera.base.ablum.models.a> r8 = r6;
        if (r6 != null) goto L6;
        r8 = r7.getAll();
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L21;
        Object r1 = r9.next();
        com.yy.hiyo.camera.base.ablum.models.a r2 = (com.yy.hiyo.camera.base.ablum.models.a) r1;
        if (r2.a() == false) goto L12;
    L18:
        boolean r3 = false;
    L19:
        if (r3 == false) goto L8;
        r0.add(r1);
        goto L8
    L12:
        if (r2.l() == true) goto L18;
        if (new File(r2.g()).exists() == true) goto L18;
        if (Intrinsics.c(r2.g(), m(r5).z0()) == true) goto L18;
        r3 = true;
        goto L19
    L21:
        Iterator r10 = r0.iterator();
    L23:
        if (r10.hasNext() == false) goto L28;
        r7.a(((com.yy.hiyo.camera.base.ablum.models.a) r10.next()).g());     // Catch: Exception -> L27
        goto L23
    }

    public static /* synthetic */ void a(Context r0, String r1, int r2) {
        k0(r0, r1, r2);
    }

    public static final void a0(@NotNull Context r1, @NotNull ExifInterface r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "exif");
        r2.setAttribute("Orientation", z.g((z.b(r2.getAttributeInt("Orientation", 1)) + r3) % 360));
        r2.saveAttributes();
    }

    public static final void b(@NotNull final Context r1, @NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new ContextKt$addPathToDB$1(r2, r1));
    }

    @RequiresApi
    public static final boolean b0(@NotNull Context r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "path");
        if (Context_storageKt.s(r3, r4) == true) goto L8;
        ExifInterface r0 = new ExifInterface(r4);
    L5:
        a0(r3, r0, r5);
        return true;
    L8:
        if (com.yy.hiyo.camera.base.ablum.helpers.b.j() == false) goto L12;
        androidx.documentfile.provider.a r6 = Context_storageKt.k(r3, r4);
        if (r6 == null) goto L14;
        ParcelFileDescriptor r7 = r3.getContentResolver().openFileDescriptor(r6.h(), "rw");
        Intrinsics.e(r7);
        r0 = new ExifInterface(r7.getFileDescriptor());
        goto L5
    L14:
        return false;
    L12:
        return false;
    }

    @NotNull
    public static final String c(@NotNull Context r1, @NotNull String r2, @NotNull String r3, @NotNull Set<String> r4) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "hidden");
        Intrinsics.checkNotNullParameter(r4, "includedFolders");
        String r5 = t(r1, r2);
        if (c0.b(r2) == true) goto L5;
        return r5;
    L5:
        if (c0.F(r2, r4) == false) goto L7;
        return r5;
    L7:
        return r5 + ' ' + r3;
    }

    public static final void c0(@NotNull Context r1, @NotNull Exception r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "exception");
        d0(r1, r2.toString(), r3);
    }

    @NotNull
    public static final com.yy.hiyo.camera.base.ablum.models.a d(@NotNull Context r25, @NotNull String r26, @NotNull ArrayList<Medium> r27, @NotNull ArrayList<com.yy.hiyo.camera.album.models.a> r28, @NotNull String r29, @NotNull Set<String> r30, boolean r31, boolean r32) {
        Intrinsics.checkNotNullParameter(r25, "<this>");
        Intrinsics.checkNotNullParameter(r26, "path");
        Intrinsics.checkNotNullParameter(r27, "curMedia");
        Intrinsics.checkNotNullParameter(r28, "albumCovers");
        Intrinsics.checkNotNullParameter(r29, "hiddenString");
        Intrinsics.checkNotNullParameter(r30, "includedFolders");
        Iterator<T> r5 = r27.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Object r7 = r5.next();
        if (new File(((Medium) r7).getPath()).exists() == false) goto L4;
    L9:
        Medium r8 = (Medium) r7;
        if (r8 == null) goto L13;
        String r6 = r8.getPath();
        if (r6 == null) goto L13;
    L14:
        Iterator<T> r9 = r28.iterator();
    L16:
        if (r9.hasNext() == false) goto L22;
        com.yy.hiyo.camera.album.models.a r10 = (com.yy.hiyo.camera.album.models.a) r9.next();
        if (Intrinsics.c(r10.a(), r26) == false) goto L16;
        if (new File(r10.b()).exists() == false) goto L16;
        r6 = r10.b();
        goto L16
    L22:
        long r23 = 0;
        Medium r11 = new Medium(0L, "", "", "", 0, 0, 0, 0, 0, false, 0);
        Medium r12 = (Medium) kotlin.collections.r.j0(r27);
        if (r12 != null) goto L25;
        r12 = r11;
    L25:
        Medium r13 = (Medium) kotlin.collections.r.v0(r27);
        if (r13 == null) goto L29;
        r11 = r13;
    L29:
        String r14 = c(r25, r26, r29, r30);
        long r1 = r12.getModified();
        long r15 = r11.getModified();
        if (r31 == false) goto L32;
        long r2 = Math.min(r1, r15);
    L33:
        long r16 = r2;
        long r3 = r12.getTaken();
        long r17 = r11.getTaken();
        if (r31 == false) goto L36;
        long r4 = Math.min(r3, r17);
    L37:
        long r18 = r4;
        if (r32 == false) goto L44;
        ArrayList r19 = new ArrayList(kotlin.collections.r.w(r27, 10));
        Iterator<T> r20 = r27.iterator();
    L41:
        if (r20.hasNext() == false) goto L43;
        r19.add(Long.valueOf(((Medium) r20.next()).getSize()));
        goto L41
    L43:
        r23 = kotlin.collections.r.M0(r19);
    L44:
        int r110 = q.a(r27);
        String r21 = r6;
        long r111 = r23;
        return new com.yy.hiyo.camera.base.ablum.models.a(null, r26, r21, r14, r27.size(), r16, r18, r111, G(r25, r26), r110, 0, 0, false, 7168, null);
    L36:
        r4 = Math.max(r3, r17);
        goto L37
    L32:
        r2 = Math.max(r1, r15);
    L13:
        r6 = "";
        goto L14
    L8:
        r7 = null;
        goto L9
    }

    public static final void d0(@NotNull Context r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
        String r1 = r4.getString(R.string.an_error_occurred);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.an_error_occurred)");
        String r7 = String.format(r1, Arrays.copyOf(new Object[]{r5}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        h0(r4, r7, r6);
    }

    public static final void e(@NotNull Context r7, @NotNull com.yy.hiyo.camera.base.ablum.interfaces.c r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "mediumDao");
        Intrinsics.checkNotNullParameter(r9, "path");
        r8.a(kotlin.text.h.L(r9, L(r7), "recycle_bin", false, 4, null));     // Catch: Exception -> L5
        return;
    }

    public static /* synthetic */ void e0(Context r0, Exception r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 1;
    L5:
        c0(r0, r1, r2);
    }

    private static final void f(Context r2, String r3, int r4) {
        if ((r2 instanceof Activity) == false) goto L8;
        Activity r0 = (Activity) r2;
        if (r0.isFinishing() == false) goto L7;
        return;
    L7:
        if (r0.isDestroyed() == false) goto L8;
        return;
    L8:
        ToastUtils.q(r2, r3, r4);
    }

    public static /* synthetic */ void f0(Context r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 1;
    L5:
        d0(r0, r1, r2);
    }

    @Nullable
    public static final Uri g(@NotNull Context r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "path");
        Intrinsics.checkNotNullParameter(r7, "applicationId");
        Uri r0 = Uri.parse(r6);
        if (Context_storageKt.q(r5, r6) == false) goto L19;
        boolean r4 = true;
        if (l(r5).l().length() <= 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == false) goto L19;
        if (l(r5).n().length() > 0) goto L13;
        r4 = false;
    L13:
        if (r4 == false) goto L19;
        androidx.documentfile.provider.a r8 = Context_storageKt.c(r5, r6);
        if (r8 == null) goto L28;
        return r8.h();
    L28:
        return null;
    L7:
        r1 = false;
    L19:
        if (Intrinsics.c(r0.getScheme(), RemoteMessageConst.Notification.CONTENT) == true) goto L29;
        String r9 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "uri.toString()");
        if (kotlin.text.h.P(r9, "/", false, 2, null) == false) goto L24;
        String r10 = r0.toString();
    L26:
        return q(r5, new File(r10), r7);
    L24:
        r10 = r0.getPath();
        goto L26
    L29:
        return r0;
    }

    public static final void g0(@NotNull Context r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        String r4 = r1.getString(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(id)");
        h0(r1, r4, r3);
    }

    public static final int h(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        TypedArray r4 = r3.getTheme().obtainStyledAttributes(new int[]{android.R.attr.actionBarSize});
        Intrinsics.checkNotNullExpressionValue(r4, "theme.obtainStyledAttrib…id.R.attr.actionBarSize))");
        float r0 = r4.getDimension(0, 0.0f);
        r4.recycle();
        return (int) r0;
    }

    public static final void h0(@NotNull final Context r2, @NotNull final String r3, final int r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (com.yy.hiyo.camera.base.ablum.helpers.b.k() == false) goto L6;
        f(r2, r3, r4);     // Catch: Exception -> L8
    L9:
        return;
    L6:
        new Handler(Looper.getMainLooper()).post(new r(r2, r3, r4));     // Catch: Exception -> L8
    }

    public static final int i(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (V(r1) == false) goto L6;
        return -1;
    L6:
        return l(r1).p();
    }

    public static /* synthetic */ void i0(Context r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        g0(r0, r1, r2);
    }

    @NotNull
    public static final ArrayList<Integer> j(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        int[] r2 = r1.getResources().getIntArray(R.array.md_app_icon_colors);
        Intrinsics.checkNotNullExpressionValue(r2, "resources.getIntArray(R.array.md_app_icon_colors)");
        return (ArrayList) kotlin.collections.j.b0(r2, new ArrayList());
    }

    public static /* synthetic */ void j0(Context r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        h0(r0, r1, r2);
    }

    @NotNull
    public static final AudioManager k(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Object r2 = r1.getSystemService("audio");
        Intrinsics.f(r2, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) r2;
    }

    private static final void k0(Context r1, String r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "$this_toast");
        Intrinsics.checkNotNullParameter(r2, "$msg");
        f(r1, r2, r3);
    }

    @NotNull
    public static final com.yy.hiyo.camera.album.helpers.c l(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return com.yy.hiyo.camera.album.helpers.c.c.a(r1);
    }

    public static final void l0(@NotNull Context r11, @NotNull com.yy.hiyo.camera.base.ablum.models.a r12, @NotNull com.yy.hiyo.camera.base.ablum.interfaces.a r13) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "directory");
        Intrinsics.checkNotNullParameter(r13, "directoryDao");
        r13.b(r12.g(), r12.j(), r12.d(), r12.e(), r12.i(), r12.h(), r12.k());     // Catch: Exception -> L5
        return;
    }

    @NotNull
    public static final com.yy.hiyo.camera.album.helpers.d m(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        com.yy.hiyo.camera.album.helpers.d.a r0 = com.yy.hiyo.camera.album.helpers.d.e;
        Context r3 = r2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r3, "applicationContext");
        return r0.a(r3);
    }

    public static final void m0(@NotNull Context r21, @NotNull String r22) {
        Intrinsics.checkNotNullParameter(r21, "<this>");
        Intrinsics.checkNotNullParameter(r22, "path");
        Context r0 = r21.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r0, "applicationContext");
        com.yy.hiyo.camera.album.helpers.h r9 = new com.yy.hiyo.camera.album.helpers.h(r0);
        String r4 = r21.getString(R.string.hidden);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.hidden)");
        ArrayList<com.yy.hiyo.camera.album.models.a> r3 = m(r21).F0();
        Set<String> r5 = m(r21).g0();
        if ((m(r21).U() & Segment.SHARE_MINIMUM) != 0) goto L5;
        boolean r7 = true;
    L7:
        if ((m(r21).U() & 8) == 0) goto L9;
        boolean r13 = true;
    L11:
        if ((m(r21).U() & 4) == 0) goto L13;
        boolean r20 = true;
    L14:
        boolean r14 = r20;
        l0(r21, d(r21, r22, com.yy.hiyo.camera.album.helpers.h.f(r9, r22, false, false, r13, r14, p(r21), false, false, TJ.FLAG_FORCESSE3, null), r3, r4, r5, r7, r20), u(r21).C());
        return;
    L13:
        r20 = false;
        goto L14
    L9:
        r13 = false;
        goto L11
    L5:
        r7 = false;
        goto L7
    }

    @Nullable
    public static final String n(@NotNull Context r8, @NotNull Uri r9, @Nullable String r10, @Nullable String[] r11) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "uri");
        Cursor r1 = null;
        Cursor r12 = r8.getContentResolver().query(r9, new String[]{"_data"}, r10, r11, null);     // Catch: Throwable -> L21 Exception -> L25
        boolean r13 = true;
        if (r12 != null) goto L31;
    L12:
        r13 = false;
    L13:
        if (r13 == false) goto L19;
        String r14 = t.c(r12, "_data");     // Catch: Throwable -> L9 Exception -> L11
        if (Intrinsics.c(r14, "null") == true) goto L19;
        if (r12 == null) goto L18;
        r12.close();
    L18:
        return r14;
    L9:
        th = th;
        r1 = r12;
    L22:
        if (r1 == null) goto L24;
        r1.close();
    L24:
        throw th;
    L26:
        if (r12 != null) goto L20;
    L28:
        return null;
    L20:
        r12.close();
    L19:
        if (r12 == null) goto L28;
    L31:
        if (r12.moveToFirst() != true) goto L12;
    L25:
        r12 = null;
    L21:
        th = th;
        goto L22
    }

    public static final void n0(@NotNull Context r4, @NotNull ViewGroup r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "viewGroup");
        if (r6 != 0) goto L5;
        r6 = l(r4).v();
    L5:
        int r0 = l(r4).b();
        if (r7 == 0) goto L8;
    L11:
        IntRange r1 = kotlin.ranges.l.o(0, r5.getChildCount());
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator<Integer> r3 = r1.iterator();
    L13:
        if (r3.hasNext() == false) goto L15;
        r2.add(r5.getChildAt(((g0) r3).nextInt()));
        goto L13
    L15:
        Iterator r8 = r2.iterator();
    L17:
        if (r8.hasNext() == false) goto L30;
        View r9 = (View) r8.next();
        if ((r9 instanceof MyTextView) == true) goto L20;
        if ((r9 instanceof MyCompatRadioButton) == true) goto L23;
        if ((r9 instanceof MyAppCompatCheckbox) == true) goto L26;
        if ((r9 instanceof ViewGroup) == false) goto L17;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        n0(r4, (ViewGroup) r9, r6, r7);
        goto L17
    L26:
        ((MyAppCompatCheckbox) r9).a(r6, r7, r0);
        goto L17
    L23:
        ((MyCompatRadioButton) r9).a(r6, r7, r0);
        goto L17
    L20:
        ((MyTextView) r9).b(r6, r7, r0);
        goto L17
    L30:
        return;
    L8:
        if (V(r4) == false) goto L10;
        r7 = -1;
        goto L11
    L10:
        r7 = l(r4).p();
        goto L11
    }

    public static /* synthetic */ String o(Context r1, Uri r2, String r3, String[] r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r4 = null;
    L9:
        return n(r1, r2, r3, r4);
    }

    public static /* synthetic */ void o0(Context r1, ViewGroup r2, int r3, int r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = 0;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = 0;
    L8:
        n0(r1, r2, r3, r4);
    }

    @NotNull
    public static final ArrayList<String> p(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        List<String> r2 = u(r1).D().h();     // Catch: Exception -> L5
        Intrinsics.f(r2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");     // Catch: Exception -> L5
        return (ArrayList) r2;
    L6:
        return new ArrayList();
    }

    @NotNull
    public static final Uri q(@NotNull Context r3, @NotNull File r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "file");
        Intrinsics.checkNotNullParameter(r5, "applicationId");
        if (y.h(r4) == false) goto L5;
        String r0 = r4.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r0, "file.absolutePath");
        Uri r1 = x(r3, r0);
    L6:
        if (r1 != null) goto L8;
        r1 = FileProvider.f(r3, r5 + ".fileprovider", r4);
    L8:
        Intrinsics.e(r1);
        return r1;
    L5:
        String r2 = r4.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r2, "file.absolutePath");
        Uri r6 = MediaStore.Files.getContentUri("external");
        Intrinsics.checkNotNullExpressionValue(r6, "getContentUri(\"external\")");
        r1 = w(r3, r2, r6);
        goto L6
    }

    @Nullable
    public static final String r(@NotNull Context r7, @NotNull Uri r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "uri");
        Cursor r0 = null;
        r0 = r7.getContentResolver().query(r8, null, null, null, null);     // Catch: Throwable -> L16 Exception -> L20
        boolean r9 = true;
        if (r0 != null) goto L6;
    L8:
        r9 = false;
    L9:
        if (r9 == false) goto L14;
        String r10 = t.c(r0, "_display_name");     // Catch: Throwable -> L16 Exception -> L20
        if (r0 == null) goto L13;
        r0.close();
    L13:
        return r10;
        goto L21
    L14:
        if (r0 == null) goto L23;
    L15:
        r0.close();
        return "";
    L23:
        return "";
    L6:
        if (r0.moveToFirst() != true) goto L8;
    L16:
        th = move-exception;
        if (r0 == null) goto L19;
        r0.close();
    L19:
        throw th;
    L21:
        if (r0 != null) goto L15;
        return "";
    }

    @NotNull
    public static final String s(@NotNull Context r2, @NotNull Uri r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "uri");
        if (Intrinsics.c(r3.getScheme(), "file") == false) goto L5;
        String r4 = new File(r3.toString()).getName();
        Intrinsics.checkNotNullExpressionValue(r4, "{\n        File(uri.toString()).name\n    }");
        return r4;
    L5:
        String r5 = r(r2, r3);
        String r0 = "";
        if (r5 != null) goto L9;
        r5 = "";
    L9:
        if (r5.length() != 0) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L20;
        String r6 = r3.getLastPathSegment();
        if (r6 == null) goto L18;
        r0 = r6;
    L18:
        return r0;
    L20:
        return r5;
    L11:
        r1 = false;
        goto L12
    }

    @NotNull
    public static final String t(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (Intrinsics.c(r2, v(r1)) == false) goto L7;
        String r3 = r1.getString(R.string.internal);
        String r4 = "getString(R.string.internal)";
    L5:
        Intrinsics.checkNotNullExpressionValue(r3, r4);
        return r3;
    L7:
        if (Intrinsics.c(r2, N(r1)) == false) goto L10;
        r3 = r1.getString(R.string.sd_card);
        r4 = "getString(R.string.sd_card)";
        goto L5
    L10:
        if (Intrinsics.c(r2, F(r1)) == false) goto L13;
        r3 = r1.getString(R.string.usb);
        r4 = "getString(R.string.usb)";
        goto L5
    L13:
        if (Intrinsics.c(r2, "favorites") == false) goto L16;
        r3 = r1.getString(R.string.favorites);
        r4 = "getString(R.string.favorites)";
        goto L5
    L16:
        if (Intrinsics.c(r2, "recycle_bin") == false) goto L19;
        r3 = r1.getString(R.string.recycle_bin);
        r4 = "getString(R.string.recycle_bin)";
        goto L5
    L19:
        return c0.o(r2);
    }

    @NotNull
    public static final GalleryDatabase u(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        GalleryDatabase.c r0 = GalleryDatabase.o;
        Context r3 = r2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(r3, "applicationContext");
        return r0.a(r3);
    }

    @NotNull
    public static final String v(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return l(r1).g();
    }

    @Nullable
    public static final Uri w(@NotNull Context r10, @NotNull String r11, @NotNull Uri r12) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        Intrinsics.checkNotNullParameter(r11, "path");
        Intrinsics.checkNotNullParameter(r12, "uri");
        boolean r7 = true;
        Cursor r13 = r10.getContentResolver().query(r12, new String[]{"_id"}, "_data= ?", new String[]{r11}, null);     // Catch: Throwable -> L19 Exception -> L24
        if (r13 != null) goto L30;
    L11:
        r7 = false;
    L12:
        if (r7 == false) goto L17;
        Uri r14 = Uri.withAppendedPath(r12, String.valueOf(t.a(r13, "_id")));     // Catch: Throwable -> L8 Exception -> L10
        if (r13 == null) goto L16;
        r13.close();
    L16:
        return r14;
    L8:
        Throwable th = th;
    L21:
        if (r13 == null) goto L32;
        r13.close();
        throw th;
    L32:
        throw th;
    L25:
        if (r13 != null) goto L18;
    L27:
        return null;
    L18:
        r13.close();
        goto L27
    L17:
        if (r13 == null) goto L27;
    L30:
        if (r13.moveToFirst() != true) goto L11;
    L24:
        r13 = null;
    L19:
        th = move-exception;
        th = th;
        r13 = null;
        goto L21
    }

    @Nullable
    public static final Uri x(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "path");
        if (c0.y(r3) == false) goto L6;
        Uri r0 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L9:
        Intrinsics.checkNotNullExpressionValue(r0, "uri");
        return w(r2, r3, r0);
    L6:
        if (c0.G(r3) == false) goto L8;
        r0 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        goto L9
    L8:
        r0 = MediaStore.Files.getContentUri("external");
        goto L9
    }

    @NotNull
    public static final String y(@NotNull Context r4, @NotNull Uri r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "uri");
        String r0 = r5.getPath();
        Intrinsics.e(r0);
        String r1 = c0.r(r0);
        boolean r2 = true;
        if (r1.length() != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == true) goto L20;
        return r1;
    L20:
        String r6 = r4.getContentResolver().getType(r5);     // Catch: IllegalStateException -> L19
        if (r6 != null) goto L10;
    L13:
        if (r2 == false) goto L16;
        String r7 = "";
    L22:
        return r7;
    L16:
        r7 = r4.getContentResolver().getType(r5);     // Catch: IllegalStateException -> L19
        Intrinsics.e(r7);     // Catch: IllegalStateException -> L19
        Intrinsics.checkNotNullExpressionValue(r7, "{\n                conten…Type(uri)!!\n            }");     // Catch: IllegalStateException -> L19
    L10:
        if (r6.length() == 0) goto L13;
        r2 = false;
    L23:
        return r1;
    L5:
        r3 = false;
        goto L6
    }

    public static final boolean z(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (S(r1).y >= K(r1).y) goto L5;
        return true;
    L5:
        return false;
    }
}
