package com.yy.hiyo.user.profile.userlevel;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.user.databinding.q;
import com.yy.weight.extensions.k;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.userlevel.AvatarFramework;
import net.ihago.rec.srv.userlevel.GetUserLevelInfoRes;
import net.ihago.rec.srv.userlevel.GetUserLevelStaticDataRes;
import net.ihago.rec.srv.userlevel.LevelNamePlate;
import net.ihago.rec.srv.userlevel.LevelProcess;
import net.ihago.rec.srv.userlevel.UserLevelBuffInfo;
import net.ihago.rec.srv.userlevel.UserLevelInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class j extends YYLinearLayout {

    @NotNull
    private final com.yy.hiyo.user.profile.userlevel.a a;

    @Nullable
    private String b;

    @Nullable
    private CountDownTimer c;

    @NotNull
    private final q d;

    public static final class a extends CountDownTimer {
        final /* synthetic */ j a;

        a(long r1, j r3, long r4) {
            this.a = r3;
            super(r1, r4);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            YYConstraintLayout r0 = j.z(this.a).d;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.boostContainer");
            k.E(r0);
            j.z(this.a).k.setThumb(null);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long r2) {
            j.z(this.a).t.setText(s1.f(r2));
        }
    }

    public static final class b implements j0 {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@NotNull List<Integer> r3) {
            Intrinsics.checkNotNullParameter(r3, "list");
            if (r.f(r3) == true) goto L12;
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L9;
            t r1 = (t) r0.U(t.class);
            if (r1 == null) goto L9;
            String r4 = r1.JD(r3.get(0).intValue());
        L10:
            j.z(this.a).u.setHeadFrame(r4);
            return;
        L9:
            r4 = null;
            goto L10
        }
    }

    public j(@NotNull Context r4, @NotNull com.yy.hiyo.user.profile.userlevel.a r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        q r8 = q.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…evelPageBinding::inflate)");
        this.d = r8;
        D();
        E();
        A();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = q.b(r9, this);
        goto L7
    }

    private final void A() {
        this.d.q.setRequestCallback(new g(this));
        this.d.k.setOnTouchListener(new h());
    }

    private static final void B(j r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.i();
    }

    private static final boolean C(View r0, MotionEvent r1) {
        return true;
    }

    private final void D() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setOrientation(1);
        setBackgroundColor(-1);
        showLoading();
    }

    private final void E() {
        SimpleTitleBar r0 = this.d.r;
        r0.setLeftTitle(x0.k(R.string.user_level_title));
        r0.C3(R.drawable.icon_nav_back, new i(this));
    }

    private static final void F(j r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private final void J() {
        YYScrollView r0 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.dataView");
        k.Y(r0);
        this.d.q.hideLoading();
        this.d.q.hideError();
    }

    private final void K(long r9) {
        CountDownTimer r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.c = new a(r9, this, s1.f.c(1)).start();
    }

    private final void L(List<AvatarFramework> r6) {
        this.d.b.removeAllViews();
        if (r6 == null) goto L8;
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L10;
        AvatarFramework r0 = (AvatarFramework) r7.next();
        View r1 = LayoutInflater.from(getContext()).inflate(R.layout.item_user_level_avatar, this.d.b, false);
        HeadFrameImageView r2 = (HeadFrameImageView) r1.findViewById(R.id.avatar);
        r2.setHeadFrame(r0.icon_url);
        com.yy.base.imageloader.g.Q(r2.getCircleImageView(), this.b);
        TextView r3 = (TextView) r1.findViewById(R.id.lv);
        f.a r4 = f.a;
        r3.setText(r4.g(r0.getting_level));
        TextView r5 = (TextView) r1.findViewById(R.id.deadline);
        Integer r8 = r0.valid_day;
        Intrinsics.checkNotNullExpressionValue(r8, "it.valid_day");
        r5.setText(r4.e(r8.intValue()));
        this.d.b.addView(r1);
        goto L6
    L10:
        return;
    }

    private final void M(UserLevelBuffInfo r6) {
        if (r6 != null) goto L5;
    L8:
        YYConstraintLayout r7 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.boostContainer");
        k.E(r7);
        this.d.k.setThumb(null);
        return;
    L5:
        if (r6.__isDefaultInstance() == true) goto L8;
        YYConstraintLayout r1 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.boostContainer");
        k.Y(r1);
        Double r2 = r6.times;
        Intrinsics.checkNotNullExpressionValue(r2, "buffInfo.times");
        String r0 = new BigDecimal(r2.doubleValue()).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString();
        this.d.s.setText(x0.l(R.string.user_level_boosting, new Object[]{r0}));
        Long r8 = r6.valid_remain_time;
        Intrinsics.checkNotNullExpressionValue(r8, "buffInfo.valid_remain_time");
        K(s1.f.c(r8.longValue()));
    }

    private final void O(GetUserLevelInfoRes r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        this.b = r7.user_levelinfo.avatar;
        com.yy.base.imageloader.g.Q(this.d.u.getCircleImageView(), this.b);
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((t) r0.U(t.class)).at(com.yy.appbase.account.b.n(), new b(this));
        YYTextView r1 = this.d.l;
        f.a r2 = f.a;
        UserLevelInfo r3 = r7.user_levelinfo;
        UserLevelBuffInfo r4 = null;
        if (r3 == null) goto L9;
        LevelNamePlate r5 = r3.level_nameplate;
        if (r5 == null) goto L9;
        Integer r6 = r5.level;
    L10:
        r1.setText(r2.g(r6));
        UserLevelInfo r8 = r7.user_levelinfo;
        if (r8 == null) goto L13;
        LevelProcess r9 = r8.level_process;
    L14:
        if (r9 == null) goto L18;
        Long r10 = r9.goal_score;
        if (r10 == null) goto L18;
        Integer r11 = Integer.valueOf((int) r10.longValue());
    L19:
        if (r9 == null) goto L23;
        Long r12 = r9.score;
        if (r12 == null) goto L23;
        Integer r13 = Integer.valueOf((int) r12.longValue());
    L24:
        YYTextView r14 = this.d.o;
        StringBuilder r15 = new StringBuilder();
        if (r13 == null) goto L27;
        String r16 = r13.toString();
    L28:
        r15.append(r16);
        r15.append('/');
        if (r11 == null) goto L31;
        String r17 = r11.toString();
    L32:
        r15.append(r17);
        r14.setText(r15.toString());
        SeekBar r18 = this.d.k;
        if (r11 == null) goto L35;
        int r19 = r11.intValue();
    L36:
        r18.setMax(r19);
        SeekBar r20 = this.d.k;
        if (r13 == null) goto L39;
        int r21 = r13.intValue();
    L40:
        r20.setProgress(r21);
        com.yy.base.imageloader.g.Q(this.d.i, r7.user_levelinfo.level_nameplate.icon_url);
        com.yy.base.imageloader.g.Q(this.d.h, r7.user_levelinfo.level_nameplate.bg_url);
        this.d.m.setText(r7.user_levelinfo.level_nameplate.text);
        UserLevelInfo r22 = r7.user_levelinfo;
        if (r22 == null) goto L43;
        r4 = r22.userlevel_buff_infos;
    L43:
        M(r4);
        return;
    L39:
        r21 = 50;
        goto L40
    L35:
        r19 = 100;
        goto L36
    L31:
        r17 = null;
        goto L32
    L27:
        r16 = null;
    L23:
        r13 = null;
    L18:
        r11 = null;
        goto L19
    L13:
        r9 = null;
    L9:
        r6 = null;
        goto L10
    }

    public static /* synthetic */ boolean r(View r0, MotionEvent r1) {
        return C(r0, r1);
    }

    public static /* synthetic */ void s(j r0, int r1) {
        B(r0, r1);
    }

    public static /* synthetic */ void u(j r0, View r1) {
        F(r0, r1);
    }

    public static final /* synthetic */ q z(j r0) {
        return r0.d;
    }

    public final boolean H() {
        return this.d.q.isShowLoading();
    }

    public final void N(@Nullable c r4) {
        J();
        List<AvatarFramework> r0 = null;
        if (r4 == null) goto L5;
        GetUserLevelInfoRes r1 = r4.a();
    L6:
        O(r1);
        RecycleImageView r2 = this.d.p;
        if (r4 == null) goto L11;
        GetUserLevelStaticDataRes r3 = r4.b();
        if (r3 == null) goto L11;
        String r5 = r3.name_plate_img_url;
    L12:
        com.yy.base.imageloader.g.Q(r2, r5);
        if (r4 == null) goto L17;
        GetUserLevelStaticDataRes r6 = r4.b();
        if (r6 == null) goto L17;
        r0 = r6.avatar_framework;
    L17:
        L(r0);
        return;
    L11:
        r5 = null;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CountDownTimer r0 = this.c;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    public final void showError() {
        YYScrollView r0 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.dataView");
        k.E(r0);
        this.d.q.showError();
    }

    public final void showLoading() {
        YYScrollView r0 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.dataView");
        k.E(r0);
        this.d.q.showLoading();
    }
}
