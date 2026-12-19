package com.yy.hiyo.linkmic.base;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.ui.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    @NotNull
    e0 a();

    void b(long r1);

    boolean c();

    void d(boolean r1);

    @NotNull
    ViewGroup e();

    @NotNull
    ViewGroup f();

    void g();

    @NotNull
    FragmentActivity getContext();

    long getOwnerUid();

    boolean h();
}
