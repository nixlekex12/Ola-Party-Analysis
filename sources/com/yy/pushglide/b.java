package com.yy.pushglide;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.yy.pushsvc.template.NotificationHandler;
import com.yy.pushsvc.template.ViewEntity;
import com.yy.pushsvc.util.PushLog;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private final ViewEntity a;
    private final Context b;
    private final int c;
    private final Notification d;
    private final int e;
    private float f;
    private NotificationHandler g;
    public String h;
    public String i;
    public int j;
    public int k;

    public b(Context r1, ViewEntity r2, int r3, Notification r4, int r5, int r6, int r7, int r8, String r9, NotificationHandler r10) {
        this.j = r6;
        this.k = r7;
        if (r1 == null) goto L13;
        if (r4 == null) goto L11;
        if (r2 == null) goto L9;
        this.b = r1;
        this.e = r3;
        this.d = r4;
        this.c = r5;
        this.a = r2;
        this.f = Resources.getSystem().getDisplayMetrics().density * r8;
        this.h = r9;
        this.g = r10;
        return;
    L9:
        throw new NullPointerException("RemoteViews object can not be null!");
    L11:
        throw new NullPointerException("Notification object can not be null!");
    L13:
        throw new NullPointerException("Context must not be null!");
    }

    public void a(Exception r4) {
        PushLog.inst().log("NotificationTarget,url=" + this.i + "/erro=" + r4.toString());
        this.g.addComplate(false, this.i, this.h);
    }

    public void b() {
        NotificationHandler r0 = this.g;
        r0.showNotificationDelay(this.c, this.d, r0.maxImgCount * 40000, false, this.h);
    }

    public void c(Bitmap r4) {
        ViewEntity r0 = this.a;
        if (r0.isRemoteViews == false) goto L5;
        r0.mRemoteView.setImageViewBitmap(this.e, r4);
    L6:
        this.g.addComplate(true, this.i, this.h);
        return;
    L5:
        ((ImageView) r0.mView.findViewById(this.e)).setImageBitmap(r4);
        goto L6
    }
}
