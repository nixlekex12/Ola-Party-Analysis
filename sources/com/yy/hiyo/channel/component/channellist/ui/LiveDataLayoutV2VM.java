package com.yy.hiyo.channel.component.channellist.ui;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.channel.component.channellist.content.viewmodel.LiveDataViewModel;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarInfoVM;
import com.yy.hiyo.channel.module.endpage.viewmodel.StarModel;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.anchorlevel.GetShowAnchorCurrentLiveCharmRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LiveDataLayoutV2VM extends BasePresenter<ChannelDrawerContext> implements v {

    @NotNull
    public static final a i = null;
    private static final int j = 0;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final Map<Integer, com.yy.appbase.safelivedata.a<l0>> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Map<Integer, LiveData<l0>>> c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> f;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Long> g;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Long> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return LiveDataLayoutV2VM.Ye();
        }
    }

    static {
        i = new a(null);
        j = -1000;
    }

    public LiveDataLayoutV2VM() {
        this.a = kotlin.k.b(new LiveDataLayoutV2VM$starVM$2(this));
        this.b = new LinkedHashMap();
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = kotlin.k.b(new LiveDataLayoutV2VM$todayBeanData$2(this));
        this.f = new com.yy.appbase.safelivedata.a();
        this.g = new com.yy.appbase.safelivedata.a();
        this.h = new com.yy.appbase.safelivedata.a();
    }

    public static /* synthetic */ void Xe(LiveDataLayoutV2VM r0, GetShowAnchorCurrentLiveCharmRes r1) {
        ff(r0, r1);
    }

    public static final /* synthetic */ int Ye() {
        return j;
    }

    public static final /* synthetic */ Map Ze(LiveDataLayoutV2VM r0) {
        return r0.b;
    }

    private final void ef() {
        ((LiveDataViewModel) getViewModel(LiveDataViewModel.class)).Ze().j(mo770getLifeCycleOwner(), new w(this));
    }

    private static final void ff(LiveDataLayoutV2VM r16, GetShowAnchorCurrentLiveCharmRes r17) {
        Intrinsics.checkNotNullParameter(r16, "this$0");
        Map<Integer, com.yy.appbase.safelivedata.a<l0>> r0 = r16.b;
        int r2 = j;
        Integer r1 = Integer.valueOf(r2);
        com.yy.appbase.safelivedata.a<l0> r3 = r0.get(r1);
        if (r3 != null) goto L5;
        r3 = new com.yy.appbase.safelivedata.a();
        r0.put(r1, r3);
    L5:
        Long r4 = r17.video_beans;
        Intrinsics.checkNotNullExpressionValue(r4, "it.video_beans");
        r3.q(new l0(r2, R.drawable.icon_task_bean, R.string.channel_drawer_bean, r4.longValue(), false, null, 0, null, null, "", 480, null));
    }

    private final void hf() {
        if (((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.anchorfansclub.b.class)).ys() == false) goto L6;
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.anchorfansclub.b.class)).C6(com.yy.appbase.account.b.n(), new LiveDataLayoutV2VM$requestFanClubIncome$1(this));
        return;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m754if() {
        com.yy.base.logger.m.l("LiveDataLayoutV2", "requestInfo", new Object[0]);
        cc().af(getMvpContext().h());
        u r0 = new u();
        String r1 = getMvpContext().h();
        BasePresenter r2 = getViewModel(LiveDataViewModel.class);
        Intrinsics.checkNotNullExpressionValue(r2, "getViewModel(LiveDataViewModel::class.java)");
        r0.c(r1, (LiveDataViewModel) r2, new LiveDataLayoutV2VM$requestInfo$1(this));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        com.yy.base.logger.m.l("LiveDataLayoutV2", "onResume", new Object[0]);
        m754if();
        hf();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.v
    public /* bridge */ /* synthetic */ LiveData Fb() {
        return bf();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.v
    public /* bridge */ /* synthetic */ LiveData He() {
        return af();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Long> af() {
        return this.h;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Map<Integer, LiveData<l0>>> bf() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.v
    public /* bridge */ /* synthetic */ LiveData c3() {
        return df();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.v
    @NotNull
    public StarInfoVM cc() {
        return (StarInfoVM) this.a.getValue();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> cf() {
        return this.f;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Long> df() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.v
    public /* bridge */ /* synthetic */ LiveData getTimeZone() {
        return cf();
    }

    public void gf(@NotNull ChannelDrawerContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        StarModel.a.e(true);
        ef();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.v
    @NotNull
    public LiveData<Long> ia() {
        return (LiveData) this.d.getValue();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        gf((ChannelDrawerContext) r1);
    }
}
