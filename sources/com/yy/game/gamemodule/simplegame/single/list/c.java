package com.yy.game.gamemodule.simplegame.single.list;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.load.DecodeFormat;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.gamemodule.simplegame.single.list.data.SingleGameMiddleInfo;
import com.yy.game.gamemodule.simplegame.single.list.widget.SingleGameDescriptionItemView;
import com.yy.game.gamemodule.simplegame.single.list.widget.SingleGameMiddleView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class c extends PagerAdapter {
    private Context h;
    private List<SingleGameMiddleInfo> i;
    private LinkedList<View> j;
    private List<View> k;
    private a l;
    private int m;
    private View n;
    private int o;

    public interface a {
        void S0();

        void X0(String r1);

        void r0(String r1);
    }

    private class b implements View.OnClickListener, SingleGameMiddleView.b {
        String a;
        int b;
        String c;
        String d;
        a f;
        RecycleImageView g;
        View h;
        YYTextView i;
        CircleImageView j;
        ViewStub k;
        ViewStub l;
        YYTextView m;
        SingleGameDescriptionItemView n;
        SingleGameMiddleView o;
        YYImageView p;
        final /* synthetic */ c q;

        b(@NotNull c r1, View r2, a r3) {
            this.q = r1;
            this.c = "";
            this.d = "";
            this.f = r3;
            this.h = r2.findViewById(R.id.single_game_item_container);
            this.i = (YYTextView) r2.findViewById(R.id.single_game_item_game_name);
            this.j = (CircleImageView) r2.findViewById(R.id.single_game_item_circle);
            this.k = (ViewStub) r2.findViewById(R.id.single_game_item_stub_game_description);
            this.l = (ViewStub) r2.findViewById(R.id.single_game_item_stub_record);
            this.m = (YYTextView) r2.findViewById(R.id.single_game_item_best_history);
            this.g = (RecycleImageView) r2.findViewById(R.id.single_game_item_bg);
            this.p = (YYImageView) r2.findViewById(R.id.single_game_item_light);
        }

        private void g() {
            RotateAnimation r7 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            r7.setDuration(8000);
            r7.setFillAfter(true);
            r7.setInterpolator(new LinearInterpolator());
            r7.setRepeatMode(1);
            r7.setRepeatCount(-1);
            this.p.setAnimation(r7);
        }

        @Override // com.yy.game.gamemodule.simplegame.single.list.widget.SingleGameMiddleView.b
        public void a() {
            if (this.f == null) goto L8;
            String r0 = b();
            m.l("SingleGameListAdapter", "onSingleGameDailyEntranceClick game id %s", new Object[]{r0});
            if (TextUtils.isEmpty(r0) == true) goto L9;
            this.f.r0(r0);
            return;
        L9:
            return;
        }

        String b() {
            return this.a;
        }

        void c(String r1) {
            this.a = r1;
        }

        void d(String r1) {
            this.c = r1;
        }

        public void e(String r1) {
            this.d = r1;
        }

        void f(int r1) {
            this.b = r1;
        }

        void h(SingleGameMiddleInfo r8) {
            if (r8 != null) goto L4;
            return;
        L4:
            m.l("SingleGameListAdapter", "updateGameInfo middleInfo %s", new Object[]{r8.toString()});
            c(r8.gameId);
            d(r8.gameName);
            e(r8.circleIconUrl);
            this.h.setBackground(null);
            this.g.l(false);
            if (p1.k(r8.bgUrl, r8.tempBgUrl) == false) goto L10;
            Bitmap r1 = r8.tempBitmap;
            if (r1 == null) goto L9;
            m.l("SingleGameListAdapter", "use cache", new Object[0]);
            ImageData.Builder<Drawable> r2 = g.s0(this.g, null).q(new BitmapDrawable(r1));
        L12:
            r2.m();
            this.i.setTextSize(2, 19.0f);
            this.i.setText(r8.gameName);
            g.Q(this.j, r8.circleIconUrl);
            if (r8.havePlayed == true) goto L24;
            SingleGameMiddleView r3 = this.o;
            if (r3 == null) goto L18;
            r3.setVisibility(8);
        L18:
            if (this.n != null) goto L21;
            this.n = (SingleGameDescriptionItemView) this.k.inflate();
        L21:
            if (this.n.getVisibility() != 8) goto L23;
            this.n.setVisibility(0);
        L23:
            this.n.s(r8.gameName, r8.describeText);
        L35:
            if (r8.historyBest == 0) goto L37;
            this.m.setVisibility(0);
            this.m.setText(p1.p(x0.l(R.string.single_game_middle_page_best_history, new Object[]{String.valueOf(r8.historyBest)}), new Object[0]));
        L38:
            g();
            return;
        L37:
            this.m.setVisibility(8);
            goto L38
        L24:
            SingleGameDescriptionItemView r4 = this.n;
            if (r4 == null) goto L28;
            r4.setVisibility(8);
        L28:
            if (this.o != null) goto L31;
            SingleGameMiddleView r5 = (SingleGameMiddleView) this.l.inflate();
            this.o = r5;
            r5.setItemClickListener(this);
        L31:
            if (this.o.getVisibility() != 8) goto L33;
            this.o.setVisibility(0);
        L33:
            this.o.xc(r8);
            goto L35
        L9:
            m.l("SingleGameListAdapter", "not use cache", new Object[0]);
            ImageData.c r6 = g.s0(this.g, c.b(this.q, r8.bgUrl));
            ColorDrawable r7 = new ColorDrawable(r8.bgColor);
        L11:
            r2 = r6.q(r7).u(DecodeFormat.PREFER_ARGB_8888);
            goto L12
        L10:
            r6 = g.s0(this.g, c.b(this.q, r8.bgUrl));
            r7 = new ColorDrawable(r8.bgColor);
            goto L11
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            int r3 = r2.getId();
            if (r3 != R.id.single_game_item_back) goto L8;
            a r4 = this.f;
            if (r4 == null) goto L13;
            r4.S0();
            return;
        L13:
            return;
        L8:
            if (r3 != R.id.single_game_item_share) goto L15;
            a r5 = this.f;
            if (r5 == null) goto L16;
            r5.X0(this.a);
            return;
        L16:
            return;
        }
    }

    public c(Context r2, a r3) {
        this.i = new ArrayList();
        this.j = new LinkedList();
        this.k = new ArrayList();
        this.o = -1;
        this.h = r2;
        this.l = r3;
    }

    static /* synthetic */ String b(c r0, String r1) {
        return r0.h(r1);
    }

    private String h(String r5) {
        m.l("SingleGameListAdapter", "background url is: %s", new Object[]{r5});
        if (p1.E(r5) == false) goto L7;
        return null;
    L7:
        return r5 + x1.v(a1.f().m(), a1.f().e(), false);
    }

    @Nullable
    public SingleGameMiddleInfo c() {
        int r0 = e(this.m);
        if (r0 >= 0) goto L7;
        return null;
    L7:
        return this.i.get(r0);
    }

    public int d(String r5) {
        if (r.f(this.i) == true) goto L23;
        int r1 = 0;
        if (TextUtils.isEmpty(r5) == true) goto L17;
        int r0 = 0;
    L8:
        if (r0 >= this.i.size()) goto L17;
        SingleGameMiddleInfo r2 = this.i.get(r0);
        if (r2 == null) goto L16;
        if (TextUtils.isEmpty(r5) == true) goto L16;
        if (TextUtils.equals(r5, r2.gameId) == false) goto L16;
    L19:
        if (this.i.size() <= 1) goto L30;
        r1 = 400 - (400 % this.i.size());
    L30:
        return r1 + r0;
    L16:
        r0 = r0 + 1;
    L17:
        r0 = 0;
        goto L19
    L23:
        return -1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
        View r4 = (View) r3;
        r1.removeView(r4);
        this.j.add(r4);
        this.k.remove(r3);
    }

    public int e(int r2) {
        int r0 = this.i.size();
        if (r0 != 0) goto L6;
        return -1;
    L6:
        return r2 % r0;
    }

    @Nullable
    public SingleGameMiddleInfo f(int r2) {
        int r3 = e(r2);
        if (r3 >= 0) goto L7;
        return null;
    L7:
        return this.i.get(r3);
    }

    public void g(int r1) {
        this.o = r1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (this.i.size() <= 1) goto L6;
        return Math.max(this.i.size(), 1000);
    L6:
        return this.i.size();
    }

    public void i(List<SingleGameMiddleInfo> r2) {
        this.i = new ArrayList();
        this.j.clear();
        if (r2 == null) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
        j();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r4, int r5) {
        if (this.j.size() <= 0) goto L5;
        View r0 = this.j.pop();
    L6:
        if (r0 != null) goto L8;
        r0 = LayoutInflater.from(this.h).inflate(R.layout.layout_single_game_list_item, null);
        b r1 = new b(this, r0, this.l);
        r0.setTag(r1);
    L9:
        SingleGameMiddleInfo r2 = f(r5);
        if (r2 == null) goto L12;
        r1.h(r2);
        r1.f(r5);
    L12:
        this.k.add(r0);
        r4.addView(r0);
        return r0;
    L8:
        r1 = (b) r0.getTag();
        goto L9
    L5:
        r0 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }

    public void j() {
        List<View> r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.i == null) goto L39;
        Iterator<View> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L40;
        View r2 = r1.next();
        if (r2 == null) goto L8;
        if ((r2.getTag() instanceof b) == false) goto L8;
        b r3 = (b) r2.getTag();
        Iterator<SingleGameMiddleInfo> r4 = this.i.iterator();
    L15:
        if (r4.hasNext() == false) goto L8;
        SingleGameMiddleInfo r5 = r4.next();
        if (r5 == null) goto L15;
        if (TextUtils.isEmpty(r5.gameId) == true) goto L15;
        if (TextUtils.equals(r5.gameId, r3.a) == false) goto L15;
        r3.h(r5);
        goto L8
    L40:
        return;
    }

    public void onPageSelected(int r7) {
        this.m = r7;
        this.n = null;
        SingleGameMiddleInfo r0 = c();
        if (r0 != null) goto L5;
    L18:
        m.d("SingleGameListAdapter", "[onPageSelected] can not find game in: %d", new Object[]{Integer.valueOf(r7)});
        return;
    L5:
        if (TextUtils.isEmpty(r0.gameId) == true) goto L18;
        Iterator<View> r1 = this.k.iterator();
    L8:
        if (r1.hasNext() == false) goto L31;
        View r2 = r1.next();
        if (r2 == null) goto L8;
        b r3 = (b) r2.getTag();
        if (r3 == null) goto L8;
        if (TextUtils.equals(r3.a, r0.gameId) == false) goto L8;
        if (r3.b != r7) goto L8;
        this.n = r2;
        return;
    }
}
