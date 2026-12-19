package com.yy.hiyo.channel.base.service.channelzone;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelZoneModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "post_count")
    private long postCount;

    @KvoFieldAnnotation(name = "reply_count")
    private long replyCount;

    @KvoFieldAnnotation(name = "show_red_point")
    private boolean showRedPoint;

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

    public ChannelZoneModuleData() {
    }

    private final void updateRedPoint() {
        if (this.postCount <= 0) goto L5;
    L8:
        boolean r0 = true;
    L9:
        setValue("show_red_point", Boolean.valueOf(r0));
        return;
    L5:
        if (this.replyCount > 0) goto L8;
        r0 = false;
        goto L9
    }

    public final long getPostCount() {
        return this.postCount;
    }

    public final long getReplyCount() {
        return this.replyCount;
    }

    public final boolean getShowRedPoint() {
        return this.showRedPoint;
    }

    public final void setPostCount(long r1) {
        setValue("post_count", Long.valueOf(r1));
        updateRedPoint();
    }

    public final void setReplyCount(long r1) {
        setValue("reply_count", Long.valueOf(r1));
        updateRedPoint();
    }

    public final void setShowRedPoint(boolean r1) {
        this.showRedPoint = r1;
    }
}
