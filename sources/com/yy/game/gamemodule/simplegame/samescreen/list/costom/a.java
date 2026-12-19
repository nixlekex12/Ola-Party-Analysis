package com.yy.game.gamemodule.simplegame.samescreen.list.costom;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.SameScreenGameBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a extends PagerAdapter {
    private Context h;
    private Map<Integer, CardView> i;
    private Map<Integer, View> j;
    private int k;
    private com.yy.game.gamemodule.simplegame.samescreen.list.a l;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.simplegame.samescreen.list.costom.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0917a implements View.OnClickListener {
        final /* synthetic */ SameScreenGameBean a;
        final /* synthetic */ a b;

        ViewOnClickListenerC0917a(a r1, SameScreenGameBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            a.b(this.b).NO(this.a.id);
        }
    }

    class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ a b;

        b(a r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.c(this.b, this.a.getMeasuredHeight());
        }
    }

    public a(Context r2, com.yy.game.gamemodule.simplegame.samescreen.list.a r3) {
        this.i = new HashMap();
        this.j = new HashMap();
        this.h = r2;
        this.l = r3;
    }

    static /* synthetic */ com.yy.game.gamemodule.simplegame.samescreen.list.a b(a r0) {
        return r0.l;
    }

    static /* synthetic */ int c(a r0, int r1) {
        r0.k = r1;
        return r1;
    }

    public CardView d(int r2) {
        return this.i.get(Integer.valueOf(r2));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup r1, int r2, Object r3) {
        r1.removeView((View) r3);
    }

    public void e(int r7, float r8) {
        View r9 = this.j.get(Integer.valueOf(r7));
        if (r9 == null) goto L21;
        double r0 = r8;
        if (r0 <= 0.95d) goto L9;
        r9.setVisibility(8);
        return;
    L9:
        if (r9.getVisibility() != 8) goto L12;
        r9.setVisibility(0);
    L12:
        if (r0 >= 0.1d) goto L14;
        r8 = 0.1f;
    L14:
        int r10 = (int) (this.k * (1.0f - r8));
        if ((r9.getLayoutParams() instanceof FrameLayout.LayoutParams) == false) goto L22;
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r9.getLayoutParams();
        if (r1 == null) goto L19;
        r1.height = r10;
    L19:
        r9.setLayoutParams(r1);
        return;
    L22:
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.l.HO().size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object r1) {
        return -1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup r9, int r10) {
        View r0 = LayoutInflater.from(this.h).inflate(R.layout.game_item_samescreen_select, r9, false);
        CardView r1 = (CardView) r0.findViewById(R.id.samescreen_item_container);
        View r3 = r0.findViewById(R.id.samescreen_download_mark);
        RecycleImageView r4 = (RecycleImageView) r0.findViewById(R.id.iv_samescreen_game);
        SameScreenGameBean r5 = this.l.HO().get(r10);
        g.K(r4, r5.iconUrl, R.drawable.game_samscreen_cover);
        r4.setOnClickListener(new ViewOnClickListenerC0917a(this, r5));
        r9.addView(r0);
        this.i.put(Integer.valueOf(r10), r1);
        this.j.put(Integer.valueOf(r10), r3);
        if (this.k != 0) goto L5;
        r3.post(new b(this, r0));
    L5:
        YYTextView r11 = (YYTextView) r0.findViewById(R.id.tv_maintain);
        FontUtils.d(r11, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        if (r5.isBetaTest == false) goto L10;
        r11.setVisibility(0);
        r11.setText(x0.k(R.string.tag_beta_test));
        int r12 = R.drawable.beta_a;
    L8:
        r11.setBackgroundResource(r12);
    L20:
        return r0;
    L10:
        if (r5.fixing == false) goto L12;
    L15:
        r11.setVisibility(0);
        if (r5.isFull == false) goto L18;
        int r13 = R.string.btn_full;
    L19:
        r11.setText(x0.k(r13));
        r12 = R.drawable.maintaining_a;
        goto L8
    L18:
        r13 = R.string.maintaining;
        goto L19
    L12:
        if (r5.isFull == true) goto L15;
        r11.setVisibility(4);
        goto L20
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View r1, Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
