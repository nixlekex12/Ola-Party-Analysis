package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class JoinInviteMsg extends BaseImMsg implements d {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "inviteStatus")
    private int inviteStatus;
    private final long ownerUid;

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

    public JoinInviteMsg(long r1) {
        this.ownerUid = r1;
    }

    public final int getInviteStatus() {
        return this.inviteStatus;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    public final long getOwnerUid() {
        return this.ownerUid;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    public final void setInviteStatus(int r2) {
        setValue("inviteStatus", Integer.valueOf(r2));
    }
}
