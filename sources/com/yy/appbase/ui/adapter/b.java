package com.yy.appbase.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewbinding.a;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class b<V extends androidx.viewbinding.a, T> extends BaseItemBinder.ViewHolder<T> {

    @NotNull
    private V b;

    public b(@NotNull LayoutInflater r9, @NotNull ViewGroup r10, @NotNull n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends V> r11) {
        Intrinsics.checkNotNullParameter(r9, "inflater");
        Intrinsics.checkNotNullParameter(r10, "parent");
        Intrinsics.checkNotNullParameter(r11, "inflate");
        this(r9, r10, r11, null, 8, null);
    }

    private b(LayoutInflater r1, ViewGroup r2, n<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends V> r3, V r4) {
        super(r4.getRoot());
        this.b = r4;
    }

    /* synthetic */ b(LayoutInflater r1, ViewGroup r2, n r3, androidx.viewbinding.a r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = (androidx.viewbinding.a) r3.invoke(r1, r2, Boolean.FALSE);
    L5:
        this(r1, r2, r3, r4);
    }

    @NotNull
    public final V s() {
        return this.b;
    }
}
