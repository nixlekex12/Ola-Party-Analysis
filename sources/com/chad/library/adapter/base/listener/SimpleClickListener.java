package com.chad.library.adapter.base.listener;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.q;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SimpleClickListener implements RecyclerView.p {
    public static String TAG = "SimpleClickListener";
    protected BaseQuickAdapter baseQuickAdapter;
    private q mGestureDetector;
    private boolean mIsPrepressed;
    private boolean mIsShowPress;
    private View mPressedView;
    private RecyclerView recyclerView;

    private class ItemTouchHelperGestureListener implements GestureDetector.OnGestureListener {
        private RecyclerView recyclerView;
        final /* synthetic */ SimpleClickListener this$0;

        ItemTouchHelperGestureListener(SimpleClickListener r1, RecyclerView r2) {
            this.this$0 = r1;
            this.recyclerView = r2;
        }

        private void resetPressedView(final View r4) {
            if (r4 == null) goto L4;
            r4.postDelayed(new AnonymousClass1(this, r4), 50);
        L4:
            SimpleClickListener.access$002(this.this$0, false);
            SimpleClickListener.access$102(this.this$0, null);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent r4) {
            SimpleClickListener.access$002(this.this$0, true);
            SimpleClickListener.access$102(this.this$0, this.recyclerView.findChildViewUnder(r4.getX(), r4.getY()));
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent r1, MotionEvent r2, float r3, float r4) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent r10) {
            if (this.recyclerView.getScrollState() == 0) goto L6;
            return;
        L6:
            if (SimpleClickListener.access$000(this.this$0) == true) goto L8;
            return;
        L8:
            if (SimpleClickListener.access$100(this.this$0) == null) goto L55;
            SimpleClickListener.access$100(this.this$0).performHapticFeedback(0);
            BaseViewHolder r0 = (BaseViewHolder) this.recyclerView.getChildViewHolder(SimpleClickListener.access$100(this.this$0));
            int r2 = r0.getAdapterPosition();
            if (r2 != (-1)) goto L13;
            return;
        L13:
            if (SimpleClickListener.access$300(this.this$0, r2) == true) goto L56;
            HashSet<Integer> r3 = r0.getItemChildLongClickViewIds();
            Set<Integer> r1 = r0.getNestViews();
            if (r3 != null) goto L17;
        L31:
            boolean r4 = false;
        L32:
            if (r4 == true) goto L57;
            SimpleClickListener r5 = this.this$0;
            r5.onItemLongClick(r5.baseQuickAdapter, SimpleClickListener.access$100(r5), r2 - this.this$0.baseQuickAdapter.getHeaderLayoutCount());
            SimpleClickListener r6 = this.this$0;
            SimpleClickListener.access$400(r6, r10, SimpleClickListener.access$100(r6));
            SimpleClickListener.access$100(this.this$0).setPressed(true);
            if (r3 == null) goto L41;
            Iterator<Integer> r11 = r3.iterator();
        L37:
            if (r11.hasNext() == false) goto L41;
            Integer r7 = r11.next();
            View r8 = SimpleClickListener.access$100(this.this$0).findViewById(r7.intValue());
            if (r8 == null) goto L37;
            r8.setPressed(false);
        L41:
            SimpleClickListener.access$202(this.this$0, true);
            return;
        L57:
            return;
        L17:
            if (r3.size() <= 0) goto L31;
            Iterator<Integer> r9 = r3.iterator();
        L20:
            if (r9.hasNext() == false) goto L31;
            Integer r12 = r9.next();
            View r13 = SimpleClickListener.access$100(this.this$0).findViewById(r12.intValue());
            if (this.this$0.inRangeOfView(r13, r10) == false) goto L20;
            if (r13.isEnabled() == false) goto L20;
            if (r1 != null) goto L27;
        L29:
            SimpleClickListener.access$400(this.this$0, r10, r13);
            SimpleClickListener r14 = this.this$0;
            BaseQuickAdapter r15 = r14.baseQuickAdapter;
            r14.onItemChildLongClick(r15, r13, r2 - r15.getHeaderLayoutCount());
            r13.setPressed(true);
            SimpleClickListener.access$202(this.this$0, true);
        L30:
            r4 = true;
            goto L32
        L27:
            if (r1.contains(r12) == false) goto L29;
        L56:
            return;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent r1, MotionEvent r2, float r3, float r4) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent r2) {
            if (SimpleClickListener.access$000(this.this$0) == true) goto L5;
            return;
        L5:
            if (SimpleClickListener.access$100(this.this$0) == null) goto L9;
            SimpleClickListener.access$202(this.this$0, true);
            return;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent r11) {
            if (SimpleClickListener.access$000(this.this$0) == true) goto L5;
        L52:
            return true;
        L5:
            if (SimpleClickListener.access$100(this.this$0) == null) goto L52;
            if (this.recyclerView.getScrollState() == 0) goto L9;
            return false;
        L9:
            View r0 = SimpleClickListener.access$100(this.this$0);
            BaseViewHolder r3 = (BaseViewHolder) this.recyclerView.getChildViewHolder(r0);
            int r4 = r3.getAdapterPosition();
            if (r4 != (-1)) goto L13;
            return false;
        L13:
            if (SimpleClickListener.access$300(this.this$0, r4) == false) goto L15;
            return false;
        L15:
            int r5 = r4 - this.this$0.baseQuickAdapter.getHeaderLayoutCount();
            HashSet<Integer> r6 = r3.getChildClickViewIds();
            Set<Integer> r7 = r3.getNestViews();
            if (r6 != null) goto L18;
        L41:
            SimpleClickListener.access$400(this.this$0, r11, r0);
            SimpleClickListener.access$100(this.this$0).setPressed(true);
            if (r6 != null) goto L44;
        L51:
            SimpleClickListener r12 = this.this$0;
            r12.onItemClick(r12.baseQuickAdapter, r0, r5);
            resetPressedView(r0);
            goto L52
        L44:
            if (r6.size() <= 0) goto L51;
            Iterator<Integer> r13 = r6.iterator();
        L47:
            if (r13.hasNext() == false) goto L51;
            View r8 = r0.findViewById(r13.next().intValue());
            if (r8 == null) goto L47;
            r8.setPressed(false);
            goto L47
        L18:
            if (r6.size() <= 0) goto L41;
            Iterator<Integer> r9 = r6.iterator();
        L21:
            if (r9.hasNext() == false) goto L35;
            Integer r10 = r9.next();
            View r14 = r0.findViewById(r10.intValue());
            if (r14 == null) goto L21;
            if (this.this$0.inRangeOfView(r14, r11) == true) goto L27;
        L34:
            r14.setPressed(false);
            goto L21
        L27:
            if (r14.isEnabled() == false) goto L34;
            if (r7 != null) goto L30;
        L32:
            SimpleClickListener.access$400(this.this$0, r11, r14);
            r14.setPressed(true);
            SimpleClickListener r15 = this.this$0;
            r15.onItemChildClick(r15.baseQuickAdapter, r14, r5);
            resetPressedView(r14);
            return true;
        L30:
            if (r7.contains(r10) == false) goto L32;
            return false;
        L35:
            SimpleClickListener.access$400(this.this$0, r11, r0);
            SimpleClickListener.access$100(this.this$0).setPressed(true);
            Iterator<Integer> r16 = r6.iterator();
        L37:
            if (r16.hasNext() == false) goto L51;
            View r17 = r0.findViewById(r16.next().intValue());
            if (r17 == null) goto L37;
            r17.setPressed(false);
            goto L37
        }
    }

    static {
    }

    public SimpleClickListener() {
    }

    static /* synthetic */ boolean access$000(SimpleClickListener r0) {
        return r0.mIsPrepressed;
    }

    static /* synthetic */ boolean access$002(SimpleClickListener r0, boolean r1) {
        r0.mIsPrepressed = r1;
        return r1;
    }

    static /* synthetic */ View access$100(SimpleClickListener r0) {
        return r0.mPressedView;
    }

    static /* synthetic */ View access$102(SimpleClickListener r0, View r1) {
        r0.mPressedView = r1;
        return r1;
    }

    static /* synthetic */ boolean access$202(SimpleClickListener r0, boolean r1) {
        r0.mIsShowPress = r1;
        return r1;
    }

    static /* synthetic */ boolean access$300(SimpleClickListener r0, int r1) {
        return r0.isHeaderOrFooterPosition(r1);
    }

    static /* synthetic */ void access$400(SimpleClickListener r0, MotionEvent r1, View r2) {
        r0.setPressViewHotSpot(r1, r2);
    }

    private boolean isHeaderOrFooterPosition(int r3) {
        if (this.baseQuickAdapter != null) goto L8;
        RecyclerView r0 = this.recyclerView;
        if (r0 == null) goto L7;
        this.baseQuickAdapter = (BaseQuickAdapter) r0.getAdapter();
        goto L8
    L7:
        return false;
    L8:
        int r4 = this.baseQuickAdapter.getItemViewType(r3);
        if (r4 != 1365) goto L11;
    L16:
        return true;
    L11:
        if (r4 == 273) goto L16;
        if (r4 == 819) goto L16;
        if (r4 == 546) goto L16;
        return false;
    }

    private boolean isHeaderOrFooterView(int r2) {
        if (r2 != 1365) goto L5;
    L12:
        return true;
    L5:
        if (r2 == 273) goto L12;
        if (r2 == 819) goto L12;
        if (r2 == 546) goto L12;
        return false;
    }

    private void setPressViewHotSpot(MotionEvent r3, View r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.getBackground() == null) goto L8;
        r4.getBackground().setHotspot(r3.getRawX(), r3.getY() - r4.getY());
        return;
    }

    public boolean inRangeOfView(View r7, MotionEvent r8) {
        int[] r0 = new int[2];
        if (r7 != null) goto L5;
    L17:
        return false;
    L5:
        if (r7.isShown() == false) goto L17;
        r7.getLocationOnScreen(r0);
        int r2 = r0[0];
        int r1 = r0[1];
        if (r8.getRawX() < r2) goto L17;
        if (r8.getRawX() > (r2 + r7.getWidth())) goto L17;
        if (r8.getRawY() < r1) goto L17;
        if (r8.getRawY() > (r1 + r7.getHeight())) goto L17;
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean onInterceptTouchEvent(RecyclerView r4, MotionEvent r5) {
        RecyclerView r0 = this.recyclerView;
        if (r0 != null) goto L6;
        this.recyclerView = r4;
        this.baseQuickAdapter = (BaseQuickAdapter) r4.getAdapter();
        q r6 = new q(this.recyclerView.getContext(), new ItemTouchHelperGestureListener(this, this.recyclerView));
    L5:
        this.mGestureDetector = r6;
    L9:
        if (this.mGestureDetector.a(r5) == false) goto L11;
    L22:
        return false;
    L11:
        if (r5.getActionMasked() != 1) goto L22;
        if (this.mIsShowPress == false) goto L22;
        View r7 = this.mPressedView;
        if (r7 == null) goto L21;
        BaseViewHolder r8 = (BaseViewHolder) this.recyclerView.getChildViewHolder(r7);
        if (r8 != null) goto L19;
    L20:
        this.mPressedView.setPressed(false);
        goto L21
    L19:
        if (isHeaderOrFooterView(r8.getItemViewType()) == false) goto L20;
    L21:
        this.mIsShowPress = false;
        this.mIsPrepressed = false;
        goto L22
    L6:
        if (r0 == r4) goto L9;
        this.recyclerView = r4;
        this.baseQuickAdapter = (BaseQuickAdapter) r4.getAdapter();
        r6 = new q(this.recyclerView.getContext(), new ItemTouchHelperGestureListener(this, this.recyclerView));
        goto L5
    }

    public abstract void onItemChildClick(BaseQuickAdapter r1, View r2, int r3);

    public abstract void onItemChildLongClick(BaseQuickAdapter r1, View r2, int r3);

    public abstract void onItemClick(BaseQuickAdapter r1, View r2, int r3);

    public abstract void onItemLongClick(BaseQuickAdapter r1, View r2, int r3);

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onRequestDisallowInterceptTouchEvent(boolean r1) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void onTouchEvent(RecyclerView r1, MotionEvent r2) {
        this.mGestureDetector.a(r2);
    }
}
