package com.yy.hiyo.channel.plugins.multivideo.profile;

import android.content.Context;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e;
import com.yy.hiyo.channel.component.profile.profilecard.voiceroom.w;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardOperationView;

/* JADX INFO: loaded from: classes7.dex */
public class a extends w {
    public a(@NonNull Context r1, @NonNull e r2, j r3) {
        super(r1, r2, r3);
    }

    private void n2() {
        if (this.n != null) goto L6;
        return;
    L6:
        if (this.t.b != b.n()) goto L15;
        boolean r0 = this.k.c();
        int r1 = R.string.title_voice_off;
        if (r0 == false) goto L12;
        ProfileCardOperationView r2 = this.n;
        int r3 = R.drawable.icon_profile_card_mic_forbidden_disable;
    L10:
        r2.s(r3);
        ProfileCardOperationView r4 = this.n;
    L19:
        r4.u(r1);
        return;
    L12:
        if (this.k.b() == false) goto L14;
        r2 = this.n;
        r3 = R.drawable.icon_profile_card_mic_off;
        goto L10
    L14:
        this.n.s(R.drawable.icon_profile_card_mic_on);
        r4 = this.n;
        r1 = R.string.title_voice_on;
        goto L19
    L15:
        this.n.s(R.drawable.icon_profile_card_mic_forbidden);
        if (this.k.c() == false) goto L18;
        r4 = this.n;
        r1 = R.string.btn_disabled;
        goto L19
    L18:
        r4 = this.n;
        r1 = R.string.btn_disable;
        goto L19
    }

    private void o2() {
        if (this.q != null) goto L6;
        return;
    L6:
        if (this.t.b != b.n()) goto L15;
        boolean r0 = this.k.e();
        int r1 = R.string.title_video_off;
        if (r0 == false) goto L12;
        ProfileCardOperationView r2 = this.q;
        int r3 = R.drawable.icon_profile_card_video_forbidden_disable;
    L10:
        r2.s(r3);
        ProfileCardOperationView r4 = this.q;
    L19:
        r4.u(r1);
        return;
    L12:
        if (this.k.d() == false) goto L14;
        r2 = this.q;
        r3 = R.drawable.icon_profile_card_video_off;
        goto L10
    L14:
        this.q.s(R.drawable.icon_profile_card_video_on);
        r4 = this.q;
        r1 = R.string.title_video_on;
        goto L19
    L15:
        this.q.s(R.drawable.icon_profile_card_video_forbidden);
        if (this.k.e() == false) goto L18;
        r4 = this.q;
        r1 = R.string.btn_disabled;
        goto L19
    L18:
        r4 = this.q;
        r1 = R.string.btn_disable;
        goto L19
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void E0() {
        n2();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void H0() {
        o2();
    }
}
