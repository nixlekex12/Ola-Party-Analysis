package com.yy.hiyo.me.base.widget.influencemedal;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.d;
import com.yy.framework.core.v;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.growth.srv.influence.CAchieveInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class InfluenceMedalListView extends YYLinearLayout implements BaseInfluenceMedalView.a {

    @Nullable
    private b a;
    private int b;
    private int c;
    private long d;

    public InfluenceMedalListView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public static /* synthetic */ void r(InfluenceMedalListView r0, List r1) {
        u(r0, r1);
    }

    private final void setItemData(List<CAchieveInfo> r8) {
        int r0 = getChildCount();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L11;
        if ((getChildAt(r1) instanceof BaseInfluenceMedalView) == false) goto L10;
        View r3 = getChildAt(r1);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.me.base.widget.influencemedal.BaseInfluenceMedalView");
        BaseInfluenceMedalView r4 = (BaseInfluenceMedalView) r3;
        r4.setListener(this);
        if (r2 >= r8.size()) goto L9;
        r4.t3(this.d, r8.get(r2));
    L9:
        r2 = r2 + 1;
    L10:
        r1 = r1 + 1;
        goto L3
    }

    private static final void u(InfluenceMedalListView r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if ((!r2.isEmpty()) == false) goto L5;
        k.Y(r1);
        r1.setData(r2);
    L6:
        b r3 = r1.a;
        if (r3 == null) goto L10;
        r3.a(r2.size());
        return;
    L10:
        return;
    L5:
        k.E(r1);
        goto L6
    }

    @Override // com.yy.hiyo.me.base.widget.influencemedal.BaseInfluenceMedalView.a
    public void d(@Nullable CAchieveInfo r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (com.yy.appbase.account.b.r() == false) goto L7;
        Message r0 = Message.obtain();
        r0.what = d.MSG_BASE_LOGIN_OPEN_WINDOW;
        Bundle r1 = new Bundle();
        r1.putInt("key_login_source", 4);
        r0.setData(r1);
        v.r().v(r0);
    L9:
        if (this.b != 1) goto L12;
        com.yy.hiyo.me.base.b r2 = com.yy.hiyo.me.base.b.a;
        Integer r3 = r5.medal_id;
        Intrinsics.checkNotNullExpressionValue(r3, "data.medal_id");
        r2.d(r3.intValue());
        Integer r6 = r5.medal_id;
        Intrinsics.checkNotNullExpressionValue(r6, "data.medal_id");
        r2.c(r6.intValue());
        return;
    L12:
        return;
    L7:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r5.jump_url);
        goto L9
    }

    @Nullable
    public final b getCallback() {
        return this.a;
    }

    public final int getFrom() {
        return this.b;
    }

    public final long getUid() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void s() {
        if (com.yy.base.env.a.e() == false) goto L6;
        return;
    L6:
        if (this.d > 0) goto L8;
        return;
    L8:
        ((com.yy.hiyo.user.base.service.c) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.c.class)).ur(this.d, new c(this));
    }

    public final void setCallback(@Nullable b r1) {
        this.a = r1;
    }

    public final void setData(@NotNull List<CAchieveInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, "listData");
        int r0 = r3.size();
        int r1 = this.c;
        if (r0 != r1) goto L8;
        if (r1 <= 0) goto L8;
        k.Y(this);
    L6:
        setItemData(r3);
    L18:
        this.c = r3.size();
        return;
    L8:
        if (r3.size() >= 2) goto L10;
        k.E(this);
        goto L18
    L10:
        removeAllViews();
        int r2 = r3.size();
        if (r2 != 2) goto L13;
        int r4 = R.layout.layout_medal_list_two;
    L17:
        LayoutInflater.from(getContext()).inflate(r4, this);
        goto L6
    L13:
        if (r2 == 3) goto L15;
        r4 = R.layout.layout_medal_list_four;
        goto L17
    L15:
        r4 = R.layout.layout_medal_list_three;
        goto L17
    }

    public final void setFrom(int r1) {
        this.b = r1;
    }

    public final void setUid(long r1) {
        this.d = r1;
        s();
    }
}
