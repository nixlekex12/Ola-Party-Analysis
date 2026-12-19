package com.yy.appbase.invite;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class InviteFriendKvoData extends e {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private com.yy.appbase.invite.a inviteFriendData;

    @KvoFieldAnnotation(name = "inviteState")
    private int inviteState;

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

    public InviteFriendKvoData() {
        this.inviteState = 1;
    }

    @Nullable
    public final com.yy.appbase.invite.a getInviteFriendData() {
        return this.inviteFriendData;
    }

    public final int getInviteState() {
        return this.inviteState;
    }

    public final void setInviteFriendData(@Nullable com.yy.appbase.invite.a r1) {
        this.inviteFriendData = r1;
    }

    public final void setInviteState(int r2) {
        setValue("inviteState", Integer.valueOf(r2));
    }
}
