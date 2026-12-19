package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.live.party.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class i extends FrameLayout {

    @NonNull
    private ViewGroup a;
    private boolean b;

    i(ViewGroup r2) {
        super(r2.getContext());
        setClipChildren(false);
        this.a = r2;
        r2.setTag(R.id.ghost_view_holder, this);
        i0.b(this.a).add(this);
        this.b = true;
    }

    static i b(@NonNull ViewGroup r1) {
        return (i) r1.getTag(R.id.ghost_view_holder);
    }

    private int c(ArrayList<View> r6) {
        ArrayList r0 = new ArrayList();
        int r1 = getChildCount() - 1;
        int r2 = 0;
    L3:
        if (r2 > r1) goto L9;
        int r3 = (r2 + r1) / 2;
        d(((k) getChildAt(r3)).c, r0);
        if (f(r6, r0) == false) goto L7;
        r2 = r3 + 1;
    L8:
        r0.clear();
        goto L3
    L7:
        r1 = r3 - 1;
        goto L8
    L9:
        return r2;
    }

    private static void d(View r2, ArrayList<View> r3) {
        Object r0 = r2.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L5;
        d((View) r0, r3);
    L5:
        r3.add(r2);
    }

    private static boolean e(View r6, View r7) {
        ViewGroup r0 = (ViewGroup) r6.getParent();
        int r1 = r0.getChildCount();
        if (r6.getZ() != r7.getZ()) goto L5;
        int r2 = 0;
    L9:
        if (r2 >= r1) goto L16;
        View r3 = r0.getChildAt(i0.a(r0, r2));
        if (r3 == r6) goto L22;
        if (r3 == r7) goto L16;
        r2 = r2 + 1;
        goto L9
    L22:
        return false;
    L16:
        return true;
    L5:
        if (r6.getZ() <= r7.getZ()) goto L21;
        return true;
    L21:
        return false;
    }

    private static boolean f(ArrayList<View> r6, ArrayList<View> r7) {
        if (r6.isEmpty() == false) goto L5;
        return true;
    L5:
        if (r7.isEmpty() == false) goto L7;
        return true;
    L7:
        if (r6.get(0) != r7.get(0)) goto L25;
        int r2 = Math.min(r6.size(), r7.size());
        int r3 = 1;
    L10:
        if (r3 >= r2) goto L17;
        View r4 = r6.get(r3);
        View r5 = r7.get(r3);
        if (r4 != r5) goto L14;
        r3 = r3 + 1;
        goto L10
    L14:
        return e(r4, r5);
    L17:
        if (r7.size() == r2) goto L26;
        return false;
    L26:
        return true;
    L25:
        return true;
    }

    void a(k r3) {
        ArrayList<View> r0 = new ArrayList();
        d(r3.c, r0);
        int r1 = c(r0);
        if (r1 >= 0) goto L5;
    L8:
        addView(r3);
        return;
    L5:
        if (r1 >= getChildCount()) goto L8;
        addView(r3, r1);
    }

    void g() {
        if (this.b == false) goto L7;
        i0.b(this.a).remove(this);
        i0.b(this.a).add(this);
        return;
    L7:
        throw new IllegalStateException("This GhostViewHolder is detached!");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r2) {
        if (this.b == false) goto L7;
        super.onViewAdded(r2);
        return;
    L7:
        throw new IllegalStateException("This GhostViewHolder is detached!");
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View r4) {
        super.onViewRemoved(r4);
        if (getChildCount() != 1) goto L7;
        if (getChildAt(0) != r4) goto L7;
    L8:
        this.a.setTag(R.id.ghost_view_holder, null);
        i0.b(this.a).remove(this);
        this.b = false;
        return;
    L7:
        if (getChildCount() == 0) goto L8;
    }
}
