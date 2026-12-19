package tv.athena.live.component.business.audience;

import androidx.lifecycle.n;
import androidx.lifecycle.u;
import com.yy.liveplatform.proto.nano.LpfUser;
import java.util.List;
import tv.athena.live.api.audience.AudienceApi;

/* JADX INFO: loaded from: classes12.dex */
public class a implements AudienceApi {
    private AudienceComponent a;

    public a(AudienceComponent r1) {
        this.a = r1;
    }

    @Override // tv.athena.live.api.audience.AudienceApi, tv.athena.live.base.arch.b
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return AudienceApi.class;
    }

    @Override // tv.athena.live.api.audience.AudienceApi
    public void getChannelUsers(int r2, int r3, AudienceApi.OnChannelQueryListener r4) {
        AudienceComponent r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L9;
        this.a.f().d(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.audience.AudienceApi
    public void observeChannelUsers(n r2, u<List<LpfUser.UserInfo>> r3) {
        AudienceComponent r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L9;
        this.a.f().f(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.audience.AudienceApi
    public void observeUserCount(n r2, u<String> r3) {
        AudienceComponent r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.f() == null) goto L9;
        this.a.f().g(r2, r3);
        return;
    }
}
