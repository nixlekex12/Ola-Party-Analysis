package com.yy.hiyo.channel.creator.window;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.creator.d;
import com.yy.hiyo.channel.creator.window.family.CreateFamilyInfo;
import com.yy.hiyo.channel.creator.window.family.FamilyCreatePage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class FamilyCreateWindow extends DefaultWindow {

    @NotNull
    private final FamilyCreatePage a;

    @NotNull
    private final YYView b;

    public FamilyCreateWindow(@NotNull FragmentActivity r2, @NotNull d r3, @NotNull CreateFamilyInfo r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        Intrinsics.checkNotNullParameter(r4, "gateInfo");
        super(r2, r3, "ChannelCreateWindow");
        FamilyCreatePage r0 = new FamilyCreatePage(this, r2, r3, r4);
        this.a = r0;
        getBaseLayer().addView(r0);
        View r5 = findViewById(R.id.topBarBg);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.topBarBg)");
        this.b = (YYView) r5;
        setSoftInputMode(34);
    }

    @NotNull
    public final FamilyCreatePage getPage() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
    }
}
