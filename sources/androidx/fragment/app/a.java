package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
final class a extends s implements FragmentManager.k, FragmentManager.p {
    final FragmentManager t;
    boolean u;
    int v;

    a(@NonNull FragmentManager r3) {
        g r0 = r3.getFragmentFactory();
        if (r3.getHost() == null) goto L5;
        ClassLoader r1 = r3.getHost().getContext().getClassLoader();
    L6:
        super(r0, r1);
        this.v = -1;
        this.t = r3;
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static boolean D(s.a r1) {
        Fragment r2 = r1.b;
        if (r2 != null) goto L5;
    L15:
        return false;
    L5:
        if (r2.mAdded == false) goto L15;
        if (r2.mView == null) goto L15;
        if (r2.mDetached == true) goto L15;
        if (r2.mHidden == true) goto L15;
        if (r2.isPostponed() == false) goto L15;
        return true;
    }

    @Nullable
    public String A() {
        return this.k;
    }

    boolean B(int r5) {
        int r0 = this.c.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L13;
        Fragment r3 = this.c.get(r2).b;
        if (r3 == null) goto L7;
        int r4 = r3.mContainerId;
    L8:
        if (r4 == 0) goto L12;
        if (r4 != r5) goto L12;
        return true;
    L12:
        r2 = r2 + 1;
        goto L3
    L7:
        r4 = 0;
        goto L8
    L13:
        return false;
    }

    boolean C(ArrayList<a> r10, int r11, int r12) {
        if (r12 != r11) goto L5;
        return false;
    L5:
        int r1 = this.c.size();
        int r2 = -1;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L28;
        Fragment r4 = this.c.get(r3).b;
        if (r4 == null) goto L10;
        int r5 = r4.mContainerId;
    L11:
        if (r5 == 0) goto L27;
        if (r5 == r2) goto L27;
        int r6 = r11;
    L14:
        if (r6 >= r12) goto L26;
        a r7 = r10.get(r6);
        int r8 = r7.c.size();
        int r9 = 0;
    L16:
        if (r9 >= r8) goto L25;
        Fragment r13 = r7.c.get(r9).b;
        if (r13 == null) goto L20;
        int r14 = r13.mContainerId;
    L21:
        if (r14 == r5) goto L22;
        r9 = r9 + 1;
        goto L16
    L22:
        return true;
    L20:
        r14 = 0;
        goto L21
    L25:
        r6 = r6 + 1;
        goto L14
    L26:
        r2 = r5;
    L27:
        r3 = r3 + 1;
        goto L6
    L10:
        r5 = 0;
        goto L11
    L28:
        return false;
    }

    boolean E() {
        int r1 = 0;
    L4:
        if (r1 >= this.c.size()) goto L10;
        if (D(this.c.get(r1)) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    public void F() {
        if (this.s == null) goto L11;
        int r0 = 0;
    L6:
        if (r0 >= this.s.size()) goto L8;
        this.s.get(r0).run();
        r0 = r0 + 1;
        goto L6
    L8:
        this.s = null;
        return;
    }

    void G(Fragment.k r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.c.size()) goto L9;
        s.a r1 = this.c.get(r0);
        if (D(r1) == false) goto L8;
        r1.b.setOnStartEnterTransitionListener(r4);
    L8:
        r0 = r0 + 1;
        goto L4
    }

    Fragment H(ArrayList<Fragment> r6, Fragment r7) {
        int r0 = this.c.size() - 1;
    L3:
        if (r0 < 0) goto L16;
        s.a r2 = this.c.get(r0);
        int r3 = r2.a;
        if (r3 != 1) goto L7;
    L14:
        r6.remove(r2.b);
    L15:
        r0 = r0 - 1;
        goto L3
    L7:
        if (r3 == 3) goto L13;
        switch(r3) {
            case 6: goto L13;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L10;
            default: goto L15;
        };
    L10:
        r2.h = r2.g;
        goto L15
    L11:
        r7 = r2.b;
        goto L15
    L12:
        r7 = null;
    L13:
        r6.add(r2.b);
        goto L15
    L16:
        return r7;
    }

    @Override // androidx.fragment.app.FragmentManager.p
    public boolean a(@NonNull ArrayList<a> r2, @NonNull ArrayList<Boolean> r3) {
        FragmentManager.isLoggingEnabled(2);
        r2.add(this);
        r3.add(Boolean.FALSE);
        if (this.i == false) goto L7;
        this.t.addBackStackState(this);
        return true;
    L7:
        return true;
    }

    @Override // androidx.fragment.app.s
    public int h() {
        return u(false);
    }

    @Override // androidx.fragment.app.s
    public int i() {
        return u(true);
    }

    @Override // androidx.fragment.app.s
    public void j() {
        m();
        this.t.execSingleAction(this, false);
    }

    @Override // androidx.fragment.app.s
    public void k() {
        m();
        this.t.execSingleAction(this, true);
    }

    @Override // androidx.fragment.app.s
    @NonNull
    public s l(@NonNull Fragment r4) {
        FragmentManager r0 = r4.mFragmentManager;
        if (r0 == null) goto L10;
        if (r0 == this.t) goto L10;
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + r4.toString() + " is already attached to a FragmentManager.");
    L10:
        return super.l(r4);
    }

    @Override // androidx.fragment.app.s
    void n(int r1, Fragment r2, @Nullable String r3, int r4) {
        super.n(r1, r2, r3, r4);
        r2.mFragmentManager = this.t;
    }

    @Override // androidx.fragment.app.s
    @NonNull
    public s o(@NonNull Fragment r4) {
        FragmentManager r0 = r4.mFragmentManager;
        if (r0 == null) goto L10;
        if (r0 == this.t) goto L10;
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + r4.toString() + " is already attached to a FragmentManager.");
    L10:
        return super.o(r4);
    }

