package com.yy.game.module.gamemodeselect.adapter;

import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.ui.widget.l;
import com.yy.base.ani.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.widget.GameTagView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<d> {
    private static final com.yy.hiyo.dyres.inner.d o = null;
    private List<GameModeInfo> i;
    private c j;
    private boolean k;
    private boolean l;
    private GameModeInfo m;
    private View.OnClickListener n;

    /* JADX INFO: renamed from: com.yy.game.module.gamemodeselect.adapter.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0976a implements View.OnClickListener {
        final /* synthetic */ a a;

        ViewOnClickListenerC0976a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Integer r5 = (Integer) r4.getTag();
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.intValue() >= 0) goto L7;
            return;
        L7:
            if (r5.intValue() >= this.a.getItemCount()) goto L25;
            GameModeInfo r0 = (GameModeInfo) a.r(this.a).get(r5.intValue());
            if (r0.getStatus() != 2) goto L15;
            if (a.t(this.a) == null) goto L26;
            c r6 = a.t(this.a);
            int r1 = R.string.tips_game_full;
        L13:
            r6.Hw(x0.k(r1));
            return;
        L26:
            return;
        L15:
            if (r0.getStatus() != 1) goto L20;
            if (a.t(this.a) == null) goto L28;
            r6 = a.t(this.a);
            r1 = R.string.game_maintening;
            goto L13
        L28:
            return;
        L20:
            if (a.t(this.a) == null) goto L29;
            a.t(this.a).Qq(r5.intValue(), r0);
            return;
        L29:
            return;
        }
    }

    public static class b {
        private a a;

        private b() {
            this.a = new a(null);
        }

        /* synthetic */ b(ViewOnClickListenerC0976a r1) {
            this();
        }

        public a a() {
            return this.a;
        }

        public b b(List<GameModeInfo> r2) {
            a.r(this.a).clear();
            if (r2 == null) goto L5;
            a.r(this.a).addAll(r2);
        L5:
            return this;
        }

        public b c(boolean r2) {
            a.y(this.a, r2);
            return this;
        }

        public b d(c r2) {
            a.u(this.a, r2);
            return this;
        }

        public b e(GameModeInfo r2) {
            a.s(this.a, r2);
            return this;
        }

        public b f(boolean r2) {
            a.w(this.a, r2);
            return this;
        }
    }

    public interface c {
        void Hw(String r1);

        void Qq(int r1, GameModeInfo r2);
    }

    public class d extends RecyclerView.a0 {
        private View b;
        private TextView c;
        private TextView d;
        private View f;
        private GameTagView g;
        private RecycleImageView h;
        private SVGAImageView i;
        final /* synthetic */ a j;

        /* JADX INFO: renamed from: com.yy.game.module.gamemodeselect.adapter.a$d$a, reason: collision with other inner class name */
        class C0977a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ d a;

            C0977a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r1) {
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r1) {
                if (d.s(this.a) == null) goto L6;
                d.s(this.a).A();
                return;
            }
        }

        class b implements View.OnTouchListener {
            final /* synthetic */ d a;

            b(d r1) {
                this.a = r1;
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View r2, MotionEvent r3) {
                int r4 = r3.getAction();
                if (r4 != 0) goto L5;
                d.t(this.a, r2);
                return false;
            L5:
                if (r4 != 1) goto L7;
            L9:
                d.u(this.a, r2);
                return false;
            L7:
                if (r4 == 3) goto L9;
                return false;
            }
        }

        public d(a r1, View r2) {
            this.j = r1;
            super(r2);
            this.b = r2;
            if (r2 == null) goto L6;
            this.c = (TextView) r2.findViewById(R.id.werewolf_title);
            this.d = (TextView) r2.findViewById(R.id.tv_play);
            this.f = r2.findViewById(R.id.ll_selected_cover);
            this.h = (RecycleImageView) r2.findViewById(R.id.card_bg);
            this.g = (GameTagView) r2.findViewById(R.id.game_tag);
            this.i = (SVGAImageView) r2.findViewById(R.id.svga_guide);
            this.c.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
            this.d.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
            return;
        }

        private void A(boolean r4) {
            SVGAImageView r0 = this.i;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r4 == false) goto L7;
            r0.setVisibility(0);
            DyResLoader.a.k(this.i, com.yy.game.a.M, new C0977a(this));
            return;
        L7:
            r0.setVisibility(8);
        }

        private void B(View r11) {
            if (r11 != null) goto L4;
            return;
        L4:
            ScaleAnimation r9 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
            r9.setDuration(200);
            r9.setInterpolator(new DecelerateInterpolator(2.0f));
            r11.startAnimation(r9);
        }

        private void D(int r6, String r7) {
            this.g.setSize(-2, -2);
            this.g.setBackgroundResource(R.drawable.game_tag_top_right_big);
            this.g.setTextSize(13.0f);
            this.g.setPadding(w0.d(7.0f), w0.d(2.0f), w0.d(4.0f), w0.d(5.0f));
            if (r6 != 0) goto L6;
            this.g.setVisibility(8);
            return;
        L6:
            if (r6 != 3) goto L9;
            this.g.setVisibility(0);
            this.g.setText(R.string.home_game_new_tag);
            this.g.setContentBgColor(x0.b(R.color.home_game_new_tag));
            new l(this.itemView, R.id.game_new_tag_anim_stub, a.z()).e(true);
            return;
        L9:
            if (r6 != 2) goto L11;
            this.g.setVisibility(0);
            this.g.setContentBgColor(x0.b(R.color.home_game_fix_tag));
            this.g.setText(R.string.btn_full);
            return;
        L11:
            if (r6 != 1) goto L13;
            this.g.setVisibility(0);
            this.g.setText(R.string.home_game_fix_tag);
            this.g.setContentBgColor(x0.b(R.color.home_game_fix_tag));
            return;
        L13:
            this.g.setVisibility(0);
            this.g.setText(null);
            this.g.setSize(w0.d(37.0f), w0.d(21.0f));
            this.g.setBgUrl(r7);
            this.g.setPadding(0, 0, 0, 0);
        }

        static /* synthetic */ SVGAImageView s(d r0) {
            return r0.i;
        }

        static /* synthetic */ void t(d r0, View r1) {
            r0.v(r1);
        }

        static /* synthetic */ void u(d r0, View r1) {
            r0.w(r1);
        }

        private void v(View r4) {
            r4.setPivotX(r4.getMeasuredWidth() / 2);
            r4.setPivotY(r4.getMeasuredHeight() / 2);
            ObjectAnimator r0 = g.b(r4, "scaleX", new float[]{1.0f, 0.9f});
            ObjectAnimator r5 = g.b(r4, "scaleY", new float[]{1.0f, 0.9f});
            r0.setDuration(60);
            r5.setDuration(60);
            r0.start();
            r5.start();
        }

        private void w(View r8) {
            r8.setPivotX(r8.getMeasuredWidth() / 2);
            r8.setPivotY(r8.getMeasuredHeight() / 2);
            float r0 = r8.getScaleX();
            float r2 = r8.getScaleY();
            ObjectAnimator r3 = g.b(r8, "scaleX", new float[]{r0, 1.0f});
            ObjectAnimator r9 = g.b(r8, "scaleY", new float[]{r2, 1.0f});
            r3.setDuration(100);
            r9.setDuration(100);
            r3.start();
            r9.start();
        }

        private void x(int r3, int r4) {
            if (a.v(this.j) == true) goto L5;
        L12:
            A(false);
            return;
        L5:
            if (r4 == 2) goto L12;
            if (r4 == 1) goto L12;
            if (a.x(this.j) == false) goto L12;
            if (r3 != 1) goto L12;
            A(true);
        }

        public void C(int r5, GameModeInfo r6) {
            if (this.b != null) goto L5;
            return;
        L5:
            if (r6 != null) goto L7;
            return;
        L7:
            this.c.setText(r6.getName());
            this.d.setText(r6.getDesc());
            int r7 = w0.j(this.h.getContext()) - w0.d(30.0f);
            int r0 = w0.d(130.0f);
            RecycleImageView r1 = this.h;
            StringBuilder r2 = new StringBuilder();
            r2.append(r6.getCardImgUrl());
            int r3 = 0;
            r2.append(x1.v(r7, r0, false));
            com.yy.base.imageloader.g.Q(r1, r2.toString());
            int r8 = r6.getStatus();
            if (r8 == 0) goto L13;
            if (r8 == 3) goto L13;
            r3 = r8;
        L19:
            D(r3, r6.getTagUrl());
            x(r6.getGuideType(), r3);
            B(this.b);
            return;
        L13:
            if (a.v(this.j) == false) goto L19;
            if (a.x(this.j) == true) goto L19;
            if (r6.getGuideType() != 2) goto L19;
            r3 = 3;
            goto L19
        }

        public void y(int r2, View.OnClickListener r3) {
            this.b.setTag(Integer.valueOf(r2));
            this.b.setOnClickListener(r3);
            this.b.setOnTouchListener(new b(this));
        }

        public void z(boolean r2) {
            if (r2 == false) goto L4;
            View r3 = this.f;
            int r0 = 0;
        L5:
            r3.setVisibility(r0);
            return;
        L4:
            r3 = this.f;
            r0 = 8;
            goto L5
        }
    }

    static {
        o = com.yy.game.a.Q;
    }

    private a() {
        this.i = new ArrayList();
        this.k = false;
        this.l = false;
        this.n = new ViewOnClickListenerC0976a(this);
    }

    /* synthetic */ a(ViewOnClickListenerC0976a r1) {
        this();
    }

    public static b A() {
        return new b(null);
    }

    static /* synthetic */ List r(a r0) {
        return r0.i;
    }

    static /* synthetic */ GameModeInfo s(a r0, GameModeInfo r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ c t(a r0) {
        return r0.j;
    }

    static /* synthetic */ c u(a r0, c r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ boolean v(a r0) {
        return r0.k;
    }

    static /* synthetic */ boolean w(a r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ boolean x(a r0) {
        return r0.l;
    }

    static /* synthetic */ boolean y(a r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.dyres.inner.d z() {
        return o;
    }

    public void B(@NonNull d r3, int r4) {
        if (r4 >= 0) goto L4;
        return;
    L4:
        if (r4 >= getItemCount()) goto L18;
        GameModeInfo r0 = this.i.get(r4);
        if (r0 != null) goto L9;
        return;
    L9:
        r3.C(r4, r0);
        r3.y(r4, this.n);
        GameModeInfo r5 = this.m;
        if (r5 != null) goto L12;
    L14:
        boolean r6 = false;
    L15:
        r3.z(r6);
        return;
    L12:
        if (r5.equals(r0) == false) goto L14;
        r6 = true;
        goto L15
    }

    @NonNull
    public d C(@NonNull ViewGroup r3, int r4) {
        return new d(this, LayoutInflater.from(r3.getContext()).inflate(R.layout.layout_mode_select_card, r3, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        B((d) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return C(r1, r2);
    }
}
