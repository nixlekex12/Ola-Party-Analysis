package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class IntentSenderRequest implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<IntentSenderRequest> CREATOR = null;

    @Nullable
    private final Intent mFillInIntent;
    private final int mFlagsMask;
    private final int mFlagsValues;

    @NonNull
    private final IntentSender mIntentSender;

    class a implements Parcelable.Creator<IntentSenderRequest> {
        a() {
        }

        public IntentSenderRequest a(Parcel r2) {
            return new IntentSenderRequest(r2);
        }

        public IntentSenderRequest[] b(int r1) {
            return new IntentSenderRequest[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ IntentSenderRequest createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ IntentSenderRequest[] newArray(int r1) {
            return b(r1);
        }
    }

    public static final class b {
        private IntentSender a;
        private Intent b;
        private int c;
        private int d;

        public b(@NonNull IntentSender r1) {
            this.a = r1;
        }

        @NonNull
        public IntentSenderRequest a() {
            return new IntentSenderRequest(this.a, this.b, this.c, this.d);
        }

        @NonNull
        public b b(@Nullable Intent r1) {
            this.b = r1;
            return this;
        }

        @NonNull
        public b c(int r1, int r2) {
            this.d = r1;
            this.c = r2;
            return this;
        }
    }

    static {
        CREATOR = new a();
    }

    IntentSenderRequest(@NonNull IntentSender r1, @Nullable Intent r2, int r3, int r4) {
        this.mIntentSender = r1;
        this.mFillInIntent = r2;
        this.mFlagsMask = r3;
        this.mFlagsValues = r4;
    }

    IntentSenderRequest(@NonNull Parcel r2) {
        this.mIntentSender = (IntentSender) r2.readParcelable(IntentSender.class.getClassLoader());
        this.mFillInIntent = (Intent) r2.readParcelable(Intent.class.getClassLoader());
        this.mFlagsMask = r2.readInt();
        this.mFlagsValues = r2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public Intent getFillInIntent() {
        return this.mFillInIntent;
    }

    public int getFlagsMask() {
        return this.mFlagsMask;
    }

    public int getFlagsValues() {
        return this.mFlagsValues;
    }

    @NonNull
    public IntentSender getIntentSender() {
        return this.mIntentSender;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r2, int r3) {
        r2.writeParcelable(this.mIntentSender, r3);
        r2.writeParcelable(this.mFillInIntent, r3);
        r2.writeInt(this.mFlagsMask);
        r2.writeInt(this.mFlagsValues);
    }
}