    @Override // androidx.fragment.app.s
    @NonNull
    public s r(@NonNull Fragment r4, @NonNull Lifecycle.State r5) {
        if (r4.mFragmentManager != this.t) goto L18;
        if (r5 != Lifecycle.State.INITIALIZED) goto L12;
        if (r4.mState <= (-1)) goto L12;
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + r5 + " after the Fragment has been created");
    L12:
        if (r5 == Lifecycle.State.DESTROYED) goto L16;
        return super.r(r4, r5);
    L16:
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + r5 + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    L18:
        throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.t);
    }

    void t(int r6) {
        if (this.i == true) goto L5;
        return;
    L5:
        FragmentManager.isLoggingEnabled(2);
        int r1 = this.c.size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        Fragment r3 = this.c.get(r2).b;
        if (r3 == null) goto L10;
        r3.mBackStackNesting += r6;
        FragmentManager.isLoggingEnabled(2);
    L10:
        r2 = r2 + 1;
        goto L6
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder(TJ.FLAG_FORCESSE3);
        r0.append("BackStackEntry{");
        r0.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.v < 0) goto L6;
        r0.append(" #");
        r0.append(this.v);
    L6:
        if (this.k == null) goto L8;
        r0.append(" ");
        r0.append(this.k);
    L8:
        r0.append("}");
        return r0.toString();
    }

    int u(boolean r3) {
        if (this.u == true) goto L14;
        if (FragmentManager.isLoggingEnabled(2) == false) goto L7;
        PrintWriter r1 = new PrintWriter(new x("FragmentManager"));
        v("  ", r1);
        r1.close();
    L7:
        this.u = true;
        if (this.i == false) goto L10;
        int r0 = this.t.allocBackStackIndex();
    L11:
        this.v = r0;
        this.t.enqueueAction(this, r3);
        return this.v;
    L10:
        r0 = -1;
        goto L11
    L14:
        throw new IllegalStateException("commit already called");
    }

    public void v(String r2, PrintWriter r3) {
        w(r2, r3, true);
    }

    public void w(String r6, PrintWriter r7, boolean r8) {
        if (r8 == false) goto L27;
        r7.print(r6);
        r7.print("mName=");
        r7.print(this.k);
        r7.print(" mIndex=");
        r7.print(this.v);
        r7.print(" mCommitted=");
        r7.println(this.u);
        if (this.h == 0) goto L7;
        r7.print(r6);
        r7.print("mTransition=#");
        r7.print(Integer.toHexString(this.h));
    L7:
        if (this.d == 0) goto L9;
    L10:
        r7.print(r6);
        r7.print("mEnterAnim=#");
        r7.print(Integer.toHexString(this.d));
        r7.print(" mExitAnim=#");
        r7.println(Integer.toHexString(this.e));
    L12:
        if (this.f == 0) goto L14;
    L15:
        r7.print(r6);
        r7.print("mPopEnterAnim=#");
        r7.print(Integer.toHexString(this.f));
        r7.print(" mPopExitAnim=#");
        r7.println(Integer.toHexString(this.g));
    L17:
        if (this.l == 0) goto L19;
    L20:
        r7.print(r6);
        r7.print("mBreadCrumbTitleRes=#");
        r7.print(Integer.toHexString(this.l));
        r7.print(" mBreadCrumbTitleText=");
        r7.println(this.m);
    L22:
        if (this.n == 0) goto L24;
    L25:
        r7.print(r6);
        r7.print("mBreadCrumbShortTitleRes=#");
        r7.print(Integer.toHexString(this.n));
        r7.print(" mBreadCrumbShortTitleText=");
        r7.println(this.o);
        goto L27
    L24:
        if (this.o == null) goto L27;
    L19:
        if (this.m == null) goto L22;
    L14:
        if (this.g == 0) goto L17;
    L9:
        if (this.e == 0) goto L12;
    L27:
        if (this.c.isEmpty() == true) goto L57;
        r7.print(r6);
        r7.println("Operations:");
        int r0 = this.c.size();
        int r1 = 0;
    L29:
        if (r1 >= r0) goto L62;
        s.a r2 = this.c.get(r1);
        switch(r2.a) {
            case 0: goto L43;
            case 1: goto L42;
            case 2: goto L41;
            case 3: goto L40;
            case 4: goto L39;
            case 5: goto L38;
            case 6: goto L37;
            case 7: goto L36;
            case 8: goto L35;
            case 9: goto L34;
            case 10: goto L33;
            default: goto L32;
        };
    L32:
        String r3 = "cmd=" + r2.a;
    L44:
        r7.print(r6);
        r7.print("  Op #");
        r7.print(r1);
        r7.print(": ");
        r7.print(r3);
        r7.print(" ");
        r7.println(r2.b);
        if (r8 == false) goto L56;
        if (r2.c == 0) goto L49;
    L50:
        r7.print(r6);
        r7.print("enterAnim=#");
        r7.print(Integer.toHexString(r2.c));
        r7.print(" exitAnim=#");
        r7.println(Integer.toHexString(r2.d));
    L52:
        if (r2.e == 0) goto L54;
    L55:
        r7.print(r6);
        r7.print("popEnterAnim=#");
        r7.print(Integer.toHexString(r2.e));
        r7.print(" popExitAnim=#");
        r7.println(Integer.toHexString(r2.f));
        goto L56
    L54:
        if (r2.f == 0) goto L56;
    L49:
        if (r2.d == 0) goto L52;
    L56:
        r1 = r1 + 1;
        goto L29
    L33:
        r3 = "OP_SET_MAX_LIFECYCLE";
        goto L44
    L34:
        r3 = "UNSET_PRIMARY_NAV";
        goto L44
    L35:
        r3 = "SET_PRIMARY_NAV";
        goto L44
    L36:
        r3 = "ATTACH";
        goto L44
    L37:
        r3 = "DETACH";
        goto L44
    L38:
        r3 = "SHOW";
        goto L44
    L39:
        r3 = "HIDE";
        goto L44
    L40:
        r3 = "REMOVE";
        goto L44
    L41:
        r3 = "REPLACE";
        goto L44
    L42:
        r3 = "ADD";
        goto L44
    L43:
        r3 = "NULL";
        goto L44
    L62:
        return;
    }

    void x() {
        int r0 = this.c.size();
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L31;
        s.a r4 = this.c.get(r2);
        Fragment r5 = r4.b;
        if (r5 == null) goto L9;
        r5.setPopDirection(false);
        r5.setNextTransition(this.h);
        r5.setSharedElementNames(this.p, this.q);
    L9:
        switch(r4.a) {
            case 1: goto L20;
            case 2: goto L11;
            case 3: goto L19;
            case 4: goto L18;
            case 5: goto L17;
            case 6: goto L16;
            case 7: goto L15;
            case 8: goto L14;
            case 9: goto L13;
            case 10: goto L12;
            default: goto L11;
        };
    L12:
        this.t.setMaxLifecycle(r5, r4.h);
    L22:
        if (this.r == true) goto L29;
        if (r4.a == 1) goto L29;
        if (r5 == null) goto L29;
        if (FragmentManager.USE_STATE_MANAGER == true) goto L29;
        this.t.moveFragmentToExpectedState(r5);
    L29:
        r2 = r2 + 1;
        goto L4
    L13:
        this.t.setPrimaryNavigationFragment(null);
        goto L22
    L14:
        this.t.setPrimaryNavigationFragment(r5);
        goto L22
    L15:
        r5.setAnimations(r4.c, r4.d, r4.e, r4.f);
        this.t.setExitAnimationOrder(r5, false);
        this.t.attachFragment(r5);
        goto L22
    L16:
        r5.setAnimations(r4.c, r4.d, r4.e, r4.f);
        this.t.detachFragment(r5);
        goto L22
    L17:
        r5.setAnimations(r4.c, r4.d, r4.e, r4.f);
        this.t.setExitAnimationOrder(r5, false);
        this.t.showFragment(r5);
        goto L22
    L18:
        r5.setAnimations(r4.c, r4.d, r4.e, r4.f);
        this.t.hideFragment(r5);
        goto L22
    L19:
        r5.setAnimations(r4.c, r4.d, r4.e, r4.f);
        this.t.removeFragment(r5);
        goto L22
    L20:
        r5.setAnimations(r4.c, r4.d, r4.e, r4.f);
        this.t.setExitAnimationOrder(r5, false);
        this.t.addFragment(r5);
        goto L22
    L11:
        throw new IllegalArgumentException("Unknown cmd: " + r4.a);
    L31:
        if (this.r == false) goto L33;
        return;
    L33:
        if (FragmentManager.USE_STATE_MANAGER == true) goto L44;
        FragmentManager r1 = this.t;
        r1.moveToState(r1.mCurState, true);
        return;
    }

    void y(boolean r9) {
        int r0 = this.c.size() - 1;
    L3:
        if (r0 < 0) goto L30;
        s.a r2 = this.c.get(r0);
        Fragment r3 = r2.b;
        if (r3 == null) goto L8;
        r3.setPopDirection(true);
        r3.setNextTransition(FragmentManager.reverseTransit(this.h));
        r3.setSharedElementNames(this.q, this.p);
    L8:
        switch(r2.a) {
            case 1: goto L19;
            case 2: goto L10;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            case 8: goto L13;
            case 9: goto L12;
            case 10: goto L11;
            default: goto L10;
        };
    L11:
        this.t.setMaxLifecycle(r3, r2.g);
    L21:
        if (this.r == true) goto L28;
        if (r2.a == 3) goto L28;
        if (r3 == null) goto L28;
        if (FragmentManager.USE_STATE_MANAGER == true) goto L28;
        this.t.moveFragmentToExpectedState(r3);
    L28:
        r0 = r0 - 1;
        goto L3
    L12:
        this.t.setPrimaryNavigationFragment(r3);
        goto L21
    L13:
        this.t.setPrimaryNavigationFragment(null);
        goto L21
    L14:
        r3.setAnimations(r2.c, r2.d, r2.e, r2.f);
        this.t.setExitAnimationOrder(r3, true);
        this.t.detachFragment(r3);
        goto L21
    L15:
        r3.setAnimations(r2.c, r2.d, r2.e, r2.f);
        this.t.attachFragment(r3);
        goto L21
    L16:
        r3.setAnimations(r2.c, r2.d, r2.e, r2.f);
        this.t.setExitAnimationOrder(r3, true);
        this.t.hideFragment(r3);
        goto L21
    L17:
        r3.setAnimations(r2.c, r2.d, r2.e, r2.f);
        this.t.showFragment(r3);
        goto L21
    L18:
        r3.setAnimations(r2.c, r2.d, r2.e, r2.f);
        this.t.addFragment(r3);
        goto L21
    L19:
        r3.setAnimations(r2.c, r2.d, r2.e, r2.f);
        this.t.setExitAnimationOrder(r3, true);
        this.t.removeFragment(r3);
        goto L21
    L10:
        throw new IllegalArgumentException("Unknown cmd: " + r2.a);
    L30:
        if (this.r == true) goto L43;
        if (r9 == true) goto L33;
        return;
    L33:
        if (FragmentManager.USE_STATE_MANAGER == true) goto L45;
        FragmentManager r10 = this.t;
        r10.moveToState(r10.mCurState, true);
        return;
    L45:
        return;
    }

    Fragment z(ArrayList<Fragment> r17, Fragment r18) {
        Fragment r3 = r18;
        int r4 = 0;
    L4:
        if (r4 >= this.c.size()) goto L36;
        s.a r5 = this.c.get(r4);
        int r6 = r5.a;
        if (r6 != 1) goto L8;
    L34:
        r17.add(r5.b);
    L35:
        r4 = r4 + 1;
        goto L4
    L8:
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L11;
    L18:
        r17.remove(r5.b);
        Fragment r7 = r5.b;
        if (r7 != r3) goto L35;
        this.c.add(r4, new s.a(9, r7));
        r4 = r4 + 1;
        r3 = null;
        goto L35
    L11:
        if (r6 == 6) goto L18;
        if (r6 == 7) goto L34;
        if (r6 != 8) goto L35;
        this.c.add(r4, new s.a(9, r3));
        r4 = r4 + 1;
        r3 = r5.b;
        goto L35
    L21:
        Fragment r8 = r5.b;
        int r9 = r8.mContainerId;
        int r12 = r17.size() - 1;
        boolean r13 = false;
    L22:
        if (r12 < 0) goto L31;
        Fragment r14 = r17.get(r12);
        if (r14.mContainerId != r9) goto L30;
        if (r14 != r8) goto L27;
        r13 = true;
        goto L30
    L27:
        if (r14 != r3) goto L29;
        this.c.add(r4, new s.a(9, r14));
        r4 = r4 + 1;
        r3 = null;
    L29:
        s.a r15 = new s.a(3, r14);
        r15.c = r5.c;
        r15.e = r5.e;
        r15.d = r5.d;
        r15.f = r5.f;
        this.c.add(r4, r15);
        r17.remove(r14);
        r4 = r4 + 1;
    L30:
        r12 = r12 - 1;
        goto L22
    L31:
        if (r13 == false) goto L33;
        this.c.remove(r4);
        r4 = r4 - 1;
        goto L35
    L33:
        r5.a = 1;
        r17.add(r8);
        goto L35
    L36:
        return r3;
    }
}
