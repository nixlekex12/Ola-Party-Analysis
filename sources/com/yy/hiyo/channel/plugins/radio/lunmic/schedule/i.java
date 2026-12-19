package com.yy.hiyo.channel.plugins.radio.lunmic.schedule;

import com.yy.framework.core.ui.g0;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.ScheduleTimeItem;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.TimeOption;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface i extends g0 {
    void clickBack();

    void cw(@NotNull AnchorScheduleInfo r1);

    void qH(@NotNull TimeOption r1, @NotNull com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.d r2, @NotNull List<ScheduleTimeItem> r3);

    void v0();

    void xC(@NotNull AnchorScheduleInfo r1);
}
