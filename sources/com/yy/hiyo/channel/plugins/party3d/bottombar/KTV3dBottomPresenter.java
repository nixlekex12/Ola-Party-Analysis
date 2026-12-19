package com.yy.hiyo.channel.plugins.party3d.bottombar;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.bottombar.f;
import com.yy.hiyo.channel.plugins.party3d.ktv.KTV3dPresenter;
import com.yy.hiyo.ktvtool.base.bean.KTV3dData;
import com.yy.hiyo.ktvtool.base.bean.SingingSong;
import com.yy.hiyo.ktvtool.base.service.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class KTV3dBottomPresenter extends Party3dBottomPresenter {
    public KTV3dBottomPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.bottombar.Party3dBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter
    public void Di() {
        f r0 = xg();
        if ((r0 instanceof Party3dBottomView) == false) goto L5;
        Party3dBottomView r1 = (Party3dBottomView) r0;
    L6:
        if (r1 == null) goto L21;
        boolean r2 = false;
        if (getChannel().T2().W8() == false) goto L19;
        b r3 = ((KTV3dPresenter) getPresenter(KTV3dPresenter.class)).kf();
        if (r3 == null) goto L16;
        KTV3dData r4 = r3.getData();
        if (r4 == null) goto L16;
        SingingSong r5 = r4.getCurSinging();
        if (r5 == null) goto L16;
        boolean r6 = r5.isSinger();
    L17:
        if (r6 == true) goto L19;
        r2 = true;
    L16:
        r6 = false;
    L19:
        r1.setActionVisible(r2);
        return;
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    @NotNull
    public String rg() {
        b r0 = ((KTV3dPresenter) getPresenter(KTV3dPresenter.class)).kf();
        if (r0 == null) goto L5;
        boolean r1 = r0.d();
    L6:
        if (r1 == false) goto L9;
        String r2 = x0.k(R.string.tips_delete_song_after_leave_seat);
        Intrinsics.checkNotNullExpressionValue(r2, "{\n            ResourceUt…ter_leave_seat)\n        }");
        return r2;
    L9:
        return super.rg();
    L5:
        r1 = false;
        goto L6
    }
}
