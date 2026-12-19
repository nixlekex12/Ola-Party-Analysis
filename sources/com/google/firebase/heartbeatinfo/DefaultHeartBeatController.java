package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.q;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.inject.Provider;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultHeartBeatController implements HeartBeatController, HeartBeatInfo {
    private final Context applicationContext;
    private final Executor backgroundExecutor;
    private final Set<HeartBeatConsumer> consumers;
    private final Provider<HeartBeatInfoStorage> storageProvider;
    private final Provider<UserAgentPublisher> userAgentProvider;

    private DefaultHeartBeatController(final Context r7, final String r8, Set<HeartBeatConsumer> r9, Provider<UserAgentPublisher> r10, Executor r11) {
        this(new d(r7, r8), r9, r11, r10, r7);
    }

    @VisibleForTesting
    DefaultHeartBeatController(Provider<HeartBeatInfoStorage> r1, Set<HeartBeatConsumer> r2, Executor r3, Provider<UserAgentPublisher> r4, Context r5) {
        this.storageProvider = r1;
        this.consumers = r2;
        this.backgroundExecutor = r3;
        this.userAgentProvider = r4;
        this.applicationContext = r5;
    }

    public static /* synthetic */ Void a(DefaultHeartBeatController r0) {
        return r0.lambda$registerHeartBeat$0();
    }

    public static /* synthetic */ String b(DefaultHeartBeatController r0) {
        return r0.lambda$getHeartBeatsHeader$1();
    }

    public static /* synthetic */ HeartBeatInfoStorage c(Context r0, String r1) {
        return lambda$new$2(r0, r1);
    }

    @NonNull
    public static Component<DefaultHeartBeatController> component() {
        final Qualified r0 = Qualified.qualified(Background.class, Executor.class);
        return Component.builder(DefaultHeartBeatController.class, new Class[]{HeartBeatController.class, HeartBeatInfo.class}).add(Dependency.required(Context.class)).add(Dependency.required(FirebaseApp.class)).add(Dependency.setOf(HeartBeatConsumer.class)).add(Dependency.requiredProvider(UserAgentPublisher.class)).add(Dependency.required(r0)).factory(new c(r0)).build();
    }

    public static /* synthetic */ DefaultHeartBeatController d(Qualified r0, ComponentContainer r1) {
        return lambda$component$3(r0, r1);
    }

    private static /* synthetic */ DefaultHeartBeatController lambda$component$3(Qualified r7, ComponentContainer r8) {
        return new DefaultHeartBeatController((Context) r8.get(Context.class), ((FirebaseApp) r8.get(FirebaseApp.class)).getPersistenceKey(), r8.setOf(HeartBeatConsumer.class), r8.getProvider(UserAgentPublisher.class), (Executor) r8.get(r7));
    }

    private /* synthetic */ String lambda$getHeartBeatsHeader$1() throws Exception {
        monitor-enter(this);
        HeartBeatInfoStorage r0 = this.storageProvider.get();     // Catch: Throwable -> L26
        List<HeartBeatResult> r1 = r0.getAllHeartBeats();     // Catch: Throwable -> L26
        r0.deleteAllHeartBeats();     // Catch: Throwable -> L26
        JSONArray r2 = new JSONArray();     // Catch: Throwable -> L26
        int r3 = 0;
    L5:
        if (r3 >= r1.size()) goto L7;
        HeartBeatResult r4 = r1.get(r3);     // Catch: Throwable -> L26
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L26
        r5.put("agent", r4.getUserAgent());     // Catch: Throwable -> L26
        r5.put("dates", new JSONArray(r4.getUsedDates()));     // Catch: Throwable -> L26
        r2.put(r5);     // Catch: Throwable -> L26
        r3 = r3 + 1;     // Catch: Throwable -> L26
        goto L5
    L7:
        JSONObject r6 = new JSONObject();     // Catch: Throwable -> L26
        r6.put("heartbeats", r2);     // Catch: Throwable -> L26
        r6.put("version", "2");     // Catch: Throwable -> L26
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();     // Catch: Throwable -> L26
        Base64OutputStream r8 = new Base64OutputStream(r7, 11);     // Catch: Throwable -> L26
        GZIPOutputStream r9 = new GZIPOutputStream(r8);     // Catch: Throwable -> L20
        r9.write(r6.toString().getBytes("UTF-8"));     // Catch: Throwable -> L14
        r9.close();     // Catch: Throwable -> L20
        r8.close();     // Catch: Throwable -> L26
        String r10 = r7.toString("UTF-8");     // Catch: Throwable -> L26
        monitor-exit(this);     // Catch: Throwable -> L26
        return r10;
    L14:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L17
    L19:
        throw th;     // Catch: Throwable -> L20
    L17:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        r8.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: Throwable -> L26
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ HeartBeatInfoStorage lambda$new$2(Context r1, String r2) {
        return new HeartBeatInfoStorage(r1, r2);
    }

    private /* synthetic */ Void lambda$registerHeartBeat$0() throws Exception {
        monitor-enter(this);
        this.storageProvider.get().storeHeartBeat(System.currentTimeMillis(), this.userAgentProvider.get().getUserAgent());     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    @NonNull
    public synchronized HeartBeatInfo.HeartBeat getHeartBeatCode(@NonNull String r3) {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L11
        HeartBeatInfoStorage r4 = this.storageProvider.get();     // Catch: Throwable -> L11
        if (r4.shouldSendGlobalHeartBeat(r0) == false) goto L8;
        r4.postHeartBeatCleanUp();     // Catch: Throwable -> L11
        HeartBeatInfo.HeartBeat r5 = HeartBeatInfo.HeartBeat.GLOBAL;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L8:
        HeartBeatInfo.HeartBeat r6 = HeartBeatInfo.HeartBeat.NONE;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatController
    public Task<String> getHeartBeatsHeader() {
        if ((!q.a(this.applicationContext)) == false) goto L7;
        return Tasks.forResult("");
    L7:
        return Tasks.call(this.backgroundExecutor, new a(this));
    }

    public Task<Void> registerHeartBeat() {
        if (this.consumers.size() > 0) goto L7;
        return Tasks.forResult(null);
    L7:
        if ((!q.a(this.applicationContext)) == false) goto L11;
        return Tasks.forResult(null);
    L11:
        return Tasks.call(this.backgroundExecutor, new b(this));
    }
}
