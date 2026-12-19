package com.yy.hiyo.camera.album.extensions;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriPermission;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.live.party.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class Context_storageKt {

    @NotNull
    private static final ArrayList<String> a = null;

    static {
        a = kotlin.collections.r.g(new String[]{"/storage/sdcard1", "/storage/extsdcard", "/storage/sdcard0/external_sdcard", "/mnt/extsdcard", "/mnt/sdcard/external_sd", "/mnt/external_sd", "/mnt/media_rw/sdcard1", "/removable/microsd", "/mnt/emmc", "/storage/external_SD", "/storage/ext_sd", "/storage/removable/sdcard1", "/data/sdext", "/data/sdext2", "/data/sdext3", "/data/sdext4", "/sdcard1", "/sdcard2", "/storage/usbdisk0", "/storage/usbdisk1", "/storage/usbdisk2"});
    }

    public static final void A(@NotNull Context r3, @NotNull ArrayList<String> r4, @Nullable Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "paths");
        ArrayList r0 = new ArrayList();
        Iterator<String> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r0.addAll(i(new File(r6.next())));
        goto L4
    L6:
        t(r3, r0, r5);
    }

    public static final boolean B(@NotNull Context r3, @NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "path");
        androidx.documentfile.provider.a r6 = d(r3, r4);
        boolean r0 = true;
        if (r6 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == true) goto L18;
        if (r5 == true) goto L18;
        return false;
    L18:
        ContentResolver r7 = r3.getContentResolver();     // Catch: Exception -> L17
        if (r6 == null) goto L13;
        Uri r8 = r6.h();     // Catch: Exception -> L17
    L14:
        Intrinsics.e(r8);     // Catch: Exception -> L17
        return DocumentsContract.deleteDocument(r7, r8);
    L13:
        r8 = null;
    L21:
        return false;
    L5:
        if (r6.j() != true) goto L7;
        goto L7
    }

    public static final void C(@NotNull Context r4, @NotNull com.yy.hiyo.camera.album.models.b r5, boolean r6, @Nullable Function1<? super Boolean, Unit> r7) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "fileDirItem");
        boolean r0 = B(r4, r5.q(), r6);
        if (r0 == true) goto L16;
        androidx.documentfile.provider.a r1 = c(r4, r5.q());
        if (r1 == null) goto L16;
        if (r5.w() != r1.i()) goto L16;
    L15:
        ContextKt.l(r4).I("");
        ContextKt.l(r4).H("");
        goto L16
    L9:
        if (r1.j() == true) goto L11;
        if (r6 == true) goto L11;
    L14:
        r0 = false;
    L11:
        if (DocumentsContract.deleteDocument(r4.getApplicationContext().getContentResolver(), r1.h()) == false) goto L14;
        r0 = true;
    L16:
        if (r0 == false) goto L23;
        b(r4, r5.q());
        if (r7 == null) goto L24;
        r7.invoke(Boolean.TRUE);
        return;
    L24:
        return;
    }

    public static final void D(@NotNull final Context r1, @NotNull final String r2, @NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "oldPath");
        Intrinsics.checkNotNullParameter(r3, "newPath");
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new Context_storageKt$updateInMediaStore$1(r1, r2, r3));
    }

    public static final void E(@NotNull Context r3, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "path");
        ContentValues r0 = new ContentValues();
        r0.put("date_modified", Long.valueOf(r5 / ((long) 1000)));
        new File(r4).setLastModified(r5);
        r3.getContentResolver().update(e(r3, r4), r0, "_data = ?", new String[]{r4});     // Catch: Exception -> L5
        return;
    }

    public static final void F(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        com.yy.hiyo.camera.album.helpers.c r0 = ContextKt.l(r5);
        if (new File("/storage/" + ContextKt.l(r5).l()).exists() == false) goto L5;
        StringBuilder r1 = new StringBuilder();
        r1.append("/storage/");
    L6:
        r1.append(ContextKt.l(r5).l());
        r0.F(r1.toString());
        return;
    L5:
        r1 = new StringBuilder();
        r1.append("/mnt/media_rw/");
        goto L6
    }

    public static /* synthetic */ void a(Ref$IntRef r0, Function0 r1, String r2, Uri r3) {
        v(r0, r1, r2, r3);
    }

    public static final void b(@NotNull final Context r1, @NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (new File(r2).isDirectory() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new Context_storageKt$deleteFromMediaStore$1(r2, r1));
    }

    @Nullable
    public static final androidx.documentfile.provider.a c(@NotNull Context r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r12, "<this>");
        Intrinsics.checkNotNullParameter(r13, "path");
        boolean r0 = q(r12, r13);
        if (r0 == false) goto L5;
        String r1 = ContextKt.F(r12);
    L6:
        String r14 = r13.substring(r1.length());
        Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String).substring(startIndex)");
        String r2 = File.separator;
        Intrinsics.checkNotNullExpressionValue(r2, "separator");
        if (kotlin.text.h.P(r14, r2, false, 2, null) == false) goto L9;
        r14 = r14.substring(1);
        Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String).substring(startIndex)");
    L9:
        String r6 = r14;
        Context r15 = r12.getApplicationContext();     // Catch: Exception -> L33
        if (r0 == false) goto L13;
        String r16 = ContextKt.l(r12).n();     // Catch: Exception -> L33
    L14:
        androidx.documentfile.provider.a r17 = androidx.documentfile.provider.a.f(r15, Uri.parse(r16));     // Catch: Exception -> L33
        List r18 = kotlin.text.h.J0(r6, new String[]{"/"}, false, 0, 6, null);     // Catch: Exception -> L33
        ArrayList r3 = new ArrayList();     // Catch: Exception -> L33
        Iterator r19 = r18.iterator();     // Catch: Exception -> L33
    L16:
        if (r19.hasNext() == false) goto L23;
        Object r4 = r19.next();     // Catch: Exception -> L33
        if (((String) r4).length() <= 0) goto L20;
        boolean r5 = true;
    L21:
        if (r5 == false) goto L16;
        r3.add(r4);     // Catch: Exception -> L33
        goto L16
    L20:
        r5 = false;
        goto L21
    L23:
        Iterator r110 = r3.iterator();     // Catch: Exception -> L33
    L24:
        if (r110.hasNext() == false) goto L32;
        String r7 = (String) r110.next();     // Catch: Exception -> L33
        if (r17 != null) goto L28;
        r17 = null;
        goto L24
    L28:
        r17 = r17.d(r7);     // Catch: Exception -> L33
        goto L24
    L32:
        return r17;
    L13:
        r16 = ContextKt.l(r12).w();     // Catch: Exception -> L33
    L47:
        return null;
    L5:
        r1 = ContextKt.N(r12);
        goto L6
    }

    @Nullable
    public static final androidx.documentfile.provider.a d(@NotNull Context r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r12, "path");
        if (q(r11, r12) == false) goto L7;
        return h(r11, r12);
    L7:
        if (ContextKt.l(r11).r().length() != 0) goto L9;
        boolean r0 = true;
    L11:
        if (r0 == false) goto L13;
        return null;
    L13:
        String r13 = r12.substring(ContextKt.l(r11).r().length());
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String).substring(startIndex)");
        String r14 = Uri.encode(kotlin.text.h.g1(r13, new char[]{'/'}));
        List r1 = kotlin.text.h.J0(ContextKt.l(r11).r(), new String[]{"/"}, false, 0, 6, null);
        ListIterator r2 = r1.listIterator(r1.size());
    L15:
        if (r2.hasPrevious() == false) goto L22;
        Object r5 = r2.previous();
        if (((String) r5).length() <= 0) goto L19;
        boolean r6 = true;
    L20:
        if (r6 == false) goto L15;
    L23:
        String r7 = (String) r5;
        if (r7 == null) goto L30;
        String r3 = kotlin.text.h.g1(r7, new char[]{'/'});
        if (r3 == null) goto L30;
        return androidx.documentfile.provider.a.e(r11, Uri.parse(ContextKt.l(r11).w() + "/document/" + r3 + "%3A" + r14));
    L30:
        return null;
    L19:
        r6 = false;
        goto L20
    L22:
        r5 = null;
        goto L23
    L9:
        r0 = false;
        goto L11
    }

    public static final Uri e(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (c0.z(r2) == false) goto L6;
        return MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    L6:
        if (c0.H(r2) == false) goto L9;
        return MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
    L9:
        return MediaStore.Files.getContentUri("external");
    }

    @NotNull
    public static final String f(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (Intrinsics.c(r2, "/") == false) goto L6;
        int r3 = R.string.root;
    L12:
        String r4 = r1.getString(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(when (path) {\n…> R.string.sd_card\n    })");
        return r4;
    L6:
        if (Intrinsics.c(r2, ContextKt.v(r1)) == false) goto L9;
        r3 = R.string.internal;
        goto L12
    L9:
        if (Intrinsics.c(r2, ContextKt.F(r1)) == false) goto L11;
        r3 = R.string.usb;
        goto L12
    L11:
        r3 = R.string.sd_card;
        goto L12
    }

    @NotNull
    public static final String g(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        String r4 = Environment.getExternalStorageDirectory().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r4, "getExternalStorageDirectory().absolutePath");
        return kotlin.text.h.h1(r4, new char[]{'/'});
    }

    @Nullable
    public static final androidx.documentfile.provider.a h(@NotNull Context r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "path");
        if (ContextKt.l(r8).n().length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        return null;
    L10:
        if (ContextKt.l(r8).l().length() != 0) goto L12;
        boolean r1 = true;
    L14:
        if (r1 == false) goto L16;
        ContextKt.l(r8).E(kotlin.text.h.h1(kotlin.text.h.W0(kotlin.text.h.A0(ContextKt.l(r8).n(), "%3A"), '/', null, 2, null), new char[]{'/'}));
        F(r8);
    L16:
        String r10 = r9.substring(ContextKt.l(r8).m().length());
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
        return androidx.documentfile.provider.a.e(r8, Uri.parse(ContextKt.l(r8).n() + "/document/" + ContextKt.l(r8).l() + "%3A" + Uri.encode(kotlin.text.h.g1(r10, new char[]{'/'}))));
    L12:
        r1 = false;
        goto L14
    L5:
        r0 = false;
        goto L7
    }

    @NotNull
    public static final ArrayList<String> i(@NotNull File r5) {
        Intrinsics.checkNotNullParameter(r5, "file");
        String r1 = r5.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r1, "file.absolutePath");
        int r2 = 0;
        ArrayList<String> r0 = kotlin.collections.r.g(new String[]{r1});
        if (r5.isDirectory() == false) goto L10;
        File[] r6 = r5.listFiles();
        if (r6 != null) goto L7;
        return r0;
    L7:
        int r3 = r6.length;
    L8:
        if (r2 >= r3) goto L10;
        File r4 = r6[r2];
        Intrinsics.checkNotNullExpressionValue(r4, "curFile");
        r0.addAll(i(r4));
        r2 = r2 + 1;
    L10:
        return r0;
    }

    @NotNull
    public static final String j(@NotNull Context r11) {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        String[] r0 = l(r11);
        ArrayList r1 = new ArrayList();
        int r2 = r0.length;
        int r4 = 0;
    L3:
        Object r5 = null;
        boolean r6 = true;
        if (r4 >= r2) goto L19;
        String r7 = r0[r4];
        if (Intrinsics.c(r7, g(r11)) == false) goto L8;
    L15:
        r6 = false;
    L16:
        if (r6 == false) goto L18;
        r1.add(r7);
    L18:
        r4 = r4 + 1;
        goto L3
    L8:
        if (ContextKt.l(r11).l().length() != 0) goto L10;
        boolean r8 = true;
    L11:
        if (r8 == true) goto L16;
        if (kotlin.text.h.y(r7, ContextKt.l(r11).l(), false, 2, null) == true) goto L15;
    L10:
        r8 = false;
        goto L11
    L19:
        Pattern r3 = Pattern.compile("^/storage/[A-Za-z0-9]{4}-[A-Za-z0-9]{4}$");
        Iterator r9 = r1.iterator();
    L21:
        if (r9.hasNext() == false) goto L25;
        Object r10 = r9.next();
        if (r3.matcher((String) r10).matches() == false) goto L21;
    L26:
        String r12 = (String) r10;
        String r13 = "";
        if (r12 != null) goto L38;
        Iterator r14 = r1.iterator();
    L30:
        if (r14.hasNext() == false) goto L34;
        Object r15 = r14.next();
        ArrayList<String> r16 = a;
        String r17 = ((String) r15).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r17, "this as java.lang.String).toLowerCase()");
        if ((!r16.contains(r17)) == false) goto L30;
        r5 = r15;
    L34:
        r12 = (String) r5;
        if (r12 != null) goto L38;
        r12 = "";
    L38:
        if (kotlin.text.h.h1(r12, new char[]{'/'}).length() != 0) goto L40;
        boolean r18 = true;
    L41:
        if (r18 == false) goto L52;
        File r19 = new File("/storage/sdcard1");
        if (r19.exists() == false) goto L46;
        String r110 = r19.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r110, "file.absolutePath");
        return r110;
    L46:
        String r20 = (String) kotlin.collections.r.j0(r1);
        if (r20 == null) goto L50;
        r13 = r20;
    L50:
        r12 = r13;
    L52:
        if (r12.length() != 0) goto L54;
        boolean r21 = true;
    L55:
        if (r21 == false) goto L65;
        Pattern r22 = Pattern.compile("^[A-Za-z0-9]{4}-[A-Za-z0-9]{4}$");
        File[] r23 = new File("/storage").listFiles();     // Catch: Exception -> L67
        if (r23 == null) goto L65;
        int r24 = r23.length;     // Catch: Exception -> L67
        int r25 = 0;
    L60:
        if (r25 >= r24) goto L65;
        File r26 = r23[r25];     // Catch: Exception -> L67
        if (r22.matcher(r26.getName()).matches() == false) goto L64;
        r12 = "/storage/" + r26.getName();     // Catch: Exception -> L67
    L64:
        r25 = r25 + 1;
    L65:
        String r27 = kotlin.text.h.h1(r12, new char[]{'/'});
        ContextKt.l(r11).H(r27);
        return r27;
    L54:
        r21 = false;
        goto L55
    L40:
        r18 = false;
        goto L41
    L25:
        r10 = null;
        goto L26
    }

    @Nullable
    public static final androidx.documentfile.provider.a k(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        androidx.documentfile.provider.a r0 = d(r1, r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return c(r1, r2);
    }

    @NotNull
    public static final String[] l(@NotNull Context r14) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        HashSet r0 = new HashSet();
        String r1 = System.getenv("EXTERNAL_STORAGE");
        String r2 = System.getenv("SECONDARY_STORAGE");
        String r3 = System.getenv("EMULATED_STORAGE_TARGET");
        if (TextUtils.isEmpty(r3) == true) goto L5;
        String[] r15 = Pattern.compile("/").split(Environment.getExternalStorageDirectory().getAbsolutePath());
        String r16 = r15[r15.length - 1];
        Integer.valueOf(r16);     // Catch: NumberFormatException -> L21
        boolean r4 = true;
    L22:
        if (r4 == true) goto L26;
        r16 = "";
    L26:
        if (TextUtils.isEmpty(r16) == false) goto L28;
        Intrinsics.e(r3);
        r0.add(r3);
    L30:
        if (TextUtils.isEmpty(r2) == true) goto L44;
        Intrinsics.e(r2);
        String r17 = File.pathSeparator;
        Intrinsics.checkNotNullExpressionValue(r17, "pathSeparator");
        List<String> r18 = new Regex(r17).split(r2, 0);
        if (r18.isEmpty() == true) goto L42;
        ListIterator<String> r5 = r18.listIterator(r18.size());
    L35:
        if (r5.hasPrevious() == false) goto L42;
        if (r5.previous().length() != 0) goto L39;
        boolean r6 = true;
    L40:
        if (r6 == true) goto L35;
        List r19 = kotlin.collections.r.N0(r18, r5.nextIndex() + 1);
    L43:
        String[] r110 = (String[]) r19.toArray(new String[0]);
        Collections.addAll(r0, Arrays.copyOf(r110, r110.length));
        goto L44
    L39:
        r6 = false;
    L42:
        r19 = kotlin.collections.r.m();
    L44:
        ArrayList r111 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator r7 = r0.iterator();
    L46:
        if (r7.hasNext() == false) goto L49;
        r111.add(kotlin.text.h.h1((String) r7.next(), new char[]{'/'}));
        goto L46
    L49:
        return (String[]) r111.toArray(new String[0]);
    L28:
        r0.add(r3 + File.separator + r16);
    L21:
        r4 = false;
        goto L22
    L5:
        if (com.yy.hiyo.camera.base.ablum.helpers.b.i() == false) goto L15;
        File[] r112 = r14.getExternalFilesDirs(null);
        Intrinsics.checkNotNullExpressionValue(r112, "getExternalFilesDirs(null)");
        List r113 = kotlin.collections.j.E(r112);
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r113, 10));
        Iterator r114 = r113.iterator();
    L8:
        if (r114.hasNext() == false) goto L10;
        r8.add(((File) r114.next()).getAbsolutePath());
        goto L8
    L10:
        Iterator r115 = r8.iterator();
    L12:
        if (r115.hasNext() == false) goto L30;
        String r9 = (String) r115.next();
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        String r10 = r9.substring(0, kotlin.text.h.h0(r9, "Android/data", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String…ing(startIndex, endIndex)");
        r0.add(r10);
        goto L12
    L15:
        if (TextUtils.isEmpty(r1) == false) goto L17;
        r0.addAll(a);
        goto L30
    L17:
        Intrinsics.e(r1);
        r0.add(r1);
        goto L30
    }

    public static final boolean m(@NotNull Context r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (ContextKt.N(r1).length() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean n(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Object r5 = r4.getSystemService("usb");     // Catch: Exception -> L17
        Intrinsics.f(r5, "null cannot be cast to non-null type android.hardware.usb.UsbManager");     // Catch: Exception -> L17
        HashMap<String, UsbDevice> r6 = ((UsbManager) r5).getDeviceList();     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r6, "getSystemService(Context…as UsbManager).deviceList");     // Catch: Exception -> L17
        if (r6.isEmpty() == true) goto L25;
        Iterator<Map.Entry<String, UsbDevice>> r7 = r6.entrySet().iterator();     // Catch: Exception -> L17
    L8:
        if (r7.hasNext() == false) goto L27;
        if (r7.next().getValue().getInterface(0).getInterfaceClass() != 8) goto L13;
        boolean r1 = true;
    L14:
        if (r1 == false) goto L8;
        return true;
    L13:
        r1 = false;
        goto L14
    L27:
        return false;
    L25:
        return false;
    L26:
        return false;
    }

    public static final boolean o(@NotNull Context r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        com.yy.hiyo.camera.album.helpers.c r0 = ContextKt.l(r4);
        if (r5 == false) goto L5;
        String r1 = r0.n();
    L6:
        List<UriPermission> r2 = r4.getContentResolver().getPersistedUriPermissions();
        Intrinsics.checkNotNullExpressionValue(r2, "contentResolver.persistedUriPermissions");
        boolean r3 = false;
        if ((r2 instanceof Collection) == true) goto L9;
    L11:
        Iterator<T> r6 = r2.iterator();
    L13:
        if (r6.hasNext() == false) goto L17;
        if (Intrinsics.c(((UriPermission) r6.next()).getUri().toString(), r1) == false) goto L13;
        r3 = true;
    L17:
        if (r3 == true) goto L22;
        com.yy.hiyo.camera.album.helpers.c r7 = ContextKt.l(r4);
        if (r5 == false) goto L21;
        r7.G("");
        goto L22
    L21:
        r7.I("");
    L22:
        return r3;
    L9:
        if (r2.isEmpty() == false) goto L11;
    L5:
        r1 = r0.w();
        goto L6
    }

    @NotNull
    public static final String p(@NotNull Context r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "<this>");
        Intrinsics.checkNotNullParameter(r10, "path");
        String r3 = kotlin.text.h.h1(r10, new char[]{'/'});
        String r4 = c0.d(r10, r9);
        if (Intrinsics.c(r4, "/") == false) goto L6;
        return f(r9, r4) + r3;
    L6:
        return kotlin.text.h.L(r3, r4, f(r9, r4), false, 4, null);
    }

    public static final boolean q(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "path");
        if (ContextKt.F(r4).length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
    L10:
        return false;
    L8:
        if (kotlin.text.h.P(r5, ContextKt.F(r4), false, 2, null) == false) goto L10;
        return true;
    L5:
        r0 = false;
        goto L6
    }

    public static final boolean r(@NotNull Context r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "path");
        if (ContextKt.N(r4).length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
    L10:
        return false;
    L8:
        if (kotlin.text.h.P(r5, ContextKt.N(r4), false, 2, null) == false) goto L10;
        return true;
    L5:
        r0 = false;
        goto L6
    }

    public static final boolean s(@NotNull Context r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "path");
        if (r(r1, r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (q(r1, r2) == true) goto L8;
        return false;
    }

    public static final void t(@NotNull Context r3, @NotNull ArrayList<String> r4, @Nullable final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "paths");
        if (r4.isEmpty() == false) goto L7;
        if (r5 == null) goto L9;
        r5.invoke();
        return;
    L9:
        return;
    L7:
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = r4.size();
        MediaScannerConnection.scanFile(r3.getApplicationContext(), (String[]) r4.toArray(new String[0]), null, new s(r0, r5));
    }

    public static /* synthetic */ void u(Context r0, ArrayList r1, Function0 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        t(r0, r1, r2);
    }

    private static final void v(Ref$IntRef r0, Function0 r1, String r2, Uri r3) {
        Intrinsics.checkNotNullParameter(r0, "$cnt");
        int r4 = r0.element - 1;
        r0.element = r4;
        if (r4 != 0) goto L7;
        if (r1 == null) goto L8;
        r1.invoke();
        return;
    L8:
        return;
    }

    public static final void w(@NotNull Context r2, @NotNull File r3, @Nullable Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "file");
        x(r2, kotlin.collections.r.g(new File[]{r3}), r4);
    }

    public static final void x(@NotNull Context r3, @NotNull ArrayList<File> r4, @Nullable Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "files");
        ArrayList r0 = new ArrayList();
        Iterator<File> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        File r1 = r6.next();
        Intrinsics.checkNotNullExpressionValue(r1, "file");
        r0.addAll(i(r1));
        goto L4
    L6:
        t(r3, r0, r5);
    }

    public static final void y(@NotNull Context r2, @NotNull String r3, @Nullable Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "path");
        A(r2, kotlin.collections.r.g(new String[]{r3}), r4);
    }

    public static /* synthetic */ void z(Context r0, String r1, Function0 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        y(r0, r1, r2);
    }
}
