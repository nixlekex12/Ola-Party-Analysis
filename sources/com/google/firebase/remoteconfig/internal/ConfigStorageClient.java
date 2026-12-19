package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@AnyThread
public class ConfigStorageClient {

    @GuardedBy
    private static final Map<String, ConfigStorageClient> clientInstances = null;
    private final Context context;
    private final String fileName;

    static {
        clientInstances = new HashMap();
    }

    private ConfigStorageClient(Context r1, String r2) {
        this.context = r1;
        this.fileName = r2;
    }

    @VisibleForTesting
    public static synchronized void clearInstancesForTest() {
        monitor-enter(ConfigStorageClient.class);
        clientInstances.clear();     // Catch: Throwable -> L7
        monitor-exit(ConfigStorageClient.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized ConfigStorageClient getInstance(Context r3, String r4) {
        monitor-enter(ConfigStorageClient.class);
        Map<String, ConfigStorageClient> r1 = clientInstances;     // Catch: Throwable -> L10
        if (r1.containsKey(r4) == true) goto L7;
        r1.put(r4, new ConfigStorageClient(r3, r4));     // Catch: Throwable -> L10
    L7:
        ConfigStorageClient r5 = r1.get(r4);     // Catch: Throwable -> L10
        monitor-exit(ConfigStorageClient.class);
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized Void clear() {
        monitor-enter(this);
        this.context.deleteFile(this.fileName);     // Catch: Throwable -> L7
        monitor-exit(this);
        return null;
    L7:
        th = move-exception;
        throw th;
    }

    String getFileName() {
        return this.fileName;
    }

    @Nullable
    public synchronized ConfigContainer read() throws IOException {
        monitor-enter(this);
        FileInputStream r1 = this.context.openFileInput(this.fileName);     // Catch: Throwable -> L11 Throwable -> L16
        int r2 = r1.available();     // Catch: Throwable -> L9 Throwable -> L25
        byte[] r3 = new byte[r2];     // Catch: Throwable -> L9 Throwable -> L25
        r1.read(r3, 0, r2);     // Catch: Throwable -> L9 Throwable -> L25
        ConfigContainer r0 = ConfigContainer.copyOf(new JSONObject(new String(r3, "UTF-8")));     // Catch: Throwable -> L9 Throwable -> L25
        r1.close();     // Catch: Throwable -> L20
        monitor-exit(this);
        return r0;
    L9:
        Throwable th = th;
    L13:
        if (r1 == null) goto L15;
        r1.close();     // Catch: Throwable -> L20
    L15:
        throw th;     // Catch: Throwable -> L20
    L17:
        if (r1 == null) goto L23;
        r1.close();     // Catch: Throwable -> L20
    L23:
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    L16:
        r1 = null;
    L11:
        th = move-exception;
        r1 = null;
        th = th;
        goto L13
    }

    public synchronized Void write(ConfigContainer r4) throws IOException {
        monitor-enter(this);
        FileOutputStream r0 = this.context.openFileOutput(this.fileName, 0);     // Catch: Throwable -> L12
        r0.write(r4.toString().getBytes("UTF-8"));     // Catch: Throwable -> L9
        r0.close();     // Catch: Throwable -> L12
        monitor-exit(this);
        return null;
    L9:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L12
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
