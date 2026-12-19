package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.app.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MediaSessionCompat {

    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = null;
        private final MediaDescriptionCompat mDescription;
        private final long mId;
        private Object mItem;

        static class a implements Parcelable.Creator<QueueItem> {
            a() {
            }

            public QueueItem a(Parcel r2) {
                return new QueueItem(r2);
            }

            public QueueItem[] b(int r1) {
                return new QueueItem[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ QueueItem createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ QueueItem[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        QueueItem(Parcel r3) {
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(r3);
            this.mId = r3.readLong();
        }

        public QueueItem(MediaDescriptionCompat r2, long r3) {
            this(null, r2, r3);
        }

        private QueueItem(Object r4, MediaDescriptionCompat r5, long r6) {
            if (r5 == null) goto L11;
            if (r6 == (-1)) goto L9;
            this.mDescription = r5;
            this.mId = r6;
            this.mItem = r4;
            return;
        L9:
            throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
        L11:
            throw new IllegalArgumentException("Description cannot be null.");
        }

        public static QueueItem fromQueueItem(Object r4) {
            if (r4 != null) goto L4;
            return null;
        L4:
            return new QueueItem(r4, MediaDescriptionCompat.fromMediaDescription(d.a.b(r4)), d.a.c(r4));
        }

        public static List<QueueItem> fromQueueItemList(List<?> r2) {
            if (r2 == null) goto L8;
            ArrayList r0 = new ArrayList();
            Iterator<?> r3 = r2.iterator();
        L5:
            if (r3.hasNext() == false) goto L7;
            r0.add(fromQueueItem(r3.next()));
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

        public MediaDescriptionCompat getDescription() {
            return this.mDescription;
        }

        public long getQueueId() {
            return this.mId;
        }

        public Object getQueueItem() {
            Object r0 = this.mItem;
            if (r0 != null) goto L6;
            Object r1 = d.a.a(this.mDescription.getMediaDescription(), this.mId);
            this.mItem = r1;
            return r1;
        L6:
            return r0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.mDescription + ", Id=" + this.mId + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            this.mDescription.writeToParcel(r3, r4);
            r3.writeLong(this.mId);
        }
    }

    @RestrictTo
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = null;
        ResultReceiver mResultReceiver;

        static class a implements Parcelable.Creator<ResultReceiverWrapper> {
            a() {
            }

            public ResultReceiverWrapper a(Parcel r2) {
                return new ResultReceiverWrapper(r2);
            }

            public ResultReceiverWrapper[] b(int r1) {
                return new ResultReceiverWrapper[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ ResultReceiverWrapper createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ ResultReceiverWrapper[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        ResultReceiverWrapper(Parcel r2) {
            this.mResultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(r2);
        }

        public ResultReceiverWrapper(ResultReceiver r1) {
            this.mResultReceiver = r1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            this.mResultReceiver.writeToParcel(r2, r3);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface SessionFlags {
    }

    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = null;
        private b mExtraBinder;
        private final Object mInner;
        private Bundle mSessionToken2Bundle;

        static class a implements Parcelable.Creator<Token> {
            a() {
            }

            public Token a(Parcel r2) {
                return new Token(r2.readParcelable(null));
            }

            public Token[] b(int r1) {
                return new Token[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Token createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ Token[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        Token(Object r2) {
            this(r2, null, null);
        }

        Token(Object r2, b r3) {
            this(r2, r3, null);
        }

        Token(Object r1, b r2, Bundle r3) {
            this.mInner = r1;
            this.mExtraBinder = r2;
            this.mSessionToken2Bundle = r3;
        }

        @RestrictTo
        public static Token fromBundle(Bundle r4) {
            if (r4 != null) goto L5;
            return null;
        L5:
            b r1 = b.a.Z(m.a(r4, "android.support.v4.media.session.EXTRA_BINDER"));
            Bundle r2 = r4.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE");
            Token r5 = (Token) r4.getParcelable("android.support.v4.media.session.TOKEN");
            if (r5 != null) goto L9;
            return null;
        L9:
            return new Token(r5.mInner, r1, r2);
        }

        public static Token fromToken(Object r1) {
            return fromToken(r1, null);
        }

        @RestrictTo
        public static Token fromToken(Object r1, b r2) {
            if (r1 != null) goto L4;
            return null;
        L4:
            return new Token(d.a(r1), r2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Token) == true) goto L8;
            return false;
        L8:
            Object r1 = this.mInner;
            Object r5 = ((Token) r4).mInner;
            if (r1 != null) goto L14;
            if (r5 == null) goto L18;
            return false;
        L18:
            return true;
        L14:
            if (r5 != null) goto L17;
            return false;
        L17:
            return r1.equals(r5);
        }

        @RestrictTo
        public b getExtraBinder() {
            return this.mExtraBinder;
        }

        @RestrictTo
        public Bundle getSessionToken2Bundle() {
            return this.mSessionToken2Bundle;
        }

        public Object getToken() {
            return this.mInner;
        }

        public int hashCode() {
            Object r0 = this.mInner;
            if (r0 != null) goto L7;
            return 0;
        L7:
            return r0.hashCode();
        }

        @RestrictTo
        public void setExtraBinder(b r1) {
            this.mExtraBinder = r1;
        }

        @RestrictTo
        public void setSessionToken2Bundle(Bundle r1) {
            this.mSessionToken2Bundle = r1;
        }

        @RestrictTo
        public Bundle toBundle() {
            Bundle r0 = new Bundle();
            r0.putParcelable("android.support.v4.media.session.TOKEN", this);
            b r1 = this.mExtraBinder;
            if (r1 == null) goto L5;
            m.b(r0, "android.support.v4.media.session.EXTRA_BINDER", r1.asBinder());
        L5:
            Bundle r2 = this.mSessionToken2Bundle;
            if (r2 == null) goto L8;
            r0.putBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE", r2);
        L8:
            return r0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            r2.writeParcelable((Parcelable) this.mInner, r3);
        }
    }

    @RestrictTo
    public static void a(@Nullable Bundle r1) {
        if (r1 == null) goto L5;
        r1.setClassLoader(MediaSessionCompat.class.getClassLoader());
        return;
    }
}
