package com.yy.hiyo.bbs.home.ui;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.YYPlaceHolderView;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FollowTabDiscoverPeoplePage extends YYLinearLayout {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final YYPlaceHolderView b;

    public FollowTabDiscoverPeoplePage(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, new FollowTabDiscoverPeoplePage$mvpContext$2(this));
        View.inflate(r3, R.layout.layout_follow_tab_discover_people_page, this);
        setOrientation(1);
        View r4 = findViewById(R.id.content_holder_view);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.content_holder_view)");
        this.b = (YYPlaceHolderView) r4;
    }

    private final PageMvpContext getMvpContext() {
        return (PageMvpContext) this.a.getValue();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
