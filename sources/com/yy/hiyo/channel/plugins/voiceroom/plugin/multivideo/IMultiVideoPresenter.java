package com.yy.hiyo.channel.plugins.voiceroom.plugin.multivideo;

import android.view.ViewGroup;
import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class IMultiVideoPresenter extends AbsPluginPresenter {
    public IMultiVideoPresenter() {
    }

    public abstract void Af();

    public abstract void Bf();

    public abstract void Cf(int r1, long r2, boolean r4, boolean r5, @Nullable z0 r6);

    public abstract void Df(long r1);

    public abstract boolean Ef();

    public abstract boolean N();

    @NotNull
    public abstract String getRoomId();

    @Nullable
    public abstract ViewGroup tf();

    @Nullable
    public abstract ViewGroup uf();

    @Nullable
    public abstract ViewGroup vf();

    public abstract long wf();

    @NotNull
    public abstract String xf();

    public abstract boolean yf();

    public abstract boolean zf();
}
