package com.yy.hiyo.component.publicscreen;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.DressPropReceiveMsg;
import com.yy.hiyo.component.publicscreen.msg.GiftMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemTipMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dSceneExpireMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dVerUpgradeMsg;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Party3dPublicScreenPresenter extends VoicePublicScreenPresenter {

    public static final class a implements com.yy.hiyo.channel.cbase.publicscreen.callback.f {
        a() {
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.f
        public boolean a(@NotNull BaseImMsg r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
            if ((r1 instanceof PureTextMsg) == false) goto L5;
        L19:
            return false;
        L5:
            if ((r1 instanceof EnterRoomMsg) == true) goto L19;
            if ((r1 instanceof GiftMsg) == true) goto L19;
            if ((r1 instanceof GrabCusPacketMsg) == true) goto L19;
            if ((r1 instanceof Party3dSceneExpireMsg) == true) goto L19;
            if ((r1 instanceof DressPropReceiveMsg) == true) goto L19;
            if ((r1 instanceof Party3dVerUpgradeMsg) == true) goto L19;
            if ((r1 instanceof LocalSystemTipMsg) == true) goto L19;
            return true;
        }
    }

    public Party3dPublicScreenPresenter() {
        oh(new a());
    }

    @Override // com.yy.hiyo.component.publicscreen.PublicScreenPresenter
    @Nullable
    protected Object lg(@Nullable String r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        if (Intrinsics.c(r3, "MedalConfig") == false) goto L6;
        return null;
    L6:
        if (Intrinsics.c(r3, "Rank") == false) goto L9;
        return null;
    L9:
        return super.lg(r3, Arrays.copyOf(r4, r4.length));
    }
}
