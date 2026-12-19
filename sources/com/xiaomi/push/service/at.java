package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.push.dc;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class at {
    private static volatile at a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected SharedPreferences f695a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashSet<a> f696a;
    protected SharedPreferences b;

    public static abstract class a implements Runnable {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f697a;

        public a(int r1, String r2) {
            this.a = r1;
            this.f697a = r2;
        }

        protected abstract void a();

        public boolean equals(Object r3) {
            if ((r3 instanceof a) == true) goto L5;
            return false;
        L5:
            if (this.a != ((a) r3).a) goto L9;
            return true;
        L9:
            return false;
        }

        public int hashCode() {
            return this.a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a();
        }
    }

    private at(Context r3) {
        this.f696a = new HashSet();
        this.f695a = r3.getSharedPreferences("mipush_oc_normal", 0);
        this.b = r3.getSharedPreferences("mipush_oc_custom", 0);
    }

    public static at a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(at.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new at(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(at.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private String a(int r3) {
        return "oc_" + r3;
    }

    private String a(dc r3) {
        return "oc_version_" + r3.a();
    }

    private void a(SharedPreferences.Editor r3, Pair<Integer, Object> r4, String r5) {
        Object r6 = r4.second;
        if ((r6 instanceof Integer) == false) goto L6;
        r3.putInt(r5, ((Integer) r6).intValue());
        return;
    L6:
        if ((r6 instanceof Long) == false) goto L9;
        r3.putLong(r5, ((Long) r6).longValue());
        return;
    L9:
        if ((r6 instanceof String) == false) goto L12;
        r3.putString(r5, (String) r6);
        return;
    L12:
        if ((r6 instanceof Boolean) == false) goto L18;
        r3.putBoolean(r5, ((Boolean) r6).booleanValue());
        return;
    }

    public int a(int r4, int r5) {
        String r0 = a(r4);     // Catch: Exception -> L11
        if (this.b.contains(r0) == false) goto L7;
        return this.b.getInt(r0, 0);
    L7:
        if (this.f695a.contains(r0) == true) goto L9;
        return r5;
    L9:
        return this.f695a.getInt(r0, 0);
    L11:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a(r4 + " oc int error " + e);
        return r5;
    }

    public int a(dc r3, int r4) {
        return this.f695a.getInt(a(r3), r4);
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a(r3 + " version error " + e);
        return r4;
    }

    public synchronized void a() {
        monitor-enter(this);
        this.f696a.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void a(a r2) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f696a.contains(r2) == true) goto L6;
        this.f696a.add(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public void a(List<Pair<Integer, Object>> r5) {
        if (com.xiaomi.push.k.a(r5) == false) goto L5;
        return;
    L5:
        SharedPreferences.Editor r0 = this.b.edit();
        Iterator<Pair<Integer, Object>> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L15;
        Pair<Integer, Object> r1 = r6.next();
        Object r2 = r1.first;
        if (r2 == null) goto L7;
        String r3 = a(((Integer) r2).intValue());
        if (r1.second == null) goto L13;
        a(r0, r1, r3);
        goto L7
    L13:
        r0.remove(r3);
        goto L7
    L15:
        r0.apply();
    }

    public void a(List<Pair<dc, Integer>> r5, List<Pair<Integer, Object>> r6) {
        if (com.xiaomi.push.k.a(r5) == false) goto L5;
    L27:
        com.xiaomi.channel.commonutils.logger.b.m189a("not update oc, because versions or configs are empty");
        return;
    L5:
        if (com.xiaomi.push.k.a(r6) == true) goto L27;
        SharedPreferences.Editor r0 = this.f695a.edit();
        r0.clear();
        Iterator<Pair<dc, Integer>> r7 = r5.iterator();
    L9:
        if (r7.hasNext() == false) goto L16;
        Pair<dc, Integer> r1 = r7.next();
        Object r2 = r1.first;
        if (r2 == null) goto L9;
        if (r1.second == null) goto L9;
        r0.putInt(a((dc) r2), ((Integer) r1.second).intValue());
        goto L9
    L16:
        Iterator<Pair<Integer, Object>> r8 = r6.iterator();
    L18:
        if (r8.hasNext() == false) goto L25;
        Pair<Integer, Object> r9 = r8.next();
        Object r3 = r9.first;
        if (r3 == null) goto L18;
        if (r9.second == null) goto L18;
        a(r0, r9, a(((Integer) r3).intValue()));
        goto L18
    L25:
        r0.apply();
    }

    public boolean a(int r4, boolean r5) {
        String r0 = a(r4);     // Catch: Exception -> L11
        if (this.b.contains(r0) == false) goto L7;
        return this.b.getBoolean(r0, false);
    L7:
        if (this.f695a.contains(r0) == true) goto L9;
        return r5;
    L9:
        return this.f695a.getBoolean(r0, false);
    L11:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a(r4 + " oc boolean error " + e);
        return r5;
    }

    void b() {
        com.xiaomi.channel.commonutils.logger.b.c("OC_Callback : receive new oc data");
        HashSet r0 = new HashSet();
        monitor-enter(this);
        r0.addAll(this.f696a);     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        a r2 = (a) r1.next();
        if (r2 == null) goto L8;
        r2.run();
        goto L8
    L12:
        r0.clear();
        return;
    L14:
        th = move-exception;
        throw th;
    }
}
