package com.xiaomi.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class az extends ba {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private PendingIntent f168a;
    private int b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Bitmap f169b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private CharSequence f170c;

    public az(Context r1, int r2, String r3) {
        super(r1, r2, r3);
        this.a = 16777216;
        this.b = 16777216;
        this.c = 16777216;
    }

    private Drawable a(int r5, int r6, int r7, float r8) {
        ShapeDrawable r0 = new ShapeDrawable();
        r0.setShape(new RoundRectShape(new float[]{r8, r8, r8, r8, r8, r8, r8, r8}, null, null));
        r0.getPaint().setColor(r5);
        r0.getPaint().setStyle(Paint.Style.FILL);
        r0.setIntrinsicWidth(r6);
        r0.setIntrinsicHeight(r7);
        return r0;
    }

    private void a(RemoteViews r8, int r9, int r10, int r11, boolean r12) {
        int r5 = a(6.0f);
        r8.setViewPadding(r9, r5, 0, r5, 0);
        if (r12 == false) goto L5;
        int r13 = -1;
    L6:
        r8.setTextColor(r10, r13);
        r8.setTextColor(r11, r13);
        return;
    L5:
        r13 = -16777216;
        goto L6
    }

    @Override // com.xiaomi.push.ba
    public az a(Bitmap r3) {
        if (m368b() == false) goto L13;
        if (r3 == null) goto L13;
        if (r3.getWidth() == 984) goto L8;
    L12:
        com.xiaomi.channel.commonutils.logger.b.m189a("colorful notification bg image resolution error, must [984*177, 984*207]");
        goto L13
    L8:
        if (r3.getHeight() < 177) goto L12;
        if (r3.getHeight() > 207) goto L12;
        this.f169b = r3;
    L13:
        return this;
    }

    public az a(CharSequence r2, PendingIntent r3) {
        if (m368b() == false) goto L5;
        super.a(0, r2, r3);
        this.f170c = r2;
        this.f168a = r3;
    L5:
        return this;
    }

    @Override // com.xiaomi.push.ay
    /* JADX INFO: renamed from: a */
    public az mo347a(String r2) {
        if (m368b() == true) goto L5;
    L9:
        return this;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.b = Color.parseColor(r2);     // Catch: Exception -> L8
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("parse colorful notification button bg color error");
        goto L9
    }

    @Override // com.xiaomi.push.ba
    /* JADX INFO: renamed from: a */
    protected String mo365a() {
        return "notification_colorful";
    }

    @Override // com.xiaomi.push.ba, com.xiaomi.push.ay
    /* JADX INFO: renamed from: a */
    public void mo345a() {
        if (m368b() == false) goto L51;
        super.mo345a();
        Resources r0 = a().getResources();
        String r1 = a().getPackageName();
        int r2 = a(r0, RemoteMessageConst.Notification.ICON, "id", r1);
        if (this.f173a != null) goto L7;
        a(r2);
    L8:
        int r8 = a(r0, "title", "id", r1);
        int r9 = a(r0, RemoteMessageConst.Notification.CONTENT, "id", r1);
        m364a().setTextViewText(r8, this.f175a);
        m364a().setTextViewText(r9, this.f180b);
        if (TextUtils.isEmpty(this.f170c) == true) goto L17;
        int r4 = a(r0, "buttonContainer", "id", r1);
        int r7 = a(r0, "button", "id", r1);
        int r10 = a(r0, "buttonBg", "id", r1);
        m364a().setViewVisibility(r4, 0);
        m364a().setTextViewText(r7, this.f170c);
        m364a().setOnClickPendingIntent(r4, this.f168a);
        if (this.b == 16777216) goto L17;
        int r5 = a(70.0f);
        int r11 = a(29.0f);
        m364a().setImageViewBitmap(r10, com.xiaomi.push.service.ag.a(a(this.b, r5, r11, r11 / 2.0f)));
        RemoteViews r6 = m364a();
        if (m366a(this.b) == false) goto L15;
        int r12 = -1;
    L16:
        r6.setTextColor(r7, r12);
        goto L17
    L15:
        r12 = -16777216;
    L17:
        int r13 = a(r0, "bg", "id", r1);
        int r14 = a(r0, "container", "id", r1);
        if (this.a == 16777216) goto L26;
        if (com.xiaomi.channel.commonutils.android.f.a(a()) < 10) goto L22;
        RemoteViews r3 = m364a();
        Drawable r15 = a(this.a, 984, 192, 30.0f);
    L23:
        r3.setImageViewBitmap(r13, com.xiaomi.push.service.ag.a(r15));
        RemoteViews r16 = m364a();
        boolean r17 = m366a(this.a);
    L24:
        a(r16, r14, r8, r9, r17);
    L50:
        Bundle r18 = new Bundle();
        r18.putBoolean("miui.customHeight", true);
        a(r18);
        a(m364a());
        return;
    L22:
        r3 = m364a();
        r15 = a(this.a, 984, 192, 0.0f);
        goto L23
    L26:
        if (this.f169b == null) goto L45;
        if (com.xiaomi.channel.commonutils.android.f.a(a()) < 10) goto L30;
        RemoteViews r19 = m364a();
        Bitmap r20 = a(this.f169b, 30.0f);
    L31:
        r19.setImageViewBitmap(r13, r20);
        Map<String, String> r21 = this.f178a;
        if (r21 != null) goto L34;
    L36:
        int r22 = this.c;
        if (r22 != 16777216) goto L39;
    L42:
        r17 = true;
    L43:
        r16 = m364a();
        goto L24
    L39:
        if (m366a(r22) == false) goto L42;
        r17 = false;
        goto L43
    L34:
        if (this.c != 16777216) goto L36;
        c(r21.get("notification_image_text_color"));
        goto L36
    L30:
        r19 = m364a();
        r20 = this.f169b;
        goto L31
    L45:
        if (Build.VERSION.SDK_INT < 24) goto L50;
        m364a().setViewVisibility(r2, 8);
        m364a().setViewVisibility(r13, 8);
        z.a(this, "setStyle", new Object[]{com.xiaomi.channel.commonutils.android.j.a(a(), "android.app.Notification$DecoratedCustomViewStyle").getConstructor(new Class[0]).newInstance(new Object[0])});     // Catch: Exception -> L49
    L49:
        com.xiaomi.channel.commonutils.logger.b.m189a("load class DecoratedCustomViewStyle failed");
        goto L50
    L7:
        m364a().setImageViewBitmap(r2, this.f173a);
        goto L8
    L51:
        m367b();
    }

    @Override // com.xiaomi.push.ba
    /* JADX INFO: renamed from: a */
    protected boolean mo346a() {
        if (com.xiaomi.channel.commonutils.android.f.m179a() == true) goto L5;
        return false;
    L5:
        Resources r0 = a().getResources();
        String r2 = a().getPackageName();
        int r3 = a(r0, RemoteMessageConst.Notification.ICON, "id", r2);
        int r5 = a(r0, "title", "id", r2);
        int r1 = a(r0, RemoteMessageConst.Notification.CONTENT, "id", r2);
        if (r3 == 0) goto L11;
        if (r5 == 0) goto L12;
        if (r1 == 0) goto L13;
        return true;
    L13:
        return false;
    L12:
        return false;
    L11:
        return false;
    }

    public az b(String r2) {
        if (m368b() == true) goto L5;
    L9:
        return this;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.a = Color.parseColor(r2);     // Catch: Exception -> L8
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("parse colorful notification bg color error");
        goto L9
    }

    @Override // com.xiaomi.push.ba
    protected String b() {
        return "notification_colorful_copy";
    }

    public az c(String r2) {
        if (m368b() == true) goto L5;
    L9:
        return this;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        this.c = Color.parseColor(r2);     // Catch: Exception -> L8
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("parse colorful notification image text color error");
        goto L9
    }
}
