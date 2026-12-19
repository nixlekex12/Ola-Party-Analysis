package com.facebook.ads.internal.settings;

import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class MultithreadedBundleWrapper {
    private final Bundle mBundle;

    public MultithreadedBundleWrapper() {
        this.mBundle = new Bundle();
    }

    public synchronized boolean getBoolean(String r2) {
        monitor-enter(this);
        boolean r3 = this.mBundle.getBoolean(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean getBoolean(String r2, boolean r3) {
        monitor-enter(this);
        boolean r4 = this.mBundle.getBoolean(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized Integer getInteger(String r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.mBundle.containsKey(r2) == false) goto L7;
        Integer r3 = Integer.valueOf(this.mBundle.getInt(r2));     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return r3;
    L7:
        r3 = null;
        goto L8
    }

    @Nullable
    public synchronized Serializable getSerializable(String r2) {
        monitor-enter(this);
        Serializable r3 = this.mBundle.getSerializable(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized String getString(String r2, @Nullable String r3) {
        monitor-enter(this);
        String r4 = this.mBundle.getString(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized String[] getStringArray(String r2) {
        monitor-enter(this);
        String[] r3 = this.mBundle.getStringArray(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public synchronized ArrayList<String> getStringArrayList(String r2) {
        monitor-enter(this);
        ArrayList<String> r3 = this.mBundle.getStringArrayList(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putBoolean(String r2, boolean r3) {
        monitor-enter(this);
        this.mBundle.putBoolean(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putInteger(String r2, @Nullable Integer r3) {
        monitor-enter(this);
        if (r3 == null) goto L5;
        this.mBundle.putInt(r2, r3.intValue());     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L5:
        this.mBundle.remove(r2);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void putSerializable(String r2, Serializable r3) {
        monitor-enter(this);
        this.mBundle.putSerializable(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putString(String r2, @Nullable String r3) {
        monitor-enter(this);
        this.mBundle.putString(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putStringArray(String r2, String[] r3) {
        monitor-enter(this);
        this.mBundle.putStringArray(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void putStringArrayList(String r2, ArrayList<String> r3) {
        monitor-enter(this);
        this.mBundle.putStringArrayList(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void reset(Bundle r2) {
        monitor-enter(this);
        this.mBundle.clear();     // Catch: Throwable -> L6
        this.mBundle.putAll(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public Bundle toBundle() {
        return new Bundle(this.mBundle);
    }
}
