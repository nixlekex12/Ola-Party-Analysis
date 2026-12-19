package com.yy.pushsvc.facknotification;

import android.content.Context;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.pushsvc.util.PushLog;
import com.yy.pushsvc.util.PushThreadPool;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes10.dex */
public class FakeNotificationCache {
    private NotificationEntity mEntity;

    public interface FakeEntityCallback {
        void onResult(@Nullable NotificationEntity r1);
    }

    FakeNotificationCache() {
    }

    public static /* synthetic */ void a(FakeNotificationCache r0, NotificationEntity r1, Context r2) {
        r0.lambda$saveEntity$2(r1, r2);
    }

    public static /* synthetic */ void b(FakeEntityCallback r0, NotificationEntity r1) {
        lambda$null$0(r0, r1);
    }

    public static /* synthetic */ void c(FakeNotificationCache r0, Context r1, FakeEntityCallback r2) {
        r0.lambda$getEntity$1(r1, r2);
    }

    private void clearCache(Context r4) {
        this.mEntity = null;     // Catch: Throwable -> L7
        File r0 = new File(getDiskCachePath(r4), "NotificationEntity");     // Catch: Throwable -> L7
        if (r0.exists() == false) goto L12;
        r0.delete();     // Catch: Throwable -> L7
        return;
    L12:
        return;
    L7:
        th = move-exception;
        PushLog.inst().e("ScreenCache", "clearCache fail", th);
    }

    private File getDiskCachePath(Context r3) {
        if ("mounted".equals(Environment.getExternalStorageState()) == false) goto L5;
    L8:
        File r0 = new File(r3.getExternalCacheDir(), "push_svc_dir");
    L10:
        if (r0.exists() == true) goto L12;
        r0.mkdirs();
    L12:
        return r0;
    L5:
        if (Environment.isExternalStorageRemovable() == false) goto L8;
        r0 = new File(r3.getCacheDir(), "push_svc_dir");
        goto L10
    }

    private NotificationEntity getEntityFromDisk(Context r7) {
        File r1 = new File(getDiskCachePath(r7), "NotificationEntity");     // Catch: Throwable -> L18
        if (r1.exists() == true) goto L6;
        return null;
    L6:
        FileInputStream r8 = new FileInputStream(r1);     // Catch: Throwable -> L18
        ObjectInputStream r2 = new ObjectInputStream(r8);     // Catch: Throwable -> L16
        NotificationEntity r3 = (NotificationEntity) r2.readObject();     // Catch: Throwable -> L14
        r8.close();     // Catch: IOException -> L11
        r2.close();     // Catch: IOException -> L11
    L54:
        return r3;
    L11:
        e = move-exception;
        e.printStackTrace();
    L14:
        th = th;
    L48:
        PushLog.inst().e("ScreenCache", "getEntityFromDisk fail", th);     // Catch: Throwable -> L30
        if (r8 != null) goto L40;
    L25:
        if (r2 == null) goto L55;
        r2.close();     // Catch: IOException -> L23
        return null;
    L23:
        e = move-exception;
        e.printStackTrace();
        return null;
    L55:
        return null;
    L40:
        r8.close();     // Catch: IOException -> L23
    L30:
        th = move-exception;
        if (r8 != null) goto L52;
    L35:
        if (r2 == null) goto L39;
        r2.close();     // Catch: IOException -> L33
    L33:
        e = move-exception;
        e.printStackTrace();
    L39:
        throw th;
    L52:
        r8.close();     // Catch: IOException -> L33
    L16:
        th = th;
        r2 = null;
    L18:
        th = th;
        r8 = null;
        r2 = null;
        goto L48
    }

    private /* synthetic */ void lambda$getEntity$1(Context r3, final FakeEntityCallback r4) {
        final NotificationEntity r0 = this.mEntity;     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = getEntityFromDisk(r3);     // Catch: Throwable -> L8
        this.mEntity = r0;     // Catch: Throwable -> L8
    L6:
        clearCache(r3);     // Catch: Throwable -> L8
        PushThreadPool.getMainExecutor().execute(new c(r4, r0));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        PushLog.inst().e("ScreenCache", "getEntity fail", th);
    }

    private static /* synthetic */ void lambda$null$0(FakeEntityCallback r0, NotificationEntity r1) {
        r0.onResult(r1);
    }

    private /* synthetic */ void lambda$saveEntity$2(NotificationEntity r6, Context r7) {
        NotificationEntity r0 = this.mEntity;     // Catch: Throwable -> L12
        if (r0 == null) goto L8;
        if (r6 == null) goto L8;
        if (r0.msgId != r6.msgId) goto L8;
        return;
    L8:
        if (r7 != null) goto L10;
        return;
    L10:
        this.mEntity = r6;     // Catch: Throwable -> L12
        saveToDisk(r7, r6);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        PushLog.inst().e("ScreenCache", "saveEntity fail", th);
    }

    private void saveToDisk(Context r5, NotificationEntity r6) {
        FileOutputStream r0 = null;
        File r1 = new File(getDiskCachePath(r5), "NotificationEntity");     // Catch: Throwable -> L16
        if (r1.exists() == false) goto L6;
        r1.delete();     // Catch: Throwable -> L16
    L6:
        r1.createNewFile();     // Catch: Throwable -> L16
        FileOutputStream r7 = new FileOutputStream(r1);     // Catch: Throwable -> L16
        ObjectOutputStream r2 = new ObjectOutputStream(r7);     // Catch: Throwable -> L13
        r2.writeObject(r6);     // Catch: Throwable -> L11
        r2.flush();     // Catch: Throwable -> L11
        r7.close();     // Catch: IOException -> L21
        r2.close();     // Catch: IOException -> L21
        return;
    L11:
        th = th;
    L15:
        r0 = r7;
        th = th;
    L41:
        PushLog.inst().e("ScreenCache", "saveToDisk fail", th);     // Catch: Throwable -> L28
        if (r0 == null) goto L23;
        r0.close();     // Catch: IOException -> L21
    L23:
        if (r2 == null) goto L48;
        r2.close();     // Catch: IOException -> L21
        return;
    L48:
        return;
    L28:
        th = move-exception;
        if (r0 != null) goto L44;
    L33:
        if (r2 == null) goto L37;
        r2.close();     // Catch: IOException -> L31
    L31:
        e = move-exception;
        e.printStackTrace();
    L37:
        throw th;
    L44:
        r0.close();     // Catch: IOException -> L31
    L13:
        th = th;
        r2 = null;
    L21:
        e = move-exception;
        e.printStackTrace();
        return;
    L16:
        th = th;
        r2 = null;
        goto L41
    }

    public void getEntity(final Context r3, @NonNull final FakeEntityCallback r4) {
        PushThreadPool.getPool().executeQueue(new a(this, r3, r4));
    }

    public void saveEntity(final Context r3, final NotificationEntity r4) {
        PushThreadPool.getPool().executeQueue(new b(this, r4, r3));
    }
}
