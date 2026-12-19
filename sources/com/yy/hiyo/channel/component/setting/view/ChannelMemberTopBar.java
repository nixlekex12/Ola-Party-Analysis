package com.yy.hiyo.channel.component.setting.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.databinding.n2;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class ChannelMemberTopBar extends YYRelativeLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final n2 a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private b c;
    private int d;

    @NotNull
    private String f;

    @NotNull
    private final Runnable g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void R(@NotNull String r1);

        void X();

        @Nullable
        DefaultWindow getCurWindow();

        void ma();

        void onBack();
    }

    public static final class c implements TextWatcher {
        final /* synthetic */ ChannelMemberTopBar a;

        c(ChannelMemberTopBar r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable r2) {
            Intrinsics.checkNotNullParameter(r2, "s");
            this.a.setQuery(h.f1(r2.toString()).toString());
            if (this.a.getQuery().length() <= 0) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L8;
            this.a.getBinding().f.c.setVisibility(0);
            this.a.f0();
        L9:
            ChannelMemberTopBar.Y(this.a);
            return;
        L8:
            this.a.getBinding().f.c.setVisibility(8);
            this.a.v0();
            goto L9
        L5:
            r3 = false;
            goto L6
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
        }
    }

    static {
        h = new a(null);
    }

    @JvmOverloads
    public ChannelMemberTopBar(@Nullable Context r7, @Nullable AttributeSet r8) {
        this(r7, r8, 0, 4, null);
    }

    @JvmOverloads
    public ChannelMemberTopBar(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        n2 r8 = n2.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …inding::inflate\n        )");
        this.a = r8;
        this.f = "";
        initView();
        this.g = new com.yy.hiyo.channel.component.setting.view.a(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = n2.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ ChannelMemberTopBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void S(ChannelMemberTopBar r0, View r1) {
        d0(r0, r1);
    }

    public static /* synthetic */ void T(ChannelMemberTopBar r0, View r1) {
        j0(r0, r1);
    }

    public static /* synthetic */ void U(ChannelMemberTopBar r0, View r1) {
        g0(r0, r1);
    }

    public static /* synthetic */ void V(ChannelMemberTopBar r0, View r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void W(ChannelMemberTopBar r0) {
        r0(r0);
    }

    public static /* synthetic */ void X(ChannelMemberTopBar r0, View r1) {
        h0(r0, r1);
    }

    public static final /* synthetic */ void Y(ChannelMemberTopBar r0) {
        r0.q0();
    }

    private final RecycleImageView c0() {
        RecycleImageView r0 = new RecycleImageView(getContext());
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r0.setImageDrawable(x0.e(R.drawable.bg_black_66));
        r0.setOnClickListener(new com.yy.hiyo.channel.component.setting.view.b(this));
        return r0;
    }

    private static final void d0(ChannelMemberTopBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    private static final void g0(ChannelMemberTopBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    private static final void h0(ChannelMemberTopBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.ma();
        return;
    }

    private static final void i0(ChannelMemberTopBar r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b0(1);
        r1.a.f.b.requestFocus();
        a0.d(r1.getContext(), r1.a.f.b);
        b r3 = r1.c;
        if (r3 == null) goto L6;
        r3.X();
        return;
    }

    private static final void j0(ChannelMemberTopBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.p0();
    }

    private final void k0(int r2) {
        if (r2 != 0) goto L4;
        m0();
        return;
    L4:
        if (r2 != 1) goto L10;
        n0();
        return;
    }

    private final void m0() {
        this.a.f.b().setVisibility(8);
        this.a.c.setVisibility(0);
        this.a.f.c.setVisibility(8);
        this.a.j.setVisibility(0);
        this.a.h.setVisibility(0);
        this.a.f.b.setText("");
        f0();
        this.f = "";
        a0.b(getContext(), this.a.f.b);
    }

    private final void n0() {
        this.a.f.b().setVisibility(0);
        this.a.c.setVisibility(8);
        this.a.j.setVisibility(8);
        this.a.h.setVisibility(8);
        v0();
    }

    private final void p0() {
        this.a.f.b.setText("");
    }

    private final void q0() {
        u.Y(this.g);
        u.X(this.g, 500);
    }

    private static final void r0(ChannelMemberTopBar r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        b r0 = r1.c;
        if (r0 == null) goto L6;
        r0.R(r1.f);
        return;
    }

    public void Z(boolean r5) {
        if (r5 == false) goto L4;
        this.a.h.setText(x0.l(R.string.title_channel_multi_delete, new Object[]{0}));
        YYTextView r6 = this.a.h;
        int r0 = R.color.color_ff4a6d;
    L5:
        r6.setTextColor(x0.b(r0));
        return;
    L4:
        this.a.h.setText(x0.k(R.string.title_channel_delete));
        r6 = this.a.h;
        r0 = R.color.color_0b0505;
        goto L5
    }

    public final void b0(int r2) {
        if (this.d == r2) goto L6;
        this.d = r2;
        k0(r2);
        return;
    }

    public final void f0() {
        RecycleImageView r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getParent() != null) goto L7;
        return;
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    L21:
        return;
    }

    @NotNull
    protected final n2 getBinding() {
        return this.a;
    }

    @Nullable
    public final b getCallback() {
        return this.c;
    }

    public final int getMode() {
        return this.d;
    }

    @NotNull
    public final String getQuery() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void initView() {
        this.a.b.setOnClickListener(new com.yy.hiyo.channel.component.setting.view.c(this));
        this.a.h.setOnClickListener(new d(this));
        this.a.f.b.addTextChangedListener(new c(this));
        this.a.k.setOnClickListener(new e(this));
        this.a.f.c.setOnClickListener(new f(this));
        this.a.c.setVisibility(0);
    }

    public final void o0() {
        this.a.k.performClick();
    }

    public final void setCallback(@Nullable b r1) {
        this.c = r1;
    }

    public final void setLeftTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a.j.setText(r2);
    }

    public final void setMode(int r1) {
        this.d = r1;
    }

    public final void setQuery(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void setRightBtn(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        this.a.h.setText(r2);
    }

    public final void setRightBtnVisible(boolean r2) {
        YYTextView r0 = this.a.h;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setSearchTip(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a.k.setText(r2);
    }

    public final void t0(int r2, int r3) {
        this.a.h.setBackgroundResource(r2);
        this.a.h.setTextColor(r3);
    }

    public final void u0(int r2, int r3, int r4, int r5) {
        this.a.h.setPadding(r2, r4, r3, r5);
    }

    public final void v0() {
        b r0 = this.c;
        if (r0 == null) goto L30;
        DefaultWindow r1 = r0.getCurWindow();
        if (r1 == null) goto L31;
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -1);
        YYRelativeLayout r3 = this.a.i;
        if (r3 == null) goto L9;
        int r4 = r3.getHeight();
    L10:
        r2.setMargins(0, r4, 0, 0);
        RecycleImageView r5 = this.b;
        if (r5 != null) goto L13;
    L23:
        RecycleImageView r6 = this.b;
        if (r6 != null) goto L26;
        r6 = c0();
    L26:
        this.b = r6;
        r1.getBarLayer().addView(this.b, r2);
        return;
    L13:
        if (r5.getParent() == null) goto L23;
        if ((r5.getParent() instanceof ViewGroup) == false) goto L23;
        ViewParent r7 = r5.getParent();     // Catch: Exception -> L18
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r7).removeView(r5);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L23;
        throw e;
    L9:
        r4 = 0;
        goto L10
    L31:
        return;
    }
}
