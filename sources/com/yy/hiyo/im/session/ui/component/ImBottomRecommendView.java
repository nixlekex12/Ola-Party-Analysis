package com.yy.hiyo.im.session.ui.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.util.w;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ImBottomRecommendView extends YYConstraintLayout {
    static final /* synthetic */ kotlin.reflect.l<Object>[] k = null;

    @NotNull
    private final w d;

    @NotNull
    private final CircleImageView f;

    @NotNull
    private final ImageView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final View j;

    static {
        k = new kotlin.reflect.l[]{z.i(new PropertyReference1Impl(ImBottomRecommendView.class, "gameInfoService", "getGameInfoService()Lcom/yy/hiyo/game/service/IGameInfoService;", 0))};
    }

    @JvmOverloads
    public ImBottomRecommendView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ImBottomRecommendView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.d = new w(com.yy.hiyo.game.service.i.class);
        View r6 = View.inflate(r3, R.layout.im_bottom_recommend_item, this);
        View r7 = r6.findViewById(R.id.im_bottom_recommend_avatar);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.im_bottom_recommend_avatar)");
        CircleImageView r8 = (CircleImageView) r7;
        this.f = r8;
        View r9 = r6.findViewById(R.id.im_bottom_recommend_state_frame);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.im_bottom_recommend_state_frame)");
        this.g = (ImageView) r9;
        View r10 = r6.findViewById(R.id.im_bottom_recommend_name);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.im_bottom_recommend_name)");
        this.h = (YYTextView) r10;
        View r11 = r6.findViewById(R.id.im_bottom_recommend_desc);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.im_bottom_recommend_desc)");
        this.i = (YYTextView) r11;
        View r12 = r6.findViewById(R.id.im_bottom_recommend_online);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.im_bottom_recommend_online)");
        this.j = r12;
        r6.setLayoutParams(new ViewGroup.LayoutParams(-1, w0.d(78)));
        r6.setOnClickListener(new q(this));
        r6.setBackgroundResource(R.drawable.bg_item_transparent_selector);
        r8.setOnClickListener(new r(this));
    }

    public /* synthetic */ ImBottomRecommendView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final com.yy.hiyo.game.service.i getGameInfoService() {
        return (com.yy.hiyo.game.service.i) this.d.a(this, k[0]);
    }

    public static /* synthetic */ void r3(ImBottomRecommendView r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(ImBottomRecommendView r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(ImBottomRecommendView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getClass();
    }

    private static final void u3(ImBottomRecommendView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.getClass();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull com.yy.hiyo.im.session.viewmodel.j r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        throw null;
    }
}
