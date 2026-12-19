package com.yy.hiyo.channel.plugins.radio.end;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends YYConstraintLayout implements com.yy.hiyo.mvp.base.g, com.yy.hiyo.channel.cbase.context.pagelifecycle.d {

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final List<RoomTabItem> f;

    @Nullable
    private RadioLiveEndPresenter g;

    @Nullable
    private ObjectAnimator h;
    private int i;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.databinding.c j;

    public static final class a implements com.yy.hiyo.channel.plugins.radio.end.a {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.end.a
        public void a(@NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "cid");
            RadioLiveEndPresenter r0 = f.y3(this.a);
            if (r0 == null) goto L11;
            e0 r1 = r0.getChannel();
            if (r1 == null) goto L11;
            EnterParam r2 = r1.v();
            if (r2 == null) goto L11;
            Object r3 = r2.getExtra("from_radio_video", Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(r3, "it.getExtra(EnterKey.FROM_RADIO_VIDEO, false)");
            boolean r4 = ((Boolean) r3).booleanValue();
            if (r2.entry != 24) goto L12;
            r4 = true;
        L12:
            Message r5 = Message.obtain();
            r5.what = com.yy.appbase.a.d.f;
            r5.obj = EnterParam.of(r12).Z(75).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "6", null, 4, null)).o0("from_radio_video", Boolean.valueOf(r4)).V();
            v.r().v(r5);
            com.yy.hiyo.channel.cbase.channelhiido.f.a.Q(r12);
            return;
        L11:
            r4 = false;
            goto L12
        }
    }

    public static final class b extends RecyclerView.l {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if ((r4.getChildAdapterPosition(r3) % 2) != 0) goto L8;
            if (com.yy.base.utils.e0.i() == true) goto L10;
        L9:
            r2.right = w0.d(3.0f);
        L11:
            r2.bottom = w0.d(6.0f);
            return;
        L10:
            r2.left = w0.d(3.0f);
            goto L11
        L8:
            if (com.yy.base.utils.e0.i() == false) goto L10;
            goto L9
        }
    }

    public static final class c extends BaseItemBinder.ViewHolder<RoomTabItem> {

        @NotNull
        private final com.yy.hiyo.channel.plugins.radio.databinding.d b;

        public c(@NotNull com.yy.hiyo.channel.plugins.radio.databinding.d r2) {
            Intrinsics.checkNotNullParameter(r2, "binding");
            super(r2.b());
            this.b = r2;
        }

        private final boolean u(boolean r3) {
            YYImageView r0 = this.b.d;
            if (r3 == false) goto L5;
            int r1 = 0;
        L6:
            r0.setVisibility(r1);
            return !r3;
        L5:
            r1 = 8;
            goto L6
        }

        @NotNull
        public final com.yy.hiyo.channel.plugins.radio.databinding.d s() {
            return this.b;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(RoomTabItem r1) {
            t(r1);
        }

        public void t(@NotNull RoomTabItem r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            super.setData(r5);
            com.yy.base.imageloader.g.R(this.b.c, r5.url + x1.t(75, true), com.yy.appbase.ui.utils.b.a((int) r5.sex.longValue()));
            this.b.g.setText(String.valueOf(r5.player_num));
            this.b.f.setText(r5.name);
            this.b.h.setText(r5.content_tag_name);
            Boolean r0 = r5.mic_connected;
            Intrinsics.checkNotNullExpressionValue(r0, "data.mic_connected");
            if (u(r0.booleanValue()) == true) goto L6;
            com.yy.base.imageloader.g.Q(this.b.b, r5.owner_country);
            return;
        }
    }

    public static final class d extends BaseItemBinder<RoomTabItem, c> {
        private final int b;

        @NotNull
        private final com.yy.hiyo.channel.plugins.radio.end.a c;

        public d(int r2, @NotNull com.yy.hiyo.channel.plugins.radio.end.a r3) {
            Intrinsics.checkNotNullParameter(r3, "listener");
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void q(RoomTabItem r0, d r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(RoomTabItem r0, d r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "$item");
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (TextUtils.isEmpty(r0.id) == true) goto L6;
            com.yy.hiyo.channel.plugins.radio.end.a r3 = r1.c;
            String r4 = r0.id;
            Intrinsics.checkNotNullExpressionValue(r4, "item.id");
            r3.a(r4);
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((c) r1, (RoomTabItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, RoomTabItem r2) {
            r((c) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull c r3, @NotNull final RoomTabItem r4) {
            Intrinsics.checkNotNullParameter(r3, "holder");
            Intrinsics.checkNotNullParameter(r4, "item");
            super.l(r3, r4);
            r3.s().g.setTypeface(FontUtils.b(FontUtils.FontType.HagoNumber));
            r3.s().f.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
            r3.itemView.setOnClickListener(new g(r4, this));
        }

        @NotNull
        protected c t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            com.yy.hiyo.channel.plugins.radio.databinding.d r5 = com.yy.hiyo.channel.plugins.radio.databinding.d.c(r3, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
            int r6 = (this.b - w0.d(36.0f)) / 2;
            r5.b().setLayoutParams(new ViewGroup.LayoutParams(r6, r6));
            return new c(r5);
        }
    }

    public static final class e implements Animator.AnimatorListener {
        final /* synthetic */ f a;

        e(f r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.setFollowBtnVisible(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.setFollowBtnVisible(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public f(@Nullable Context r7) {
        super(r7);
        this.d = new me.drakeet.multitype.f();
        this.f = new ArrayList();
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.databinding.c r0 = com.yy.hiyo.channel.plugins.radio.databinding.c.b(r2, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Cha…oEndPageBinding::inflate)");
        this.j = r0;
        setBackgroundResource(R.drawable.icon_end_page_new_bg);
        setFocusable(true);
        setClickable(true);
        this.i = w0.j(com.yy.base.g.b);
        GridLayoutManager r3 = new GridLayoutManager(r7, 2);
        this.d.w(RoomTabItem.class, new d(this.i, new a(this)));
        this.d.y(this.f);
        YYRecyclerView r8 = r0.k;
        r8.setLayoutManager(r3);
        r8.addItemDecoration(new b());
        r8.setAdapter(this.d);
        r0.b.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.end.c(this));
        r0.n.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.end.d(this));
        r0.h.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.end.e(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r4 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.radio.databinding.c.b(r4, this);
        goto L7
    }

    private final void C3(boolean r3) {
        YYConstraintLayout r0 = this.j.o;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        if (r3 == false) goto L11;
        int r4 = 0;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = 0;
    L9:
        r2.k = r4;
        YYConstraintLayout r5 = this.j.o;
        if (r5 == null) goto L22;
        r5.setLayoutParams(r2);
        return;
    L22:
        return;
    L11:
        if (StatusBarManager.INSTANCE.isTranslucent() == true) goto L13;
    L15:
        int r6 = w0.d(31.0f);
    L16:
        ((ViewGroup.MarginLayoutParams) r2).topMargin = r6;
        r4 = -1;
        goto L9
    L13:
        if ((getContext() instanceof Activity) == false) goto L15;
        r6 = w0.d(31.0f) + SystemUtils.m(getContext());
        goto L16
    L5:
        r1 = null;
        goto L6
    }

    private final void M3() {
        this.j.n.clearAnimation();
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.j.n, "alpha", new float[]{1.0f, 0.0f});
        r0.setDuration(500);
        r0.addListener(new e(this));
        r0.start();
    }

    public static /* synthetic */ void r3(f r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(f r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void t3(f r0, View r1) {
        w3(r0, r1);
    }

    private static final void u3(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        RadioLiveEndPresenter r2 = r0.g;
        if (r2 == null) goto L6;
        r2.sf();
        return;
    }

    private static final void v3(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        RadioLiveEndPresenter r2 = r0.g;
        if (r2 == null) goto L6;
        r2.tf();
        return;
    }

    private static final void w3(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        RadioLiveEndPresenter r2 = r0.g;
        if (r2 == null) goto L6;
        r2.rf();
        return;
    }

    public static final /* synthetic */ RadioLiveEndPresenter y3(f r0) {
        return r0.g;
    }

    public void B3(long r3, @Nullable String r5, int r6, @Nullable String r7) {
        if (TextUtils.isEmpty(r7) == true) goto L5;
        this.j.p.setText(r7);
    L5:
        if (r5 != null) goto L7;
        return;
    L7:
        HeadFrameImageView r8 = this.j.h;
        if (r8 == null) goto L14;
        r8.setTag(Long.valueOf(r3));
        if (Intrinsics.c(r5, r8.getTag(R.id.lcrlp_logo)) == false) goto L12;
        return;
    L12:
        int r4 = com.yy.appbase.ui.utils.b.a(r6);
        com.yy.base.imageloader.g.s0(r8.getCircleImageView(), r5 + x1.s(75)).q(x0.e(r4)).h(r4).m();
        r8.setTag(R.id.lcrlp_logo, r5);
        com.yy.weight.press.c.c(r8.getCircleImageView(), 1.0f);
        return;
    }

    public void D3(boolean r3) {
        ObjectAnimator r0 = this.h;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.end();
        this.j.d.setImageResource(R.drawable.icon_radio_follow);
    L5:
        if (r3 == false) goto L8;
        M3();
        return;
    }

    public void H3() {
        this.j.d.setImageResource(R.drawable.icon_radio_following);
        if (this.h != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.j.d, "rotation", new float[]{360.0f});
        this.h = r0;
        Intrinsics.e(r0);
        r0.setRepeatCount(-1);
    L5:
        ObjectAnimator r1 = this.h;
        if (r1 == null) goto L9;
        r1.start();
        return;
    }

    public void J3() {
        setLoadingVisible(false);
        this.j.j.setVisibility(8);
        this.j.l.setVisibility(8);
        this.j.i.setVisibility(8);
        C3(true);
    }

    public final boolean K3() {
        if (this.f.size() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void L3(boolean r2) {
        this.g = null;
        if (r2 == false) goto L6;
        ec();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.f.clear();
        this.d.notifyDataSetChanged();
        k.E(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setFollowBtnVisible(boolean r3) {
        if (r3 == true) goto L4;
        this.j.n.setVisibility(4);
        return;
    L4:
        if (this.j.n.getVisibility() == 0) goto L6;
        this.j.n.clearAnimation();
        this.j.n.setAlpha(1.0f);
        this.j.n.setVisibility(0);
        com.yy.hiyo.channel.cbase.channelhiido.f.a.O();
    L6:
        D3(false);
    }

    public void setLoadingVisible(boolean r1) {
        if (r1 == false) goto L4;
        this.j.c.showLoading();
        return;
    L4:
        this.j.c.hideAllStatus();
    }

    public void setPresenter(@NotNull com.yy.hiyo.channel.plugins.radio.end.b r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        if ((r2 instanceof RadioLiveEndPresenter) == false) goto L6;
        this.g = (RadioLiveEndPresenter) r2;
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.channel.plugins.radio.end.b) r1);
    }

    public void setRecommendInfo(@Nullable List<RoomTabItem> r5) {
        StatusBarManager r0 = StatusBarManager.INSTANCE;
        if (r0.isTranslucent() == true) goto L5;
    L7:
        setLoadingVisible(false);
        if (r5 != null) goto L10;
    L13:
        J3();
        return;
    L10:
        if (r5.size() < 4) goto L13;
        this.j.j.setVisibility(0);
        this.j.l.setVisibility(0);
        this.j.i.setVisibility(0);
        this.f.clear();
        this.f.addAll(r5);
        this.d.notifyDataSetChanged();
        C3(false);
        com.yy.hiyo.channel.cbase.channelhiido.f.a.R();
        return;
    L5:
        if ((getContext() instanceof Activity) == false) goto L7;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r1, this.j.o);
        Context r2 = getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        r0.offsetView((Activity) r2, this.j.b);
        goto L7
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    public void z3(@Nullable String r3) {
        HeadFrameImageView r0 = this.j.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r0.setHeadFrame(null);
        return;
    L7:
        r0.setMaxSize(true);
        r0.setFrameWidthAndHeight(w0.d(80.0f));
        r0.Fc(r3, 0.9f);
    }
}
