package com.yy.hiyo.channel.component.hat;

import com.yy.hiyo.channel.component.hat.data.UserHatData;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c extends com.hgrouter.service.b {

    public interface a {
        @NotNull
        List<Long> a();
    }

    @NotNull
    UserHatData Fk(long r1);

    void destroy();

    void rL(@NotNull String r1, @NotNull a r2);
}
