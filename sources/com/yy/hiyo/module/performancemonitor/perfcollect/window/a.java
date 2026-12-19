package com.yy.hiyo.module.performancemonitor.perfcollect.window;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.env.l;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
public class a implements RecycleImageView.a {
    private boolean a;
    private boolean b;

    public a(boolean r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    private boolean b(String r4) {
        if (p1.E(r4) == false) goto L6;
        return false;
    L6:
        if (p1.k(r4, "ChannelWindow") == false) goto L9;
        return true;
    L9:
        if (p1.k(r4, "VoiceRoom") == false) goto L12;
        return true;
    L12:
        if (p1.k(r4, "RoomProfileWindow") == false) goto L15;
        return true;
    L15:
        if (p1.k(r4, "ChannelEditAvatarWindow") == false) goto L18;
        return true;
    L18:
        if (p1.k(r4, "ChannelCreateWindow") == false) goto L21;
        return true;
    L21:
        if (p1.k(r4, "ChannelInviteListWindow") == false) goto L24;
        return true;
    L24:
        if (p1.k(r4, "ChannelPermissionSettingWindow") == false) goto L27;
        return true;
    L27:
        if (p1.k(r4, "ChannelProfileEditWindow") == false) goto L30;
        return true;
    L30:
        if (p1.k(r4, "ChannelAddBlackWindow") == false) goto L33;
        return true;
    L33:
        if (p1.k(r4, "MicUpResultWindow") == false) goto L36;
        return true;
    L36:
        if (p1.k(r4, "MicUpGuideWindow") == false) goto L39;
        return true;
    L39:
        if (p1.k(r4, "SongRepoWindow") == false) goto L42;
        return true;
    L42:
        if (p1.k(r4, "KtvMusicListWindow") == false) goto L45;
        return true;
    L45:
        if (p1.k(r4, "KtvWorksWindow") == false) goto L48;
        return true;
    L48:
        if (p1.k(r4, "KTVScan") == false) goto L51;
        return true;
    L51:
        if (p1.k(r4, "ChannelListWindow") == false) goto L53;
        return true;
    L53:
        return false;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView.a
    public boolean a(RecycleImageView r4) {
        if (this.a == false) goto L8;
        if (p1.E(l.l()) == false) goto L8;
        return false;
    L8:
        if (this.b == true) goto L10;
    L12:
        AbstractWindow r0 = null;
        ViewParent r5 = r4.getParent();
        if ((r5 instanceof AbstractWindow) == false) goto L16;
    L14:
        r0 = (AbstractWindow) r5;
    L22:
        if (r0 != null) goto L24;
        return false;
    L24:
        if (b(r0.getName()) == true) goto L31;
        return true;
    L31:
        return false;
    L16:
        if ((r5 instanceof ViewGroup) == false) goto L22;
    L17:
        r5 = r5.getParent();
        if ((r5 instanceof AbstractWindow) == true) goto L14;
        if ((r5 instanceof ViewGroup) == true) goto L17;
    L10:
        if (l.t0 == true) goto L12;
        return false;
    }
}
