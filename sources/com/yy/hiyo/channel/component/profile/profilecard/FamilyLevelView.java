package com.yy.hiyo.channel.component.profile.profilecard;

import android.content.Context;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.widget.NinePatchBgTagView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.family.FamilyLvConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyLevelView extends NinePatchBgTagView {

    @NotNull
    public static final a i = null;

    @Nullable
    private z h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public FamilyLevelView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    public static /* synthetic */ void s3(FamilyLevelView r0, FamilyLvConf r1) {
        t3(r0, r1);
    }

    private static final void t3(FamilyLevelView r3, FamilyLvConf r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r0 = r4.minicard_bg;
        Intrinsics.checkNotNullExpressionValue(r0, "it.minicard_bg");
        String r1 = r4.name;
        String r5 = r4.icon;
        Intrinsics.checkNotNullExpressionValue(r5, "it.icon");
        r3.r3(r0, r1, r5, "");
    }

    @Nullable
    public final z getData() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.base.widget.NinePatchBgTagView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@Nullable z r1) {
        this.h = r1;
    }

    public final void setDate(@NotNull z r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.h = r3;
        r3.b().j(getMLifeCycleOwner(), new com.yy.hiyo.channel.component.profile.profilecard.a(this));
    }
}
