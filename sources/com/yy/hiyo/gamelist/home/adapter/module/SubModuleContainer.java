package com.yy.hiyo.gamelist.home.adapter.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.gamelist.home.adapter.module.grid.sub.BottomMoreView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class SubModuleContainer extends YYConstraintLayout {

    @NotNull
    public static final a j = null;

    @Nullable
    private View d;

    @Nullable
    private Function2<? super View, ? super Boolean, Void> f;

    @Nullable
    private AModuleData g;
    private boolean h;

    @Nullable
    private BottomMoreView i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    @JvmOverloads
    public SubModuleContainer(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, null, 0, 6, null);
    }

    @JvmOverloads
    public SubModuleContainer(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public SubModuleContainer(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        LayoutInflater.from(r2).inflate(getLayoutId(), this, true);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
    }

    public /* synthetic */ SubModuleContainer(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final int getLayoutId() {
        return R.layout.layout_home_sub_module_container;
    }

    public static /* synthetic */ void r3(SubModuleContainer r0, View r1) {
        u3(r0, r1);
    }

    private final void setBottomMoreMargin(int r4) {
        BottomMoreView r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1;
        if (r2.topMargin == r4) goto L12;
        r2.topMargin = r4;
        BottomMoreView r5 = this.i;
        Intrinsics.e(r5);
        r5.setLayoutParams(r1);
        return;
    L12:
        return;
    }

    private final void t3(AModuleData r8) {
        if (TextUtils.isEmpty(r8.bottomMoreText) == false) goto L5;
        BottomMoreView r9 = this.i;
        if (r9 != null) goto L23;
        return;
    L23:
        if (r9.getVisibility() == 8) goto L29;
        r9.setVisibility(8);
        return;
    L29:
        return;
    L5:
        if (this.i != null) goto L9;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        this.i = new BottomMoreView(r2, null, 0, 6, null);
        YYPlaceHolderView r0 = k.m(this, R.id.bottomMoreHolder);
        if (r0 == null) goto L9;
        BottomMoreView r1 = this.i;
        Intrinsics.e(r1);
        r0.c(r1);
    L9:
        BottomMoreView r3 = this.i;
        if (r3 != null) goto L12;
    L14:
        setBottomMoreMargin(r8.moduleMoreTop);
        BottomMoreView r4 = this.i;
        if (r4 == null) goto L17;
        String r10 = r8.bottomMoreText;
        Intrinsics.checkNotNullExpressionValue(r10, "data.bottomMoreText");
        r4.setData(r10);
    L17:
        BottomMoreView r11 = this.i;
        if (r11 == null) goto L26;
        r11.setOnClickListener(new i(this));
        return;
    L26:
        return;
    L12:
        if (r3.getVisibility() == 0) goto L14;
        r3.setVisibility(0);
        goto L14
    }

    private static final void u3(SubModuleContainer r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function2<? super View, ? super Boolean, Void> r3 = r1.f;
        if (r3 == null) goto L6;
        Intrinsics.e(r3);
        Intrinsics.e(r2);
        r3.invoke(r2, Boolean.TRUE);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s3(@NotNull AModuleData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (this.g == r5) goto L14;
        this.g = r5;
        if (r5.visible() == false) goto L7;
        setVisibility(true);
        t3(r5);
    L12:
        this.h = r5.visible();
        return;
    L7:
        Object[] r0 = new Object[1];
        AModuleData r1 = this.g;
        if (r1 == null) goto L10;
        String r2 = r1.title;
    L11:
        r0[0] = r2;
        m.l("SubModuleContainer", "bindData hide title: %s", r0);
        setVisibility(false);
        goto L12
    L10:
        r2 = null;
        goto L11
    }

    public final void setModuleContentView(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        if ((r4.getParent() instanceof ViewGroup) == false) goto L5;
        ViewParent r0 = r4.getParent();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r0).removeView(r4);
    L5:
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -2);
        this.d = r4;
        ((YYFrameLayout) findViewById(R.id.moduleContent)).addView(r4, r1);
    }

    public final void setMoreClickListener(@Nullable Function2<? super View, ? super Boolean, Void> r1) {
        this.f = r1;
    }

    public final void setVisibility(boolean r4) {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        int r1 = 0;
        if (r0 == null) goto L8;
        if (r4 == false) goto L6;
        r0.height = -2;
        r0.width = -1;
    L7:
        setLayoutParams(r0);
        goto L8
    L6:
        r0.height = 0;
        r0.width = 0;
    L8:
        if (r4 == true) goto L11;
        r1 = 8;
    L11:
        setVisibility(r1);
    }
}
