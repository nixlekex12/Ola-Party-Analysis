package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class GameOperationData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_game_invite_status")
    private int inviteStatus;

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

    public GameOperationData() {
        this.inviteStatus = -1;
    }

    public final int getInviteStatus() {
        return this.inviteStatus;
    }

    public final void setInviteStatus(int r2) {
        setValue("kvo_game_invite_status", Integer.valueOf(r2));
    }
}
