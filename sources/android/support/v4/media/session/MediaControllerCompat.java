package android.support.v4.media.session;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {
    private final b a;
    private final MediaSessionCompat.Token b;
    private final HashSet<a> c;

    @RequiresApi
    static class MediaControllerImplApi21 implements b {
        protected final Object a;
        final Object b;

        @GuardedBy
        private final List<a> c;
        private HashMap<a, a> d;
        final MediaSessionCompat.Token e;

        private static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            private WeakReference<MediaControllerImplApi21> mMediaControllerImpl;

            ExtraBinderRequestResultReceiver(MediaControllerImplApi21 r2) {
                super(null);
                this.mMediaControllerImpl = new WeakReference(r2);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int r4, Bundle r5) {
                MediaControllerImplApi21 r6 = this.mMediaControllerImpl.get();
                if (r6 == null) goto L14;
                if (r5 == null) goto L17;
                Object r0 = r6.b;
                monitor-enter(r0);
                r6.e.setExtraBinder(android.support.v4.media.session.b.a.Z(m.a(r5, "android.support.v4.media.session.EXTRA_BINDER")));     // Catch: Throwable -> L11
                r6.e.setSessionToken2Bundle(r5.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE"));     // Catch: Throwable -> L11
                r6.b();     // Catch: Throwable -> L11
                monitor-exit(r0);     // Catch: Throwable -> L11
                return;
            L11:
                th = move-exception;
                throw th;
            L17:
                return;
            }
        }

        private static class a extends a.b {
            a(a r1) {
                super(r1);
            }

            @Override // android.support.v4.media.session.a
            public void B(MediaMetadataCompat r1) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void H(ParcelableVolumeInfo r1) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void a(List<MediaSessionCompat.QueueItem> r1) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void c() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void d(Bundle r1) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public void e(CharSequence r1) throws RemoteException {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context r2, MediaSessionCompat.Token r3) throws RemoteException {
            this.b = new Object();
            this.c = new ArrayList();
            this.d = new HashMap();
            this.e = r3;
            Object r4 = android.support.v4.media.session.c.c(r2, r3.getToken());
            this.a = r4;
            if (r4 == null) goto L9;
            if (r3.getExtraBinder() != null) goto L10;
            c();
            return;
        L10:
            return;
        L9:
            throw new RemoteException();
        }

        private void c() {
            d("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.b
        public boolean a(KeyEvent r2) {
            return android.support.v4.media.session.c.b(this.a, r2);
        }

        @GuardedBy
        void b() {
            if (this.e.getExtraBinder() != null) goto L5;
            return;
        L5:
            Iterator<a> r0 = this.c.iterator();
        L7:
            if (r0.hasNext() == false) goto L13;
            a r1 = r0.next();
            a r2 = new a(r1);
            this.d.put(r1, r2);
            r1.b = r2;
            this.e.getExtraBinder().o(r2);     // Catch: RemoteException -> L11
            r1.i(13, null, null);
        L11:
            e = move-exception;
            Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
        L13:
            this.c.clear();
        }

        public void d(String r2, Bundle r3, ResultReceiver r4) {
            android.support.v4.media.session.c.d(this.a, r2, r3, r4);
        }
    }

    public static abstract class a implements IBinder.DeathRecipient {
        final Object a;
        android.support.v4.media.session.a b;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a, reason: collision with other inner class name */
        private static class C0013a implements android.support.v4.media.session.c.a {
            private final WeakReference<a> a;

            C0013a(a r2) {
                this.a = new WeakReference(r2);
            }

            @Override // android.support.v4.media.session.c.a
            public void a(List<?> r2) {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.e(MediaSessionCompat.QueueItem.fromQueueItemList(r2));
                return;
            }

            @Override // android.support.v4.media.session.c.a
            public void b(Object r2) {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.c(MediaMetadataCompat.fromMediaMetadata(r2));
                return;
            }

            @Override // android.support.v4.media.session.c.a
            public void c() {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.g();
                return;
            }

            @Override // android.support.v4.media.session.c.a
            public void d(Bundle r2) {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.b(r2);
                return;
            }

            @Override // android.support.v4.media.session.c.a
            public void e(CharSequence r2) {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.f(r2);
                return;
            }

            @Override // android.support.v4.media.session.c.a
            public void f(String r4, Bundle r5) {
                a r0 = this.a.get();
                if (r0 != null) goto L5;
                return;
            L5:
                if (r0.b != null) goto L7;
            L9:
                r0.h(r4, r5);
                return;
            L7:
                if (Build.VERSION.SDK_INT >= 23) goto L9;
            }

            @Override // android.support.v4.media.session.c.a
            public void g(int r9, int r10, int r11, int r12, int r13) {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.a(new e(r9, r10, r11, r12, r13));
                return;
            }

            @Override // android.support.v4.media.session.c.a
            public void h(Object r3) {
                a r0 = this.a.get();
                if (r0 != null) goto L5;
                return;
            L5:
                if (r0.b != null) goto L10;
                r0.d(PlaybackStateCompat.fromPlaybackState(r3));
                return;
            }
        }

        private static class b extends android.support.v4.media.session.a.AbstractBinderC0014a {
            private final WeakReference<a> a;

            b(a r2) {
                this.a = new WeakReference(r2);
            }

            @Override // android.support.v4.media.session.a
            public void F(int r4) throws RemoteException {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.i(12, Integer.valueOf(r4), null);
                return;
            }

            @Override // android.support.v4.media.session.a
            public void L(boolean r4) throws RemoteException {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.i(11, Boolean.valueOf(r4), null);
                return;
            }

            @Override // android.support.v4.media.session.a
            public void N(boolean r1) throws RemoteException {
            }

            @Override // android.support.v4.media.session.a
            public void Q(int r4) throws RemoteException {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.i(9, Integer.valueOf(r4), null);
                return;
            }

            @Override // android.support.v4.media.session.a
            public void Y(PlaybackStateCompat r4) throws RemoteException {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.i(2, r4, null);
                return;
            }

            @Override // android.support.v4.media.session.a
            public void h() throws RemoteException {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.i(13, null, null);
                return;
            }

            @Override // android.support.v4.media.session.a
            public void onEvent(String r3, Bundle r4) throws RemoteException {
                a r0 = this.a.get();
                if (r0 == null) goto L6;
                r0.i(1, r3, r4);
                return;
            }
        }

        public a() {
            this.a = android.support.v4.media.session.c.a(new C0013a(this));
        }

        public void a(e r1) {
        }

        public void b(Bundle r1) {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            i(8, null, null);
        }

        public void c(MediaMetadataCompat r1) {
        }

        public void d(PlaybackStateCompat r1) {
        }

        public void e(List<MediaSessionCompat.QueueItem> r1) {
        }

        public void f(CharSequence r1) {
        }

        public void g() {
        }

        public void h(String r1, Bundle r2) {
        }

        void i(int r1, Object r2, Bundle r3) {
        }
    }

    interface b {
        boolean a(KeyEvent r1);
    }

    @RequiresApi
    static class c extends MediaControllerImplApi21 {
        public c(Context r1, MediaSessionCompat.Token r2) throws RemoteException {
            super(r1, r2);
        }
    }

    @RequiresApi
    static class d extends c {
        public d(Context r1, MediaSessionCompat.Token r2) throws RemoteException {
            super(r1, r2);
        }
    }

    public static final class e {
        private final int a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;

        e(int r1, int r2, int r3, int r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }
    }

    public MediaControllerCompat(Context r3, @NonNull MediaSessionCompat.Token r4) throws RemoteException {
        this.c = new HashSet();
        if (r4 == null) goto L14;
        this.b = r4;
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 24) goto L9;
        b r1 = new d(r3, r4);
    L7:
        this.a = r1;
        return;
    L9:
        if (r0 < 23) goto L11;
        r1 = new c(r3, r4);
        goto L7
    L11:
        r1 = new MediaControllerImplApi21(r3, r4);
        goto L7
    L14:
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    public boolean a(KeyEvent r2) {
        if (r2 == null) goto L6;
        return this.a.a(r2);
    L6:
        throw new IllegalArgumentException("KeyEvent may not be null");
    }
}
