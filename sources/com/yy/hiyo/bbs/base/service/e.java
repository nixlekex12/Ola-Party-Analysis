package com.yy.hiyo.bbs.base.service;

import androidx.annotation.MainThread;
import com.yy.appbase.service.x;
import com.yy.hiyo.bbs.base.bean.discoverpeople.DiscoverNearbyShareModuleData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface e extends x<DiscoverNearbyShareModuleData> {
    @MainThread
    void Rh(@MainThread @Nullable Function1<? super List<Object>, Unit> r1, @MainThread @Nullable Function0<Unit> r2);
}
