package com.yy.hiyo.me.base.widget.influencemedal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.growth.srv.influence.CAchieveInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseInfluenceMedalView extends YYConstraintLayout {

    @Nullable
    private CAchieveInfo d;
    private long f;

    @Nullable
    private a g;

    public interface a {
        void d(@Nullable CAchieveInfo r1);
    }

    public BaseInfluenceMedalView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        setOnClickListener(new com.yy.hiyo.me.base.widget.influencemedal.a(this));
    }

    public static /* synthetic */ void r3(BaseInfluenceMedalView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(BaseInfluenceMedalView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.g;
        if (r2 == null) goto L6;
        r2.d(r0.d);
        return;
    }

    @Nullable
    public final a getListener() {
        return this.g;
    }

    @NotNull
    public abstract RecycleImageView getMedalImageView();

    @NotNull
    public abstract YYTextView getMedalNameView();

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setListener(@Nullable a r1) {
        this.g = r1;
    }

    public final void t3(long r2, @NotNull CAchieveInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.f = r2;
        this.d = r4;
        g.C(getMedalImageView(), r4.medal_url, 50, 50);
        getMedalNameView().setText(r4.name);
    }
}
