package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoAnchorModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "searchUserResult")
    @NotNull
    private final com.yy.base.event.kvo.list.a<UserInfoKS> searchUserResult;

    @KvoFieldAnnotation(name = "videoAnchorList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<UserInfoKS> videoAnchorList;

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

    public VideoAnchorModuleData() {
        this.videoAnchorList = new com.yy.base.event.kvo.list.a(this, "videoAnchorList");
        this.searchUserResult = new com.yy.base.event.kvo.list.a(this, "searchUserResult");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<UserInfoKS> getSearchUserResult() {
        return this.searchUserResult;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<UserInfoKS> getVideoAnchorList() {
        return this.videoAnchorList;
    }
}
