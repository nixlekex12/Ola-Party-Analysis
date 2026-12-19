package com.yy.hiyo.user.base.moduledata;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UserProfileData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "albumList")
    @NotNull
    private final com.yy.base.event.kvo.list.a<String> albumList;

    @KvoFieldAnnotation(name = "albumListReqFinish")
    private boolean albumListReqFinish;

    @KvoFieldAnnotation(name = "kvo_like_visible")
    private boolean likeVisible;

    @KvoFieldAnnotation(name = "postInfo")
    @Nullable
    private com.yy.hiyo.user.base.moduledata.a userProfilePostInfo;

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

    public UserProfileData() {
        this.albumList = new com.yy.base.event.kvo.list.a(this, "albumList");
        this.likeVisible = true;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<String> getAlbumList() {
        return this.albumList;
    }

    public final boolean getAlbumListReqFinish() {
        return this.albumListReqFinish;
    }

    public final boolean getLikeVisible() {
        return this.likeVisible;
    }

    @Nullable
    public final com.yy.hiyo.user.base.moduledata.a getUserProfilePostInfo() {
        return this.userProfilePostInfo;
    }

    public final void setAlbumListReqFinish(boolean r2) {
        setValue("albumListReqFinish", Boolean.valueOf(r2));
    }

    public final void setLikeVisible(boolean r2) {
        setValue("kvo_like_visible", Boolean.valueOf(r2));
    }

    public final void setUserProfilePostInfo(@Nullable com.yy.hiyo.user.base.moduledata.a r1) {
        this.userProfilePostInfo = r1;
    }
}
