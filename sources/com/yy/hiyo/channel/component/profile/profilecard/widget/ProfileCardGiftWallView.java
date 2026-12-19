package com.yy.hiyo.channel.component.profile.profilecard.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.MedalsAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ProfileCardGiftWallView extends ProfileCardMedalsView {
    public ProfileCardGiftWallView(@NotNull Context r8, @NotNull AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "attributeSet");
        super(r8, r9, 0, 4, null);
        getTvTittl().setText(x0.k(R.string.tips_gift_wall));
    }

    public ProfileCardGiftWallView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3, r4);
        getTvTittl().setText(x0.k(R.string.tips_gift_wall));
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardMedalsView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardMedalsView
    public void u3(@NotNull List<com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a> r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "medalUrls");
        setMedalsAdapter(new MedalsAdapter(r3));
        getRlMedals().setAdapter(getMedalsAdapter());
        getTvCount().setText(x0.l(R.string.tips_gift_light_num, new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)}));
        s3();
    }
}
