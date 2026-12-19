package com.yy.hiyo.channel.plugins.family.base.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.t1;
import com.yy.hiyo.channel.plugins.family.base.g;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyBadgeView extends YYImageView {

    @NotNull
    public static final a g = null;

    @NotNull
    private String d;

    @Nullable
    private Function0<Unit> f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    @JvmOverloads
    public FamilyBadgeView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = "0";
        k.E(this);
        setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (isInEditMode() == false) goto L6;
        k.Y(this);
        setImageResource(R.drawable.im_emoji_0020);
        return;
    }

    public static /* synthetic */ void h(String r0, FamilyBadgeView r1, View r2) {
        l(r0, r1, r2);
    }

    public static /* synthetic */ void k(FamilyBadgeView r0, com.yy.hiyo.channel.plugins.family.base.c r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.i(r1, r2);
    }

    private static final void l(String r1, FamilyBadgeView r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$jumpUrl");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r4 = t1.a(r1, "source", r2.d);
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r4);
        g.a.b();
        Function0<Unit> r5 = r2.f;
        if (r5 == null) goto L6;
        r5.invoke();
        return;
    }

    @Nullable
    public final Function0<Unit> getOnJumpListener() {
        return this.f;
    }

    @NotNull
    public final String getSource() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void i(@NotNull com.yy.hiyo.channel.plugins.family.base.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "familyInfo");
        boolean r0 = r2.m();
        if (r3 == false) goto L5;
        String r4 = r2.h();
    L6:
        j(r0, r4, r2.i());
        return;
    L5:
        r4 = r2.j();
        goto L6
    }

    public final void j(boolean r2, @NotNull String r3, @NotNull final String r4) {
        Intrinsics.checkNotNullParameter(r3, "imgUrl");
        Intrinsics.checkNotNullParameter(r4, "jumpUrl");
        if (r2 == false) goto L5;
        k.Y(this);
        com.yy.base.imageloader.g.C(this, r3, 20, 20);
        setOnClickListener(new com.yy.hiyo.channel.plugins.family.base.component.a(r4, this));
        return;
    L5:
        k.E(this);
    }

    public final void setOnJumpListener(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void setSource(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
