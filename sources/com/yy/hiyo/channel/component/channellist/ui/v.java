package com.yy.hiyo.channel.component.channellist.ui;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarInfoVM;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface v extends com.yy.hiyo.mvp.base.e {
    @NotNull
    LiveData<Map<Integer, LiveData<l0>>> Fb();

    @NotNull
    LiveData<Long> He();

    @NotNull
    LiveData<Long> c3();

    @NotNull
    StarInfoVM cc();

    @NotNull
    LiveData<String> getTimeZone();

    @NotNull
    LiveData<Long> ia();
}
