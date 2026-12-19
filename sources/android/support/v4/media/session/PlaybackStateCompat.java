package android.support.v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {

    @Deprecated
    public static final long ACTION_SET_SHUFFLE_MODE_ENABLED = 524288;
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = null;
    final long mActions;
    final long mActiveItemId;
    final long mBufferedPosition;
    List<CustomAction> mCustomActions;
    final int mErrorCode;
    final CharSequence mErrorMessage;
    final Bundle mExtras;
    final long mPosition;
    final float mSpeed;
    final int mState;
    private Object mStateObj;
    final long mUpdateTime;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Actions {
    }

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = null;
        private final String mAction;
        private Object mCustomActionObj;
        private final Bundle mExtras;
        private final int mIcon;
        private final CharSequence mName;

        static class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            public CustomAction a(Parcel r2) {
                return new CustomAction(r2);
            }

            public CustomAction[] b(int r1) {
                return new CustomAction[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ CustomAction createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ CustomAction[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        CustomAction(Parcel r2) {
            this.mAction = r2.readString();
            this.mName = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r2);
            this.mIcon = r2.readInt();
            this.mExtras = r2.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        CustomAction(String r1, CharSequence r2, int r3, Bundle r4) {
            this.mAction = r1;
            this.mName = r2;
            this.mIcon = r3;
            this.mExtras = r4;
        }

        public static CustomAction fromCustomAction(Object r5) {
            if (r5 == null) goto L5;
            CustomAction r0 = new CustomAction(e.a.a(r5), e.a.d(r5), e.a.c(r5), e.a.b(r5));
            r0.mCustomActionObj = r5;
            return r0;
        L5:
            return null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getAction() {
            return this.mAction;
        }

        public Object getCustomAction() {
            Object r0 = this.mCustomActionObj;
            if (r0 != null) goto L6;
            Object r1 = e.a.e(this.mAction, this.mName, this.mIcon, this.mExtras);
            this.mCustomActionObj = r1;
            return r1;
        L6:
            return r0;
        }

        public Bundle getExtras() {
            return this.mExtras;
        }

        public int getIcon() {
            return this.mIcon;
        }

        public CharSequence getName() {
            return this.mName;
        }

        public String toString() {
            return "Action:mName='" + this.mName + ", mIcon=" + this.mIcon + ", mExtras=" + this.mExtras;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel r2, int r3) {
            r2.writeString(this.mAction);
            TextUtils.writeToParcel(this.mName, r2, r3);
            r2.writeInt(this.mIcon);
            r2.writeBundle(this.mExtras);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ErrorCode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface MediaKeyAction {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface RepeatMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShuffleMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface State {
    }

    static class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        public PlaybackStateCompat a(Parcel r2) {
            return new PlaybackStateCompat(r2);
        }

        public PlaybackStateCompat[] b(int r1) {
            return new PlaybackStateCompat[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ PlaybackStateCompat createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ PlaybackStateCompat[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    PlaybackStateCompat(int r4, long r5, long r7, float r9, long r10, int r12, CharSequence r13, long r14, List<CustomAction> r16, long r17, Bundle r19) {
        this.mState = r4;
        this.mPosition = r5;
        this.mBufferedPosition = r7;
        this.mSpeed = r9;
        this.mActions = r10;
        this.mErrorCode = r12;
        this.mErrorMessage = r13;
        this.mUpdateTime = r14;
        this.mCustomActions = new ArrayList(r16);
        this.mActiveItemId = r17;
        this.mExtras = r19;
    }

    PlaybackStateCompat(Parcel r3) {
        this.mState = r3.readInt();
        this.mPosition = r3.readLong();
        this.mSpeed = r3.readFloat();
        this.mUpdateTime = r3.readLong();
        this.mBufferedPosition = r3.readLong();
        this.mActions = r3.readLong();
        this.mErrorMessage = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r3);
        this.mCustomActions = r3.createTypedArrayList(CustomAction.CREATOR);
        this.mActiveItemId = r3.readLong();
        this.mExtras = r3.readBundle(MediaSessionCompat.class.getClassLoader());
        this.mErrorCode = r3.readInt();
    }

    public static PlaybackStateCompat fromPlaybackState(Object r22) {
        Bundle r1 = null;
        if (r22 == null) goto L18;
        List<Object> r2 = e.d(r22);
        if (r2 == null) goto L11;
        ArrayList r3 = new ArrayList(r2.size());
        Iterator<Object> r4 = r2.iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        r3.add(CustomAction.fromCustomAction(r4.next()));
        goto L8
    L10:
        ArrayList r18 = r3;
    L13:
        if (Build.VERSION.SDK_INT < 22) goto L15;
        r1 = h.a(r22);
    L15:
        PlaybackStateCompat r5 = new PlaybackStateCompat(e.i(r22), e.h(r22), e.c(r22), e.g(r22), e.a(r22), 0, e.e(r22), e.f(r22), r18, e.b(r22), r1);
        r5.mStateObj = r22;
        return r5;
    L11:
        r18 = null;
        goto L13
    L18:
        return null;
    }

    public static int toKeyCode(long r3) {
        if (r3 != 4) goto L7;
        return 126;
    L7:
        if (r3 != 2) goto L11;
        return 127;
    L11:
        if (r3 != 32) goto L15;
        return 87;
    L15:
        if (r3 != 16) goto L19;
        return 88;
    L19:
        if (r3 != 1) goto L23;
        return 86;
    L23:
        if (r3 != 64) goto L27;
        return 90;
    L27:
        if (r3 != 8) goto L31;
        return 89;
    L31:
        if (r3 != 512) goto L34;
        return 85;
    L34:
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getActions() {
        return this.mActions;
    }

    public long getActiveQueueItemId() {
        return this.mActiveItemId;
    }

    public long getBufferedPosition() {
        return this.mBufferedPosition;
    }

    @RestrictTo
    public long getCurrentPosition(Long r8) {
        long r0 = this.mPosition;
        float r2 = this.mSpeed;
        if (r8 == null) goto L5;
        long r3 = r8.longValue();
    L7:
        return Math.max(0, r0 + ((long) (r2 * r3)));
    L5:
        r3 = SystemClock.elapsedRealtime() - this.mUpdateTime;
        goto L7
    }

    public List<CustomAction> getCustomActions() {
        return this.mCustomActions;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public CharSequence getErrorMessage() {
        return this.mErrorMessage;
    }

    @Nullable
    public Bundle getExtras() {
        return this.mExtras;
    }

    public long getLastPositionUpdateTime() {
        return this.mUpdateTime;
    }

    public float getPlaybackSpeed() {
        return this.mSpeed;
    }

    public Object getPlaybackState() {
        if (this.mStateObj != null) goto L16;
        ArrayList r1 = null;
        if (this.mCustomActions == null) goto L10;
        r1 = new ArrayList(this.mCustomActions.size());
        Iterator<CustomAction> r2 = this.mCustomActions.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r1.add(r2.next().getCustomAction());
    L10:
        ArrayList r15 = r1;
        int r3 = Build.VERSION.SDK_INT;
        int r4 = this.mState;
        long r5 = this.mPosition;
        long r7 = this.mBufferedPosition;
        float r9 = this.mSpeed;
        long r10 = this.mActions;
        CharSequence r12 = this.mErrorMessage;
        long r13 = this.mUpdateTime;
        if (r3 < 22) goto L13;
        Object r6 = h.b(r4, r5, r7, r9, r10, r12, r13, r15, this.mActiveItemId, this.mExtras);
    L14:
        this.mStateObj = r6;
        goto L16
    L13:
        r6 = e.j(r4, r5, r7, r9, r10, r12, r13, r15, this.mActiveItemId);
    L16:
        return this.mStateObj;
    }

    public long getPosition() {
        return this.mPosition;
    }

    public int getState() {
        return this.mState;
    }

    public String toString() {
        return "PlaybackState {state=" + this.mState + ", position=" + this.mPosition + ", buffered position=" + this.mBufferedPosition + ", speed=" + this.mSpeed + ", updated=" + this.mUpdateTime + ", actions=" + this.mActions + ", error code=" + this.mErrorCode + ", error message=" + this.mErrorMessage + ", custom actions=" + this.mCustomActions + ", active item id=" + this.mActiveItemId + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.mState);
        r3.writeLong(this.mPosition);
        r3.writeFloat(this.mSpeed);
        r3.writeLong(this.mUpdateTime);
        r3.writeLong(this.mBufferedPosition);
        r3.writeLong(this.mActions);
        TextUtils.writeToParcel(this.mErrorMessage, r3, r4);
        r3.writeTypedList(this.mCustomActions);
        r3.writeLong(this.mActiveItemId);
        r3.writeBundle(this.mExtras);
        r3.writeInt(this.mErrorCode);
    }
}
