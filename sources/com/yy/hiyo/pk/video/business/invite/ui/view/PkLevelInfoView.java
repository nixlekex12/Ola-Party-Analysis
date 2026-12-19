package com.yy.hiyo.pk.video.business.invite.ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import biz.UserInfo;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.pk.databinding.r;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkLevelInfoView extends YYConstraintLayout {

    @NotNull
    private final r d;

    @JvmOverloads
    public PkLevelInfoView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        r r7 = r.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…UserInfoBinding::inflate)");
        this.d = r7;
        YYTextView r8 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.curLevelProgressTv");
        k.H(r8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = r.b(r9, this);
        goto L7
    }

    private final SpannableStringBuilder s3(String r9, long r10, int r12, String r13) {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        r0.append(r9);
        int r11 = r0.length();
        r0.append(" ");
        Drawable r14 = x0.e(r12);
        r14.setBounds(0, CommonExtensionsKt.d(1).intValue(), CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue());
        r0.setSpan(new com.yy.weight.d(r14, 2, CommonExtensionsKt.d(1).floatValue(), CommonExtensionsKt.d(1).floatValue()), r11, r11 + 1, 17);
        int r15 = r0.length();
        String r16 = String.valueOf(r10);
        r0.append(r16);
        r0.setSpan(new AbsoluteSizeSpan(10, true), r15, r16.length() + r15, 17);
        r0.setSpan(new ForegroundColorSpan(i.e(r13)), r15, r16.length() + r15, 17);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @SuppressLint({"SetTextI18n"})
    public final void r3(@Nullable UserInfo r10, @Nullable StageLv r11, @Nullable StageLv r12, boolean r13) {
        if (r10 == null) goto L5;
        CircleImageView r0 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.levelUserHeaderIv");
        k.q(r0, r10.avatar, 60, 60);
    L5:
        if (r12 == null) goto L15;
        RecycleImageView r1 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.levelNextMedalIv");
        if (r13 == false) goto L9;
        String r2 = r12.icon;
    L10:
        k.q(r1, r2, 25, 25);
        String r3 = com.yy.hiyo.pk.video.business.e.a.d(r12);
        YYTextView r7 = this.d.h;
        Long r14 = r12.star;
        Intrinsics.checkNotNullExpressionValue(r14, "nextStageLv.star");
        long r4 = r14.longValue();
        if (r13 == false) goto L13;
        r7.setText(s3(r3, r4, R.drawable.icon_pk_level_stage_lv_star, "#FFB717"));
        int r15 = R.color.white;
    L14:
        r7.setTextColor(x0.b(r15));
        goto L15
    L13:
        r7.setText(s3(r3, r4, R.drawable.icon_pk_level_stage_lv_star_gray, "#80FFFFFF"));
        r15 = R.color.color_white_50;
        goto L14
    L9:
        r2 = r12.gray_icon;
    L15:
        if (r11 == null) goto L38;
        RecycleImageView r16 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.levelCurMedalIv");
        k.q(r16, r11.icon, 25, 25);
        String r5 = com.yy.hiyo.pk.video.business.e.a.d(r11);
        YYTextView r17 = this.d.f;
        Long r18 = r11.star;
        Intrinsics.checkNotNullExpressionValue(r18, "curStageLv.star");
        r17.setText(s3(r5, r18.longValue(), R.drawable.icon_pk_level_stage_lv_star, "#FFB717"));
        long r6 = r11.power_end.longValue();
        Long r19 = r11.power_start;
        Intrinsics.checkNotNullExpressionValue(r19, "curStageLv.power_start");
        long r8 = r6 - r19.longValue();
        long r9 = 0;
        boolean r20 = false;
        if (r8 > 0) goto L19;
        r8 = 100;
        m.d("FTPK_PkData", "PkLevelInfoView: config error!", new Object[0]);
    L19:
        long r21 = r11.power.longValue();
        Long r22 = r11.power_start;
        Intrinsics.checkNotNullExpressionValue(r22, "curStageLv.power_start");
        long r23 = r21 - r22.longValue();
        if (r23 < 0) goto L24;
        r9 = r23;
    L24:
        if (r9 <= r8) goto L26;
        r9 = r8;
    L26:
        YYProgressBar r110 = this.d.b;
        r110.setMax((int) r8);
        r110.setProgress((int) r9);
        int r111 = (int) r11.power.longValue();
        int r112 = (int) r11.power_end.longValue();
        YYTextView r24 = this.d.c;
        StringBuilder r25 = new StringBuilder();
        r25.append(r111);
        r25.append('/');
        r25.append(r112);
        r24.setText(r25.toString());
        int r26 = r112 - r111;
        boolean r27 = true;
        if (r26 < 0) goto L29;
        this.d.i.setText(x0.l(R.string.videopk_level_progress_tips, new Object[]{Integer.valueOf(r26)}));
        r27 = false;
    L30:
        if (r13 == false) goto L32;
        this.d.i.setText(x0.k(R.string.videopk_level_progress_top_tips));
    L33:
        YYTextView r113 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r113, "binding.levelProgressTipsTv");
        if (r20 == false) goto L36;
        k.E(r113);
        return;
    L36:
        k.Y(r113);
        return;
    L32:
        r20 = r27;
        goto L33
    L29:
        m.d("FTPK_PkData", "PkLevelInfoView bindView progress error:" + r111 + ", " + r112, new Object[0]);
        goto L30
    }
}
