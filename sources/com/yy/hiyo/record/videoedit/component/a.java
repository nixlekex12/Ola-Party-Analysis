package com.yy.hiyo.record.videoedit.component;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditUIComponentPresenter;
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
    private com.yy.hiyo.record.videoedit.viewmodel.b e;

    public a() {
        this.a = "BaseEditComponent";
    }

    @NotNull
    public abstract String a();

    @Nullable
    protected final ViewGroup b() {
        return this.d;
    }

    @Nullable
    protected final com.yy.hiyo.mvp.base.h c() {
        return this.c;
    }

    @Nullable
    protected final com.yy.hiyo.record.videoedit.viewmodel.b d() {
        return this.e;
    }

    public abstract void e();

    public abstract void f();

    public final void g(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r2, "montext");
        Intrinsics.checkNotNullParameter(r3, "rootView");
        this.c = r2;
        this.b = r2.getContext();
        this.d = r3;
        this.e = (com.yy.hiyo.record.videoedit.viewmodel.b) r2.getPresenter(VideoEditUIComponentPresenter.class);
        e();
        f();
    }
}
