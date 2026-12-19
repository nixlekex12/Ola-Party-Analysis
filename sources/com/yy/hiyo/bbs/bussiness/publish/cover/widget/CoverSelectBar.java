package com.yy.hiyo.bbs.bussiness.publish.cover.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.utils.a1;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class CoverSelectBar extends FrameLayout {
    private long a;
    private long b;
    private VideoFrameView c;
    private View d;
    private b f;
    private int g;

    class a implements View.OnTouchListener {
        final /* synthetic */ CoverSelectBar a;

        a(CoverSelectBar r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r7, MotionEvent r8) {
            if (r8.getAction() != 0) goto L5;
        L8:
            float r9 = r8.getX();
            if (r9 >= this.a.getPaddingLeft()) goto L12;
            r9 = this.a.getPaddingLeft();
        L12:
            if (r9 <= (CoverSelectBar.a(this.a) - this.a.getPaddingRight())) goto L14;
            r9 = CoverSelectBar.a(this.a) - this.a.getPaddingRight();
        L14:
            long r2 = Math.min(CoverSelectBar.d(this.a), Math.max(0, (long) (((r9 - this.a.getPaddingLeft()) / (CoverSelectBar.b(this.a) - (CoverSelectBar.c(this.a).getWidth() / 2))) * CoverSelectBar.d(this.a))));
            CoverSelectBar r10 = this.a;
            if (r8.getAction() == 1) goto L17;
            boolean r11 = true;
        L18:
            CoverSelectBar.e(r10, r2, true, r11);
        L19:
            return true;
        L17:
            r11 = false;
            goto L18
        L5:
            if (r8.getAction() == 2) goto L8;
            if (r8.getAction() != 1) goto L19;
            goto L8
        }
    }

    public interface b {
        void a(long r1, boolean r3, boolean r4);
    }

    public CoverSelectBar(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        g();
    }

    static /* synthetic */ int a(CoverSelectBar r0) {
        return r0.getViewWidth();
    }

    static /* synthetic */ int b(CoverSelectBar r0) {
        return r0.g;
    }

    static /* synthetic */ View c(CoverSelectBar r0) {
        return r0.d;
    }

    static /* synthetic */ long d(CoverSelectBar r2) {
        return r2.b;
    }

    static /* synthetic */ void e(CoverSelectBar r0, long r1, boolean r3, boolean r4) {
        r0.h(r1, r3, r4);
    }

    private void g() {
        View r0 = View.inflate(getContext(), R.layout.layout_cover_seek_bar, this);
        this.c = (VideoFrameView) r0.findViewById(R.id.canvas);
        this.d = r0.findViewById(R.id.thumb);
        setOnTouchListener(new a(this));
        int r1 = getResources().getDimensionPixelOffset(R.dimen.bbs_snapshot_video_cover_size);
        int r2 = (getViewWidth() - (((getViewWidth() - 1) / r1) * r1)) / 2;
        setPadding(r2, getPaddingTop(), r2, getPaddingBottom());
        this.g = (getViewWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private int getViewWidth() {
        int r0 = getWidth();
        if (r0 == 0) goto L5;
        return r0;
    L5:
        return a1.f().m();
    }

    private void h(long r4, boolean r6, boolean r7) {
        this.a = r4;
        int r0 = Math.round(((this.g - (this.d.getWidth() / 2)) * (r4 / this.b)) - (this.d.getWidth() / 2.0f));
        if (r0 >= 0) goto L6;
        r0 = 0;
    L6:
        if (r0 <= (this.g - this.d.getWidth())) goto L8;
        r0 = this.g - this.d.getWidth();
    L8:
        this.d.setX(r0 + getPaddingLeft());
        b r1 = this.f;
        if (r1 == null) goto L12;
        r1.a(r4, r6, r7);
        return;
    }

    public void f(List<String> r2) {
        this.c.setFrameFiles(r2);
    }

    public long getProgress() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.c.getChildCount() <= 0) goto L6;
        h(this.a, false, false);
        return;
    }

    public void setMax(long r1) {
        this.b = r1;
    }

    public void setOnSeekBarChangeListener(b r1) {
        this.f = r1;
    }

    public void setProgress(long r4) {
        if (this.a != r4) goto L5;
        return;
    L5:
        h(r4, false, false);
    }
}
