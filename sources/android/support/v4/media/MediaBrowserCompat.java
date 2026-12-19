package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.os.BadParcelableException;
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
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaBrowserCompat {
    static final boolean b = false;
    private final e a;

    private static class CustomActionResultReceiver extends ResultReceiver {
        private final String mAction;
        private final c mCallback;
        private final Bundle mExtras;

        CustomActionResultReceiver(String r1, Bundle r2, c r3, Handler r4) {
            super(r4);
            this.mAction = r1;
            this.mExtras = r2;
        }

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int r1, Bundle r2) {
        }
    }

    private static class ItemReceiver extends ResultReceiver {
        private final d mCallback;
        private final String mMediaId;

        ItemReceiver(String r1, d r2, Handler r3) {
            super(r3);
            this.mMediaId = r1;
        }

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int r3, Bundle r4) {
            MediaSessionCompat.a(r4);
            if (r3 != 0) goto L15;
            if (r4 != null) goto L6;
            throw null;
        L6:
            if (r4.containsKey("media_item") == false) goto L17;
            Parcelable r5 = r4.getParcelable("media_item");
            if (r5 != null) goto L10;
        L13:
            MediaItem r6 = (MediaItem) r5;
            throw null;
        L10:
            if ((r5 instanceof MediaItem) == true) goto L13;
            throw null;
        L17:
            throw null;
        L15:
            throw null;
        }
    }

    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = null;
        private final MediaDescriptionCompat mDescription;
        private final int mFlags;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface Flags {
        }

        static class a implements Parcelable.Creator<MediaItem> {
            a() {
            }

            public MediaItem a(Parcel r2) {
                return new MediaItem(r2);
            }

            public MediaItem[] b(int r1) {
                return new MediaItem[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ MediaItem createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ MediaItem[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        MediaItem(Parcel r2) {
            this.mFlags = r2.readInt();
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(r2);
        }

        public MediaItem(@NonNull MediaDescriptionCompat r2, int r3) {
            if (r2 == null) goto L11;
            if (TextUtils.isEmpty(r2.getMediaId()) == true) goto L9;
            this.mFlags = r3;
            this.mDescription = r2;
            return;
        L9:
            throw new IllegalArgumentException("description must have a non-empty media id");
        L11:
            throw new IllegalArgumentException("description cannot be null");
        }

        public static MediaItem fromMediaItem(Object r2) {
            if (r2 == null) goto L5;
            int r0 = android.support.v4.media.a.c.b(r2);
            return new MediaItem(MediaDescriptionCompat.fromMediaDescription(android.support.v4.media.a.c.a(r2)), r0);
        L5:
            return null;
        }

        public static List<MediaItem> fromMediaItemList(List<?> r2) {
            if (r2 == null) goto L8;
            ArrayList r0 = new ArrayList(r2.size());
            Iterator<?> r3 = r2.iterator();
        L5:
            if (r3.hasNext() == false) goto L7;
            r0.add(fromMediaItem(r3.next()));
            goto L5
        L7:
            return r0;
        L8:
            return null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @NonNull
        public MediaDescriptionCompat getDescription() {
            return this.mDescription;
        }

        public int getFlags() {
            return this.mFlags;
        }

        @Nullable
        public String getMediaId() {
            return this.mDescription.getMediaId();
        }

        public boolean isBrowsable() {
            if ((this.mFlags & 1) != 0) goto L7;
            return false;
        L7:
            return true;
        }

        public boolean isPlayable() {
            if ((this.mFlags & 2) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.mFlags + ", mDescription=" + this.mDescription + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            r2.writeInt(this.mFlags);
            this.mDescription.writeToParcel(r2, r3);
        }
    }

    private static class SearchResultReceiver extends ResultReceiver {
        private final j mCallback;
        private final Bundle mExtras;
        private final String mQuery;

        SearchResultReceiver(String r1, Bundle r2, j r3, Handler r4) {
            super(r4);
            this.mQuery = r1;
            this.mExtras = r2;
        }

        @Override // android.support.v4.os.ResultReceiver
        protected void onReceiveResult(int r5, Bundle r6) {
            MediaSessionCompat.a(r6);
            if (r5 != 0) goto L13;
            if (r6 != null) goto L6;
            throw null;
        L6:
            if (r6.containsKey("search_results") == false) goto L17;
            Parcelable[] r7 = r6.getParcelableArray("search_results");
            if (r7 == null) goto L12;
            ArrayList r8 = new ArrayList();
            int r1 = r7.length;
            int r2 = 0;
        L10:
            if (r2 >= r1) goto L15;
            r8.add((MediaItem) r7[r2]);
            r2 = r2 + 1;
            goto L10
        L15:
            throw null;
        L12:
            throw null;
        L17:
            throw null;
        L13:
            throw null;
        }
    }

    private static class a extends Handler {
        private final WeakReference<i> a;
        private WeakReference<Messenger> b;

        a(i r2) {
            this.a = new WeakReference(r2);
        }

        void a(Messenger r2) {
            this.b = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r12) {
            WeakReference<Messenger> r1 = this.b;
            if (r1 != null) goto L5;
            return;
        L5:
            if (r1.get() != null) goto L7;
            return;
        L7:
            if (this.a.get() == null) goto L33;
            Bundle r2 = r12.getData();
            MediaSessionCompat.a(r2);
            i r3 = this.a.get();
            Messenger r9 = this.b.get();
            int r4 = r12.what;     // Catch: BadParcelableException -> L22
            if (r4 != 1) goto L14;
            Bundle r5 = r2.getBundle("data_root_hints");     // Catch: BadParcelableException -> L22
            MediaSessionCompat.a(r5);     // Catch: BadParcelableException -> L22
            r3.f(r9, r2.getString("data_media_item_id"), (MediaSessionCompat.Token) r2.getParcelable("data_media_session_token"), r5);     // Catch: BadParcelableException -> L22
        L26:
            return;
        L14:
            if (r4 != 2) goto L16;
            r3.d(r9);     // Catch: BadParcelableException -> L22
            goto L26
        L16:
            if (r4 == 3) goto L18;
            Log.w("MediaBrowserCompat", "Unhandled message: " + r12 + "\n  Client version: 1\n  Service version: " + r12.arg1);     // Catch: BadParcelableException -> L22
            goto L26
        L18:
            Bundle r7 = r2.getBundle("data_options");     // Catch: BadParcelableException -> L22
            MediaSessionCompat.a(r7);     // Catch: BadParcelableException -> L22
            Bundle r8 = r2.getBundle("data_notify_children_changed_options");     // Catch: BadParcelableException -> L22
            MediaSessionCompat.a(r8);     // Catch: BadParcelableException -> L22
            r3.e(r9, r2.getString("data_media_item_id"), r2.getParcelableArrayList("data_media_item_list"), r7, r8);     // Catch: BadParcelableException -> L22
        L22:
            Log.e("MediaBrowserCompat", "Could not unparcel the data.");
            if (r12.what != 1) goto L32;
            r3.d(r9);
            return;
        L32:
            return;
        }
    }

    public static class b {
        final Object a;
        a b;

        interface a {
            void a();

            void b();

            void onConnected();
        }

        /* JADX INFO: renamed from: android.support.v4.media.MediaBrowserCompat$b$b, reason: collision with other inner class name */
        private class C0010b implements android.support.v4.media.a.InterfaceC0011a {
            final /* synthetic */ b a;

            C0010b(b r1) {
                this.a = r1;
            }

            @Override // android.support.v4.media.a.InterfaceC0011a
            public void a() {
                a r0 = this.a.b;
                if (r0 == null) goto L5;
                r0.a();
            L5:
                this.a.c();
            }

            @Override // android.support.v4.media.a.InterfaceC0011a
            public void b() {
                a r0 = this.a.b;
                if (r0 == null) goto L5;
                r0.b();
            L5:
                this.a.b();
            }

            @Override // android.support.v4.media.a.InterfaceC0011a
            public void onConnected() {
                a r0 = this.a.b;
                if (r0 == null) goto L5;
                r0.onConnected();
            L5:
                this.a.a();
            }
        }

        public b() {
            this.a = android.support.v4.media.a.c(new C0010b(this));
        }

        public void a() {
            throw null;
        }

        public void b() {
            throw null;
        }

        public void c() {
            throw null;
        }

        void d(a r1) {
            this.b = r1;
        }
    }

    public static abstract class c {
    }

    public static abstract class d {
    }

    interface e {
        @NonNull
        MediaSessionCompat.Token c();

        void connect();

        void disconnect();
    }

    @RequiresApi
    static class f implements e, i, b.a {
        final Context a;
        protected final Object b;
        protected final Bundle c;
        protected final a d;
        private final androidx.collection.a<String, l> e;
        protected int f;
        protected k g;
        protected Messenger h;
        private MediaSessionCompat.Token i;
        private Bundle j;

        f(Context r3, ComponentName r4, b r5, Bundle r6) {
            this.d = new a(this);
            this.e = new androidx.collection.a();
            this.a = r3;
            if (r6 == null) goto L5;
            Bundle r0 = new Bundle(r6);
        L6:
            this.c = r0;
            r0.putInt("extra_client_version", 1);
            r5.d(this);
            this.b = android.support.v4.media.a.b(r3, r4, r5.a, r0);
            return;
        L5:
            r0 = new Bundle();
            goto L6
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void a() {
            this.g = null;
            this.h = null;
            this.i = null;
            this.d.a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void b() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        @NonNull
        public MediaSessionCompat.Token c() {
            if (this.i != null) goto L6;
            this.i = MediaSessionCompat.Token.fromToken(android.support.v4.media.a.g(this.b));
        L6:
            return this.i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public void connect() {
            android.support.v4.media.a.a(this.b);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void d(Messenger r1) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.e
        public void disconnect() {
            k r0 = this.g;
            if (r0 == null) goto L9;
            Messenger r1 = this.h;
            if (r1 == null) goto L9;
            r0.c(r1);     // Catch: RemoteException -> L8
        L8:
            Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
        L9:
            android.support.v4.media.a.e(this.b);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void e(Messenger r2, String r3, List r4, Bundle r5, Bundle r6) {
            if (this.h == r2) goto L5;
            return;
        L5:
            l r7 = this.e.get(r3);
            if (r7 != null) goto L9;
            boolean r8 = MediaBrowserCompat.b;
            return;
        L9:
            m r9 = r7.a(r5);
            if (r9 != null) goto L12;
            return;
        L12:
            if (r5 != null) goto L16;
            if (r4 != null) goto L15;
            r9.c(r3);
            return;
        L15:
            this.j = r6;
            r9.a(r3, r4);
        L19:
            this.j = null;
            return;
        L16:
            if (r4 != null) goto L18;
            r9.d(r3, r5);
            return;
        L18:
            this.j = r6;
            r9.b(r3, r4, r5);
            goto L19
        }

        @Override // android.support.v4.media.MediaBrowserCompat.i
        public void f(Messenger r1, String r2, MediaSessionCompat.Token r3, Bundle r4) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b.a
        public void onConnected() {
            Bundle r0 = android.support.v4.media.a.f(this.b);
            if (r0 != null) goto L5;
            return;
        L5:
            this.f = r0.getInt("extra_service_version", 0);
            IBinder r1 = androidx.core.app.m.a(r0, "extra_messenger");
            if (r1 == null) goto L11;
            this.g = new k(r1, this.c);
            Messenger r2 = new Messenger(this.d);
            this.h = r2;
            this.d.a(r2);
            this.g.a(this.a, this.h);     // Catch: RemoteException -> L10
        L10:
            Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
        L11:
            android.support.v4.media.session.b r3 = android.support.v4.media.session.b.a.Z(androidx.core.app.m.a(r0, "extra_session_binder"));
            if (r3 == null) goto L17;
            this.i = MediaSessionCompat.Token.fromToken(android.support.v4.media.a.g(this.b), r3);
            return;
        }
    }

    @RequiresApi
    static class g extends f {
        g(Context r1, ComponentName r2, b r3, Bundle r4) {
            super(r1, r2, r3, r4);
        }
    }

    @RequiresApi
    static class h extends g {
        h(Context r1, ComponentName r2, b r3, Bundle r4) {
            super(r1, r2, r3, r4);
        }
    }

    interface i {
        void d(Messenger r1);

        void e(Messenger r1, String r2, List r3, Bundle r4, Bundle r5);

        void f(Messenger r1, String r2, MediaSessionCompat.Token r3, Bundle r4);
    }

    public static abstract class j {
    }

    private static class k {
        private Messenger a;
        private Bundle b;

        public k(IBinder r2, Bundle r3) {
            this.a = new Messenger(r2);
            this.b = r3;
        }

        private void b(int r2, Bundle r3, Messenger r4) throws RemoteException {
            Message r0 = Message.obtain();
            r0.what = r2;
            r0.arg1 = 1;
            r0.setData(r3);
            r0.replyTo = r4;
            this.a.send(r0);
        }

        void a(Context r3, Messenger r4) throws RemoteException {
            Bundle r0 = new Bundle();
            r0.putString("data_package_name", r3.getPackageName());
            r0.putBundle("data_root_hints", this.b);
            b(6, r0, r4);
        }

        void c(Messenger r3) throws RemoteException {
            b(7, null, r3);
        }
    }

    private static class l {
        private final List<m> a;
        private final List<Bundle> b;

        public l() {
            this.a = new ArrayList();
            this.b = new ArrayList();
        }

        public m a(Bundle r3) {
            int r0 = 0;
        L4:
            if (r0 >= this.b.size()) goto L10;
            if (androidx.media.a.a(this.b.get(r0), r3) == true) goto L8;
            r0 = r0 + 1;
            goto L4
        L8:
            return this.a.get(r0);
        L10:
            return null;
        }

        public List<m> b() {
            return this.a;
        }

        public List<Bundle> c() {
            return this.b;
        }
    }

    public static abstract class m {
        final Object a;
        final IBinder b;
        WeakReference<l> c;

        private class a implements android.support.v4.media.a.d {
            final /* synthetic */ m a;

            a(m r1) {
                this.a = r1;
            }

            @Override // android.support.v4.media.a.d
            public void a(@NonNull String r7, List<?> r8) {
                WeakReference<l> r0 = this.a.c;
                if (r0 != null) goto L5;
                l r1 = null;
            L6:
                if (r1 != null) goto L8;
                this.a.a(r7, MediaItem.fromMediaItemList(r8));
                return;
            L8:
                List<MediaItem> r9 = MediaItem.fromMediaItemList(r8);
                List<m> r2 = r1.b();
                List<Bundle> r3 = r1.c();
                int r4 = 0;
            L10:
                if (r4 >= r2.size()) goto L20;
                Bundle r5 = r3.get(r4);
                if (r5 != null) goto L14;
                this.a.a(r7, r9);
            L15:
                r4 = r4 + 1;
                goto L10
            L14:
                this.a.b(r7, d(r9, r5), r5);
                goto L15
            L20:
                return;
            L5:
                r1 = r0.get();
                goto L6
            }

            List<MediaItem> d(List<MediaItem> r4, Bundle r5) {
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

            @Override // android.support.v4.media.a.d
            public void onError(@NonNull String r2) {
                this.a.c(r2);
            }
        }

        private class b extends a implements android.support.v4.media.b.a {
            final /* synthetic */ m b;

            b(m r1) {
                this.b = r1;
                super(r1);
            }

            @Override // android.support.v4.media.b.a
            public void b(@NonNull String r2, @NonNull Bundle r3) {
                this.b.d(r2, r3);
            }

            @Override // android.support.v4.media.b.a
            public void c(@NonNull String r2, List<?> r3, @NonNull Bundle r4) {
                this.b.b(r2, MediaItem.fromMediaItemList(r3), r4);
            }
        }

        public m() {
            this.b = new Binder();
            if (Build.VERSION.SDK_INT < 26) goto L6;
            Object r0 = android.support.v4.media.b.a(new b(this));
        L5:
            this.a = r0;
            return;
        L6:
            r0 = android.support.v4.media.a.d(new a(this));
            goto L5
        }

        public void a(@NonNull String r1, @NonNull List<MediaItem> r2) {
        }

        public void b(@NonNull String r1, @NonNull List<MediaItem> r2, @NonNull Bundle r3) {
        }

        public void c(@NonNull String r1) {
        }

        public void d(@NonNull String r1, @NonNull Bundle r2) {
        }
    }

    static {
        b = Log.isLoggable("MediaBrowserCompat", 3);
    }

    public MediaBrowserCompat(Context r3, ComponentName r4, b r5, Bundle r6) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 26) goto L7;
        e r1 = new h(r3, r4, r5, r6);
    L5:
        this.a = r1;
        return;
    L7:
        if (r0 < 23) goto L9;
        r1 = new g(r3, r4, r5, r6);
        goto L5
    L9:
        r1 = new f(r3, r4, r5, r6);
        goto L5
    }

    public void a() {
        this.a.connect();
    }

    public void b() {
        this.a.disconnect();
    }

    @NonNull
    public MediaSessionCompat.Token c() {
        return this.a.c();
    }
}
