package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.live.party.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final View.AccessibilityDelegate DEFAULT_DELEGATE = null;
    private final View.AccessibilityDelegate mBridge;
    private final View.AccessibilityDelegate mOriginalDelegate;

    /* JADX INFO: renamed from: androidx.core.view.a$a, reason: collision with other inner class name */
    static final class C0049a extends View.AccessibilityDelegate {
        final a a;

        C0049a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View r2, AccessibilityEvent r3) {
            return this.a.dispatchPopulateAccessibilityEvent(r2, r3);
        }

        @Override // android.view.View.AccessibilityDelegate
        @RequiresApi
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View r2) {
            androidx.core.view.accessibility.k r3 = this.a.getAccessibilityNodeProvider(r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return (AccessibilityNodeProvider) r3.e();
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View r2, AccessibilityEvent r3) {
            this.a.onInitializeAccessibilityEvent(r2, r3);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View r3, AccessibilityNodeInfo r4) {
            androidx.core.view.accessibility.j r0 = androidx.core.view.accessibility.j.J0(r4);
            r0.y0(ViewCompat.e0(r3));
            r0.n0(ViewCompat.Z(r3));
            r0.t0(ViewCompat.s(r3));
            r0.E0(ViewCompat.P(r3));
            this.a.onInitializeAccessibilityNodeInfo(r3, r0);
            r0.f(r4.getText(), r3);
            List<androidx.core.view.accessibility.j.a> r5 = a.getActionList(r3);
            int r6 = 0;
        L4:
            if (r6 >= r5.size()) goto L6;
            r0.b(r5.get(r6));
            r6 = r6 + 1;
            goto L4
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View r2, AccessibilityEvent r3) {
            this.a.onPopulateAccessibilityEvent(r2, r3);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup r2, View r3, AccessibilityEvent r4) {
            return this.a.onRequestSendAccessibilityEvent(r2, r3, r4);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View r2, int r3, Bundle r4) {
            return this.a.performAccessibilityAction(r2, r3, r4);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View r2, int r3) {
            this.a.sendAccessibilityEvent(r2, r3);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View r2, AccessibilityEvent r3) {
            this.a.sendAccessibilityEventUnchecked(r2, r3);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static AccessibilityNodeProvider a(View.AccessibilityDelegate r0, View r1) {
            return r0.getAccessibilityNodeProvider(r1);
        }

        @DoNotInline
        static boolean b(View.AccessibilityDelegate r0, View r1, int r2, Bundle r3) {
            return r0.performAccessibilityAction(r1, r2, r3);
        }
    }

    static {
        DEFAULT_DELEGATE = new View.AccessibilityDelegate();
    }

    public a() {
        this(DEFAULT_DELEGATE);
    }

    @RestrictTo
    public a(@NonNull View.AccessibilityDelegate r1) {
        this.mOriginalDelegate = r1;
        this.mBridge = new C0049a(this);
    }

    static List<androidx.core.view.accessibility.j.a> getActionList(View r1) {
        List<androidx.core.view.accessibility.j.a> r2 = (List) r1.getTag(R.id.tag_accessibility_actions);
        if (r2 == null) goto L5;
        return r2;
    L5:
        return Collections.emptyList();
    }

    private boolean isSpanStillValid(ClickableSpan r4, View r5) {
        if (r4 == null) goto L13;
        ClickableSpan[] r6 = androidx.core.view.accessibility.j.q(r5.createAccessibilityNodeInfo().getText());
        int r1 = 0;
    L5:
        if (r6 == null) goto L13;
        if (r1 >= r6.length) goto L13;
        if (r4.equals(r6[r1]) == true) goto L10;
        r1 = r1 + 1;
        goto L5
    L10:
        return true;
    L13:
        return false;
    }

    private boolean performClickableSpanAction(int r2, View r3) {
        SparseArray r0 = (SparseArray) r3.getTag(R.id.tag_accessibility_clickable_spans);
        if (r0 == null) goto L10;
        WeakReference r4 = (WeakReference) r0.get(r2);
        if (r4 == null) goto L12;
        ClickableSpan r5 = (ClickableSpan) r4.get();
        if (isSpanStillValid(r5, r3) == false) goto L13;
        r5.onClick(r3);
        return true;
    L13:
        return false;
    L12:
        return false;
    L10:
        return false;
    }

    public boolean dispatchPopulateAccessibilityEvent(@NonNull View r2, @NonNull AccessibilityEvent r3) {
        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(r2, r3);
    }

    @Nullable
    public androidx.core.view.accessibility.k getAccessibilityNodeProvider(@NonNull View r2) {
        AccessibilityNodeProvider r3 = b.a(this.mOriginalDelegate, r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        return new androidx.core.view.accessibility.k(r3);
    }

    View.AccessibilityDelegate getBridge() {
        return this.mBridge;
    }

    public void onInitializeAccessibilityEvent(@NonNull View r2, @NonNull AccessibilityEvent r3) {
        this.mOriginalDelegate.onInitializeAccessibilityEvent(r2, r3);
    }

    public void onInitializeAccessibilityNodeInfo(@NonNull View r2, @NonNull androidx.core.view.accessibility.j r3) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(r2, r3.I0());
    }

    public void onPopulateAccessibilityEvent(@NonNull View r2, @NonNull AccessibilityEvent r3) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(r2, r3);
    }

    public boolean onRequestSendAccessibilityEvent(@NonNull ViewGroup r2, @NonNull View r3, @NonNull AccessibilityEvent r4) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(r2, r3, r4);
    }

    public boolean performAccessibilityAction(@NonNull View r6, int r7, @Nullable Bundle r8) {
        List<androidx.core.view.accessibility.j.a> r0 = getActionList(r6);
        boolean r1 = false;
        int r2 = 0;
    L4:
        if (r2 >= r0.size()) goto L9;
        androidx.core.view.accessibility.j.a r3 = r0.get(r2);
        if (r3.b() == r7) goto L7;
        r2 = r2 + 1;
        goto L4
    L7:
        r1 = r3.d(r6, r8);
    L9:
        if (r1 == true) goto L11;
        r1 = b.b(this.mOriginalDelegate, r6, r7, r8);
    L11:
        if (r1 == false) goto L13;
        return r1;
    L13:
        if (r7 != R.id.accessibility_action_clickable_span) goto L20;
        if (r8 != null) goto L16;
        return r1;
    L16:
        return performClickableSpanAction(r8.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), r6);
    L20:
        return r1;
    }

    public void sendAccessibilityEvent(@NonNull View r2, int r3) {
        this.mOriginalDelegate.sendAccessibilityEvent(r2, r3);
    }

    public void sendAccessibilityEventUnchecked(@NonNull View r2, @NonNull AccessibilityEvent r3) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(r2, r3);
    }
}
