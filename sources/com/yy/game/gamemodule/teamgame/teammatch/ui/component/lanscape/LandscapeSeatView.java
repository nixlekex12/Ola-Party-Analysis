package com.yy.game.gamemodule.teamgame.teammatch.ui.component.lanscape;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.gamemodule.teamgame.teammatch.ui.base.b;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class LandscapeSeatView extends YYFrameLayout implements b, View.OnClickListener {
    private FlexboxLayout a;
    private YYScrollView b;
    private List<a> c;
    private b.a d;
    private int f;

    class a {
        private int a;
        private View b;
        private RecycleImageView c;
        private CircleImageView d;
        private View e;
        private TextView f;
        private String g;
        private String h;
        private Animation i;
        private int j;
        private boolean k;
        final /* synthetic */ LandscapeSeatView l;

        a(LandscapeSeatView r1, View r2, int r3) {
            this.l = r1;
            this.a = r3;
            this.b = r2;
            this.d = (CircleImageView) r2.findViewById(R.id.iv_avatar);
            this.c = (RecycleImageView) r2.findViewById(R.id.iv_cover);
            this.e = r2.findViewById(R.id.iv_flag);
            this.f = (TextView) r2.findViewById(R.id.tv_name);
        }

        static /* synthetic */ CircleImageView a(a r0) {
            return r0.d;
        }

        static /* synthetic */ TextView b(a r0) {
            return r0.f;
        }

        static /* synthetic */ View c(a r0) {
            return r0.b;
        }

        private void j() {
            m.l("NormalSeatView", "matching animation stop, position = %d", new Object[]{Integer.valueOf(this.a)});
            Animation r0 = this.i;
            if (r0 == null) goto L5;
            r0.cancel();
        L5:
            this.c.setVisibility(8);
        }

        public void d(boolean r1) {
            this.k = r1;
        }

        public void e(boolean r2) {
            if (r2 == false) goto L4;
            TextView r3 = this.f;
            int r0 = 0;
        L5:
            r3.setVisibility(r0);
            return;
        L4:
            r3 = this.f;
            r0 = 4;
            goto L5
        }

        public void f(int r2, View.OnClickListener r3) {
            this.b.setTag(Integer.valueOf(r2));
            this.b.setOnClickListener(r3);
        }

        public void g(UserInfoKS r5) {
            j();
            this.c.setVisibility(8);
            if (r5 == null) goto L5;
            String r2 = r5.avatar;
        L6:
            this.g = r2;
            if (r5 == null) goto L9;
            String r3 = r5.nick;
        L10:
            this.h = r3;
            this.d.setBorderWidth(w0.d(3.0f));
            String r0 = "" + this.g + x1.s(75);
            CircleImageView r4 = this.d;
            if (r5 == null) goto L13;
            int r6 = r5.sex;
        L14:
            g.R(r4, r0, com.yy.appbase.ui.utils.b.a(r6));
            if (this.k == false) goto L17;
            this.d.setBorderColor(-16126);
            this.e.setVisibility(0);
        L18:
            this.f.setText(this.h);
            this.j = 2;
            return;
        L17:
            this.d.setBorderColor(-1);
            this.e.setVisibility(8);
            goto L18
        L13:
            r6 = 0;
            goto L14
        L9:
            r3 = "";
            goto L10
        L5:
            r2 = "";
            goto L6
        }

        public void h() {
            if (this.j != 1) goto L5;
            return;
        L5:
            this.e.setVisibility(8);
            this.d.setBorderWidth(0);
            this.d.setImageResource(R.drawable.img_empty_seat);
            this.f.setText("");
            this.j = 1;
        }

        public void i() {
            if (this.j != 0) goto L5;
            return;
        L5:
            j();
            this.c.setVisibility(8);
            this.e.setVisibility(8);
            this.d.setBorderWidth(0);
            this.d.setImageResource(R.drawable.img_empty_seat);
            this.f.setText("");
            this.j = 0;
        }
    }

    public LandscapeSeatView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public LandscapeSeatView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.c = new ArrayList();
        init();
    }

    private void init() {
        YYScrollView r0 = new YYScrollView(getContext());
        this.b = r0;
        r0.setVerticalFadingEdgeEnabled(true);
        this.b.setFadingEdgeLength(w0.d(20.0f));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setOverScrollMode(2);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -2);
        r1.gravity = 17;
        addView(this.b, r1);
        FlexboxLayout r2 = new FlexboxLayout(getContext());
        this.a = r2;
        r2.setFlexWrap(1);
        this.a.setJustifyContent(2);
        this.b.addView(this.a, -1, -2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public int getSeatItemWidth() {
        return this.f;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        Integer r3 = (Integer) r2.getTag();
        if (r3 != null) goto L5;
        return;
    L5:
        b.a r0 = this.d;
        if (r0 == null) goto L9;
        r0.U1(r3.intValue());
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setNameShow(boolean r3) {
        Iterator<a> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().e(r3);
        goto L4
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setSeatMatching(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 >= this.c.size()) goto L9;
        this.c.get(r2).h();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setSeatNone(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 >= this.c.size()) goto L9;
        this.c.get(r2).i();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setUiCallback(b.a r1) {
        this.d = r1;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void tb(int r2, UserInfoKS r3) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 >= this.c.size()) goto L9;
        this.c.get(r2).g(r3);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void x5(int r9, int r10) {
        this.a.removeAllViews();
        this.c.clear();
        LayoutInflater r0 = LayoutInflater.from(getContext());
        int r1 = x0.d(R.dimen.landscape_seat_avatar_lr_margin);
        int r2 = x0.d(R.dimen.landscape_seat_name_lr_margin);
        int r3 = r1 * 2;
        int r11 = Math.min(w0.d(53.0f) + r3, r10);
        int r4 = r11 - r3;
        int r5 = r11 - (r2 * 2);
        int r6 = 0;
    L3:
        if (r6 >= r9) goto L9;
        View r7 = r0.inflate(R.layout.view_seat_landscape, this, false);
        a r8 = new a(this, r7, r6);
        this.a.addView(r7);
        ViewGroup.LayoutParams r12 = a.a(r8).getLayoutParams();
        r12.width = r4;
        r12.height = r4;
        a.b(r8).getLayoutParams().width = r5;
        ViewGroup.LayoutParams r13 = a.c(r8).getLayoutParams();
        r13.width = r11;
        r13.height = w0.d(34.0f) + r4;
        this.c.add(r8);
        r8.f(r6, this);
        if (r6 != 0) goto L7;
        boolean r14 = true;
    L8:
        r8.d(r14);
        r8.i();
        r6 = r6 + 1;
        goto L3
    L7:
        r14 = false;
        goto L8
    L9:
        this.f = r11;
    }
}
