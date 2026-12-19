package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class r0 implements r {
    private final Context a;
    private final Notification.Builder b;
    private final NotificationCompat.d c;
    private RemoteViews d;
    private RemoteViews e;
    private final List<Bundle> f;
    private final Bundle g;
    private int h;
    private RemoteViews i;

    r0(NotificationCompat.d r14) {
        this.f = new ArrayList();
        this.g = new Bundle();
        this.c = r14;
        this.a = r14.a;
        if (Build.VERSION.SDK_INT < 26) goto L5;
        Notification.Builder r0 = new Notification.Builder(r14.a, r14.L);
    L6:
        this.b = r0;
        Notification r1 = r14.T;
        Notification.Builder r2 = this.b.setWhen(r1.when).setSmallIcon(r1.icon, r1.iconLevel).setContent(r1.contentView).setTicker(r1.tickerText, r14.i).setVibrate(r1.vibrate).setLights(r1.ledARGB, r1.ledOnMS, r1.ledOffMS);
        if ((r1.flags & 2) == 0) goto L9;
        boolean r3 = true;
    L10:
        Notification.Builder r4 = r2.setOngoing(r3);
        if ((r1.flags & 8) == 0) goto L13;
        boolean r5 = true;
    L14:
        Notification.Builder r6 = r4.setOnlyAlertOnce(r5);
        if ((r1.flags & 16) == 0) goto L17;
        boolean r7 = true;
    L18:
        Notification.Builder r8 = r6.setAutoCancel(r7).setDefaults(r1.defaults).setContentTitle(r14.e).setContentText(r14.f).setContentInfo(r14.k).setContentIntent(r14.g).setDeleteIntent(r1.deleteIntent);
        PendingIntent r9 = r14.h;
        if ((r1.flags & TJ.FLAG_FORCESSE3) == 0) goto L21;
        boolean r10 = true;
    L22:
        r8.setFullScreenIntent(r9, r10).setLargeIcon(r14.j).setNumber(r14.l).setProgress(r14.u, r14.v, r14.w);
        this.b.setSubText(r14.r).setUsesChronometer(r14.o).setPriority(r14.m);
        Iterator<NotificationCompat.Action> r11 = r14.b.iterator();
    L24:
        if (r11.hasNext() == false) goto L26;
        b(r11.next());
        goto L24
    L26:
        Bundle r12 = r14.E;
        if (r12 == null) goto L29;
        this.g.putAll(r12);
    L29:
        int r13 = Build.VERSION.SDK_INT;
        this.d = r14.I;
        this.e = r14.f811J;
        this.b.setShowWhen(r14.n);
        this.b.setLocalOnly(r14.A).setGroup(r14.x).setGroupSummary(r14.y).setSortKey(r14.z);
        this.h = r14.Q;
        this.b.setCategory(r14.D).setColor(r14.F).setVisibility(r14.G).setPublicVersion(r14.H).setSound(r1.sound, r1.audioAttributes);
        if (r13 >= 28) goto L32;
        List r15 = e(g(r14.c), r14.W);
    L33:
        if (r15 != null) goto L35;
    L40:
        this.i = r14.K;
        if (r14.d.size() <= 0) goto L50;
        Bundle r16 = r14.f().getBundle("android.car.EXTENSIONS");
        if (r16 != null) goto L45;
        r16 = new Bundle();
    L45:
        Bundle r17 = new Bundle(r16);
        Bundle r18 = new Bundle();
        int r19 = 0;
    L47:
        if (r19 >= r14.d.size()) goto L49;
        r18.putBundle(Integer.toString(r19), s0.a(r14.d.get(r19)));
        r19 = r19 + 1;
        goto L47
    L49:
        r16.putBundle("invisible_actions", r18);
        r17.putBundle("invisible_actions", r18);
        r14.f().putBundle("android.car.EXTENSIONS", r16);
        this.g.putBundle("android.car.EXTENSIONS", r17);
    L50:
        int r20 = Build.VERSION.SDK_INT;
        if (r20 < 23) goto L56;
        Icon r21 = r14.V;
        if (r21 == null) goto L56;
        x.a(this.b, r21);
    L56:
        if (r20 < 24) goto L67;
        p0.a(this.b.setExtras(r14.E), r14.t);
        RemoteViews r22 = r14.I;
        if (r22 == null) goto L60;
        q0.a(this.b, r22);
    L60:
        RemoteViews r23 = r14.f811J;
        if (r23 == null) goto L63;
        y.a(this.b, r23);
    L63:
        RemoteViews r24 = r14.K;
        if (r24 == null) goto L67;
        z.a(this.b, r24);
    L67:
        if (r20 < 26) goto L74;
        o0.a(d0.a(c0.a(b0.a(a0.a(this.b, r14.M), r14.s), r14.N), r14.P), r14.Q);
        if (r14.C == false) goto L72;
        i0.a(this.b, r14.B);
    L72:
        if (TextUtils.isEmpty(r14.L) == true) goto L74;
        this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
    L74:
        if (r20 < 28) goto L79;
        Iterator<x0> r25 = r14.c.iterator();
    L77:
        if (r25.hasNext() == false) goto L79;
        x0 r26 = r25.next();
        j0.a(this.b, r26.h());
    L79:
        int r27 = Build.VERSION.SDK_INT;
        if (r27 < 29) goto L85;
        k0.a(this.b, r14.S);
        l0.a(this.b, NotificationCompat.c.a(null));
        androidx.core.content.k r28 = r14.O;
        if (r28 == null) goto L85;
        m0.a(this.b, r28.c());
    L85:
        if (r27 < 31) goto L90;
        int r29 = r14.R;
        if (r29 == 0) goto L90;
        n0.a(this.b, r29);
    L90:
        if (r14.U == true) goto L92;
        return;
    L92:
        if (this.c.y == false) goto L94;
        this.h = 2;
    L95:
        this.b.setVibrate(null);
        this.b.setSound(null);
        int r110 = (r1.defaults & (-2)) & (-3);
        r1.defaults = r110;
        this.b.setDefaults(r110);
        if (r27 >= 26) goto L98;
        return;
    L98:
        if (TextUtils.isEmpty(this.c.x) == false) goto L100;
        this.b.setGroup("silent");
    L100:
        o0.a(this.b, this.h);
        return;
    L94:
        this.h = 1;
        goto L95
    L35:
        if (r15.isEmpty() == true) goto L40;
        Iterator r30 = r15.iterator();
    L38:
        if (r30.hasNext() == false) goto L40;
        String r31 = (String) r30.next();
        this.b.addPerson(r31);
        goto L38
    L32:
        r15 = r14.W;
        goto L33
    L21:
        r10 = false;
        goto L22
    L17:
        r7 = false;
        goto L18
    L13:
        r5 = false;
        goto L14
    L9:
        r3 = false;
        goto L10
    L5:
        r0 = new Notification.Builder(r14.a);
        goto L6
    }

    private void b(NotificationCompat.Action r6) {
        int r0 = Build.VERSION.SDK_INT;
        IconCompat r1 = r6.d();
        int r3 = 0;
        if (r0 < 23) goto L10;
        if (r1 == null) goto L7;
        Icon r2 = r1.w();
    L8:
        Notification.Action.Builder r4 = new Notification.Action.Builder(r2, r6.h(), r6.a());
    L15:
        if (r6.e() == null) goto L20;
        android.app.RemoteInput[] r5 = RemoteInput.b(r6.e());
        int r7 = r5.length;
    L17:
        if (r3 >= r7) goto L20;
        r4.addRemoteInput(r5[r3]);
        r3 = r3 + 1;
    L20:
        if (r6.c() == null) goto L22;
        Bundle r8 = new Bundle(r6.c());
    L23:
        r8.putBoolean("android.support.allowGeneratedReplies", r6.b());
        int r9 = Build.VERSION.SDK_INT;
        if (r9 < 24) goto L26;
        e0.a(r4, r6.b());
    L26:
        r8.putInt("android.support.action.semanticAction", r6.f());
        if (r9 < 28) goto L30;
        f0.a(r4, r6.f());
    L30:
        if (r9 < 29) goto L33;
        g0.a(r4, r6.j());
    L33:
        if (r9 < 31) goto L35;
        h0.a(r4, r6.i());
    L35:
        r8.putBoolean("android.support.action.showsUserInterface", r6.g());
        r4.addExtras(r8);
        this.b.addAction(r4.build());
        return;
    L22:
        r8 = new Bundle();
        goto L23
    L7:
        r2 = null;
        goto L8
    L10:
        if (r1 == null) goto L12;
        int r10 = r1.m();
    L13:
        r4 = new Notification.Action.Builder(r10, r6.h(), r6.a());
        goto L15
    L12:
        r10 = 0;
        goto L13
    }

    @Nullable
    private static List<String> e(@Nullable List<String> r3, @Nullable List<String> r4) {
        if (r3 != null) goto L4;
        return r4;
    L4:
        if (r4 != null) goto L6;
        return r3;
    L6:
        androidx.collection.b r0 = new androidx.collection.b(r3.size() + r4.size());
        r0.addAll(r3);
        r0.addAll(r4);
        return new ArrayList(r0);
    }

    @Nullable
    private static List<String> g(@Nullable List<x0> r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList(r2.size());
        Iterator<x0> r3 = r2.iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        r0.add(r3.next().g());
        goto L7
    L9:
        return r0;
    }

    private void h(Notification r2) {
        r2.sound = null;
        r2.vibrate = null;
        r2.defaults = (r2.defaults & (-2)) & (-3);
    }

    @Override // androidx.core.app.r
    public Notification.Builder a() {
        return this.b;
    }

    public Notification c() {
        NotificationCompat.f r0 = this.c.q;
        if (r0 == null) goto L5;
        r0.b(this);
    L5:
        if (r0 == null) goto L7;
        RemoteViews r1 = r0.n(this);
    L8:
        Notification r2 = d();
        if (r1 == null) goto L11;
    L10:
        r2.contentView = r1;
    L14:
        if (r0 == null) goto L18;
        RemoteViews r3 = r0.m(this);
        if (r3 == null) goto L18;
        r2.bigContentView = r3;
    L18:
        if (r0 == null) goto L22;
        RemoteViews r4 = this.c.q.o(this);
        if (r4 == null) goto L22;
        r2.headsUpContentView = r4;
    L22:
        if (r0 == null) goto L26;
        Bundle r5 = NotificationCompat.a(r2);
        if (r5 == null) goto L26;
        r0.a(r5);
    L26:
        return r2;
    L11:
        r1 = this.c.I;
        if (r1 == null) goto L14;
    L7:
        r1 = null;
        goto L8
    }

    protected Notification d() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 26) goto L7;
        return this.b.build();
    L7:
        if (r0 < 24) goto L25;
        Notification r1 = this.b.build();
        if (this.h != 0) goto L11;
    L24:
        return r1;
    L11:
        if (r1.getGroup() == null) goto L18;
        if ((r1.flags & 512) == 0) goto L18;
        if (this.h != 2) goto L18;
        h(r1);
    L18:
        if (r1.getGroup() == null) goto L24;
        if ((r1.flags & 512) != 0) goto L24;
        if (this.h != 1) goto L24;
        h(r1);
        goto L24
    L25:
        this.b.setExtras(this.g);
        Notification r2 = this.b.build();
        RemoteViews r3 = this.d;
        if (r3 == null) goto L28;
        r2.contentView = r3;
    L28:
        RemoteViews r4 = this.e;
        if (r4 == null) goto L31;
        r2.bigContentView = r4;
    L31:
        RemoteViews r5 = this.i;
        if (r5 == null) goto L35;
        r2.headsUpContentView = r5;
    L35:
        if (this.h != 0) goto L37;
    L50:
        return r2;
    L37:
        if (r2.getGroup() == null) goto L44;
        if ((r2.flags & 512) == 0) goto L44;
        if (this.h != 2) goto L44;
        h(r2);
    L44:
        if (r2.getGroup() == null) goto L50;
        if ((r2.flags & 512) != 0) goto L50;
        if (this.h != 1) goto L50;
        h(r2);
        goto L50
    }

    Context f() {
        return this.a;
    }
}
