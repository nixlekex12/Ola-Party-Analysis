package com.yy.hiyo.user.profile.widget.profilesetting;

import com.duowan.hiyo.soloshow.base.e;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class ProfileSettingPanel$soloShowService$2 extends Lambda implements Function0<e> {
    public static final ProfileSettingPanel$soloShowService$2 INSTANCE = null;

    static {
        INSTANCE = new ProfileSettingPanel$soloShowService$2();
    }

    ProfileSettingPanel$soloShowService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final e invoke() {
        return (e) ServiceManagerProxy.getService(e.class);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ e invoke() {
        return invoke();
    }
}
