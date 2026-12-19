package androidx.fragment.app;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TabHost;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    private final ArrayList<a> a;
    private Context b;
    private FragmentManager c;
    private int d;
    private TabHost.OnTabChangeListener f;
    private a g;
    private boolean h;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        String curTab;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            public SavedState a(Parcel r2) {
                return new SavedState(r2);
            }

            public SavedState[] b(int r1) {
                return new SavedState[r1];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel r1) {
                return a(r1);
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int r1) {
                return b(r1);
            }
        }

        static {
            CREATOR = new a();
        }

        SavedState(Parcel r1) {
            super(r1);
            this.curTab = r1.readString();
        }

        SavedState(Parcelable r1) {
            super(r1);
        }

        @NonNull
        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.curTab + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeString(this.curTab);
        }
    }

    static final class a {

        @NonNull
        final String a;

        @NonNull
        final Class<?> b;

        @Nullable
        final Bundle c;
        Fragment d;
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context r2, @Nullable AttributeSet r3) {
        super(r2, r3);
        this.a = new ArrayList();
        c(r2, r3);
    }

    @Nullable
    private s a(@Nullable String r4, @Nullable s r5) {
        a r6 = b(r4);
        if (this.g == r6) goto L17;
        if (r5 != null) goto L6;
        r5 = this.c.beginTransaction();
    L6:
        a r0 = this.g;
        if (r0 == null) goto L11;
        Fragment r1 = r0.d;
        if (r1 == null) goto L11;
        r5.l(r1);
    L11:
        if (r6 == null) goto L16;
        Fragment r2 = r6.d;
        if (r2 != null) goto L15;
        Fragment r3 = this.c.getFragmentFactory().instantiate(this.b.getClassLoader(), r6.b.getName());
        r6.d = r3;
        r3.setArguments(r6.c);
        r5.c(this.d, r6.d, r6.a);
        goto L16
    L15:
        r5.g(r2);
    L16:
        this.g = r6;
    L17:
        return r5;
    }

    @Nullable
    private a b(String r5) {
        int r0 = this.a.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        a r2 = this.a.get(r1);
        if (r2.a.equals(r5) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    private void c(Context r4, AttributeSet r5) {
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.inflatedId}, 0, 0);
        this.d = r6.getResourceId(0, 0);
        r6.recycle();
        super.setOnTabChangedListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String r0 = getCurrentTabTag();
        int r1 = this.a.size();
        s r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L15;
        a r4 = this.a.get(r3);
        Fragment r5 = this.c.findFragmentByTag(r4.a);
        r4.d = r5;
        if (r5 == null) goto L14;
        if (r5.isDetached() == true) goto L14;
        if (r4.a.equals(r0) == false) goto L11;
        this.g = r4;
        goto L14
    L11:
        if (r2 != null) goto L13;
        r2 = this.c.beginTransaction();
    L13:
        r2.l(r4.d);
    L14:
        r3 = r3 + 1;
        goto L3
    L15:
        this.h = true;
        s r6 = a(r0, r2);
        if (r6 == null) goto L24;
        r6.h();
        this.c.executePendingTransactions();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        setCurrentTabByTag(r3.curTab);
    }

    @Override // android.view.View
    @NonNull
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        r1.curTab = getCurrentTabTag();
        return r1;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@Nullable String r2) {
        if (this.h == false) goto L7;
        s r0 = a(r2, null);
        if (r0 == null) goto L7;
        r0.h();
    L7:
        TabHost.OnTabChangeListener r1 = this.f;
        if (r1 == null) goto L11;
        r1.onTabChanged(r2);
        return;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener r1) {
        this.f = r1;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }
}
