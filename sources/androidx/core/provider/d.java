package androidx.core.provider;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.FontResourcesParserCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class d {
    private static final Comparator<byte[]> a = null;

    @RequiresApi
    static class a {
        @DoNotInline
        static Cursor a(ContentResolver r7, Uri r8, String[] r9, String r10, String[] r11, String r12, Object r13) {
            return r7.query(r8, r9, r10, r11, r12, (CancellationSignal) r13);
        }
    }

    static {
        a = new c();
    }

    public static /* synthetic */ int a(byte[] r0, byte[] r1) {
        return g(r0, r1);
    }

    private static List<byte[]> b(Signature[] r4) {
        ArrayList r0 = new ArrayList();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(r4[r2].toByteArray());
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    private static boolean c(List<byte[]> r4, List<byte[]> r5) {
        if (r4.size() == r5.size()) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        if (Arrays.equals(r4.get(r0), r5.get(r0)) == false) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    private static List<List<byte[]>> d(e r1, Resources r2) {
        if (r1.b() == null) goto L7;
        return r1.b();
    L7:
        return FontResourcesParserCompat.c(r2, r1.c());
    }

    @NonNull
    static FontsContractCompat.a e(@NonNull Context r2, @NonNull e r3, @Nullable CancellationSignal r4) throws PackageManager.NameNotFoundException {
        ProviderInfo r0 = f(r2.getPackageManager(), r3, r2.getResources());
        if (r0 != null) goto L7;
        return FontsContractCompat.a.a(1, null);
    L7:
        return FontsContractCompat.a.a(0, h(r2, r3, r0.authority, r4));
    }

    @Nullable
    @VisibleForTesting
    static ProviderInfo f(@NonNull PackageManager r5, @NonNull e r6, @Nullable Resources r7) throws PackageManager.NameNotFoundException {
        String r0 = r6.e();
        int r1 = 0;
        ProviderInfo r2 = r5.resolveContentProvider(r0, 0);
        if (r2 == null) goto L18;
        if (r2.packageName.equals(r6.f()) == false) goto L16;
        List<byte[]> r8 = b(r5.getPackageInfo(r2.packageName, 64).signatures);
        Collections.sort(r8, a);
        List<List<byte[]>> r9 = d(r6, r7);
    L8:
        if (r1 >= r9.size()) goto L13;
        ArrayList r10 = new ArrayList(r9.get(r1));
        Collections.sort(r10, a);
        if (c(r8, r10) == true) goto L11;
        r1 = r1 + 1;
        goto L8
    L11:
        return r2;
    L13:
        return null;
    L16:
        throw new PackageManager.NameNotFoundException("Found content provider " + r0 + ", but package was not " + r6.f());
    L18:
        throw new PackageManager.NameNotFoundException("No package found for authority: " + r0);
    }

    private static /* synthetic */ int g(byte[] r4, byte[] r5) {
        if (r4.length != r5.length) goto L5;
        int r1 = 0;
    L8:
        if (r1 >= r4.length) goto L14;
        byte r2 = r4[r1];
        byte r3 = r5[r1];
        if (r2 != r3) goto L12;
        r1 = r1 + 1;
        goto L8
    L12:
        return r2 - r3;
    L14:
        return 0;
    L5:
        return r4.length - r5.length;
    }

    @NonNull
    @VisibleForTesting
    static FontsContractCompat.b[] h(Context r16, e r17, String r18, CancellationSignal r19) {
        ArrayList r1 = new ArrayList();
        Uri r2 = new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority(r18).build();
        Uri r0 = new Uri.Builder().scheme(RemoteMessageConst.Notification.CONTENT).authority(r18).appendPath("file").build();
        Cursor r3 = null;
        r3 = a.a(r16.getContentResolver(), r2, new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"}, "query = ?", new String[]{r17.g()}, null, r19);     // Catch: Throwable -> L36
        if (r3 != null) goto L6;
    L32:
        if (r3 == null) goto L35;
        r3.close();
    L35:
        return (FontsContractCompat.b[]) r1.toArray(new FontsContractCompat.b[0]);
    L6:
        if (r3.getCount() <= 0) goto L32;
        int r4 = r3.getColumnIndex("result_code");     // Catch: Throwable -> L36
        ArrayList r5 = new ArrayList();     // Catch: Throwable -> L36
        int r6 = r3.getColumnIndex("_id");     // Catch: Throwable -> L36
        int r7 = r3.getColumnIndex("file_id");     // Catch: Throwable -> L36
        int r8 = r3.getColumnIndex("font_ttc_index");     // Catch: Throwable -> L36
        int r9 = r3.getColumnIndex("font_weight");     // Catch: Throwable -> L36
        int r10 = r3.getColumnIndex("font_italic");     // Catch: Throwable -> L36
    L8:
        if (r3.moveToNext() == false) goto L31;
        if (r4 == (-1)) goto L13;
        int r13 = r3.getInt(r4);     // Catch: Throwable -> L36
    L14:
        if (r8 == (-1)) goto L16;
        int r14 = r3.getInt(r8);     // Catch: Throwable -> L36
    L17:
        int r110 = r13;
        if (r7 != (-1)) goto L20;
        Uri r12 = ContentUris.withAppendedId(r2, r3.getLong(r6));     // Catch: Throwable -> L36
    L21:
        if (r9 == (-1)) goto L23;
        int r15 = r3.getInt(r9);     // Catch: Throwable -> L36
    L24:
        if (r10 != (-1)) goto L26;
    L28:
        boolean r111 = false;
    L29:
        r5.add(FontsContractCompat.b.a(r12, r14, r15, r111, r110));     // Catch: Throwable -> L36
        goto L8
    L26:
        if (r3.getInt(r10) != 1) goto L28;
        r111 = true;
        goto L29
    L23:
        r15 = 400;
        goto L24
    L20:
        r12 = ContentUris.withAppendedId(r0, r3.getLong(r7));     // Catch: Throwable -> L36
        goto L21
    L16:
        r14 = 0;
        goto L17
    L13:
        r13 = 0;
        goto L14
    L31:
        r1 = r5;
    L36:
        th = move-exception;
        if (r3 == null) goto L39;
        r3.close();
    L39:
        throw th;
    }
}
