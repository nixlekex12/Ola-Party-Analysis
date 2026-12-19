package com.yy.im.module.room.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.inner.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class b extends PagerAdapter {
    d[] h;
    Context i;
    private LinkedList<View> j;
    private Map<Integer, View> k;
    private InterfaceC2565b l;
    private long m;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ int a;
        final /* synthetic */ c b;
        final /* synthetic */ b c;

        a(b r1, int r2, c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            m.c("InteractiveFacePagerAdapter", "instantiateItem svga load error=%s", r4, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (this.a != 0) goto L10;
            c r2 = this.b;
            if (r2 == null) goto L11;
            SVGAImageView r3 = r2.a;
            if (r3 == null) goto L12;
            r3.A();
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.im.module.room.adapter.b$b, reason: collision with other inner class name */
    public interface InterfaceC2565b {
        void a(com.yy.im.module.room.data.a r1);
    }

    class c {
        SVGAImageView a;
        com.yy.im.module.room.data.a b;
        final /* synthetic */ b c;

        class a implements View.OnClickListener {
            final /* synthetic */ b a;
            final /* synthetic */ c b;

            a(c r1, b r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r5) {
                if ((System.currentTimeMillis() - b.b(this.b.c)) <= 1000) goto L8;
                b.c(this.b.c, System.currentTimeMillis());
                if (b.d(this.b.c) == null) goto L9;
                b.d(this.b.c).a(this.b.b);
                return;
            L9:
                return;
            }
        }

        c(b r2, View r3) {
            this.c = r2;
            SVGAImageView r4 = (SVGAImageView) r3.findViewById(R.id.svga_iv);
            this.a = r4;
            r4.setOnClickListener(new a(this, r2));
        }

        public void a(com.yy.im.module.room.data.a r1) {
            this.b = r1;
        }
    }

    public b(Context r1, d[] r2, InterfaceC2565b r3) {
        this.i = r1;
        this.h = r2;
        this.l = r3;
        this.j = new LinkedList();
        this.k = new HashMap();
    }

    static /* synthetic */ long b(b r2) {
        return r2.m;
    }

    static /* synthetic */ long c(b r0, long r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ InterfaceC2565b d(b r0) {
        return r0.l;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup r1, int r2, Object r3) {
        View r4 = (View) r3;
        r1.removeView(r4);
        this.j.add(r4);
        this.k.remove(Integer.valueOf(r2));
    }

    public void e(int r3) {
        View r0 = this.k.get(Integer.valueOf(r3));
        if (r0 == null) goto L5;
        ((c) r0.getTag()).a.A();
    L5:
        g(r3 - 1);
    }

    public void f() {
        Iterator<View> r0 = this.k.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        View r1 = r0.next();
        if (r1 == null) goto L4;
        ((c) r1.getTag()).a.I();
        goto L4
    }

    public void g(int r2) {
        View r3 = this.k.get(Integer.valueOf(r2));
        if (r3 == null) goto L6;
        ((c) r3.getTag()).a.I();
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup r7, int r8) {
        if (this.j.size() <= 0) goto L5;
        View r0 = this.j.removeFirst();
    L6:
        if (r0 != null) goto L8;
        r0 = LayoutInflater.from(this.i).inflate(R.layout.im_interactive_emoji_item, r7, false);
        c r1 = new c(this, r0);
        r0.setTag(r1);
    L9:
        r1.a(com.yy.im.module.room.data.b.c(this.h[r8]));
        DyResLoader.a.k(r1.a, this.h[r8], new a(this, r8, r1));
        r7.addView(r0);
        this.k.put(Integer.valueOf(r8), r0);
        return r0;
    L8:
        r1 = (c) r0.getTag();
        goto L9
    L5:
        r0 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View r1, Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
