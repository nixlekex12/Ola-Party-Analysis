package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    class a extends p {
        final /* synthetic */ Class a;
        final /* synthetic */ b b;
        final /* synthetic */ q c;

        a(Class r1, b r2, q r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r1, Bundle r2) {
            if (this.a.isInstance(r1) == false) goto L6;
            this.b.a(r1);
            return;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r2) {
            if (this.a.isInstance(r2) == true) goto L5;
            return;
        L5:
            if (r2.isChangingConfigurations() == true) goto L9;
            this.c.b(this);
            return;
        }
    }

    public interface b {
        void a(Activity r1);
    }

    public static Activity a(View r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        Context r3 = r2.getContext();
    L7:
        if ((r3 instanceof ContextWrapper) == false) goto L13;
        if ((r3 instanceof Activity) == true) goto L11;
        r3 = ((ContextWrapper) r3).getBaseContext();
        goto L7
    L11:
        return (Activity) r3;
    L13:
        return null;
    }

    public static void a(Context r1, Class r2) {
        Intent r0 = new Intent(r1, r2);
        if ((r1 instanceof Activity) == true) goto L5;
        r0.setFlags(268435456);
    L5:
        r1.startActivity(r0);
    }

    public static void a(Context r1, Class r2, q r3, b r4) {
        r3.a(new a(r2, r4, r3));
        a(r1, r2);
    }

    public static void a(boolean r1, Activity r2) {
        if (r1 == true) goto L5;
    L9:
        r2.getWindow().getDecorView().setSystemUiVisibility(5894);
        return;
    L5:
        if (x3.b() == false) goto L9;
        WindowInsetsController r3 = androidx.core.view.g4.a(r2.getWindow());
        if (r3 == null) goto L9;
        androidx.core.view.f4.a(r3, 2);
        androidx.core.view.h4.a(r3, y30.a());
    }

    public static boolean a(Activity r1) {
        if (r1 != null) goto L4;
    L13:
        return true;
    L4:
        if (r1.isFinishing() == true) goto L13;
        if (r1.isChangingConfigurations() == true) goto L13;
        if (x3.d() == true) goto L10;
    L12:
        return false;
    L10:
        if (r1.isDestroyed() == false) goto L12;
        goto L12
    }
}
