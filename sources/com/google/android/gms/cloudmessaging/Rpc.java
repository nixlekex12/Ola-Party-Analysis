package com.google.android.gms.cloudmessaging;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.h;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.taskexecutor.hook.c;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public class Rpc {
    private static int zza;
    private static PendingIntent zzb;
    private static final Executor zzc = null;
    private static final Pattern zzd = null;

    @GuardedBy
    private final h<String, TaskCompletionSource<Bundle>> zze;
    private final Context zzf;
    private final zzt zzg;
    private final ScheduledExecutorService zzh;
    private Messenger zzi;
    private Messenger zzj;
    private zzd zzk;

    static {
        zzc = zzz.zza;
        zzd = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    }

    public Rpc(@NonNull Context r5) {
        this.zze = new h();
        this.zzf = r5;
        this.zzg = new zzt(r5);
        this.zzi = new Messenger(new zzaa(this, Looper.getMainLooper()));
        c r6 = new c(1, "\u200bcom.google.android.gms.cloudmessaging.Rpc", "com.google.android.gms.cloudmessaging.Rpc#<init>");
        r6.setKeepAliveTime(60, TimeUnit.SECONDS);
        r6.allowCoreThreadTimeOut(true);
        this.zzh = r6;
    }

    static /* synthetic */ Task zza(Bundle r1) throws Exception {
        if (zzi(r1) == false) goto L7;
        return Tasks.forResult(null);
    L7:
        return Tasks.forResult(r1);
    }

    static /* bridge */ /* synthetic */ void zzc(Rpc r7, Message r8) {
        if (r8 == null) goto L76;
        Object r0 = r8.obj;
        if ((r0 instanceof Intent) == false) goto L76;
        Intent r1 = (Intent) r0;
        r1.setExtrasClassLoader(new zzc());
        if (r1.hasExtra("google.messenger") == false) goto L13;
        Parcelable r2 = r1.getParcelableExtra("google.messenger");
        if ((r2 instanceof zzd) == false) goto L11;
        r7.zzk = (zzd) r2;
    L11:
        if ((r2 instanceof Messenger) == false) goto L13;
        r7.zzj = (Messenger) r2;
    L13:
        Intent r9 = (Intent) r8.obj;
        String r3 = r9.getAction();
        if ("com.google.android.c2dm.intent.REGISTRATION".equals(r3) == false) goto L16;
        String r4 = r9.getStringExtra("registration_id");
        if (r4 != null) goto L25;
        r4 = r9.getStringExtra("unregistered");
    L25:
        if (r4 != null) goto L64;
        String r5 = r9.getStringExtra("error");
        if (r5 != null) goto L31;
        String r10 = String.valueOf(r9.getExtras());
        StringBuilder r6 = new StringBuilder(r10.length() + 49);
        r6.append("Unexpected response, no error or registration id ");
        r6.append(r10);
        Log.w("Rpc", r6.toString());
        return;
    L31:
        if (Log.isLoggable("Rpc", 3) == false) goto L36;
        if (r5.length() == 0) goto L36;
        "Received InstanceID error ".concat(r5);
    L36:
        if (r5.startsWith(HiAnalyticsConstant.REPORT_VAL_SEPARATOR) == false) goto L53;
        String[] r11 = r5.split("\\|");
        if (r11.length <= 2) goto L48;
        if ("ID".equals(r11[1]) == false) goto L48;
        String r12 = r11[2];
        String r13 = r11[3];
        if (r13.startsWith(":") == false) goto L45;
        r13 = r13.substring(1);
    L45:
        r7.zzh(r12, r9.putExtra("error", r13).getExtras());
        return;
    L48:
        if (r5.length() == 0) goto L50;
        String r14 = "Unexpected structured response ".concat(r5);
    L51:
        Log.w("Rpc", r14);
        return;
    L50:
        r14 = new String("Unexpected structured response ");
        goto L51
    L53:
        h<String, TaskCompletionSource<Bundle>> r15 = r7.zze;
        monitor-enter(r15);
        int r16 = 0;
    L78:
    L61:
        th = move-exception;
        throw th;
    L57:
        if (r16 >= r7.zze.size()) goto L59;
        r7.zzh(r7.zze.l(r16), r9.getExtras());     // Catch: Throwable -> L61
        r16 = r16 + 1;     // Catch: Throwable -> L61
        goto L78
    L59:
        monitor-exit(r15);     // Catch: Throwable -> L61
        return;
    L64:
        Matcher r17 = zzd.matcher(r4);
        if (r17.matches() == false) goto L67;
        String r18 = r17.group(1);
        String r19 = r17.group(2);
        if (r18 == null) goto L85;
        Bundle r20 = r9.getExtras();
        r20.putString("registration_id", r19);
        r7.zzh(r18, r20);
        return;
    L85:
        return;
    L67:
        if (Log.isLoggable("Rpc", 3) == true) goto L69;
        return;
    L69:
        if (r4.length() == 0) goto L82;
        "Unexpected response string: ".concat(r4);
        return;
    L82:
        return;
    L16:
        if (Log.isLoggable("Rpc", 3) == false) goto L83;
        String r21 = String.valueOf(r3);
        if (r21.length() == 0) goto L81;
        "Unexpected response action: ".concat(r21);
        return;
    L81:
        return;
    L83:
        return;
    L76:
        Log.w("Rpc", "Dropping invalid message");
    }

    @AnyThread
    private final Task<Bundle> zze(Bundle r7) {
        final String r0 = zzf();
        final TaskCompletionSource<Bundle> r1 = new TaskCompletionSource();
        h<String, TaskCompletionSource<Bundle>> r2 = this.zze;
        monitor-enter(r2);
        this.zze.put(r0, r1);     // Catch: Throwable -> L30
        monitor-exit(r2);     // Catch: Throwable -> L30
        Intent r3 = new Intent();
        r3.setPackage("com.google.android.gms");
        if (this.zzg.zzb() != 2) goto L9;
        String r4 = "com.google.iid.TOKEN_REQUEST";
    L10:
        r3.setAction(r4);
        r3.putExtras(r7);
        zzg(this.zzf, r3);
        StringBuilder r5 = new StringBuilder(String.valueOf(r0).length() + 5);
        r5.append("|ID|");
        r5.append(r0);
        r5.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        r3.putExtra("kid", r5.toString());
        if (Log.isLoggable("Rpc", 3) == false) goto L13;
        new StringBuilder(String.valueOf(r3.getExtras()).length() + 8);
    L13:
        r3.putExtra("google.messenger", this.zzi);
        if (this.zzj == null) goto L16;
    L17:
        Message r8 = Message.obtain();
        r8.obj = r3;
        Messenger r6 = this.zzj;     // Catch: RemoteException -> L23
        if (r6 == null) goto L21;
        r6.send(r8);     // Catch: RemoteException -> L23
    L35:
    L28:
        final ScheduledFuture<?> r9 = this.zzh.schedule(new zzy(r1), 30, TimeUnit.SECONDS);
        r1.getTask().addOnCompleteListener(zzc, new zzw(this, r0, r9));
        return r1.getTask();
    L21:
        this.zzk.zzb(r8);     // Catch: RemoteException -> L23
    L23:
        Log.isLoggable("Rpc", 3);
    L25:
        if (this.zzg.zzb() != 2) goto L27;
        this.zzf.sendBroadcast(r3);
        goto L28
    L27:
        this.zzf.startService(r3);
        goto L28
    L16:
        if (this.zzk == null) goto L25;
    L9:
        r4 = "com.google.android.c2dm.intent.REGISTER";
    L30:
        th = move-exception;
        throw th;
    }

    private static synchronized String zzf() {
        monitor-enter(Rpc.class);
        int r1 = zza;     // Catch: Throwable -> L7
        zza = r1 + 1;     // Catch: Throwable -> L7
        String r2 = Integer.toString(r1);     // Catch: Throwable -> L7
        monitor-exit(Rpc.class);
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized void zzg(Context r4, Intent r5) {
        monitor-enter(Rpc.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zzb != null) goto L7;
        Intent r1 = new Intent();     // Catch: Throwable -> L10
        r1.setPackage("com.google.example.invalidpackage");     // Catch: Throwable -> L10
        zzb = com.google.android.gms.internal.cloudmessaging.zza.zza(r4, 0, r1, com.google.android.gms.internal.cloudmessaging.zza.zza);     // Catch: Throwable -> L10
    L7:
        r5.putExtra("app", zzb);     // Catch: Throwable -> L10
        monitor-exit(Rpc.class);
    }

    private final void zzh(String r4, @Nullable Bundle r5) {
        h<String, TaskCompletionSource<Bundle>> r0 = this.zze;
        monitor-enter(r0);
        TaskCompletionSource<Bundle> r1 = this.zze.remove(r4);     // Catch: Throwable -> L16
        if (r1 != null) goto L13;
        String r6 = String.valueOf(r4);     // Catch: Throwable -> L16
        if (r6.length() == 0) goto L9;
        String r7 = "Missing callback for ".concat(r6);     // Catch: Throwable -> L16
    L10:
        Log.w("Rpc", r7);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L9:
        r7 = new String("Missing callback for ");     // Catch: Throwable -> L16
        goto L10
    L13:
        r1.setResult(r5);     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private static boolean zzi(Bundle r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.containsKey("google.messenger") == false) goto L9;
        return true;
    L9:
        return false;
    }

    @NonNull
    public Task<Bundle> send(@NonNull final Bundle r4) {
        if (this.zzg.zza() >= 12000000) goto L10;
        if (this.zzg.zzb() == 0) goto L8;
        return zze(r4).continueWithTask(zzc, new zzu(this, r4));
    L8:
        return Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
    L10:
        return zzs.zzb(this.zzf).zzd(1, r4).continueWith(zzc, zzv.zza);
    }

    @NonNull
    public final /* synthetic */ Task zzb(@NonNull Bundle r2, @NonNull Task r3) throws Exception {
        if (r3.isSuccessful() == true) goto L6;
        return r3;
    L6:
        if (zzi((Bundle) r3.getResult()) == true) goto L9;
        return r3;
    L9:
        return zze(r2).onSuccessTask(zzc, zzx.zza);
    }

    public final /* synthetic */ void zzd(@NonNull String r2, @NonNull ScheduledFuture r3, @NonNull Task r4) {
        h<String, TaskCompletionSource<Bundle>> r5 = this.zze;
        monitor-enter(r5);
        this.zze.remove(r2);     // Catch: Throwable -> L8
        monitor-exit(r5);     // Catch: Throwable -> L8
        r3.cancel(false);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
