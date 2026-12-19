package androidx.work.impl.model;

import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.room.TypeConverter;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class v {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;
        static final /* synthetic */ int[] c = null;
        static final /* synthetic */ int[] d = null;

        static {
            int[] r0 = new int[OutOfQuotaPolicy.values().length];
            d = r0;
            r0[OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L26
        L55:
            d[OutOfQuotaPolicy.DROP_WORK_REQUEST.ordinal()] = 2;     // Catch: NoSuchFieldError -> L27
        L6:
            int[] r2 = new int[NetworkType.values().length];
            c = r2;
            r2[NetworkType.NOT_REQUIRED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L28
        L59:
            c[NetworkType.CONNECTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L29
        L69:
            c[NetworkType.UNMETERED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L30
        L43:
            c[NetworkType.NOT_ROAMING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L31
        L63:
            c[NetworkType.METERED.ordinal()] = 5;     // Catch: NoSuchFieldError -> L32
        L15:
            int[] r5 = new int[BackoffPolicy.values().length];
            b = r5;
            r5[BackoffPolicy.EXPONENTIAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L33
        L51:
            b[BackoffPolicy.LINEAR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L34
        L18:
            int[] r6 = new int[WorkInfo.State.values().length];
            a = r6;
            r6[WorkInfo.State.ENQUEUED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L35
        L47:
            a[WorkInfo.State.RUNNING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L36
        L61:
            a[WorkInfo.State.SUCCEEDED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L37
        L67:
            a[WorkInfo.State.FAILED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L38
        L41:
            a[WorkInfo.State.BLOCKED.ordinal()] = 5;     // Catch: NoSuchFieldError -> L39
        L57:
            a[WorkInfo.State.CANCELLED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L40
            return;
        }
    }

    @TypeConverter
    public static int a(BackoffPolicy r3) {
        int r0 = a.b[r3.ordinal()];
        if (r0 != 1) goto L5;
        return 0;
    L5:
        if (r0 != 2) goto L8;
        return 1;
    L8:
        throw new IllegalArgumentException("Could not convert " + r3 + " to int");
    }

    @TypeConverter
    public static androidx.work.c b(byte[] r6) {
        androidx.work.c r0 = new androidx.work.c();
        if (r6 != null) goto L5;
        return r0;
    L5:
        ByteArrayInputStream r1 = new ByteArrayInputStream(r6);
        ObjectInputStream r2 = new ObjectInputStream(r1);     // Catch: Throwable -> L19 IOException -> L21
        int r7 = r2.readInt();     // Catch: IOException -> L17 Throwable -> L34
    L8:
        if (r7 <= 0) goto L55;
        r0.a(Uri.parse(r2.readUTF()), r2.readBoolean());     // Catch: IOException -> L17 Throwable -> L34
        r7 = r7 - 1;
        goto L8
    L55:
        r2.close();     // Catch: IOException -> L13
    L15:
        r1.close();     // Catch: IOException -> L31
    L52:
    L33:
        return r0;
    L13:
        e = move-exception;
        e.printStackTrace();
    L17:
        IOException e = e;
    L23:
        e.printStackTrace();     // Catch: Throwable -> L34
        if (r2 != null) goto L45;
    L29:
        r1.close();     // Catch: IOException -> L31
        goto L52
    L45:
        r2.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        e.printStackTrace();
    L34:
        Throwable th = th;
    L35:
        if (r2 != null) goto L57;
    L49:
        r1.close();     // Catch: IOException -> L42
        throw th;
    L42:
        e = move-exception;
        e.printStackTrace();
        throw th;
    L57:
        r2.close();     // Catch: IOException -> L38
    L38:
        e = move-exception;
        e.printStackTrace();
        goto L49
    L31:
        e = move-exception;
        e.printStackTrace();
    L21:
        e = move-exception;
        r2 = null;
        e = e;
    L19:
        th = move-exception;
        r2 = null;
        th = th;
        goto L35
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @TypeConverter
    public static byte[] c(androidx.work.c r4) {
        ?? r1 = 0;
        ObjectOutputStream r2 = null;
        r1 = 0;
        if (r4.c() != 0) goto L5;
        return null;
    L5:
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        ObjectOutputStream r3 = new ObjectOutputStream(r0);     // Catch: Throwable -> L22 IOException -> L24
        r3.writeInt(r4.c());     // Catch: Throwable -> L18 IOException -> L20
        Iterator<androidx.work.c.a> r5 = r4.b().iterator();     // Catch: Throwable -> L18 IOException -> L20
    L8:
        boolean r6 = r5.hasNext();     // Catch: Throwable -> L18 IOException -> L20
        if (r6 == false) goto L54;
        androidx.work.c.a r7 = r5.next();     // Catch: Throwable -> L18 IOException -> L20
        r3.writeUTF(r7.a().toString());     // Catch: Throwable -> L18 IOException -> L20
        r3.writeBoolean(r7.b());     // Catch: Throwable -> L18 IOException -> L20
    L54:
        r3.close();     // Catch: IOException -> L14
    L16:
        r0.close();     // Catch: IOException -> L33
        r1 = r6;
    L51:
    L35:
        return r0.toByteArray();
    L14:
        e = move-exception;
        e.printStackTrace();
    L20:
        e = e;
        r2 = r3;
    L25:
        e.printStackTrace();     // Catch: Throwable -> L22
        if (r2 != null) goto L59;
    L31:
        r0.close();     // Catch: IOException -> L33
        r1 = r2;
        goto L51
    L59:
        r2.close();     // Catch: IOException -> L29
    L29:
        e = move-exception;
        e.printStackTrace();
    L18:
        th = th;
        r1 = r3;
    L37:
        if (r1 == 0) goto L57;
        r1.close();     // Catch: IOException -> L40
    L40:
        e = move-exception;
        e.printStackTrace();
    L57:
        r0.close();     // Catch: IOException -> L44
        throw th;
    L44:
        e = move-exception;
        e.printStackTrace();
        throw th;
    L22:
        th = th;
    L24:
        e = e;
    L33:
        e = move-exception;
        e.printStackTrace();
        goto L35
    }

    @TypeConverter
    public static BackoffPolicy d(int r3) {
        if (r3 == 0) goto L10;
        if (r3 != 1) goto L8;
        return BackoffPolicy.LINEAR;
    L8:
        throw new IllegalArgumentException("Could not convert " + r3 + " to BackoffPolicy");
    L10:
        return BackoffPolicy.EXPONENTIAL;
    }

    @TypeConverter
    public static NetworkType e(int r3) {
        if (r3 == 0) goto L28;
        if (r3 == 1) goto L26;
        if (r3 == 2) goto L24;
        if (r3 == 3) goto L22;
        if (r3 == 4) goto L20;
        if (Build.VERSION.SDK_INT < 30) goto L18;
        if (r3 != 5) goto L18;
        return NetworkType.TEMPORARILY_UNMETERED;
    L18:
        throw new IllegalArgumentException("Could not convert " + r3 + " to NetworkType");
    L20:
        return NetworkType.METERED;
    L22:
        return NetworkType.NOT_ROAMING;
    L24:
        return NetworkType.UNMETERED;
    L26:
        return NetworkType.CONNECTED;
    L28:
        return NetworkType.NOT_REQUIRED;
    }

    @NonNull
    @TypeConverter
    public static OutOfQuotaPolicy f(int r3) {
        if (r3 == 0) goto L10;
        if (r3 != 1) goto L8;
        return OutOfQuotaPolicy.DROP_WORK_REQUEST;
    L8:
        throw new IllegalArgumentException("Could not convert " + r3 + " to OutOfQuotaPolicy");
    L10:
        return OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
    }

    @TypeConverter
    public static WorkInfo.State g(int r3) {
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L24;
        if (r3 == 2) goto L22;
        if (r3 == 3) goto L20;
        if (r3 == 4) goto L18;
        if (r3 != 5) goto L16;
        return WorkInfo.State.CANCELLED;
    L16:
        throw new IllegalArgumentException("Could not convert " + r3 + " to State");
    L18:
        return WorkInfo.State.BLOCKED;
    L20:
        return WorkInfo.State.FAILED;
    L22:
        return WorkInfo.State.SUCCEEDED;
    L24:
        return WorkInfo.State.RUNNING;
    L26:
        return WorkInfo.State.ENQUEUED;
    }

    @TypeConverter
    public static int h(NetworkType r3) {
        int r0 = a.c[r3.ordinal()];
        if (r0 != 1) goto L5;
        return 0;
    L5:
        if (r0 != 2) goto L7;
        return 1;
    L7:
        if (r0 != 3) goto L9;
        return 2;
    L9:
        if (r0 != 4) goto L11;
        return 3;
    L11:
        if (r0 != 5) goto L13;
        return 4;
    L13:
        if (Build.VERSION.SDK_INT < 30) goto L18;
        if (r3 != NetworkType.TEMPORARILY_UNMETERED) goto L18;
        return 5;
    L18:
        throw new IllegalArgumentException("Could not convert " + r3 + " to int");
    }

    @TypeConverter
    public static int i(@NonNull OutOfQuotaPolicy r3) {
        int r0 = a.d[r3.ordinal()];
        if (r0 != 1) goto L5;
        return 0;
    L5:
        if (r0 != 2) goto L8;
        return 1;
    L8:
        throw new IllegalArgumentException("Could not convert " + r3 + " to int");
    }

    @TypeConverter
    public static int j(WorkInfo.State r3) {
        switch(a.a[r3.ordinal()]) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        return 5;
    L8:
        return 4;
    L10:
        return 3;
    L12:
        return 2;
    L14:
        return 1;
    L16:
        return 0;
    L5:
        throw new IllegalArgumentException("Could not convert " + r3 + " to int");
    }
}
