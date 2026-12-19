package com.yy.hiyo.channel.component.profile.profilecard.base;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.growth.srv.influence.CAchieveInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class n extends YYConstraintLayout {
    private boolean d;
    private int f;

    @NotNull
    private final Flow g;

    @Nullable
    private Function1<? super CAchieveInfo, Unit> h;

    public n(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.d = true;
        this.f = 456;
        Flow r1 = new Flow(r5);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(-1, -2);
        r6.q = 0;
        r6.h = 0;
        r6.s = 0;
        r1.setLayoutParams(r6);
        r1.setWrapMode(1);
        r1.setMaxElementsWrap(2);
        r1.setHorizontalStyle(2);
        r1.setFirstHorizontalStyle(2);
        r1.setHorizontalBias(0.5f);
        r1.setFirstHorizontalBias(0.5f);
        float r7 = 10;
        r1.setHorizontalGap(w0.d(r7));
        r1.setVerticalGap(w0.d(r7));
        this.g = r1;
    }

    private final int getNewId() {
        int r0 = this.f;
        this.f = r0 + 1;
        return r0;
    }

    public static /* synthetic */ void r3(n r0, CAchieveInfo r1, View r2) {
        t3(r0, r1, r2);
    }

    private final YYFrameLayout s3(final CAchieveInfo r12) {
        YYFrameLayout r0 = new YYFrameLayout(getContext());
        int r1 = w0.j(r0.getContext());
        if (this.d == false) goto L5;
        float r3 = 34;
    L6:
        r0.setLayoutParams(new ConstraintLayout.LayoutParams(-2, w0.d(r3)));
        r0.setId(getNewId());
        r0.setOnClickListener(new m(this, r12));
        if (this.d == false) goto L17;
        YYTextView r2 = new YYTextView(r0.getContext());
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-2, w0.d(26));
        r4.setMargins(w0.d(14), 0, 0, 0);
        r4.gravity = 16;
        r2.setLayoutParams(r4);
        StringBuilder r5 = new StringBuilder();
        String r8 = r12.name;
        String r9 = "";
        if (r8 != null) goto L11;
        r8 = "";
    L12:
        r5.append(r8);
        r5.append(' ');
        String r10 = r12.level;
        if (r10 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r10, "achievement.level ?: \"\"");
        r9 = r10;
    L16:
        r5.append(r9);
        r2.setText(r5.toString());
        r2.setTextSize(11.0f);
        r2.setTextColor(-16777216);
        r2.setGravity(16);
        r2.setMaxLines(1);
        r2.setEllipsize(TextUtils.TruncateAt.END);
        r2.setBackground(x0.e(R.drawable.bg_profile_achievement));
        r2.setPadding(w0.d(23), 0, w0.d(5), 0);
        r2.setMaxWidth((r1 / 2) - com.yy.appbase.f.d);
        r0.addView(r2);
        goto L17
    L11:
        Intrinsics.checkNotNullExpressionValue(r8, "achievement.name ?: \"\"");
    L17:
        RecycleImageView r6 = new RecycleImageView(r0.getContext());
        if (this.d == false) goto L20;
        float r7 = 34;
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(w0.d(r7), w0.d(r7));
    L21:
        r6.setLayoutParams(r11);
        r6.setScaleType(ImageView.ScaleType.CENTER_CROP);
        com.yy.base.imageloader.g.C(r6, r12.medal_url, 34, 34);
        r0.addView(r6);
        return r0;
    L20:
        float r13 = 20;
        r11 = new FrameLayout.LayoutParams(w0.d(r13), w0.d(r13));
        goto L21
    L5:
        r3 = 20;
        goto L6
    }

    private static final void t3(n r0, CAchieveInfo r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$achievement");
        Function1<? super CAchieveInfo, Unit> r3 = r0.h;
        if (r3 == null) goto L6;
        r3.invoke(r1);
        return;
    }

    public final boolean getAchievementTextVisible() {
        return this.d;
    }

    @Nullable
    public final Function1<CAchieveInfo, Unit> getOnItemClickListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setAchievementTextVisible(boolean r4) {
        this.d = r4;
        Flow r0 = this.g;
        int r1 = 10;
        if (r4 == false) goto L5;
        float r2 = 10;
    L6:
        r0.setHorizontalGap(w0.d(r2));
        Flow r3 = this.g;
        if (r4 == false) goto L9;
        r1 = 2;
    L9:
        r3.setMaxElementsWrap(r1);
        return;
    L5:
        r2 = 5;
        goto L6
    }

    public final void setOnItemClickListener(@Nullable Function1<? super CAchieveInfo, Unit> r1) {
        this.h = r1;
    }

    public final void u3(@NotNull List<CAchieveInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, "achievements");
        removeAllViews();
        this.g.setReferencedIds(new int[0]);
        addView(this.g);
        Iterator<CAchieveInfo> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        YYFrameLayout r0 = s3(r4.next());
        addView(r0);
        this.g.h(r0);
        goto L4
    L6:
        requestLayout();
    }
}
