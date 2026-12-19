package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
final class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = null;
    final int mBreadCrumbShortTitleRes;
    final CharSequence mBreadCrumbShortTitleText;
    final int mBreadCrumbTitleRes;
    final CharSequence mBreadCrumbTitleText;
    final int[] mCurrentMaxLifecycleStates;
    final ArrayList<String> mFragmentWhos;
    final int mIndex;
    final String mName;
    final int[] mOldMaxLifecycleStates;
    final int[] mOps;
    final boolean mReorderingAllowed;
    final ArrayList<String> mSharedElementSourceNames;
    final ArrayList<String> mSharedElementTargetNames;
    final int mTransition;

    class a implements Parcelable.Creator<BackStackState> {
        a() {
        }

        public BackStackState a(Parcel r2) {
            return new BackStackState(r2);
        }

        public BackStackState[] b(int r1) {
            return new BackStackState[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BackStackState createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BackStackState[] newArray(int r1) {
            return b(r1);
        }
    }

    static {
        CREATOR = new a();
    }

    public BackStackState(Parcel r2) {
        this.mOps = r2.createIntArray();
        this.mFragmentWhos = r2.createStringArrayList();
        this.mOldMaxLifecycleStates = r2.createIntArray();
        this.mCurrentMaxLifecycleStates = r2.createIntArray();
        this.mTransition = r2.readInt();
        this.mName = r2.readString();
        this.mIndex = r2.readInt();
        this.mBreadCrumbTitleRes = r2.readInt();
        this.mBreadCrumbTitleText = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r2);
        this.mBreadCrumbShortTitleRes = r2.readInt();
        this.mBreadCrumbShortTitleText = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(r2);
        this.mSharedElementSourceNames = r2.createStringArrayList();
        this.mSharedElementTargetNames = r2.createStringArrayList();
        if (r2.readInt() == 0) goto L5;
        boolean r3 = true;
    L6:
        this.mReorderingAllowed = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    public BackStackState(androidx.fragment.app.a r8) {
        int r0 = r8.c.size();
        this.mOps = new int[r0 * 5];
        if (r8.i == false) goto L14;
        this.mFragmentWhos = new ArrayList(r0);
        this.mOldMaxLifecycleStates = new int[r0];
        this.mCurrentMaxLifecycleStates = new int[r0];
        int r1 = 0;
        int r2 = 0;
    L5:
        if (r1 >= r0) goto L11;
        s.a r3 = r8.c.get(r1);
        int r5 = r2 + 1;
        this.mOps[r2] = r3.a;
        ArrayList<String> r4 = this.mFragmentWhos;
        Fragment r6 = r3.b;
        if (r6 == null) goto L9;
        String r7 = r6.mWho;
    L10:
        r4.add(r7);
        int[] r9 = this.mOps;
        int r10 = r5 + 1;
        r9[r5] = r3.c;
        int r11 = r10 + 1;
        r9[r10] = r3.d;
        int r12 = r11 + 1;
        r9[r11] = r3.e;
        int r13 = r12 + 1;
        r9[r12] = r3.f;
        this.mOldMaxLifecycleStates[r1] = r3.g.ordinal();
        this.mCurrentMaxLifecycleStates[r1] = r3.h.ordinal();
        r1 = r1 + 1;
        r2 = r13;
        goto L5
    L9:
        r7 = null;
        goto L10
    L11:
        this.mTransition = r8.h;
        this.mName = r8.k;
        this.mIndex = r8.v;
        this.mBreadCrumbTitleRes = r8.l;
        this.mBreadCrumbTitleText = r8.m;
        this.mBreadCrumbShortTitleRes = r8.n;
        this.mBreadCrumbShortTitleText = r8.o;
        this.mSharedElementSourceNames = r8.p;
        this.mSharedElementTargetNames = r8.q;
        this.mReorderingAllowed = r8.r;
        return;
    L14:
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public androidx.fragment.app.a instantiate(FragmentManager r10) {
        androidx.fragment.app.a r0 = new androidx.fragment.app.a(r10);
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r1 >= this.mOps.length) goto L10;
        s.a r3 = new s.a();
        int r5 = r1 + 1;
        r3.a = this.mOps[r1];
        FragmentManager.isLoggingEnabled(2);
        String r4 = this.mFragmentWhos.get(r2);
        if (r4 == null) goto L8;
        Fragment r6 = r10.findActiveFragment(r4);
    L9:
        r3.b = r6;
        r3.g = Lifecycle.State.values()[this.mOldMaxLifecycleStates[r2]];
        r3.h = Lifecycle.State.values()[this.mCurrentMaxLifecycleStates[r2]];
        int[] r7 = this.mOps;
        int r8 = r5 + 1;
        int r9 = r7[r5];
        r3.c = r9;
        int r11 = r8 + 1;
        int r12 = r7[r8];
        r3.d = r12;
        int r13 = r11 + 1;
        int r14 = r7[r11];
        r3.e = r14;
        int r15 = r7[r13];
        r3.f = r15;
        r0.d = r9;
        r0.e = r12;
        r0.f = r14;
        r0.g = r15;
        r0.f(r3);
        r2 = r2 + 1;
        r1 = r13 + 1;
        goto L4
    L8:
        r6 = null;
        goto L9
    L10:
        r0.h = this.mTransition;
        r0.k = this.mName;
        r0.v = this.mIndex;
        r0.i = true;
        r0.l = this.mBreadCrumbTitleRes;
        r0.m = this.mBreadCrumbTitleText;
        r0.n = this.mBreadCrumbShortTitleRes;
        r0.o = this.mBreadCrumbShortTitleText;
        r0.p = this.mSharedElementSourceNames;
        r0.q = this.mSharedElementTargetNames;
        r0.r = this.mReorderingAllowed;
        r0.t(1);
        return r0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r2, int r3) {
        r2.writeIntArray(this.mOps);
        r2.writeStringList(this.mFragmentWhos);
        r2.writeIntArray(this.mOldMaxLifecycleStates);
        r2.writeIntArray(this.mCurrentMaxLifecycleStates);
        r2.writeInt(this.mTransition);
        r2.writeString(this.mName);
        r2.writeInt(this.mIndex);
        r2.writeInt(this.mBreadCrumbTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbTitleText, r2, 0);
        r2.writeInt(this.mBreadCrumbShortTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbShortTitleText, r2, 0);
        r2.writeStringList(this.mSharedElementSourceNames);
        r2.writeStringList(this.mSharedElementTargetNames);
        r2.writeInt(this.mReorderingAllowed ? 1 : 0);
    }
}
