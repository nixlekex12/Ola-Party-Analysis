package com.yy.game.gamemodule.teamgame.teammatch.ui.component.normal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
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
public class NormalSeatView extends YYFrameLayout implements b, View.OnClickListener {
    private List<a> a;
    private b.a b;
    private int c;
    private FlexboxLayout d;
    private YYScrollView f;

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
        final /* synthetic */ NormalSeatView l;

        a(NormalSeatView r1, View r2, int r3) {
            this.l = r1;
            this.a = r3;
            this.b = r2;
            this.d = (CircleImageView) r2.findViewById(R.id.iv_avatar);
            this.c = (RecycleImageView) r2.findViewById(R.id.iv_cover);
            this.e = r2.findViewById(R.id.iv_flag);
            this.f = (TextView) r2.findViewById(R.id.tv_name);
        }

        private void g() {
            m.l("NormalSeatView", "matching animation stop, position = %d", new Object[]{Integer.valueOf(this.a)});
            Animation r0 = this.i;
            if (r0 == null) goto L5;
            r0.cancel();
        L5:
            this.c.setVisibility(8);
        }

        public void a(boolean r1) {
            this.k = r1;
        }

        public void b(boolean r2) {
            if (r2 == false) goto L4;
            TextView r3 = this.f;
            int r0 = 0;
        L5:
            r3.setVisibility(r0);
            return;
        L4:
            r3 = this.f;
            r0 = 8;
            goto L5
        }

        public void c(int r2, View.OnClickListener r3) {
            this.b.setTag(Integer.valueOf(r2));
            this.b.setOnClickListener(r3);
        }

        public void d(UserInfoKS r5) {
            g();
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

        public void e() {
            if (this.j != 1) goto L5;
            return;
        L5:
            this.e.setVisibility(8);
            this.d.setBorderWidth(0);
            this.d.setImageResource(R.drawable.img_empty_seat);
            this.f.setText("");
            this.j = 1;
        }

        public void f() {
            if (this.j != 0) goto L5;
            return;
        L5:
            g();
            this.c.setVisibility(8);
            this.e.setVisibility(8);
            this.d.setBorderWidth(0);
            this.d.setImageResource(R.drawable.img_empty_seat);
            this.f.setText("");
            this.j = 0;
        }
    }

    public NormalSeatView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NormalSeatView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
        init();
    }

    private void init() {
        YYScrollView r0 = new YYScrollView(getContext());
        this.f = r0;
        r0.setVerticalFadingEdgeEnabled(true);
        this.f.setFadingEdgeLength(w0.d(40.0f));
        this.f.setVerticalScrollBarEnabled(false);
        this.f.setOverScrollMode(2);
        FrameLayout.LayoutParams r1 = new FrameLayout.LayoutParams(-1, -2);
        r1.gravity = 16;
        addView(this.f, r1);
        FlexboxLayout r2 = new FlexboxLayout(getContext());
        this.d = r2;
        r2.setFlexWrap(1);
        this.d.setJustifyContent(2);
        this.f.addView(this.d, -1, -2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public int getSeatItemWidth() {
        return this.c;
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
        b.a r0 = this.b;
        if (r0 == null) goto L9;
        r0.U1(r3.intValue());
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setNameShow(boolean r3) {
        Iterator<a> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b(r3);
        goto L4
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setSeatMatching(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 >= this.a.size()) goto L9;
        this.a.get(r2).e();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setSeatNone(int r2) {
        if (r2 >= 0) goto L4;
        return;
    L4:
        if (r2 >= this.a.size()) goto L9;
        this.a.get(r2).f();
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void setUiCallback(b.a r1) {
        this.b = r1;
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
        if (r2 >= this.a.size()) goto L9;
        this.a.get(r2).d(r3);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b
    public void x5(int r6, int r7) {
        this.d.removeAllViews();
        this.a.clear();
        LayoutInflater r8 = LayoutInflater.from(getContext());
        int r1 = 0;
    L3:
        if (r1 >= r6) goto L9;
        View r2 = r8.inflate(R.layout.view_seat, this, false);
        a r3 = new a(this, r2, r1);
        this.d.addView(r2);
        this.a.add(r3);
        r3.c(r1, this);
        if (r1 != 0) goto L7;
        boolean r4 = true;
    L8:
        r3.a(r4);
        r3.f();
        r1 = r1 + 1;
        goto L3
    L7:
        r4 = false;
        goto L8
    L9:
        this.c = x0.d(R.dimen.big_seat_item_width);
    }
}
