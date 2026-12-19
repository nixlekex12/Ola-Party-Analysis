package com.tp.ads;

import android.view.View;
import com.tp.adx.sdk.InnerMediaVideoMgr;
import com.tp.adx.sdk.util.JumpUtils;

/* JADX INFO: loaded from: classes4.dex */
public class y implements View.OnClickListener {
    public final /* synthetic */ InnerMediaVideoMgr a;

    public y(InnerMediaVideoMgr r1) {
        this.a = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        this.a.a(r3.getContext(), JumpUtils.getJumpPrivacyUrl(r3.getContext()));
    }
}
