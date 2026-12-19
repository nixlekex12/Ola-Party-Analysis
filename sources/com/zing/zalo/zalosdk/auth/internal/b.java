package com.zing.zalo.zalosdk.auth.internal;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.party.R;
import com.zing.zalo.zalosdk.core.log.Log;

/* JADX INFO: loaded from: classes10.dex */
public class b extends com.zing.zalo.zalosdk.auth.internal.a implements DialogInterface.OnDismissListener {
    String a;
    String b;
    String c;
    String d;
    String e;
    public boolean f;
    int g;
    Handler h;
    Runnable i;
    e j;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b r0 = this.a;
            if (r0.g > 0) goto L5;
            return;
        L5:
            if (r0.isShowing() == false) goto L11;
            this.a.a();
            e r1 = this.a.j;
            if (r1 == null) goto L12;
            r1.onClose();
            return;
        L12:
            return;
        }
    }

    /* JADX INFO: renamed from: com.zing.zalo.zalosdk.auth.internal.b$b, reason: collision with other inner class name */
    class RunnableC2736b implements Runnable {
        final /* synthetic */ b a;

        RunnableC2736b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            b r0 = this.a;
            if (r0.f == false) goto L6;
            r0.a(r0.e);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.i("THREAD START", "time out " + this.a.f + " " + this.a.g);
            b r0 = this.a;
            if (r0.f == true) goto L5;
            return;
        L5:
            if (r0.g != 0) goto L9;
            r0.a();
            this.a.a(f.TIMEOUT);
            return;
        }
    }

    static /* synthetic */ class d {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[f.values().length];
            a = r0;
            r0[f.PROCESSING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[f.SUCCESS.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[f.FAILED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[f.TIMEOUT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public interface e {
        void onClose();
    }

    public static final enum f extends Enum<f> {
        private static final /* synthetic */ f[] $VALUES = null;
        public static final f FAILED = null;
        public static final f PROCESSING = null;
        public static final f SUCCESS = null;
        public static final f TIMEOUT = null;

        static {
            f r0 = new f("PROCESSING", 0);
            PROCESSING = r0;
            f r1 = new f("SUCCESS", 1);
            SUCCESS = r1;
            f r3 = new f("FAILED", 2);
            FAILED = r3;
            f r5 = new f("TIMEOUT", 3);
            TIMEOUT = r5;
            $VALUES = new f[]{r0, r1, r3, r5};
        }

        private f(String r1, int r2) {
            super(r1, r2);
        }

        public static f valueOf(String r1) {
            return (f) Enum.valueOf(f.class, r1);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }
    }

    public b(Context r1, e r2) {
        super(r1);
        this.a = b.class.getSimpleName();
        this.f = false;
        this.g = 0;
        this.i = new a(this);
        new RunnableC2736b(this);
        new c(this);
        this.h = new Handler();
        this.j = r2;
        setOnDismissListener(this);
        this.b = com.zing.zalo.zalosdk.auth.internal.f.a("zalosdk_processing");
        this.c = com.zing.zalo.zalosdk.auth.internal.f.a("zalosdk_success");
        this.d = com.zing.zalo.zalosdk.auth.internal.f.a("zalosdk_unsuccess");
        com.zing.zalo.zalosdk.auth.internal.f.a("zalosdk_atm_processing");
        this.e = com.zing.zalo.zalosdk.auth.internal.f.a("zalosdk_atm_processing_waiting");
    }

    private void b() {
        this.h.postDelayed(this.i, 3000);
    }

    private void c() {
        Log.i("THREAD BEGIN", "PROCESSING!!");
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(this.b);
        findViewById(R.id.zalosdk_status_ctl).setVisibility(8);
        findViewById(R.id.zalosdk_indicator_ctl).setVisibility(0);
        setCancelable(false);
        this.g = 0;
    }

    private void d() {
        Log.i(this.a, "Show success dialog");
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(this.c);
        findViewById(R.id.zalosdk_indicator_ctl).setVisibility(8);
        ImageView r0 = (ImageView) findViewById(R.id.zalosdk_status_ctl);
        r0.setImageResource(R.drawable.zalosdk_ic_success);
        r0.setVisibility(0);
        setCancelable(true);
        this.g = 1;
        b();
    }

    private void e() {
        Log.i("debuglog", "time out showview");
        findViewById(R.id.zalosdk_process_dialog_ctl).setVisibility(8);
        setCancelable(true);
        this.g = 1;
        this.h.postDelayed(this.i, 1);
    }

    private void f() {
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(this.d);
        findViewById(R.id.zalosdk_indicator_ctl).setVisibility(8);
        ImageView r0 = (ImageView) findViewById(R.id.zalosdk_status_ctl);
        r0.setImageResource(R.drawable.zalosdk_ic_fail);
        r0.setVisibility(0);
        setCancelable(true);
        this.g = 1;
        b();
    }

    public void a() {
        this.f = false;
        hide();
    }

    public void a(f r3) {
        show();
        this.f = true;
        int r4 = d.a[r3.ordinal()];
        if (r4 != 1) goto L5;
        c();
        return;
    L5:
        if (r4 != 2) goto L7;
        d();
        return;
    L7:
        if (r4 != 3) goto L9;
        f();
        return;
    L9:
        if (r4 != 4) goto L19;
        e();
        return;
    }

    public void a(String r2) {
        ((TextView) findViewById(R.id.zalosdk_message_ctl)).setText(r2);
    }

    @Override // android.app.Dialog
    public void hide() {
        Log.i(this.a, "hide loading!");
        super.hide();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    @Override // com.zing.zalo.zalosdk.auth.internal.a, android.app.Dialog
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        setContentView(R.layout.zalosdk_activity_processing);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r2) {
        if (this.j == null) goto L6;
        Log.i(b.class.getName(), "cancel");
        this.j.onClose();
        return;
    }

    @Override // android.app.Dialog
    public void show() {
        Log.i(this.a, "show loading..");
        super.show();     // Catch: Exception -> L5
        return;
    L5:
        Log.i(this.a, "error can not show loading");
    }
}
