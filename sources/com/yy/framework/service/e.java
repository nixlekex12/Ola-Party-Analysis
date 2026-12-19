package com.yy.framework.service;

import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.p;
import com.yy.framework.core.r;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface e extends com.hgrouter.service.b {
    h Cp();

    <T extends com.yy.framework.core.b> void I(List<Class<T>> r1);

    void Nx(FragmentActivity r1);

    h Pu(Application r1);

    @Deprecated
    <T extends com.yy.framework.core.b> void a0(int[] r1, int[] r2, Class<T> r3, p<T> r4);

    @Deprecated
    void cg(int r1);

    r et();

    boolean r2(int r1);
}
