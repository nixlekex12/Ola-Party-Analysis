package com.yy.hiyo.channel.plugins.voiceroom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.i;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends CommonStylePage implements d {
    public b(@NonNull AbsChannelWindow r1, @NonNull i r2) {
        super(r1, r2);
    }

    public void I() {
    }

    public void K() {
    }

    public int L() {
        return R.layout.channel_voice_room_page_channel;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.d
    public AbsChannelWindow b() {
        return r();
    }

    @Override // com.yy.hiyo.channel.plugins.base.CommonStylePage, com.yy.hiyo.channel.cbase.c
    public final View i(AbsChannelWindow r4) {
        K();
        View r5 = LayoutInflater.from(r4.getContext()).inflate(L(), r4, false);
        if ((r5 instanceof ViewGroup) == false) goto L5;
        ViewGroup r0 = (ViewGroup) r5;
        r0.setClipToPadding(false);
        r0.setClipChildren(false);
    L5:
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.c
    public void w() {
        super.w();
        I();
    }
}
