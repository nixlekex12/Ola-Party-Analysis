package tv.athena.live.api.activitybar;

import androidx.lifecycle.n;
import androidx.lifecycle.u;
import tv.athena.live.api.activitybar.bean.ActivityBarConfig;
import tv.athena.live.api.activitybar.bean.BroadcastData;
import tv.athena.live.api.activitybar.bean.EntryData;
import tv.athena.live.base.arch.b;

/* JADX INFO: loaded from: classes12.dex */
public interface ActivityBarApi extends b {
    void closePopView();

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    EntryData getEntryData();

    void loadJavascript(String r1);

    void observeBroadcastData(n r1, u<BroadcastData> r2);

    void removeObserver(u<BroadcastData> r1);

    void show(ActivityBarConfig r1);

    void showPopView(String r1, String r2);
}
