package com.yy.hiyo.channel.component.invite.friendV2;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FriendPageData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "currentHolderPosition")
    @NotNull
    private CurrentHolderPosition currentHolderPosition;

    @KvoFieldAnnotation(name = "holder")
    @NotNull
    private final com.yy.base.event.kvo.list.a<c> holderList;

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

    public FriendPageData() {
        this.holderList = new com.yy.base.event.kvo.list.a(this, "holder");
        this.currentHolderPosition = CurrentHolderPosition.c.a();
    }

    @NotNull
    public final CurrentHolderPosition getCurrentHolderPosition() {
        return this.currentHolderPosition;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<c> getHolderList() {
        return this.holderList;
    }

    public final void setCurrentHolderPosition(@NotNull CurrentHolderPosition r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("currentHolderPosition", r2);
    }
}
