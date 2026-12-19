package com.yy.hiyo.channel.service.media;

import android.os.Handler;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashSet;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private HashSet<Long> a;
    private int b;
    private String c;
    private Handler d;
    private Runnable e;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.a(this.a);
        }
    }

    public b() {
        this.a = new HashSet();
        this.c = "";
        this.d = new Handler();
        this.e = new a(this);
        this.b = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    }

    static /* synthetic */ void a(b r0) {
        r0.b();
    }

    private synchronized void b() {
        monitor-enter(this);
        monitor-exit(this);
    }

    public void c() {
        this.d.removeCallbacks(this.e);
        this.a.clear();
    }

    public void d(String r1) {
        this.c = r1;
    }
}
