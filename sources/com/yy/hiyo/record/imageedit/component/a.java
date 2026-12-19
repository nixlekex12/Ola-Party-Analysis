package com.yy.hiyo.record.imageedit.component;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.hiyo.record.imageedit.presenter.NewImageEditPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {

    @NotNull
    private final String a;

    @Nullable
    private Context b;

    @Nullable
    private com.yy.hiyo.mvp.base.h c;

    @Nullable
    private ViewGroup d;

    @Nullable
    private NewImageEditPresenter f;

    public a() {
        this.a = "BaseImgEditComponent";
    }

    @Nullable
    protected final Context b() {
        return this.b;
    }

    @NotNull
    public abstract String c();

    @Nullable
    protected final ViewGroup d() {
        return this.d;
    }

    @Nullable
    protected final com.yy.hiyo.mvp.base.h e() {
        return this.c;
    }

    @Nullable
    protected final NewImageEditPresenter f() {
        return this.f;
    }

    public abstract void g();

    public abstract void h();

    public final void i(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r2, "montext");
        Intrinsics.checkNotNullParameter(r3, "rootView");
        this.c = r2;
        this.b = r2.getContext();
        this.d = r3;
        this.f = (NewImageEditPresenter) r2.getPresenter(NewImageEditPresenter.class);
        g();
        h();
    }

    public void j() {
    }
}
