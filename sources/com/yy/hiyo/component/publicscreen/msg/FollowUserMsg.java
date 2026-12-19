package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class FollowUserMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private CharSequence content;
    private boolean enableClick;
    private int followState;

    @Nullable
    private Long followUid;
    private boolean isGiftGuide;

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

    public FollowUserMsg() {
        this.enableClick = true;
    }

    @Nullable
    public final CharSequence getContent() {
        return this.content;
    }

    public final boolean getEnableClick() {
        return this.enableClick;
    }

    public final int getFollowState() {
        return this.followState;
    }

    @Nullable
    public final Long getFollowUid() {
        return this.followUid;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final boolean isGiftGuide() {
        return this.isGiftGuide;
    }

    public final void setContent(@Nullable CharSequence r1) {
        this.content = r1;
    }

    public final void setEnableClick(boolean r1) {
        this.enableClick = r1;
    }

    public final void setFollowState(int r1) {
        this.followState = r1;
    }

    public final void setFollowUid(@Nullable Long r1) {
        this.followUid = r1;
    }

    public final void setGiftGuide(boolean r1) {
        this.isGiftGuide = r1;
    }
}
