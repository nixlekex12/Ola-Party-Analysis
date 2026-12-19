package com.yy.hiyo.channel.module.main.game;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k extends YYConstraintLayout implements View.OnTouchListener {

    @NotNull
    public static final a q = null;

    @NotNull
    private final j d;

    @NotNull
    private final com.yy.hiyo.channel.databinding.l f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private long o;

    @NotNull
    private final me.drakeet.multitype.f p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder.ViewHolder<BaseImMsg> {

        @NotNull
        private final CircleImageView b;

        @NotNull
        private final YYTextView c;

        public b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            super(r3);
            View r0 = r3.findViewById(R.id.iv_avatar);
            Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_avatar)");
            this.b = (CircleImageView) r0;
            View r4 = r3.findViewById(R.id.tv_text);
            Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_text)");
            this.c = (YYTextView) r4;
        }

        public void s(@NotNull BaseImMsg r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            super.setData(r4);
            com.yy.base.imageloader.g.Q(this.b, r4.getAvatarUrl() + x1.r());
            if ((r4 instanceof PureTextMsg) == false) goto L6;
            this.c.setText(((PureTextMsg) r4).getMsgText());
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(BaseImMsg r1) {
            s(r1);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class d extends BaseItemBinder<BaseImMsg, b> {
        d() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_float_msg_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ut.layout_float_msg_item)");
            return new b(r5);
        }
    }

    public static final class e extends RecyclerView.l {
        private final int a;

        e() {
            this.a = w0.d(2.5f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = this.a;
            r2.set(0, r6, 0, r6);
        }
    }

    static {
        q = new a(null);
    }

    public k(@NotNull Context r4, @NotNull j r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.l r7 = com.yy.hiyo.channel.databinding.l.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…inLayoutBinding::inflate)");
        this.f = r7;
        this.p = new me.drakeet.multitype.f();
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.databinding.l.c(r8, this, true);
        goto L7
    }

    private final void t3() {
        this.p.w(BaseImMsg.class, new d());
        this.f.h.setAdapter(this.p);
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        r0.setOrientation(1);
        this.f.h.setLayoutManager(r0);
        this.f.h.addItemDecoration(new e());
    }

    private final void u3() {
        setOnTouchListener(this);
        this.f.b.setAlpha(0.3f);
        t3();
    }

    @NotNull
    public final j getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View r6, @Nullable MotionEvent r7) {
        if (r7 == null) goto L4;
        Integer r8 = Integer.valueOf(r7.getAction());
    L6:
        if (r8 == null) goto L13;
        if (r8.intValue() != 0) goto L13;
        com.yy.base.logger.m.l("GameFloatWinView", "onTouch ACTION_DOWN", new Object[0]);
        this.g = (int) r7.getRawX();
        int r9 = (int) r7.getRawY();
        this.h = r9;
        this.m = this.g;
        this.n = r9;
        RecycleImageView r10 = this.f.b;
        float r11 = 1.0f;
    L11:
        r10.setAlpha(r11);
    L36:
        return false;
    L13:
        if (r8 == null) goto L25;
        if (r8.intValue() != 2) goto L25;
        this.i = (int) r7.getRawX();
        int r12 = (int) r7.getRawY();
        this.j = r12;
        int r13 = this.i - this.g;
        this.k = r13;
        this.l = r12 - this.h;
        if (Math.abs(r13) < 10) goto L20;
    L21:
        this.g = this.i;
        this.h = this.j;
        if ((getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L36;
        ViewGroup.LayoutParams r14 = getLayoutParams();
        Intrinsics.f(r14, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        int r1 = ((WindowManager.LayoutParams) r0).x + this.k;
        ((WindowManager.LayoutParams) r14).x = r1;
        ViewGroup.LayoutParams r15 = getLayoutParams();
        Intrinsics.f(r15, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        ViewGroup.LayoutParams r2 = getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        int r16 = ((WindowManager.LayoutParams) r2).y + this.l;
        ((WindowManager.LayoutParams) r15).y = r16;
        Object r17 = getContext().getSystemService("window");
        Intrinsics.f(r17, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) r17).updateViewLayout(this, getLayoutParams());
        goto L36
    L20:
        if (Math.abs(this.l) < 10) goto L36;
    L25:
        if (r8 == null) goto L36;
        if (r8.intValue() != 1) goto L36;
        com.yy.base.logger.m.l("GameFloatWinView", "onTouch ACTION_UP", new Object[0]);
        if (Math.abs(((int) r7.getRawX()) - this.m) < 10) goto L32;
    L34:
        w3();
    L35:
        r10 = this.f.b;
        r11 = 0.3f;
        goto L11
    L32:
        if (Math.abs(((int) r7.getRawY()) - this.n) >= 10) goto L34;
        this.d.a(this);
        goto L35
    L4:
        r8 = null;
        goto L6
    }

    public final void r3(@NotNull com.yy.base.event.kvo.list.a<BaseImMsg> r2) {
        Intrinsics.checkNotNullParameter(r2, "msgList");
        this.p.y(r2);
        NoTouchMaxHeightRecyclerView r3 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.msgList");
        com.yy.weight.extensions.k.Y(r3);
    }

    public final void s3() {
        this.p.s().clear();
        this.p.notifyDataSetChanged();
    }

    public final void setMicStatus(long r5) {
        this.o = r5;
        RecycleImageView r0 = this.f.b;
        if (r5 != (-1)) goto L5;
        int r6 = 8;
    L6:
        r0.setVisibility(r6);
        long r7 = this.o;
        if (r7 != (-1)) goto L10;
        return;
    L10:
        if (e0.e(r7) == false) goto L14;
        RecycleImageView r8 = this.f.b;
        int r9 = R.drawable.icon_float_ball_mic_mute;
    L12:
        com.yy.base.imageloader.g.P(r8, r9);
        return;
    L14:
        if (e0.f(this.o) == false) goto L17;
        r8 = this.f.b;
        r9 = R.drawable.icon_float_ball_mic_open;
        goto L12
    L17:
        if (e0.d(this.o) == false) goto L20;
        r8 = this.f.b;
        r9 = R.drawable.icon_float_ball_mic_close;
        goto L12
    L20:
        return;
    L5:
        r6 = 0;
        goto L6
    }

    public final void setOnlineNum(long r3) {
        CircleImageView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mask");
        com.yy.weight.extensions.k.Y(r0);
        this.f.i.setText(String.valueOf(r3));
        YYTextView r4 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvOnline");
        com.yy.weight.extensions.k.Y(r4);
        RecycleImageView r5 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.iconOnline");
        com.yy.weight.extensions.k.Y(r5);
    }

    public final void v3(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (((com.yy.base.event.kvo.list.a) r4.o()) == null) goto L21;
        KvoListHelper.a r0 = KvoListHelper.a(r4);
        KvoListHelper.KvoListChangeType r5 = KvoListHelper.b(r4);
        int r6 = c.a[r5.ordinal()];
        if (r6 != 1) goto L7;
        this.p.notifyItemRangeInserted(r0.a, r0.b);
        this.f.h.smoothScrollToPosition(this.p.getItemCount() - 1);
        return;
    L7:
        if (r6 != 2) goto L9;
        this.p.notifyItemRangeChanged(r0.a, r0.b);
        return;
    L9:
        if (r6 != 3) goto L11;
        this.p.notifyItemRangeRemoved(r0.a, r0.b);
        return;
    L11:
        if (r6 != 4) goto L13;
        this.p.notifyDataSetChanged();
        return;
    L13:
        if (r6 != 5) goto L26;
        me.drakeet.multitype.f r7 = this.p;
        int r1 = r0.a;
        r7.notifyItemMoved(r1, r0.b + r1);
        return;
    L26:
        return;
    }

    public final void w3() {
        if ((getLayoutParams() instanceof WindowManager.LayoutParams) == false) goto L10;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        if ((((WindowManager.LayoutParams) r0).x + (getWidth() / 2)) <= (w0.j(com.yy.base.g.b) / 2)) goto L7;
        ViewGroup.LayoutParams r1 = getLayoutParams();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams r2 = (WindowManager.LayoutParams) r1;
        int r3 = (w0.j(com.yy.base.g.b) - getWidth()) - w0.d(5.0f);
    L8:
        r2.x = r3;
        Object r4 = getContext().getSystemService("window");
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) r4).updateViewLayout(this, getLayoutParams());
        ViewGroup.LayoutParams r5 = getLayoutParams();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        d1.w("key_game_float_win_pos_x", ((WindowManager.LayoutParams) r5).x);
        ViewGroup.LayoutParams r6 = getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        d1.w("key_game_float_win_pos_Y", ((WindowManager.LayoutParams) r6).y);
        return;
    L7:
        ViewGroup.LayoutParams r7 = getLayoutParams();
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        r2 = (WindowManager.LayoutParams) r7;
        r3 = w0.d(5.0f);
        goto L8
    }
}
