package com.applovin.impl.sdk;

import android.adservices.measurement.MeasurementManager;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sm;
import com.applovin.impl.th;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class w {
    private final k a;
    private final Executor b;
    private final Set c;
    private final Object d;
    private final MeasurementManager e;
    private final AtomicReference f;
    private final d g;
    private final TopicsManager h;

    class a implements OutcomeReceiver {
        final /* synthetic */ w a;

        a(w r1) {
            this.a = r1;
        }

        public void a(Exception r4) {
            w.a(this.a).L();
            if (t.a() == false) goto L6;
            w.a(this.a).L().a("PrivacySandboxService", "Failed to register impression", r4);
            return;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable r1) {
            a((Exception) r1);
        }

        public void onResult(Object r3) {
            w.a(this.a).L();
            if (t.a() == false) goto L6;
            w.a(this.a).L().a("PrivacySandboxService", "Successfully registered impression");
            return;
        }
    }

    class b implements OutcomeReceiver {
        final /* synthetic */ w a;

        b(w r1) {
            this.a = r1;
        }

        public void a(Exception r4) {
            w.a(this.a).L();
            if (t.a() == false) goto L6;
            w.a(this.a).L().a("PrivacySandboxService", "Failed to register click", r4);
            return;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable r1) {
            a((Exception) r1);
        }

        public void onResult(Object r3) {
            w.a(this.a).L();
            if (t.a() == false) goto L6;
            w.a(this.a).L().a("PrivacySandboxService", "Successfully registered click");
            return;
        }
    }

    class c implements OutcomeReceiver {
        final /* synthetic */ w a;

        c(w r1) {
            this.a = r1;
        }

        public void a(Exception r4) {
            w.a(this.a).L();
            if (t.a() == false) goto L6;
            w.a(this.a).L().a("PrivacySandboxService", "Failed to register conversion", r4);
            return;
        }

        public /* bridge */ /* synthetic */ void onError(Throwable r1) {
            a((Exception) r1);
        }

        public void onResult(Object r3) {
            w.a(this.a).L();
            if (t.a() == false) goto L6;
            w.a(this.a).L().a("PrivacySandboxService", "Successfully registered conversion");
            return;
        }
    }

    private class d implements OutcomeReceiver {
        final /* synthetic */ w a;

        private d(w r1) {
            this.a = r1;
        }

        /* synthetic */ d(w r1, a r2) {
            this(r1);
        }

        public void a(GetTopicsResponse r7) {
            List<Topic> r8 = r7.getTopics();
            int r0 = r8.size();
            w.a(this.a).L();
            if (t.a() == false) goto L5;
            w.a(this.a).L().d("PrivacySandboxService", r0 + " topic(s) received");
        L5:
            JSONArray r1 = new JSONArray();
            Iterator<Topic> r9 = r8.iterator();
        L7:
            if (r9.hasNext() == false) goto L9;
            Topic r2 = r9.next();
            JSONObject r3 = new JSONObject();
            JsonUtils.putInt(r3, "id", r2.getTopicId());
            JsonUtils.putLong(r3, "model", r2.getModelVersion());
            JsonUtils.putLong(r3, "taxonomy", r2.getTaxonomyVersion());
            r1.put(r3);
            goto L7
        L9:
            w.b(this.a).set(r1);
            w.a(this.a, ((Boolean) w.a(this.a).a(oj.C6)).booleanValue(), ((Long) w.a(this.a).a(oj.A6)).longValue());
        }

        public void a(Exception r7) {
            Long r0 = (Long) w.a(this.a).a(oj.B6);
            if (r0.longValue() != (-1)) goto L5;
            boolean r1 = true;
        L6:
            w.a(this.a).L();
            if (t.a() == false) goto L13;
            t r2 = w.a(this.a).L();
            StringBuilder r3 = new StringBuilder();
            r3.append("Failed to retrieve topics");
            if (r1 == false) goto L11;
            String r4 = "";
        L12:
            r3.append(r4);
            r2.a("PrivacySandboxService", r3.toString(), r7);
            goto L13
        L11:
            r4 = ", retrying in " + r0 + " ms";
        L13:
            if (r1 == false) goto L15;
            return;
        L15:
            w.a(this.a, ((Boolean) w.a(this.a).a(oj.D6)).booleanValue(), r0.longValue());
            return;
        L5:
            r1 = false;
            goto L6
        }

        public /* bridge */ /* synthetic */ void onError(Throwable r1) {
            a((Exception) r1);
        }

        public /* bridge */ /* synthetic */ void onResult(Object r1) {
            a((GetTopicsResponse) r1);
        }
    }

    protected w(k r3) {
        this.c = new HashSet();
        this.d = new Object();
        this.f = new AtomicReference(new JSONArray());
        this.g = new d(this, null);
        this.a = r3;
        this.b = r3.l0().a();
        Context r0 = k.k();
        this.e = (MeasurementManager) androidx.appcompat.widget.j0.a(r0, MeasurementManager.class);
        this.h = (TopicsManager) androidx.appcompat.widget.j0.a(r0, TopicsManager.class);
        if (((Boolean) r3.a(oj.z6)).booleanValue() == false) goto L6;
        b(((Boolean) r3.a(oj.C6)).booleanValue(), 0);
        return;
    }

    static /* synthetic */ k a(w r0) {
        return r0.a;
    }

    private /* synthetic */ void a(GetTopicsRequest r4) {
        this.h.getTopics(r4, this.b, this.g);
    }

    public static /* synthetic */ void a(w r0, List r1, InputEvent r2) {
        r0.a(r1, r2);
    }

    static /* synthetic */ void a(w r0, boolean r1, long r2) {
        r0.b(r1, r2);
    }

    private /* synthetic */ void a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        if (this.e != null) goto L8;
        return;
    L8:
        if (th.e(k.B0) == true) goto L10;
        return;
    L10:
        this.a.L();
        if (t.a() == false) goto L13;
        this.a.L().a("PrivacySandboxService", "Registering conversion: " + r4);
    L13:
        this.e.registerTrigger(Uri.parse(r4), this.b, new c(this));
    }

    private void a(String r5, Runnable r6) {
        this.a.L();     // Catch: Throwable -> L8
        if (t.a() == false) goto L6;
        this.a.L().a("PrivacySandboxService", "Running operation: " + r5);     // Catch: Throwable -> L8
    L6:
        r6.run();     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        this.a.L();
        if (t.a() == false) goto L13;
        this.a.L().a("PrivacySandboxService", "Failed to run operation: " + r5, th);
    L13:
        if (c(r5) == false) goto L18;
        this.a.B().a("PrivacySandboxService", r5, th);
        return;
    }

    private /* synthetic */ void a(List r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.e != null) goto L9;
        return;
    L9:
        if (th.e(k.B0) == true) goto L11;
        return;
    L11:
        this.a.L();
        if (t.a() == false) goto L14;
        this.a.L().a("PrivacySandboxService", "Registering impression...");
    L14:
        Iterator r7 = r6.iterator();
    L16:
        if (r7.hasNext() == false) goto L22;
        String r0 = (String) r7.next();
        this.e.registerSource(Uri.parse(r0), null, this.b, new a(this));
        goto L16
    }

    private /* synthetic */ void a(List r5, InputEvent r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == false) goto L6;
        return;
    L6:
        if (this.e != null) goto L9;
        return;
    L9:
        if (th.e(k.B0) == true) goto L11;
        return;
    L11:
        this.a.L();
        if (t.a() == false) goto L14;
        this.a.L().a("PrivacySandboxService", "Registering click...");
    L14:
        Iterator r7 = r5.iterator();
    L16:
        if (r7.hasNext() == false) goto L22;
        String r0 = (String) r7.next();
        this.e.registerSource(Uri.parse(r0), r6, this.b, new b(this));
        goto L16
    }

    private /* synthetic */ void a(boolean r5, long r6) {
        if (this.h != null) goto L5;
        return;
    L5:
        final GetTopicsRequest r7 = new GetTopicsRequest.Builder().setShouldRecordObservation(r5).setAdsSdkName("AppLovin").build();
        if (r6 <= 0) goto L8;
        kn r0 = new kn(this.a, true, "getTopics", new y1(this, r7));
        this.a.l0().a(r0, sm.b.f, r6);
        return;
    L8:
        this.h.getTopics(r7, this.b, this.g);
    }

    static /* synthetic */ AtomicReference b(w r0) {
        return r0.f;
    }

    public static /* synthetic */ void b(w r0, boolean r1, long r2) {
        r0.a(r1, r2);
    }

    private void b(final boolean r2, final long r3) {
        a("retrieve topics", new z1(this, r2, r3));
    }

    public static /* synthetic */ void c(w r0, GetTopicsRequest r1) {
        r0.a(r1);
    }

    private boolean c(String r3) {
        Object r0 = this.d;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.c.contains(r3) == true) goto L7;
        this.c.add(r3);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    }

    public static /* synthetic */ void d(w r0, List r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void e(w r0, String r1) {
        r0.a(r1);
    }

    public JSONArray a() {
        return (JSONArray) this.f.get();
    }

    public void b(final String r2) {
        a("register conversion trigger event", new b2(this, r2));
    }

    public void b(final List r2) {
        a("register impression", new c2(this, r2));
    }

    public void b(final List r2, final InputEvent r3) {
        a("register click", new a2(this, r2, r3));
    }
}
