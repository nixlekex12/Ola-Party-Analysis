package com.yy.hiyo.bbs.bussiness.tag.square.v3.header;

import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.bbs.bussiness.tag.bean.o;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.header.tag.HeaderTagPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    private h a;
    private HeaderTagPresenter b;

    public d() {
    }

    @NotNull
    public final f a(@NotNull RecyclerView r2) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        HeaderTagPresenter r0 = this.b;
        if (r0 != null) goto L6;
        Intrinsics.x("mHeaderPresenter");
        r0 = null;
    L6:
        return r0.Ze(r2);
    }

    public final void b(@NotNull h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.a = r2;
        if (r2 != null) goto L5;
        Intrinsics.x("mMvpContext");
        r2 = null;
    L5:
        this.b = (HeaderTagPresenter) r2.getPresenter(HeaderTagPresenter.class);
    }

    public final void c(@NotNull RecyclerView r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "recyclerView");
        HeaderTagPresenter r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mHeaderPresenter");
        r0 = null;
    L5:
        r0.bf(r2, r3);
    }

    public final boolean d() {
        if (this.b != null) goto L7;
        Intrinsics.x("mHeaderPresenter");
        return false;
    L7:
        return false;
    }

    public final void e() {
    }

    public final void f() {
        HeaderTagPresenter r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mHeaderPresenter");
        r0 = null;
    L5:
        r0.onShow();
    }

    public final void g(@NotNull o r2, @NotNull c r3, @NotNull b r4, @NotNull e r5) {
        Intrinsics.checkNotNullParameter(r2, "hotTag");
        Intrinsics.checkNotNullParameter(r3, "weMeet");
        Intrinsics.checkNotNullParameter(r4, "discoverPeople");
        Intrinsics.checkNotNullParameter(r5, "tagTabBean");
        HeaderTagPresenter r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("mHeaderPresenter");
        r0 = null;
    L5:
        r0.cf(r2, r3, r4, r5);
    }
}
