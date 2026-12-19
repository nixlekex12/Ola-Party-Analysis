package com.yy.hiyo.share.hagoshare.selectpage.main.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.share.hagoshare.selectpage.main.domain.GetRecentSessionUseCase;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SelectPageViewModel extends BasePresenter<h> {

    @NotNull
    private final t<List<com.yy.hiyo.share.hagoshare.selectpage.main.data.a>> a;

    @NotNull
    private final t<Boolean> b;

    public SelectPageViewModel() {
        this.a = new t();
        this.b = new t();
    }

    public static /* synthetic */ void Xe(SelectPageViewModel r0, Boolean r1) {
        cf(r0, r1);
    }

    public static /* synthetic */ void Ye(SelectPageViewModel r0, List r1) {
        ef(r0, r1);
    }

    private static final void cf(SelectPageViewModel r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        t<Boolean> r3 = r1.b;
        if (r2 != null) goto L5;
        r2 = Boolean.FALSE;
    L5:
        r3.q(r2);
    }

    private static final void ef(SelectPageViewModel r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.a.q(r2);
    }

    @NotNull
    public final LiveData<List<com.yy.hiyo.share.hagoshare.selectpage.main.data.a>> Ze() {
        return this.a;
    }

    @NotNull
    public final LiveData<Boolean> af() {
        return this.b;
    }

    public final void bf() {
        new com.yy.hiyo.share.hagoshare.selectpage.main.domain.b().b(new b(this));
    }

    public final void df() {
        new GetRecentSessionUseCase().b(new a(this));
    }
}
