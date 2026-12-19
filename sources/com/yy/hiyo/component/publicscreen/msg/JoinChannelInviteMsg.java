package com.yy.hiyo.component.publicscreen.msg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.base.bean.n0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class JoinChannelInviteMsg extends BaseImMsg {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "clickState")
    private int clickState;

    @Nullable
    private n0 joinApprove;

    @Nullable
    private String setId;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public JoinChannelInviteMsg() {
    }

    public JoinChannelInviteMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
    }

    public final int getClickState() {
        return this.clickState;
    }

    @Nullable
    public final n0 getJoinApprove() {
        return this.joinApprove;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    @Nullable
    public final String getSetId() {
        return this.setId;
    }

    public final void setClickState(int r2) {
        setValue("clickState", Integer.valueOf(r2));
    }

    public final void setJoinApprove(@Nullable n0 r1) {
        this.joinApprove = r1;
    }

    public final void setSetId(@Nullable String r1) {
        this.setId = r1;
    }
}
