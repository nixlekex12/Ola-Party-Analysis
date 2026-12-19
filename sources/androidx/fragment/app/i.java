package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class i implements LayoutInflater.Factory2 {
    final FragmentManager a;

    class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ p a;
        final /* synthetic */ i b;

        a(i r1, p r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View r2) {
            Fragment r3 = this.a.k();
            this.a.m();
            SpecialEffectsController.n((ViewGroup) r3.mView.getParent(), this.b.a).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r1) {
        }
    }

    i(FragmentManager r1) {
        this.a = r1;
    }

    @Override // android.view.LayoutInflater.Factory2
    @Nullable
    public View onCreateView(@Nullable View r9, @NonNull String r10, @NonNull Context r11, @NonNull AttributeSet r12) {
        if (FragmentContainerView.class.getName().equals(r10) == true) goto L5;
        Fragment r0 = null;
        if ("fragment".equals(r10) == true) goto L9;
        return null;
    L9:
        String r13 = r12.getAttributeValue(null, "class");
        TypedArray r1 = r11.obtainStyledAttributes(r12, new int[]{R.attr.name, R.attr.id, R.attr.tag});
        int r2 = 0;
        if (r13 != null) goto L12;
        r13 = r1.getString(0);
    L12:
        int r5 = r1.getResourceId(1, -1);
        String r7 = r1.getString(2);
        r1.recycle();
        if (r13 != null) goto L15;
    L55:
        return null;
    L15:
        if (g.isFragmentClass(r11.getClassLoader(), r13) == false) goto L55;
        if (r9 == null) goto L19;
        r2 = r9.getId();
    L19:
        if (r2 != (-1)) goto L25;
        if (r5 != (-1)) goto L25;
        if (r7 != null) goto L25;
        throw new IllegalArgumentException(r12.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + r13);
    L25:
        if (r5 == (-1)) goto L27;
        r0 = this.a.findFragmentById(r5);
    L27:
        if (r0 != null) goto L30;
        if (r7 == null) goto L30;
        r0 = this.a.findFragmentByTag(r7);
    L30:
        if (r0 != null) goto L33;
        if (r2 == (-1)) goto L33;
        r0 = this.a.findFragmentById(r2);
    L33:
        if (r0 != null) goto L40;
        r0 = this.a.getFragmentFactory().instantiate(r11.getClassLoader(), r13);
        r0.mFromLayout = true;
        if (r5 == 0) goto L37;
        int r14 = r5;
    L38:
        r0.mFragmentId = r14;
        r0.mContainerId = r2;
        r0.mTag = r7;
        r0.mInLayout = true;
        FragmentManager r15 = this.a;
        r0.mFragmentManager = r15;
        r0.mHost = r15.getHost();
        r0.onInflate(this.a.getHost().getContext(), r12, r0.mSavedFragmentState);
        p r16 = this.a.addFragment(r0);
    L42:
        FragmentManager.isLoggingEnabled(2);
        r0.mContainer = (ViewGroup) r9;
        r16.m();
        r16.j();
        View r17 = r0.mView;
        if (r17 == null) goto L52;
        if (r5 == 0) goto L47;
        r17.setId(r5);
    L47:
        if (r0.mView.getTag() != null) goto L49;
        r0.mView.setTag(r7);
    L49:
        r0.mView.addOnAttachStateChangeListener(new a(this, r16));
        return r0.mView;
    L52:
        throw new IllegalStateException("Fragment " + r13 + " did not create a view.");
    L37:
        r14 = r2;
        goto L38
    L40:
        if (r0.mInLayout == true) goto L54;
        r0.mInLayout = true;
        FragmentManager r18 = this.a;
        r0.mFragmentManager = r18;
        r0.mHost = r18.getHost();
        r0.onInflate(this.a.getHost().getContext(), r12, r0.mSavedFragmentState);
        r16 = this.a.createOrGetFragmentStateManager(r0);
        goto L42
    L54:
        throw new IllegalArgumentException(r12.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(r5) + ", tag " + r7 + ", or parent id 0x" + Integer.toHexString(r2) + " with another fragment for " + r13);
    L5:
        return new FragmentContainerView(r11, r12, this.a);
    }

    @Override // android.view.LayoutInflater.Factory
    @Nullable
    public View onCreateView(@NonNull String r2, @NonNull Context r3, @NonNull AttributeSet r4) {
        return onCreateView(null, r2, r3, r4);
    }
}
