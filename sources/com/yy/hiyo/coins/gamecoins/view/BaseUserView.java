package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseUserView extends YYFrameLayout {

    @Nullable
    private CircleImageView a;

    @Nullable
    private YYTextView b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private UserInfoKS g;

    @Nullable
    private Runnable h;
    private final int i;
    private int j;

    public BaseUserView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.i = 3;
        this.j = 3;
        LayoutInflater.from(r1).inflate(getViewConfig().a(), this);
        this.a = (CircleImageView) findViewById(R.id.iv_avatar);
        this.b = (YYTextView) findViewById(R.id.tv_name);
        this.c = (YYTextView) findViewById(R.id.tv_coins);
        this.d = (YYTextView) findViewById(R.id.tv_action);
        this.f = (YYTextView) findViewById(R.id.tv_count_down);
        this.h = new d(this);
    }

    public static /* synthetic */ void gc(BaseUserView r0) {
        hc(r0);
    }

    private static final void hc(BaseUserView r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        YYTextView r0 = r3.f;
        if (r0 == null) goto L10;
        int r1 = r3.j;
        if (r1 < 0) goto L10;
        if (r0 == null) goto L9;
        r0.setText(String.valueOf(r1));
    L9:
        com.yy.base.taskexecutor.u.Y(r3.h);
        com.yy.base.taskexecutor.u.X(r3.h, 1000);
        r3.j--;
        return;
    L10:
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.getService(com.yy.hiyo.game.service.e.class)).play("coinCountDownEnd");
    }

    @Nullable
    public final CircleImageView getAvatar() {
        return this.a;
    }

    public final int getCOUNT_DOWN_TIME() {
        return this.i;
    }

    @Nullable
    public final YYTextView getCoins() {
        return this.c;
    }

    public final int getCountDownCount() {
        return this.j;
    }

    @Nullable
    public final Runnable getCountDownTask() {
        return this.h;
    }

    @Nullable
    public final YYTextView getCountdown() {
        return this.f;
    }

    @Nullable
    public final YYTextView getDouble() {
        return this.d;
    }

    @Nullable
    public final YYTextView getName() {
        return this.b;
    }

    public final long getTargetUid() {
        UserInfoKS r0 = this.g;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0.uid;
    L6:
        return 0;
    }

    @NotNull
    public final View getUserAvatar() {
        CircleImageView r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    }

    @Nullable
    public final UserInfoKS getUserInfoKS() {
        return this.g;
    }

    @NotNull
    public abstract com.yy.hiyo.coins.gamecoins.bean.c getViewConfig();

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Nullable
    public Drawable jc(int r6) {
        if (r6 == 2) goto L15;
        if (r6 == 3) goto L6;
        int r4 = -1;
    L24:
        if (r4 != (-1)) goto L27;
        return null;
    L27:
        return x0.e(r4);
    L6:
        int r7 = getViewConfig().b();
        r4 = R.drawable.bg_coin_no_top;
        if (r7 == 0) goto L14;
        if (r7 == 1) goto L24;
        if (r7 == 2) goto L13;
        if (r7 != 3) goto L24;
        r4 = R.drawable.bg_coin_no_bottom;
        goto L24
    L13:
        r4 = R.drawable.bg_coin_no_right;
        goto L24
    L14:
        r4 = R.drawable.bg_coin_no_left;
        goto L24
    L15:
        int r8 = getViewConfig().b();
        r4 = R.drawable.bg_coin_top;
        if (r8 == 0) goto L23;
        if (r8 == 1) goto L24;
        if (r8 == 2) goto L22;
        if (r8 != 3) goto L24;
        r4 = R.drawable.bg_coin_bottom;
        goto L24
    L22:
        r4 = R.drawable.bg_coin_right;
        goto L24
    L23:
        r4 = R.drawable.bg_coin_left;
        goto L24
    }

    public void lc(@NotNull UserInfoKS r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "info");
        this.g = r2;
        com.yy.base.event.kvo.a.a(r2, this, "userAvatar");
        com.yy.base.event.kvo.a.a(r2, this, "userNick");
        YYTextView r4 = this.c;
        if (r4 == null) goto L6;
        r4.setText(String.valueOf(r3));
    L6:
        YYTextView r5 = this.f;
        if (r5 == null) goto L10;
        r5.setVisibility(4);
    L10:
        YYTextView r6 = this.d;
        if (r6 == null) goto L15;
        r6.setVisibility(4);
        return;
    }

    public void mc(int r6) {
        if (r6 == 0) goto L54;
        int r2 = 0;
        if (r6 != 1) goto L7;
        YYTextView r7 = this.f;
        if (r7 != null) goto L46;
    L49:
        YYTextView r8 = this.d;
        if (r8 == null) goto L53;
        r8.setVisibility(4);
    L53:
        this.j = this.i;
        com.yy.base.taskexecutor.u.W(this.h);
        return;
    L46:
        if (Intrinsics.c(getTag(), Long.valueOf(com.yy.appbase.account.b.n())) == false) goto L48;
        r2 = 4;
    L48:
        r7.setVisibility(r2);
        goto L49
    L7:
        if (r6 != 2) goto L9;
        YYTextView r1 = this.f;
        if (r1 == null) goto L30;
        r1.setVisibility(4);
    L30:
        YYTextView r0 = this.d;
        if (r0 == null) goto L34;
        r0.setVisibility(0);
    L34:
        com.yy.base.taskexecutor.u.Y(this.h);
        YYTextView r3 = this.d;
        if (r3 == null) goto L38;
        r3.setText(x0.k(R.string.btn_small_double));
    L38:
        Drawable r9 = jc(r6);
        YYTextView r4 = this.d;
        if (r4 == null) goto L68;
    L41:
        r4.setBackground(r9);
        return;
    L68:
        return;
    L9:
        if (r6 != 3) goto L66;
        YYTextView r5 = this.f;
        if (r5 == null) goto L15;
        r5.setVisibility(4);
    L15:
        YYTextView r10 = this.d;
        if (r10 == null) goto L19;
        r10.setVisibility(0);
    L19:
        com.yy.base.taskexecutor.u.Y(this.h);
        YYTextView r11 = this.d;
        if (r11 == null) goto L23;
        r11.setText(x0.k(R.string.btn_small_no_double));
    L23:
        r9 = jc(r6);
        r4 = this.d;
        if (r4 != null) goto L41;
        return;
    L66:
        return;
    L54:
        YYTextView r12 = this.f;
        if (r12 == null) goto L58;
        r12.setVisibility(4);
    L58:
        YYTextView r13 = this.d;
        if (r13 == null) goto L62;
        r13.setVisibility(4);
    L62:
        com.yy.base.taskexecutor.u.Y(this.h);
    }

    public final void setAvatar(@Nullable CircleImageView r1) {
        this.a = r1;
    }

    public final void setCoins(@Nullable YYTextView r1) {
        this.c = r1;
    }

    public final void setCountDownCount(int r1) {
        this.j = r1;
    }

    public final void setCountDownTask(@Nullable Runnable r1) {
        this.h = r1;
    }

    public final void setCountdown(@Nullable YYTextView r1) {
        this.f = r1;
    }

    public final void setDouble(@Nullable YYTextView r1) {
        this.d = r1;
    }

    public final void setName(@Nullable YYTextView r1) {
        this.b = r1;
    }

    public final void setUserInfoKS(@Nullable UserInfoKS r1) {
        this.g = r1;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public void userAvatar(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        CircleImageView r4 = this.a;
        UserInfoKS r0 = this.g;
        if (r0 == null) goto L5;
        String r1 = r0.avatar;
    L6:
        Intrinsics.e(r0);
        com.yy.base.imageloader.g.R(r4, r1, com.yy.appbase.ui.utils.b.a(r0.sex));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public void userNick(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        YYTextView r3 = this.b;
        if (r3 == null) goto L11;
        UserInfoKS r0 = this.g;
        if (r0 == null) goto L8;
        String r1 = r0.nick;
    L9:
        r3.setText(r1);
        return;
    L8:
        r1 = null;
        goto L9
    }
}
