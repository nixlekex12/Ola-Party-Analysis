package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class HeartBeatInfoStorage {
    private static HeartBeatInfoStorage instance;
    private final SharedPreferences firebaseSharedPreferences;

    static {
    }

    public HeartBeatInfoStorage(Context r3, String r4) {
        this.firebaseSharedPreferences = r3.getSharedPreferences("FirebaseHeartBeat" + r4, 0);
    }

    @RestrictTo
    @VisibleForTesting
    HeartBeatInfoStorage(SharedPreferences r1) {
        this.firebaseSharedPreferences = r1;
    }

    private synchronized void cleanUpStoredHeartBeats() {
        monitor-enter(this);
        long r0 = this.firebaseSharedPreferences.getLong("fire-count", 0);     // Catch: Throwable -> L19
        String r2 = null;
        String r3 = "";
        Iterator<Map.Entry<String, ?>> r4 = this.firebaseSharedPreferences.getAll().entrySet().iterator();     // Catch: Throwable -> L19
    L5:
        if (r4.hasNext() == false) goto L16;
        Map.Entry<String, ?> r5 = r4.next();     // Catch: Throwable -> L19
        if ((r5.getValue() instanceof Set) == false) goto L5;
        Iterator r6 = ((Set) r5.getValue()).iterator();     // Catch: Throwable -> L19
    L10:
        if (r6.hasNext() == false) goto L5;
        String r7 = (String) r6.next();     // Catch: Throwable -> L19
        if (r2 == null) goto L15;
        if (r2.compareTo(r7) <= 0) goto L10;
    L15:
        r3 = r5.getKey();     // Catch: Throwable -> L19
        r2 = r7;
        goto L10
    L16:
        HashSet r8 = new HashSet(this.firebaseSharedPreferences.getStringSet(r3, new HashSet()));     // Catch: Throwable -> L19
        r8.remove(r2);     // Catch: Throwable -> L19
        this.firebaseSharedPreferences.edit().putStringSet(r3, r8).putLong("fire-count", r0 - 1).commit();     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }

    private synchronized String getFormattedDate(long r4) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (Build.VERSION.SDK_INT < 26) goto L8;
        String r5 = h.a(g.a(f.a(e.a(new Date(r4)), ZoneOffset.UTC)), DateTimeFormatter.ISO_LOCAL_DATE);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r5;
    L8:
        String r6 = new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(r4));     // Catch: Throwable -> L11
        monitor-exit(this);
        return r6;
    }

    private synchronized String getStoredUserAgentString(String r5) {
        monitor-enter(this);
        Iterator<Map.Entry<String, ?>> r0 = this.firebaseSharedPreferences.getAll().entrySet().iterator();     // Catch: Throwable -> L19
    L5:
        if (r0.hasNext() == false) goto L17;
        Map.Entry<String, ?> r1 = r0.next();     // Catch: Throwable -> L19
        if ((r1.getValue() instanceof Set) == false) goto L5;
        Iterator r2 = ((Set) r1.getValue()).iterator();     // Catch: Throwable -> L19
    L10:
        if (r2.hasNext() == false) goto L5;
        if (r5.equals((String) r2.next()) == false) goto L10;
        String r6 = r1.getKey();     // Catch: Throwable -> L19
        monitor-exit(this);
        return r6;
    L17:
        monitor-exit(this);
        return null;
    L19:
        th = move-exception;
        throw th;
    }

    private synchronized void removeStoredDate(String r5) {
        monitor-enter(this);
        String r0 = getStoredUserAgentString(r5);     // Catch: Throwable -> L15
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        HashSet r1 = new HashSet(this.firebaseSharedPreferences.getStringSet(r0, new HashSet()));     // Catch: Throwable -> L15
        r1.remove(r5);     // Catch: Throwable -> L15
        if (r1.isEmpty() == false) goto L11;
        SharedPreferences.Editor r6 = this.firebaseSharedPreferences.edit().remove(r0);     // Catch: Throwable -> L15
    L10:
        r6.commit();     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L11:
        r6 = this.firebaseSharedPreferences.edit().putStringSet(r0, r1);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    private synchronized void updateStoredUserAgent(String r4, String r5) {
        monitor-enter(this);
        removeStoredDate(r5);     // Catch: Throwable -> L6
        HashSet r0 = new HashSet(this.firebaseSharedPreferences.getStringSet(r4, new HashSet()));     // Catch: Throwable -> L6
        r0.add(r5);     // Catch: Throwable -> L6
        this.firebaseSharedPreferences.edit().putStringSet(r4, r0).commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void deleteAllHeartBeats() {
        monitor-enter(this);
        SharedPreferences.Editor r0 = this.firebaseSharedPreferences.edit();     // Catch: Throwable -> L12
        Iterator<Map.Entry<String, ?>> r1 = this.firebaseSharedPreferences.getAll().entrySet().iterator();     // Catch: Throwable -> L12
    L5:
        if (r1.hasNext() == false) goto L9;
        Map.Entry<String, ?> r2 = r1.next();     // Catch: Throwable -> L12
        if ((r2.getValue() instanceof Set) == false) goto L5;
        r0.remove(r2.getKey());     // Catch: Throwable -> L12
        goto L5
    L9:
        r0.remove("fire-count");     // Catch: Throwable -> L12
        r0.commit();     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    synchronized List<HeartBeatResult> getAllHeartBeats() {
        monitor-enter(this);
        ArrayList r0 = new ArrayList();     // Catch: Throwable -> L12
        Iterator<Map.Entry<String, ?>> r1 = this.firebaseSharedPreferences.getAll().entrySet().iterator();     // Catch: Throwable -> L12
    L5:
        if (r1.hasNext() == false) goto L9;
        Map.Entry<String, ?> r2 = r1.next();     // Catch: Throwable -> L12
        if ((r2.getValue() instanceof Set) == false) goto L5;
        r0.add(HeartBeatResult.create(r2.getKey(), new ArrayList((Set) r2.getValue())));     // Catch: Throwable -> L12
        goto L5
    L9:
        updateGlobalHeartBeat(System.currentTimeMillis());     // Catch: Throwable -> L12
        monitor-exit(this);
        return r0;
    L12:
        th = move-exception;
        throw th;
    }

    @RestrictTo
    @VisibleForTesting
    int getHeartBeatCount() {
        return (int) this.firebaseSharedPreferences.getLong("fire-count", 0);
    }

    synchronized long getLastGlobalHeartBeat() {
        monitor-enter(this);
        long r0 = this.firebaseSharedPreferences.getLong("fire-global", -1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean isSameDateUtc(long r1, long r3) {
        monitor-enter(this);
        boolean r2 = getFormattedDate(r1).equals(getFormattedDate(r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r2;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized void postHeartBeatCleanUp() {
        monitor-enter(this);
        String r0 = getFormattedDate(System.currentTimeMillis());     // Catch: Throwable -> L6
        this.firebaseSharedPreferences.edit().putString("last-used-date", r0).commit();     // Catch: Throwable -> L6
        removeStoredDate(r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean shouldSendGlobalHeartBeat(long r2) {
        monitor-enter(this);
        boolean r3 = shouldSendSdkHeartBeat("fire-global", r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    synchronized boolean shouldSendSdkHeartBeat(String r5, long r6) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.firebaseSharedPreferences.contains(r5) == true) goto L6;
        this.firebaseSharedPreferences.edit().putLong(r5, r6).commit();     // Catch: Throwable -> L16
        monitor-exit(this);
        return true;
    L6:
        if (isSameDateUtc(this.firebaseSharedPreferences.getLong(r5, -1), r6) == true) goto L11;
        this.firebaseSharedPreferences.edit().putLong(r5, r6).commit();     // Catch: Throwable -> L16
        monitor-exit(this);
        return true;
    L11:
        monitor-exit(this);
        return false;
    }

    synchronized void storeHeartBeat(long r12, String r14) {
        monitor-enter(this);
        String r13 = getFormattedDate(r12);     // Catch: Throwable -> L22
        if (this.firebaseSharedPreferences.getString("last-used-date", "").equals(r13) == false) goto L16;
        String r15 = getStoredUserAgentString(r13);     // Catch: Throwable -> L22
        if (r15 != null) goto L10;
        monitor-exit(this);
        return;
    L10:
        if (r15.equals(r14) == false) goto L13;
        monitor-exit(this);
        return;
    L13:
        updateStoredUserAgent(r14, r13);     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L16:
        long r3 = this.firebaseSharedPreferences.getLong("fire-count", 0);     // Catch: Throwable -> L22
        if ((r3 + 1) != 30) goto L19;
        cleanUpStoredHeartBeats();     // Catch: Throwable -> L22
        r3 = this.firebaseSharedPreferences.getLong("fire-count", 0);     // Catch: Throwable -> L22
    L19:
        HashSet r16 = new HashSet(this.firebaseSharedPreferences.getStringSet(r14, new HashSet()));     // Catch: Throwable -> L22
        r16.add(r13);     // Catch: Throwable -> L22
        SharedPreferences.Editor r17 = this.firebaseSharedPreferences.edit().putStringSet(r14, r16);     // Catch: Throwable -> L22
        r17.putLong("fire-count", r3 + 1).putString("last-used-date", r13).commit();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L22:
        th = move-exception;
        throw th;
    }

    synchronized void updateGlobalHeartBeat(long r3) {
        monitor-enter(this);
        this.firebaseSharedPreferences.edit().putLong("fire-global", r3).commit();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
