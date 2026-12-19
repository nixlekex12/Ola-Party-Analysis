package com.yy.hiyo.channel.creator.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class RoomPermissionData extends com.yy.base.event.kvo.e {
    private final boolean channelPermission;
    private boolean fromHomeCreateSwitch;
    private final boolean multiVideoPermission;
    private final boolean partyPermission;
    private final boolean radioAudioPermission;
    private final boolean radioVideoPermission;

    public RoomPermissionData(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6) {
        this.multiVideoPermission = r1;
        this.radioAudioPermission = r2;
        this.radioVideoPermission = r3;
        this.partyPermission = r4;
        this.channelPermission = r5;
        this.fromHomeCreateSwitch = r6;
    }

    public final boolean getChannelPermission() {
        return this.channelPermission;
    }

    public final boolean getFromHomeCreateSwitch() {
        return this.fromHomeCreateSwitch;
    }

    public final boolean getMultiVideoPermission() {
        return this.multiVideoPermission;
    }

    public final boolean getPartyPermission() {
        return this.partyPermission;
    }

    public final boolean getRadioAudioPermission() {
        return this.radioAudioPermission;
    }

    public final boolean getRadioVideoPermission() {
        return this.radioVideoPermission;
    }

    public final boolean samePermission(@NotNull RoomPermissionData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        boolean r0 = this.multiVideoPermission;
        boolean r1 = r6.multiVideoPermission;
        if (r0 == r1) goto L5;
        return false;
    L5:
        boolean r2 = this.radioAudioPermission;
        boolean r3 = r6.radioAudioPermission;
        if (r2 == r3) goto L8;
        return false;
    L8:
        boolean r4 = this.radioVideoPermission;
        boolean r5 = r6.radioVideoPermission;
        if (r4 == r5) goto L11;
        return false;
    L11:
        boolean r7 = this.partyPermission;
        boolean r8 = r6.partyPermission;
        if (r7 == r8) goto L14;
        return false;
    L14:
        if (r1 == true) goto L19;
        if (r3 == true) goto L21;
        if (r5 == true) goto L22;
        if (r8 == true) goto L23;
        return false;
    L23:
        return true;
    L22:
        return true;
    L21:
        return true;
    L19:
        return true;
    }

    public final void setFromHomeCreateSwitch(boolean r1) {
        this.fromHomeCreateSwitch = r1;
    }
}
