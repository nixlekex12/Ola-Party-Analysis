package com.xiaomi.push;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ax extends ba {
    private int a;
    private Bitmap b;
    private Bitmap c;

    public ax(Context r1, String r2) {
        super(r1, r2);
        this.a = 16777216;
    }

    @Override // com.xiaomi.push.ba
    public ax a(Bitmap r3) {
        if (m368b() == false) goto L13;
        if (r3 == null) goto L13;
        if (r3.getWidth() == 984) goto L8;
    L12:
        com.xiaomi.channel.commonutils.logger.b.m189a("colorful notification banner image resolution error, must belong to [984*184, 984*1678]");
        goto L13
    L8:
        if (184 > r3.getHeight()) goto L12;
        if (r3.getHeight() > 1678) goto L12;
        this.b = r3;
    L13:
        return this;
    }

    @Override // com.xiaomi.push.ay
    /* JADX INFO: renamed from: a */
    public ax mo347a(String r2) {
        if (m368b() == true) goto L5;
    L9:
        return this;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.a = Color.parseColor(r2);     // Catch: Exception -> L8
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("parse banner notification image text color error");
        goto L9
    }

    @Override // com.xiaomi.push.ba
    public ba a(Bitmap r1) {
        return this;
    }

    @Override // com.xiaomi.push.ba
    /* JADX INFO: renamed from: a */
    protected String mo365a() {
        return "notification_banner";
    }

    @Override // com.xiaomi.push.ba, com.xiaomi.push.ay
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo345a() {
        if (m368b() == true) goto L5;
    L26:
        m367b();
        return;
    L5:
        if (this.b == null) goto L26;
        super.mo345a();
        Resources r0 = a().getResources();
        String r1 = a().getPackageName();
        int r2 = a(r0, "bg", "id", r1);
        if (com.xiaomi.channel.commonutils.android.f.a(a()) < 10) goto L9;
        RemoteViews r4 = m364a();
        Bitmap r5 = a(this.b, 30.0f);
    L10:
        r4.setImageViewBitmap(r2, r5);
        int r3 = a(r0, RemoteMessageConst.Notification.ICON, "id", r1);
        if (this.c == null) goto L13;
        m364a().setImageViewBitmap(r3, this.c);
    L14:
        int r6 = a(r0, "title", "id", r1);
        m364a().setTextViewText(r6, this.f175a);
        Map<String, String> r7 = this.f178a;
        if (r7 != null) goto L17;
    L19:
        RemoteViews r8 = m364a();
        int r9 = this.a;
        if (r9 != 16777216) goto L22;
    L24:
        int r10 = -1;
    L25:
        r8.setTextColor(r6, r10);
        a(m364a());
        Bundle r11 = new Bundle();
        r11.putBoolean("miui.customHeight", true);
        a(r11);
        return;
    L22:
        if (m366a(r9) == false) goto L24;
        r10 = -16777216;
        goto L25
    L17:
        if (this.a != 16777216) goto L19;
        mo347a(r7.get("notification_image_text_color"));
        goto L19
    L13:
        a(r3);
        goto L14
    L9:
        r4 = m364a();
        r5 = this.b;
        goto L10
    }

    @Override // com.xiaomi.push.ba
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean mo346a() {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L5;
        return false;
    L5:
        Resources r0 = a().getResources();
        String r2 = a().getPackageName();
        int r3 = a(a().getResources(), "bg", "id", a().getPackageName());
        int r4 = a(r0, RemoteMessageConst.Notification.ICON, "id", r2);
        int r1 = a(r0, "title", "id", r2);
        if (r3 == 0) goto L13;
        if (r4 == 0) goto L14;
        if (r1 != 0) goto L10;
        return false;
    L10:
        if (com.xiaomi.channel.commonutils.android.f.a(a()) < 9) goto L16;
        return true;
    L16:
        return false;
    L14:
        return false;
    L13:
        return false;
    }

    public ax b(Bitmap r2) {
        if (m368b() == false) goto L6;
        if (r2 == null) goto L6;
        this.c = r2;
    L6:
        return this;
    }

    @Override // com.xiaomi.push.ba
    protected String b() {
        return null;
    }

    @Override // com.xiaomi.push.ba, android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setLargeIcon(Bitmap r1) {
        return a(r1);
    }
}
