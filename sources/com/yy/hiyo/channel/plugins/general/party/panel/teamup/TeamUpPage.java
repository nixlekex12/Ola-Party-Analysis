package com.yy.hiyo.channel.plugins.general.party.panel.teamup;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.general.party.panel.a;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class TeamUpPage extends YYFrameLayout implements a {
    @JvmOverloads
    public TeamUpPage(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        YYTextView r5 = new YYTextView(r3);
        r5.setText("TeamUpPage");
        addView(r5, new FrameLayout.LayoutParams(-2, -2, 17));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.general.party.panel.a
    public void onShow() {
    }
}
