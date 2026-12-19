package androidx.media;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    static final boolean g = false;
    private g a;
    final androidx.collection.a<IBinder, f> b;
    f c;
    final p d;
    MediaSessionCompat.Token f;

    class a extends l<List<MediaBrowserCompat.MediaItem>> {
        final /* synthetic */ f f;
        final /* synthetic */ String g;
        final /* synthetic */ Bundle h;
        final /* synthetic */ Bundle i;
        final /* synthetic */ MediaBrowserServiceCompat j;

        a(MediaBrowserServiceCompat r1, Object r2, f r3, String r4, Bundle r5, Bundle r6) {
            this.j = r1;
            this.f = r3;
            this.g = r4;
            this.h = r5;
            this.i = r6;
            super(r2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        /* bridge */ /* synthetic */ void d(List<MediaBrowserCompat.MediaItem> r1) {
            h(r1);
        }

        void h(List<MediaBrowserCompat.MediaItem> r5) {
            if (this.j.b.get(this.f.f.asBinder()) == this.f) goto L7;
            boolean r6 = MediaBrowserServiceCompat.g;
            return;
        L7:
            if ((a() & 1) == 0) goto L13;
            r5 = this.j.b(r5, this.h);
        L13:
            this.f.f.a(this.g, r5, this.h, this.i);     // Catch: RemoteException -> L11
            return;
        L11:
            Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + this.g + " package=" + this.f.a);
        }
    }

    class b extends l<MediaBrowserCompat.MediaItem> {
        final /* synthetic */ ResultReceiver f;
        final /* synthetic */ MediaBrowserServiceCompat g;

        b(MediaBrowserServiceCompat r1, Object r2, ResultReceiver r3) {
            this.g = r1;
            this.f = r3;
            super(r2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        /* bridge */ /* synthetic */ void d(MediaBrowserCompat.MediaItem r1) {
            h(r1);
        }

        void h(MediaBrowserCompat.MediaItem r3) {
            if ((a() & 2) == 0) goto L6;
            this.f.send(-1, null);
            return;
        L6:
            Bundle r0 = new Bundle();
            r0.putParcelable("media_item", r3);
            this.f.send(0, r0);
        }
    }

    class c extends l<List<MediaBrowserCompat.MediaItem>> {
        final /* synthetic */ ResultReceiver f;
        final /* synthetic */ MediaBrowserServiceCompat g;

        c(MediaBrowserServiceCompat r1, Object r2, ResultReceiver r3) {
            this.g = r1;
            this.f = r3;
            super(r2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        /* bridge */ /* synthetic */ void d(List<MediaBrowserCompat.MediaItem> r1) {
            h(r1);
        }

        void h(List<MediaBrowserCompat.MediaItem> r4) {
            if ((a() & 4) != 0) goto L8;
            if (r4 == null) goto L8;
            Bundle r0 = new Bundle();
            r0.putParcelableArray("search_results", (Parcelable[]) r4.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f.send(0, r0);
            return;
        L8:
            this.f.send(-1, null);
        }
    }

    class d extends l<Bundle> {
        final /* synthetic */ ResultReceiver f;
        final /* synthetic */ MediaBrowserServiceCompat g;

        d(MediaBrowserServiceCompat r1, Object r2, ResultReceiver r3) {
            this.g = r1;
            this.f = r3;
            super(r2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        void c(Bundle r3) {
            this.f.send(-1, r3);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        /* bridge */ /* synthetic */ void d(Bundle r1) {
            h(r1);
        }

        void h(Bundle r3) {
            this.f.send(0, r3);
        }
    }

    public static final class e {
    }

    private class f implements IBinder.DeathRecipient {
        public final String a;
        public final int b;
        public final int c;
        public final androidx.media.e d;
        public final Bundle e;
        public final n f;
        public final HashMap<String, List<androidx.core.util.d<IBinder, Bundle>>> g;
        final /* synthetic */ MediaBrowserServiceCompat h;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a;
                r0.h.b.remove(r0.f.asBinder());
            }
        }

        f(MediaBrowserServiceCompat r1, String r2, int r3, int r4, Bundle r5, n r6) {
            this.h = r1;
            this.g = new HashMap();
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = new androidx.media.e(r2, r3, r4);
            this.e = r5;
            this.f = r6;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.h.d.post(new a(this));
        }
    }

    interface g {
        IBinder onBind(Intent r1);

        void onCreate();
    }

    @RequiresApi
    class h implements g, androidx.media.b.d {
        final List<Bundle> a;
        Object b;
        Messenger c;
        final /* synthetic */ MediaBrowserServiceCompat d;

        class a extends l<List<MediaBrowserCompat.MediaItem>> {
            final /* synthetic */ androidx.media.b.c f;
            final /* synthetic */ h g;

            a(h r1, Object r2, androidx.media.b.c r3) {
                this.g = r1;
                this.f = r3;
                super(r2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.l
            /* bridge */ /* synthetic */ void d(List<MediaBrowserCompat.MediaItem> r1) {
                h(r1);
            }

            void h(List<MediaBrowserCompat.MediaItem> r5) {
                if (r5 == null) goto L7;
                ArrayList r0 = new ArrayList();
                Iterator<MediaBrowserCompat.MediaItem> r6 = r5.iterator();
            L5:
                if (r6.hasNext() == false) goto L8;
                MediaBrowserCompat.MediaItem r1 = r6.next();
                Parcel r2 = Parcel.obtain();
                r1.writeToParcel(r2, 0);
                r0.add(r2);
            L8:
                this.f.b(r0);
                return;
            L7:
                r0 = null;
                goto L8
            }
        }

        h(MediaBrowserServiceCompat r1) {
            this.d = r1;
            this.a = new ArrayList();
        }

        @Override // androidx.media.b.d
        public androidx.media.b.a b(String r11, int r12, Bundle r13) {
            if (r13 != null) goto L5;
        L14:
            MediaBrowserServiceCompat r1 = this.d;
            r1.c = new f(r1, r11, -1, r12, r13, null);
            this.d.e(r11, r12, r13);
            this.d.c = null;
            return null;
        L5:
            if (r13.getInt("extra_client_version", 0) == 0) goto L14;
            r13.remove("extra_client_version");
            this.c = new Messenger(this.d.d);
            Bundle r2 = new Bundle();
            r2.putInt("extra_service_version", 2);
            androidx.core.app.m.b(r2, "extra_messenger", this.c.getBinder());
            MediaSessionCompat.Token r3 = this.d.f;
            if (r3 == null) goto L13;
            android.support.v4.media.session.b r4 = r3.getExtraBinder();
            if (r4 != null) goto L11;
            IBinder r5 = null;
        L12:
            androidx.core.app.m.b(r2, "extra_session_binder", r5);
            goto L14
        L11:
            r5 = r4.asBinder();
            goto L12
        L13:
            this.a.add(r2);
            goto L14
        }

        @Override // androidx.media.b.d
        public void c(String r2, androidx.media.b.c<List<Parcel>> r3) {
            a r0 = new a(this, r2, r3);
            this.d.f(r2, r0);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder onBind(Intent r2) {
            return androidx.media.b.b(this.b, r2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            Object r0 = androidx.media.b.a(this.d, this);
            this.b = r0;
            androidx.media.b.c(r0);
        }
    }

    @RequiresApi
    class i extends h implements androidx.media.c.b {
        final /* synthetic */ MediaBrowserServiceCompat e;

        class a extends l<MediaBrowserCompat.MediaItem> {
            final /* synthetic */ androidx.media.b.c f;
            final /* synthetic */ i g;

            a(i r1, Object r2, androidx.media.b.c r3) {
                this.g = r1;
                this.f = r3;
                super(r2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.l
            /* bridge */ /* synthetic */ void d(MediaBrowserCompat.MediaItem r1) {
                h(r1);
            }

            void h(MediaBrowserCompat.MediaItem r3) {
                if (r3 != null) goto L4;
                androidx.media.b.c r4 = this.f;
                Parcel r0 = null;
            L5:
                r4.b(r0);
                return;
            L4:
                r0 = Parcel.obtain();
                r3.writeToParcel(r0, 0);
                r4 = this.f;
                goto L5
            }
        }

        i(MediaBrowserServiceCompat r1) {
            this.e = r1;
            super(r1);
        }

        @Override // androidx.media.c.b
        public void d(String r2, androidx.media.b.c<Parcel> r3) {
            a r0 = new a(this, r2, r3);
            this.e.h(r2, r0);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            Object r0 = androidx.media.c.a(this.e, this);
            this.b = r0;
            androidx.media.b.c(r0);
        }
    }

    @RequiresApi
    class j extends i implements androidx.media.d.c {
        final /* synthetic */ MediaBrowserServiceCompat f;

        class a extends l<List<MediaBrowserCompat.MediaItem>> {
            final /* synthetic */ androidx.media.d.b f;
            final /* synthetic */ j g;

            a(j r1, Object r2, androidx.media.d.b r3) {
                this.g = r1;
                this.f = r3;
                super(r2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.l
            /* bridge */ /* synthetic */ void d(List<MediaBrowserCompat.MediaItem> r1) {
                h(r1);
            }

            void h(List<MediaBrowserCompat.MediaItem> r5) {
                if (r5 == null) goto L7;
                ArrayList r0 = new ArrayList();
                Iterator<MediaBrowserCompat.MediaItem> r6 = r5.iterator();
            L5:
                if (r6.hasNext() == false) goto L8;
                MediaBrowserCompat.MediaItem r1 = r6.next();
                Parcel r2 = Parcel.obtain();
                r1.writeToParcel(r2, 0);
                r0.add(r2);
            L8:
                this.f.b(r0, a());
                return;
            L7:
                r0 = null;
                goto L8
            }
        }

        j(MediaBrowserServiceCompat r1) {
            this.f = r1;
            super(r1);
        }

        @Override // androidx.media.d.c
        public void a(String r2, androidx.media.d.b r3, Bundle r4) {
            a r0 = new a(this, r2, r3);
            this.f.g(r2, r0, r4);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.i, androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            Object r0 = androidx.media.d.a(this.f, this);
            this.b = r0;
            androidx.media.b.c(r0);
        }
    }

    @RequiresApi
    class k extends j {
        final /* synthetic */ MediaBrowserServiceCompat g;

        k(MediaBrowserServiceCompat r1) {
            this.g = r1;
            super(r1);
        }
    }

    public static class l<T> {
        private final Object a;
        private boolean b;
        private boolean c;
        private boolean d;
        private int e;

        l(Object r1) {
            this.a = r1;
        }

        int a() {
            return this.e;
        }

        boolean b() {
            if (this.b == false) goto L5;
        L10:
            return true;
        L5:
            if (this.c == true) goto L10;
            if (this.d == true) goto L10;
            return false;
        }

        void c(Bundle r3) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.a);
        }

        void d(T r1) {
            throw null;
        }

        public void e(Bundle r3) {
            if (this.c == true) goto L9;
            if (this.d == true) goto L9;
            this.d = true;
            c(r3);
            return;
        L9:
            throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.a);
        }

        public void f(T r3) {
            if (this.c == true) goto L9;
            if (this.d == true) goto L9;
            this.c = true;
            d(r3);
            return;
        L9:
            throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.a);
        }

        void g(int r1) {
            this.e = r1;
        }
    }

    private class m {
        final /* synthetic */ MediaBrowserServiceCompat a;

        class a implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ String b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ Bundle f;
            final /* synthetic */ m g;

            a(m r1, n r2, String r3, int r4, int r5, Bundle r6) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.g.a.b.remove(this.a.asBinder());
                f r0 = new f(this.g.a, this.b, this.c, this.d, this.f, this.a);
                MediaBrowserServiceCompat r1 = this.g.a;
                r1.c = r0;
                r1.e(this.b, this.d, this.f);
                this.g.a.c = null;
                Log.i("MBServiceCompat", "No root for client " + this.b + " from service " + getClass().getName());
                this.a.b();     // Catch: RemoteException -> L5
                return;
            L5:
                Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + this.b);
            }
        }

        class b implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ m b;

            b(m r1, n r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder r0 = this.a.asBinder();
                f r1 = this.b.a.b.remove(r0);
                if (r1 == null) goto L6;
                r1.f.asBinder().unlinkToDeath(r1, 0);
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ String b;
            final /* synthetic */ IBinder c;
            final /* synthetic */ Bundle d;
            final /* synthetic */ m f;

            c(m r1, n r2, String r3, IBinder r4, Bundle r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.f.a.b.get(this.a.asBinder());
                if (r0 != null) goto L6;
                Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + this.b);
                return;
            L6:
                this.f.a.a(this.b, r0, this.c, this.d);
            }
        }

        class d implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ String b;
            final /* synthetic */ IBinder c;
            final /* synthetic */ m d;

            d(m r1, n r2, String r3, IBinder r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.d.a.b.get(this.a.asBinder());
                if (r0 != null) goto L7;
                Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + this.b);
                return;
            L7:
                if (this.d.a.p(this.b, r0, this.c) == true) goto L10;
                Log.w("MBServiceCompat", "removeSubscription called for " + this.b + " which is not subscribed");
                return;
            }
        }

        class e implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ String b;
            final /* synthetic */ ResultReceiver c;
            final /* synthetic */ m d;

            e(m r1, n r2, String r3, ResultReceiver r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.d.a.b.get(this.a.asBinder());
                if (r0 != null) goto L6;
                Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + this.b);
                return;
            L6:
                this.d.a.n(this.b, r0, this.c);
            }
        }

        class f implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ String b;
            final /* synthetic */ int c;
            final /* synthetic */ int d;
            final /* synthetic */ Bundle f;
            final /* synthetic */ m g;

            f(m r1, n r2, String r3, int r4, int r5, Bundle r6) {
                this.g = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder r0 = this.a.asBinder();
                this.g.a.b.remove(r0);
                f r1 = new f(this.g.a, this.b, this.c, this.d, this.f, this.a);
                this.g.a.b.put(r0, r1);
                r0.linkToDeath(r1, 0);     // Catch: RemoteException -> L5
                return;
            L5:
                Log.w("MBServiceCompat", "IBinder is already dead.");
            }
        }

        class g implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ m b;

            g(m r1, n r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder r0 = this.a.asBinder();
                f r1 = this.b.a.b.remove(r0);
                if (r1 == null) goto L6;
                r0.unlinkToDeath(r1, 0);
                return;
            }
        }

        class h implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ String b;
            final /* synthetic */ Bundle c;
            final /* synthetic */ ResultReceiver d;
            final /* synthetic */ m f;

            h(m r1, n r2, String r3, Bundle r4, ResultReceiver r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.f.a.b.get(this.a.asBinder());
                if (r0 != null) goto L6;
                Log.w("MBServiceCompat", "search for callback that isn't registered query=" + this.b);
                return;
            L6:
                this.f.a.o(this.b, this.c, r0, this.d);
            }
        }

        class i implements Runnable {
            final /* synthetic */ n a;
            final /* synthetic */ String b;
            final /* synthetic */ Bundle c;
            final /* synthetic */ ResultReceiver d;
            final /* synthetic */ m f;

            i(m r1, n r2, String r3, Bundle r4, ResultReceiver r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.f.a.b.get(this.a.asBinder());
                if (r0 != null) goto L6;
                Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + this.b + ", extras=" + this.c);
                return;
            L6:
                this.f.a.l(this.b, this.c, r0, this.d);
            }
        }

        m(MediaBrowserServiceCompat r1) {
            this.a = r1;
        }

        public void a(String r9, IBinder r10, Bundle r11, n r12) {
            this.a.d.a(new c(this, r12, r9, r10, r11));
        }

        public void b(String r10, int r11, int r12, Bundle r13, n r14) {
            if (this.a.c(r10, r12) == false) goto L7;
            this.a.d.a(new a(this, r14, r10, r11, r12, r13));
            return;
        L7:
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + r12 + " package=" + r10);
        }

        public void c(n r3) {
            this.a.d.a(new b(this, r3));
        }

        public void d(String r3, ResultReceiver r4, n r5) {
            if (TextUtils.isEmpty(r3) == true) goto L8;
            if (r4 == null) goto L9;
            this.a.d.a(new e(this, r5, r3, r4));
            return;
        L9:
            return;
        }

        public void e(n r10, String r11, int r12, int r13, Bundle r14) {
            this.a.d.a(new f(this, r10, r11, r12, r13, r14));
        }

        public void f(String r3, IBinder r4, n r5) {
            this.a.d.a(new d(this, r5, r3, r4));
        }

        public void g(String r9, Bundle r10, ResultReceiver r11, n r12) {
            if (TextUtils.isEmpty(r9) == true) goto L8;
            if (r11 == null) goto L9;
            this.a.d.a(new h(this, r12, r9, r10, r11));
            return;
        L9:
            return;
        }

        public void h(String r9, Bundle r10, ResultReceiver r11, n r12) {
            if (TextUtils.isEmpty(r9) == true) goto L8;
            if (r11 == null) goto L9;
            this.a.d.a(new i(this, r12, r9, r10, r11));
            return;
        L9:
            return;
        }

        public void i(n r3) {
            this.a.d.a(new g(this, r3));
        }
    }

    private interface n {
        void a(String r1, List<MediaBrowserCompat.MediaItem> r2, Bundle r3, Bundle r4) throws RemoteException;

        IBinder asBinder();

        void b() throws RemoteException;
    }

    private static class o implements n {
        final Messenger a;

        o(Messenger r1) {
            this.a = r1;
        }

        private void c(int r2, Bundle r3) throws RemoteException {
            Message r0 = Message.obtain();
            r0.what = r2;
            r0.arg1 = 2;
            r0.setData(r3);
            this.a.send(r0);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.n
        public void a(String r3, List<MediaBrowserCompat.MediaItem> r4, Bundle r5, Bundle r6) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_media_item_id", r3);
            r0.putBundle("data_options", r5);
            r0.putBundle("data_notify_children_changed_options", r6);
            if (r4 != null) goto L5;
        L9:
            c(3, r0);
            return;
        L5:
            if ((r4 instanceof ArrayList) == false) goto L7;
            ArrayList<? extends Parcelable> r7 = (ArrayList) r4;
        L8:
            r0.putParcelableArrayList("data_media_item_list", r7);
            goto L9
        L7:
            r7 = new ArrayList(r4);
            goto L8
        }

        @Override // androidx.media.MediaBrowserServiceCompat.n
        public IBinder asBinder() {
            return this.a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.n
        public void b() throws RemoteException {
            c(2, null);
        }
    }

    private final class p extends Handler {
        private final m a;
        final /* synthetic */ MediaBrowserServiceCompat b;

        p(MediaBrowserServiceCompat r2) {
            this.b = r2;
            this.a = new m(r2);
        }

        public void a(Runnable r3) {
            if (Thread.currentThread() != getLooper().getThread()) goto L5;
            r3.run();
            return;
        L5:
            post(r3);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r10) {
            Bundle r0 = r10.getData();
            switch(r10.what) {
                case 1: goto L13;
                case 2: goto L12;
                case 3: goto L11;
                case 4: goto L10;
                case 5: goto L9;
                case 6: goto L8;
                case 7: goto L7;
                case 8: goto L6;
                case 9: goto L5;
                default: goto L4;
            };
        L4:
            Log.w("MBServiceCompat", "Unhandled message: " + r10 + "\n  Service version: 2\n  Client version: " + r10.arg1);
            return;
        L5:
            Bundle r1 = r0.getBundle("data_custom_action_extras");
            MediaSessionCompat.a(r1);
            this.a.h(r0.getString("data_custom_action"), r1, (ResultReceiver) r0.getParcelable("data_result_receiver"), new o(r10.replyTo));
            return;
        L6:
            Bundle r2 = r0.getBundle("data_search_extras");
            MediaSessionCompat.a(r2);
            this.a.g(r0.getString("data_search_query"), r2, (ResultReceiver) r0.getParcelable("data_result_receiver"), new o(r10.replyTo));
            return;
        L7:
            this.a.i(new o(r10.replyTo));
            return;
        L8:
            Bundle r7 = r0.getBundle("data_root_hints");
            MediaSessionCompat.a(r7);
            this.a.e(new o(r10.replyTo), r0.getString("data_package_name"), r0.getInt("data_calling_pid"), r0.getInt("data_calling_uid"), r7);
            return;
        L9:
            this.a.d(r0.getString("data_media_item_id"), (ResultReceiver) r0.getParcelable("data_result_receiver"), new o(r10.replyTo));
            return;
        L10:
            this.a.f(r0.getString("data_media_item_id"), androidx.core.app.m.a(r0, "data_callback_token"), new o(r10.replyTo));
            return;
        L11:
            Bundle r3 = r0.getBundle("data_options");
            MediaSessionCompat.a(r3);
            this.a.a(r0.getString("data_media_item_id"), androidx.core.app.m.a(r0, "data_callback_token"), r3, new o(r10.replyTo));
            return;
        L12:
            this.a.c(new o(r10.replyTo));
            return;
        L13:
            Bundle r6 = r0.getBundle("data_root_hints");
            MediaSessionCompat.a(r6);
            this.a.b(r0.getString("data_package_name"), r0.getInt("data_calling_pid"), r0.getInt("data_calling_uid"), r6, new o(r10.replyTo));
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message r4, long r5) {
            Bundle r0 = r4.getData();
            r0.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            r0.putInt("data_calling_uid", Binder.getCallingUid());
            r0.putInt("data_calling_pid", Binder.getCallingPid());
            return super.sendMessageAtTime(r4, r5);
        }
    }

    static {
        g = Log.isLoggable("MBServiceCompat", 3);
    }

    public MediaBrowserServiceCompat() {
        this.b = new androidx.collection.a();
        this.d = new p(this);
    }

    void a(String r5, f r6, IBinder r7, Bundle r8) {
        List<androidx.core.util.d<IBinder, Bundle>> r0 = r6.g.get(r5);
        if (r0 != null) goto L5;
        r0 = new ArrayList();
    L5:
        Iterator<androidx.core.util.d<IBinder, Bundle>> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L13;
        androidx.core.util.d<IBinder, Bundle> r2 = r1.next();
        if (r7 != r2.a) goto L7;
        if (androidx.media.a.a(r8, r2.b) == false) goto L7;
        return;
    L13:
        r0.add(new androidx.core.util.d(r7, r8));
        r6.g.put(r5, r0);
        m(r5, r6, r8, null);
        this.c = r6;
        j(r5, r8);
        this.c = null;
    }

    List<MediaBrowserCompat.MediaItem> b(List<MediaBrowserCompat.MediaItem> r4, Bundle r5) {
        if (r4 != null) goto L5;
        return null;
    L5:
        int r0 = r5.getInt("android.media.browse.extra.PAGE", -1);
        int r6 = r5.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (r0 != (-1)) goto L9;
        if (r6 != (-1)) goto L9;
        return r4;
    L9:
        int r1 = r6 * r0;
        int r2 = r1 + r6;
        if (r0 < 0) goto L22;
        if (r6 < 1) goto L22;
        if (r1 >= r4.size()) goto L22;
        if (r2 <= r4.size()) goto L20;
        r2 = r4.size();
    L20:
        return r4.subList(r1, r2);
    L22:
        return Collections.emptyList();
    }

    boolean c(String r5, int r6) {
        if (r5 != null) goto L5;
        return false;
    L5:
        String[] r7 = getPackageManager().getPackagesForUid(r6);
        int r1 = r7.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        if (r7[r2].equals(r5) == true) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public void d(@NonNull String r1, Bundle r2, @NonNull l<Bundle> r3) {
        r3.e(null);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor r1, PrintWriter r2, String[] r3) {
    }

    @Nullable
    public abstract e e(@NonNull String r1, int r2, @Nullable Bundle r3);

    public abstract void f(@NonNull String r1, @NonNull l<List<MediaBrowserCompat.MediaItem>> r2);

    public void g(@NonNull String r1, @NonNull l<List<MediaBrowserCompat.MediaItem>> r2, @NonNull Bundle r3) {
        r2.g(1);
        f(r1, r2);
    }

    public void h(String r1, @NonNull l<MediaBrowserCompat.MediaItem> r2) {
        r2.g(2);
        r2.f(null);
    }

    public void i(@NonNull String r1, Bundle r2, @NonNull l<List<MediaBrowserCompat.MediaItem>> r3) {
        r3.g(4);
        r3.f(null);
    }

    @RestrictTo
    public void j(String r1, Bundle r2) {
    }

    @RestrictTo
    public void k(String r1) {
    }

    void l(String r2, Bundle r3, f r4, ResultReceiver r5) {
        d r0 = new d(this, r2, r5);
        this.c = r4;
        d(r2, r3, r0);
        this.c = null;
        if (r0.b() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + r2 + " extras=" + r3);
    }

    void m(String r9, f r10, Bundle r11, Bundle r12) {
        a r7 = new a(this, r9, r10, r9, r11, r12);
        this.c = r10;
        if (r11 != null) goto L5;
        f(r9, r7);
    L6:
        this.c = null;
        if (r7.b() == false) goto L10;
        return;
    L10:
        throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + r10.a + " id=" + r9);
    L5:
        g(r9, r7, r11);
        goto L6
    }

    void n(String r2, f r3, ResultReceiver r4) {
        b r0 = new b(this, r2, r4);
        this.c = r3;
        h(r2, r0);
        this.c = null;
        if (r0.b() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + r2);
    }

    void o(String r2, Bundle r3, f r4, ResultReceiver r5) {
        c r0 = new c(this, r2, r5);
        this.c = r4;
        i(r2, r3, r0);
        this.c = null;
        if (r0.b() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + r2);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent r2) {
        return this.a.onBind(r2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 28) goto L7;
        g r1 = new k(this);
    L5:
        this.a = r1;
        this.a.onCreate();
        return;
    L7:
        if (r0 < 26) goto L10;
        r1 = new j(this);
        goto L5
    L10:
        if (r0 < 23) goto L12;
        r1 = new i(this);
        goto L5
    L12:
        r1 = new h(this);
        goto L5
    }

    boolean p(String r7, f r8, IBinder r9) {
        boolean r0 = true;
        boolean r1 = false;
        if (r9 == null) goto L5;
        List<androidx.core.util.d<IBinder, Bundle>> r3 = r8.g.get(r7);     // Catch: Throwable -> L23
        if (r3 == null) goto L21;
        Iterator<androidx.core.util.d<IBinder, Bundle>> r4 = r3.iterator();     // Catch: Throwable -> L23
    L14:
        if (r4.hasNext() == false) goto L19;
        if (r9 != r4.next().a) goto L14;
        r4.remove();     // Catch: Throwable -> L23
        r1 = true;
        goto L14
    L19:
        if (r3.size() != 0) goto L21;
        r8.g.remove(r7);     // Catch: Throwable -> L23
    L21:
        this.c = r8;
        k(r7);
        this.c = null;
        return r1;
    L5:
        if (r8.g.remove(r7) != null) goto L8;
        r0 = false;
    L8:
        this.c = r8;
        k(r7);
        this.c = null;
        return r0;
    L23:
        th = move-exception;
        this.c = r8;
        k(r7);
        this.c = null;
        throw th;
    }
}
