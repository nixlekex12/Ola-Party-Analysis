package com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame;

import com.yy.hiyo.channel.base.bean.SoundSpaceBean;
import com.yy.hiyo.channel.base.bean.VirtualRoomViewBean;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IVirtualGamePresenter extends AbsPluginPresenter {
    public IVirtualGamePresenter() {
    }

    public abstract int tf();

    public abstract void uf(boolean r1);

    public abstract void vf(boolean r1);

    public abstract void wf(@NotNull List<VirtualRoomViewBean> r1);

    public abstract void xf(@NotNull String r1);

    public abstract void yf();

    public abstract void zf(@NotNull List<SoundSpaceBean> r1);
}
