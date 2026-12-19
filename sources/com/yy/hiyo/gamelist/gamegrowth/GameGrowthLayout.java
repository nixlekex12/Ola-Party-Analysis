package com.yy.hiyo.gamelist.gamegrowth;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.databinding.v;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.Arrays;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameGrowthLayout extends YYConstraintLayout {

    @NotNull
    private final v d;

    @JvmOverloads
    public GameGrowthLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public GameGrowthLayout(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        v r7 = v.b(LayoutInflater.from(r4), this);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(LayoutInflater.from(context), this)");
        this.d = r7;
        float r8 = 12;
        setPaddingRelative(w0.d(10), w0.d(r8), w0.d(4), w0.d(r8));
        GradientDrawable r9 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{i.e("#FFF8D8"), i.e("#FFF0C8")});
        r9.setCornerRadius(w0.d(8));
        r9.setStroke(w0.d(1), i.e("#FFDA6F"));
        setBackground(r9);
        r7.getRoot().post(new a());
        r7.d.post(new b(this));
    }

    public /* synthetic */ GameGrowthLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(GameGrowthLayout r0) {
        u3(r0);
    }

    public static /* synthetic */ void s3() {
        t3();
    }

    private static final void t3() {
        c.a("game_process_entr_show");
    }

    private static final void u3(GameGrowthLayout r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        v r0 = r3.d;
        r0.j.setMaxWidth(((r0.d.getMeasuredWidth() - r3.d.i.getMeasuredWidth()) - r3.d.b.getMeasuredWidth()) - w0.d(7));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull final com.yy.hiyo.gamelist.base.service.gamegrowth.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        YYTextView r0 = this.d.j;
        UserInfoKS r1 = r8.e();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.nick;
    L6:
        r0.setText(r3);
        CircleImageView r4 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ivAvatar");
        UserInfoKS r5 = r8.e();
        if (r5 == null) goto L9;
        r2 = r5.avatar;
    L9:
        if (r2 != null) goto L11;
        r2 = "";
    L11:
        float r6 = 28;
        ImageData.Builder<Drawable> r7 = HgImageLoader.t(r4).l(r2).y(w0.d(r6), w0.d(r6));
        r7.p(R.drawable.icon_default_room_avatar);
        r7.m();
        YYImageView r9 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ivLevelIcon");
        float r10 = 72;
        HgImageLoader.t(r9).l(r8.c()).y(w0.d(r10), w0.d(r10)).m();
        YYTextView r11 = this.d.i;
        d0 r12 = d0.a;
        String r13 = getContext().getString(R.string.user_level_lv_prefix);
        Intrinsics.checkNotNullExpressionValue(r13, "context.getString(R.string.user_level_lv_prefix)");
        String r14 = String.format(r13, Arrays.copyOf(new Object[]{Integer.valueOf(r8.b())}, 1));
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");
        r11.setText(r14);
        this.d.f.setText(String.valueOf(r8.a()));
        YYTextView r15 = this.d.g;
        StringBuilder r16 = new StringBuilder();
        r16.append('/');
        r16.append(r8.d());
        r15.setText(r16.toString());
        this.d.d.setProgress(r8.a() / r8.d());
        k.k(this.d.getRoot(), 0, new AnonymousClass2(r8), 1, null);
        return;
    L5:
        r3 = null;
        goto L6
    }
}
