package com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.logger.m;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.svga.i;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class MedalsAdapter extends BaseQuickAdapter<com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a, BaseViewHolder> {
    private final String i;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ SVGAImageView a;
        final /* synthetic */ MedalsAdapter b;
        final /* synthetic */ com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a c;

        a(SVGAImageView r1, MedalsAdapter r2, com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r5) {
            Intrinsics.checkNotNullParameter(r5, "e");
            m.d(MedalsAdapter.r(this.b), "getResPath path is empty id: %s", new Object[]{this.c});
            this.a.J(true);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            this.a.A();
        }
    }

    public MedalsAdapter(@NotNull List<com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "medalUrls");
        super(R.layout.item_profile_card_medals, r2);
        this.i = MedalsAdapter.class.getSimpleName();
    }

    public static final /* synthetic */ String r(MedalsAdapter r0) {
        return r0.i;
    }

    private final void t(SVGAImageView r3) {
        ColorMatrix r0 = new ColorMatrix();
        r0.setSaturation(0.0f);
        r3.setColorFilter(new ColorMatrixColorFilter(r0));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a r2) {
        s(r1, r2);
    }

    protected void s(@NotNull BaseViewHolder r6, @Nullable com.yy.hiyo.channel.component.profile.profilecard.voiceroom.medals.a r7) {
        Intrinsics.checkNotNullParameter(r6, "helper");
        if (r7 == null) goto L14;
        SVGAImageView r8 = (SVGAImageView) r6.getView(R.id.iv_medal);
        if (w1.l0(r7.a()) == false) goto L7;
    L9:
        String r0 = r7.a();
    L11:
        if (r7.b() == true) goto L13;
        Intrinsics.checkNotNullExpressionValue(r8, "ivMedal");
        t(r8);
    L13:
        i.l(r8, r0, new a(r8, this, r7));
        return;
    L7:
        if (h.y(r7.a(), ".svga", false, 2, null) == true) goto L9;
        r0 = r7.a() + x1.t(26, true);
        goto L11
    L14:
        m.d(this.i, "item is null!!", new Object[0]);
    }
}
