package com.yy.hiyo.record.videoedit.viewmodel;

import android.view.ViewGroup;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoEditUIComponentPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> implements b {

    @Nullable
    private DefaultWindow a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<MusicInfo> b;

    @NotNull
    private final Map<String, com.yy.hiyo.record.videoedit.component.a> c;
    private long d;
    private int f;

    @Nullable
    private ViewGroup g;

    public VideoEditUIComponentPresenter() {
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new LinkedHashMap();
        this.d = 4;
        this.f = -1;
    }

    @Override // com.yy.hiyo.record.common.component.j
    public void Hd() {
        this.b.n(null);
    }

    public final void Xe(@NotNull com.yy.hiyo.record.videoedit.component.a r3) {
        Intrinsics.checkNotNullParameter(r3, "component");
        this.c.put(r3.a(), r3);
        com.yy.hiyo.mvp.base.h r0 = getMvpContext();
        ViewGroup r1 = this.g;
        Intrinsics.e(r1);
        r3.g(r0, r1);
    }

    public final long Ye() {
        return this.d;
    }

    public final int Ze() {
        return this.f;
    }

    public final void af(long r1) {
        this.d = r1;
    }

    public final void bf(int r1) {
        this.f = r1;
    }

    public final void cf(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "rootView");
        this.g = r2;
    }

    public final void df(@NotNull DefaultWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.a = r2;
    }

    @Override // com.yy.hiyo.record.common.component.j
    @NotNull
    public com.yy.appbase.safelivedata.a<MusicInfo> getSelectMusicLiveData() {
        return this.b;
    }

    @Override // com.yy.hiyo.record.videoedit.viewmodel.b
    @Nullable
    public DefaultWindow getWindow() {
        return this.a;
    }

    @Override // com.yy.hiyo.record.common.component.j
    public void setSelectMusicEntry(@NotNull MusicInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "musicInfo");
        this.b.n(r2);
    }
}
