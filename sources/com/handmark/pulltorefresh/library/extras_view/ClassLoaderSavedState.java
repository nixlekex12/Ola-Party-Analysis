package com.handmark.pulltorefresh.library.extras_view;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ClassLoaderSavedState implements Parcelable {
    public static final Parcelable.Creator<ClassLoaderSavedState> CREATOR = null;
    public static final ClassLoaderSavedState EMPTY_STATE = null;
    private ClassLoader mClassLoader;
    private Parcelable mSuperState;

    class a implements Parcelable.Creator<ClassLoaderSavedState> {
        a() {
        }

        public ClassLoaderSavedState a(Parcel r2) {
            if (r2.readParcelable(null) != null) goto L7;
            return ClassLoaderSavedState.EMPTY_STATE;
        L7:
            throw new IllegalStateException("superState must be null");
        }

        public ClassLoaderSavedState[] b(int r1) {
            return new ClassLoaderSavedState[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ClassLoaderSavedState createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ClassLoaderSavedState[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        EMPTY_STATE = new AnonymousClass1();
        CREATOR = new a();
    }

    private ClassLoaderSavedState() {
        this.mSuperState = null;
    }

    protected ClassLoaderSavedState(Parcel r3) {
        Parcelable r0 = EMPTY_STATE;
        this.mSuperState = r0;
        Parcelable r4 = r3.readParcelable(this.mClassLoader);
        if (r4 == null) goto L5;
        r0 = r4;
    L5:
        this.mSuperState = r0;
    }

    protected ClassLoaderSavedState(Parcelable r2, ClassLoader r3) {
        ClassLoaderSavedState r0 = EMPTY_STATE;
        this.mSuperState = r0;
        this.mClassLoader = r3;
        if (r2 == null) goto L10;
        if (r2 != r0) goto L7;
        r2 = null;
    L7:
        this.mSuperState = r2;
        return;
    L10:
        throw new IllegalArgumentException("superState must not be null");
    }

    /* synthetic */ ClassLoaderSavedState(AnonymousClass1 r1) {
        this();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Parcelable getSuperState() {
        return this.mSuperState;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(this.mSuperState, r3);
    }
}
