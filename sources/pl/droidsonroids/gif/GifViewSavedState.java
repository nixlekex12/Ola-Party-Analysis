package pl.droidsonroids.gif;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
class GifViewSavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<GifViewSavedState> CREATOR = null;
    final long[][] mStates;

    class a implements Parcelable.Creator<GifViewSavedState> {
        a() {
        }

        public GifViewSavedState a(Parcel r3) {
            return new GifViewSavedState(r3, null);
        }

        public GifViewSavedState[] b(int r1) {
            return new GifViewSavedState[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GifViewSavedState createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GifViewSavedState[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    private GifViewSavedState(Parcel r4) {
        super(r4);
        this.mStates = new long[r4.readInt()][];
        int r0 = 0;
    L3:
        long[][] r1 = this.mStates;
        if (r0 >= r1.length) goto L6;
        r1[r0] = r4.createLongArray();
        r0 = r0 + 1;
        goto L3
    }

    /* synthetic */ GifViewSavedState(Parcel r1, a r2) {
        this(r1);
    }

    GifViewSavedState(Parcelable r2, long[] r3) {
        super(r2);
        this.mStates = new long[][]{r3};
    }

    GifViewSavedState(Parcelable r3, Drawable... r4) {
        super(r3);
        this.mStates = new long[r4.length][];
        int r5 = 0;
    L4:
        if (r5 >= r4.length) goto L10;
        Drawable r0 = r4[r5];
        if ((r0 instanceof c) == false) goto L8;
        this.mStates[r5] = ((c) r0).h.m();
    L9:
        r5 = r5 + 1;
        goto L4
    L8:
        this.mStates[r5] = null;
        goto L9
    }

    void restoreState(Drawable r3, int r4) {
        long[] r5 = this.mStates[r4];
        if (r5 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof c) == false) goto L9;
        c r6 = (c) r3;
        r6.o(r6.h.x(r5, r6.g));
        return;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r4, int r5) {
        super.writeToParcel(r4, r5);
        r4.writeInt(this.mStates.length);
        long[][] r6 = this.mStates;
        int r0 = r6.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r4.writeLongArray(r6[r1]);
        r1 = r1 + 1;
        goto L3
    }
}
