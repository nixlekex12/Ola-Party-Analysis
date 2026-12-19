package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.annotation.DoNotInline;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.libjpegturbo.turbojpeg.TJ;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {
    private static final String[] c = null;
    private static final File d = null;

    @GuardedBy
    private static final HashMap<String, b> f = null;
    private b a;
    private int b;

    @RequiresApi
    static class a {
        @DoNotInline
        static File[] a(Context r0) {
            return r0.getExternalMediaDirs();
        }
    }

    interface b {
        Uri a(File r1);

        File b(Uri r1);
    }

    static class c implements b {
        private final String a;
        private final HashMap<String, File> b;

        c(String r2) {
            this.b = new HashMap();
            this.a = r2;
        }

        @Override // androidx.core.content.FileProvider.b
        public Uri a(File r6) {
            String r7 = r6.getCanonicalPath();     // Catch: IOException -> L21
            Map.Entry<String, File> r0 = null;
            Iterator<Map.Entry<String, File>> r1 = this.b.entrySet().iterator();
        L5:
            if (r1.hasNext() == false) goto L12;
            Map.Entry<String, File> r2 = r1.next();
            String r3 = r2.getValue().getPath();
            if (r7.startsWith(r3) == false) goto L5;
            if (r0 == null) goto L11;
            if (r3.length() <= r0.getValue().getPath().length()) goto L5;
        L11:
            r0 = r2;
            goto L5
        L12:
            if (r0 == null) goto L20;
            String r4 = r0.getValue().getPath();
            boolean r5 = r4.endsWith("/");
            int r8 = r4.length();
            if (r5 == true) goto L18;
            r8 = r8 + 1;
        L18:
            return new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority(this.a).encodedPath(Uri.encode(r0.getKey()) + '/' + Uri.encode(r7.substring(r8), "/")).build();
        L20:
            throw new IllegalArgumentException("Failed to find configured root that contains " + r7);
        L22:
            throw new IllegalArgumentException("Failed to resolve canonical path for " + r6);
        }

        @Override // androidx.core.content.FileProvider.b
        public File b(Uri r5) {
            String r0 = r5.getEncodedPath();
            int r1 = r0.indexOf(47, 1);
            String r3 = Uri.decode(r0.substring(1, r1));
            String r2 = Uri.decode(r0.substring(r1 + 1));
            File r4 = this.b.get(r3);
            if (r4 == null) goto L14;
            File r6 = new File(r4, r2);
            File r7 = r6.getCanonicalFile();     // Catch: IOException -> L11
            if (r7.getPath().startsWith(r4.getPath()) == false) goto L10;
            return r7;
        L10:
            throw new SecurityException("Resolved path jumped beyond configured root");
        L12:
            throw new IllegalArgumentException("Failed to resolve canonical path for " + r6);
        L14:
            throw new IllegalArgumentException("Unable to find configured root for " + r5);
        }

        void c(String r4, File r5) {
            if (TextUtils.isEmpty(r4) == true) goto L11;
            this.b.put(r4, r5.getCanonicalFile());
            return;
        L7:
            e = move-exception;
            throw new IllegalArgumentException("Failed to resolve canonical path for " + r5, e);
        L11:
            throw new IllegalArgumentException("Name must not be empty");
        }
    }

    static {
        c = new String[]{"_display_name", "_size"};
        d = new File("/");
        f = new HashMap();
    }

    public FileProvider() {
    }

    private static File a(File r4, String... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        String r2 = r5[r1];
        if (r2 == null) goto L7;
        r4 = new File(r4, r2);
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        return r4;
    }

    private static Object[] b(Object[] r2, int r3) {
        Object[] r0 = new Object[r3];
        System.arraycopy(r2, 0, r0, 0, r3);
        return r0;
    }

    private static String[] c(String[] r2, int r3) {
        String[] r0 = new String[r3];
        System.arraycopy(r2, 0, r0, 0, r3);
        return r0;
    }

    @VisibleForTesting
    static XmlResourceParser d(Context r2, String r3, @Nullable ProviderInfo r4, int r5) {
        if (r4 == null) goto L13;
        if (r4.metaData != null) goto L7;
        if (r5 == 0) goto L7;
        Bundle r6 = new Bundle(1);
        r4.metaData = r6;
        r6.putInt("android.support.FILE_PROVIDER_PATHS", r5);
    L7:
        XmlResourceParser r7 = r4.loadXmlMetaData(r2.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (r7 == null) goto L11;
        return r7;
    L11:
        throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    L13:
        throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + r3);
    }

    private static b e(Context r2, String r3, int r4) {
        HashMap<String, b> r0 = f;
        monitor-enter(r0);
        b r1 = r0.get(r3);     // Catch: Throwable -> L16
        if (r1 == null) goto L20;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r1;
    L20:
        r1 = h(r2, r3, r4);     // Catch: XmlPullParserException -> L8 IOException -> L11 Throwable -> L16
        r0.put(r3, r1);     // Catch: Throwable -> L16
        goto L14
    L8:
        e = move-exception;
        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);     // Catch: Throwable -> L16
    L11:
        e = move-exception;
        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public static Uri f(@NonNull Context r1, @NonNull String r2, @NonNull File r3) {
        return e(r1, r2, 0).a(r3);
    }

    private static int g(String r3) {
        if ("r".equals(r3) == false) goto L6;
        return 268435456;
    L6:
        if ("w".equals(r3) == false) goto L8;
    L21:
        return 738197504;
    L8:
        if ("wt".equals(r3) == true) goto L21;
        if ("wa".equals(r3) == false) goto L14;
        return 704643072;
    L14:
        if ("rw".equals(r3) == false) goto L17;
        return 939524096;
    L17:
        if ("rwt".equals(r3) == false) goto L20;
        return 1006632960;
    L20:
        throw new IllegalArgumentException("Invalid mode: " + r3);
    }

    private static b h(Context r7, String r8, int r9) throws IOException, XmlPullParserException {
        c r0 = new c(r8);
        XmlResourceParser r10 = d(r7, r8, r7.getPackageManager().resolveContentProvider(r8, TJ.FLAG_FORCESSE3), r9);
    L3:
        int r11 = r10.next();
        if (r11 == 1) goto L36;
        if (r11 != 2) goto L3;
        String r12 = r10.getName();
        File r2 = null;
        String r3 = r10.getAttributeValue(null, "name");
        String r4 = r10.getAttributeValue(null, "path");
        if ("root-path".equals(r12) == false) goto L11;
        r2 = d;
    L34:
        if (r2 == null) goto L3;
        r0.c(r3, a(r2, new String[]{r4}));
        goto L3
    L11:
        if ("files-path".equals(r12) == false) goto L14;
        r2 = r7.getFilesDir();
        goto L34
    L14:
        if ("cache-path".equals(r12) == false) goto L17;
        r2 = r7.getCacheDir();
        goto L34
    L17:
        if ("external-path".equals(r12) == false) goto L20;
        r2 = Environment.getExternalStorageDirectory();
        goto L34
    L20:
        if ("external-files-path".equals(r12) == false) goto L25;
        File[] r13 = ContextCompat.getExternalFilesDirs(r7, null);
        if (r13.length <= 0) goto L34;
        r2 = r13[0];
        goto L34
    L25:
        if ("external-cache-path".equals(r12) == false) goto L30;
        File[] r14 = ContextCompat.getExternalCacheDirs(r7);
        if (r14.length <= 0) goto L34;
        r2 = r14[0];
        goto L34
    L30:
        if ("external-media-path".equals(r12) == false) goto L34;
        File[] r15 = a.a(r7);
        if (r15.length <= 0) goto L34;
        r2 = r15[0];
        goto L34
    L36:
        return r0;
    }

    @Override // android.content.ContentProvider
    public void attachInfo(@NonNull Context r2, @NonNull ProviderInfo r3) {
        super.attachInfo(r2, r3);
        if (r3.exported == true) goto L18;
        if (r3.grantUriPermissions == false) goto L16;
        String r4 = r3.authority.split(";")[0];
        HashMap<String, b> r0 = f;
        monitor-enter(r0);
        r0.remove(r4);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        this.a = e(r2, r4, this.b);
        return;
    L12:
        th = move-exception;
        throw th;
    L16:
        throw new SecurityException("Provider must grant uri permissions");
    L18:
        throw new SecurityException("Provider must not be exported");
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri r1, @Nullable String r2, @Nullable String[] r3) {
        return this.a.b(r1).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri r3) {
        File r4 = this.a.b(r3);
        int r0 = r4.getName().lastIndexOf(46);
        if (r0 < 0) goto L7;
        String r5 = r4.getName().substring(r0 + 1);
        String r6 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(r5);
        if (r6 == null) goto L9;
        return r6;
    L9:
        return "application/octet-stream";
    L7:
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(@NonNull Uri r1, @NonNull ContentValues r2) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    @SuppressLint({"UnknownNullness"})
    public ParcelFileDescriptor openFile(@NonNull Uri r2, @NonNull String r3) throws FileNotFoundException {
        return ParcelFileDescriptor.open(this.a.b(r2), g(r3));
    }

    @Override // android.content.ContentProvider
    @NonNull
    public Cursor query(@NonNull Uri r7, @Nullable String[] r8, @Nullable String r9, @Nullable String[] r10, @Nullable String r11) {
        File r12 = this.a.b(r7);
        String r13 = r7.getQueryParameter("displayName");
        if (r8 != null) goto L5;
        r8 = c;
    L5:
        String[] r14 = new String[r8.length];
        Object[] r15 = new Object[r8.length];
        int r0 = r8.length;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r1 >= r0) goto L19;
        String r3 = r8[r1];
        if ("_display_name".equals(r3) == false) goto L15;
        r14[r2] = "_display_name";
        int r4 = r2 + 1;
        if (r13 != null) goto L12;
        String r5 = r12.getName();
    L13:
        r15[r2] = r5;
    L17:
        r2 = r4;
    L18:
        r1 = r1 + 1;
        goto L6
    L12:
        r5 = r13;
        goto L13
    L15:
        if ("_size".equals(r3) == false) goto L18;
        r14[r2] = "_size";
        r4 = r2 + 1;
        r15[r2] = Long.valueOf(r12.length());
        goto L17
    L19:
        String[] r16 = c(r14, r2);
        Object[] r17 = b(r15, r2);
        MatrixCursor r18 = new MatrixCursor(r16, 1);
        r18.addRow(r17);
        return r18;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri r1, @NonNull ContentValues r2, @Nullable String r3, @Nullable String[] r4) {
        throw new UnsupportedOperationException("No external updates");
    }
}
