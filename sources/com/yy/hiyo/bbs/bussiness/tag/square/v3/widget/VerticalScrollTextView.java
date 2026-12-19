package com.yy.hiyo.bbs.bussiness.tag.square.v3.widget;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class VerticalScrollTextView extends TextSwitcher implements ViewSwitcher.ViewFactory {
    private static Handler j;
    private float a;
    private int b;
    private int c;
    private int d;
    private b f;
    private Context g;
    private int h;
    private ArrayList<String> i;

    class a implements View.OnClickListener {
        final /* synthetic */ VerticalScrollTextView a;

        a(VerticalScrollTextView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (VerticalScrollTextView.a(this.a) != null) goto L5;
            return;
        L5:
            if (VerticalScrollTextView.b(this.a).size() > 0) goto L7;
            return;
        L7:
            if (VerticalScrollTextView.c(this.a) == (-1)) goto L12;
            VerticalScrollTextView.a(this.a).a(VerticalScrollTextView.c(this.a) % VerticalScrollTextView.b(this.a).size());
            return;
        }
    }

    public interface b {
        void a(int r1);
    }

    public VerticalScrollTextView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.a = 12.0f;
        this.b = 5;
        this.c = -1;
        this.d = 1;
        this.h = -1;
        this.g = r2;
        this.i = new ArrayList();
    }

    static /* synthetic */ b a(VerticalScrollTextView r0) {
        return r0.f;
    }

    static /* synthetic */ ArrayList b(VerticalScrollTextView r0) {
        return r0.i;
    }

    static /* synthetic */ int c(VerticalScrollTextView r0) {
        return r0.h;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        YYTextView r0 = new YYTextView(this.g);
        r0.setGravity(3);
        r0.setMaxLines(this.d);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setMaxEms(10);
        r0.setTextColor(this.c);
        r0.setTextSize(this.a);
        r0.setClickable(true);
        r0.setOnClickListener(new a(this));
        return r0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j = null;
    }

    public void setMaxLines(int r1) {
        this.d = r1;
    }
}
