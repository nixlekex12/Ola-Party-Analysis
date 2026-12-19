package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CloudMessagingReceiver extends BroadcastReceiver {
    private final ExecutorService zza;

    public static final class IntentActionKeys {
        private IntentActionKeys() {
        }
    }

    public static final class IntentKeys {
        private IntentKeys() {
        }
    }

    public CloudMessagingReceiver() {
        com.google.android.gms.internal.cloudmessaging.zze.zza();
        NamedThreadFactory r7 = new NamedThreadFactory("firebase-iid-executor");
        g r10 = new g(1, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), r7, "\u200bcom.google.android.gms.cloudmessaging.CloudMessagingReceiver", "com.google.android.gms.cloudmessaging.CloudMessagingReceiver#<init>");
        r10.allowCoreThreadTimeOut(true);
        this.zza = Executors.unconfigurableExecutorService(r10);
    }

    @WorkerThread
    private final int zzb(@NonNull Context r4, @NonNull Intent r5) {
        if (r5.getExtras() != null) goto L6;
        return 500;
    L6:
        String r1 = r5.getStringExtra("google.message_id");
        if (TextUtils.isEmpty(r1) == false) goto L9;
        Task<Void> r0 = Tasks.forResult(null);
    L10:
        int r6 = onMessageReceive(r4, new CloudMessage(r5));
        Tasks.await(r0, TimeUnit.SECONDS.toMillis(1), TimeUnit.MILLISECONDS);     // Catch: Throwable -> L13 InterruptedException -> L15 ExecutionException -> L17
    L19:
        return r6;
    L13:
        e = move-exception;
        String r7 = String.valueOf(e);
        StringBuilder r2 = new StringBuilder(r7.length() + 20);
        r2.append("Message ack failed: ");
        r2.append(r7);
        Log.w("CloudMessagingReceiver", r2.toString());
        goto L19
    L9:
        Bundle r3 = new Bundle();
        r3.putString("google.message_id", r1);
        r0 = zzs.zzb(r4).zzc(2, r3);
        goto L10
    }

    @WorkerThread
    private final int zzc(@NonNull Context r4, @NonNull Intent r5) {
        PendingIntent r1 = (PendingIntent) r5.getParcelableExtra("pending_intent");
        if (r1 != null) goto L17;
    L7:
        Bundle r2 = r5.getExtras();
        if (r2 == null) goto L10;
        r2.remove("pending_intent");
    L12:
        if ("com.google.firebase.messaging.NOTIFICATION_DISMISS".equals(r5.getAction()) == false) goto L15;
        onNotificationDismissed(r4, r2);
        return -1;
    L15:
        Log.e("CloudMessagingReceiver", "Unknown notification action");
        return 500;
    L10:
        r2 = new Bundle();
        goto L12
    L17:
        r1.send();     // Catch: PendingIntent.CanceledException -> L6
    L6:
        Log.e("CloudMessagingReceiver", "Notification pending intent canceled");
        goto L7
    }

    @NonNull
    protected Executor getBroadcastExecutor() {
        return this.zza;
    }

    @WorkerThread
    protected abstract int onMessageReceive(@NonNull Context r1, @NonNull CloudMessage r2);

    @WorkerThread
    protected void onNotificationDismissed(@NonNull Context r1, @NonNull Bundle r2) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull final Context r9, @NonNull final Intent r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        final boolean r4 = isOrderedBroadcast();
        final BroadcastReceiver.PendingResult r5 = goAsync();
        getBroadcastExecutor().execute(new zze(this, r10, r9, r4, r5));
    }

    public final /* synthetic */ void zza(@NonNull Intent r3, @NonNull Context r4, boolean r5, @NonNull BroadcastReceiver.PendingResult r6) {
        Parcelable r0 = r3.getParcelableExtra("wrapped_intent");     // Catch: Throwable -> L13
        if ((r0 instanceof Intent) == false) goto L5;
        Intent r1 = (Intent) r0;     // Catch: Throwable -> L13
    L6:
        if (r1 == null) goto L8;
        int r7 = zzc(r4, r1);     // Catch: Throwable -> L13
    L9:
        if (r5 == false) goto L11;
        r6.setResultCode(r7);     // Catch: Throwable -> L13
    L11:
        r6.finish();
        return;
    L8:
        r7 = zzb(r4, r3);     // Catch: Throwable -> L13
        goto L9
    L5:
        r1 = null;
    L13:
        th = move-exception;
        r6.finish();
        throw th;
    }
}
