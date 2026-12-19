package com.yy.hiyo.channel.component.channellist.ui;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.channel.component.channellist.content.viewmodel.LiveDataViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class LiveDataLayoutV2VM$todayBeanData$2 extends Lambda implements Function0<LiveData<Long>> {
    final /* synthetic */ LiveDataLayoutV2VM this$0;

    LiveDataLayoutV2VM$todayBeanData$2(LiveDataLayoutV2VM r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ Long a(GetShowAnchorCurrentLiveCharmRes r0) {
        return invoke$lambda$0(r0);
    }

    private static final Long invoke$lambda$0(GetShowAnchorCurrentLiveCharmRes r0) {
        return r0.anchor_live_beans;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final LiveData<Long> invoke() {
        return androidx.lifecycle.c0.a(((LiveDataViewModel) this.this$0.getViewModel(LiveDataViewModel.class)).Ze(), new x());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ LiveData<Long> invoke() {
        return invoke();
    }
}
