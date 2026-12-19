package androidx.core.app;

import android.app.Notification;
import android.app.Notification$DecoratedCustomViewStyle;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.RemoteViews;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NotificationCompat {

    public static class Action {
        final Bundle a;

        @Nullable
        private IconCompat b;
        private final RemoteInput[] c;
        private final RemoteInput[] d;
        private boolean e;
        boolean f;
        private final int g;
        private final boolean h;

        @Deprecated
        public int i;
        public CharSequence j;
        public PendingIntent k;
        private boolean l;

        @Retention(RetentionPolicy.SOURCE)
        public @interface SemanticAction {
        }

        public Action(int r3, @Nullable CharSequence r4, @Nullable PendingIntent r5) {
            IconCompat r0 = null;
            if (r3 == 0) goto L6;
            r0 = IconCompat.k(null, "", r3);
        L6:
            this(r0, r4, r5);
        }

        public Action(@Nullable IconCompat r13, @Nullable CharSequence r14, @Nullable PendingIntent r15) {
            this(r13, r14, r15, new Bundle(), null, null, true, 0, true, false, false);
        }

        Action(@Nullable IconCompat r3, @Nullable CharSequence r4, @Nullable PendingIntent r5, @Nullable Bundle r6, @Nullable RemoteInput[] r7, @Nullable RemoteInput[] r8, boolean r9, int r10, boolean r11, boolean r12, boolean r13) {
            this.f = true;
            this.b = r3;
            if (r3 != null) goto L5;
        L7:
            this.j = d.j(r4);
            this.k = r5;
            if (r6 != null) goto L11;
            r6 = new Bundle();
        L11:
            this.a = r6;
            this.c = r7;
            this.d = r8;
            this.e = r9;
            this.g = r10;
            this.f = r11;
            this.h = r12;
            this.l = r13;
            return;
        L5:
            if (r3.p() != 2) goto L7;
            this.i = r3.m();
            goto L7
        }

        @Nullable
        public PendingIntent a() {
            return this.k;
        }

        public boolean b() {
            return this.e;
        }

        @NonNull
        public Bundle c() {
            return this.a;
        }

        @Nullable
        public IconCompat d() {
            if (this.b != null) goto L8;
            int r0 = this.i;
            if (r0 == 0) goto L8;
            this.b = IconCompat.k(null, "", r0);
        L8:
            return this.b;
        }

        @Nullable
        public RemoteInput[] e() {
            return this.c;
        }

        public int f() {
            return this.g;
        }

        public boolean g() {
            return this.f;
        }

        @Nullable
        public CharSequence h() {
            return this.j;
        }

        public boolean i() {
            return this.l;
        }

        public boolean j() {
            return this.h;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface BadgeIconType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface GroupAlertBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface NotificationVisibility {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ServiceNotificationBehavior {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface StreamType {
    }

    public static class a extends f {
        private IconCompat e;
        private IconCompat f;
        private boolean g;
        private CharSequence h;
        private boolean i;

        /* JADX INFO: renamed from: androidx.core.app.NotificationCompat$a$a, reason: collision with other inner class name */
        @RequiresApi
        private static class C0034a {
            @RequiresApi
            static void a(Notification.BigPictureStyle r0, Bitmap r1) {
                r0.bigLargeIcon(r1);
            }

            @RequiresApi
            static void b(Notification.BigPictureStyle r0, CharSequence r1) {
                r0.setSummaryText(r1);
            }
        }

        @RequiresApi
        private static class b {
            @RequiresApi
            static void a(Notification.BigPictureStyle r0, Icon r1) {
                s.a(r0, r1);
            }
        }

        @RequiresApi
        private static class c {
            @RequiresApi
            static void a(Notification.BigPictureStyle r0, Icon r1) {
                u.a(r0, r1);
            }

            @RequiresApi
            static void b(Notification.BigPictureStyle r0, CharSequence r1) {
                v.a(r0, r1);
            }

            @RequiresApi
            static void c(Notification.BigPictureStyle r0, boolean r1) {
                t.a(r0, r1);
            }
        }

        public a() {
        }

        @Override // androidx.core.app.NotificationCompat.f
        @RestrictTo
        public void b(r r8) {
            int r0 = Build.VERSION.SDK_INT;
            Notification.BigPictureStyle r1 = new Notification.BigPictureStyle(r8.a()).setBigContentTitle(this.b);
            IconCompat r2 = this.e;
            Context r5 = null;
            if (r2 == null) goto L14;
            if (r0 < 31) goto L11;
            if ((r8 instanceof r0) == false) goto L8;
            Context r3 = ((r0) r8).f();
        L9:
            c.a(r1, this.e.x(r3));
            goto L14
        L8:
            r3 = null;
            goto L9
        L11:
            if (r2.p() != 1) goto L14;
            r1 = r1.bigPicture(this.e.l());
        L14:
            if (this.g == false) goto L28;
            IconCompat r4 = this.f;
            if (r4 != null) goto L19;
        L17:
            C0034a.a(r1, null);
            goto L28
        L19:
            if (r0 < 23) goto L25;
            if ((r8 instanceof r0) == false) goto L23;
            r5 = ((r0) r8).f();
        L23:
            b.a(r1, this.f.x(r5));
            goto L28
        L25:
            if (r4.p() != 1) goto L17;
            C0034a.a(r1, this.f.l());
        L28:
            if (this.d == false) goto L30;
            C0034a.b(r1, this.c);
        L30:
            if (r0 < 31) goto L33;
            c.c(r1, this.i);
            c.b(r1, this.h);
            return;
        }

        @Override // androidx.core.app.NotificationCompat.f
        @NonNull
        @RestrictTo
        protected String k() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        @NonNull
        public a q(@Nullable Bitmap r1) {
            if (r1 != null) goto L4;
            IconCompat r2 = null;
        L5:
            this.f = r2;
            this.g = true;
            return this;
        L4:
            r2 = IconCompat.g(r1);
            goto L5
        }

        @NonNull
        public a r(@Nullable Bitmap r1) {
            if (r1 != null) goto L4;
            IconCompat r2 = null;
        L5:
            this.e = r2;
            return this;
        L4:
            r2 = IconCompat.g(r1);
            goto L5
        }
    }

    public static class b extends f {
        private CharSequence e;

        public b() {
        }

        @Override // androidx.core.app.NotificationCompat.f
        @RestrictTo
        public void a(@NonNull Bundle r1) {
            super.a(r1);
        }

        @Override // androidx.core.app.NotificationCompat.f
        @RestrictTo
        public void b(r r2) {
            Notification.BigTextStyle r3 = new Notification.BigTextStyle(r2.a()).setBigContentTitle(this.b).bigText(this.e);
            if (this.d == false) goto L6;
            r3.setSummaryText(this.c);
            return;
        }

        @Override // androidx.core.app.NotificationCompat.f
        @NonNull
        @RestrictTo
        protected String k() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @NonNull
        public b q(@Nullable CharSequence r1) {
            this.e = d.j(r1);
            return this;
        }
    }

    public static final class c {
        @Nullable
        public static Notification.BubbleMetadata a(@Nullable c r0) {
            return null;
        }
    }

    public static class d {
        boolean A;
        boolean B;
        boolean C;
        String D;
        Bundle E;
        int F;
        int G;
        Notification H;
        RemoteViews I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        RemoteViews f811J;
        RemoteViews K;
        String L;
        int M;
        String N;
        androidx.core.content.k O;
        long P;
        int Q;
        int R;
        boolean S;
        Notification T;
        boolean U;
        Icon V;

        @Deprecated
        public ArrayList<String> W;

        @RestrictTo
        public Context a;

        @RestrictTo
        public ArrayList<Action> b;

        @NonNull
        @RestrictTo
        public ArrayList<x0> c;
        ArrayList<Action> d;
        CharSequence e;
        CharSequence f;
        PendingIntent g;
        PendingIntent h;
        RemoteViews i;
        Bitmap j;
        CharSequence k;
        int l;
        int m;
        boolean n;
        boolean o;
        boolean p;
        f q;
        CharSequence r;
        CharSequence s;
        CharSequence[] t;
        int u;
        int v;
        boolean w;
        String x;
        boolean y;
        String z;

        @Deprecated
        public d(@NonNull Context r2) {
            this(r2, null);
        }

        public d(@NonNull Context r4, @NonNull String r5) {
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.d = new ArrayList();
            this.n = true;
            this.A = false;
            this.F = 0;
            this.G = 0;
            this.M = 0;
            this.Q = 0;
            this.R = 0;
            Notification r2 = new Notification();
            this.T = r2;
            this.a = r4;
            this.L = r5;
            r2.when = System.currentTimeMillis();
            this.T.audioStreamType = -1;
            this.m = 0;
            this.W = new ArrayList();
            this.S = true;
        }

        @Nullable
        protected static CharSequence j(@Nullable CharSequence r2) {
            if (r2 != null) goto L5;
            return r2;
        L5:
            if (r2.length() > 5120) goto L7;
            return r2;
        L7:
            return r2.subSequence(0, 5120);
        }

        @Nullable
        private Bitmap k(@Nullable Bitmap r10) {
            if (r10 != null) goto L4;
            return r10;
        L4:
            if (Build.VERSION.SDK_INT >= 27) goto L14;
            Resources r0 = this.a.getResources();
            int r1 = r0.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
            int r2 = r0.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
            if (r10.getWidth() <= r1) goto L9;
        L11:
            double r3 = Math.min(((double) r1) / ((double) Math.max(1, r10.getWidth())), ((double) r2) / ((double) Math.max(1, r10.getHeight())));
            return Bitmap.createScaledBitmap(r10, (int) Math.ceil(((double) r10.getWidth()) * r3), (int) Math.ceil(((double) r10.getHeight()) * r3), true);
        L9:
            if (r10.getHeight() > r2) goto L11;
            return r10;
        L14:
            return r10;
        }

        private void x(int r2, boolean r3) {
            if (r3 == false) goto L4;
            Notification r4 = this.T;
            int r5 = r2 | r4.flags;
        L5:
            r4.flags = r5;
            return;
        L4:
            r4 = this.T;
            int r0 = r4.flags;
            r5 = (~r2) & r0;
            goto L5
        }

        @NonNull
        public d A(@Nullable Bitmap r1) {
            this.j = k(r1);
            return this;
        }

        @NonNull
        public d B(@ColorInt int r2, int r3, int r4) {
            Notification r0 = this.T;
            r0.ledARGB = r2;
            r0.ledOnMS = r3;
            r0.ledOffMS = r4;
            if (r3 == 0) goto L6;
            if (r4 == 0) goto L6;
            int r5 = 1;
        L7:
            r0.flags = r5 | (r0.flags & (-2));
            return this;
        L6:
            r5 = 0;
            goto L7
        }

        @NonNull
        public d C(boolean r1) {
            this.A = r1;
            return this;
        }

        @NonNull
        public d D(int r1) {
            this.l = r1;
            return this;
        }

        @NonNull
        public d E(boolean r2) {
            x(2, r2);
            return this;
        }

        @NonNull
        public d F(int r1) {
            this.m = r1;
            return this;
        }

        @NonNull
        public d G(int r1, int r2, boolean r3) {
            this.u = r1;
            this.v = r2;
            this.w = r3;
            return this;
        }

        @NonNull
        public d H(boolean r1) {
            this.n = r1;
            return this;
        }

        @NonNull
        public d I(int r2) {
            this.T.icon = r2;
            return this;
        }

        @NonNull
        public d J(@Nullable Uri r3) {
            Notification r0 = this.T;
            r0.sound = r3;
            r0.audioStreamType = -1;
            r0.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            return this;
        }

        @NonNull
        public d K(@Nullable f r2) {
            if (this.q == r2) goto L7;
            this.q = r2;
            if (r2 == null) goto L7;
            r2.p(this);
        L7:
            return this;
        }

        @NonNull
        public d L(@Nullable CharSequence r2) {
            Notification r0 = this.T;
            r0.tickerText = j(r2);
            return this;
        }

        @NonNull
        public d M(@Nullable long[] r2) {
            this.T.vibrate = r2;
            return this;
        }

        @NonNull
        public d N(int r1) {
            this.G = r1;
            return this;
        }

        @NonNull
        public d O(long r2) {
            this.T.when = r2;
            return this;
        }

        @NonNull
        public d a(int r3, @Nullable CharSequence r4, @Nullable PendingIntent r5) {
            this.b.add(new Action(r3, r4, r5));
            return this;
        }

        @NonNull
        public Notification b() {
            return new r0(this).c();
        }

        @RestrictTo
        public RemoteViews c() {
            return this.f811J;
        }

        @ColorInt
        @RestrictTo
        public int d() {
            return this.F;
        }

        @RestrictTo
        public RemoteViews e() {
            return this.I;
        }

        @NonNull
        public Bundle f() {
            if (this.E != null) goto L6;
            this.E = new Bundle();
        L6:
            return this.E;
        }

        @RestrictTo
        public RemoteViews g() {
            return this.K;
        }

        @RestrictTo
        public int h() {
            return this.m;
        }

        @RestrictTo
        public long i() {
            if (this.n == true) goto L7;
            return 0;
        L7:
            return this.T.when;
        }

        @NonNull
        public d l(boolean r2) {
            x(16, r2);
            return this;
        }

        @NonNull
        public d m(@Nullable String r1) {
            this.D = r1;
            return this;
        }

        @NonNull
        public d n(@NonNull String r1) {
            this.L = r1;
            return this;
        }

        @NonNull
        public d o(@ColorInt int r1) {
            this.F = r1;
            return this;
        }

        @NonNull
        public d p(@Nullable PendingIntent r1) {
            this.g = r1;
            return this;
        }

        @NonNull
        public d q(@Nullable CharSequence r1) {
            this.f = j(r1);
            return this;
        }

        @NonNull
        public d r(@Nullable CharSequence r1) {
            this.e = j(r1);
            return this;
        }

        @NonNull
        public d s(@Nullable RemoteViews r1) {
            this.f811J = r1;
            return this;
        }

        @NonNull
        public d t(@Nullable RemoteViews r1) {
            this.I = r1;
            return this;
        }

        @NonNull
        public d u(@Nullable RemoteViews r1) {
            this.K = r1;
            return this;
        }

        @NonNull
        public d v(int r2) {
            Notification r0 = this.T;
            r0.defaults = r2;
            if ((r2 & 4) == 0) goto L5;
            r0.flags |= 1;
        L5:
            return this;
        }

        @NonNull
        public d w(@Nullable PendingIntent r2) {
            this.T.deleteIntent = r2;
            return this;
        }

        @NonNull
        public d y(@Nullable String r1) {
            this.x = r1;
            return this;
        }

        @NonNull
        public d z(boolean r1) {
            this.y = r1;
            return this;
        }
    }

    public static class e extends f {
        public e() {
        }

        private RemoteViews q(RemoteViews r8, boolean r9) {
            boolean r0 = true;
            int r2 = 0;
            RemoteViews r1 = c(true, R.layout.notification_template_custom_big, false);
            r1.removeAllViews(R.id.actions);
            List<Action> r4 = s(this.a.b);
            if (r9 == false) goto L10;
            if (r4 == null) goto L10;
            int r10 = Math.min(r4.size(), 3);
            if (r10 <= 0) goto L10;
            int r5 = 0;
        L8:
            if (r5 >= r10) goto L11;
            r1.addView(R.id.actions, r(r4.get(r5)));
            r5 = r5 + 1;
        L11:
            if (r0 == true) goto L14;
            r2 = 8;
        L14:
            r1.setViewVisibility(R.id.actions, r2);
            r1.setViewVisibility(R.id.action_divider, r2);
            d(r1, r8);
            return r1;
        L10:
            r0 = false;
            goto L11
        }

        private RemoteViews r(Action r7) {
            if (r7.k != null) goto L5;
            boolean r0 = true;
        L6:
            String r2 = this.a.a.getPackageName();
            if (r0 == false) goto L9;
            int r3 = R.layout.notification_action_tombstone;
        L10:
            RemoteViews r1 = new RemoteViews(r2, r3);
            IconCompat r4 = r7.d();
            if (r4 == null) goto L13;
            r1.setImageViewBitmap(R.id.action_image, h(r4, this.a.a.getResources().getColor(R.color.notification_action_color_filter)));
        L13:
            r1.setTextViewText(R.id.action_text, r7.j);
            if (r0 == true) goto L16;
            r1.setOnClickPendingIntent(R.id.action_container, r7.k);
        L16:
            r1.setContentDescription(R.id.action_container, r7.j);
            return r1;
        L9:
            r3 = R.layout.notification_action;
            goto L10
        L5:
            r0 = false;
            goto L6
        }

        private static List<Action> s(List<Action> r3) {
            if (r3 != null) goto L5;
            return null;
        L5:
            ArrayList r0 = new ArrayList();
            Iterator<Action> r4 = r3.iterator();
        L7:
            if (r4.hasNext() == false) goto L11;
            Action r1 = r4.next();
            if (r1.j() == true) goto L7;
            r0.add(r1);
            goto L7
        L11:
            return r0;
        }

        @Override // androidx.core.app.NotificationCompat.f
        @RestrictTo
        public void b(r r3) {
            if (Build.VERSION.SDK_INT < 24) goto L6;
            r3.a().setStyle(new Notification$DecoratedCustomViewStyle());
            return;
        }

        @Override // androidx.core.app.NotificationCompat.f
        @NonNull
        @RestrictTo
        protected String k() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.NotificationCompat.f
        @RestrictTo
        public RemoteViews m(r r3) {
            if (Build.VERSION.SDK_INT < 24) goto L5;
            return null;
        L5:
            RemoteViews r4 = this.a.c();
            if (r4 != null) goto L9;
            r4 = this.a.e();
        L9:
            if (r4 != null) goto L12;
            return null;
        L12:
            return q(r4, true);
        }

        @Override // androidx.core.app.NotificationCompat.f
        @RestrictTo
        public RemoteViews n(r r3) {
            if (Build.VERSION.SDK_INT < 24) goto L6;
            return null;
        L6:
            if (this.a.e() != null) goto L9;
            return null;
        L9:
            return q(this.a.e(), false);
        }

        @Override // androidx.core.app.NotificationCompat.f
        @RestrictTo
        public RemoteViews o(r r3) {
            if (Build.VERSION.SDK_INT < 24) goto L5;
            return null;
        L5:
            RemoteViews r4 = this.a.g();
            if (r4 == null) goto L8;
            RemoteViews r1 = r4;
        L9:
            if (r4 != null) goto L12;
            return null;
        L12:
            return q(r1, true);
        L8:
            r1 = this.a.e();
            goto L9
        }
    }

    public static abstract class f {

        @RestrictTo
        protected d a;
        CharSequence b;
        CharSequence c;
        boolean d;

        public f() {
        }

        private int e() {
            Resources r0 = this.a.a.getResources();
            int r1 = r0.getDimensionPixelSize(R.dimen.notification_top_pad);
            int r2 = r0.getDimensionPixelSize(R.dimen.notification_top_pad_large_text);
            float r3 = (f(r0.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round(((1.0f - r3) * r1) + (r3 * r2));
        }

        private static float f(float r1, float r2, float r3) {
            if (r1 >= r2) goto L6;
            return r2;
        L6:
            if (r1 > r3) goto L8;
            return r1;
        L8:
            return r3;
        }

        private Bitmap g(int r2, int r3, int r4) {
            return i(IconCompat.j(this.a.a, r2), r3, r4);
        }

        private Bitmap i(@NonNull IconCompat r4, int r5, int r6) {
            Drawable r7 = r4.s(this.a.a);
            if (r6 != 0) goto L5;
            int r0 = r7.getIntrinsicWidth();
        L6:
            if (r6 != 0) goto L8;
            r6 = r7.getIntrinsicHeight();
        L8:
            Bitmap r1 = Bitmap.createBitmap(r0, r6, Bitmap.Config.ARGB_8888);
            r7.setBounds(0, 0, r0, r6);
            if (r5 == 0) goto L11;
            r7.mutate().setColorFilter(new PorterDuffColorFilter(r5, PorterDuff.Mode.SRC_IN));
        L11:
            r7.draw(new Canvas(r1));
            return r1;
        L5:
            r0 = r6;
            goto L6
        }

        private Bitmap j(int r3, int r4, int r5, int r6) {
            if (r6 != 0) goto L4;
            r6 = 0;
        L4:
            Bitmap r7 = g(R.drawable.notification_icon_background, r6, r4);
            Canvas r0 = new Canvas(r7);
            Drawable r8 = this.a.a.getResources().getDrawable(r3).mutate();
            r8.setFilterBitmap(true);
            int r9 = (r4 - r5) / 2;
            int r10 = r5 + r9;
            r8.setBounds(r9, r9, r10, r10);
            r8.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            r8.draw(r0);
            return r7;
        }

        private void l(RemoteViews r3) {
            r3.setViewVisibility(R.id.title, 8);
            r3.setViewVisibility(R.id.text2, 8);
            r3.setViewVisibility(R.id.text, 8);
        }

        @RestrictTo
        public void a(@NonNull Bundle r3) {
            if (this.d == false) goto L5;
            r3.putCharSequence("android.summaryText", this.c);
        L5:
            CharSequence r0 = this.b;
            if (r0 == null) goto L8;
            r3.putCharSequence("android.title.big", r0);
        L8:
            String r1 = k();
            if (r1 == null) goto L12;
            r3.putString("androidx.core.app.extra.COMPAT_TEMPLATE", r1);
            return;
        }

        @RestrictTo
        public abstract void b(r r1);

        @NonNull
        @RestrictTo
        public RemoteViews c(boolean r13, int r14, boolean r15) {
            Resources r0 = this.a.a.getResources();
            RemoteViews r7 = new RemoteViews(this.a.a.getPackageName(), r14);
            this.a.h();
            int r16 = Build.VERSION.SDK_INT;
            d r1 = this.a;
            int r8 = 0;
            if (r1.j == null) goto L9;
            r7.setViewVisibility(R.id.icon, 0);
            r7.setImageViewBitmap(R.id.icon, this.a.j);
            if (r13 == true) goto L7;
        L13:
            CharSequence r17 = this.a.e;
            if (r17 == null) goto L16;
            r7.setTextViewText(R.id.title, r17);
        L16:
            CharSequence r18 = this.a.f;
            boolean r9 = true;
            if (r18 == null) goto L19;
            r7.setTextViewText(R.id.text, r18);
            boolean r19 = true;
        L20:
            d r2 = this.a;
            CharSequence r3 = r2.k;
            if (r3 == null) goto L25;
            r7.setTextViewText(R.id.info, r3);
        L23:
            r7.setViewVisibility(R.id.info, 0);
            r19 = true;
            boolean r11 = true;
        L32:
            CharSequence r4 = this.a.r;
            if (r4 == null) goto L38;
            r7.setTextViewText(R.id.text, r4);
            CharSequence r5 = this.a.f;
            if (r5 == null) goto L37;
            r7.setTextViewText(R.id.text2, r5);
            r7.setViewVisibility(R.id.text2, 0);
            boolean r6 = true;
        L39:
            if (r6 == false) goto L44;
            if (r15 == false) goto L42;
            r7.setTextViewTextSize(R.id.text, 0, r0.getDimensionPixelSize(R.dimen.notification_subtext_size));
        L42:
            r7.setViewPadding(R.id.line1, 0, 0, 0, 0);
        L44:
            if (this.a.i() != 0) goto L46;
            r9 = r11;
        L55:
            if (r9 == false) goto L57;
            int r110 = 0;
        L58:
            r7.setViewVisibility(R.id.right_side, r110);
            if (r19 == true) goto L62;
            r8 = 8;
        L62:
            r7.setViewVisibility(R.id.line3, r8);
            return r7;
        L57:
            r110 = 8;
            goto L58
        L46:
            if (this.a.o == false) goto L52;
            r7.setViewVisibility(R.id.chronometer, 0);
            r7.setLong(R.id.chronometer, "setBase", this.a.i() + (SystemClock.elapsedRealtime() - System.currentTimeMillis()));
            r7.setBoolean(R.id.chronometer, "setStarted", true);
            boolean r10 = this.a.p;
            if (r10 == false) goto L55;
            if (r16 < 24) goto L55;
            w.a(r7, R.id.chronometer, r10);
            goto L55
        L52:
            r7.setViewVisibility(R.id.time, 0);
            r7.setLong(R.id.time, "setTime", this.a.i());
            goto L55
        L37:
            r7.setViewVisibility(R.id.text2, 8);
        L38:
            r6 = false;
            goto L39
        L25:
            if (r2.l > 0) goto L27;
            r7.setViewVisibility(R.id.info, 8);
            r11 = false;
            goto L32
        L27:
            if (this.a.l <= r0.getInteger(R.integer.status_bar_notification_info_maxnum)) goto L29;
            String r111 = r0.getString(R.string.status_bar_notification_info_overflow);
        L30:
            r7.setTextViewText(R.id.info, r111);
            goto L23
        L29:
            r111 = NumberFormat.getIntegerInstance().format(this.a.l);
            goto L30
        L19:
            r19 = false;
            goto L20
        L7:
            if (this.a.T.icon == 0) goto L13;
            int r112 = r0.getDimensionPixelSize(R.dimen.notification_right_icon_size);
            int r12 = r112 - (r0.getDimensionPixelSize(R.dimen.notification_small_icon_background_padding) * 2);
            d r20 = this.a;
            r7.setImageViewBitmap(R.id.right_icon, j(r20.T.icon, r112, r12, r20.d()));
            r7.setViewVisibility(R.id.right_icon, 0);
            goto L13
        L9:
            if (r13 == false) goto L13;
            if (r1.T.icon == 0) goto L13;
            r7.setViewVisibility(R.id.icon, 0);
            int r113 = r0.getDimensionPixelSize(R.dimen.notification_large_icon_width) - r0.getDimensionPixelSize(R.dimen.notification_big_circle_margin);
            int r21 = r0.getDimensionPixelSize(R.dimen.notification_small_icon_size_as_large);
            d r22 = this.a;
            r7.setImageViewBitmap(R.id.icon, j(r22.T.icon, r113, r21, r22.d()));
            goto L13
        }

        @RestrictTo
        public void d(RemoteViews r8, RemoteViews r9) {
            l(r8);
            r8.removeAllViews(R.id.notification_main_column);
            r8.addView(R.id.notification_main_column, r9.clone());
            r8.setViewVisibility(R.id.notification_main_column, 0);
            r8.setViewPadding(R.id.notification_main_column_container, 0, e(), 0, 0);
        }

        Bitmap h(@NonNull IconCompat r2, int r3) {
            return i(r2, r3, 0);
        }

        @Nullable
        @RestrictTo
        protected abstract String k();

        @RestrictTo
        public RemoteViews m(r r1) {
            return null;
        }

        @RestrictTo
        public RemoteViews n(r r1) {
            return null;
        }

        @RestrictTo
        public RemoteViews o(r r1) {
            return null;
        }

        public void p(@Nullable d r2) {
            if (this.a == r2) goto L8;
            this.a = r2;
            if (r2 == null) goto L9;
            r2.K(this);
            return;
        L9:
            return;
        }
    }

    @Nullable
    public static Bundle a(@NonNull Notification r0) {
        return r0.extras;
    }
}
