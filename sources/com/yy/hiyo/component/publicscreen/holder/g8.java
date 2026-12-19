package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.VoiceMsg;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes5.dex */
public class g8 extends e<VoiceMsg> {
    private com.yy.hiyo.voice.base.offlinevoice.g s;

    public g8(@NonNull View r1, boolean r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        i0((VoiceMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    protected View[] F() {
        Object r0 = this.s;
        if ((r0 instanceof View) == false) goto L7;
        return new View[]{(View) r0};
    L7:
        return super.F();
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public void T(com.yy.hiyo.component.publicscreen.callback.e r1) {
        super.T(r1);
    }

    public void i0(VoiceMsg r8, int r9) {
        boolean r1 = true;
        if (this.s != null) goto L13;
        com.yy.hiyo.component.publicscreen.callback.e r0 = this.d;
        if (r0 == null) goto L13;
        Object r2 = r0.c("VoiceHolderView", new Object[]{this.itemView.getContext(), Boolean.valueOf(this.i)});
        if ((r2 instanceof com.yy.hiyo.voice.base.offlinevoice.g) == false) goto L13;
        if ((r2 instanceof View) == false) goto L13;
        this.s = (com.yy.hiyo.voice.base.offlinevoice.g) r2;
        View r3 = (View) r2;
        View r4 = this.itemView.findViewById(R.id.container);
        if ((r4 instanceof YYPlaceHolderView) == false) goto L13;
        ((YYPlaceHolderView) r4).c(r3);
    L13:
        super.A(r8, r9);
        VoiceChatInfo r10 = r8.getVoiceInfo();
        if (this.s == null) goto L22;
        if (r10 != null) goto L17;
        return;
    L17:
        if (r8.getFrom() == com.yy.appbase.account.b.n()) goto L20;
        r1 = false;
    L20:
        r10.setMyself(r1);
        this.s.X2(r10);
        return;
    }
}
