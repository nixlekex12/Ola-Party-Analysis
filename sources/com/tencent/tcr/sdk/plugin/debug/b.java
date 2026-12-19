package com.tencent.tcr.sdk.plugin.debug;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.component.utils.k;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static volatile WeakReference<a> a;

    public static class a extends LinearLayout {
        public static final /* synthetic */ int j = 0;
        public final SimpleDateFormat a;

        @NonNull
        public final DecimalFormat b;
        public c c;
        public d d;
        public d e;
        public d f;
        public d g;
        public d h;
        public d i;

        /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.debug.b$a$a, reason: collision with other inner class name */
        public class RunnableC0621a implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ a b;

            public RunnableC0621a(a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.h.setText(this.a);
            }
        }

        /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.debug.b$a$b, reason: collision with other inner class name */
        public class RunnableC0622b implements Runnable {
            public final /* synthetic */ String a;
            public final /* synthetic */ a b;

            public RunnableC0622b(a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.i.setText(this.a);
            }
        }

        public a(Context r1, @Nullable AttributeSet r2, int r3) {
            super(r1, r2, r3);
            this.a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            this.b = new DecimalFormat("#.###");
            a();
        }

        public static String a(String r1, Object... r2) {
            return String.format(r1, r2) + "\n";
        }

        public static /* synthetic */ void a(a r0, String r1) {
            r0.setLocalEventMsg(r1);
        }

        public static /* synthetic */ void b(a r0, String r1) {
            r0.setSentEventText(r1);
        }

        private void setLocalEventMsg(String r2) {
            k.c(new RunnableC0622b(this, r2));
        }

        private void setSentEventText(String r2) {
            k.c(new RunnableC0621a(this, r2));
        }

        public final void a() {
            setGravity(8388659);
            setOrientation(1);
            this.d = new d(getContext(), null);
            this.c = new c(getContext(), null);
            this.e = new d(getContext(), null);
            this.h = new d(getContext(), null);
            this.i = new d(getContext(), null);
            this.f = new d(getContext(), null);
            this.g = new d(getContext(), null);
            if (getResources().getConfiguration().orientation != 2) goto L5;
            LinearLayout r1 = new LinearLayout(getContext());
            r1.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            r1.setOrientation(0);
            LinearLayout r5 = new LinearLayout(getContext());
            r5.setOrientation(1);
            LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-2, -2);
            this.c.setLayoutParams(r6);
            r5.addView(this.c);
            this.d.setLayoutParams(r6);
            r5.addView(this.d);
            this.e.setLayoutParams(r6);
            r5.addView(this.e);
            r6.gravity = 51;
            r5.setLayoutParams(r6);
            r1.addView(r5);
            LinearLayout r7 = new LinearLayout(getContext());
            r7.setOrientation(1);
            r7.addView(this.h);
            r7.addView(this.i);
            LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-2, -2);
            r0.gravity = 53;
            r7.setLayoutParams(r0);
            r1.addView(r7);
            addView(r1);
            LinearLayout r2 = new LinearLayout(getContext());
            r2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            r2.setOrientation(0);
            this.f.setLayoutParams(r6);
            r2.addView(this.f);
            this.g.setLayoutParams(r6);
            r2.addView(this.g);
            addView(r2);
            return;
        L5:
            LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -2);
            LinearLayout r4 = new LinearLayout(getContext());
            r4.setOrientation(1);
            this.c.setLayoutParams(r3);
            this.d.setLayoutParams(r3);
            this.e.setLayoutParams(r3);
            this.i.setLayoutParams(r3);
            this.h.setLayoutParams(r3);
            this.g.setLayoutParams(r3);
            this.f.setLayoutParams(r3);
            r4.setLayoutParams(r3);
            r4.addView(this.i);
            r4.addView(this.h);
            r4.addView(this.c);
            r4.addView(this.d);
            r4.addView(this.e);
            r4.addView(this.g);
            r4.addView(this.f);
            addView(r4);
        }
    }
}
