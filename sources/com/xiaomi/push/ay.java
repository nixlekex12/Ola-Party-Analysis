package com.xiaomi.push;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NewApi"})
public class ay extends Notification.Builder {
    private Context a;

    public ay(Context r1) {
        super(r1);
        this.a = r1;
    }

    public int a(Resources r2, String r3, String r4, String r5) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return 0;
    L5:
        return r2.getIdentifier(r3, r4, r5);
    }

    public final int a(String r4) {
        return a(a().getResources(), r4, "id", a().getPackageName());
    }

    protected Context a() {
        return this.a;
    }

    public ay a(Bundle r1) {
        super.addExtras(r1);
        return this;
    }

    public ay a(RemoteViews r3) {
        if (Build.VERSION.SDK_INT < 24) goto L5;
        super.setCustomContentView(r3);
    L6:
        return this;
    L5:
        super.setContent(r3);
        goto L6
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ay mo347a(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L9;
    L8:
        return this;
    L9:
        z.a(this, "setColor", new Object[]{Integer.valueOf(Color.parseColor(r4))});     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("fail to set color. " + e);
        goto L8
    }

    public ay a(Map<String, String> r1) {
        return this;
    }

    /* JADX INFO: renamed from: a */
    protected void mo345a() {
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder addExtras(Bundle r1) {
        return a(r1);
    }

    @Override // android.app.Notification.Builder
    public Notification build() {
        mo345a();
        return super.build();
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setCustomContentView(RemoteViews r1) {
        return a(r1);
    }
}
