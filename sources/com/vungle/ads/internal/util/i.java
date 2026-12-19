package com.vungle.ads.internal.util;

import android.os.Build;
import android.webkit.URLUtil;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class i {

    @NotNull
    public static final i INSTANCE = null;
    private static final String TAG = null;

    @NotNull
    private static final List<Class<?>> allowedClasses = null;

    @NotNull
    private static a objectInputStreamProvider;

    @Metadata
    public interface a {
        @NotNull
        ObjectInputStream provideObjectInputStream(@Nullable InputStream r1) throws IOException, ClassNotFoundException;
    }

    static {
        INSTANCE = new i();
        objectInputStreamProvider = new h();
        TAG = i.class.getSimpleName();
        allowedClasses = kotlin.collections.r.p(new Class[]{LinkedHashSet.class, HashSet.class, HashMap.class, ArrayList.class, File.class});
    }

    private i() {
    }

    public static /* synthetic */ ObjectInputStream a(InputStream r0) {
        return m155objectInputStreamProvider$lambda0(r0);
    }

    @JvmStatic
    public static final void delete(@Nullable File r5) {
        if (r5 == null) goto L19;
    L14:
        e = move-exception;
        o.a r2 = o.Companion;
        String r3 = TAG;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.e(r3, "Failed to delete file: " + e.getLocalizedMessage());
        return;
    L5:
        if (r5.exists() == true) goto L8;
        return;
    L8:
        if (r5.isDirectory() == false) goto L11;
        deleteContents(r5);     // Catch: Exception -> L14
    L11:
        if (r5.delete() == true) goto L21;
        o.a r4 = o.Companion;     // Catch: Exception -> L14
        String r6 = TAG;     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Exception -> L14
        r4.d(r6, "Failed to delete file: " + r5);     // Catch: Exception -> L14
        return;
    L21:
        return;
    }

    @JvmStatic
    public static final void deleteAndLogIfFailed(@NotNull File r6) {
        Intrinsics.checkNotNullParameter(r6, "file");
    L10:
        e = move-exception;
        o.a r3 = o.Companion;
        String r4 = TAG;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.e(r4, "Cannot delete " + r6.getName(), e);
        return;
    L4:
        if (Build.VERSION.SDK_INT < 26) goto L7;
        g.a(f.a(r6));     // Catch: Exception -> L10
    L13:
        return;
    L7:
        if (r6.delete() == true) goto L13;
        o.a r2 = o.Companion;     // Catch: Exception -> L10
        String r5 = TAG;     // Catch: Exception -> L10
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Exception -> L10
        r2.e(r5, "Cannot delete " + r6.getName());     // Catch: Exception -> L10
        goto L13
    }

    @JvmStatic
    public static final void deleteContents(@NotNull File r3) {
        Intrinsics.checkNotNullParameter(r3, "folder");
        File[] r4 = r3.listFiles();
        if (r4 != null) goto L5;
        return;
    L5:
        int r0 = 0;
        int r1 = r4.length;
    L6:
        if (r0 >= r1) goto L8;
        delete(r4[r0]);
        r0 = r0 + 1;
        goto L6
    }

    @VisibleForTesting
    public static /* synthetic */ void getAllowedClasses$vungle_ads_release$annotations() {
    }

    private final String getIndentString(int r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L3:
        if (r1 >= r4) goto L5;
        r0.append("|  ");
        r1 = r1 + 1;
        goto L3
    L5:
        String r5 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "sb.toString()");
        return r5;
    }

    public static /* synthetic */ String guessFileName$default(i r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.guessFileName(r1, r2);
    }

    /* JADX INFO: renamed from: objectInputStreamProvider$lambda-0, reason: not valid java name */
    private static final ObjectInputStream m155objectInputStreamProvider$lambda0(InputStream r2) {
        return new r(r2, allowedClasses);
    }

    @JvmStatic
    public static final void printDirectoryTree(@Nullable File r0) {
    }

    private final void printDirectoryTree(File r5, int r6, StringBuilder r7) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isDirectory() == false) goto L18;
        r7.append(getIndentString(r6));
        r7.append("+--");
        r7.append(r5.getName());
        r7.append("/\n");
        File[] r8 = r5.listFiles();
        if (r8 != null) goto L9;
        return;
    L9:
        int r0 = 0;
        int r1 = r8.length;
    L10:
        if (r0 >= r1) goto L16;
        File r2 = r8[r0];
        if (r2.isDirectory() == false) goto L14;
        printDirectoryTree(r2, r6 + 1, r7);
    L15:
        r0 = r0 + 1;
        goto L10
    L14:
        Intrinsics.checkNotNullExpressionValue(r2, "file");
        printFile(r2, r6 + 1, r7);
        goto L15
    L16:
        return;
    L18:
        throw new IllegalArgumentException("folder is not a Directory".toString());
    }

    private final void printFile(File r1, int r2, StringBuilder r3) {
        r3.append(getIndentString(r2));
        r3.append("+--");
        r3.append(r1.getName());
        r3.append('\n');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00ad: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:41:0x00ad */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.vungle.ads.internal.util.i] */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.vungle.ads.internal.util.i] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.vungle.ads.internal.util.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.vungle.ads.internal.util.i$a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JvmStatic
    @Nullable
    public static final <T> T readSerializable(@NotNull File r8) {
        Intrinsics.checkNotNullParameter(r8, "file");
        ?? r1 = r8.exists();
        Closeable r2 = null;
        if (r1 != 0) goto L52;
        return null;
    L52:
        r1 = new FileInputStream(r8);     // Catch: Throwable -> L24 Exception -> L26 ClassNotFoundException -> L29 IOException -> L33
        ObjectInputStream r3 = objectInputStreamProvider.provideObjectInputStream(r1);     // Catch: Throwable -> L16 Exception -> L18 ClassNotFoundException -> L20 IOException -> L22
        T r9 = (T) r3.readObject();
        ?? r0 = INSTANCE;
        r0.closeQuietly(r3);
        r0.closeQuietly(r1);
        return r9;
    L14:
        e = e;
    L35:
        o.a r5 = o.Companion;     // Catch: Throwable -> L40
        String r6 = TAG;     // Catch: Throwable -> L40
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Throwable -> L40
        String r4 = "IOException: " + e.getMessage();     // Catch: Throwable -> L40
        ?? r7 = r1;
    L32:
        r5.e(r6, r4);     // Catch: Throwable -> L40
        ?? r10 = INSTANCE;
        r10.closeQuietly(r3);
        r10.closeQuietly(r7);
        delete(r8);     // Catch: IOException -> L44
    L39:
        return null;
    L12:
        e = e;
    L31:
        r5 = o.Companion;     // Catch: Throwable -> L40
        r6 = TAG;     // Catch: Throwable -> L40
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Throwable -> L40
        r4 = "ClassNotFoundException: " + e.getMessage();     // Catch: Throwable -> L40
        r7 = r1;
    L10:
        e = e;
    L28:
        r5 = o.Companion;     // Catch: Throwable -> L40
        r6 = TAG;     // Catch: Throwable -> L40
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Throwable -> L40
        r4 = "cannot read serializable " + e.getMessage();     // Catch: Throwable -> L40
        r7 = r1;
        goto L32
    L22:
        e = e;
        r3 = null;
    L20:
        e = e;
        r3 = null;
    L18:
        e = e;
        r3 = null;
    L16:
        th = th;
    L42:
        ?? r11 = INSTANCE;
        r11.closeQuietly(r2);
        r11.closeQuietly(r1);
        throw th;
    L33:
        e = e;
        r1 = 0;
        r3 = null;
    L29:
        e = e;
        r1 = 0;
        r3 = null;
    L26:
        e = e;
        r1 = 0;
        r3 = null;
    L24:
        th = th;
        r1 = 0;
    L40:
        th = th;
        r2 = r3;
        goto L42
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JvmStatic
    public static final void writeSerializable(@NotNull File r4, @Nullable Serializable r5) {
        Intrinsics.checkNotNullParameter(r4, "file");
        if (r4.exists() == false) goto L5;
        deleteAndLogIfFailed(r4);
    L5:
        if (r5 != null) goto L7;
        return;
    L7:
        OutputStream r0 = null;
        OutputStream r1 = new FileOutputStream(r4);     // Catch: Throwable -> L21 IOException -> L23
    L37:
        ObjectOutputStream r6 = new ObjectOutputStream(r1);     // Catch: Throwable -> L16 IOException -> L18
    L39:
        r6.writeObject(r5);     // Catch: Throwable -> L12 IOException -> L14
        r6.reset();     // Catch: Throwable -> L12 IOException -> L14
        i r7 = INSTANCE;
        r7.closeQuietly(r6);
        r7.closeQuietly(r1);
        return;
    L14:
        e = e;
    L20:
        r0 = r1;
    L33:
        o.a r2 = o.Companion;     // Catch: Throwable -> L28
        String r3 = TAG;     // Catch: Throwable -> L28
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");     // Catch: Throwable -> L28
        r2.e(r3, String.valueOf(e.getMessage()));     // Catch: Throwable -> L28
        i r8 = INSTANCE;
        r8.closeQuietly(r6);
        r8.closeQuietly(r0);
        return;
    L28:
        th = th;
        r1 = r0;
    L30:
        r0 = r6;
    L31:
        i r9 = INSTANCE;
        r9.closeQuietly(r0);
        r9.closeQuietly(r1);
        throw th;
    L12:
        th = th;
    L18:
        e = e;
        r6 = null;
    L16:
        th = th;
    L23:
        e = e;
        r6 = null;
    L21:
        th = th;
        r1 = null;
        goto L31
    }

    public final void closeQuietly(@Nullable Closeable r1) {
        if (r1 == null) goto L8;
        r1.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    @NotNull
    public final List<Class<?>> getAllowedClasses$vungle_ads_release() {
        return allowedClasses;
    }

    @VisibleForTesting
    @NotNull
    public final a getObjectInputStreamProvider() {
        return objectInputStreamProvider;
    }

    @NotNull
    public final String guessFileName(@NotNull String r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        String r4 = URLUtil.guessFileName(r2, null, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "guessFileName(url, null, ext)");
        return r4;
    }

    public final boolean isValidUrl(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return false;
    L11:
        if (HttpUrl.Companion.parse(r4) == null) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r4.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Nullable
    public final String readString(@NotNull File r6) {
        Intrinsics.checkNotNullParameter(r6, "file");
        if (r6.exists() == true) goto L14;
        return null;
    L14:
        return kotlin.io.g.k(r6, null, 1, null);
    L10:
        e = e;
        o.a r1 = o.Companion;
        String r3 = TAG;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        StringBuilder r0 = new StringBuilder();
        String r4 = "IOException: ";
    L12:
        r0.append(r4);
        r0.append(e.getMessage());
        r1.e(r3, r0.toString());
        return null;
    L8:
        e = e;
        r1 = o.Companion;
        r3 = TAG;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r0 = new StringBuilder();
        r4 = "cannot read string ";
        goto L12
    }

    @VisibleForTesting
    public final void setObjectInputStreamProvider(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        objectInputStreamProvider = r2;
    }

    public final long size(@Nullable File r7) {
        long r0 = 0;
        if (r7 != null) goto L5;
        return 0;
    L5:
        if (r7.exists() == true) goto L8;
        return 0;
    L8:
        if (r7.isDirectory() == false) goto L22;
        File[] r8 = r7.listFiles();
        if (r8 == null) goto L20;
        int r3 = 0;
        if (r8.length != 0) goto L14;
        boolean r2 = true;
    L16:
        if ((!r2) == false) goto L20;
        int r4 = r8.length;
    L18:
        if (r3 >= r4) goto L20;
        r0 = r0 + size(r8[r3]);
        r3 = r3 + 1;
        goto L18
    L14:
        r2 = false;
    L20:
        return r0;
    L22:
        return r7.length();
    }

    public final void writeString(@NotNull File r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "file");
        if (r4 != null) goto L10;
        return;
    L10:
        kotlin.io.g.m(r3, r4, kotlin.text.b.b);     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        o.a r5 = o.Companion;
        String r0 = TAG;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r5.e(r0, String.valueOf(e.getMessage()));
    }
}
