package com.yy.hiyo.ktvtool.model.room;

import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.ktvtool.base.common.d;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class KTV3dRoomService extends KTVRoomServices {
    public KTV3dRoomService(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, "ktvManager");
        super(r2);
    }

    @Override // com.yy.hiyo.ktvtool.model.room.KTVRoomServices, com.yy.hiyo.channel.cbase.module.ktv.room.b
    public boolean hasWhiteRoomConfig() {
        return false;
    }

    @Override // com.yy.hiyo.ktvtool.model.room.KTVRoomServices, com.yy.hiyo.channel.base.service.d1.m
    public /* bridge */ /* synthetic */ void onMemberListChanged(String r1, ArrayList r2) {
        f1.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.ktvtool.model.room.KTVRoomServices, com.yy.hiyo.channel.base.service.d1.m
    public /* bridge */ /* synthetic */ void onMyRoleChanged(String r1, int r2) {
        f1.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.ktvtool.model.room.KTVRoomServices, com.yy.hiyo.channel.base.service.d1.m
    public /* bridge */ /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
        f1.d(this, r1, r3);
    }
}
