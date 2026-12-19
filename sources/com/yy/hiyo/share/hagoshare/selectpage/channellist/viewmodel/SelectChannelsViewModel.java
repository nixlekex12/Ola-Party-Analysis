package com.yy.hiyo.share.hagoshare.selectpage.channellist.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.architecture.c;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SelectChannelsViewModel extends BasePresenter<h> {

    @NotNull
    private final t<c<List<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a>>> a;

    public SelectChannelsViewModel() {
        this.a = new t();
    }

    public static /* synthetic */ void Xe(SelectChannelsViewModel r0, c r1) {
        af(r0, r1);
    }

    private static final void af(SelectChannelsViewModel r1, c r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.q(r2);
    }

    @NotNull
    public final LiveData<c<List<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a>>> Ye() {
        return this.a;
    }

    public final void Ze() {
        this.a.q(c.b.a);
        new com.yy.hiyo.share.hagoshare.selectpage.channellist.domain.a().a(new a(this));
    }
}
