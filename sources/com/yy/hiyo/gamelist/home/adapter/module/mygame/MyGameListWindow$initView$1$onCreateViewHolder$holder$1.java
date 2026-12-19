package com.yy.hiyo.gamelist.home.adapter.module.mygame;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.yy.hiyo.gamelist.databinding.r;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
/* synthetic */ class MyGameListWindow$initView$1$onCreateViewHolder$holder$1 extends FunctionReferenceImpl implements n<LayoutInflater, ViewGroup, Boolean, r> {
    public static final MyGameListWindow$initView$1$onCreateViewHolder$holder$1 INSTANCE = null;

    static {
        INSTANCE = new MyGameListWindow$initView$1$onCreateViewHolder$holder$1();
    }

    MyGameListWindow$initView$1$onCreateViewHolder$holder$1() {
        super(3, r.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/yy/hiyo/gamelist/databinding/ItemMyGameListBinding;", 0);
    }

    @NotNull
    public final r invoke(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        return r.c(r2, r3, r4);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ r invoke(LayoutInflater r1, ViewGroup r2, Boolean r3) {
        return invoke(r1, r2, r3.booleanValue());
    }
}
