package tv.athena.live.api.audience;

import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.List;
import tv.athena.live.base.arch.b;

/* JADX INFO: loaded from: classes12.dex */
public interface AudienceApi extends b {

    public interface OnChannelQueryListener {
        void onFail(int r1, String r2);

        void onSuccess(List<LpfUser.UserInfo> r1);
    }

    @Override // tv.athena.live.base.arch.b
    /* synthetic */ Class<? extends b> getApiKey();

    void getChannelUsers(int r1, int r2, OnChannelQueryListener r3);

    void observeChannelUsers(n r1, u<List<LpfUser.UserInfo>> r2);

    void observeUserCount(n r1, u<String> r2);
}
