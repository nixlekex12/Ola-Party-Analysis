package com.xiaomi.push;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ba extends ay {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Bitmap f173a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private RemoteViews f174a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected CharSequence f175a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f176a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<Notification.Action> f177a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Map<String, String> f178a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f179a;
    private int b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected CharSequence f180b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f181b;

    public ba(Context r1, int r2, String r3) {
        super(r1);
        this.f177a = new ArrayList();
        this.b = 0;
        this.f176a = r3;
        this.a = r2;
        m361c();
    }

    public ba(Context r2, String r3) {
        this(r2, 0, r3);
    }

    private Bitmap a() {
        return com.xiaomi.push.service.ag.a(com.xiaomi.channel.commonutils.android.a.m166a(a(), this.f176a));
    }

    private String c() {
        boolean r0 = e();
        this.f181b = r0;
        if (r0 == false) goto L6;
        return b();
    L6:
        return mo365a();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private void m361c() {
        int r0 = a(a().getResources(), c(), "layout", a().getPackageName());
        if (r0 == 0) goto L5;
        this.f174a = new RemoteViews(a().getPackageName(), r0);
        this.f179a = mo346a();
        return;
    L5:
        com.xiaomi.channel.commonutils.logger.b.m189a("create RemoteViews failed, no such layout resource was found");
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m362c() {
        Map<String, String> r0 = this.f178a;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (Boolean.parseBoolean(r0.get("custom_builder_set_title")) == false) goto L7;
        return true;
    }

    private void d() {
        super.setContentTitle(this.f175a);
        super.setContentText(this.f180b);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m363d() {
        if (TextUtils.isEmpty(b()) == false) goto L5;
    L7:
        return false;
    L5:
        if (TextUtils.isEmpty(this.f176a) == true) goto L7;
        return true;
    }

    private boolean e() {
        if (m363d() == true) goto L5;
    L7:
        return false;
    L5:
        if (f() == false) goto L7;
        return true;
    }

    private boolean f() {
        List<StatusBarNotification> r0 = com.xiaomi.push.service.aq.a(a(), this.f176a).m646b();
        if (r0 != null) goto L5;
    L17:
        return false;
    L5:
        if (r0.isEmpty() == true) goto L17;
        Iterator<StatusBarNotification> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L17;
        StatusBarNotification r2 = r1.next();
        if (r2.getId() != this.a) goto L9;
        Notification r3 = r2.getNotification();
        if (r3 != null) goto L16;
        return false;
    L16:
        return !r3.extras.getBoolean("mipush.customCopyLayout", true);
    }

    protected int a(float r2) {
        return (int) ((r2 * a().getResources().getDisplayMetrics().density) + 0.5f);
    }

    protected Bitmap a(Bitmap r8, float r9) {
        Bitmap r0 = Bitmap.createBitmap(r8.getWidth(), r8.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r0);
        Paint r2 = new Paint();
        r2.setAntiAlias(true);
        Rect r3 = new Rect(0, 0, r8.getWidth(), r8.getHeight());
        r1.drawRoundRect(new RectF(r3), r9, r9, r2);
        r2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        r1.drawBitmap(r8, r3, r3, r2);
        if (r8.isRecycled() == true) goto L5;
        r8.recycle();
    L5:
        return r0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public final RemoteViews m364a() {
        return this.f174a;
    }

    @Override // com.xiaomi.push.ay
    public ay a(Map<String, String> r1) {
        this.f178a = r1;
        return this;
    }

    public ba a(int r2, CharSequence r3, PendingIntent r4) {
        a(new Notification.Action(r2, r3, r4));
        return this;
    }

    public ba a(Notification.Action r3) {
        if (r3 == null) goto L4;
        this.f177a.add(r3);
    L4:
        int r0 = this.b;
        this.b = r0 + 1;
        a(r0, r3);
        return this;
    }

    public ba a(Bitmap r1) {
        this.f173a = r1;
        return this;
    }

    public ba a(CharSequence r1) {
        this.f175a = r1;
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected abstract String mo365a();

    @Override // com.xiaomi.push.ay
    /* JADX INFO: renamed from: a */
    protected void mo345a() {
        super.mo345a();
        Bundle r0 = new Bundle();
        if (m363d() == false) goto L5;
        r0.putBoolean("mipush.customCopyLayout", this.f181b);
    L6:
        r0.putBoolean("miui.customHeight", false);
        r0.putBoolean("mipush.customNotification", true);
        r0.putInt("mipush.customLargeIconId", a("large_icon"));
        if (this.f177a.size() <= 0) goto L10;
        Notification.Action[] r1 = new Notification.Action[this.f177a.size()];
        this.f177a.toArray(r1);
        r0.putParcelableArray("mipush.customActions", r1);
    L10:
        if (m362c() == false) goto L12;
    L15:
        d();
    L16:
        a(r0);
        return;
    L12:
        if (com.xiaomi.push.service.ar.m648a(a().getContentResolver()) == false) goto L15;
        r0.putCharSequence("mipush.customTitle", this.f175a);
        r0.putCharSequence("mipush.customContent", this.f180b);
        goto L16
    L5:
        r0.putBoolean("mipush.customCopyLayout", false);
        goto L6
    }

    protected void a(int r3) {
        Bitmap r0 = a();
        if (r0 == null) goto L5;
        m364a().setImageViewBitmap(r3, r0);
        return;
    L5:
        int r1 = com.xiaomi.channel.commonutils.android.a.b(a(), this.f176a);
        if (r1 == 0) goto L10;
        m364a().setImageViewResource(r3, r1);
        return;
    }

    protected void a(int r1, Notification.Action r2) {
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo346a();

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected final boolean m366a(int r7) {
        if ((((((double) Color.red(r7)) * 0.299d) + (((double) Color.green(r7)) * 0.587d)) + (((double) Color.blue(r7)) * 0.114d)) >= 192.0d) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder addAction(int r1, CharSequence r2, PendingIntent r3) {
        return a(r1, r2, r3);
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder addAction(Notification.Action r1) {
        return a(r1);
    }

    public ba b(CharSequence r1) {
        this.f180b = r1;
        return this;
    }

    protected abstract String b();

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final void m367b() {
        super.setContentTitle(this.f175a);
        super.setContentText(this.f180b);
        Bitmap r0 = this.f173a;
        if (r0 == null) goto L6;
        super.setLargeIcon(r0);
        return;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected final boolean m368b() {
        return this.f179a;
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setContentText(CharSequence r1) {
        return b(r1);
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setContentTitle(CharSequence r1) {
        return a(r1);
    }

    @Override // android.app.Notification.Builder
    public /* synthetic */ Notification.Builder setLargeIcon(Bitmap r1) {
        return a(r1);
    }
}
